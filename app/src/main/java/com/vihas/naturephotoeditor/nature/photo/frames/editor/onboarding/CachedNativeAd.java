package com.vihas.naturephotoeditor.nature.photo.frames.editor.onboarding;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;

public class CachedNativeAd {
    private static final String TAG = "CachedNativeAd";

    private static com.google.android.gms.ads.nativead.NativeAd cachedAdOB1;
    private static com.google.android.gms.ads.nativead.NativeAd cachedAdOB2;
    private static com.google.android.gms.ads.nativead.NativeAd cachedAdOB3;
    private static com.google.android.gms.ads.nativead.NativeAd cachedAdFull;
    private static com.google.android.gms.ads.nativead.NativeAd cachedAdFullFail;

    private static boolean isLoadingOB1 = false;
    private static boolean isLoadingOB2 = false;
    private static boolean isLoadingOB3 = false;
    private static boolean isLoadingFull = false;
    private static boolean isLoadingFullFail = false;

    public static void preloadNativeAdOB1(Context context, String adUnit) {
        if (context == null || isLoadingOB1 || cachedAdOB1 != null) return;

        Log.d(TAG, "preloadNativeAdOB1: Cache");
        isLoadingOB1 = true;

        AdLoader adLoader = new AdLoader.Builder(context, adUnit)
                .forNativeAd(nativeAd -> {
                    if (cachedAdOB1 != null) cachedAdOB1.destroy();
                    cachedAdOB1 = nativeAd;
                    isLoadingOB1 = false;
                    Log.d(TAG, "Native Ad OB1 Preloaded Successfully");
                })
                .withAdListener(new AdListener() {
                    @Override
                    public void onAdFailedToLoad(LoadAdError error) {
                        Log.d(TAG, "OB1 Ad Failed: " + error.getMessage());
                        isLoadingOB1 = false;
                    }
                })
                .build();

        adLoader.loadAd(new AdRequest.Builder().build());
    }

    public static void preloadNativeAdOB1high(Context context, String adUnit,String adUnitAll) {
        if (context == null || isLoadingOB1 || cachedAdOB1 != null) return;

        Log.d(TAG, "preloadNativeAdOB1: Cache");
        isLoadingOB1 = true;

        AdLoader adLoader = new AdLoader.Builder(context, adUnit)
                .forNativeAd(nativeAd -> {
                    if (cachedAdOB1 != null) cachedAdOB1.destroy();
                    cachedAdOB1 = nativeAd;
                    isLoadingOB1 = false;
                    Log.d(TAG, "Native Ad OB1 Preloaded Successfully");
                })
                .withAdListener(new AdListener() {
                    @Override
                    public void onAdFailedToLoad(LoadAdError error) {
                        Log.d(TAG, "OB1 Ad Failed: " + error.getMessage());
                        isLoadingOB1 = false;
                        preloadNativeAdOB1(context,adUnitAll);
                    }
                })
                .build();

        adLoader.loadAd(new AdRequest.Builder().build());
    }

    public static void preloadNativeAdFull(Context context, String adUnit) {
        if (context == null || isLoadingFull || cachedAdFull != null) return;

        Log.d(TAG, "preloadNativeAdFull: Cache");
        isLoadingFull = true;

        AdLoader adLoader = new AdLoader.Builder(context, adUnit)
                .forNativeAd(nativeAd -> {
                    if (cachedAdFull != null) cachedAdFull.destroy();
                    cachedAdFull = nativeAd;
                    isLoadingFull = false;
                    Log.d(TAG, "Native Ad Full Preloaded Successfully");
                })
                .withAdListener(new AdListener() {
                    @Override
                    public void onAdFailedToLoad(LoadAdError error) {
                        Log.d(TAG, "Full Ad Failed: " + error.getMessage());
                        isLoadingFull = false;
                    }
                })
                .build();

        adLoader.loadAd(new AdRequest.Builder().build());
    }

