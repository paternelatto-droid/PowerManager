package com.multiprocess.power_manager.Utils.OnEvent;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.ModelData.ModuleGsmS;

public interface OnEventCollectionModuleSms {
    void onSuccessResponse(ModuleGsmS col);
    void onErrorResponse(VolleyError volleyError);
    void onErrorResponse(Exception e);
}
