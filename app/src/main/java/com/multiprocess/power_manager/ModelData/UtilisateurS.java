package com.multiprocess.power_manager.ModelData;

import static com.multiprocess.power_manager.Utils.GlobalConstante.op;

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
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionUser;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.GlobalConstante;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class UtilisateurS extends ArrayList<Utilisateur> {

    static Context context;
    static OnEventCollectionUser mCallBack;
    static OnEventListener mOnEvent;
    static UtilisateurS colUtilisateurs = new UtilisateurS();

    public static class getToken{
        Context context;
        public getToken(Context applicationContext, String username, String password, OnEventListener onEvent) {
            this.context = applicationContext;
            mOnEvent = onEvent;
            chargerToken(username,password);
        }
        private void chargerToken(String username, String password){
Log.v("tokId",username +" "+password);
            RequestQueue queue = Volley.newRequestQueue(this.context);

            String url = GlobalConstante.BASE_URL + "Token";
            StringRequest postRequest = new StringRequest(Request.Method.POST, url,
                    new Response.Listener<String>()
                    {
                        @Override
                        public void onResponse(String response) {
                            // response
                            //Log.d("Response", response);
                            mOnEvent.onSuccess(response);
                        }
                    },
                    new Response.ErrorListener()
                    {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            // error
                            Log.d("Error.Response", error.toString());

                            mOnEvent.onError(error);
                        }
                    }
            ) {
                @Override
                protected Map<String, String> getParams()
                {
                    Map<String, String>  params = new HashMap<String, String>();
                    params.put("username", username);
                    params.put("password", password);
                    params.put("grant_type", "password");
                    return params;
                }
            };
            queue.add(postRequest);
        }
    }

    public static class getLogins{
        public getLogins(Context applicationContext,String username, OnEventListener onEvent) {
            context = applicationContext;
            mOnEvent = onEvent;
            chargerLogins(username);
        }

        private void chargerLogins(String username){
            colUtilisateurs.clear();
            RequestQueue queue = Volley.newRequestQueue(context);
            String url = GlobalConstante.BASE_URL+"api/Utilisateurs?id="+username;
            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET,
                    url,null, new Response.Listener<JSONObject>() {
                @Override
                public void onResponse(JSONObject response) {
                    //Log.v("TAG resp",response.toString());
                    try {
                        op = new Utilisateur();
                        op.setIdUtil(response.getInt("idUtil"));
                        op.setIdProfil(response.getInt("idProfil"));
                        op.setLogin(response.getString("login"));
                        op.setNomUtil(response.getString("nomUtil"));
                        op.setPrenomUtil(response.getString("prenomUtil"));
                        op.setNumTel(response.getString("numTel"));
                        op.setMotDePasse(response.getString("motDePasse"));
                        op.setAdresseMail(response.getString("adresseMail"));
                        op.setActif(response.getString("actif"));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    //Log.v("TAG respA",op.getActif());
                    mOnEvent.onSuccessObject(response);
                }
            }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    //Log.v("TAG resp2",String.valueOf(error));
                    mOnEvent.onError(error);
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

    public static class postUser {
        public postUser(Context applicationContext,String editTextName, String editTextPrenom,String editTextPassword,String editTextPhone,String editTextEmail,String editTextLogin, OnEventListener onEvent) {
            context = applicationContext;
            mOnEvent = onEvent;
            //saveUser(jsonObject);
            EnregistrerUser( editTextName, editTextPrenom, editTextPassword, editTextPhone, editTextEmail, editTextLogin);
        }

        private void EnregistrerUser(String editTextName, String editTextPrenom,String editTextPassword,String editTextPhone,String editTextEmail,String editTextLogin){

            RequestQueue queue = Volley.newRequestQueue(context);

            String url = GlobalConstante.BASE_URL + "api/Utilisateurs";
            StringRequest postRequest = new StringRequest(Request.Method.POST, url,
                    new Response.Listener<String>()
                    {
                        @Override
                        public void onResponse(String response) {
                            // response
                            //Log.d("Response", response);
                            mOnEvent.onSuccess(response);
                        }
                    },
                    new Response.ErrorListener()
                    {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            // error
                            //Log.d("Error.Response", error.toString());
                            mOnEvent.onError(error);
                        }
                    }
            ) {
                @Override
                protected Map<String, String> getParams()
                {
                    Map<String, String>  params = new HashMap<String, String>();
                    params.put("idUtil", String.valueOf(0));
                    params.put("nomUtil", editTextName);
                    params.put("prenomUtil", editTextPrenom);
                    params.put("motDePasse", editTextPassword);
                    params.put("numTel", editTextPhone);
                    params.put("idProfil", String.valueOf(0));
                    params.put("adresseMail", editTextLogin);
                    params.put("login", editTextLogin);
                    params.put("tokenInitPassword", "");
                    params.put("actif", "N");
                    return params;
                }

            @Override
            public Map<String, String> getHeaders(){
                HashMap<String, String> params = new HashMap<String, String>();
                params.put("Authorization", "Bearer " + GlobalConstante.sTOKEN_KEY);
                return params;
            }
            };
            queue.add(postRequest);
        }

    }

    public static class getUser {
        public getUser(Context applicationContext, OnEventCollectionUser onEvent) {
            context = applicationContext;
            mCallBack = onEvent;
            chagerUtil();
        }

        private static void chagerUtil() {
            String url = GlobalConstante.BASE_URL + "api/Utilisateurs";
            Volley.newRequestQueue(context).add(
                    new JsonRequest<JSONArray>(Request.Method.GET, url, null,
                            new Response.Listener<JSONArray>() {
                                @Override
                                public void onResponse(JSONArray response) {
                                    colUtilisateurs.clear();
                                    try {
                                        for (int i = 0; i < response.length(); i++) {
                                            Utilisateur util = new Utilisateur();
                                            JSONObject o = response.getJSONObject(i);
                                            util.setIdUtil(o.getInt("idUtil"));
                                            util.setIdProfil(o.getInt("idProfil"));
                                            util.setNomUtil(o.optString("nomUtil"));
                                            util.setPrenomUtil(o.optString("prenomUtil"));
                                            util.setNumTel(o.optString("numTel"));
                                            util.setMotDePasse(o.optString("motDePasse"));
                                            util.setLogin(o.optString("login"));
                                            util.setAdresseMail(o.optString("adresseMail"));
                                            util.setActif(o.optString("actif"));
                                            colUtilisateurs.add(util);
//                                            Log.v("tag colUtilisateur ", "id: " + colUtilisateur.get(i).getIdProfil());
                                        }
                                        mCallBack.onSuccessResponse(colUtilisateurs);
                                    } catch (JSONException e) {
                                        e.printStackTrace();
                                    }
                                }
                            },
                            new Response.ErrorListener() {
                                @Override
                                public void onErrorResponse(VolleyError error) {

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

    public static class putUser{
        public putUser (Context ctx, int idUtil, String nomUtil, String prenomUtil, String motDePasse, String numTel, int idProfil, String adresseMail, String login, String actif, OnEventListener onEvent) {
            context = ctx;
            mOnEvent = onEvent;
            updateUser(idUtil, nomUtil, prenomUtil, motDePasse, numTel, idProfil, adresseMail, login, actif);
        }

        private void updateUser(int idUtil, String nomUtil, String prenomUtil, String motDePasse, String numTel, int idProfil, String adresseMail, String login, String actif){
            String url = GlobalConstante.BASE_URL + "api/Utilisateurs/" + idUtil;
            RequestQueue queue = Volley.newRequestQueue(context);
            Log.v("Utilisateurs_idUtil",idUtil+" * "+nomUtil+" * "+prenomUtil+" * "+motDePasse+" * "+numTel+" * "+idProfil+" * "+adresseMail+" * "+login+" * "+actif+" * ");
            StringRequest putRequest = new StringRequest(Request.Method.PUT, url,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            mOnEvent.onSuccess(response);
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            mOnEvent.onError(error);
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
                    params.put("idUtil", String.valueOf(idUtil));
                    params.put("nomUtil", nomUtil);
                    params.put("prenomUtil", prenomUtil);
                    params.put("motDePasse", motDePasse);
                    params.put("numTel", numTel);
                    params.put("idProfil", String.valueOf(idProfil));
                    params.put("adresseMail", adresseMail);
                    params.put("login", login);
                    params.put("tokenInitPassword", "");
                    params.put("actif", actif);
                    return params;
                }
            };
            queue.add(putRequest);
        }
    }

    public static class getPasswordForget{
        public getPasswordForget(Context applicationContext,String username, OnEventListener onEvent) {
            context = applicationContext;
            mOnEvent = onEvent;
            chargerPasswordForget(username);
        }

        private void chargerPasswordForget(String username){
            RequestQueue queue = Volley.newRequestQueue(context);
            String url = GlobalConstante.BASE_URL+"api/passwordforget?login="+username;
            StringRequest stringRequest = new StringRequest(Request.Method.GET, url, new Response.Listener<String>() {
                @Override
                public void onResponse(String response) {
                    mOnEvent.onSuccess(response);
                }
            }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    Log.d("TAG", "String error=" + error);
                    mOnEvent.onError(error);
                }
            });
            queue.add(stringRequest);


        }

    }

    public static class deleteUtisateur{
        public deleteUtisateur(Context cntx,int id, OnEventListener onEvent) {
            context = cntx;
            mOnEvent = onEvent;
            deleteUtisateur(id);
        }
        private void deleteUtisateur(int id){
            String url = GlobalConstante.BASE_URL + "api/Utilisateurs/"+id;
            RequestQueue queue = Volley.newRequestQueue(context);
            StringRequest putRequest = new StringRequest(Request.Method.DELETE, url,
                    new Response.Listener<String>()
                    {
                        @Override
                        public void onResponse(String response) {
                            // response
                            Log.d("Response", response.toString());
                            mOnEvent.onSuccess(response);
                        }
                    },
                    new Response.ErrorListener()
                    {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            // error
                            Log.d("Error.Response", error.toString());
                            mOnEvent.onError(error);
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
