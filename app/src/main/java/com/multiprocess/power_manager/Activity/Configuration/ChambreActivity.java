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
import com.multiprocess.power_manager.Adapter.ChambreListeAdapter;
import com.multiprocess.power_manager.ModelData.ChambreReservS;
import com.multiprocess.power_manager.ModelData.ChambreS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionChambreReserv;
import com.multiprocess.power_manager.Utils.serviceUtils;
import com.multiprocess.power_manager.Utils.GlobalConstante;

import java.util.Objects;

public class ChambreActivity extends AppCompatActivity {

    private Handler handler = new Handler();
    TextView place_holder;
    ProgressBar progressBar;
    RecyclerView mRecyclerView;
    ChambreListeAdapter chambreListeAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chambre);

        Toolbar toolbar = findViewById(R.id.toolbar_chambre_liste);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        mRecyclerView = findViewById(R.id.recyclerView_chambre_liste);
        progressBar = findViewById(R.id.progressbar_chambre_liste);
        place_holder = findViewById(R.id.placeholder_chambre_liste);
    }

    private  void  chargerChambres(){
        new ChambreS.getChambres(ChambreActivity.this,"O", new OnEventCollectionChambreReserv() {

            @Override
            public void onSuccessResponse(ChambreReservS col) {
                GlobalConstante._nbreChambre = col.size();
                if (col.isEmpty()) {
                    place_holder.setVisibility(View.VISIBLE);
                }else {
                    mRecyclerView.setLayoutManager(new LinearLayoutManager(ChambreActivity.this,LinearLayoutManager.VERTICAL,true));
                    chambreListeAdapter = new ChambreListeAdapter(ChambreActivity.this,col);
                    mRecyclerView.setAdapter(chambreListeAdapter);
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
                serviceUtils.volleyError(ChambreActivity.this, col);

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
        chargerChambres();
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_action, menu);
        return true;
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        if(operatorAccess("CH_AJO")){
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
            Intent intent = new Intent(ChambreActivity.this, AddUpdateChambreActivity.class);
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