package com.multiprocess.power_manager.Utils.OnEvent;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.ModelData.ProfilS;

public interface OnEventCollectionProfil {
    void onSuccessResponse(ProfilS col);
    void onErrorResponse(VolleyError volleyError);
    void onErrorResponse(Exception e);
}
