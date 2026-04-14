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
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionModuleSms;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.GlobalConstante;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ModuleGsmS extends ArrayList<ModuleGsm> {
    static Context context;
    static OnEventCollectionModuleSms mCallBack;
    static OnEventListener onEventListener;
    static ModuleGsmS colModuleGSM = new ModuleGsmS();

    public static class getModuleGSM{
        public getModuleGSM(Context cntx, OnEventCollectionModuleSms onEventCollection) {
            context = cntx;
            mCallBack = onEventCollection;
            chargerModuleGSM();
        }
        private void chargerModuleGSM(){
            colModuleGSM.clear();
            String url = GlobalConstante.BASE_URL+"api/ModuleGSMs";
            Volley.newRequestQueue(context).add(
                    new JsonRequest<JSONArray>(Request.Method.GET, url, null,
                            new Response.Listener<JSONArray>() {
                                @Override
                                public void onResponse(JSONArray response) {
                                    colModuleGSM.clear();
                                    try {
                                        Log.v("TAG module Error", response.toString());
                                        for (int i= 0; i < response.length();i++  ){
                                            ModuleGsm ar = new ModuleGsm();
                                            JSONObject o = response.getJSONObject(i);
                                            ar.setIdMod(o.getInt("idMod"));
                                            ar.setNomMod(o.getString("nomMod"));
                                            ar.setNumero(o.getString("numeroPuce"));
                                            ar.setNumSerie(o.getString("numSerie"));
                                            ar.setMaxCom(o.getInt("maxCom"));
                                            ar.setTypeTraitement(o.getInt("typeTraitement"));
                                            colModuleGSM.add(ar);
                                        }
                                       mCallBack.onSuccessResponse(colModuleGSM);
                                    } catch (JSONException e) {
                                        e.printStackTrace();
                                        Log.v("TAG module Error", e.getMessage());
                                    }
                                }
                            }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            Log.v("TAG module VolleyError", error.getMessage());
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

    public static class postModuleGSM{
        Context context;
        public postModuleGSM(Context cntx,JSONObject jsonParams, OnEventListener onEvent) {
            context = cntx;
            onEventListener = onEvent;
            saveModuleGSM(jsonParams);
        }
        private void saveModuleGSM(JSONObject jsonParams){
            RequestQueue queue = Volley.newRequestQueue(this.context);

            String url = GlobalConstante.BASE_URL + "api/ModuleGSMs";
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

    public static class putModuleGSM{
        Context context;
        public putModuleGSM(Context cntx,int id,String ed_nomMode,String ed_numMode,String ed_numSerieMode,String ed_nbreCom,int typeTraitement, OnEventListener onEvent) {
            context = cntx;
            onEventListener = onEvent;
            updateModuleGSM(id,ed_nomMode,ed_numMode,ed_numSerieMode,ed_nbreCom,typeTraitement);
        }
        private void updateModuleGSM(int idMod,String ed_nomMode,String ed_numMode,String ed_numSerieMode,String ed_nbreCom,int typeTraitement){
            RequestQueue queue = Volley.newRequestQueue(this.context);
            String url = GlobalConstante.BASE_URL + "api/ModuleGSMs/"+idMod;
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
                    params.put("idMod",String.valueOf(idMod) );
                    params.put("nomMod", ed_nomMode);
                    params.put("numeroPuce", ed_numMode);
                    params.put("numSerie", ed_numSerieMode);
                    params.put("maxCom", ed_nbreCom );
                    params.put("typeTraitement", String.valueOf(typeTraitement));
                    return params;
                }
            };
            queue.add(putRequest);
        }
    }

    public static class deleteModuleGSM{
        public deleteModuleGSM(Context cntx,int id, OnEventListener onEvent) {
            context = cntx;
            onEventListener = onEvent;
            deleteModuleGSM(id);
        }
        private void deleteModuleGSM(int id){
            String url = GlobalConstante.BASE_URL + "api/ModuleGSMs/"+id;
            Log.v("deleteModuleURL",url);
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
                /*
                @Override
                protected Map<String, String> getParams() {
                    Map<String, String> params = new HashMap<String, String>();
                    params.put("id",String.valueOf(id) );
                    return params;
                }
                */
            };
            queue.add(putRequest);
        }

    }

}
