package com.multiprocess.power_manager.Activity.Account;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.ModelData.UtilisateurS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.serviceUtils;
import com.multiprocess.power_manager.Utils.GlobalFunction;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Objects;

public class ResetPasswordActivity extends AppCompatActivity {
    EditText edLogin;
    Button btReset;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Register the BroadcastReceiver
        //initInternetBroadCast(ResetPasswordActivity.this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);
        edLogin = findViewById(R.id.edLogin);
        btReset = findViewById(R.id.btReset);

       Toolbar toolbar = findViewById(R.id.toolbar_reset_pass);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);


        if (edLogin.getText().toString().trim().equals(""))
            btReset.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    GlobalFunction.pDialog = serviceUtils.showProgressDialog(ResetPasswordActivity.this,"Envoie du mail en cours...");
                    new UtilisateurS.getPasswordForget(ResetPasswordActivity.this , edLogin.getText().toString().trim(), new OnEventListener() {
                        @Override
                        public void onSuccess(Object object) {
                            startActivity(new Intent(ResetPasswordActivity.this,FinishedActivity.class));
                            overridePendingTransition(R.anim.slide_in_right,R.anim.stay);

                            if (GlobalFunction.pDialog.isShowing())
                                GlobalFunction.pDialog.dismiss();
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
                            serviceUtils.volleyError(ResetPasswordActivity.this, error);

                        }
                    });
                }
            });

    }

    public void onLoginClick(View View){
        startActivity(new Intent(this, LoginActivity.class));
        overridePendingTransition(R.anim.slide_in_right,R.anim.stay);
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
        // Unregister the BroadcastReceiver when the activity is destroyed
        //if (networkChangeReceiver != null) {
        //    unregisterReceiver(networkChangeReceiver);
       // }
        super.onDestroy();
    }
}