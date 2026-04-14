package com.multiprocess.power_manager.Activity.Configuration;

import static com.multiprocess.power_manager.Utils.GlobalFunction.operatorAccess;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.Dialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.ModelData.SyntaxeS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.GlobalFunction;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.serviceUtils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Objects;

public class SyntaxeDetailActivity extends AppCompatActivity {
    Button btSave;
    EditText reponse_off,reponse_on,syntax_off,syntax_on,syntax_check,code_syntax;
    Toolbar toolbar;
    String id_syn;
    TextView header_titre;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_syntaxe_detail);

        toolbar = findViewById(R.id.toolbar_syntaxe_detail);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        code_syntax = findViewById(R.id.code_syntax);
        syntax_check = findViewById(R.id.syntax_check);
        syntax_on = findViewById(R.id.syntax_on);
        syntax_off = findViewById(R.id.syntax_off);
        reponse_on = findViewById(R.id.reponse_on);
        reponse_off = findViewById(R.id.reponse_off);
        btSave = findViewById(R.id.btSave);
        header_titre = findViewById(R.id.header_titre);

        if (getIntent().getStringExtra("action").equals("MAJ")){
            id_syn = getIntent().getStringExtra("id_syntaxe");

            header_titre.setText(id_syn);

            code_syntax.setText(String.valueOf(id_syn));
            syntax_check.setText(getIntent().getStringExtra("syn_check"));
            syntax_on.setText(getIntent().getStringExtra("syn_on"));
            syntax_off.setText(getIntent().getStringExtra("syn_off"));
            reponse_on.setText(getIntent().getStringExtra("resp_on"));
            reponse_off.setText(getIntent().getStringExtra("resp_off"));
        }
        btSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!code_syntax.getText().toString().trim().isEmpty() &&
                        !syntax_check.getText().toString().trim().isEmpty() &&
                        !syntax_on.getText().toString().trim().isEmpty() &&
                        !syntax_off.getText().toString().trim().isEmpty() &&
                !reponse_on.getText().toString().trim().isEmpty() &&
                        !reponse_off.getText().toString().trim().isEmpty()){
                    openDialog();
                }else {
                    Toast.makeText(SyntaxeDetailActivity.this, "Champs obligatoire", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    private void openDialog(){
        final Dialog dialog=new Dialog(SyntaxeDetailActivity.this);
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
                    updateSyntaxe();
                }else{
                    saveSyntaxe();
                }
                  dialog.dismiss();
            }
        });
        dialog.show();

    }


    private void saveSyntaxe() {
        GlobalFunction.pDialog = serviceUtils.showProgressDialog(SyntaxeDetailActivity.this,"Enregistrement en cours...");
        JSONObject params = new JSONObject();
        try {
            params.put("idSyntaxe",code_syntax.getText().toString().trim());
            params.put("synCheck",syntax_check.getText().toString().trim());
            params.put("synOn",syntax_on.getText().toString().trim());
            params.put("synOff",syntax_off.getText().toString().trim());
            params.put("reponseOn",reponse_on.getText().toString().trim());
            params.put("reponseOff",reponse_off.getText().toString().trim());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        new SyntaxeS.postSyntaxe(SyntaxeDetailActivity.this, params, new OnEventListener() {
            @Override
            public void onSuccess(Object object) {

            }

            @Override
            public void onSuccessObject(JSONObject object) {
                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();

                Toast.makeText(SyntaxeDetailActivity.this,  "Enregistrement effectué avec succès ", Toast.LENGTH_LONG).show();
finish();
            }

            @Override
            public void onSuccessArray(JSONArray jsonArray) {

            }

            @Override
            public void onError(VolleyError error) {
                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();

                serviceUtils.volleyError(SyntaxeDetailActivity.this, error);

            }
        });
    }

    private void updateSyntaxe(){
        GlobalFunction.pDialog = serviceUtils.showProgressDialog(SyntaxeDetailActivity.this,"Mise à jour en cours...");
        JSONObject params = new JSONObject();
        try {
            params.put("idSyntaxe",id_syn);
            params.put("synCheck",syntax_check.getText().toString().trim());
            params.put("synOn",syntax_on.getText().toString().trim());
            params.put("synOff",syntax_off.getText().toString().trim());
            params.put("reponseOn",reponse_on.getText().toString().trim());
            params.put("reponseOff",reponse_off.getText().toString().trim());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        new SyntaxeS.putSyntaxe(SyntaxeDetailActivity.this, id_syn,syntax_check.getText().toString().trim(),
                syntax_on.getText().toString().trim(),syntax_off.getText().toString().trim(),
                reponse_on.getText().toString().trim(),reponse_off.getText().toString().trim(), new OnEventListener() {
            @Override
            public void onSuccess(Object object) {
                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();

                Toast.makeText(SyntaxeDetailActivity.this, "Modification effectuée avec succès" , Toast.LENGTH_LONG).show();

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

                serviceUtils.volleyError(SyntaxeDetailActivity.this, error);


            }
        });
    }

    private void openDialogDelete(){
        final Dialog dialog=new Dialog(SyntaxeDetailActivity.this);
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

                deleteSyntaxe();
                dialog.dismiss();
            }
        });
        dialog.show();

    }
    private void deleteSyntaxe(){
        GlobalFunction.pDialog = serviceUtils.showProgressDialog(SyntaxeDetailActivity.this,"Suppression en cours...");
        new SyntaxeS.deleteSyntaxe(SyntaxeDetailActivity.this, id_syn, new OnEventListener() {
            @Override
            public void onSuccess(Object object) {

                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();
                Toast.makeText(SyntaxeDetailActivity.this, "Suppression effectuez avec succès" , Toast.LENGTH_LONG).show();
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

                serviceUtils.volleyError(SyntaxeDetailActivity.this, error);

            }
        });
    }

    @Override
    public boolean onPrepareOptionsMenu(@NonNull Menu menu) {
        super.onPrepareOptionsMenu(menu);
        if(operatorAccess("SYNT_MAJ")) {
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