package com.multiprocess.power_manager.ModelData;

import android.content.Context;
import android.util.Log;

import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.JsonRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionChambreReserv;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.serviceUtils;
import com.multiprocess.power_manager.Utils.GlobalConstante;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ChambreS extends ArrayList<Chambre>  implements Serializable {
    static Context context;
    static OnEventCollectionChambreReserv mCallBack;
    static OnEventListener onEventListener;
    static OnEventCollectionChambreReserv mCallCollecReserv;
    static ChambreReservS colChambres = new ChambreReservS();

    public static class getChambres{
        public getChambres(Context cntx,String estChambre, OnEventCollectionChambreReserv onEventCollection) {
            context = cntx;
            mCallBack = onEventCollection;
            colChambres.clear();
            chargerChambres(estChambre);
        }
        private void chargerChambres(String estChambre){
            colChambres.clear();
            String url = GlobalConstante.BASE_URL+"api/Chambres?isch="+estChambre;
            //Log.v("TAG responseURL", url);
            Volley.newRequestQueue(context).add(
                    new JsonRequest<JSONArray>(Request.Method.GET, url, null,
                            new Response.Listener<JSONArray>() {
                                @Override
                                public void onResponse(JSONArray response) {
                                   // Log.v("TAG response", response.toString());
                                    try {
                                        for (int i= 0; i < response.length();i++  ){
                                            ChambreReserv ar = new ChambreReserv();
                                            JSONObject o = response.getJSONObject(i);
                                            ar.setIdCh(o.getInt("idCh"));
                                            ar.setIdMod(o.getInt("idMod"));
                                            ar.setIdSyntaxe(o.getString("idSyntaxe"));
                                            ar.setNomCh(o.getString("nomCh"));
                                            ar.setEtat(o.getString("etat"));
                                            ar.setDescription(o.getString("description"));
                                            ar.setNomMod(o.getString("nomMod"));
                                            ar.setNumeroPuce(o.getString("numeroPuce"));
                                            ar.setNumSerie(o.getString("numSerie"));
                                            ar.setReponseOn(o.getString("reponseOn"));
                                            ar.setReponseOff(o.getString("reponseOff"));
                                            ar.setCmdCHECK(o.getString("cmdCHECK"));
                                            ar.setCmdON(o.getString("cmdON"));
                                            ar.setCmdOFF(o.getString("cmdOFF"));
                                            ar.setDateLastUpdate(o.getString("dateLastUpdate"));
                                            ar.setDateStatusChange(o.getString("dateStatusChange"));
                                            ar.setIdEquip(o.getInt("idEquip"));
                                            ar.setIdChParent(o.getInt("idChParent"));
                                            ar.setLibelle(o.getString("libelle"));
                                            ar.setImgLogo(o.getString("imgLogo"));
                                            ar.setDescriptionEquip(o.getString("descriptionEquip"));
                                            ar.setEstChambre(o.getString("estChambre"));

                                            ar.setMaxCom(o.getInt("maxCom"));
                                            ar.setTypeTraitement(o.getInt("typeTraitement"));
                                            ar.setSynOn(o.getString("synOn"));
                                            ar.setSynOff(o.getString("synOff"));
                                            ar.setReponseOnn(o.getString("reponseOnn"));
                                            ar.setReponseOfff(o.getString("reponseOfff"));

                                            colChambres.add(ar);
                                        }
                                        mCallBack.onSuccessResponse(colChambres);
                                    } catch (JSONException e) {
                                        e.printStackTrace();
                                        Log.v("TAG Article Error", e.getMessage());
                                    }
                                }
                            }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            serviceUtils.volleyError(context, error);
                        }
                    }) {
                        @Override
                        public Map<String, String> getHeaders() {
                            HashMap<String, String> params = new HashMap<String, String>();
                            params.put("Authorization", "Bearer " + GlobalConstante.sTOKEN_KEY);
                            return params;
                        }
                        @Override
                        protected Response<JSONArray> parseNetworkResponse(
                                NetworkResponse response) {
                            try {
                                String jsonString = new String(response.data,
                                        HttpHeaderParser
                                                .parseCharset(response.headers));
                                return Response.success(new JSONArray(jsonString),
                                        HttpHeaderParser
                                                .parseCacheHeaders(response));
                            } catch (UnsupportedEncodingException e) {
                                return Response.error(new ParseError(e));
                            } catch (JSONException je) {
                                return Response.error(new ParseError(je));
                            }
                        }
                    });


        }
    }

    public static class getChambresReserv{
        public getChambresReserv(Context cntx,int idCh, OnEventCollectionChambreReserv onEventCollection) {
            context = cntx;
            mCallCollecReserv = onEventCollection;
            colChambres.clear();
            chargerChambresReserv(idCh);
        }
        private void chargerChambresReserv(int idCh){
            colChambres.clear();
            String url = GlobalConstante.BASE_URL+"api/Chambres/Reserv?id="+idCh;
            Volley.newRequestQueue(context).add(
                    new JsonRequest<JSONArray>(Request.Method.GET, url, null,
                            new Response.Listener<JSONArray>() {
                                @Override
                                public void onResponse(JSONArray response) {
                                  //  Log.v("TAG response", response.toString());
                                    try {
                                        for (int i= 0; i < response.length();i++  ){
                                            ChambreReserv re = new ChambreReserv();
                                            JSONObject o = response.getJSONObject(i);
                                            re.setIdCh(o.getInt("idCh"));
                                            re.setIdMod(o.getInt("idMod"));
                                            re.setIdSyntaxe(o.getString("idSyntaxe"));
                                            re.setNomCh(o.getString("nomCh"));
                                            re.setEtat(o.getString("etat"));
                                            re.setDescription(o.getString("description"));
                                            re.setNomMod(o.getString("nomMod"));
                                            re.setNumeroPuce(o.getString("numeroPuce"));
                                            re.setNumSerie(o.getString("numSerie"));
                                            re.setReponseOn(o.getString("reponseOn"));
                                            re.setReponseOff(o.getString("reponseOff"));
                                            re.setCmdCHECK(o.getString("cmdCHECK"));
                                            re.setCmdON(o.getString("cmdON"));
                                            re.setCmdOFF(o.getString("cmdOFF"));
                                            re.setDateLastUpdate(o.getString("dateLastUpdate"));
                                            re.setDateStatusChange(o.getString("dateStatusChange"));
                                            re.setIdEquip(o.getInt("idEquip"));
                                            re.setIdChParent(o.getInt("idChParent"));
                                            re.setLibelle(o.getString("libelle"));
                                            re.setImgLogo(o.getString("imgLogo"));
                                            re.setDescriptionEquip(o.getString("descriptionEquip"));
                                            re.setEstChambre(o.getString("estChambre"));

                                            re.setIdReserv(o.getInt("idReserv"));
                                            re.setIdClient(o.getInt("idClient"));
                                            re.setDateEntree(o.getString("DateEntree"));
                                            re.setDateSortie(o.getString("DateSortie"));
                                            re.setEtatReser(o.getString("etatReser"));
                                            re.setDateCreation(o.getString("dateCreation"));
                                            re.setUtilCrea(o.getInt("utilCrea"));
                                            re.setObservation(o.getString("observation"));
                                            re.setNomClient(o.getString("nomClient"));
                                            re.setPrenomClient(o.getString("prenomClient"));
                                            re.setNumCellulaire(o.getString("numCellulaire"));
                                            re.setNomCh(o.getString("nomCh"));

                                            colChambres.add(re);
                                        }
                                        mCallCollecReserv.onSuccessResponse(colChambres);
                                    } catch (JSONException e) {
                                        e.printStackTrace();
                                        Log.v("TAG Article Error", e.getMessage());
                                    }
                                }
                            }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            serviceUtils.volleyError(context, error);
                        }
                    }) {
                        @Override
                        public Map<String, String> getHeaders() {
                            HashMap<String, String> params = new HashMap<String, String>();
                            params.put("Authorization", "Bearer " + GlobalConstante.sTOKEN_KEY);
                            return params;
                        }
                        @Override
                        protected Response<JSONArray> parseNetworkResponse(
                                NetworkResponse response) {
                            try {
                                String jsonString = new String(response.data,
                                        HttpHeaderParser
                                                .parseCharset(response.headers));
                                return Response.success(new JSONArray(jsonString),
                                        HttpHeaderParser
                                                .parseCacheHeaders(response));
                            } catch (UnsupportedEncodingException e) {
                                return Response.error(new ParseError(e));
                            } catch (JSONException je) {
                                return Response.error(new ParseError(je));
                            }
                        }
                    });


        }

    }
    public static class postChambres{
        public postChambres(Context cntx,JSONObject jsonObject, OnEventListener onEvent) {
            context = cntx;
            onEventListener = onEvent;
            saveChambre(jsonObject);
        }
        private void saveChambre(JSONObject jsonParams){
            RequestQueue queue = Volley.newRequestQueue(context);

            String url = GlobalConstante.BASE_URL + "api/Chambres";
            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST,
                    url,jsonParams, new Response.Listener<JSONObject>() {
                @Override
                public void onResponse(JSONObject response) {
                    //Log.v("TAG resp",response.toString());
                    onEventListener.onSuccessObject(response);
                }
            }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    onEventListener.onError(error);
                }
            }
            ){

                @Override
                public Map<String, String> getHeaders() {
                    HashMap<String, String> params = new HashMap<String, String>();
                    params.put("Authorization", "Bearer " + GlobalConstante.sTOKEN_KEY);
                    return params;
                }
            };
            queue.add(jsonObjectRequest);

        }
    }
    
    public static class putChambres{
        public putChambres(Context cntx,int idCh,int idMod,String idSyntaxe,int idEquip,int idChParent, String nomCh,String description,String etat,String dateLastUpdate,String dateStatusChange, OnEventListener onEvent) {
            context = cntx;
            onEventListener = onEvent;
          //  Log.v("putChambres",idCh+"/"+idMod+"/"+idSyntaxe+"/"+idEquip+"/"+idChParent+"/"+nomCh+"/"+description+"/"+etat);
           updateChambre(idCh,idMod,idSyntaxe,idEquip,idChParent, nomCh,description,etat,dateLastUpdate,dateStatusChange);
        }
        private void updateChambre(int idCh,int idMod,String idSyntaxe,int idEquip,int idChParent, String nomCh,String description,String etat,String dateLastUpdate,String dateStatusChange){
            String url = GlobalConstante.BASE_URL + "api/Chambres/"+idCh;
            //Log.v("UpChambre",url);
            //Toast.makeText(context, String.valueOf(idCh), Toast.LENGTH_LONG).show();
            RequestQueue queue = Volley.newRequestQueue(context);
            StringRequest putRequest = new StringRequest(Request.Method.PUT, url,
                    new Response.Listener<String>()
                    {
                        @Override
                        public void onResponse(String response) {
                            // response
                            Log.d("Response", response.toString());
                            onEventListener.onSuccess(response);
                        }
                    },
                    new Response.ErrorListener()
                    {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            // error
                            Log.d("Error.Response", error.toString());
                            onEventListener.onError(error);
                        }
                    }
            ) {

                @Override
                public Map<String, String> getHeaders()
                {
                    Map<String, String> headers = new HashMap<String, String>();
                    headers.put("Authorization", "Bearer " + GlobalConstante.sTOKEN_KEY);
                    return headers;
                }
                @Override
                protected Map<String, String> getParams() {
                    Map<String, String> params = new HashMap<String, String>();
                    params.put("idCh",String.valueOf(idCh) );
                    params.put("idMod", String.valueOf(idMod) );
                    params.put("idSyntaxe", idSyntaxe);
                    params.put("idEquip", String.valueOf(idEquip) );
                    params.put("idChParent", String.valueOf(idChParent) );
                    params.put("nomCh", nomCh);
                    params.put("etat", etat);
                    params.put("description", description);
                    params.put("dateLastUpdate", dateLastUpdate);
                    params.put("dateStatusChange", dateStatusChange);
                    return params;
                }
            };
            queue.add(putRequest);
        }

    }

    public static class deleteChambre{
        public deleteChambre(Context cntx,int id, OnEventListener onEvent) {
            context = cntx;
            onEventListener = onEvent;
            deleteChambre(id);
        }
        private void deleteChambre(int id){
            String url = GlobalConstante.BASE_URL + "api/Chambres/"+id;
            RequestQueue queue = Volley.newRequestQueue(context);
            StringRequest putRequest = new StringRequest(Request.Method.DELETE, url,
                    new Response.Listener<String>()
                    {
                        @Override
                        public void onResponse(String response) {
                            // response
                            Log.d("Response", response.toString());
                            onEventListener.onSuccess(response);
                        }
                    },
                    new Response.ErrorListener()
                    {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            // error
                            Log.d("Error.Response", error.toString());
                            onEventListener.onError(error);
                        }
                    }
            ) {

                @Override
                public Map<String, String> getHeaders()
                {
                    Map<String, String> headers = new HashMap<String, String>();
                    headers.put("Authorization", "Bearer " + GlobalConstante.sTOKEN_KEY);
                    return headers;
                }
            };
            queue.add(putRequest);
        }

    }

}
