package com.multiprocess.power_manager.Activity.Configuration;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.Adapter.UtilisateurAdapter;
import com.multiprocess.power_manager.ModelData.UtilisateurS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionUser;
import com.google.android.material.appbar.CollapsingToolbarLayout;

import java.util.Objects;

public class UsersActivity extends AppCompatActivity {

    private Handler handler = new Handler();
    TextView place_holder;
    ProgressBar progressBar;
    RecyclerView mRecyclerView;
    ImageView image_top_user;
    int profilID,currentColor;
    UtilisateurS colUser = new UtilisateurS();
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
       super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_users);

       String profil_Name = getIntent().getStringExtra("profil_name");
       currentColor = getIntent().getIntExtra("currentColor",0);
       profilID = getIntent().getIntExtra("profilID",0);

        toolbar = findViewById(R.id.toolbar_utilisateur);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        CollapsingToolbarLayout collapsingToolbarLayout = findViewById(R.id.collapsing_user);
        collapsingToolbarLayout.setTitle(profil_Name);

        mRecyclerView = findViewById(R.id.recyclerView_users);
        progressBar = findViewById(R.id.progressbar_user);
        place_holder = findViewById(R.id.placeholder_user);
        image_top_user = findViewById(R.id.image_top_user);
        image_top_user.setBackgroundColor(currentColor);

    }

    @Override
    protected void onResume() {
        super.onResume();
        chargerUsers();
    }

    private void chargerUsers(){
       // pDialog = showProgressDialog(getActivity(),"Chargement en cours...");
        new UtilisateurS.getUser(UsersActivity.this, new OnEventCollectionUser() {
            @Override
            public void onSuccessResponse(UtilisateurS col) {
                colUser.clear();
                for (int i = 0;i<col.size();i++){
                    Log.v("profilID",String.valueOf(profilID));
                    if (col.get(i).getIdProfil() == profilID){
                        colUser.add(col.get(i));
                    }
                }


                Runnable r = new Runnable() {
                    @Override
                    public void run() {

                        if (colUser.isEmpty()) {
                            place_holder.setVisibility(View.VISIBLE);
                        }else {
                            UtilisateurAdapter utilisateurAdapter = new UtilisateurAdapter(UsersActivity.this, colUser);
                            mRecyclerView.setLayoutManager(new LinearLayoutManager(UsersActivity.this, LinearLayoutManager.VERTICAL, true));
                            mRecyclerView.setAdapter(utilisateurAdapter);
                        }
                        progressBar.setVisibility(View.GONE);

                        toolbar.setSubtitle(colUser.size()+" utilisateur(s)");
                    }
                };
                handler.postDelayed(r, 500);

            }

            @Override
            public void onErrorResponse(VolleyError volleyError) {
                place_holder.setVisibility(View.VISIBLE);
                place_holder.setText(volleyError.getMessage());

                Runnable r = new Runnable() {
                    @Override
                    public void run() {
                        progressBar.setVisibility(View.GONE);
                    }
                };
                handler.postDelayed(r, 500);
            }

            @Override
            public void onErrorResponse(Exception e) {
                place_holder.setVisibility(View.VISIBLE);
                place_holder.setText(e.getMessage());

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

        super.onDestroy();
    }

}