package com.multiprocess.power_manager.Utils.OnEvent;

import com.android.volley.VolleyError;
import com.multiprocess.power_manager.ModelData.JournalActionS;

public interface OnEventCollectionJournal {
    void onSuccessResponse(JournalActionS col);
    void onErrorResponse(VolleyError volleyError);
    void onErrorResponse(Exception e);
}
