package com.multiprocess.power_manager.Utils.OnEvent;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.ModelData.TypeTraitementS;

public interface OnEventCollectionTypeTraitement {
    void onSuccessResponse(TypeTraitementS col);
    void onErrorResponse(VolleyError volleyError);
    void onErrorResponse(Exception e);
}
