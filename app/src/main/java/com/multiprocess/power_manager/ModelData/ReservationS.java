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
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionReserv;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventListener;
import com.multiprocess.power_manager.Utils.GlobalConstante;
import com.multiprocess.power_manager.Utils.serviceUtils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ReservationS extends ArrayList<Reservation> {
    static Context context;
    static OnEventListener onEventListener;
    static OnEventCollectionReserv mCallback;
    static ReservationS colReservation = new ReservationS();

    public static class getReservation{
        public getReservation (Context cntx, OnEventCollectionReserv onEvent) {
            context = cntx;
            mCallback = onEvent;
            chagerReservation();
        }

        private void chagerReservation() {
            String url = GlobalConstante.BASE_URL + "api/Reservations";
            Volley.newRequestQueue(context).add(
                    new JsonRequest<JSONArray>(Request.Method.GET, url, null,
                            new Response.Listener<JSONArray>() {
                                @Override
                                public void onResponse(JSONArray response) {
                                    colReservation.clear();
                                    try{
                                        for(int i = 0; i < response.length(); i++) {
                                            Reservation re = new Reservation();
                                            JSONObject o = response.getJSONObject(i);
                                            re.setIdReserv(o.getInt("idReserv"));
                                            re.setIdCh(o.getInt("idCh"));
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
                                            re.setEtat(o.getString("etat"));
                                            colReservation.add(re);
                                        }

                                        mCallback.onSuccessResponse(colReservation);
                                    } catch (JSONException e) {
                                        e.printStackTrace();
                                    }
                                }
                            },
                            new Response.ErrorListener() {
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

    public static class getReservationNext{

        public getReservationNext (Context cntx, int idCh, OnEventListener onEvent) {
            context = cntx;
            onEventListener = onEvent;
            chagerReservationNext(idCh);
        }

        private void chagerReservationNext(int idCh) {
            String url = GlobalConstante.BASE_URL + "api/Reservations/next?idCh="+idCh;
            Volley.newRequestQueue(context).add(
                    new JsonRequest<JSONObject>(Request.Method.GET, url, null,
                            new Response.Listener<JSONObject>() {
                                @Override
                                public void onResponse(JSONObject response) {
                                    Log.v("ReservationNex",url);
                                    onEventListener.onSuccessObject(response);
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
                        protected Response<JSONObject> parseNetworkResponse(
                                NetworkResponse response) {
                            try {
                                String jsonString = new String(response.data,
                                        HttpHeaderParser
                                                .parseCharset(response.headers));
                                return Response.success(new JSONObject(jsonString),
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
    public static class postReservation{
        public postReservation (Context cntx, JSONObject jsonObject, OnEventListener onEvent) {
            context = cntx;
            onEventListener = onEvent;
            ajouterReservation(jsonObject);
        }

        private void ajouterReservation(JSONObject jsonParamas) {
            RequestQueue queue = Volley.newRequestQueue(context);
            String url = GlobalConstante.BASE_URL + "api/Reservations";
            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST,
                    url, jsonParamas, new Response.Listener<JSONObject>() {
                @Override
                public void onResponse(JSONObject response) {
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
                public Map<String, String> getHeaders() {
                    HashMap<String, String> params = new HashMap<String, String>();
                    params.put("Authorization", "Bearer " + GlobalConstante.sTOKEN_KEY);
                    return params;
                }
            };
            queue.add(jsonObjectRequest);
        }
    }

    public static class putReservation{
        public putReservation (Context cntx, int idReserv, int idCh, int idClient, String DateEntree, String DateSortie, String etatReser, String dateCreation, int utilCrea, String observation, OnEventListener onEvent) {
            context = cntx;
            onEventListener = onEvent;
            updateReservation(idReserv, idCh, idClient, DateEntree, DateSortie, etatReser, dateCreation, utilCrea, observation);
        }

        private void updateReservation(int idReserv, int idCh, int idClient, String dateEntree, String dateSortie, String etatReser, String dateCreation, int utilCrea, String observation) {
            String url = GlobalConstante.BASE_URL + "api/Reservations/" + idReserv;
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
                    params.put("idReserv", String.valueOf(idReserv));
                    params.put("idCh", String.valueOf(idCh));
                    params.put("idClient", String.valueOf(idClient));
                    params.put("dateEntree", dateEntree);
                    params.put("dateSortie", dateSortie);
                    params.put("etatReser", etatReser);
                    params.put("dateCreation", dateCreation);
                    params.put("utilCrea", String.valueOf(utilCrea));
                    params.put("observation", observation);
                    return params;
                }
            };
            queue.add(putRequest);
        }
    }

    public static class deleteReservation{
        public deleteReservation (Context cntx, int idReserv, OnEventListener onEvent) {
            context = cntx;
            onEventListener = onEvent;
            delReservation(idReserv);
        }

        private void delReservation(int idReserv) {
            String url = GlobalConstante.BASE_URL + "api/Reservations/" + idReserv;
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
                protected Map<String, String> getParams(){
                    Map<String, String> params = new HashMap<String, String>();
                    params.put("idReserv",String.valueOf(idReserv) );
                    return params;
                }
            };
            queue.add(deleteRequest);
        }
    }
}
