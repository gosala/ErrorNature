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
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;

import java.util.HashMap;
import java.util.Map;

public class NativeAdManager {

    private static NativeAdManager instance;
    private final Map<String, NativeAd> adCache = new HashMap<>();
    private final Map<String, Boolean> loadingStatus = new HashMap<>();

    private NativeAdManager() {}

    public static synchronized NativeAdManager getInstance() {
        if (instance == null) {
            instance = new NativeAdManager();
        }
        return instance;
    }

    /**
     * Preloads the native ad using primary and fallback ad IDs.
     */
    public void preloadNativeAd(Context context, String key, String adId1) {
//        if (CommonMethods.getInstance().isPremiumUser()) return;
        if (adCache.containsKey(key) || Boolean.TRUE.equals(loadingStatus.get(key))) return;
        loadingStatus.put(key, true);
        Log.d("NativeAdManager", "Preloading native ad for: " + key + ", using Ad ID: " + adId1);
        AdLoader.Builder builder = new AdLoader.Builder(context.getApplicationContext(), adId1);
        builder.forNativeAd(nativeAd -> {
            adCache.put(key, nativeAd);
            loadingStatus.put(key, false);
            Log.d("NativeAdManager", "Native ad loaded successfully for: " + key);
        });
        builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(LoadAdError error) {
                Log.e("NativeAdManager", "Primary ad failed for: " + key + ", Error: " + error.getMessage());
//                loadFallbackNativeAd(context, key, adId2);
            }
        });
        builder.withNativeAdOptions(new NativeAdOptions.Builder()
                .setVideoOptions(new VideoOptions.Builder().setStartMuted(true).build())
                .build());
        builder.build().loadAd(new AdRequest.Builder().build());
    }

    /**
     * Displays the native ad if it is loaded.
     */
    public void showNativeAd(String key, Context context, FrameLayout frameLayout) {
        NativeAd nativeAd = adCache.get(key);
        if (nativeAd == null) {
            Log.d("NativeAdManager", "No preloaded ad available for: " + key);
            frameLayout.removeAllViews();
            frameLayout.setVisibility(View.GONE);
//            loadingIndicator.setVisibility(View.GONE);
            return;
        }
        LayoutInflater inflater = LayoutInflater.from(context);
        NativeAdView adView = (NativeAdView) inflater.inflate(R.layout.unified_ad, null);
        populateNativeAdView(nativeAd, adView);
        frameLayout.removeAllViews();
        frameLayout.setBackground(null);
        frameLayout.addView(adView);
//        loadingIndicator.setImageDrawable(null);
//        loadingIndicator.setVisibility(View.GONE);
        Log.d("NativeAdManager", "Native ad shown for: " + key);
        adCache.remove(key);
    }
    public void showNativeAdOnBoarding(String key, Context context, FrameLayout container, int layoutResId) {
        NativeAd nativeAd = adCache.get(key);
        if (nativeAd == null) {
            Log.d("NativeAdManager", "No preloaded ad available for: " + key);
            container.setVisibility(View.GONE);
            return;
        }

        LayoutInflater inflater = LayoutInflater.from(context);
        NativeAdView adView = (NativeAdView) inflater.inflate(layoutResId, null);
        populateNativeAdView(nativeAd, adView);

        container.removeAllViews();
        container.setBackground(null);
        container.addView(adView);

        Log.d("NativeAdManager", "Native ad shown for: " + key);
//        adCache.remove(key);  // This will remove the ad from cache once shown
    }

    /**
     * Populates the NativeAdView with ad content.
     */
    private void populateNativeAdView(NativeAd nativeAd, NativeAdView adView) {
        /*adView.setMediaView(adView.findViewById(R.id.ad_media));
        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setBodyView(adView.findViewById(R.id.ad_body));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
        adView.setIconView(adView.findViewById(R.id.ad_app_icon));
        adView.setPriceView(adView.findViewById(R.id.ad_price));
        adView.setStarRatingView(adView.findViewById(R.id.ad_stars));
        adView.setStoreView(adView.findViewById(R.id.ad_store));
        adView.setAdvertiserView(adView.findViewById(R.id.ad_advertiser));

        ((TextView) adView.getHeadlineView()).setText(nativeAd.getHeadline());
        adView.getMediaView().setMediaContent(nativeAd.getMediaContent());

        if (nativeAd.getBody() == null) {
            adView.getBodyView().setVisibility(View.GONE);
        } else {
            adView.getBodyView().setVisibility(View.VISIBLE);
            ((TextView) adView.getBodyView()).setText(nativeAd.getBody());
        }

        adView.setNativeAd(nativeAd);*/
        adView.setMediaView((MediaView) adView.findViewById(R.id.ad_media));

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

    public boolean isAdReady(String key) {
        return adCache.containsKey(key);
    }

    /**
     * Optional: Clear all cached ads (e.g. on logout or memory optimization).
     */
    public void clearAll() {
        for (NativeAd ad : adCache.values()) {
            ad.destroy();
        }
        adCache.clear();
        loadingStatus.clear();
    }

}
