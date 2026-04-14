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
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionSyntaxe;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.GlobalConstante;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class SyntaxeS extends ArrayList<Syntaxe> {
    static Context context;
    static OnEventCollectionSyntaxe mCallBack;
    static OnEventListener onEventListener;
    static SyntaxeS colSyntaxes = new SyntaxeS();

    public static class getSyntaxe{
        public getSyntaxe(Context cntx, OnEventCollectionSyntaxe onEventCollection) {
            context = cntx;
            mCallBack = onEventCollection;
            chargerSyntaxe();
        }
        private void chargerSyntaxe(){
            colSyntaxes.clear();
            String url = GlobalConstante.BASE_URL+"api/Syntaxes";
            Volley.newRequestQueue(context).add(
                    new JsonRequest<JSONArray>(Request.Method.GET, url, null,
                            new Response.Listener<JSONArray>() {
                                @Override
                                public void onResponse(JSONArray response) {
                                    //Log.v("TAG response", response.toString());
                                    try {
                                        for (int i= 0; i < response.length();i++  ){
                                            Syntaxe ar = new Syntaxe();
                                            JSONObject o = response.getJSONObject(i);
                                            ar.setIdSyntaxe(o.getString("idSyntaxe"));
                                            ar.setSynCheck(o.getString("synCheck"));
                                            ar.setSynOn(o.getString("synOn"));
                                            ar.setSynOff(o.getString("synOff"));
                                            ar.setReponseOn(o.getString("reponseOn"));
                                            ar.setReponseOff(o.getString("reponseOff"));
                                            colSyntaxes.add(ar);
                                        }
                                        mCallBack.onSuccessResponse(colSyntaxes);
                                    } catch (JSONException e) {
                                        e.printStackTrace();
                                        //Log.v("TAG module Error", e.getMessage());
                                    }
                                }
                            }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            //Log.v("TAG module VolleyError", error.getMessage());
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

    public static class postSyntaxe{
        Context context;
        public postSyntaxe(Context cntx,JSONObject jsonParams, OnEventListener onEvent) {
            context = cntx;
            onEventListener = onEvent;
            saveSyntaxe(jsonParams);
        }
        private void saveSyntaxe(JSONObject jsonParams){
            RequestQueue queue = Volley.newRequestQueue(this.context);

            String url = GlobalConstante.BASE_URL + "api/Syntaxes";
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

    public static class putSyntaxe{
        Context context;
        public putSyntaxe(Context cntx,String idSyntaxe,String synCheck,String synOn,String synOff,String reponseOn,String reponseOff, OnEventListener onEvent) {
            context = cntx;
            onEventListener = onEvent;
            updateSyntaxe( idSyntaxe, synCheck, synOn, synOff, reponseOn, reponseOff);
        }
        private void updateSyntaxe(String idSyntaxe,String synCheck,String synOn,String synOff,String reponseOn,String reponseOff){
            RequestQueue queue = Volley.newRequestQueue(this.context);
            String url = GlobalConstante.BASE_URL + "api/Syntaxes/"+idSyntaxe;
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

                    params.put("idSyntaxe",idSyntaxe);
                    params.put("synCheck",synCheck);
                    params.put("synOn",synOn);
                    params.put("synOff",synOff);
                    params.put("reponseOn",reponseOn);
                    params.put("reponseOff",reponseOff);
                    return params;
                }
            };
            queue.add(putRequest);
        }

            /*JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.PUT,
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
                    params.put("Authorization", "Bearer " + sTOKEN_KEY);
                    return params;
                }
            };
            queue.add(jsonObjectRequest);
*/

    }

    public static class deleteSyntaxe{
        public deleteSyntaxe(Context cntx,String id, OnEventListener onEvent) {
            context = cntx;
            onEventListener = onEvent;
            deleteSyntaxe(id);
        }
        private void deleteSyntaxe(String id){
            String url = GlobalConstante.BASE_URL + "api/Syntaxes/"+id;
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
