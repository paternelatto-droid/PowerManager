package com.multiprocess.power_manager.Activity.Configuration;

import static com.multiprocess.power_manager.Utils.GlobalConstante.colTypeTraitement;
import static com.multiprocess.power_manager.Utils.GlobalFunction.operatorAccess;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.Dialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.Adapter.SpinnerAdapterTypeTraitement;
import com.multiprocess.power_manager.ModelData.ModuleGsmS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.GlobalFunction;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.serviceUtils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Objects;

public class ModuleDetailActivity extends AppCompatActivity {
    Button btSave;
    EditText module_detail_number_comm;
    EditText module_detail_number_serie;
    EditText module_detail_number;
    EditText module_detail_name,et_type_traitement;
    Toolbar toolbar;
    int id_module;
    TextView titre,lib_type_traitement;
    Spinner spinnerTypeTraitement;
    String valueTypeTratement,typeTrait;
   int _typeTraitementValue,typeTraitementID;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_module_detail);

        toolbar = findViewById(R.id.toolbar_module_detail);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        et_type_traitement = findViewById(R.id.et_type_traitement);
        lib_type_traitement = findViewById(R.id.lib_type_traitement);
        spinnerTypeTraitement = findViewById(R.id.spinnerTypeTraitement);
        module_detail_number_comm = findViewById(R.id.module_detail_number_comm);
        module_detail_number_serie = findViewById(R.id.module_detail_number_serie);
        module_detail_number = findViewById(R.id.module_detail_number);
        module_detail_name = findViewById(R.id.module_detail_name);

        btSave = findViewById(R.id.btSave);
       titre = findViewById(R.id.module_);


        if (getIntent().getStringExtra("action").equals("MAJ")){
          id_module = getIntent().getIntExtra("id_module",0);
          String  libelle_module = getIntent().getStringExtra("libelle_module");
            String numero_module = getIntent().getStringExtra("numero_module");
            String numeros_serie = getIntent().getStringExtra("numeros_serie");
            int comm_max = getIntent().getIntExtra("comm_max",0);
            typeTraitementID = getIntent().getIntExtra("typeTraitement",0);

            titre.setText(libelle_module);
            module_detail_number_comm.setText(String.valueOf(comm_max));
            module_detail_number_serie.setText(String.valueOf(numeros_serie));
            module_detail_number.setText(String.valueOf(numero_module));
            module_detail_name.setText(String.valueOf(libelle_module));

        }

        spinnerTypeTraitement();

        et_type_traitement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                spinnerTypeTraitement.performClick();
            }
        });

        btSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!module_detail_name.getText().toString().trim().isEmpty() &&
                        !module_detail_number_comm.getText().toString().trim().isEmpty() &&
                        !module_detail_number_serie.getText().toString().trim().isEmpty() &&
                        !module_detail_number.getText().toString().trim().isEmpty()){
                    openDialog();
                }else {
                    Toast.makeText(ModuleDetailActivity.this, "Champs obligatoire", Toast.LENGTH_LONG).show();
                }
            }
        });

    }

    private void spinnerTypeTraitement() {

        SpinnerAdapterTypeTraitement spinnerAdapterTypeTraitement = new SpinnerAdapterTypeTraitement(ModuleDetailActivity.this,android.R.layout.simple_spinner_item, colTypeTraitement);

        spinnerTypeTraitement.setAdapter(spinnerAdapterTypeTraitement);
        for(int i = 0; i < spinnerTypeTraitement.getCount(); i++){
            if(colTypeTraitement.get(i).getIdTypeTraitement().equals(typeTraitementID)){
                spinnerTypeTraitement.setSelection(i);
                break;
            }
        }
        spinnerTypeTraitement.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Vous pouvez utiliser 'position' pour savoir quelle option a été sélectionnée
                String selectedOption = colTypeTraitement.get(position).getLibelleTypeTraitement();
                typeTraitementID = colTypeTraitement.get(position).getIdTypeTraitement();
                et_type_traitement.setText(selectedOption);
                if (typeTraitementID==1) {
                    lib_type_traitement.setText("Modèle de réponse SMS:\n SW1 IS ON;SW2 IS OFF");
                } else if (typeTraitementID==2){
                    lib_type_traitement.setText("Modèle de réponse SMS:\n SW1-4: NNNF; No Sensor1;No Sensor2");
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Méthode appelée lorsqu'aucune option n'est sélectionnée
            }
        });
    }

    private void openDialog(){
        final Dialog dialog=new Dialog(ModuleDetailActivity.this);
        dialog.setCancelable(false);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.dialog_custom);
        TextView dialogTitle=dialog.findViewById(R.id.dialogTitle);
        dialogTitle.setText("Enregistrer");
        TextView dialogContent=dialog.findViewById(R.id.dialogContent);
        dialogContent.setText("Voulez vous effectuer cet enregistrement ?");
        TextView cancel_btn=dialog.findViewById(R.id.cancel_btn);
        cancel_btn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                dialog.dismiss();
            }
        });
        TextView ok_btn=dialog.findViewById(R.id.ok_btn);
        ok_btn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){

                if (getIntent().getStringExtra("action").equals("MAJ")){
                    updateModuleGSM();
                }else{
                    saveModule();
                }
                dialog.dismiss();
            }
        });
        dialog.show();

    }

    private void openDialogDelete(){
        final Dialog dialog=new Dialog(ModuleDetailActivity.this);
        dialog.setCancelable(false);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.dialog_custom);
        TextView dialogTitle=dialog.findViewById(R.id.dialogTitle);
        dialogTitle.setText("Supprimer");
        TextView dialogContent=dialog.findViewById(R.id.dialogContent);
        dialogContent.setText("Voulez vous effectuer la suppression ?");
        TextView cancel_btn=dialog.findViewById(R.id.cancel_btn);
        cancel_btn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                dialog.dismiss();
            }
        });
        TextView ok_btn=dialog.findViewById(R.id.ok_btn);
        ok_btn.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){

                deleteModuleGSM();
                dialog.dismiss();
            }
        });
        dialog.show();

    }

    private void saveModule() {
        GlobalFunction.pDialog = serviceUtils.showProgressDialog(ModuleDetailActivity.this,"Enregistrement en cours...");
        JSONObject params = new JSONObject();
        try {
            params.put("nomMod", module_detail_name.getText().toString().trim());
            params.put("numeroPuce", module_detail_number.getText().toString().trim());
            params.put("numSerie", module_detail_number_serie.getText().toString().trim());
            params.put("maxCom", module_detail_number_comm.getText().toString().trim());
            params.put("typeTraitement", typeTraitementID);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        new ModuleGsmS.postModuleGSM(ModuleDetailActivity.this, params, new OnEventListener() {
            @Override
            public void onSuccess(Object object) {
            }

            @Override
            public void onSuccessObject(JSONObject object) {
                //reponse
                Handler handler = new Handler();
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        // after 2 seconds
                        if (GlobalFunction.pDialog.isShowing())
                            GlobalFunction.pDialog.dismiss();

                        Toast.makeText(ModuleDetailActivity.this, "Enregistrement effectué avec succès", Toast.LENGTH_LONG).show();
                   finish();
                    }
                }, 2000); // 2 seconds

            }

            @Override
            public void onSuccessArray(JSONArray jsonArray) {

            }

            @Override
            public void onError(VolleyError error) {
                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();
                serviceUtils.volleyError(ModuleDetailActivity.this, error);

            }
        });
    }

    private void updateModuleGSM(){
        GlobalFunction.pDialog = serviceUtils.showProgressDialog(ModuleDetailActivity.this,"Mise à jour de module en cours...");

        new ModuleGsmS.putModuleGSM(ModuleDetailActivity.this, id_module,module_detail_name.getText().toString().trim(),module_detail_number.getText().toString().trim(),module_detail_number_serie.getText().toString().trim(),module_detail_number_comm.getText().toString().trim(),typeTraitementID, new OnEventListener() {
            @Override
            public void onSuccess(Object object) {
                //Log.v("ModuleAZE",object.toString());
                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();

                Toast.makeText(ModuleDetailActivity.this, "Mise à jour effectué avec succès", Toast.LENGTH_LONG).show();
finish();
            }

            @Override
            public void onSuccessObject(JSONObject object) {
            }

            @Override
            public void onSuccessArray(JSONArray jsonArray) {
            }

            @Override
            public void onError(VolleyError error) {
                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();
                serviceUtils.volleyError(ModuleDetailActivity.this, error);
            }
        });
    }

    private void deleteModuleGSM(){
        GlobalFunction.pDialog = serviceUtils.showProgressDialog(ModuleDetailActivity.this,"Suppression en cours...");
        new ModuleGsmS.deleteModuleGSM(ModuleDetailActivity.this, id_module, new OnEventListener() {
            @Override
            public void onSuccess(Object object) {

                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();


                Toast.makeText(ModuleDetailActivity.this, "Suppression effectuez avec succès" , Toast.LENGTH_LONG).show();
finish();
            }

            @Override
            public void onSuccessObject(JSONObject object) {

            }

            @Override
            public void onSuccessArray(JSONArray jsonArray) {

            }

            @Override
            public void onError(VolleyError error) {
                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();
                serviceUtils.volleyError(ModuleDetailActivity.this, error);

            }
        });
    }
    @Override
    public boolean onPrepareOptionsMenu(@NonNull Menu menu) {
        super.onPrepareOptionsMenu(menu);
        if(operatorAccess("MODULE_MAJ")) {
            MenuItem nav_deleted = menu.findItem(R.id.nav_deleted);
            if (nav_deleted != null)
                nav_deleted.setVisible(true);
        }

        return false;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        if (getIntent().getStringExtra("action").equals("MAJ")){
            getMenuInflater().inflate(R.menu.menu_action, menu);
        }
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if(item.getItemId()==android.R.id.home)
        {
            finish();
        }
        if(item.getItemId()==R.id.nav_deleted)
        {
            openDialogDelete();
        }
        return super.onOptionsItemSelected(item);
    }


    @Override
    protected void onDestroy() {
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(this);
        SharedPreferences.Editor editor = preferences.edit();
        editor.clear();
        editor.commit();
        super.onDestroy();
    }
}