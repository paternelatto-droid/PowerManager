package com.multiprocess.power_manager.BroadcastReceiver.MessageNotification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import com.multiprocess.power_manager.Utils.Notification.NotificationUtils;

public class NotificationReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        String message = intent.getStringExtra("message");
        NotificationUtils.showNotification(context, message);
    }
}
