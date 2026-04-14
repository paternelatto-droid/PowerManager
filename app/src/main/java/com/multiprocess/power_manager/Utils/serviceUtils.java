package com.multiprocess.power_manager.Utils;

import static com.multiprocess.power_manager.Utils.GlobalFunction.pDialog;

import android.app.ProgressDialog;
import android.content.Context;
import android.util.Log;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkError;
import com.android.volley.NetworkResponse;
import com.android.volley.NoConnectionError;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpHeaderParser;
import com.multiprocess.power_manager.R;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.UnsupportedEncodingException;

public class serviceUtils {

    public static ProgressDialog showProgressDialog(Context context, String message){
        ProgressDialog mDialog = new ProgressDialog(context);
        mDialog.setMessage(message);
        mDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        mDialog.setCancelable(false);
        mDialog.show();
        return mDialog;
    }

    public static void volleyError(Context context, VolleyError error){

        Log.v("ERROR***2",error.networkResponse.toString());
        if (error instanceof NetworkError) {
            Log.v("ERROR***2NetWorkError",String.valueOf(error.getMessage()) );
            if (pDialog != null){
                if (pDialog.isShowing())
                    pDialog.dismiss();
            }
            Toast.makeText(context,
                    context.getString(R.string.internet_error),
                    Toast.LENGTH_LONG).show();

        } else if (error instanceof TimeoutError || error instanceof NoConnectionError) {
            if (pDialog != null){
                if (pDialog.isShowing())
                    pDialog.dismiss();
            }
            Toast.makeText(context,
                    context.getString(R.string.timeout_error),
                    Toast.LENGTH_LONG).show();
        } else if (error instanceof AuthFailureError) {
            if (pDialog != null){
                if (pDialog.isShowing())
                    pDialog.dismiss();
            }
            Toast.makeText(context,
                    context.getString(R.string.auth_error),
                    Toast.LENGTH_LONG).show();
        } else if (error instanceof ServerError) {

            DecodeError(context, error);

        }
    };

    private static void DecodeError(Context context, VolleyError error) {
        NetworkResponse response = error.networkResponse;
        try {
            String res = new String(response.data,
                    HttpHeaderParser.parseCharset(response.headers, "utf-8"));
            // Now you can use any deserializer to make sense of data
            Log.v("ERROR***",res);
            JSONObject obj = new JSONObject(res);
            if (!obj.isNull("Message")){
                Toast.makeText(context,
                        obj.getString("Message"),
                        Toast.LENGTH_LONG).show();
            }else if (!obj.isNull("error")){
                Toast.makeText(context,
                        obj.getString("error"),
                        Toast.LENGTH_LONG).show();
            }

        } catch (UnsupportedEncodingException e1) {
            // Couldn't properly decode data to string
            e1.printStackTrace();
        } catch (JSONException e2) {
            // returned data is not JSONObject?
            e2.printStackTrace();
        }
    }

}
