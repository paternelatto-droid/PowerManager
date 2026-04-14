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
import com.multiprocess.power_manager.Adapter.SyntaxeAdapter;
import com.multiprocess.power_manager.ModelData.SyntaxeS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionSyntaxe;
import com.multiprocess.power_manager.Utils.serviceUtils;

import java.util.Objects;

public class SyntaxeActivity extends AppCompatActivity {

    private Handler handler = new Handler();
    TextView place_holder;
    ProgressBar progressBar;
    RecyclerView mRecyclerView;
    SyntaxeAdapter syntaxeAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_syntaxe);

        Toolbar toolbar = findViewById(R.id.toolbar_syntaxe);
        setSupportActionBar(toolbar);
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        mRecyclerView = findViewById(R.id.recyclerView_syntaxe);
        progressBar = findViewById(R.id.progressbar_syntaxe);
        place_holder = findViewById(R.id.placeholder_syntaxe);
    }


    private void chargerSyntaxe(){
        new SyntaxeS.getSyntaxe(SyntaxeActivity.this, new OnEventCollectionSyntaxe() {

            @Override
            public void onSuccessResponse(SyntaxeS col) {
                //colSyntaxe = col;

                if (col.isEmpty()) {
                    place_holder.setVisibility(View.VISIBLE);
                }else {
                    syntaxeAdapter = new SyntaxeAdapter(SyntaxeActivity.this,col);
                    mRecyclerView.setLayoutManager(new LinearLayoutManager(SyntaxeActivity.this));
                    mRecyclerView.setAdapter(syntaxeAdapter);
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
                serviceUtils.volleyError(SyntaxeActivity.this, volleyError);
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
        chargerSyntaxe();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_action, menu);
        return true;
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        if(operatorAccess("SYNT_MAJ")){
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
            Intent intent = new Intent(SyntaxeActivity.this, SyntaxeDetailActivity.class);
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