package com.multiprocess.power_manager.Utils.OnEvent;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.ModelData.SyntaxeS;

public interface OnEventCollectionSyntaxe {
    void onSuccessResponse(SyntaxeS col);
    void onErrorResponse(VolleyError volleyError);
    void onErrorResponse(Exception e);
}
