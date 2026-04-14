package com.multiprocess.power_manager.Activity.Welcome;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.Toast;

import com.multiprocess.power_manager.Activity.Account.LoginActivity;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.PreferenceManager;
import com.multiprocess.power_manager.Utils.GlobalFunction;

public class IntroActivity extends AppCompatActivity {

    String signInEmail,signInPass;
    private PreferenceManager loginPref;

    private String[] PERMISSIONS;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
       super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_intro);
/*
        PERMISSIONS = new String[] {
                android.Manifest.permission.INTERNET,
                android.Manifest.permission.ACCESS_NETWORK_STATE,
                android.Manifest.permission.READ_PHONE_STATE,
                android.Manifest.permission.READ_EXTERNAL_STORAGE,
                android.Manifest.permission.RECEIVE_SMS,
                android.Manifest.permission.READ_SMS,
                android.Manifest.permission.SEND_SMS
        };*/


        ImageView image = findViewById(R.id.imageView);
        //TextView logo = findViewById(R.id.textView);
        //TextView slogan = findViewById(R.id.textView2);
        loginPref=new PreferenceManager(this);


//Animations
        Animation topAnim = AnimationUtils.loadAnimation(this, R.anim.top_animation);
        Animation  bottomAnim = AnimationUtils.loadAnimation(this, R.anim.bottom_animation);
//Set animation to elements
        image.setAnimation(topAnim);
        //logo.setAnimation(bottomAnim);
        //slogan.setAnimation(bottomAnim);


        if (!hasPermissions(IntroActivity.this,PERMISSIONS)) {
            ActivityCompat.requestPermissions(IntroActivity.this,PERMISSIONS,1);
        }else {
            if (loginPref.isLoggedIn()) {
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        signInEmail = loginPref.getPrefEmail();
                        signInPass = loginPref.getPrefPassword();
                        GlobalFunction.loginConnexion(loginPref.getPrefEmail(),loginPref.getPrefPassword(),IntroActivity.this,null,loginPref);
                    }
                }, 5000);
            } else {
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        final Intent mainIntent = new Intent(IntroActivity.this, LoginActivity.class);
                        startActivity(mainIntent);
                        finish();
                    }
                }, 5000);

            }
        }




    }

    private boolean hasPermissions(Context context, String... PERMISSIONS) {

        if (context != null && PERMISSIONS != null) {

            for (String permission: PERMISSIONS){

                if (ActivityCompat.checkSelfPermission(context,permission) != PackageManager.PERMISSION_GRANTED) {
                    return false;
                }
            }
        }

        return true;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == 1) {

            if (grantResults[0] == PackageManager.PERMISSION_GRANTED  ) {
               // Toast.makeText(this, "Internet Permission is granted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Photo Permission is denied", Toast.LENGTH_LONG).show();
            }

            if (grantResults[1] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "SMS Permission is granted", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "SMS Permission is denied", Toast.LENGTH_LONG).show();
            }

        }

        }

    @Override
    protected void onPause() {
        super.onPause();
        if (!hasPermissions(IntroActivity.this,PERMISSIONS)) {
            ActivityCompat.requestPermissions(IntroActivity.this,PERMISSIONS,1);
        }
    }


}