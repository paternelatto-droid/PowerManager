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
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionTypeEquip;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.GlobalConstante;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class TypeEquipementS extends ArrayList<TypeEquipement> {
    static Context context;
    static OnEventCollectionTypeEquip mCallback;
    static OnEventListener onEventListener;
    static TypeEquipementS colTypeEquipement = new TypeEquipementS();

    public static class getTypeEquipement {
        public getTypeEquipement(Context cxt, OnEventCollectionTypeEquip onEventCollection) {
            context = cxt;
            mCallback = onEventCollection;
            chagerTypeEquipement();
        }

        private void chagerTypeEquipement() {
            String url = GlobalConstante.BASE_URL + "api/TypeEquipements";
            Volley.newRequestQueue(context).add(
                    new JsonRequest<JSONArray>(Request.Method.GET, url, null,
                            new Response.Listener<JSONArray>() {
                                @Override
                                public void onResponse(JSONArray response) {
                                    colTypeEquipement.clear();
                                    try {
                                        for (int i = 0; i < response.length(); i++) {
                                            TypeEquipement te = new TypeEquipement();
                                            JSONObject o = response.getJSONObject(i);
                                            te.setIdEquip(o.getInt("idEquip"));
                                            te.setLibelle(o.getString("libelle"));
                                            te.setDescription(o.getString("description"));
                                            te.setImgLogo(o.getString("imgLogo"));
                                            te.setEstChambre(o.getString("estChambre"));
                                            colTypeEquipement.add(te);
                                        }
                                        mCallback.onSuccessResponse(colTypeEquipement);
                                    } catch (JSONException e) {
                                        throw new RuntimeException(e);
                                    }
                                }
                            }, new Response.ErrorListener() {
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
                        protected Map<String, String> getParams() {
                            HashMap<String, String> params = new HashMap<String, String>();
                            params.put("id", String.valueOf(0));
                            params.put("modId", "");
                            params.put("syntaxeId", "");
                            params.put("obj.o", "");
                            params.put("obj.infoUtil.op_codeutil", "");
                            params.put("obj.infoUtil.password", "");
                            params.put("obj.infoUtil.codeVerif", "");
                            params.put("obj.infoUtil.autreInfo", "");
                            params.put("obj.data", "");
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

    public static class postTypeEquipement {
        public postTypeEquipement(Context cxt, JSONObject jsonObject, OnEventListener onEvent) {
            context = cxt;
            onEventListener = onEvent;
            saveTypeEquipement(jsonObject);
        }

        private void saveTypeEquipement(JSONObject jsonParams) {
            RequestQueue queue = Volley.newRequestQueue(context);
            String url = GlobalConstante.BASE_URL + "api/TypeEquipements";
            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, url,
                    jsonParams, new Response.Listener<JSONObject>() {
                @Override
                public void onResponse(JSONObject response) {
                    onEventListener.onSuccessObject(response);
                }
            }, new Response.ErrorListener() {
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

    public static class putTypeEquipement {
        public putTypeEquipement(Context cxt, int idEquip, String libelle, String description, String imgLogo, String estChambre, OnEventListener onEvent) {
            context = cxt;
            onEventListener = onEvent;
            updateTypeEquipement(idEquip, libelle, description, imgLogo, estChambre);
        }

        private void updateTypeEquipement(int idEquip, String libelle, String description, String imgLogo, String estChambre) {
            String url = GlobalConstante.BASE_URL + "api/TypeEquipements/" + idEquip;
            RequestQueue queue = Volley.newRequestQueue(context);
            StringRequest putRequest = new StringRequest(Request.Method.PUT, url,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            onEventListener.onSuccess(response);
                        }
                    }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    onEventListener.onError(error);

                }
            }) {
                @Override
                public Map<String, String> getHeaders() {
                    Map<String, String> headers = new HashMap<String, String>();
                    headers.put("Authorization", "Bearer " + GlobalConstante.sTOKEN_KEY);
                    return headers;
                }

                @Override
                protected Map<String, String> getParams() {
                    Map<String, String> params = new HashMap<String, String>();
                    params.put("idEquip", String.valueOf(idEquip));
                    params.put("libelle", libelle);
                    params.put("description", description);
                    params.put("imgLogo", imgLogo);
                    params.put("estChambre", estChambre);
                    return params;
                }
            };
            queue.add(putRequest);
        }
    }

    public static class deleteTypeEquipement {
        public deleteTypeEquipement(Context cxt, int idEquip, OnEventListener onEvent) {
            context = cxt;
            onEventListener = onEvent;
            delTypeEquipement(idEquip);
        }

        private void delTypeEquipement(int idEquip) {
            String url = GlobalConstante.BASE_URL + "api/TypeEquipements" + idEquip;
            RequestQueue queue = Volley.newRequestQueue(context);
            StringRequest deleteRequest = new StringRequest(Request.Method.DELETE, url,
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
                    }) {
                @Override
                public Map<String, String> getHeaders() {
                    Map<String, String> headers = new HashMap<String, String>();
                    headers.put("Authorization", "Bearer " + GlobalConstante.sTOKEN_KEY);
                    return headers;
                }

                @Override
                protected Map<String, String> getParams() {
                    Map<String, String> params = new HashMap<String, String>();
                    params.put("idEquip", String.valueOf(idEquip));
                    return params;
                }
            };
            queue.add(deleteRequest);
        }
    }
}
