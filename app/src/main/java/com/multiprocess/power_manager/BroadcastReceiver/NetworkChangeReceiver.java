package com.multiprocess.power_manager.BroadcastReceiver;

import static com.multiprocess.power_manager.Utils.GlobalFunction.showNoInternetDialog;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

public class NetworkChangeReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (isNetworkAvailable(context)) {
            // Internet is available
           // Toast.makeText(context, "Internet Connected", Toast.LENGTH_SHORT).show();
        } else {
            // Internet is not available
            showNoInternetDialog(context);
           // Toast.makeText(context, "Internet Disconnected", Toast.LENGTH_SHORT).show();
        }
    }
    private boolean isNetworkAvailable(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager)
                context.getSystemService(Context.CONNECTIVITY_SERVICE);

        if (connectivityManager != null) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        }

        return false;
    }
}