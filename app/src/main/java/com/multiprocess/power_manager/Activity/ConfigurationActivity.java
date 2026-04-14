package com.multiprocess.power_manager.Activity;

import static com.multiprocess.power_manager.Utils.GlobalFunction.operatorAccess;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import com.multiprocess.power_manager.Activity.Configuration.ChambreActivity;
import com.multiprocess.power_manager.Activity.Configuration.ModuleActivity;
import com.multiprocess.power_manager.Activity.Configuration.ProfilActivity;
import com.multiprocess.power_manager.Activity.Configuration.SyntaxeActivity;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.GlobalConstante;

import java.util.Objects;

public class ConfigurationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Register the BroadcastReceiver
       // initInternetBroadCast(ConfigurationActivity.this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_configuration);


        Toolbar toolbar = findViewById(R.id.toolbar_config);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

       TextView nbre_chambre = findViewById(R.id.nbre_chambre);
        nbre_chambre.setText(GlobalConstante._nbreChambre+" Chambre(s)");
        openProfil();
        openModule();
        openSyntaxe();
        openChambre();
    }

    void openProfil(){

        if(!operatorAccess("LT_UTIL")){
            findViewById(R.id.openProfil).setVisibility(View.GONE);
        }else {
            findViewById(R.id.openProfil).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ConfigurationActivity.this, ProfilActivity.class);
                    startActivity(intent);
                }
            });
        }
    }
    void openModule(){
        if(!operatorAccess("LT_MODULE")){
            findViewById(R.id.openModule).setVisibility(View.GONE);
        }else {
            findViewById(R.id.openModule).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ConfigurationActivity.this, ModuleActivity.class);
                    startActivity(intent);
                }
            });
        }
    }
    void openSyntaxe(){
        if(!operatorAccess("LT_SYNT")){
            findViewById(R.id.openSyntaxe).setVisibility(View.GONE);
        }else {
            findViewById(R.id.openSyntaxe).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ConfigurationActivity.this, SyntaxeActivity.class);
                    startActivity(intent);
                }
            });
        }

    }
    void openChambre(){
        if(!operatorAccess("LT_CH")){
            findViewById(R.id.openListeChambre).setVisibility(View.GONE);
        }else {
            findViewById(R.id.openListeChambre).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ConfigurationActivity.this, ChambreActivity.class);
                    startActivity(intent);
                }
            });
        }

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
       // if (networkChangeReceiver != null) {
       //     unregisterReceiver(networkChangeReceiver);
       // }
        super.onDestroy();
    }
}