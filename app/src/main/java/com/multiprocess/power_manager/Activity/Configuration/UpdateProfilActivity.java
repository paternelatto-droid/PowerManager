package com.multiprocess.power_manager.Activity.Configuration;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.ModelData.UtilisateurS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.GlobalConstante;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.serviceUtils;
import com.multiprocess.power_manager.Utils.GlobalFunction;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Objects;

public class UpdateProfilActivity extends AppCompatActivity {
    EditText user_update_name,user_update_prenom,user_update_login,user_update_phone;
    Button btSave;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_profil);

        Toolbar toolbar = findViewById(R.id.toolbar_update_profil);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        init();

            btSave.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (isValid()){
                    GlobalFunction.pDialog = serviceUtils.showProgressDialog(UpdateProfilActivity.this,"Mise à jour en cours...");
                    new UtilisateurS.putUser(UpdateProfilActivity.this, GlobalConstante.op.getIdUtil(),
                            user_update_name.getText().toString().trim(), user_update_prenom.getText().toString().trim(),
                            GlobalConstante.op.getMotDePasse(), user_update_phone.getText().toString().trim(), GlobalConstante.op.getIdProfil(), user_update_login.getText().toString().trim(),
                            user_update_login.getText().toString().trim(), GlobalConstante.op.getActif(), new OnEventListener() {
                        @Override
                        public void onSuccess(Object object) {
                            if (GlobalFunction.pDialog.isShowing())
                                GlobalFunction.pDialog.dismiss();

                            Toast.makeText(UpdateProfilActivity.this, "Modification éffectuez avec succès" , Toast.LENGTH_LONG).show();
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

                            serviceUtils.volleyError(UpdateProfilActivity.this, error);

                        }
                    });

                }
                }
            });


    }

    void init(){
        user_update_name = findViewById(R.id.user_update_name);
        user_update_prenom =findViewById(R.id.user_update_prenom);
        user_update_login = findViewById(R.id.user_update_login);
        user_update_phone = findViewById(R.id.user_update_phone);
        btSave = findViewById(R.id.btSave);

        user_update_name.setText(GlobalConstante.op.getNomUtil());
        user_update_prenom.setText(GlobalConstante.op.getPrenomUtil());
        user_update_login.setText(GlobalConstante.op.getLogin());
        user_update_phone.setText(GlobalConstante.op.getNumTel());

    }


    public boolean isValid(){
        return !user_update_name.getText().toString().isEmpty() &&
                !user_update_prenom.getText().toString().isEmpty() &&
                !user_update_login.getText().toString().trim().isEmpty() &&
                !user_update_phone.getText().toString().trim().isEmpty();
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