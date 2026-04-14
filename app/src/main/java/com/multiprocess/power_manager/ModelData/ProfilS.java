package com.multiprocess.power_manager.ModelData;

import android.content.Context;

import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.JsonRequest;
import com.android.volley.toolbox.Volley;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionProfil;
import com.multiprocess.power_manager.Utils.GlobalConstante;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ProfilS extends ArrayList<Profil> {
    static Context context;
    static OnEventCollectionProfil mCallBack;
    static ProfilS colProfil = new ProfilS();

    public static class getProfil {
        public getProfil(Context cntx, OnEventCollectionProfil onEventCollection) {
            context = cntx;
            mCallBack = onEventCollection;
            chargerAllProfil();
        }
        private void chargerAllProfil() {
            colProfil.clear();
            Profil ar = new Profil();
            ar.setIdProfil(0);
            ar.setLibelle("Nouveau");
            colProfil.add(ar);
            String url = GlobalConstante.BASE_URL + "api/Profils";
            Volley.newRequestQueue(context).add(
                    new JsonRequest<JSONArray>(Request.Method.GET, url, null,
                            new Response.Listener<JSONArray>() {
                                @Override
                                public void onResponse(JSONArray response) {
                                    //Log.v("TAG response colProfil", response.toString());
                                    try {
                                        for (int i = 0; i < response.length(); i++) {
                                            Profil ar = new Profil();
                                            JSONObject o = response.getJSONObject(i);
                                            ar.setIdProfil(o.getInt("idProfil"));
                                            ar.setLibelle(o.getString("libelle"));
                                            colProfil.add(ar);
                                        }
                                        mCallBack.onSuccessResponse(colProfil);
                                    } catch (JSONException e) {
                                        e.printStackTrace();
                                        //Log.v("TAG Error colProfil", e.getMessage());
                                    }
                                }
                            }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            //Log.v("TAG VolleyError Profil", error.getMessage());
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
}
