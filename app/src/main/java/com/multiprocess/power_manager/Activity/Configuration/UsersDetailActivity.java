package com.multiprocess.power_manager.Activity.Configuration;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.Adapter.SpinnerAdapterProfil;
import com.multiprocess.power_manager.ModelData.UtilisateurS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.serviceUtils;
import com.multiprocess.power_manager.Utils.GlobalConstante;
import com.multiprocess.power_manager.Utils.GlobalFunction;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class UsersDetailActivity extends AppCompatActivity {
String _statutValue;
int _profilValue;
    EditText editTextStatut;
    EditText user_detail_profil;
    Spinner spinner,spinnerProfil;
    int profilID,idUtil;
    Button btLogin;
    Toolbar toolbar;
    TextView user_detail_name,user_detail_email;
    String user_email, user_name,user_prenom,user_motDePasse,user_login,
            user_numero,etatActif;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Register the BroadcastReceiver
       // initInternetBroadCast(UsersDetailActivity.this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_users_detail);

        user_name = getIntent().getStringExtra("user_name");
        user_prenom = getIntent().getStringExtra("user_prenom");
        user_email = getIntent().getStringExtra("user_email");
        user_login = getIntent().getStringExtra("user_login");
        user_numero = getIntent().getStringExtra("user_numero");
        idUtil = getIntent().getIntExtra("idUtil",0);
        user_motDePasse = getIntent().getStringExtra("user_motDePasse");
         profilID = getIntent().getIntExtra("profilID",0);
        etatActif = getIntent().getStringExtra("etatActif");

        toolbar = findViewById(R.id.toolbar_user_detail);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        user_detail_name = findViewById(R.id.user_detail_name);
        user_detail_email = findViewById(R.id.user_detail_email);
        spinner = findViewById(R.id.spinnerStatut);
        spinnerProfil = findViewById(R.id.spinnerProfil);
       user_detail_profil = findViewById(R.id.user_detail_profil);
        editTextStatut = findViewById(R.id.user_detail_statut);
        btLogin = findViewById(R.id.btLogin);

        user_detail_name.setText(user_name+" "+user_prenom);
        user_detail_email.setText(user_login);

        spinnerEtat();
        spinnerProfil();

        user_detail_profil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                spinnerProfil.performClick();
            }
        });

        editTextStatut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                spinner.performClick();
            }
        });

        btLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activeUser();
            }
        });

    }

    private void spinnerEtat() {
        List<String> listStatut = new ArrayList<>();
        listStatut.add("Actif");
        listStatut.add("Inactif");


        ArrayAdapter ad = new ArrayAdapter(this,
                android.R.layout.simple_spinner_item,
                listStatut);
        ad.setDropDownViewResource(
                android.R.layout
                        .simple_spinner_dropdown_item);

        spinner.setAdapter(ad);
        if (etatActif.equals("O"))
            spinner.setSelection(0);
        else
            spinner.setSelection(1);


        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Vous pouvez utiliser 'position' pour savoir quelle option a été sélectionnée
                String selectedOption = listStatut.get(position);
                if (Objects.equals(selectedOption, "Inactif")) {
                    _statutValue = "N";
                } else if (Objects.equals(selectedOption, "Actif")) {
                    _statutValue = "O";
                }

                editTextStatut.setText(selectedOption);

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Méthode appelée lorsqu'aucune option n'est sélectionnée
            }
        });
    }
    private void spinnerProfil() {

        SpinnerAdapterProfil spinnerAdapterProfil = new SpinnerAdapterProfil(UsersDetailActivity.this,android.R.layout.simple_spinner_item, GlobalConstante.colProfils);
        ArrayAdapter ad = new ArrayAdapter(this,
                android.R.layout.simple_spinner_item,
                GlobalConstante.colProfils);
        spinnerAdapterProfil.setDropDownViewResource(
                android.R.layout
                        .simple_spinner_dropdown_item);

        spinnerProfil.setAdapter(spinnerAdapterProfil);
        for(int i = 0; i < spinnerProfil.getCount(); i++){
            if(GlobalConstante.colProfils.get(i).getIdProfil().equals(profilID)){
                spinnerProfil.setSelection(i);
                break;
            }
        }
        spinnerProfil.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Vous pouvez utiliser 'position' pour savoir quelle option a été sélectionnée
                String selectedOption = GlobalConstante.colProfils.get(position).getLibelle();
                _profilValue = GlobalConstante.colProfils.get(position).getIdProfil();

                user_detail_profil.setText(selectedOption);

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Méthode appelée lorsqu'aucune option n'est sélectionnée
            }
        });
    }

    private void activeUser() {
        GlobalFunction.pDialog = serviceUtils.showProgressDialog(this,"Enregistrement en cours...");
        JSONObject params = new JSONObject();
        try {
            params.put("idUtil", idUtil); // Assurez-vous d'avoir l'ID de l'utilisateur à mettre à jour
            params.put("idProfil", _profilValue);
            params.put("nomUtil", user_name);
            params.put("prenomUtil", user_prenom);
            params.put("motDePasse", user_motDePasse);
            params.put("adresseMail", user_email);
            params.put("login", user_login);
            params.put("numTel", user_numero);
            params.put("actif", _statutValue);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        // Utilisation de la méthode putUser pour mettre à jour l'utilisateur
        new UtilisateurS.putUser(UsersDetailActivity.this, idUtil, user_name, user_prenom, user_motDePasse, user_numero, _profilValue, user_email, user_login, _statutValue, new OnEventListener() {

            @Override
            public void onSuccess(Object object) {
                if (GlobalFunction.pDialog.isShowing())
                    GlobalFunction.pDialog.dismiss();
                Toast.makeText(UsersDetailActivity.this, "Sauvegarder avec succes", Toast.LENGTH_LONG).show();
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
                // Gérer l'erreur lors de la mise à jour
                serviceUtils.volleyError(UsersDetailActivity.this, error);
            }
        });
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

            // Unregister the BroadcastReceiver when the activity is destroyed
         /*   if (networkChangeReceiver != null) {
                unregisterReceiver(networkChangeReceiver);
            }*/
        super.onDestroy();
    }

}