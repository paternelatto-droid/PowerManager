package com.multiprocess.power_manager.Activity.Configuration;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.Adapter.ProfilAdapter;
import com.multiprocess.power_manager.ModelData.ProfilS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionProfil;
import com.multiprocess.power_manager.Utils.serviceUtils;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.multiprocess.power_manager.Utils.GlobalConstante;

import java.util.Objects;

public class ProfilActivity extends AppCompatActivity {

    private Handler handler = new Handler();
    TextView place_holder;
    ProgressBar progressBar;
    RecyclerView recyclerView_profil;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Register the BroadcastReceiver
        //initInternetBroadCast(ProfilActivity.this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil);


        Toolbar toolbar = findViewById(R.id.toolbar_profil);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        CollapsingToolbarLayout collapsingToolbarLayout = findViewById(R.id.collapsing_disease_detail);
        //collapsingToolbarLayout.setTitle("Profil");

        recyclerView_profil = findViewById(R.id.recyclerView_profil);
        progressBar = findViewById(R.id.progressbar_profil);
        place_holder = findViewById(R.id.placeholder_profil);


    }


    private void  chargerProfils(){
       // pDialog = serviceUtils.showProgressDialog(this,"Chargement de profil en cours...");
        //removeMessage(this,"0584090812");//deleted message
         StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, LinearLayoutManager.VERTICAL);
        new ProfilS.getProfil(this, new OnEventCollectionProfil() {
            @Override
            public void onSuccessResponse(ProfilS col) {
                //colProfils.clear();
                if (col.isEmpty()) {
                    place_holder.setVisibility(View.VISIBLE);
                }else {
                    GlobalConstante.colProfils = col;
                  recyclerView_profil.setLayoutManager(staggeredGridLayoutManager);
                    // recyclerView_profil.setLayoutManager(new LinearLayoutManager(ProfilActivity.this,LinearLayoutManager.VERTICAL,true));
                    ProfilAdapter  profilAdapter = new ProfilAdapter(ProfilActivity.this,col);
                    recyclerView_profil.setAdapter(profilAdapter);
                }

                Runnable r = new Runnable() {
                    @Override
                    public void run() {
                        progressBar.setVisibility(View.GONE);
                    }
                };
                handler.postDelayed(r, 500);
               /* if (pDialog.isShowing())
                    pDialog.dismiss();*/
            }

            @Override
            public void onErrorResponse(VolleyError col) {
                place_holder.setVisibility(View.VISIBLE);
                place_holder.setText("Une erreur c'est produite lors du chargement");

                Runnable r = new Runnable() {
                    @Override
                    public void run() {
                        progressBar.setVisibility(View.GONE);
                    }
                };
                handler.postDelayed(r, 500);
                serviceUtils.volleyError(ProfilActivity.this,col);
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

    @Override
    protected void onResume() {
        super.onResume();
        Log.v("onResume","onResume");
        chargerProfils();
    }

    @Override
    protected void onPause() {
        super.onPause();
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

        return super.onOptionsItemSelected(item);
    }


    @Override
    protected void onDestroy() {
        // Unregister the BroadcastReceiver when the activity is destroyed
       /* if (networkChangeReceiver != null) {
            unregisterReceiver(networkChangeReceiver);
        }*/
        super.onDestroy();
    }

}