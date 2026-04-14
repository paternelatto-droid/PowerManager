package com.multiprocess.power_manager.ModelData;

import android.content.Context;
import android.util.Log;

import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.JsonRequest;
import com.android.volley.toolbox.Volley;
import com.multiprocess.power_manager.Utils.OnEvent.OnEventCollectionChambreReserv;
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

public class ChambreReservS extends ArrayList<ChambreReserv>  implements Serializable {
    static Context context;
    static OnEventCollectionChambreReserv mCallCollecReserv;
    static ChambreReservS colReservations = new ChambreReservS();

    public static class getChambresReserv{
        public getChambresReserv(Context cntx,OnEventCollectionChambreReserv onEventCollection) {
            context = cntx;
            mCallCollecReserv = onEventCollection;
            colReservations.clear();
            chargerChambresReserv();
        }
        public getChambresReserv(OnEventCollectionChambreReserv onEventCollection) {
            mCallCollecReserv = onEventCollection;
            colReservations.clear();
            chargerChambresReserv();
        }
        private void chargerChambresReserv(){
            colReservations.clear();
            String url = GlobalConstante.BASE_URL+"api/Chambres/Reserv";
            //Log.v("TAG URL",url);
            Volley.newRequestQueue(context).add(
                    new JsonRequest<JSONArray>(Request.Method.GET, url, null,
                            new Response.Listener<JSONArray>() {
                                @Override
                                public void onResponse(JSONArray response) {
                                    //Log.v("TAG response", response.toString());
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
                                            //if (!o.isNull("idReserv")){
                                                ar.setIdReserv(o.getInt("idReserv"));
                                                ar.setIdClient(o.getInt("idClient"));
                                                ar.setDateEntree(o.getString("DateEntree"));
                                                ar.setDateSortie(o.getString("DateSortie"));
                                                ar.setEtatReser(o.getString("etatReser"));
                                                ar.setDateCreation(o.getString("dateCreation"));
                                                ar.setUtilCrea(o.getInt("utilCrea"));
                                                ar.setObservation(o.getString("observation"));
                                                ar.setNomClient(o.getString("nomClient"));
                                                ar.setPrenomClient(o.getString("prenomClient"));
                                            ar.setNumCellulaire(o.getString("numCellulaire"));

                                            ar.setMaxCom(o.getInt("maxCom"));
                                            ar.setTypeTraitement(o.getInt("typeTraitement"));
                                            ar.setSynOn(o.getString("synOn"));
                                            ar.setSynOff(o.getString("synOff"));
                                            ar.setReponseOnn(o.getString("reponseOnn"));
                                            ar.setReponseOfff(o.getString("reponseOfff"));

                                                // }

                                            colReservations.add(ar);
                                        }
                                        mCallCollecReserv.onSuccessResponse(colReservations);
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


}
