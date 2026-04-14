package com.multiprocess.power_manager.ModelData;

import static com.multiprocess.power_manager.Utils.GlobalConstante.colOpAccess;
import static com.multiprocess.power_manager.Utils.GlobalConstante.sTOKEN_KEY;

import android.content.Context;

import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.JsonRequest;
import com.android.volley.toolbox.Volley;
import com.multiprocess.power_manager.Utils.GlobalConstante;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionOpAccess;
import com.multiprocess.power_manager.Utils.serviceUtils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class OpAccessS extends ArrayList<OpAccess> {

    static Context context;
    static OnEventCollectionOpAccess mCallBack;

    public static class getOpaccess{
        public getOpaccess(Context applicationContext, int idProfil, OnEventCollectionOpAccess onEvent) {
            context = applicationContext;
            mCallBack = onEvent;
            chargerOpaccess(idProfil);
        }
        private void chargerOpaccess(int idProfil) {
            String url = GlobalConstante.BASE_URL+"api/Utilisateur/opaccess?id="+idProfil;
            Volley.newRequestQueue(context).add(
                    new JsonRequest<JSONArray>(Request.Method.GET, url, null,
                            new Response.Listener<JSONArray>() {
                                @Override
                                public void onResponse(JSONArray response) {
                                     try {
                                        for (int i= 0; i < response.length();i++  ){
                                            OpAccess opAccess = new OpAccess();
                                            JSONObject o = response.getJSONObject(i);
                                            opAccess.setCodeMenu(o.getString("codeMenu"));
                                            opAccess.setIdProfile(o.getInt("idProfile"));
                                            opAccess.setDateSaisie(o.getString("dateSaisie"));
                                            opAccess.setOpUtil(o.getString("opUtil"));
                                            opAccess.setCodeCollectif(o.getString("codeCollectif"));
                                            opAccess.setLibelleMenu(o.getString("LibelleMenu"));
                                            opAccess.setSymbole(o.getString("Symbole"));
                                            opAccess.setLibelle(o.getString("libelle"));

                                            colOpAccess.add(opAccess);
                                        }
                                        mCallBack.onSuccessResponse(colOpAccess);
                                    } catch (JSONException e) {
                                        e.printStackTrace();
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
                            params.put("Authorization", "Bearer " + sTOKEN_KEY);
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


}
