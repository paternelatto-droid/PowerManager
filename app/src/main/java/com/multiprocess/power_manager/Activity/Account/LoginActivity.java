package com.multiprocess.power_manager.Activity.Account;

import static com.multiprocess.power_manager.Utils.GlobalConstante.op;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.MainActivity;
import com.multiprocess.power_manager.ModelData.OpAccessS;
import com.multiprocess.power_manager.ModelData.SocieteS;
import com.multiprocess.power_manager.ModelData.UtilisateurS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionOpAccess;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.PermissionUtility;
import com.multiprocess.power_manager.Utils.PreferenceManager;
import com.multiprocess.power_manager.Utils.serviceUtils;
import com.google.android.material.textfield.TextInputLayout;
import com.multiprocess.power_manager.Utils.GlobalConstante;
import com.multiprocess.power_manager.Utils.GlobalFunction;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class LoginActivity extends AppCompatActivity {

    private PermissionUtility permissionUtility;
    String signInEmail,signInPass;
    private PreferenceManager loginPref;
    private CheckBox rememberMe;
    TextView resetPassword;
    EditText edUsername;
    EditText edPassword;
    TextInputLayout containtUsername, containtPassword;
    Button btnConnexion;
    ProgressBar loginWait;
    ProgressDialog pDialog ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Register the BroadcastReceiver
       // initInternetBroadCast(LoginActivity.this);

        checkForSmsPermission();// Vérifiez permission.
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        /*if (!BASE_URL.contains("prod")){
            findViewById(R.id.icon_dev).setVisibility(View.VISIBLE);
        }*/

        init();
//************ Login bouton click ************

        BtnConnexion();

        reset();

    }

    void  init(){
        containtUsername = findViewById(R.id.containtUsername);
        containtPassword = findViewById(R.id.containtPassword);
        edUsername = findViewById(R.id.edUsername);
        edPassword = findViewById(R.id.edPassword);
        btnConnexion = findViewById(R.id.btLogin);
        resetPassword = findViewById(R.id.resetPassword);
        //loginWait = findViewById(R.id.loginWait);
        rememberMe=findViewById(R.id.remember_me_chk_box);
        rememberMe.setChecked(false);

// getting the data which is stored in shared preferences.
        loginPref=new PreferenceManager(this);
    }
    public void onLoginClick(View View){
        startActivity(new Intent(this,RegisterActivity.class));
        //overridePendingTransition(R.anim.slide_in_right,R.anim.stay);
    }

    private void reset(){
        resetPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LoginActivity.this, ResetPasswordActivity.class));
               }
        });
    }

    private void BtnConnexion(){
        btnConnexion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                signInEmail = edUsername.getText().toString().trim();
                signInPass = edPassword.getText().toString().trim();
                loginConnexion(signInEmail,signInPass, LoginActivity.this,rememberMe,loginPref);
            }
        });
    }


   void loginConnexion(String signInEmail, String signInPass, Activity activity, CheckBox rememberMe, PreferenceManager loginPref){
        if(!signInEmail.isEmpty() && (!signInPass.isEmpty())) {
            // appel de la méthode startLoadingDialog
             pDialog = serviceUtils.showProgressDialog(activity,"Connexion en cours...");
            try {
                new UtilisateurS.getToken(activity,signInEmail,
                        signInPass, new OnEventListener() {
                    @Override
                    public void onSuccess(Object object) {
                        JSONObject obj = null;
                        try {
                            obj = new JSONObject(object.toString());
                            if (object.toString().contains("access_token"))
                                GlobalConstante.sTOKEN_KEY = obj.getString("access_token");
                            if (!GlobalConstante.sTOKEN_KEY.isEmpty()){
                                if (rememberMe!=null)
                                    GlobalFunction.rememberCheck(rememberMe,loginPref,signInEmail,signInPass);
                                userConnect(signInEmail,activity); // login infos
                               /* if (pDialog.isShowing())
                                    pDialog.dismiss();*/
                            }else if (object.toString().contains("error")){
                               /**/ if (pDialog.isShowing())
                                    pDialog.dismiss();
                                // Log.d("Error", obj.getString("error"));
                                Toast.makeText(activity, GlobalConstante.sTOKEN_KEY = obj.getString("error"), Toast.LENGTH_LONG).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }

                    @Override
                    public void onSuccessObject(JSONObject object) {
                    }
                    @Override
                    public void onSuccessArray(JSONArray jsonArray) {
                    }

                    @Override
                    public void onError(VolleyError error) {
                      /**/  if (pDialog.isShowing())
                            pDialog.dismiss();
                        serviceUtils.volleyError(activity, error);

                    }
                });

            }catch (Exception e){
                Log.v("TAG","tokenException "+e.getMessage());

            }
        }
    }
    @SuppressLint("SuspiciousIndentation")
    void userConnect(String signInEmail, Activity activity){
        if (pDialog.isShowing())
            pDialog.dismiss();
          pDialog = serviceUtils.showProgressDialog(activity,"Chargement des infos utilisateur...");
        try {
            new UtilisateurS.getLogins(activity,signInEmail, new OnEventListener() {
                @Override
                public void onSuccess(Object object) {
                }

                @Override
                public void onSuccessObject(JSONObject object) {

                    //open next activity
                    if (GlobalConstante.op != null) {
                        chargerOpAccess(activity,op.getIdProfil());
                       // chargerSociete(activity);
                    }else{
                      /**/  if (pDialog.isShowing())
                            pDialog.dismiss();
                    }

                }

                @Override
                public void onSuccessArray(JSONArray jsonArray) {

                }

                @Override
                public void onError(VolleyError error) {
                    /**/if (pDialog.isShowing())
                        pDialog.dismiss();
                    serviceUtils.volleyError(activity, error);
                }

            });

        }catch (Exception e){
           /**/ if (pDialog.isShowing())
                pDialog.dismiss();
            Toast.makeText(activity, "Identifiants incorrect", Toast.LENGTH_LONG).show();
        }

    }

    private void chargerOpAccess(Activity activity,int idProfil){
        if (pDialog.isShowing())
            pDialog.dismiss();
        pDialog = serviceUtils.showProgressDialog(activity,"Chargement des autorisations utilisateur...");
        new OpAccessS.getOpaccess(activity, idProfil, new OnEventCollectionOpAccess() {
            @Override
            public void onSuccessResponse(OpAccessS col) {
                Log.v("xxxxcolOpAccess",String.valueOf(col.size()));
                chargerSociete(activity);
            }

            @Override
            public void onErrorResponse(VolleyError volleyError) {
                if (pDialog.isShowing())
                    pDialog.dismiss();
                serviceUtils.volleyError(activity, volleyError);
            }

            @Override
            public void onErrorResponse(Exception e) {
                if (pDialog.isShowing())
                    pDialog.dismiss();
                Toast.makeText(activity, e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

    }

    void chargerSociete(Activity activity){
        if (pDialog.isShowing())
            pDialog.dismiss();
        pDialog = serviceUtils.showProgressDialog(activity,"Chargement des paramètres de société...");
        new SocieteS.getSociete(activity, new OnEventListener() {

            @Override
            public void onSuccess(Object object) {
                activity.startActivity(new Intent(activity, MainActivity.class));
                activity.finish();
/**/
                if (pDialog.isShowing())
                    pDialog.dismiss();
            }

            @Override
            public void onSuccessObject(JSONObject object) {
            }

            @Override
            public void onSuccessArray(JSONArray jsonArray) {

            }

            @Override
            public void onError(VolleyError error) {
              /**/  if (pDialog.isShowing())
                    pDialog.dismiss();
                serviceUtils.volleyError(activity, error);
            }

        });
    }



// CHECK PERMISSION *****************************************************************

    /**
     * Checks whether the app has SMS permission.
     */
    private void checkForSmsPermission() {
        permissionUtility = new PermissionUtility(this, GlobalConstante.PERMISSIONS);
        if(permissionUtility.arePermissionsEnabled()){
            Log.d("TAG", "Permission granted 1");
        } else {
            permissionUtility.requestMultiplePermissions();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String permissions[], int[] grantResults) {
        // Pour le requestCode, vérifiez si l’autorisation a été accordée ou non.
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (permissionUtility.onRequestPermissionsResult(requestCode, permissions, grantResults)) {
            Log.d("TAG", "Permission granted 2");
        }
    }


    @Override
    protected void onDestroy() {
        // Unregister the BroadcastReceiver when the activity is destroyed
        /*if (networkChangeReceiver != null) {
            unregisterReceiver(networkChangeReceiver);
        }*/
        super.onDestroy();
    }

}