    public static void preloadNativeAdFullFail(Context context, String adUnit) {
        if (context == null || isLoadingFullFail || cachedAdFullFail != null) return;

        Log.d(TAG, "preloadNativeAdFull: Cache");
        isLoadingFullFail = true;

        AdLoader adLoader = new AdLoader.Builder(context, adUnit)
                .forNativeAd(nativeAd -> {
                    if (cachedAdFullFail != null) cachedAdFullFail.destroy();
                    cachedAdFullFail = nativeAd;
                    isLoadingFullFail = false;
                    Log.d(TAG, "Native Ad Full Preloaded Successfully");
                })
                .withAdListener(new AdListener() {
                    @Override
                    public void onAdFailedToLoad(LoadAdError error) {
                        Log.d(TAG, "Full Ad Failed: " + error.getMessage());
                        isLoadingFullFail = false;
                    }
                })
                .build();

        adLoader.loadAd(new AdRequest.Builder().build());
    }
    public static void preloadNativeAdFullhigh(Context context, String adUnit,String adUnitAll){

        if (context == null || isLoadingFull || cachedAdFull != null) return;

        Log.d(TAG, "preloadNativeAdFull: Cache");
        isLoadingFull = true;

        AdLoader adLoader = new AdLoader.Builder(context, adUnit)
                .forNativeAd(nativeAd -> {
                    if (cachedAdFull != null) cachedAdFull.destroy();
                    cachedAdFull = nativeAd;
                    isLoadingFull = false;
                    Log.d(TAG, "Native Ad Full Preloaded Successfully");
                })
                .withAdListener(new AdListener() {
                    @Override
                    public void onAdFailedToLoad(LoadAdError error) {
                        Log.d(TAG, "Full Ad Failed: " + error.getMessage());
                        isLoadingFull = false;
                        preloadNativeAdFull(context,adUnitAll);
                    }
                })
                .build();

        adLoader.loadAd(new AdRequest.Builder().build());

    }

    public static void preloadNativeAdOB2(Context context, String adUnit) {
        if (context == null || isLoadingOB2 || cachedAdOB2 != null) return;

        Log.d(TAG, "preloadNativeAdOB2: Cache");
        isLoadingOB2 = true;

        AdLoader adLoader = new AdLoader.Builder(context, adUnit)
                .forNativeAd(nativeAd -> {
                    if (cachedAdOB2 != null) cachedAdOB2.destroy();
                    cachedAdOB2 = nativeAd;
                    isLoadingOB2 = false;
                    Log.d(TAG, "Native Ad OB2 Preloaded Successfully");
                })
                .withAdListener(new AdListener() {
                    @Override
                    public void onAdFailedToLoad(LoadAdError error) {
                        Log.d(TAG, "OB2 Ad Failed: " + error.getMessage());
                        isLoadingOB2 = false;
                    }
                })
                .build();

        adLoader.loadAd(new AdRequest.Builder().build());
    }

    public static void  preloadNativeAdOB2high(Context context, String adUnit,String adUnitAll){
        if (context == null || isLoadingOB2 || cachedAdOB2 != null) return;

        Log.d(TAG, "preloadNativeAdOB2: Cache");
        isLoadingOB2 = true;

        AdLoader adLoader = new AdLoader.Builder(context, adUnit)
                .forNativeAd(nativeAd -> {
                    if (cachedAdOB2 != null) cachedAdOB2.destroy();
                    cachedAdOB2 = nativeAd;
                    isLoadingOB2 = false;
                    Log.d(TAG, "Native Ad OB2 Preloaded Successfully");
                })
                .withAdListener(new AdListener() {
                    @Override
                    public void onAdFailedToLoad(LoadAdError error) {
                        Log.d(TAG, "OB2 Ad Failed: " + error.getMessage());
                        isLoadingOB2 = false;
                        preloadNativeAdOB2(context,adUnitAll);
                    }
                })
                .build();

        adLoader.loadAd(new AdRequest.Builder().build());

    }

