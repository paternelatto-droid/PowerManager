package com.multiprocess.power_manager.Utils.OnEvent;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.ModelData.ChambreReservS;

public interface OnEventCollectionChambreReserv {
    void onSuccessResponse(ChambreReservS col);
    void onErrorResponse(VolleyError volleyError);
    void onErrorResponse(Exception e);
}
