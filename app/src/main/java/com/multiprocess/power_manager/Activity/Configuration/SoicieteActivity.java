package com.multiprocess.power_manager.Activity.Configuration;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.ModelData.SocieteS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.ImageSVG.SvgLoaderTask;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.serviceUtils;
import com.multiprocess.power_manager.Utils.GlobalConstante;
import com.multiprocess.power_manager.Utils.GlobalFunction;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Objects;

public class SoicieteActivity extends AppCompatActivity {
    Toolbar toolbar;
    private static final int CODE_REQUETE_DOSSIER = 2; // ou toute autre valeur que vous préférez
    EditText
            societe_name, societe_mobile,societe_ville,societe_fixe,
            societe_wattSapp,societe_mail, societe_rec,societe_filePath;

    String imageLogoString;
    String svgString;
    Uri fileUri;
    Button societe_btnChoose,bs_updateSociete;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_soiciete);

        toolbar = findViewById(R.id.toolbar_societe);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        init();

        societe_btnChoose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onSelectImageClick(v);
            }
        });

        bs_updateSociete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (isValid()){
                    GlobalFunction.pDialog = serviceUtils.showProgressDialog(SoicieteActivity.this,"Mise à jour en cours...");
                    new SocieteS.putSociete(SoicieteActivity.this, GlobalConstante.so.getIdSociete(), societe_name.getText().toString().trim(),
                            societe_fixe.getText().toString().trim(), societe_mobile.getText().toString().trim(),
                            societe_wattSapp.getText().toString().trim(),svgString , societe_mail.getText().toString().trim(),
                            societe_ville.getText().toString().trim(), societe_rec.getText().toString().trim(), new OnEventListener() {
                        @Override
                        public void onSuccess(Object object) {
                            if (GlobalFunction.pDialog.isShowing())
                                GlobalFunction.pDialog.dismiss();

                            //updateData(position);
                            Toast.makeText(SoicieteActivity.this, "Mise à jour effectué avec succès", Toast.LENGTH_LONG).show();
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
                            serviceUtils.volleyError(SoicieteActivity.this,error);
                        }
                    });
                }
            }
        });
    }

    void init(){
        societe_name = findViewById(R.id.societe_name);
        societe_filePath = findViewById(R.id.societe_filePath);
        societe_btnChoose = findViewById(R.id.societe_btnChoose);
        societe_ville = findViewById(R.id.societe_ville);
        societe_mobile = findViewById(R.id.societe_mobile);
        societe_fixe = findViewById(R.id.societe_fixe);
        societe_wattSapp = findViewById(R.id.societe_wattSapp);
        societe_mail = findViewById(R.id.societe_mail);
        societe_rec = findViewById(R.id.societe_rec);
        bs_updateSociete = findViewById(R.id.btSave);

        societe_name.setText(GlobalConstante.so.getNomSociete());
        societe_ville.setText(GlobalConstante.so.getVille());
        societe_mobile.setText(GlobalConstante.so.getContactMobile());
        societe_fixe.setText(GlobalConstante.so.getContactFixe());
        societe_wattSapp.setText(GlobalConstante.so.getContactWhat());
        societe_mail.setText(GlobalConstante.so.getEmail());
        societe_rec.setText(GlobalConstante.so.getRegistreCom());
        svgString = GlobalConstante.so.getImgLogo();

    }

    public boolean isValid(){
        return !societe_name.getText().toString().isEmpty() && !societe_ville.getText().toString().isEmpty() &&
                !societe_mobile.getText().toString().trim().isEmpty() && !societe_wattSapp.getText().toString().trim().isEmpty();
    }


    public void onSelectImageClick(View view) {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("*/*"); // Tous les types de fichiers
        startActivityForResult(intent, CODE_REQUETE_DOSSIER);
    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == CODE_REQUETE_DOSSIER && resultCode == RESULT_OK && data != null) {
            // Gérer l'URI de l'image sélectionnée ici
            fileUri = data.getData();
            // Mettre à jour l'ImageView avec l'image sélectionnée
            if (fileUri != null) {
                societe_filePath.setText(String.valueOf(fileUri));
            }
        }
        SvgLoaderTask loaderTask = new SvgLoaderTask(this, fileUri, new SvgLoaderTask.SvgLoadListener() {
            @Override
            public void onSvgLoadComplete(String svgCode) {
                if (svgCode != null) {
                    Log.v("SVG Code", svgCode);
                    svgString = svgCode;
                } else {
                    Log.v("SVG Code", "Erreur lors du chargement du fichier SVG");
                    //  Toast.makeText(EditSociete.this, "Erreur lors du chargement du fichier SVG", Toast.LENGTH_SHORT).show();
                }
            }
        });
        loaderTask.execute();
    }



    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if(item.getItemId()==android.R.id.home)
        {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }

}