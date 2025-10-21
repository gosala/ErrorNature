package com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap;

import static android.content.ContentValues.TAG;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.successIds;

import android.app.Activity;
import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;

import androidx.annotation.LongDef;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.OccationEdit;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ShareFrame;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class ApiHandler {

    private static ApiHandler instance;
    private final String apiUrl;

    private ApiHandler(String apiUrl) {
        this.apiUrl = apiUrl;
    }

    public static synchronized ApiHandler getInstance(String apiUrl) {
        if (instance == null) {
            instance = new ApiHandler(apiUrl);
        }
        return instance;
    }

    public void makeRequest(String sourceImg, String targetImg, String id, String type, String from,boolean isEnhance, Context context) {
        new ApiRequestTask(context,isEnhance).execute(sourceImg, targetImg, id, type, from);
    }

    private class ApiRequestTask extends AsyncTask<String, Void, String> {
        Context mcontext;
        Dialog noServerDialog;
        Dialog noserverNullDialog;
        String finalId;
        public int count = 1;
        String jsonString;
        boolean isEnhance;
        private Handler mHandler;

        private static final int NOTIFICATION_TIMEOUT_MS = 15000;

        private boolean mNotificationReceived;

        public ApiRequestTask(Context mcontext,boolean isEnhance) {
            this.mcontext = mcontext;
            this.isEnhance=isEnhance;
            mHandler = new Handler(Looper.getMainLooper());
        }
        @Override
        protected String doInBackground(String... params) {
            if ((apiUrl != null)) {
                if ((apiUrl != null) && ((apiUrl.contains("https")) || (apiUrl.contains("http")))) {
                    String sourceImg = params[0];
                    String targetImg = params[1];
                    File file = new File(sourceImg);
                    OkHttpClient client = new OkHttpClient.Builder().connectTimeout(1, TimeUnit.MINUTES).readTimeout(1, TimeUnit.MINUTES).build();
                    String originalFileName = targetImg;
                    String fcmToken = "";
                    String appCheck = "";
                    String queryParameter = "app_name=NaturePhotoFramesandEditor";

                    if (CommonMethods.getInstance() != null) {
                        if (CommonMethods.getInstance().getFcmToken() != null) {
                            fcmToken = CommonMethods.getInstance().getFcmToken();
                        }
                        if (CommonMethods.getInstance().getTokenGenerated() != null) {
                            appCheck = CommonMethods.getInstance().getTokenGenerated();
                        } else {
                          //  Log.d("checktooken",appCheck);
                           /* if (mcontext!=null){
                                ((Activity) (mcontext)).runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        noServer();
                                    }
                                });
                            }*/

                          //  noServer();
                        }
                    }
                    if (CloudDatabase.getFirebase()!=null){
                        if (CloudDatabase.getFirebase().isAppCheckEnable()){
                            if (fcmToken!=null && appCheck!=null){
                                if ((!fcmToken.equals("")) && (!appCheck.equals(""))){
                                    Log.d("appcheckEnblsss","yessss");
                                    if (originalFileName != null) {
                                        // Log.d("originallllll",originalFileName);

                                        RequestBody requestBody = new MultipartBody.Builder()
                                                .setType(MultipartBody.FORM)
                                                .addFormDataPart("sourceImage", file.getName(), RequestBody.create(MediaType.parse("image/jpeg"), file))
                                                .build();
                                        try {
                                            Request request = new Request.Builder()
                                                    .url(apiUrl + originalFileName + "?" + queryParameter)
                                                    .post(requestBody)
                                                    .addHeader("accept", "application/json")
                                                    .addHeader("fcmtoken", fcmToken)
                                                    .addHeader("X-Firebase-AppCheck", appCheck)
                                                    .build();
                                            Log.d("request jdkasdmkasm", "doInBackground: " + request);
                                            Response response = client.newCall(request).execute();

                                            if (response.isSuccessful()) {
                                                String resp = null;
                                                if (response.body() != null) {
                                                    resp = response.body().string();
                                                }
                                                JSONObject responseJson = null;
                                                if (resp != null) {
                                                    responseJson = new JSONObject(resp);
                                                }
                                                String status = null;
                                                if (responseJson != null) {
                                                    double resultValue = responseJson.getDouble("request_id");
                                                    Log.d("resultValue", "doInBackground: " + resultValue);
                                                    DecimalFormat decimalFormat = new DecimalFormat("0.###############");
                                                    status = decimalFormat.format(resultValue);
                                                    //startNotificationTimer();
                                                }
                                                return status;

                                            } else {

                                            }
                                        } catch (JSONException e) {
                                            e.printStackTrace();
                                            Log.e("http:", e.getMessage());

                                        } catch (IOException e) {
                                            e.printStackTrace();
                                            Log.e("http:", e.getMessage());
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                            Log.e("http", e.getMessage());
                                        }
                                    }
                                }
                            }


                        }
                        else {
                            Log.d("appcheckDissss","yessss");
                            if (originalFileName != null) {
                                // Log.d("originallllll",originalFileName);

                                RequestBody requestBody = new MultipartBody.Builder()
                                        .setType(MultipartBody.FORM)
                                        .addFormDataPart("sourceImage", file.getName(), RequestBody.create(MediaType.parse("image/jpeg"), file))
                                        .build();
                                try {
                                    Request request = new Request.Builder()
                                            .url(apiUrl + originalFileName + "?" + queryParameter)
                                            .post(requestBody)
                                            .addHeader("accept", "application/json")
                                            .addHeader("fcmtoken", fcmToken)
                                            .addHeader("X-Firebase-AppCheck", appCheck)
                                            .build();
                                    Log.d("request jdkasdmkasm", "doInBackground: " + request);
                                    Response response = client.newCall(request).execute();

                                    if (response.isSuccessful()) {
                                        String resp = null;
                                        if (response.body() != null) {
                                            resp = response.body().string();
                                        }
                                        JSONObject responseJson = null;
                                        if (resp != null) {
                                            responseJson = new JSONObject(resp);
                                        }
                                        String status = null;
                                        if (responseJson != null) {
                                            double resultValue = responseJson.getDouble("request_id");
                                            Log.d("resultValue", "doInBackground: " + resultValue);
                                            DecimalFormat decimalFormat = new DecimalFormat("0.###############");
                                            status = decimalFormat.format(resultValue);
                                            //startNotificationTimer();
                                        }
                                        return status;

                                    } else {
                                      //  Log.d("statuccodee",response.message());

                                    }
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                    Log.e("http:", e.getMessage());

                                } catch (IOException e) {
                                    e.printStackTrace();
                                    Log.e("http:", e.getMessage());
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    Log.e("http", e.getMessage());
                                }
                            }
                        }
                    }



                }
            }
            return null;
        }
        /*@Override
        protected String doInBackground(String... params) {

            if ((apiUrl != null)) {
                if ((apiUrl != null) && ((apiUrl.contains("https")) || (apiUrl.contains("http")))) {

                    String sourceImg = params[0];
                    String targetImg = params[1];
                    File file=new File(sourceImg);


                   // OkHttpClient client = new OkHttpClient();
                    OkHttpClient client = new OkHttpClient.Builder().connectTimeout(1, TimeUnit.MINUTES).readTimeout(1, TimeUnit.MINUTES).build();
                    String originalFileName = targetImg;

                    if (originalFileName!=null){


                        // Now, fileNameWithoutExtension contains "mountain_17"
                        System.out.println("Filename without extension: " + originalFileName);
                        Log.d("sourceImage",file.getPath());
                        Log.d("target_image",originalFileName);
                        Log.d("apiii",apiUrl);



                        RequestBody requestBody = new MultipartBody.Builder()
                                .setType(MultipartBody.FORM)
                                // .addFormDataPart("targetImage", fileNameWithoutExtension)
                                .addFormDataPart("sourceImage", file.getName(),
                                        RequestBody.create(MediaType.parse("image/jpeg"), file))
                                .build();


                        try {




                            Request request = new Request.Builder()
                                    .url(apiUrl+originalFileName)
                                    .post(requestBody)
                                    .addHeader("accept", "application/json")
                                    .build();

                            Response response = client.newCall(request).execute();

                            Log.d("responceeee", String.valueOf(response));

                            if (response.isSuccessful()) {
                                Log.d("responceeee", "yes");
                                // Here response Handled
                                String resp = null;
                                if (response.body() != null) {
                                    resp = response.body().string();
                                }
                                Log.d("responceeee",resp);
                                JSONObject responseJson = null;
                                if (resp != null) {
                                    responseJson = new JSONObject(resp);
                                }
                                String status = null;
                                if (responseJson != null) {

                                    double resultValue = responseJson.getDouble("result");

                                    // Convert the result value to a string without formatting changes
                                    DecimalFormat decimalFormat = new DecimalFormat("0.###############");
                                    status = decimalFormat.format(resultValue);
                                    Log.d("checkkkkkkssss",status+"");
                                }
                                return status;

                            } else {

                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Log.e("http:", e.getMessage());

                        } catch (IOException e) {
                            e.printStackTrace();
                            Log.e("http:", e.getMessage());
                        } catch (Exception e) {
                            e.printStackTrace();
                            Log.e("doInBackground", e.getMessage());
                        }
                    }




                    */
        /*String fileNameWithoutSpaces = originalFileName.replaceAll("\\s", "");

                    int lastDotIndex = fileNameWithoutSpaces.lastIndexOf('.');
                    if (lastDotIndex > 0) {
                        // Remove the file extension
                        String fileNameWithoutExtension = originalFileName.substring(0, lastDotIndex);



                    } else {
                        // If there is no dot in the filename, handle accordingly
                        System.out.println("Invalid filename format");
                    }*//*



                }
            }


            return null;


        }*/

        @Override
        protected void onPostExecute(String result) {
            if (result!=null){
                finalId = result;
              //  Log.d("onPostexecuted","yes");
              //  cancelNotificationTimer();
               // startNotificationTimer();
                startNotificationTimerformove();
            }
            else {
               // Log.d("checktooken","yessssss");
                startNotificationTimer();
            }


            // Handle the ID received in the response, and make a second API call if needed
            /*if (result != null) {





                finalId = result;
               // Log.d("resultsss21",result);


                if(finalId!=null ) {
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            new ApiSecondRequestTask(finalId).execute();
                    }
                }, 2000);



                }
            } else {
                if (noServerDialog==null){
                    Log.d("no_server_3","yes");
                    noServer();
                }
            }*/
        }

        private void startNotificationTimer() {

            if (CommonMethods.getInstance()!=null){
                CommonMethods.getInstance().setFCMcome(false);
                CommonMethods.getInstance().setFCMnotCome(false);
                CommonMethods.getInstance().setResultscreenOpen(false);
                CommonMethods.getInstance().setProcessingScreenminmz(false);

                if (mcontext!=null){
                    ((Activity) (mcontext)).runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            noServerNullDialog(mcontext);
                        }
                    });
                }

                // noServer();
            }


        }

        private void startNotificationTimerformove() {

            if (CloudDatabase.getFirebase().getApiProcessingTime()!=-1){

                long delaySlash=CloudDatabase.getFirebase().getApiProcessingTime();
                long delayValue=delaySlash * 1000;


                mHandler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                   /* if (!mNotificationReceived) {
                        // Notification not received within timeout
                        cancel(true);
                        mHandler.post(new Runnable() {
                            @Override
                            public void run() {
                                // Show dialog stating server is not working
                                mHandler.removeCallbacksAndMessages(null);
                                Log.d("noServerDialog","yes");
                                noServer();
                                *//*if (finalId!=null){
                                    new ApiSecondRequestTask(finalId).execute();
                                }
                                else {
                                    noServer();
                                }*//*

                            }
                        });
                    }*/
                        // noServer();

                        if (CommonMethods.getInstance()!=null){
                            if (CommonMethods.getInstance().isFCMnotCome()){
                                CommonMethods.getInstance().setFCMcome(false);
                                CommonMethods.getInstance().setFCMnotCome(false);

                            /*CommonMethods.getInstance().setFCMcome(false);
                            CommonMethods.getInstance().setFCMnotCome(false);*/
                                if (finalId!=null){
                                    new ApiSecondRequestTask(finalId).execute();
                                }
                                else {
                                    if (mcontext!=null){
                                        ((Activity) (mcontext)).runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                noServer();
                                            }
                                        });
                                    }
                                }
                            }
                            /*else {
                                if (mcontext!=null){
                                    ((Activity) (mcontext)).runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            noServer();
                                        }
                                    });
                                }
                            }*/
                        }
                        /*else {
                            if (mcontext!=null){
                                ((Activity) (mcontext)).runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        noServer();
                                    }
                                });
                            }
                        }*/


                    }
                }, delayValue);

            }


        }

        private void cancelNotificationTimer() {
            mHandler.removeCallbacksAndMessages(null);
        }


        class ApiSecondRequestTask extends AsyncTask<String, Void, Bitmap> {
            String id;






            public ApiSecondRequestTask(String id) {
                this.id = id;
            }

            @Override
            protected Bitmap doInBackground(String... params) {
//            String idFromFirstResponse = params[0];

                if ((CloudDatabase.getFirebase().getFaceSwapTookenUrl() != null)) {
                    if (!CloudDatabase.getFirebase().getFaceSwapTookenUrl().equals("")){
                        Log.d("retryCount", String.valueOf(count));
                        String tookenUrl=CloudDatabase.getFirebase().getFaceSwapTookenUrl();
                        if ((tookenUrl != null) && ((tookenUrl.contains("https")) || (tookenUrl.contains("http")))) {

                            String imageUrl = tookenUrl+id;

                            try {
                                URL url = new URL(imageUrl);
                                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                                connection.setConnectTimeout(5000); // 5 seconds timeout

                                int responseCode = connection.getResponseCode();
                                if (responseCode == HttpURLConnection.HTTP_OK) {
                                    // Image is available, proceed to download
                                    InputStream input = connection.getInputStream();
                                    return BitmapFactory.decodeStream(input);
                                }
                                else {
                                    return null;

                                }
                            } catch (IOException e) {
                                e.printStackTrace();
                            }

                            /*// Log.d("imageUrllll",imageUrl);
                            // OkHttpClient client = new OkHttpClient();
                            OkHttpClient client = new OkHttpClient.Builder().connectTimeout(1, TimeUnit.MINUTES).readTimeout(1, TimeUnit.MINUTES).build();
                            Request request = new Request.Builder().url(imageUrl).build();

                            try {
                                Response response = client.newCall(request).execute();

                                if (response.isSuccessful()) {
                                    Log.d("imageUrllll2222",imageUrl);
                                    InputStream inputStream = response.body().byteStream();
                                    return BitmapFactory.decodeStream(inputStream);
                                }

                            } catch (IOException e) {
                                Log.d("imageUrllll333",imageUrl);
                                e.printStackTrace();
                            }

                            return null;*/


                        }
                    }

                    }
                return null;
                }


            @Override
            protected void onPostExecute(Bitmap s) {
                if (s != null) {

                    if (CommonMethods.getInstance()!=null){
                        if (CommonMethods.getInstance().isProcessingScreenminmz()){
                            CommonMethods.getInstance().setProcessingScreenminmz(false);
                            CommonMethods.getInstance().setResultBitmap(s);
                            Log.d("frommmmmcheckkk","true");
                            if (successIds!=null){
                                successIds.add(this.id);
                            }
                            Intent intent = new Intent(mcontext, ResultActivity.class);
                            intent.putExtra("isEnhancerVisible",true);
                            mcontext.startActivity(intent);
                            if (ProcessingActivity.processingInstace != null) {
                                ProcessingActivity.processingInstace.finish();
                            }

                            /*if (mcontext!=null){
                                ((Activity) (mcontext)).runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        noServer();
                                    }
                                });
                            }*/
                        }
                        else {
                            if (mcontext!=null){
                                ((Activity) (mcontext)).runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        noServer();
                                    }
                                });
                            }
                        }
                    }
                    else {
                        if (mcontext!=null){
                            ((Activity) (mcontext)).runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    noServer();
                                }
                            });
                        }
                    }








                    /*if (CloudDatabase.getFirebase().isEnableFaceSwapWithEnhancer()){
                        if (isFirstTime()){

                            if (CloudDatabase.getFirebase().getEnhanceUrlNew()!=null){
                                if (!CloudDatabase.getFirebase().getEnhanceUrlNew().equals("")){
                                    String enhancerUrl=CloudDatabase.getFirebase().getEnhanceUrlNew();

                                    new ApiThirdRequestTask(enhancerUrl,s).execute();

                                }
                                else {
                                    CommonMethods.getInstance().setResultBitmap(s);
                                    Intent intent = new Intent(mcontext, ResultActivity.class);
                                    intent.putExtra("isEnhancerVisible",true);
                                    mcontext.startActivity(intent);
                                }
                            }
                            else{
                                CommonMethods.getInstance().setResultBitmap(s);

                                Intent intent = new Intent(mcontext, ResultActivity.class);
                                intent.putExtra("isEnhancerVisible",true);
                                mcontext.startActivity(intent);
                            }


                        }
                        else {
                            CommonMethods.getInstance().setResultBitmap(s);
                            Intent intent = new Intent(mcontext, ResultActivity.class);
                            intent.putExtra("isEnhancerVisible",true);
                            mcontext.startActivity(intent);
                        }

                    }
                    else if (isEnhance){
                        if (CloudDatabase.getFirebase().getEnhanceUrlNew()!=null){
                            if (!CloudDatabase.getFirebase().getEnhanceUrlNew().equals("")){
                                String enhancerUrl=CloudDatabase.getFirebase().getEnhanceUrlNew();
                                new ApiThirdRequestTask(enhancerUrl,s).execute();
                            }
                            else {
                                CommonMethods.getInstance().setResultBitmap(s);
                                Intent intent = new Intent(mcontext, ResultActivity.class);
                                intent.putExtra("isEnhancerVisible",true);
                                mcontext.startActivity(intent);
                            }
                        }
                        else{
                            CommonMethods.getInstance().setResultBitmap(s);

                            Intent intent = new Intent(mcontext, ResultActivity.class);
                            intent.putExtra("isEnhancerVisible",true);
                            mcontext.startActivity(intent);
                        }
                    }
                    else {
                        CommonMethods.getInstance().setResultBitmap(s);

                        Intent intent = new Intent(mcontext, ResultActivity.class);
                        intent.putExtra("isEnhancerVisible",true);
                        mcontext.startActivity(intent);
                    }*/


                } else {
                   // handleImageUnavailable();
                   // checkCount();
                    if (mcontext!=null){
                        ((Activity) (mcontext)).runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                noServer();
                            }
                        });
                    }



                }
            }

           /* private void handleImageUnavailable() {
                retryCount++;
                if (retryCount < MAX_RETRY_COUNT) {
                    // Retry after a delay
                    //execute();
                    new ApiSecondRequestTask(finalId).execute();
                } else {
                    // Maximum retries reached, handle accordingly
                    if (noServerDialog==null){
                        Log.d("no_server_6","yes");
                        noServer();
                    }
                }
            }*/

           /* public Bitmap decodeBase64ToBitmap(String base64String) {
                // Remove data:image/png;base64, if it's included in the base64String
                String pureBase64Encoded = base64String.replaceFirst("data:image/[a-zA-Z]+;base64,", "");

                // Decode the Base64 string to a byte array
                byte[] decodedBytes = Base64.decode(pureBase64Encoded, Base64.DEFAULT);

                // Convert the byte array to a Bitmap
                return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
            }*/

        }

        class ApiThirdRequestTask extends AsyncTask<String,Void,Bitmap>{

            String BASE_URL;
            Bitmap savedBitmap;
            Bitmap bitmap;
            Bitmap apiCartoonBitmap;






            public ApiThirdRequestTask(String BASE_URL,Bitmap bitmapFs) {
                this.BASE_URL = BASE_URL;
                this.savedBitmap=bitmapFs;
            }

            @Override
            protected Bitmap doInBackground(String... strings) {
                if (BASE_URL != null) {
                    try {
                        OkHttpClient client = new OkHttpClient.Builder().connectTimeout(1, TimeUnit.MINUTES).readTimeout(1, TimeUnit.MINUTES).build();

                        if (savedBitmap != null ) {
                            Bitmap resizedBitmap = Bitmap.createScaledBitmap(savedBitmap, 720, 1280, true);
                            bitmap = resizedBitmap;
                        }

                        // Compress the bitmap
                        if (bitmap != null) {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            // Convert to base64
                            String base64Image = Base64.encodeToString(byteArray, Base64.DEFAULT);
                            JSONObject jsonParams = new JSONObject();

                            jsonParams.put("in_img", base64Image);
                            jsonParams.put("fromApp", "NaturePhotoFrames");

                            RequestBody requestBody = RequestBody.create(MediaType.parse("application/json"), jsonParams.toString());

                            String completeUrl = BASE_URL;
                            //Log.d("baseeee_urlll",BASE_URL);

                            // Log.d(TAG, "completeUrl: " + completeUrl);
                            if (completeUrl != null) {
                                if ((completeUrl.contains("https")) || (completeUrl.contains("http"))) {
                                    if (!completeUrl.equals("")) {
                                        Request request = new Request.Builder().url(completeUrl).addHeader("Content-Type", "application/json").post(requestBody).build();
                                        Response response = client.newCall(request).execute();
                                        int statusCode = response.code();
                                        System.out.println("HTTP Status Code: " + statusCode);
                                        if (response.isSuccessful()) {
                                            // Here response Handled
                                            String resp = response.body().string();
                                            JSONObject responseJson = new JSONObject(resp);
                                            String status = responseJson.getString("result");
                                            status = status.trim();
                                            byte[] decodedBytes = new byte[0];
                                            try {
                                                decodedBytes = Base64.decode(status, Base64.DEFAULT);

                                            } catch (IllegalArgumentException e) {
                                                e.printStackTrace();
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }
                                            apiCartoonBitmap = BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
                                           /* runOnUiThread(new Runnable() {
                                                @Override
                                                public void run() {


                                                    Log.d("bitmapHeight", String.valueOf(apiCartoonBitmap.getHeight()));
                                                    Log.d("bitmapWidth", String.valueOf(apiCartoonBitmap.getWidth()));


                                                    outputImage.setImageBitmap(apiCartoonBitmap);
                                                }
                                            });*/
                                        } else if (statusCode == 500) {
                                           /* runOnUiThread(new Runnable() {
                                                @Override
                                                public void run() {
                                                    Log.d("issssssssu","1");




                                                    noServerFound();
                                                }
                                            });*/
                                            return null;
                                        }
                                    } else {
                                       /* runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                Log.d("issssssssu","2");



                                                noServerFound();
                                            }
                                        });*/
                                        return null;
                                    }
                                } else {
                                   /* runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            Log.d("issssssssu","3");




                                            noServerFound();
                                        }
                                    });*/
                                    return null;
                                }
                            }
                        }

                    } catch (IOException e) {
                        e.printStackTrace();
                        // 'noServerFound()' dialog on the main (UI) thread
                        Log.d(TAG, "doInBackground: " + e.getMessage());
                    } catch (JSONException e) {
                        e.printStackTrace();
                        // 'noServerFound()' dialog on the main (UI) thread
                        Log.d(TAG, "doInBackground: " + e.getMessage());
                    }
                } else {
                   /* runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Log.d("issssssssu","4");





                            noServerFound();
                        }
                    });*/
                    return null;
                }
                return apiCartoonBitmap;
            }

            @Override
            protected void onPostExecute(Bitmap s) {
                if (s != null) {

                    CommonMethods.getInstance().setResultBitmap(s);
                    Intent intent = new Intent(mcontext, ResultActivity.class);
                    intent.putExtra("isEnhancerVisible",false);
                    mcontext.startActivity(intent);
                    if (ProcessingActivity.processingInstace != null) {
                        ProcessingActivity.processingInstace.finish();
                    }


                } else {
                    // handleImageUnavailable();
                   // checkCount();
                    if (noServerDialog==null){
                        Log.d("no_server_6","yes");
                        if (mcontext!=null){
                            ((Activity) (mcontext)).runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    noServer();
                                }
                            });
                        }
                    }



                }
            }
        }

        public void checkCount() {
            if (count < 5) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        System.out.println("Api Service loop call count   ::"+count);
                        count++;
                        if(finalId!=null && !finalId.isEmpty()) {
                            new ApiSecondRequestTask(finalId).execute();
                        }
                    }
                }, 2000);
            }
            else {
                if (noServerDialog==null){
                    Log.d("no_server_6","yes");
                    if (mcontext!=null){
                        ((Activity) (mcontext)).runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                noServer();
                            }
                        });
                    }
                }
            }
        }

        public void noServer() {
            if (mcontext!=null){
                if (mcontext instanceof ProcessingActivity && !((Activity) mcontext).isFinishing()) {
                   // ((ProcessingActivity)mcontext).addLoadingText();
                    noServerDialog = new Dialog(mcontext);
                    noServerDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    noServerDialog.setContentView(R.layout.dialog_wait_or_notify);
                    noServerDialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    noServerDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                    noServerDialog.getWindow().setGravity(Gravity.CENTER);
                    noServerDialog.setCancelable(false);
                    noServerDialog.show();

                    final CardView wait_dialog = noServerDialog.findViewById(R.id.waitBtn);
                    final CardView notify_dialog = noServerDialog.findViewById(R.id.notifyBtn);

                    notify_dialog.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            AnalyticsHelper.trackClick("notify_dialog","ApiHandler");
                            if (noServerDialog.isShowing()) {
                                noServerDialog.dismiss();
                            }
                            noServerDialog.dismiss();
                       /* Intent intent = new Intent(mcontext, Home.class);
                        mcontext.startActivity(intent);*/
                            CommonMethods.getInstance().setResultscreenOpen(false);
                            if (mcontext!=null) {
                                if (mcontext instanceof ProcessingActivity) {
                                    Intent intent = new Intent(mcontext, Home.class);
                                    intent.putExtra("fromSave", "true");
                                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                    mcontext.startActivity(intent);

                                }
                            }


                        }
                    });
                    wait_dialog.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            AnalyticsHelper.trackClick("wait_dialog","ApiHandler");
                            if (noServerDialog.isShowing()) {
                                noServerDialog.dismiss();
                            }
                            noServerDialog.dismiss();
                        }
                    });
                }
            }



        }

        public void noServerNullDialog(Context aContext){
            if (aContext!=null){
                if (aContext instanceof ProcessingActivity && !((Activity) aContext).isFinishing()) {

                    // ((ProcessingActivity)mcontext).addLoadingText();
                    noserverNullDialog = new Dialog(aContext);
                    noserverNullDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                    noserverNullDialog.setContentView(R.layout.dialog_no_server);
                    noserverNullDialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    noserverNullDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                    noserverNullDialog.getWindow().setGravity(Gravity.CENTER);
                    noserverNullDialog.setCancelable(false);
                    if (noserverNullDialog!=null && !noserverNullDialog.isShowing()) {
                        noserverNullDialog.show();
                    }

                    final TextView go_homee = noserverNullDialog.findViewById(R.id.cancel_warning_dialog);

                    go_homee.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            AnalyticsHelper.trackClick("go_homee","ApiHandler");
                            if (noserverNullDialog.isShowing()) {
                                noserverNullDialog.dismiss();
                            }
                            noserverNullDialog.dismiss();
                       /* Intent intent = new Intent(mcontext, Home.class);
                        mcontext.startActivity(intent);*/
                            CommonMethods.getInstance().setResultscreenOpen(false);
                            if (aContext!=null) {
                                if (aContext instanceof ProcessingActivity) {
                                    Intent intent = new Intent(aContext, Home.class);
                                    intent.putExtra("fromSave", "true");
                                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                    aContext.startActivity(intent);

                                }
                            }


                        }
                    });

                }
            }


        }
        public boolean isFirstTime() {
            if (mcontext!=null){
                SharedPreferences preferences = mcontext.getSharedPreferences("isFirsttimefaceswap", Context.MODE_PRIVATE);
                boolean ranBefore = preferences.getBoolean("FaceSwapFirstTime", false);
                if (!ranBefore) {
                    // first time
                    SharedPreferences.Editor editor = preferences.edit();
                    editor.putBoolean("FaceSwapFirstTime", true);
                    editor.commit();
                }
                return !ranBefore;
            }
            return false;

        }
    }




}
