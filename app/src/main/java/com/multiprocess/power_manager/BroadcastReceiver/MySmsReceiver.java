package com.multiprocess.power_manager.BroadcastReceiver;

import static com.multiprocess.power_manager.Utils.GlobalConstante.activityGeneral;
import static com.multiprocess.power_manager.Utils.GlobalConstante.colChamb;
import static com.multiprocess.power_manager.Utils.GlobalConstante.op;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SmsMessage;
import android.util.Log;

import com.google.gson.Gson;
import com.multiprocess.power_manager.MainActivity;
import com.multiprocess.power_manager.ModelData.ChambreReserv;
import com.multiprocess.power_manager.Utils.Notification.NotificationUtils;
import com.multiprocess.power_manager.Utils.DeviceInfoUtils;
import com.multiprocess.power_manager.Utils.GlobalAction;

import java.util.List;
import java.util.stream.Collectors;


public class MySmsReceiver extends BroadcastReceiver {
    private static final String TAG = MySmsReceiver.class.getSimpleName();
    public static final String pdu_type = "pdus";
    String mText, mNumber;
    String incommingNumber;
    Intent intent;
    String n;
    SharedPreferences sharedpreferences;

    @androidx.annotation.RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public void onReceive(Context context, Intent intent) {
        // Recevez le message SMS.
        Bundle bundle = intent.getExtras();
        if (bundle != null) {
            // recevoir des objets SMS
            Object[] pdus = (Object[]) bundle.get("pdus");
            if (pdus.length == 0) {
                return;
            }
            // un message volumineux peut être divisé en plusieurs
            SmsMessage[] messages = new SmsMessage[pdus.length];
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < pdus.length; i++) {
                messages[i] = SmsMessage.createFromPdu((byte[]) pdus[i]);
                sb.append(messages[i].getMessageBody());
            }
            //deleteMsg(context);//delete message

            String sender = messages[0].getOriginatingAddress();
            String message = sb.toString();
            Log.v("sender....",sender+" | "+message);
            // Save recieved Sms
            // Rechercher la liste des chambresIdx (Chambre concerné par le message reçu)
            //ChambreS colCh = new ChambreS();
            List<ChambreReserv> colChIdx = colChamb.stream()
                    .filter(ch -> (ch.getNumeroPuce()).equals(sender))
                    .collect(Collectors.toList());


            //Enregistrement du journal
            Gson gson = new Gson();
            Log.v("sender....ColTypeTraitement",gson.toJson(colChamb));
            for (ChambreReserv c: colChIdx) {
                GlobalAction.saveSMS_Journals(op.getLogin(), DeviceInfoUtils.getIMEI_NUMBER(context), sender,"", message, "Reception de sms de: " +
                    sender + " Message: " + message + " \nUtilisateur: " + op.getLogin());

                //Modification du message en fonction du type de traitement
                Log.v("sender....TypeTraitement",String.valueOf(c.getTypeTraitement()));

                String smsRewrite = "";
                if (c.getTypeTraitement() == 1){
                    smsRewrite= message;
                }else if(c.getTypeTraitement() == 2){
                    String msg = message;
                    int ptIdx = msg.indexOf(";");
                    if (ptIdx != -1){
                        msg = sb.substring(7,ptIdx);
                    }
                    char[] resp = msg.toCharArray();
                    int idx=1;
                    for (char caract:resp){
                        if(caract == 'N')
                            smsRewrite += "SW" + idx + " IS ON;";
                        else if (caract == 'F')
                            smsRewrite += "SW" + idx + " IS OFF;";
                        idx++;
                    }
                    Log.v("smsRewrite",smsRewrite);
                }

                //Mise à jour de l'état de la chambre lorsque le message respect les conditions
                 GlobalAction.updateEtatChambre(context, c.getIdCh(), c.getIdMod(),
                                    c.getIdSyntaxe(),c.getIdEquip(),c.getIdChParent(), c.getNomCh(),
                                    c.getDescription(), smsRewrite.contains(c.getReponseOn()) ? "O" : "N",
                                    c.getDateLastUpdate(),c.getDateStatusChange());

                Intent i = new Intent(activityGeneral, MainActivity.class);
                    activityGeneral.startActivity(i);
                    activityGeneral.finish();

                    /*
                    FragmentManager manager = ((MainActivity)context).getSupportFragmentManager();
                    manager.beginTransaction()
                            .setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN)
                            .replace(R.id.nav_host_fragment, new HomeFragment())
                            .commit();
*/

                    // alarm for future action
                   // smsAlarm(context,message);
            }
        }


    }

    private void smsAlarm(Context context,String message) {
        long delayMillis = 10000; // 10 seconds
        NotificationUtils.scheduleNotification(context, delayMillis, message);
    }

    private void deleteMessage(Context context, String myNumber, SmsMessage smsMessage) {
        try {

            if (smsMessage.getOriginatingAddress().equals(myNumber)){
                Uri uriSms = Uri.parse("content://sms/inbox");
                ContentResolver contentResolver = context.getContentResolver();
                String where ="address="+myNumber;
                Cursor c = contentResolver.query(uriSms, new String[]{"_id", "thread_id"}, where, null, null);
                while (c.moveToNext()){
                    long threadId = c.getLong(1);
                    where = "thread_id="+threadId;
                    Uri thread = Uri.parse("content://sms/inbox");
                    context.getContentResolver().delete(thread,where,null);
                }
                //open activity
            }

        } catch (Exception e) {
            Log.e("log>>>", e.toString());
        }
    }


}