    public static void preloadNativeAdOB3(Context context, String adUnit) {
        if (context == null || isLoadingOB3 || cachedAdOB3 != null) return;

        Log.d(TAG, "preloadNativeAdOB3: Cache");
        isLoadingOB3 = true;

        AdLoader adLoader = new AdLoader.Builder(context, adUnit)
                .forNativeAd(nativeAd -> {
                    if (cachedAdOB3 != null) cachedAdOB3.destroy();
                    cachedAdOB3 = nativeAd;
                    isLoadingOB3 = false;
                    Log.d(TAG, "Native Ad OB3 Preloaded Successfully");
                })
                .withAdListener(new AdListener() {
                    @Override
                    public void onAdFailedToLoad(LoadAdError error) {
                        Log.d(TAG, "OB3 Ad Failed: " + error.getMessage());
                        isLoadingOB3 = false;
                    }
                })
                .build();

        adLoader.loadAd(new AdRequest.Builder().build());
    }

    public static void preloadNativeAdOB3high(Context context, String adUnit,String adUintAll){
        if (context == null || isLoadingOB3 || cachedAdOB3 != null) return;

        Log.d(TAG, "preloadNativeAdOB3: Cache");
        isLoadingOB3 = true;

        AdLoader adLoader = new AdLoader.Builder(context, adUnit)
                .forNativeAd(nativeAd -> {
                    if (cachedAdOB3 != null) cachedAdOB3.destroy();
                    cachedAdOB3 = nativeAd;
                    isLoadingOB3 = false;
                    Log.d(TAG, "Native Ad OB3 Preloaded Successfully");
                })
                .withAdListener(new AdListener() {
                    @Override
                    public void onAdFailedToLoad(LoadAdError error) {
                        Log.d(TAG, "OB3 Ad Failed: " + error.getMessage());
                        isLoadingOB3 = false;
                        preloadNativeAdOB3(context,adUintAll);
                    }
                })
                .build();

        adLoader.loadAd(new AdRequest.Builder().build());
    }

    public static void showNativeAdFull(Context context, FrameLayout frameLayout) {
        if (context == null || frameLayout == null) return;

        if (cachedAdFull != null) {
            Log.d(TAG, "Showing Cached Native Ad Full");
            NativeAdView adView = (NativeAdView) LayoutInflater.from(context)
                    .inflate(R.layout.layout_native_full, null);
            populateNativeAdViewFUll(cachedAdFull, adView);
            frameLayout.removeAllViews();
            frameLayout.addView(adView);
            cachedAdFull = null;
        } else {
            Log.d(TAG, "No Full Cached Ad. Loading New...");
        }
    }

    public static void showNativeAdFullIfFail(Context context, FrameLayout frameLayout) {
        if (context == null || frameLayout == null) return;

        if (cachedAdFullFail != null) {
            Log.d(TAG, "Showing Cached Native Ad Full");
            NativeAdView adView = (NativeAdView) LayoutInflater.from(context)
                    .inflate(R.layout.layout_native_full, null);

            // Fill ad assets
            populateNativeAdViewFUll(cachedAdFullFail, adView);

            // Replace container
            frameLayout.removeAllViews();
            frameLayout.addView(adView);

            // Handle button enabling after 5s
            ImageView continueButton = adView.findViewById(R.id.closeBtn); // your button id
            if (continueButton != null) {
                continueButton.setVisibility(View.GONE);
                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                    continueButton.setVisibility(View.VISIBLE);
                }, 5000); // 5 seconds

                continueButton.setOnClickListener(v -> {
                    if (context instanceof Activity) {
                        ((Activity) context).finish(); // close FullScreenAdActivity
                    }
                });
            }

