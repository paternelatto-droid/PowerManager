package com.multiprocess.power_manager.ModelData;

import android.content.Context;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.GlobalConstante;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class SocieteS extends ArrayList<Societe> {
    static Context context;
    static OnEventListener onEventListener;

  //  static OnEventCollectionSociete mCallBack;
    static SocieteS colSociete = new SocieteS();

    public static class getSociete{
        public getSociete(Context cnt, OnEventListener onEventL) {
            context = cnt;
            onEventListener = onEventL;
            chargerSociete();
        }

        private void chargerSociete() {
            RequestQueue queue = Volley.newRequestQueue(context);
            String url = GlobalConstante.BASE_URL + "api/Societes";

            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET,
                    url, null,
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
                            try {
                                GlobalConstante.so.setIdSociete(response.getInt("idSociete"));
                                GlobalConstante.so.setNomSociete(response.getString("nomSociete"));
                                GlobalConstante.so.setContactFixe(response.getString("contactFixe"));
                                GlobalConstante.so.setContactMobile(response.getString("contactMobile"));
                                GlobalConstante.so.setContactWhat(response.getString("contactWhat"));
                                GlobalConstante.so.setImgLogo(response.getString("imgLogo"));
                                GlobalConstante.so.setEmail(response.getString("email"));
                                GlobalConstante.so.setVille(response.getString("ville"));
                                GlobalConstante.so.setRegistreCom(response.getString("registreCom"));
                                onEventListener.onSuccess(response);
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            onEventListener.onError(error);
                        }
                    }
            ) {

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

    public static class putSociete{
        public putSociete (Context cnt, int idSociete, String nomSociete, String contactFixe, String contactMobile, String contactWhat, String imgLogo, String email, String ville, String registreCom, OnEventListener onEvent) {
            context = cnt;
            onEventListener = onEvent;
            modifierSociete(idSociete, nomSociete, contactFixe, contactMobile, contactWhat, imgLogo, email, ville, registreCom);
        }

        private void modifierSociete(int idSociete, String nomSociete,  String contactFixe, String contactMobile, String contactWhat, String imgLogo, String email, String ville, String registreCom) {
            String url = GlobalConstante.BASE_URL + "api/Societes/" + idSociete;
          //  Log.v("SocieteLogo",imgLogo);
            RequestQueue queue = Volley.newRequestQueue(context);
            StringRequest putRequest = new StringRequest(Request.Method.PUT, url,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            onEventListener.onSuccess(response);
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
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

                protected Map<String, String> getParams() {
                    Map<String, String> params = new HashMap<String, String>();
                    params.put("idSociete", String.valueOf(idSociete));
                    params.put("nomSociete", nomSociete);
                    params.put("contactFixe", contactFixe);
                    params.put("contactMobile", contactMobile);
                    params.put("contactWhat", contactWhat);
                    params.put("imgLogo", imgLogo);
                    params.put("email", email);
                    params.put("ville", ville);
                    params.put("registreCom", registreCom);
                    return params;
                }
            };
            queue.add(putRequest);
        }
    }
}
