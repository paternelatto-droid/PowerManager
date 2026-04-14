package com.multiprocess.power_manager.Utils.OnEvent;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.ModelData.OpAccessS;

public interface OnEventCollectionOpAccess {
    void onSuccessResponse(OpAccessS col);
    void onErrorResponse(VolleyError volleyError);
    void onErrorResponse(Exception e);
}
