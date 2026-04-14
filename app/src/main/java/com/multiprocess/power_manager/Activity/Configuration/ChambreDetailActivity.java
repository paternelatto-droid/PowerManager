package com.multiprocess.power_manager.Activity.Configuration;

import static com.multiprocess.power_manager.Utils.GlobalFunction.operatorAccess;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.content.Intent;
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
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.Adapter.EquipementListAdapter;
import com.multiprocess.power_manager.ModelData.ChambreReserv;
import com.multiprocess.power_manager.ModelData.ChambreReservS;
import com.multiprocess.power_manager.ModelData.ChambreS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionChambreReserv;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.OnEvent.OnRefreshViewListner;
import com.multiprocess.power_manager.Utils.serviceUtils;
import com.multiprocess.power_manager.Utils.GlobalConstante;
import com.multiprocess.power_manager.Utils.GlobalFunction;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Objects;

public class ChambreDetailActivity extends AppCompatActivity  implements OnRefreshViewListner {
    ImageButton add_equipement;
    ChambreReserv oChambre = new ChambreReserv() ;
    ChambreReservS colEquipement = new ChambreReservS() ;
    RecyclerView rv_equipementContent;
    TextView place_holder,header_titre;
    ProgressBar progressBar;
    Toolbar toolbar;
    private Handler handler = new Handler();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
       // loadBunble();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chambre_detail);

        toolbar = findViewById(R.id.toolbar_chambre_detail);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        header_titre = findViewById(R.id.header_titre);
        rv_equipementContent = findViewById(R.id.rv_equipementContent);
        progressBar = findViewById(R.id.progressbar_chambre_detail);
        place_holder = findViewById(R.id.placeholder_chambre_detail);
        add_equipement = findViewById(R.id.add_equipement);


        if(!operatorAccess("CH_EQUIP")){
            add_equipement.setVisibility(View.GONE);
        }
        add_equipement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ChambreDetailActivity.this, AddUpdateEquipementActivity.class);
                intent.putExtra(GlobalConstante.CHAMBRE_OBJECT_KEY, oChambre);
                intent.putExtra("action", "AJO");
                startActivity(intent);
            }
        });

    }

    void loadBunble(){
        //chambre
        // receiving our object
        oChambre = (ChambreReserv) getIntent().getSerializableExtra(GlobalConstante.CHAMBRE_OBJECT_KEY);
    }

    void loadAllEquip(){
        new ChambreS.getChambresReserv(this, 0, new OnEventCollectionChambreReserv() {

            @Override
            public void onSuccessResponse(ChambreReservS col) {
                    loadEquipement(col);

            }

            @Override
            public void onErrorResponse(VolleyError volleyError) {

            }

            @Override
            public void onErrorResponse(Exception e) {

            }
        });
    }

    void loadEquipement(ChambreReservS col){

        header_titre.setText(oChambre.getNomCh());
        colEquipement.clear();
        for (int i = 0;i<col.size();i++){
            if (oChambre.getIdCh().equals(col.get(i).getIdChParent())){
                colEquipement.add(col.get(i));
            }

        }
        if (colEquipement.isEmpty()) {
            place_holder.setVisibility(View.VISIBLE);
        }else {
          rv_equipementContent.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.VERTICAL,true));
            EquipementListAdapter equipementListAdapter = new EquipementListAdapter(ChambreDetailActivity.this,colEquipement);
            rv_equipementContent.setAdapter(equipementListAdapter);
        }

        Runnable r = new Runnable() {
            @Override
            public void run() {
                progressBar.setVisibility(View.GONE);
            }
        };
        handler.postDelayed(r, 500);


    }


    @Override
    public boolean onPrepareOptionsMenu(@NonNull Menu menu) {
        super.onPrepareOptionsMenu(menu);
        MenuItem nav_add = menu.findItem(R.id.nav_add);
        if (nav_add!=null)
            nav_add.setVisible(false);

        if(operatorAccess("CH_MOD")){
            MenuItem nav_update = menu.findItem(R.id.nav_update);
            if (nav_update!=null)
                nav_update.setVisible(true);
        }

        if(operatorAccess("CH_SUP")){
            MenuItem nav_deleted = menu.findItem(R.id.nav_deleted);
            if (nav_deleted!=null)
                nav_deleted.setVisible(true);
        }

        return false;
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_action, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if(item.getItemId()==android.R.id.home)
        {
            finish();
        }
        if(item.getItemId()==R.id.nav_update)
        {
            Intent intent = new Intent(ChambreDetailActivity.this, AddUpdateChambreActivity.class);
            intent.putExtra(GlobalConstante.CHAMBRE_OBJECT_KEY, oChambre);
            intent.putExtra("action", "MAJ");
            startActivity(intent);
        }
        if(item.getItemId()==R.id.nav_deleted)
        {
            openDialogDeleted(oChambre);
        }

        return super.onOptionsItemSelected(item);
    }

    private void openDialogDeleted(ChambreReserv entity){
        final Dialog dialog=new Dialog(ChambreDetailActivity.this);
        dialog.setCancelable(false);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setContentView(R.layout.dialog_custom);
        TextView dialogTitle = dialog.findViewById(R.id.dialogTitle);
        dialogTitle.setText(entity.getNomCh());
        TextView dialogContent = dialog.findViewById(R.id.dialogContent);
        dialogContent.setText("Souhaitez vous supprimer l'appartement ? \nCela supprimera tous les équipements qui lui sont affiliés.");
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
                if (colEquipement.size()>0){
                    deletedAllEquip();
                }else {
                    deleteChambre(oChambre.getIdCh());
                }
                //removeItem(position);
                dialog.dismiss();

            }
        });
        dialog.show();

    }

    void deletedAllEquip(){
        GlobalFunction.pDialog = serviceUtils.showProgressDialog(ChambreDetailActivity.this,"Suppression des équipements en cours...");
        for (ChambreReserv o: colEquipement){
            new ChambreS.deleteChambre(ChambreDetailActivity.this, o.getIdCh(), new OnEventListener() {
                @Override
                public void onSuccess(Object object) {

                    if (GlobalFunction.pDialog.isShowing())
                        GlobalFunction.pDialog.dismiss();

                    deleteChambre(oChambre.getIdCh());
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

                    serviceUtils.volleyError(ChambreDetailActivity.this, error);

                }
            });
        }
    }

    private void deleteChambre( int id){
        GlobalFunction.pDialog = serviceUtils.showProgressDialog(ChambreDetailActivity.this,"Suppression en cours...");
        new ChambreS.deleteChambre(ChambreDetailActivity.this, id, new OnEventListener() {
            @Override
            public void onSuccess(Object object) {

                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();

                Toast.makeText(ChambreDetailActivity.this, "Suppression éffectuez avec succès" , Toast.LENGTH_LONG).show();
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

                serviceUtils.volleyError(ChambreDetailActivity.this, error);

            }
        });
    }


    @Override
    protected void onDestroy() {
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(this);
        SharedPreferences.Editor editor = preferences.edit();
        editor.clear();
        editor.commit();

        super.onDestroy();
    }

    @Override
    protected void onResume() {
        loadBunble();
        super.onResume();
        loadAllEquip();
    }

    @Override
    public void refreshView() {
        recreate();
    }
}