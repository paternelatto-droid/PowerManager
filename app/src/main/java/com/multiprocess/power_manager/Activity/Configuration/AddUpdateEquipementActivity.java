package com.multiprocess.power_manager.Activity.Configuration;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.Dialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.multiprocess.power_manager.ModelData.ChambreReserv;
import com.multiprocess.power_manager.R;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.multiprocess.power_manager.Utils.GlobalAction;
import com.multiprocess.power_manager.Utils.GlobalConstante;
import com.multiprocess.power_manager.Utils.GlobalFunction;

import java.util.Objects;

public class AddUpdateEquipementActivity extends AppCompatActivity {
    EditText equipement_libelle,equipement_syntaxe,equipement_module,equipement_type;
    Button btSave;
    Toolbar toolbar;
    ChambreReserv oChambre;
    ChambreReserv oEquip;
    ImageView themeImage;
    CollapsingToolbarLayout collapsing_equipement;
    Spinner spinnerModule,spinnerSyntaxe,spinnerTypeEquip;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        loadBunble();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_equipement);

        toolbar = findViewById(R.id.toolbar_aquip);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        themeImage = findViewById(R.id.image_equipement);
        equipement_libelle = findViewById(R.id.equipement_libelle);
        equipement_syntaxe = findViewById(R.id.equipement_syntaxe);
        equipement_module = findViewById(R.id.equipement_module);
        equipement_type = findViewById(R.id.equipement_type);
        spinnerModule = findViewById(R.id.spinnerModule);
        spinnerSyntaxe = findViewById(R.id.spinnerSyntaxe);
        spinnerTypeEquip = findViewById(R.id.spinnerTypeEquip);
        collapsing_equipement = findViewById(R.id.collapsing_equipement);
        btSave = findViewById(R.id.btSave);

/*
        switch (oChambre.getDescription()) {
            case "0":
                themeImage.setImageResource(R.drawable.asset_bg_paleblue);
                break;
            case "1":
                themeImage.setImageResource(R.drawable.asset_bg_green);

                break;
            case "2":
                themeImage.setImageResource(R.drawable.asset_bg_yellow);

                break;
            case "3":
                themeImage.setImageResource(R.drawable.asset_bg_abidjan);

                break;
            case "4":
                themeImage.setImageResource(R.drawable.asset_bg_basilique);

                break;
            case "5":
                themeImage.setImageResource(R.drawable.asset_bg_yellow);
                break;

        }
*/

        if (getIntent().getStringExtra("action").equals("MAJ")){
            //collapsing_equipement.setTitle(" Pour " +oChambre.getNomCh());
            equipement_libelle.setText(oEquip.getNomCh());
            GlobalAction.chargerModule_Syntaxe(AddUpdateEquipementActivity.this,equipement_module,spinnerModule,equipement_syntaxe,spinnerSyntaxe,oEquip.getIdMod(),oEquip.getIdSyntaxe(),"MAJ");
            // GlobalAction.chargerSyntaxe(AddUpdateEquipementActivity.this,equipement_syntaxe,spinnerSyntaxe,oEquip.getIdSyntaxe(),"MAJ");
           // GlobalAction.chargerModule(AddUpdateEquipementActivity.this,equipement_module,spinnerModule,oEquip.getIdMod(),"MAJ");
            GlobalAction.chargerTypeEquip(AddUpdateEquipementActivity.this,equipement_type,spinnerTypeEquip,oEquip.getIdEquip(),"MAJ");

        }else{
            GlobalAction.chargerModule_Syntaxe(AddUpdateEquipementActivity.this,equipement_module,spinnerModule,equipement_syntaxe,spinnerSyntaxe,0,"","AJO");
            //GlobalAction.chargerSyntaxe(AddUpdateEquipementActivity.this,equipement_syntaxe,spinnerSyntaxe,"","AJO");
            //GlobalAction.chargerModule(AddUpdateEquipementActivity.this,equipement_module,spinnerModule,0,"AJO");
            GlobalAction.chargerTypeEquip(AddUpdateEquipementActivity.this,equipement_type,spinnerTypeEquip,0,"AJO");
        }

        equipement_module.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                spinnerModule.performClick();
            }
        });

        equipement_syntaxe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                spinnerSyntaxe.performClick();
            }
        });
        equipement_type.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                spinnerTypeEquip.performClick();
            }
        });

        btSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isValid()) {
                    openDialog();
                }else {
                    Toast.makeText(AddUpdateEquipementActivity.this, "Champs obligatoire", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    public boolean isValid(){
        return !equipement_libelle.getText().toString().isEmpty() && !equipement_syntaxe.getText().toString().isEmpty()
                && !equipement_module.getText().toString().trim().isEmpty() && !equipement_type.getText().toString().trim().isEmpty();
    }

    private void openDialog(){
        final Dialog dialog=new Dialog(AddUpdateEquipementActivity.this);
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
                    GlobalAction.updateChambre(AddUpdateEquipementActivity.this, GlobalConstante._spinEquip,oEquip.getIdChParent(),equipement_libelle,"",oEquip.getIdCh(), GlobalFunction.now(), GlobalFunction.now());
                }else{
                    GlobalAction.saveChambre(AddUpdateEquipementActivity.this, GlobalConstante._spinEquip,oChambre.getIdCh(),equipement_libelle,"");
                }
                dialog.dismiss();
            }
        });
        dialog.show();

    }

    @Override
    protected void onResume() {
        super.onResume();

    }

    void loadBunble(){
        //chambre
        // receiving our object
        oChambre = (ChambreReserv) getIntent().getSerializableExtra(GlobalConstante.CHAMBRE_OBJECT_KEY);
        oEquip = (ChambreReserv) getIntent().getSerializableExtra(GlobalConstante.EQUIPEMENT_OBJECT_KEY);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if(item.getItemId()==android.R.id.home)
        {
            finish();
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