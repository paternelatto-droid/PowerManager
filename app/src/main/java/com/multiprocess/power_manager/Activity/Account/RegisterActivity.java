package com.multiprocess.power_manager.Activity.Account;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.ModelData.UtilisateurS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.GlobalFunction;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.serviceUtils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class RegisterActivity extends AppCompatActivity {
    EditText editTextName,editTextPrenom,editTextPhone,editTextLogin,editTextPassword,editTextConfirmPassword;
    Button button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Register the BroadcastReceiver
       // initInternetBroadCast(RegisterActivity.this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        init();

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!editTextName.getText().toString().trim().isEmpty() &&
                        !editTextLogin.getText().toString().isEmpty() &&
                        !editTextPhone.getText().toString().isEmpty() &&
                        !editTextPassword.getText().toString().trim().isEmpty()
                ){
                    if (editTextPassword.getText().toString().trim().equals(editTextConfirmPassword.getText().toString().trim())){
                        saveUtils();
                    }else{
                        Toast.makeText(RegisterActivity.this, "Les mots de passe ne concorde pas. \n Veuillez réesseyer svp", Toast.LENGTH_LONG).show();
                    }
                }else{
                    Toast.makeText(RegisterActivity.this, "Veuillez renseigner tous les champs svp!", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    void init(){
        editTextName = findViewById(R.id.editTextName);
        editTextPrenom = findViewById(R.id.editTextPrenom);
        // editTextEmail = findViewById(R.id.editTextEmail);
        editTextPhone = findViewById(R.id.editTextPhone);
        editTextLogin = findViewById(R.id.editTextLogin);
        editTextPassword = findViewById(R.id.editTextPassword);
        editTextConfirmPassword = findViewById(R.id.editTextConfirmPassword);
        button = findViewById(R.id.cirRegisterButton);

    }

    public void onLoginClick(View view){
        startActivity(new Intent(this,LoginActivity.class));
       // overridePendingTransition(R.anim.slide_in_left,android.R.anim.slide_out_right);
    }


    public void saveUtils () {
        JSONObject params = new JSONObject();
        GlobalFunction.pDialog = serviceUtils.showProgressDialog(RegisterActivity.this,"Inscription en cours...");

        try {
            params.put("idUtil", 0);
            params.put("nomUtil", editTextName.getText().toString().trim());
            params.put("prenomUtil", editTextPrenom.getText().toString().trim());
            params.put("motDePasse", editTextPassword.getText().toString().trim());
            params.put("numTel", editTextPhone.getText().toString().trim());
            params.put("idProfil", 0);
            params.put("adresseMail", editTextLogin.getText().toString().trim());
            params.put("login", editTextLogin.getText().toString().trim());
            params.put("tokenInitPassword", "");
            params.put("actif", "N");
        } catch (JSONException e) {
            e.printStackTrace();
            //Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
        }

        new UtilisateurS.postUser(this, editTextName.getText().toString().trim(),editTextPrenom.getText().toString().trim(),editTextPassword.getText().toString().trim(),editTextPhone.getText().toString().trim(),"",editTextLogin.getText().toString().trim(), new OnEventListener() {
            @Override
            public void onSuccess(Object object) {
                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();

                //clear label
                /*editTextName.setText("");
                editTextPrenom.setText("");
                editTextPassword.setText("");
                editTextPhone.setText("");
                editTextEmail.setText("");
                editTextLogin.setText("");*/

                Toast.makeText(RegisterActivity.this, "Inscription reussi !\n En attente de validation", Toast.LENGTH_LONG).show();

                startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                overridePendingTransition(R.anim.slide_in_right,R.anim.stay);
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

                serviceUtils.volleyError(RegisterActivity.this, error);
            }
        });
    }

    @Override
    protected void onDestroy() {
        // Unregister the BroadcastReceiver when the activity is destroyed
       // if (networkChangeReceiver != null) {
        //    unregisterReceiver(networkChangeReceiver);
        //}
        super.onDestroy();
    }
}