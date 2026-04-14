package com.multiprocess.power_manager.Utils;

import android.app.Activity;

import com.multiprocess.power_manager.BroadcastReceiver.NetworkChangeReceiver;
import com.multiprocess.power_manager.ModelData.ChambreReservS;
import com.multiprocess.power_manager.ModelData.ProfilS;
import com.multiprocess.power_manager.ModelData.Societe;
import com.multiprocess.power_manager.ModelData.TypeTraitementS;
import com.multiprocess.power_manager.ModelData.Utilisateur;
import com.multiprocess.power_manager.ModelData.OpAccessS;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;

public class GlobalConstante {

  /*  BD  :
  */
  /* local */
    //  public static String BASE_URL = "http://26.215.249.140:8989/";
  //   public static String BASE_URL = "http://process3-pc:8989/";
  //    public static String BASE_URL = "http://192.168.10.22:8989/";

  /* demo pre_prod */
  //   public static String BASE_URL = "http://apikamza.guclouds.com/";

  /* onLine prod */
  public static String BASE_URL = "https://apikamzaprod.guclouds.com/";

  public static String sTOKEN_KEY;

  public static Activity activityGeneral;
  public static final String EQUIPEMENT_OBJECT_KEY = "equipement_object_key";
  public static final String CHAMBRE_OBJECT_KEY = "chambre_object_key";
  public final static String MyPREFERENCES = "myprefs";
  public final static String MyPrefsChambreID = "chambreID";
  public final static String MyPrefsSender = "destinationAddress";
  public final static String MyPrefsMessage = "messageReceive";
  public final static String MyPrefsOchambre = "oChambre";
  public final static String MyPrefscolChambre = "colChambre";
  public final static String MyPrefsResponseOn = "responseOn";
  public final static String MyPrefsResponseOff = "responseOff";
  public static Utilisateur op = new Utilisateur();
  public static OpAccessS colOpAccess = new OpAccessS();
  public static Societe so = new Societe();
  public static ProfilS colProfils = new ProfilS();
  public static TypeTraitementS colTypeTraitement = new TypeTraitementS();
  public static ChambreReservS colChamb = new ChambreReservS();

  public static int _spinModule = 0;
  public static int _spinParent = 0;
  public static int _spinEquip = 0;
  public static int _NbreModuleComBD = 0;
  public static int _NbreModuleCom = 0;
  public static int _spinClient = 0;
  public static int _spinChambre = 0;
  public static int _nbreChambre = 0;
  public static String _spinSyntaxe;
  public static int _nouveau = 0;
  public static int _administrateur = 1;
  public static int _superviseur = 2;
  public static int _utilisateur = 3;

  public static NetworkChangeReceiver networkChangeReceiver;
  public static DateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
  public static DateFormat outputFormatter1 = new SimpleDateFormat("dd MMM yyyy HH:mm");
  public static DateFormat outputFormatter2 = new SimpleDateFormat("yyyy-MM-dd HH:mm");
  public static DateFormat outputFormatterHour = new SimpleDateFormat("HH:mm");
  public static DateFormat outputFormatter_no_hour = new SimpleDateFormat("dd/MM/yyyy");
  public static DateFormat outputFormatter_date_hour = new SimpleDateFormat("dd/MM/yyyy HH:mm");
  public static final Map<String, String> KEY_EQUIPEMENT = new HashMap<>(){
    {
      put("frigo", "equip_frigo");
      put("split", "equip_split");
      put("chauffe_eau", "equip_chauffe_eau");
      put("tv", "equip_tv");
      put("chambre", "equip_chambre");
      put("default", "equip_defaut");
    }
  };
  public static final Map<String, String> KEY_EQUIPEMENT_INACTIF = new HashMap<>(){
    {
      put("frigo", "equip_frigo_inactif");
      put("split", "equip_split_inactif");
      put("chauffe_eau", "equip_chauffe_eau_inactif");
      put("tv", "equip_tv_inactif");
      put("chambre", "equip_chambre_inactif");
      put("default", "equip_defaut_inactif");
    }
  };
  public static final Map<String, String> KEY_EQUIPEMENT_ATTENTE = new HashMap<>(){
    {
      put("frigo", "equip_frigo_attente");
      put("split", "equip_split_attente");
      put("chauffe_eau", "equip_chauffe_eau_attente");
      put("tv", "equip_tv_attente");
      put("chambre", "equip_chambre");
      put("default", "equip_defaut_attente");
    }
  };


  public static String[] mColors = {
          "#3F51B5",
          "#999966",
          "#809980",
          "#1AFF33"
  };
  public static String[] mColorsFull = {
          "#3F51B5","#FF9800","#009688","#673AB7","#FF6633",
          "#FFB399",
          "#FF33FF",
          "#FFFF99",
          "#00B3E6",
          "#E6B333",
          "#3366E6",
          "#999966",
          "#809980",
          "#E6FF80",
          "#1AFF33",
          "#999933",
          "#FF3380",
          "#CCCC00",
          "#66E64D",
          "#4D80CC",
          "#FF4D4D",
          "#99E6E6",
          "#6666FF"
  };

  public static String[] PERMISSIONS = {
          android.Manifest.permission.INTERNET,
          android.Manifest.permission.ACCESS_NETWORK_STATE,
          android.Manifest.permission.READ_PHONE_STATE,
          android.Manifest.permission.READ_EXTERNAL_STORAGE,
          android.Manifest.permission.RECEIVE_SMS,
          android.Manifest.permission.READ_SMS,
          android.Manifest.permission.SEND_SMS
  };

}
