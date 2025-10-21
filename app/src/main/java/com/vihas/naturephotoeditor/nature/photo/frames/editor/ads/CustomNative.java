package com.vihas.naturephotoeditor.nature.photo.frames.editor.ads;

import android.content.Context;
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
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;

public class CustomNative {
    /*public static boolean loadNativeAd(Context context, FrameLayout frameLayout) {
        final boolean[] nativeAdLoaded = {false};
        final int MAX_RETRY_COUNT = 3;
        final int[] retryCount = {0};

        String adIds = null;
        if(CloudDatabase.getFirebase()!=null && CloudDatabase.getFirebase().getAdNative()!=null){
            adIds = CloudDatabase.getFirebase().getAdNative();
        }

        if (context != null && frameLayout != null) {
            AdLoader.Builder builder = new AdLoader.Builder(context, adIds);
            builder.forNativeAd(new NativeAd.OnNativeAdLoadedListener() {
                @Override
                public void onNativeAdLoaded(NativeAd nativeAd) {
                    // If this callback occurs after the activity is destroyed, you must call
                    // destroy and return or you may get a memory leak.
                    nativeAdLoaded[0] = true;
                    retryCount[0] = 0;
                    LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                    NativeAdView adView = (NativeAdView) inflater.inflate(R.layout.unified_ad, null);
                    populateUnifiedNativeAdView(nativeAd, adView);
                    frameLayout.removeAllViews();
                    frameLayout.setBackground(null);
                    frameLayout.addView(adView);
                }
            });

            VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(true).build();
            NativeAdOptions adOptions = new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();
            builder.withNativeAdOptions(adOptions);

            AdLoader adLoader = builder.withAdListener(new AdListener() {
                @Override
                public void onAdFailedToLoad(LoadAdError loadAdError) {
                    Log.d("onAdFailedToLoad", "nativead: " + loadAdError);
                    if (retryCount[0] < MAX_RETRY_COUNT) {
                        retryCount[0]++;
                        Log.d("Retry", "Retrying to load ad, attempt: " + retryCount[0]);
                        loadNativeAd(context, frameLayout); // Recursive call for retry
                    } else {
                        frameLayout.setVisibility(View.GONE);
                        retryCount[0] = 0;  // Reset retry count after reaching max retries
                    }
                }
            }).build();

            adLoader.loadAd(new AdRequest.Builder().build());
        }

        return nativeAdLoaded[0];  // Return the status of ad loading
    }*/

    public static void loadNativeAd(Context context, FrameLayout frameLayout, String AdId) {
        if (context == null || frameLayout == null) return;

        String adId = null;
        if (CloudDatabase.getFirebase() != null) {
            if (CloudDatabase.getFirebase().getAdNative() != null) {
                if (!CloudDatabase.getFirebase().getAdNative().isEmpty()) {
                    adId = AdId;
                    Log.d("NativeAd", " CustomNative: ");

                    AdLoader.Builder builder = new AdLoader.Builder(context, adId);

                    builder.forNativeAd(new NativeAd.OnNativeAdLoadedListener() {
                        @Override
                        public void onNativeAdLoaded(NativeAd nativeAd) {
                            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                            NativeAdView adView = (NativeAdView) inflater.inflate(R.layout.unified_ad, null);
                            populateUnifiedNativeAdView(nativeAd, adView);

                            frameLayout.removeAllViews();
                            frameLayout.setBackground(null);
                            frameLayout.setVisibility(View.VISIBLE);
                            frameLayout.addView(adView);
                        }
                    });

                    VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(true).build();
                    NativeAdOptions adOptions = new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();
                    builder.withNativeAdOptions(adOptions);

                    AdLoader adLoader = builder.withAdListener(new AdListener() {
                        @Override
                        public void onAdFailedToLoad(LoadAdError loadAdError) {
                            Log.d("NativeAd", "Ad failed to load: " + loadAdError.getMessage());


                                frameLayout.setVisibility(View.GONE);


                        }
                    }).build();

                    adLoader.loadAd(new AdRequest.Builder().build());
                }
            } else {
                frameLayout.setVisibility(View.GONE);
            }
        } else {
            frameLayout.setVisibility(View.GONE);
        }

        /*if (adId == null || adId.isEmpty()) {
            frameLayout.setVisibility(View.GONE);
            return;
        }*/


    }

