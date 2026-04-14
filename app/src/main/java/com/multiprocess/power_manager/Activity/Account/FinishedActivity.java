package com.multiprocess.power_manager.Activity.Account;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;

import com.multiprocess.power_manager.R;

public class FinishedActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Register the BroadcastReceiver
       // initInternetBroadCast(FinishedActivity.this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_finished);


        findViewById(R.id.btClose).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finishAffinity();
            }
        });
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