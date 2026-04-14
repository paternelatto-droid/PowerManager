package com.multiprocess.power_manager.Utils.OnEvent;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.ModelData.ReservationS;

public interface OnEventCollectionReserv {
    void onSuccessResponse(ReservationS col);
    void onErrorResponse(VolleyError volleyError);
    void onErrorResponse(Exception e);
}
