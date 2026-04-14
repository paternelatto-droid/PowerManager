package com.multiprocess.power_manager.BroadcastReceiver.MessageNotification;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.media.RingtoneManager;
import android.preference.PreferenceManager;

import androidx.core.app.NotificationCompat;

import com.multiprocess.power_manager.Activity.Welcome.IntroActivity;
import com.multiprocess.power_manager.R;

public class NotificationSms extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        Intent repeatingIntent = new Intent(context, IntroActivity.class);
        repeatingIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pendingIntent = PendingIntent.getActivity(context, 100, repeatingIntent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context);
        builder.setContentIntent(pendingIntent);
        builder.setSmallIcon(R.mipmap.ic_launcher_round);
        builder.setLargeIcon(BitmapFactory.decodeResource(context.getResources(), R.mipmap.ic_launcher_round));
        builder.setContentTitle("Kamza Ligth");
        builder.setStyle(new NotificationCompat.BigTextStyle().bigText("Voir le contenu du message"));
        builder.setContentText("Voir le contenu du message");
        builder.setAutoCancel(true);
        builder.setSound(RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION));
        builder.setChannelId(context.getString(R.string.alarm_notification_channel_id));

        NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

        if (PreferenceManager.getDefaultSharedPreferences(context).getBoolean("mess", true)) {
            assert notificationManager != null;
            notificationManager.notify(100, builder.build());
        }
    }
}