    public static void loadNativeAdHigh(Context context, FrameLayout frameLayout, String AdId,String AdIdaLL,boolean isEcpmEnable) {
        if (context == null || frameLayout == null) return;

        String adId = null;
        if (CloudDatabase.getFirebase() != null) {
            if (CloudDatabase.getFirebase().getAdNative() != null) {
                if (!CloudDatabase.getFirebase().getAdNative().isEmpty()) {
                    adId = AdId;
                    Log.d("NativeAd", " CustomNative: ");

                    AdLoader.Builder builder = new AdLoader.Builder(context, adId);

                    builder.forNativeAd(new NativeAd.OnNativeAdLoadedListener() {
                        @Override
                        public void onNativeAdLoaded(NativeAd nativeAd) {
                            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                            NativeAdView adView = (NativeAdView) inflater.inflate(R.layout.unified_ad, null);
                            populateUnifiedNativeAdView(nativeAd, adView);

                            frameLayout.removeAllViews();
                            frameLayout.setBackground(null);
                            frameLayout.setVisibility(View.VISIBLE);
                            frameLayout.addView(adView);
                        }
                    });

                    VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(true).build();
                    NativeAdOptions adOptions = new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();
                    builder.withNativeAdOptions(adOptions);

                    AdLoader adLoader = builder.withAdListener(new AdListener() {
                        @Override
                        public void onAdFailedToLoad(LoadAdError loadAdError) {
                            Log.d("NativeAd", "Ad failed to load: " + loadAdError.getMessage());
                            if (isEcpmEnable){
                                loadNativeAdaLL(context,frameLayout,AdIdaLL);
                            }
                            else {
                                frameLayout.setVisibility(View.GONE);
                            }

                        }
                    }).build();

                    adLoader.loadAd(new AdRequest.Builder().build());
                }
            } else {
                frameLayout.setVisibility(View.GONE);
            }
        } else {
            frameLayout.setVisibility(View.GONE);
        }

        /*if (adId == null || adId.isEmpty()) {
            frameLayout.setVisibility(View.GONE);
            return;
        }*/


    }

    public static void loadNativeAdaLL(Context context, FrameLayout frameLayout, String AdId) {
        if (context == null || frameLayout == null) return;

        String adId = null;
        if (CloudDatabase.getFirebase() != null) {
            if (CloudDatabase.getFirebase().getAdNative() != null) {
                if (!CloudDatabase.getFirebase().getAdNative().isEmpty()) {
                    adId = AdId;
                    Log.d("NativeAd", " CustomNative: ");

                    AdLoader.Builder builder = new AdLoader.Builder(context, adId);

                    builder.forNativeAd(new NativeAd.OnNativeAdLoadedListener() {
                        @Override
                        public void onNativeAdLoaded(NativeAd nativeAd) {
                            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                            NativeAdView adView = (NativeAdView) inflater.inflate(R.layout.unified_ad, null);
                            populateUnifiedNativeAdView(nativeAd, adView);

                            frameLayout.removeAllViews();
                            frameLayout.setBackground(null);
                            frameLayout.setVisibility(View.VISIBLE);
                            frameLayout.addView(adView);
                        }
                    });

                    VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(true).build();
                    NativeAdOptions adOptions = new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();
                    builder.withNativeAdOptions(adOptions);

                    AdLoader adLoader = builder.withAdListener(new AdListener() {
                        @Override
                        public void onAdFailedToLoad(LoadAdError loadAdError) {
                            Log.d("NativeAd", "Ad failed to load: " + loadAdError.getMessage());
                            frameLayout.setVisibility(View.GONE);

                        }
                    }).build();

                    adLoader.loadAd(new AdRequest.Builder().build());
                }
            } else {
                frameLayout.setVisibility(View.GONE);
            }
        } else {
            frameLayout.setVisibility(View.GONE);
        }

        /*if (adId == null || adId.isEmpty()) {
            frameLayout.setVisibility(View.GONE);
            return;
        }*/


    }


    public static void populateUnifiedNativeAdView(com.google.android.gms.ads.nativead.NativeAd nativeAd, NativeAdView adView) {
        adView.setMediaView(adView.findViewById(R.id.ad_media));

        // Set other ad assets.
        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setBodyView(adView.findViewById(R.id.ad_body));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
        adView.setIconView(adView.findViewById(R.id.ad_app_icon));
        adView.setPriceView(adView.findViewById(R.id.ad_price));
        adView.setStarRatingView(adView.findViewById(R.id.ad_stars));
        adView.setStoreView(adView.findViewById(R.id.ad_store));
//        adView.setAdvertiserView(adView.findViewById(R.id.ad_advertiser));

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

        if (nativeAd.getIcon() == null) {
            adView.getIconView().setVisibility(View.GONE);
        } else {
            ((ImageView) adView.getIconView()).setImageDrawable(nativeAd.getIcon().getDrawable());
            adView.getIconView().setVisibility(View.VISIBLE);
        }

        if (nativeAd.getPrice() == null) {
            adView.getPriceView().setVisibility(View.GONE);
        } else {
            adView.getPriceView().setVisibility(View.VISIBLE);
            ((TextView) adView.getPriceView()).setText(nativeAd.getPrice());
        }

        if (nativeAd.getStore() == null) {
            adView.getStoreView().setVisibility(View.GONE);
        } else {
            adView.getStoreView().setVisibility(View.VISIBLE);
            ((TextView) adView.getStoreView()).setText(nativeAd.getStore());
        }

        if (nativeAd.getStarRating() == null) {
            adView.getStarRatingView().setVisibility(View.INVISIBLE);
        } else {
            ((RatingBar) adView.getStarRatingView()).setRating(nativeAd.getStarRating().floatValue());
            adView.getStarRatingView().setVisibility(View.VISIBLE);
        }

        /*if (nativeAd.getAdvertiser() == null) {
            adView.getAdvertiserView().setVisibility(View.INVISIBLE);
        } else {
            ((TextView) adView.getAdvertiserView()).setText(nativeAd.getAdvertiser());
            adView.getAdvertiserView().setVisibility(View.VISIBLE);
        }*/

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
}
