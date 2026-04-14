package com.multiprocess.power_manager.Utils.OnEvent;

import com.android.volley.VolleyError;

import org.json.JSONArray;
import org.json.JSONObject;

public interface OnEventListener<T> {
        public void onSuccess(T object);
        public void onSuccessObject(JSONObject object);
        public void onSuccessArray(JSONArray jsonArray);
        public void onError(VolleyError error);
//        public void onFailure(Exception e);
}
