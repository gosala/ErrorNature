package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.sObj;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;

import androidx.annotation.NonNull;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;




public class AppHelper {

    public final static String RATING_PREFERENCES = "ratingpreferences";
    // for all utils
//    public static void displayMyAd(){
//        if(AppData.getData().getShowInterstitialAd() != null){
//            if("true".equals(AppData.getData().getShowInterstitialAd())){
//                if (entery != null) {
//                    entery.mInAd.show();
//                }
//            }
//        }
//
//    }

    public static boolean isNetworkAvailable(Context context) {

        boolean connected = false;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        //we are connected to a network

        if (connectivityManager != null) {
//            assert connectivityManager != null;
            connected = connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_MOBILE).getState() == NetworkInfo.State.CONNECTED ||
                    connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_WIFI).getState() == NetworkInfo.State.CONNECTED;
        }

        return connected;
    }

    public static void shareAppLink(Context context) {
        Intent sharingIntent = new Intent(Intent.ACTION_SEND);
//                sharingIntent.setType("text/plain");
        sharingIntent.setType("text/*");
        sharingIntent.putExtra(Intent.EXTRA_SUBJECT, R.string.app_name);
        String sAux = "\n";
        sAux = sAux + "https://play.google.com/store/apps/details?id=" + context.getPackageName();
        sharingIntent.putExtra(Intent.EXTRA_TEXT, sAux);
        context.startActivity(Intent.createChooser(sharingIntent, "Shearing Option"));
    }

    public static void rateOurAPP(Context context) {

        context.startActivity(new Intent(Intent.ACTION_VIEW,
                Uri.parse("https://play.google.com/store/apps/details?id=" + context.getPackageName())));
    }

    public static boolean isRatingDone(Context context) {

        SharedPreferences sharedpreferences = context.getSharedPreferences(RATING_PREFERENCES, Context.MODE_PRIVATE);
        return sharedpreferences.getBoolean("rate", false);
    }

    public static void setRatingDone(Context context) {

        context.getSharedPreferences(RATING_PREFERENCES, Context.MODE_PRIVATE).edit().putBoolean("rate", true).apply();


    }


    public static AdSize getAdSize(Context context, View adContainerView) {
        // Determine the screen width (less decorations) to use for the ad width.
        WindowManager windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        Display display = windowManager.getDefaultDisplay();

        DisplayMetrics outMetrics = new DisplayMetrics();
        display.getMetrics(outMetrics);

        float density = outMetrics.density;

        float adWidthPixels = adContainerView.getWidth();

        // If the ad hasn't been laid out, default to the full screen width.
        if (adWidthPixels == 0) {
            adWidthPixels = outMetrics.widthPixels;
        }

        int adWidth = (int) (adWidthPixels / density);

        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, adWidth);
    }

    public static void displayFBAD(Context context){
       // Log.d("showFbad",CloudDatabase.getFirebase().getShowInterstitialAd());
        if (CloudDatabase.getFirebase().getShowInterstitialAd() != null) {
            if (CloudDatabase.getFirebase().getShowInterstitialAd().equals("true")) {
                /*if (sObj != null) {
                    if (sObj.mInterstitialAdAllFlor != null) {
                        sObj.mInterstitialAdAllFlor.show((Activity) context);
                    } else {
                        sObj.loadInterstitialAllFlor();
                    }
                }*/
//                context.startActivity(new Intent(context, LoadingAd.class));
            }
        }
    }

/*    public static void displaAMInterstitial(Context context) {
//        context.startActivity(new Intent(context, LoadingAd.class));
        if (sObj != null) {
            if (sObj.mInterstitialAdHighFlor != null) {
                sObj.mInterstitialAdHighFlor.show((Activity) context);
            } else if (sObj.mInterstitialAdMidFlor != null) {
                sObj.mInterstitialAdMidFlor.show((Activity) context);
            } else if (sObj.mInterstitialAdAllFlor != null) {
                sObj.mInterstitialAdAllFlor.show((Activity) context);
            } else {
                sObj.loadGoogleAdAllFlor();
            }
        }
    }*/

    /*private static void loadAndServeAd(Context context) {
        AdRequest adRequest = new AdRequest.Builder().build();
        InterstitialAd.load(
                context,
                context.getString(R.string.interstitial_ad),
                adRequest,
                new InterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                        interstitialAd.show((Activity) context);
                        interstitialAd.setFullScreenContentCallback(
                                new FullScreenContentCallback() {
                                    @Override
                                    public void onAdDismissedFullScreenContent() {
                                    }

                                    @Override
                                    public void onAdFailedToShowFullScreenContent(AdError adError) {
                                    }

                                    @Override
                                    public void onAdShowedFullScreenContent() {
                                        Log.d("TAG", "The ad was shown.");
                                    }
                                });


                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        // Handle the error
                    }


                });
    }*/

    private static void displaFBInterstitial(Context context) {
    }

}
