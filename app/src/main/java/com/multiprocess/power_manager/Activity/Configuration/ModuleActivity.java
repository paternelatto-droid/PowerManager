package com.multiprocess.power_manager.Activity.Configuration;

import static com.multiprocess.power_manager.Utils.GlobalFunction.operatorAccess;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.Adapter.ModuleAdapter;
import com.multiprocess.power_manager.ModelData.ModuleGsmS;
import com.multiprocess.power_manager.ModelData.TypeTraitementS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.GlobalConstante;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionModuleSms;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionTypeTraitement;
import com.multiprocess.power_manager.Utils.serviceUtils;

import java.util.Objects;

public class ModuleActivity extends AppCompatActivity {

    private Handler handler = new Handler();
    TextView place_holder;
    ProgressBar progressBar;
    RecyclerView recyclerView_module;
    ModuleAdapter moduleAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_module);

        Toolbar toolbar = findViewById(R.id.toolbar_module);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        recyclerView_module = findViewById(R.id.recyclerView_module);
        progressBar = findViewById(R.id.progressbar_module);
        place_holder = findViewById(R.id.placeholder_module);

    }

    private void chargerModuleGSM(){
        new ModuleGsmS.getModuleGSM(ModuleActivity.this, new OnEventCollectionModuleSms() {

            @Override
            public void onSuccessResponse(ModuleGsmS col) {
                //colModuleGSM = col;

                if (col.isEmpty()) {
                    place_holder.setVisibility(View.VISIBLE);
                }else {
                    moduleAdapter = new ModuleAdapter(ModuleActivity.this,col);
                    recyclerView_module.setLayoutManager(new LinearLayoutManager(ModuleActivity.this));
                    recyclerView_module.setAdapter(moduleAdapter);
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
            public void onErrorResponse(VolleyError volleyError) {
                place_holder.setVisibility(View.VISIBLE);
                place_holder.setText("Une erreur c'est produite lors du chargement");

                Runnable r = new Runnable() {
                    @Override
                    public void run() {
                        progressBar.setVisibility(View.GONE);
                    }
                };
                handler.postDelayed(r, 500);
                serviceUtils.volleyError(ModuleActivity.this, volleyError);

            }

            @Override
            public void onErrorResponse(Exception e) {
                place_holder.setVisibility(View.VISIBLE);
                place_holder.setText("Une exeption non gérée c'est produite !!!");

                Runnable r = new Runnable() {
                    @Override
                    public void run() {
                        progressBar.setVisibility(View.GONE);
                    }
                };
                handler.postDelayed(r, 500);
            }
        });
    }

    private void  chargerTypeTraitement(){
       new TypeTraitementS.getTypeTraitement(this, new OnEventCollectionTypeTraitement() {
            @Override
            public void onSuccessResponse(TypeTraitementS col) {
                //colTypeTraitementS.clear();
                if (col.isEmpty()) {
                    // place_holder.setVisibility(View.VISIBLE);
                }else {
                    GlobalConstante.colTypeTraitement = col;
                }

            }

            @Override
            public void onErrorResponse(VolleyError col) {

            }

            @Override
            public void onErrorResponse(Exception e) {
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        chargerModuleGSM();
        chargerTypeTraitement();
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_action, menu);
        return true;
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        if(operatorAccess("MODULE_MAJ")){
            MenuItem nav_add = menu.findItem(R.id.nav_add);
            if (nav_add!=null)
                nav_add.setVisible(true);
        }
        return false;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if(item.getItemId()==android.R.id.home)
        {
            finish();
        }
        if(item.getItemId()==R.id.nav_add)
        {
            Intent intent = new Intent(ModuleActivity.this, ModuleDetailActivity.class);
            intent.putExtra("action", "AJO");
            startActivity(intent);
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