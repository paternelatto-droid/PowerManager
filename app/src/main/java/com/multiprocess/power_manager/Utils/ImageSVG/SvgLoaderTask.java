package com.multiprocess.power_manager.Utils.ImageSVG;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class SvgLoaderTask extends AsyncTask<Void, Void, String> {
    private Context context;
    private Uri svgUri;
    private SvgLoadListener listener;

    public SvgLoaderTask(Context context, Uri svgUri, SvgLoadListener listener) {
        this.context = context;
        this.svgUri = svgUri;
        this.listener = listener;
    }

    @Override
    protected String doInBackground(Void... params) {
        return loadSvgFromUri();
    }

    @Override
    protected void onPostExecute(String svgCode) {
        if (listener != null) {
            listener.onSvgLoadComplete(svgCode);
        }
    }

    private String loadSvgFromUri() {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            if (svgUri!=null){
                InputStream inputStream = contentResolver.openInputStream(svgUri);

                if (inputStream != null) {
                    return readInputStream(inputStream);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return null;
    }

    private String readInputStream(InputStream inputStream) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder stringBuilder = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            stringBuilder.append(line).append("\n");
        }

        inputStream.close();
        return stringBuilder.toString();
    }

    public interface SvgLoadListener {
        void onSvgLoadComplete(String svgCode);
    }
}
