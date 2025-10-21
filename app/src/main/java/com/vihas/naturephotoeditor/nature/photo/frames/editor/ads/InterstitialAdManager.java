package com.vihas.naturephotoeditor.nature.photo.frames.editor.ads;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

import androidx.annotation.NonNull;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.interfaces.InterstitialListener;

public class InterstitialAdManager {
    private static InterstitialAdManager instance;
    private InterstitialAd homeInterstitial;
    private InterstitialAd resultInterstitial;
    private InterstitialAd languageInterstitial;
    private InterstitialAd imageSelInterstitial;
    LoadingDialog loadingDialog;
    boolean IAPpurchaseUser;
    private SharedPreferences sharedPrefer;

    public static synchronized InterstitialAdManager getInstance() {
        if (instance == null) {
            instance = new InterstitialAdManager();
        }
        return instance;
    }

    public void loadInterstitialAd(Activity activity, String interstitialId1, String interstitialId2, String placement, boolean showInterstitial) {
        sharedPrefer = activity.getSharedPreferences("SUBSCRIBE", Context.MODE_PRIVATE);
        long startTime = System.currentTimeMillis();
        IAPpurchaseUser = sharedPrefer.getBoolean("ITEM_OWNED", false);

        if (IAPpurchaseUser) {
            return;
        }

        if (isAdLoaded(placement)) {
            Log.d("InterstitialAdManager", "Ad for " + placement + " is already loaded, skipping reload.");
            return;
        }

        if (!showInterstitial) {
            Log.d("InterstitialAdManager", "Ad load skipped for " + placement + " due to remote config rules.");
            return;
        }
        AdRequest adRequest = new AdRequest.Builder().build();
//        loadInterstitialAdFallback(activity,interstitialId1,interstitialId2,placement,showInterstitial);


        if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().isEnableHigheCPM()) {

            Log.d("InterstitialAdManager", "Loading interstitial ad for " + placement + " with primary ID: " + interstitialId1);
            String selectedAdId = interstitialId1;
            Log.d("InterstitialAdManager", "Selected Ad ID for " + placement + ": " + selectedAdId);
            InterstitialAd.load(activity, selectedAdId, adRequest, new InterstitialAdLoadCallback() {
                @Override
                public void onAdLoaded(@NonNull  InterstitialAd interstitialAd) {
                    long endTime = System.currentTimeMillis();
                    long loadTime = endTime - startTime;
                    Log.d("AdLoadTime", "Ad for " + placement + " loaded in " + loadTime + " ms");

                    setLoadedAd(placement, interstitialAd);
                    Log.d("InterstitialAdManager", "Primary ad loaded for " + placement + " with ID: " + selectedAdId);
                    interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                        @Override
                        public void onAdDismissedFullScreenContent() {
                            AdManager.isInterstitialAdShowing = false;
                            Log.d("InterstitialAdManager", "Ad for " + placement + " dismissed. Resetting loaded ad.");
                            resetLoadedAd(placement);
                        }

                        @Override
                        public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                            Log.e("InterstitialAdManager", "Ad for " + placement + " failed to show: " + adError.getMessage());
                        }

                        @Override
                        public void onAdShowedFullScreenContent() {
                            Log.d("InterstitialAdManager", "Ad for " + placement + " is being shown.");
                        }
                    });
                }