            cachedAdFullFail = null;
        } else {
            Log.d(TAG, "No Full Cached Ad. Loading New...");
            // optionally load a new one here
        }
    }

    public static void showNativeAdOB1(Context context, FrameLayout frameLayout, String adUnit) {
        if (context == null || frameLayout == null) return;

        if (cachedAdOB1 != null) {
            Log.d(TAG, "Showing Cached Native Ad OB1");
            NativeAdView adView = (NativeAdView) LayoutInflater.from(context)
                    .inflate(R.layout.ad_unified_main_home, null);
            populateNativeAdView(cachedAdOB1, adView);
            frameLayout.removeAllViews();
            frameLayout.addView(adView);
            cachedAdOB1 = null;
           /* if (CloudDatabase.getFirebase()!=null){
                if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                    preloadNativeAdOB1high(context, context.getResources().getString(R.string.native_ob1_high),adUnit);
                }
                else {
                    preloadNativeAdOB1(context, adUnit);
                }
            }*/
        } else {
            Log.d(TAG, "No OB1 Cached Ad. Loading New...");
           // preloadNativeAdOB1(context, adUnit);
           /* if (CloudDatabase.getFirebase()!=null){
                if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                    preloadNativeAdOB1high(context, context.getResources().getString(R.string.native_ob1_high),adUnit);
                }
                else {
                    preloadNativeAdOB1(context, adUnit);
                }
            }*/
        }
    }

    public static void showNativeAdOB2(Context context, FrameLayout frameLayout, String adUnit) {
        if (context == null || frameLayout == null) return;

        if (cachedAdOB2 != null) {
            Log.d(TAG, "Showing Cached Native Ad OB2");
            NativeAdView adView = (NativeAdView) LayoutInflater.from(context)
                    .inflate(R.layout.ad_unified_main_home, null);
            populateNativeAdView(cachedAdOB2, adView);
            frameLayout.removeAllViews();
            frameLayout.addView(adView);
            cachedAdOB2 = null;
           // preloadNativeAdOB2(context, adUnit);
           /* if (CloudDatabase.getFirebase()!=null){
                if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                    preloadNativeAdOB2high(context, context.getResources().getString(R.string.native_ob2_high),adUnit);
                }
                else {
                    preloadNativeAdOB2(context, adUnit);
                }
            }*/
        } else {
            Log.d(TAG, "No OB2 Cached Ad. Loading New...");
           // preloadNativeAdOB2(context, adUnit);
           /* if (CloudDatabase.getFirebase()!=null){
                if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                    preloadNativeAdOB2high(context, context.getResources().getString(R.string.native_ob2_high),adUnit);
                }
                else {
                    preloadNativeAdOB2(context, adUnit);
                }
            }*/
        }
    }

    public static void showNativeAdOB3(Context context, FrameLayout frameLayout, String adUnit) {
        if (context == null || frameLayout == null) return;

        if (cachedAdOB3 != null) {
            Log.d(TAG, "Showing Cached Native Ad OB3");
            NativeAdView adView = (NativeAdView) LayoutInflater.from(context)
                    .inflate(R.layout.ad_unified_main_home, null);
            populateNativeAdView(cachedAdOB3, adView);
            frameLayout.removeAllViews();
            frameLayout.addView(adView);
            cachedAdOB3 = null;
           // preloadNativeAdOB3(context, adUnit);
           /* if (CloudDatabase.getFirebase()!=null){
                if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                    preloadNativeAdOB3high(context, context.getResources().getString(R.string.native_ob3_high),adUnit);
                }
                else {
                    preloadNativeAdOB3(context, adUnit);
                }
            }*/
        } else {
            Log.d(TAG, "No OB3 Cached Ad. Loading New...");
           // preloadNativeAdOB3(context, adUnit);

            /*if (CloudDatabase.getFirebase()!=null){
                if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                    preloadNativeAdOB3high(context, context.getResources().getString(R.string.native_ob3_high),adUnit);
                }
                else {
                    preloadNativeAdOB3(context, adUnit);
                }
            }*/
        }
    }
    public static void showNativeAdFUll(Context context, FrameLayout frameLayout, NativeAd fullNative) {
        if (context == null || frameLayout == null) return;

        if (fullNative != null) {
            Log.d(TAG, "Showing Cached Native Ad OB3");
            NativeAdView adView = (NativeAdView) LayoutInflater.from(context)
                    .inflate(R.layout.layout_native_full, null);
            populateNativeAdView(fullNative, adView);
            frameLayout.removeAllViews();
            frameLayout.addView(adView);
        } else {
            Log.d(TAG, "No OB3 Cached Ad. Loading New...");
        }
    }

    public static void populateNativeAdViewFUll(NativeAd nativeAd, NativeAdView adView) {
        adView.setMediaView((MediaView) adView.findViewById(R.id.ad_media));

        // Set other ad assets.
        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setBodyView(adView.findViewById(R.id.ad_body));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
        // The headline and mediaContent are guaranteed to be in every NativeAd.
        ((TextView) adView.getHeadlineView()).setText(nativeAd.getHeadline());
        adView.getMediaView().setMediaContent(nativeAd.getMediaContent());

        // These assets aren't guaranteed to be in every NativeAd, so it's important to
        // check before trying to display them.
        if (nativeAd.getBody() == null) {
            adView.getBodyView().setVisibility(View.GONE);
        } else {
            adView.getBodyView().setVisibility(View.VISIBLE);
            ((TextView) adView.getBodyView()).setText(nativeAd.getBody());
        }

        if (nativeAd.getCallToAction() == null) {
            adView.getCallToActionView().setVisibility(View.INVISIBLE);
        } else {
            adView.getCallToActionView().setVisibility(View.VISIBLE);
            ((Button) adView.getCallToActionView()).setText(nativeAd.getCallToAction());
        }


        // This method tells the Google Mobile Ads SDK that you have finished populating your
        // native ad view with this native ad.
        adView.setNativeAd(nativeAd);

        // Get the video controller for the ad. One will always be provided, even if the ad doesn't
        // have a video asset.
        VideoController vc = nativeAd.getMediaContent().getVideoController();

        // Updates the UI to say whether or not this ad has a video asset.
        if (vc.hasVideoContent()) {


            // Create a new VideoLifecycleCallbacks object and pass it to the VideoController. The
            // VideoController will call methods on this object when events occur in the video
            // lifecycle.
            vc.setVideoLifecycleCallbacks(new VideoController.VideoLifecycleCallbacks() {
                @Override
                public void onVideoEnd() {
                    // Publishers should allow native ads to complete video playback before
                    // refreshing or replacing them with another ad in the same UI location.
                    super.onVideoEnd();
                }
            });
        } else {
        }
    }

    private static void populateNativeAdView(com.google.android.gms.ads.nativead.NativeAd nativeAd, NativeAdView adView) {
        adView.setMediaView(adView.findViewById(R.id.ad_media));
        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setBodyView(adView.findViewById(R.id.ad_body));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
        adView.setIconView(adView.findViewById(R.id.ad_app_icon));

        ((TextView) adView.getHeadlineView()).setText(nativeAd.getHeadline());
        adView.getMediaView().setMediaContent(nativeAd.getMediaContent());

        if (nativeAd.getBody() != null) {
            ((TextView) adView.getBodyView()).setText(nativeAd.getBody());
        } else {
            adView.getBodyView().setVisibility(View.GONE);
        }

        if (nativeAd.getCallToAction() != null) {
            ((Button) adView.getCallToActionView()).setText(nativeAd.getCallToAction());
        } else {
            adView.getCallToActionView().setVisibility(View.INVISIBLE);
        }

        if (nativeAd.getIcon() != null) {
            ((ImageView) adView.getIconView()).setImageDrawable(nativeAd.getIcon().getDrawable());
        } else {
            adView.getIconView().setVisibility(View.INVISIBLE);
        }

        adView.setNativeAd(nativeAd);
    }
}
