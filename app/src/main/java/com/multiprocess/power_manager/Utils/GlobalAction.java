package com.multiprocess.power_manager.Utils;

import static com.multiprocess.power_manager.Utils.GlobalConstante.MyPREFERENCES;
import static com.multiprocess.power_manager.Utils.GlobalConstante._spinEquip;
import static com.multiprocess.power_manager.Utils.GlobalConstante._spinModule;
import static com.multiprocess.power_manager.Utils.GlobalConstante._spinSyntaxe;
import static com.multiprocess.power_manager.Utils.GlobalConstante.activityGeneral;
import static com.multiprocess.power_manager.Utils.GlobalConstante.op;
import static com.multiprocess.power_manager.Utils.GlobalFunction.now;
import static com.multiprocess.power_manager.Utils.GlobalFunction.pDialog;
import static com.multiprocess.power_manager.Utils.serviceUtils.showProgressDialog;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Handler;
import android.telephony.SmsManager;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;


import androidx.annotation.Nullable;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.Adapter.SpinModuleAdapter;
import com.multiprocess.power_manager.Adapter.SpinSyntaxeAdapter;
import com.multiprocess.power_manager.Adapter.SpinTypeEquipAdapter;
import com.multiprocess.power_manager.MainActivity;
import com.multiprocess.power_manager.ModelData.ChambreReserv;
import com.multiprocess.power_manager.ModelData.ChambreS;
import com.multiprocess.power_manager.ModelData.JournalActionS;
import com.multiprocess.power_manager.ModelData.ModuleGsm;
import com.multiprocess.power_manager.ModelData.ModuleGsmS;
import com.multiprocess.power_manager.ModelData.Syntaxe;
import com.multiprocess.power_manager.ModelData.SyntaxeS;
import com.multiprocess.power_manager.ModelData.TypeEquipement;
import com.multiprocess.power_manager.ModelData.TypeEquipementS;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionModuleSms;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionSyntaxe;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionTypeEquip;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.OnEvent.OnRefreshViewListner;
import com.google.gson.Gson;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class GlobalAction {

    static SharedPreferences sharedpreferences ;
    public static String SENT = "SMS_SENT";
    public static String DELIVERED = "SMS_DELIVERED";
    public static String EXCEPTION = "EXCEPTION";

    public static void SendSMS_check(Activity context, final String message, final String phoneNumberReceive,String nomModule,String numSerie)
    {
        SmsManager sms = SmsManager.getDefault();
        PendingIntent sentPI = PendingIntent.getBroadcast(context, 0, new Intent(SENT), PendingIntent.FLAG_IMMUTABLE);
        PendingIntent deliveredPI = PendingIntent.getBroadcast(context, 0, new Intent(DELIVERED), PendingIntent.FLAG_IMMUTABLE);

        try{
            //sms.getSmscAddress();
            Log.v("sendMessage",message);
            sms.sendTextMessage(phoneNumberReceive, null, message, sentPI, deliveredPI);
        }catch(Exception e){
            e.printStackTrace();
            Toast.makeText(context, EXCEPTION, Toast.LENGTH_LONG).show();
        }
        //---when the SMS has been sent---
        context.registerReceiver(new BroadcastReceiver(){
            @Override
            public void onReceive(Context arg0, Intent arg1)
            {
                switch (getResultCode())
                {
                    case Activity.RESULT_OK:
                        //Toast.makeText(context, "Transmission réussie", Toast.LENGTH_LONG).show();
                        break;
                    default:
                        Toast.makeText(context, "Échec de la transmission", Toast.LENGTH_LONG).show();
                        if (pDialog.isShowing())
                            pDialog.dismiss();
                        break;
                }
                context.unregisterReceiver(this);
            }
        }, new IntentFilter(SENT));

        context.registerReceiver(new BroadcastReceiver(){
            @Override
            public void onReceive(Context arg0, Intent arg1)
            {
                switch (getResultCode())
                {
                    case Activity.RESULT_OK:
                        //DataPreferences.setString("destinationAddress",phoneNumber,cnt);
                        Gson gson = new Gson();
                        //String jsonObject = gson.toJson(colChambres.get(position));
                        sharedpreferences = context.getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedpreferences.edit();
                        //Set the values
                        //Set the values
                        //editor.putString(MyPrefsSender, phoneNumberReceive);
                        //editor.putString(MyPrefsResponseOn, colChambres.get(position).getReponseOn());
                        //editor.putString(MyPrefsResponseOff, colChambres.get(position).getReponseOff());
                        editor.apply();
                        saveSMS_Journals(op.getLogin(), DeviceInfoUtils.getIMEI_NUMBER(context),"", phoneNumberReceive,message ,"Envoi de sms \ndemande: "+
                                message+" du module: "+nomModule+" \navec numéros de serie: "+numSerie+"\n Par l'utilisateur: "+op.getLogin());

                        // Toast.makeText(context, "SMS reçu ", Toast.LENGTH_LONG).show();
                        if (pDialog.isShowing())
                            pDialog.dismiss();

                        break;
                    case Activity.RESULT_CANCELED:
                        if (pDialog.isShowing())
                            pDialog.dismiss();
                        Toast.makeText(context, "Echec de l'envoi de la demande", Toast.LENGTH_LONG).show();
                        break;
                }
                context.unregisterReceiver(this);
            }
        }, new IntentFilter(DELIVERED));

    }

    public static void saveSMS_Journals(String login, String modelPhone, String numCelExp,String numCelDest, String message, String description){
       // pDialog = showProgressDialog(activityGeneral,"Sauvegarde du journal en cours...");

        //parametres
        DateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Date date = new Date();
        JSONObject params = new JSONObject();
        try {
            params.put("idJournalAction", 0);
            params.put("dateExecution", dateFormat.format(date));
            params.put("utilisateur", login);
            params.put("numCelExp", numCelExp);
            params.put("numCelDest", numCelDest);
            params.put("modelTelephone", modelPhone);
            params.put("syntaxeExecute", message);
            params.put("description", description);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        //**********
        new JournalActionS.postJournalAction(activityGeneral, params, new OnEventListener() {
            @Override
            public void onSuccess(Object object) {
                Log.v("XKamzaOb",object.toString());
            }

            @Override
            public void onSuccessObject(JSONObject object) {
                if (pDialog!=null){
                    if (pDialog.isShowing())
                        pDialog.dismiss();
                }
            }

            @Override
            public void onSuccessArray(JSONArray jsonArray) {

            }

            @Override
            public void onError(VolleyError error) {
                if (pDialog!=null){
                    if (pDialog.isShowing())
                        pDialog.dismiss();
                }
                serviceUtils.volleyError(activityGeneral, error);
            }
        });
    }
    public static String completion(String synt, int maxCom, @Nullable String ch){
        int cComplet = 0;
        cComplet = maxCom - synt.replace("COM","").length();
        Log.v("SEND and maxCom",synt +" - "+ maxCom+ " - "+ ch);
        if (cComplet>0){
            String cmd = new String(new char[cComplet]).replace('\0','X');
            Log.v("SEND and maxCom2",synt +cmd +" - "+ ch);
           return synt + cmd;
        }else {
            return synt;
        }
    }

    @SuppressLint("UnspecifiedRegisterReceiverFlag")
    public static void SendSMS(OnRefreshViewListner mRefreshListner, Activity context, ChambreReserv oEquip, final String message, final String phoneNumberReceive)
    {
        pDialog = showProgressDialog(context,"Patientez s'il vous plaît...");

        SmsManager sms = SmsManager.getDefault();
        PendingIntent sentPI = PendingIntent.getBroadcast(context, 0, new Intent(SENT), PendingIntent.FLAG_IMMUTABLE);
        PendingIntent deliveredPI = PendingIntent.getBroadcast(context, 0, new Intent(DELIVERED), PendingIntent.FLAG_IMMUTABLE);

        try{
            sms.sendTextMessage(phoneNumberReceive, null, message, sentPI, deliveredPI);
        }catch(Exception e){
            e.printStackTrace();
            Toast.makeText(context, EXCEPTION, Toast.LENGTH_LONG).show();
        }
        //---when the SMS has been sent---
        context.registerReceiver(new BroadcastReceiver(){
            @Override
            public void onReceive(Context arg0, Intent arg1)
            {
                switch (getResultCode())
                {
                    case Activity.RESULT_OK:
                        //Toast.makeText(mcontext, "Transmission réussie", Toast.LENGTH_LONG).show();
                        Log.v("SMS_send","SMS transmis avec succès ");
                        break;
                    default:
                        if (pDialog!=null){
                            if (pDialog.isShowing())
                                pDialog.dismiss();
                        }
                        Toast.makeText(context, "Echec de la transmision de la demande", Toast.LENGTH_LONG).show();
                       break;
                }
                context.unregisterReceiver(this);
            }
        }, new IntentFilter(SENT));

        context.registerReceiver(new BroadcastReceiver(){
            @Override
            public void onReceive(Context arg0, Intent arg1)
            {
                switch (getResultCode())
                {
                    case Activity.RESULT_OK:
                        if (pDialog!=null){
                            if (pDialog.isShowing())
                                pDialog.dismiss();
                        }

                        saveSMS_Journals(op.getLogin(), DeviceInfoUtils.getIMEI_NUMBER(context),"", phoneNumberReceive,message ,"Envoi de sms \ndemande: "+
                                message+" de la chambre: "+oEquip.getNomCh()+" \nsur le module: "+oEquip.getIdMod()+" / "+oEquip.getNumSerie()+"\n Par l'utilisateur: "+op.getLogin());

                        updateEtatChambre(context, oEquip.getIdCh(), oEquip.getIdMod(),
                                oEquip.getIdSyntaxe(),oEquip.getIdEquip(),oEquip.getIdChParent(), oEquip.getNomCh(),
                                oEquip.getDescription(), "E",
                                now(),now());
/*
                        if (pDialog.isShowing())
                            pDialog.dismiss();*/
                       // Log.v("SMS_send","SMS envoyé reçu "+oEquip.getIdCh().toString());
                        Toast.makeText(context, "Demande transmise avec succès ", Toast.LENGTH_LONG).show();

                        Intent i = new Intent(activityGeneral, MainActivity.class);
                        activityGeneral.startActivity(i);
                        activityGeneral.finish();

                       // mRefreshListner.refreshView();
                        break;
                    case Activity.RESULT_CANCELED:
                        //holder.etatSw.setChecked(isEtat);
                        if (pDialog.isShowing())
                            pDialog.dismiss();
                        Toast.makeText(context, "Echec de l'envoi de la demande", Toast.LENGTH_LONG).show();
                        break;
                }
                context.unregisterReceiver(this);
            }
        }, new IntentFilter(DELIVERED));

    }

    public static void updateEtatChambre(Context context,int idCh,int idMod,String idSyntaxe,int idEquip,int idChParent, String nomCh,String description,String etat,String dateLastUpdate,String dateStatusChange) {
        //pDialog = showProgressDialog(context,"Mise à jour en cours...");
        new ChambreS.putChambres(context, idCh, idMod, idSyntaxe,idEquip,idChParent, nomCh, description, etat, now(),now(), new OnEventListener() {
            @Override
            public void onSuccess(Object object) {
                Log.v("functionSendSMS2","Etat du commutateur est " + etat+" / "+ object.toString());
                //Toast.makeText(context, "Etat du commutateur est " + etat, Toast.LENGTH_LONG).show();
                if (pDialog != null){
                    if (pDialog.isShowing())
                        pDialog.dismiss();
                }
            }

            @Override
            public void onSuccessObject(JSONObject object) {
              //  Log.v("functionSendSMS3","Etat du commutateur est " + etat+" / "+ object.toString());
            }

            @Override
            public void onSuccessArray(JSONArray jsonArray) {

            }

            @Override
            public void onError(VolleyError error) {
                if (pDialog != null){
                    if (pDialog.isShowing())
                        pDialog.dismiss();
                }
                serviceUtils.volleyError(context, error);
            }
        });
    }


    public static void updateChambre( Activity activity, int idEquip, int idChParent, EditText ed1, String position_bg, int id, String dateLastUpdate, String dateStatusChange){
        pDialog = showProgressDialog(activity,"Mise à jour en cours...");
        new ChambreS.putChambres(activity, id, _spinModule, _spinSyntaxe,idEquip,idChParent, ed1.getText().toString().trim(), position_bg, "N",dateLastUpdate,dateStatusChange, new OnEventListener() {
            @Override
            public void onSuccess(Object object) {
                //reponse
                Handler handler = new Handler();
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        // after 2 seconds
                        if (pDialog.isShowing())
                            pDialog.dismiss();
                        Toast.makeText(activity, "Mise à jour effectué avec succès", Toast.LENGTH_LONG).show();
                   activity.finish();
                    }
                }, 2000); // 2 seconds
                //replaceFragment(ChambreFragment.newInstance("",""));
            }

            @Override
            public void onSuccessObject(JSONObject object) {

            }

            @Override
            public void onSuccessArray(JSONArray jsonArray) {

            }

            @Override
            public void onError(VolleyError error) {
                // after 2 seconds
                if (pDialog.isShowing())
                    pDialog.dismiss();
                serviceUtils.volleyError(activity, error);

                // Toast.makeText(activity, error.toString(), Toast.LENGTH_LONG).show();

            }
        });

    }

    public static void saveChambre(Activity activity,int idEquip,int idChParent ,EditText nomCh,String position_bg)
    {
        pDialog = showProgressDialog(activity,"Enregistrement en cours...");
        JSONObject params = new JSONObject();
        try {
            params.put("idCh", 0);
            params.put("idMod", _spinModule);
            params.put("idSyntaxe", _spinSyntaxe);
            params.put("idEquip", idEquip);
            params.put("idChParent", idChParent);
            params.put("nomCh", nomCh.getText().toString().trim());
            params.put("etat", "N");
            params.put("description", position_bg);
            params.put("dateLastUpdate", "");
            params.put("dateStatusChange", "");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        new ChambreS.postChambres(activity, params, new OnEventListener() {
            @Override
            public void onSuccess(Object object) {
            }

            @Override
            public void onSuccessObject(JSONObject object) {
                //reponse
                Handler handler = new Handler();
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        // after 2 seconds
                        if (pDialog.isShowing())
                            pDialog.dismiss();


                        Toast.makeText(activity, "Enregistrement effectué avec succès", Toast.LENGTH_LONG).show();
                       activity.finish();
                    }
                }, 2000); // 2 seconds

            }

            @Override
            public void onSuccessArray(JSONArray jsonArray) {

            }

            @Override
            public void onError(VolleyError error) {
                if (pDialog.isShowing())
                    pDialog.dismiss();
                serviceUtils.volleyError(activity, error);

            }
        });

    }

    public static void loadModule(Activity activity,EditText editModule,Spinner spinnerModule, int idMod, ModuleGsmS col, String action){
        SpinModuleAdapter adapter = new SpinModuleAdapter(activity,
                android.R.layout.simple_spinner_item,
                col);
        spinnerModule.setAdapter(adapter);
        if(action.equals("MAJ")){
            for(int i = 0; i < spinnerModule.getCount(); i++){
                if(col.get(i).getIdMod().equals(idMod)){
                    spinnerModule.setSelection(i);
                    break;
                }
            }
        }
        spinnerModule.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view,
                                       int position, long id) {
                // Here you get the current item (a User object) that is selected by its position
                ModuleGsm o = adapter.getItem(position);
                _spinModule = o.getIdMod();
                editModule.setText(o.getNomMod());

            }
            @Override
            public void onNothingSelected(AdapterView<?> adapter) {  }
        });
    }
    public static void loadModuleForSyntaxe(Activity activity,EditText editModule,Spinner spinnerModule,EditText editSyntaxe,Spinner spinnerSyntaxe, int idMod,String idSyntaxe, ModuleGsmS col, String action){
        SpinModuleAdapter adapter = new SpinModuleAdapter(activity,
                android.R.layout.simple_spinner_item,
                col);
        spinnerModule.setAdapter(adapter);
        if(action.equals("MAJ")){
            for(int i = 0; i < spinnerModule.getCount(); i++){
                if(col.get(i).getIdMod().equals(idMod)){
                    spinnerModule.setSelection(i);
                    break;
                }
            }
        }
        spinnerModule.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view,
                                       int position, long id) {
                // Here you get the current item (a User object) that is selected by its position
                ModuleGsm o = adapter.getItem(position);
                _spinModule = o.getIdMod();
                editModule.setText(o.getNomMod());

                chargerSyntaxeForModule(activity,editSyntaxe,spinnerSyntaxe,o.getMaxCom(),idSyntaxe,action);

            }
            @Override
            public void onNothingSelected(AdapterView<?> adapter) {  }
        });
    }

    public static void loadSyntaxe(Activity activity,EditText editSyntax, Spinner spinner,String idSyn, SyntaxeS col,String action){
        SpinSyntaxeAdapter adapter = new SpinSyntaxeAdapter(activity,
                android.R.layout.simple_spinner_item,
                col);
        spinner.setAdapter(adapter);
        Log.v("idSyntaxe",idSyn+"  "+action);
        if(action.equals("MAJ")){

            for(int i = 0; i < spinner.getCount(); i++){
                if(col.get(i).getIdSyntaxe().equals(idSyn)){
                    spinner.setSelection(i);
                    break;
                }
            }
        }
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view,
                                       int position, long id) {
                // Here you get the current item (a User object) that is selected by its position
                Syntaxe o = adapter.getItem(position);
               _spinSyntaxe = o.getIdSyntaxe();
                editSyntax.setText(o.getIdSyntaxe());
            }
            @Override
            public void onNothingSelected(AdapterView<?> adapter) {  }
        });
    }

    public static void chargerModule_Syntaxe(Activity activity,EditText editModule,Spinner spinnerModule,EditText editSyntaxe,Spinner spinnerSyntaxe,int idMod,String idSyntaxe,String action){
        pDialog = showProgressDialog(activity,"Chargement en cours...");
        new ModuleGsmS.getModuleGSM(activity, new OnEventCollectionModuleSms() {
            @Override
            public void onSuccessResponse(ModuleGsmS col) {
                ModuleGsm m = new ModuleGsm();
                ModuleGsmS colMod = new ModuleGsmS();
                m.setIdMod(0);
                m.setNomMod("Aucun");
                colMod.add(m);
                colMod.addAll(col);
                loadModuleForSyntaxe(activity,editModule,spinnerModule,editSyntaxe,spinnerSyntaxe,idMod,idSyntaxe,colMod,action);
                if (pDialog.isShowing())
                    pDialog.dismiss();
            }

            @Override
            public void onErrorResponse(VolleyError col) {
                Handler handler = new Handler();
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        // after 2 seconds
                        if (pDialog.isShowing())
                            pDialog.dismiss();
                        Toast.makeText(activity, "Erreur inatendu !", Toast.LENGTH_LONG).show();
                    }
                }, 2000); // 2 seconds
            }

            @Override
            public void onErrorResponse(Exception e) {
                if (pDialog.isShowing())
                    pDialog.dismiss();
            }
        });
    }

    public static void chargerModule(Activity activity,EditText editModule,Spinner spinner,int idMod,String action){
        pDialog = showProgressDialog(activity,"Chargement en cours...");
        new ModuleGsmS.getModuleGSM(activity, new OnEventCollectionModuleSms() {

            @Override
            public void onSuccessResponse(ModuleGsmS col) {
                ModuleGsm m = new ModuleGsm();
                ModuleGsmS colMod = new ModuleGsmS();
                m.setIdMod(0);
                m.setNomMod("Aucun");
                colMod.add(m);
                colMod.addAll(col);
                loadModule(activity,editModule,spinner,idMod,colMod,action);
                if (pDialog.isShowing())
                    pDialog.dismiss();
            }

            @Override
            public void onErrorResponse(VolleyError col) {
                Handler handler = new Handler();
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        // after 2 seconds
                        if (pDialog.isShowing())
                            pDialog.dismiss();
                        Toast.makeText(activity, "Erreur inatendu !", Toast.LENGTH_LONG).show();
                    }
                }, 2000); // 2 seconds
            }

            @Override
            public void onErrorResponse(Exception e) {
                if (pDialog.isShowing())
                    pDialog.dismiss();
            }
        });
    }

    public static void chargerSyntaxe(Activity activity,EditText editSyntax,Spinner spinner,String idSyn,String action){
        //pDialog = showProgressDialog(activity,"Chargement en cour...");
        new SyntaxeS.getSyntaxe(activity, new OnEventCollectionSyntaxe() {
            @Override
            public void onSuccessResponse(SyntaxeS col) {
                Syntaxe s = new Syntaxe();
                SyntaxeS colSyn = new SyntaxeS();
                s.setIdSyntaxe("Aucun");
                colSyn.add(s);
                colSyn.addAll(col);
                loadSyntaxe(activity,editSyntax, spinner, idSyn, colSyn, action);
            }
            @Override
            public void onErrorResponse(VolleyError col) {
                /*if (pDialog.isShowing())
                    pDialog.dismiss();*/
            }

            @Override
            public void onErrorResponse(Exception e) {
                /*if (pDialog.isShowing())
                    pDialog.dismiss();*/
            }
        });
    }
    public static void chargerSyntaxeForModule(Activity activity,EditText editSyntax,Spinner spinner,int maxCom,String idSyn,String action){
        //pDialog = showProgressDialog(activity,"Chargement en cour...");
        new SyntaxeS.getSyntaxe(activity, new OnEventCollectionSyntaxe() {
            @Override
            public void onSuccessResponse(SyntaxeS col) {
                Syntaxe s = new Syntaxe();
                SyntaxeS colSyn = new SyntaxeS();
                s.setIdSyntaxe("Aucun");
                colSyn.add(s);
                for (int i=0;i<maxCom;i++){
                    if (i <= col.size()-1){
                        colSyn.add(col.get(i));
                    }
                }
                loadSyntaxe(activity,editSyntax, spinner, idSyn, colSyn, action);

            }
            @Override
            public void onErrorResponse(VolleyError col) {
                /*if (pDialog.isShowing())
                    pDialog.dismiss();*/
            }

            @Override
            public void onErrorResponse(Exception e) {
                /*if (pDialog.isShowing())
                    pDialog.dismiss();*/
            }
        });
    }

    public static void loadTypeEquip(Activity activity,EditText editTypeEquip,Spinner spinner,int idType, TypeEquipementS col,String action){
        SpinTypeEquipAdapter adapter = new SpinTypeEquipAdapter(activity,
                android.R.layout.simple_spinner_item,
                col);
        spinner.setAdapter(adapter);
        if(action.equals("MAJ")){
            for(int i = 0; i < spinner.getCount(); i++){
                if(col.get(i).getIdEquip() == idType){
                    spinner.setSelection(i);
                    break;
                }
            }
        }
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view,
                                       int position, long id) {
                // Here you get the current item (a User object) that is selected by its position
                TypeEquipement o = adapter.getItem(position);
                _spinEquip = o.getIdEquip();
                editTypeEquip.setText(o.getLibelle());
            }
            @Override
            public void onNothingSelected(AdapterView<?> adapter) {  }
        });
    }

    public static void chargerTypeEquip(Activity activity,EditText editTypeEquip,Spinner spinner,int idTypEquip,String action){
        TypeEquipementS colT_E = new TypeEquipementS();
        new  TypeEquipementS.getTypeEquipement(activity, new OnEventCollectionTypeEquip() {
            @Override
            public void onSuccessResponse(TypeEquipementS col) {
                for (TypeEquipement o:col){
                    if (!o.getIdEquip().equals(1))
                        colT_E.add(o);
                }
                loadTypeEquip(activity,editTypeEquip,spinner,idTypEquip,colT_E,action);
            }

            @Override
            public void onErrorResponse(VolleyError volleyError) {
                if (pDialog.isShowing())
                    pDialog.dismiss();
                serviceUtils.volleyError(activity,volleyError);
            }

            @Override
            public void onErrorResponse(Exception e) {
                if (pDialog.isShowing())
                    pDialog.dismiss();

            }
        });

    }


}
