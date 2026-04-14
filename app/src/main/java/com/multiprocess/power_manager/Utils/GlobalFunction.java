package com.multiprocess.power_manager.Utils;

import static com.multiprocess.power_manager.Utils.GlobalConstante.colOpAccess;
import static com.multiprocess.power_manager.Utils.GlobalConstante.op;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.PictureDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.Toast;

import com.android.volley.VolleyError;
import com.caverock.androidsvg.SVG;
import com.caverock.androidsvg.SVGParseException;
import com.multiprocess.power_manager.BroadcastReceiver.NetworkChangeReceiver;
import com.multiprocess.power_manager.MainActivity;
import com.multiprocess.power_manager.ModelData.OpAccess;
import com.multiprocess.power_manager.ModelData.OpAccessS;
import com.multiprocess.power_manager.ModelData.ProfilS;
import com.multiprocess.power_manager.ModelData.SocieteS;
import com.multiprocess.power_manager.ModelData.UtilisateurS;
import com.multiprocess.power_manager.R;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionOpAccess;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.google.gson.Gson;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Calendar;

public class GlobalFunction {

    public static ProgressDialog pDialog;
    public static Dialog dialogNoInternet;
    public static void showNoInternetDialog(Context context){
        dialogNoInternet = new Dialog(context, R.style.df_dialog);
        dialogNoInternet.setContentView(R.layout.dialog_no_internet);
        dialogNoInternet.setCancelable(true);
        dialogNoInternet.setCanceledOnTouchOutside(true);
        dialogNoInternet.findViewById(R.id.btnSpinAndWinRedeem).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Register the BroadcastReceiver
                GlobalConstante.networkChangeReceiver = new NetworkChangeReceiver();
                IntentFilter intentFilter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
               context.registerReceiver(GlobalConstante.networkChangeReceiver, intentFilter);
                dialogNoInternet.dismiss();
            }
        });
        dialogNoInternet.show();
    }

    public static void initInternetBroadCast(Activity context){
        GlobalConstante.networkChangeReceiver = new NetworkChangeReceiver();
        IntentFilter intentFilter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
       context.registerReceiver(GlobalConstante.networkChangeReceiver, intentFilter);
    }

    public  boolean getInternetStatus(Context context) {

        ConnectivityManager cm = (ConnectivityManager)context.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        boolean isConnected = activeNetwork != null &&
                activeNetwork.isConnectedOrConnecting();

        if(!isConnected) {
            //show no internet dialog
            showNoInternetDialog(context);
        }
        return isConnected;
    }


    public static PictureDrawable convertStringToSvg(String svgIconString) {
        try {
            SVG svg = SVG.getFromString(svgIconString);

            // Create a drawable from the SVG
            PictureDrawable drawable = new android.graphics.drawable.PictureDrawable(svg.renderToPicture());

            // Set the drawable to the ImageView
            //imageLogo.setImageDrawable(drawable);
            return drawable;
        } catch (SVGParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void loginConnexion(String signInEmail, String signInPass, Activity activity, CheckBox rememberMe, PreferenceManager loginPref){
        if(!signInEmail.isEmpty() && (!signInPass.isEmpty())) {
            // appel de la méthode startLoadingDialog
           // pDialog = showProgressDialog(activity,"Connexion en cour...");
            try {
                new UtilisateurS.getToken(activity,signInEmail,
                        signInPass, new OnEventListener() {
                    @Override
                    public void onSuccess(Object object) {
                        JSONObject obj = null;
                        try {
                            obj = new JSONObject(object.toString());
                            if (object.toString().contains("access_token"))
                                GlobalConstante.sTOKEN_KEY = obj.getString("access_token");
                            if (!GlobalConstante.sTOKEN_KEY.isEmpty()){
                                if (rememberMe!=null)
                                    rememberCheck(rememberMe,loginPref,signInEmail,signInPass);
                                userConnect(signInEmail,activity); // login infos
                               /* if (pDialog.isShowing())
                                    pDialog.dismiss();*/
                            }else if (object.toString().contains("error")){
                               /* if (pDialog.isShowing())
                                    pDialog.dismiss();*/
                               // Log.d("Error", obj.getString("error"));
                                Toast.makeText(activity, GlobalConstante.sTOKEN_KEY = obj.getString("error"), Toast.LENGTH_LONG).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }

                    @Override
                    public void onSuccessObject(JSONObject object) {
                    }
                    @Override
                    public void onSuccessArray(JSONArray jsonArray) {
                    }

                    @Override
                    public void onError(VolleyError error) {
                      /*  if (pDialog.isShowing())
                            pDialog.dismiss();*/
                        serviceUtils.volleyError(activity, error);

                    }
                });

            }catch (Exception e){
                Log.v("TAG","tokenException "+e.getMessage());

            }
        }
    }
    public static void userConnect(String signInEmail,Activity activity){
      //  pDialog = showProgressDialog(activity,"Chargement des infos utilisateur...");
        try {
            new UtilisateurS.getLogins(activity,signInEmail, new OnEventListener() {
                @Override
                public void onSuccess(Object object) {
                }

                @Override
                public void onSuccessObject(JSONObject object) {

                    if (op != null) {
                        chargerOpAccess(activity,op.getIdProfil());
                       // chargerSociete(activity);
                    }else{
                    }

                }

                @Override
                public void onSuccessArray(JSONArray jsonArray) {

                }

                @Override
                public void onError(VolleyError error) {
                    /*if (pDialog.isShowing())
                        pDialog.dismiss();*/
                    serviceUtils.volleyError(activity, error);
                }

            });

        }catch (Exception e){
           /* if (pDialog.isShowing())
                pDialog.dismiss();*/
            Toast.makeText(activity, "Identifiants incorrect", Toast.LENGTH_LONG).show();
        }

    }

    public static void chargerSociete(Activity activity){
        //pDialog = showProgressDialog(activity,"Chargement des paramètres de société...");
        new SocieteS.getSociete(activity, new OnEventListener() {

            @Override
            public void onSuccess(Object object) {
                activity.startActivity(new Intent(activity, MainActivity.class));
                activity.finish();
/*
                if (pDialog.isShowing())
                    pDialog.dismiss();*/
            }

            @Override
            public void onSuccessObject(JSONObject object) {
            }

            @Override
            public void onSuccessArray(JSONArray jsonArray) {

            }

            @Override
            public void onError(VolleyError error) {
              /*  if (pDialog.isShowing())
                    pDialog.dismiss();*/
                serviceUtils.volleyError(activity, error);
            }

        });
    }

    public static void chargerOpAccess(Activity activity,int idProfil){
     new OpAccessS.getOpaccess(activity, idProfil, new OnEventCollectionOpAccess() {
         @Override
         public void onSuccessResponse(OpAccessS col) {
             Log.v("xxxxcolOpAccess",String.valueOf(col.size()));
             chargerSociete(activity);
         }

         @Override
         public void onErrorResponse(VolleyError volleyError) {
             serviceUtils.volleyError(activity, volleyError);
         }

         @Override
         public void onErrorResponse(Exception e) {
             Toast.makeText(activity, e.getMessage(), Toast.LENGTH_SHORT).show();
         }
     });

    }

    public static void rememberCheck(CheckBox rememberMe, PreferenceManager loginPref, String signInEmail, String signInPass){
        if(rememberMe.isChecked()){
            loginPref.setIsLoggedIn(true);
            loginPref.setLoginCredentials(signInEmail,signInPass);
        }
    }

    public static String serializeDataObject(ProfilS dataCollection) {
        Gson gson = new Gson();
        return gson.toJson(dataCollection);
    }
    public static ProfilS deserializeDataObject(String jsonMessage) {
        Gson gson = new Gson();
        return gson.fromJson(jsonMessage, ProfilS.class);
    }

    public static String now() {
        Calendar cal = Calendar.getInstance();
        return GlobalConstante.outputFormatter2.format(cal.getTime());
    }

    public static boolean operatorAccess(String symbole) {
        for (OpAccess oAc:colOpAccess){
            if (oAc.getSymbole().equals(symbole)){
                return true;
            }
        }
        return false;
    }
}
