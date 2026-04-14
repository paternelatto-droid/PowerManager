package com.multiprocess.power_manager.Utils.OnEvent;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.ModelData.UtilisateurS;

public interface OnEventCollectionUtilisateur {
    void onSuccessResponse(UtilisateurS col);
    void onErrorResponse(VolleyError volleyError);
    void onErrorResponse(Exception e);
}