                @Override
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    AdManager.isInterstitialAdShowing = false;
                    Log.e("InterstitialAdManager", "Primary ad for " + placement + " failed to load: " + loadAdError.getMessage());
                    loadInterstitialAdFallback(activity, interstitialId1, interstitialId2, placement, showInterstitial);
                }
            });
        } else {
            loadInterstitialAdFallback(activity, interstitialId1, interstitialId2, placement, showInterstitial);
        }
    }

    public void loadInterstitialAdFallback(Activity activity, String interstitialId1, String interstitialId2, String placement, boolean showInterstitial) {
        long startTime=System.currentTimeMillis();
        sharedPrefer = activity.getSharedPreferences("SUBSCRIBE", Context.MODE_PRIVATE);
        IAPpurchaseUser = sharedPrefer.getBoolean("ITEM_OWNED", false);

        if (IAPpurchaseUser) {
            return;
        }

        if (isAdLoaded(placement)) {
            Log.d("InterstitialAdManager", "Ad for " + placement + " is already loaded, skipping reload.");
            return;
        }

        if (!showInterstitial) {
            Log.d("InterstitialAdManager", "Ad load skipped for " + placement + " due to remote config rules.");
            return;
        }

        if (isAdLoaded(placement)) {
            Log.d("InterstitialAdManager", "Ad for " + placement + " is already loaded, skipping fallback.");
            return;
        }

        if (!showInterstitial) {
            Log.d("InterstitialAdManager", "Ad load skipped for " + placement + " due to remote config rules.");
            return;
        }

        Log.d("InterstitialAdManager", "Loading fallback interstitial ad for " + placement + " with secondary ID: " + interstitialId2);
        AdRequest adRequest = new AdRequest.Builder().build();

        String selectedAdId = interstitialId2;
        Log.d("InterstitialAdManager", "Selected fallback Ad ID for " + placement + ": " + selectedAdId);

        InterstitialAd.load(activity, selectedAdId, adRequest, new InterstitialAdLoadCallback() {
            @Override
            public void onAdLoaded(@NonNull  InterstitialAd interstitialAd) {
                long endTime = System.currentTimeMillis();
                long loadTime = endTime - startTime;
                Log.d("AdLoadTime", "Ad for " + placement + " loaded in " + loadTime + " ms");
                setLoadedAd(placement, interstitialAd);
                Log.d("InterstitialAdManager", "Fallback ad loaded for " + placement + " with ID: " + selectedAdId);
                interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                    @Override
                    public void onAdDismissedFullScreenContent() {
                        AdManager.isInterstitialAdShowing = false;
                        Log.d("InterstitialAdManager", "Fallback ad for " + placement + " dismissed. Resetting loaded ad.");
                        resetLoadedAd(placement);
//                        loadInterstitialAd(activity, interstitialId1, interstitialId2, placement, true);
                    }

                    @Override
                    public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                        Log.e("InterstitialAdManager", "Fallback ad for " + placement + " failed to show: " + adError.getMessage());
                    }

                    @Override
                    public void onAdShowedFullScreenContent() {
                        Log.d("InterstitialAdManager", "Fallback ad for " + placement + " is being shown.");
                    }
                });
            }

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                AdManager.isInterstitialAdShowing = false;
                Log.e("InterstitialAdManager", "Fallback ad for " + placement + " failed to load: " + loadAdError.getMessage());
            }
        });
    }

    private boolean isAdLoaded(String placement) {
        switch (placement) {
            case "home":
                return homeInterstitial != null;
            case "result":
                return resultInterstitial != null;
            case "language":
                return languageInterstitial != null;
            case "imageSel":
                return imageSelInterstitial != null;
            default:
                Log.e("InterstitialAdManager", "Invalid placement: " + placement);
                return false;
        }
    }

    private void setLoadedAd(String placement, com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd) {
        switch (placement) {
            case "home":
                homeInterstitial = interstitialAd;
                break;
            case "result":
                resultInterstitial = interstitialAd;
                break;
            case "language":
                languageInterstitial = interstitialAd;
                break;
            case "imageSel":
                imageSelInterstitial = interstitialAd;
                break;
            default:
                Log.e("InterstitialAdManager", "Invalid placement for storing ad: " + placement);
        }
    }

    private void resetLoadedAd(String placement) {
        switch (placement) {
            case "home":
                homeInterstitial = null;
                break;
            case "result":
                resultInterstitial = null;
                break;
            case "language":
                languageInterstitial = null;
                break;
            case "imageSel":
                imageSelInterstitial = null;
                break;
            default:
                Log.e("InterstitialAdManager", "Invalid placement for resetting ad: " + placement);
        }
    }

    public void showInterstitialAd(Activity activity, String placement) {
        if (isAdLoaded(placement)) {
            loadingDialog = new LoadingDialog(activity);
            loadingDialog.show();
            AdManager.isInterstitialAdShowing = true;
            Log.d("InterstitialAdManager", "Loading dialog shown");
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                try {
                    switch (placement) {
                        case "home":
                            if (homeInterstitial != null) homeInterstitial.show(activity);
                            break;
                        case "result":
                            if (resultInterstitial != null) resultInterstitial.show(activity);
                            break;
                        case "language":
                            if (languageInterstitial != null) languageInterstitial.show(activity);
                            break;
                        case "imageSel":
                            if (imageSelInterstitial != null) imageSelInterstitial.show(activity);
                            break;
                        default:
                            Log.e("InterstitialAdManager", "Invalid placement for showing ad: " + placement);
                            break;
                    }
                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                        if (loadingDialog != null) {
                            loadingDialog.dismiss();
                            Log.d("InterstitialAdManager", "Loading dialog dismissed");
                        }
                    }, 500);
                    Log.d("InterstitialAdManager", "Interstitial ad should be showing for " + placement);
                } catch (Exception e) {
                    Log.e("InterstitialAdManager", "Error while showing interstitial ad", e);
                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                        if (loadingDialog != null) {
                            loadingDialog.dismiss();
                            Log.d("InterstitialAdManager", "Loading dialog dismissed");
                        }
                    }, 500);
                }
            }, 2000);
            Log.d("InterstitialAdManager", "Showing interstitial ad for " + placement);
        } else {
            Log.d("InterstitialAdManager", "No loaded ad found for " + placement);
        }
    }

    public InterstitialAd getLoadedAd(String placement) {
        switch (placement) {
            case "home": return homeInterstitial;
            case "result": return resultInterstitial;
            case "language": return languageInterstitial;
            case "imageSel": return imageSelInterstitial;
            default: return null;
        }
    }

    public void showInterstitialAdSeparateCheck(Activity activity, String placement, InterstitialListener listener) {
        if (isAdLoaded(placement)) {
            loadingDialog = new LoadingDialog(activity);
            loadingDialog.show();
            AdManager.isInterstitialAdShowing = true;

            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                try {
                    InterstitialAd ad = getLoadedAd(placement); // create helper getter
                    if (ad != null) {
                        ad.setFullScreenContentCallback(new FullScreenContentCallback() {
                            @Override
                            public void onAdShowedFullScreenContent() {
                                if (listener != null) listener.onAdShown(placement);
                            }

                            @Override
                            public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                                if (listener != null) listener.onAdNotShown(placement, adError.getMessage());
                            }

                            @Override
                            public void onAdDismissedFullScreenContent() {
                                AdManager.isInterstitialAdShowing = false;
                                resetLoadedAd(placement);
                            }
                        });
                        ad.show(activity);
                    }else{
                        if (listener != null) listener.onAdNotShown(placement, "No loaded ad");
                    }
                } catch (Exception e) {
                    if (listener != null) listener.onAdNotShown(placement, e.getMessage());
                }

                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                    if (loadingDialog != null) loadingDialog.dismiss();
                }, 500);
            }, 2000);

        } else {
            Log.d("InterstitialAdManager", "No loaded ad found for " + placement);
            if (listener != null) listener.onAdNotShown(placement, "No loaded ad");
        }
    }


    public class LoadingDialog {
        private Dialog dialog;

        public LoadingDialog(Context context) {
            dialog = new Dialog(context);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setCancelable(false);
            View view = LayoutInflater.from(context).inflate(R.layout.dialog_interstitial_dialog, null);
            dialog.setContentView(view);
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.WHITE));
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        }

        public void show() {
            if (!dialog.isShowing()) {
                dialog.show();
            }
        }

        public void dismiss() {
            if (dialog != null && dialog.isShowing()) {
                Context context = dialog.getContext();
                if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    if (!activity.isFinishing() && !activity.isDestroyed()) {
                        dialog.dismiss();
                    } else {
                        dialog.dismiss();
                    }
                } else {
                    dialog.dismiss();
                }
            }
        }
    }

}