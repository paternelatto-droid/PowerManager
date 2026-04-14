package com.multiprocess.power_manager.ModelData;

import android.content.Context;

import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.JsonRequest;
import com.android.volley.toolbox.Volley;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionJournal;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.GlobalConstante;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class JournalActionS  extends ArrayList<JournalAction> {
    static Context context;
   // static Activity mActivity;
    static OnEventCollectionJournal mCallBack;
    static JournalActionS colJournalActions = new JournalActionS();


    public static class getConversations{
        public getConversations(Context cntx, OnEventCollectionJournal onEventCollection) {
            context = cntx;
            mCallBack = onEventCollection;
            chargerJournal();
        }
        private void chargerJournal(){
            colJournalActions.clear();
            String url = GlobalConstante.BASE_URL+"api/JournalActions";
            Volley.newRequestQueue(context).add(
                    new JsonRequest<JSONArray>(Request.Method.GET, url, null,
                            new Response.Listener<JSONArray>() {
                                @Override
                                public void onResponse(JSONArray response) {
                                   // Log.v("TAG responseJournal", response.toString());
                                    try {
                                        for (int i= 0; i < response.length();i++  ){
                                            JournalAction ar = new JournalAction();
                                            JSONObject o = response.getJSONObject(i);
                                            ar.setIdJournalAction(o.getInt("idJournalAction"));
                                            ar.setDateExecution(o.getString("dateExecution"));
                                            ar.setUtilisateur(o.getString("utilisateur"));
                                            ar.setNumCelExp(o.getString("numCelExp"));
                                            ar.setNumCelDest(o.getString("numCelDest"));
                                            ar.setModelTelephone(o.getString("modelTelephone"));
                                            ar.setSyntaxeExecute(o.getString("syntaxeExecute"));
                                            colJournalActions.add(ar);

                                        }
                                        mCallBack.onSuccessResponse(colJournalActions);
                                    } catch (JSONException e) {
                                        e.printStackTrace();
                                        mCallBack.onErrorResponse(e);
                                    }
                                }
                            }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            mCallBack.onErrorResponse(error);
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

    public static class postJournalAction{
        Context context;
        private OnEventListener<String> mCallBack;
        public postJournalAction(Context cntx, JSONObject jsonParams, OnEventListener onEvent) {
            this.context = cntx;
            mCallBack = onEvent;
            saveJournalAction(jsonParams);
        }
        private void saveJournalAction(JSONObject jsonParams){
            RequestQueue queue = Volley.newRequestQueue(context);

            String url = GlobalConstante.BASE_URL + "api/JournalActions";
            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST,
                    url,jsonParams, new Response.Listener<JSONObject>() {
                @Override
                public void onResponse(JSONObject response) {
                   // Log.v("TAG resp",response.toString());
                    mCallBack.onSuccessObject(response);
                }
            }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    mCallBack.onError(error);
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

}
