package com.multiprocess.power_manager;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.multiprocess.power_manager.Fragment.HomeFragment;
import com.multiprocess.power_manager.Fragment.ReservationFragment;
import com.multiprocess.power_manager.Fragment.SettingFragment;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.OnEvent.OnRefreshViewListner;

import nl.joery.animatedbottombar.AnimatedBottomBar;

public class MainActivity extends AppCompatActivity implements OnRefreshViewListner {

    boolean doubleBackToExitPressedOnce = false;
    private NavController navController;
    AnimatedBottomBar animatedBottomBar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Register the BroadcastReceiver
       // initInternetBroadCast(MainActivity.this);

        /*networkChangeReceiver = new NetworkChangeReceiver();
        IntentFilter intentFilter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
        registerReceiver(networkChangeReceiver, intentFilter);*/

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

//        if (!BASE_URL.contains("prod")){
//            findViewById(R.id.icon_dev).setVisibility(View.VISIBLE);
//        }

        // Find the NavHostFragment
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);

        HomeFragment homeFragment = new HomeFragment();
        ReservationFragment reservationFragment = new ReservationFragment();
        SettingFragment settingFragment = new SettingFragment();

        // Get the NavController
        navController = navHostFragment.getNavController();
       // setupActionBarWithNavController(this,navController);

        animatedBottomBar = findViewById(R.id.bottom_bar);
        animatedBottomBar.setOnTabSelectListener(new AnimatedBottomBar.OnTabSelectListener() {
            @Override
            public void onTabSelected(int i, @Nullable AnimatedBottomBar.Tab tab, int i1, @NonNull AnimatedBottomBar.Tab tab1) {
                Log.d("bottom_bar", "Selected index: "+i1+" , title: "+tab1.getTitle());

                // Handle tab selection
                switch (i1) {
                    case 0:
                        makeCurrentFragment(homeFragment);
                        break;
                    case 1:
                        makeCurrentFragment(reservationFragment);
                        break;
                    case 2:
                        makeCurrentFragment(settingFragment);
                        break;
                }
            }

            @Override
            public void onTabReselected(int i, @NonNull AnimatedBottomBar.Tab tab) {

            }
        });

    }
    private void makeCurrentFragment(Fragment fragment){
        getSupportFragmentManager().beginTransaction().replace(R.id.nav_host_fragment, fragment).commit();
    }

    @Override
    protected void onDestroy() {
        // Unregister the BroadcastReceiver when the activity is destroyed
        /*if (networkChangeReceiver != null) {
            unregisterReceiver(networkChangeReceiver);
        }*/
        super.onDestroy();
    }

    @Override
    public void refreshView() {
        recreate();
    }

    @Override
    public void onBackPressed() {
        if (doubleBackToExitPressedOnce) {
            super.onBackPressed();
            return;
        }

        this.doubleBackToExitPressedOnce = true;
        Toast.makeText(this, "Veuillez cliquer à nouveau sur RETOUR pour quitter", Toast.LENGTH_SHORT).show();

        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {

            @Override
            public void run() {
                doubleBackToExitPressedOnce=false;
            }
        }, 2000);
    }

}