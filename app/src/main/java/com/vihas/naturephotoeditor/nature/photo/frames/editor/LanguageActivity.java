
package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;

import java.util.Locale;

import static android.content.Intent.FLAG_ACTIVITY_NEW_TASK;

public class LanguageActivity extends BaseActivity {
    String app_lang;
    Spinner sprLang;
    Locale myLocale;
    private boolean userIsInteracting;

    private NativeAd nativeAd;
   // String[] adUnitIds;
   // private int currentAdIndex = 0;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //android O fix bug orientation
        if (android.os.Build.VERSION.SDK_INT != Build.VERSION_CODES.O) {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        }
        setContentView(R.layout.activity_language);


       /* adUnitIds = new String[]{
                getString(R.string.native_high),
                getString(R.string.native_mid),
                getString(R.string.native_all)
        };*/

        sprLang = (Spinner) findViewById(R.id.spinner_lang);

        app_lang = getSharedPreferences("PHOTOFR", MODE_PRIVATE).getString("Lang", "en");
        System.out.println(app_lang);

        switch (app_lang) {
            case "hi":
                sprLang.setSelection(6);
                break;
            case "te":
                sprLang.setSelection(7);
                break;
            case "se":
                sprLang.setSelection(2);
                break;
            case "fr":
                sprLang.setSelection(1);
                break;
            case "de":
                sprLang.setSelection(3);
                break;
            case "ga":
                sprLang.setSelection(4);
                break;
            case "pt":
                sprLang.setSelection(5);
                break;
            case "ur":
                sprLang.setSelection(8);
                break;
            case "bn":
                sprLang.setSelection(9);
                break;
            case "ar":
                sprLang.setSelection(10);
                break;
            case "ne":
                sprLang.setSelection(11);
                break;
            case "ms":
                sprLang.setSelection(12);
                break;
            case "it":
                sprLang.setSelection(13);
                break;
            case "mr":
                sprLang.setSelection(14);
                break;
            case "ta":
                sprLang.setSelection(15);
                break;
            case "gu":
                sprLang.setSelection(16);
                break;
            case "kn":
                sprLang.setSelection(17);
                break;
            case "ml":
                sprLang.setSelection(18);
                break;
            case "or":
                sprLang.setSelection(19);
                break;
            default:
                sprLang.setSelection(0);
                break;
        }
        sprLang.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                // your code here
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // your code here
//                setLang("English");
            }

        });

        if (CloudDatabase.getFirebase().getShowNativeAd() != null) {
            if (CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
//                loadUnifiedNativeAD();
            }
        }

    }

    /*private void loadUnifiedNativeAD() {
       // String adUnitId = adUnitIds[currentAdIndex];
        if (CloudDatabase.getFirebase()!=null) {
            if (CloudDatabase.getFirebase().getAdNative() != null) {
                if (!CloudDatabase.getFirebase().getAdNative().equals("")) {
                    AdLoader.Builder builder = new AdLoader.Builder(this, CloudDatabase.getFirebase().getAdNative());
                    builder.forNativeAd(
                            new NativeAd.OnNativeAdLoadedListener() {
                                // OnLoadedListener implementation.
                                @Override
                                public void onNativeAdLoaded(NativeAd nativeAd) {
                                    //  currentAdIndex = 0;
                                    // If this callback occurs after the activity is destroyed, you must call
                                    // destroy and return or you may get a memory leak.
                                    boolean isDestroyed = false;
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
                                        isDestroyed = isDestroyed();
                                    }
                                    if (isDestroyed || isFinishing() || isChangingConfigurations()) {
                                        nativeAd.destroy();
                                        return;
                                    }
                                    // You must call destroy on old ads when you are done with them,
                                    // otherwise you will have a memory leak.
                                    if (LanguageActivity.this.nativeAd != null) {
                                        LanguageActivity.this.nativeAd.destroy();
                                    }
                                    LanguageActivity.this.nativeAd = nativeAd;
                                    FrameLayout frameLayout = findViewById(R.id.adAtLanguage);
                                    NativeAdView adView =
                                            (NativeAdView) getLayoutInflater().inflate(R.layout.unified_ad, null);
                                    populateNativeAdView(nativeAd, adView);
                                    frameLayout.removeAllViews();
                                    frameLayout.setBackgroundResource(0);
                                    frameLayout.addView(adView);
                                }
                            });

                    VideoOptions videoOptions =
                            new VideoOptions.Builder().setStartMuted(true).build();

                    com.google.android.gms.ads.nativead.NativeAdOptions adOptions =
                            new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();

                    builder.withNativeAdOptions(adOptions);

                    AdLoader adLoader =
                            builder
                                    .withAdListener(
                                            new AdListener() {
                                                @Override
                                                public void onAdFailedToLoad(LoadAdError loadAdError) {
                                       *//* if (currentAdIndex <2) {
                                            currentAdIndex++;
                                            loadUnifiedNativeAD();
                                        }*//*
                                                }
                                            })
                                    .build();

                    adLoader.loadAd(new AdRequest.Builder().build());
                }
            }
        }

    }*/

    public void populateNativeAdView(NativeAd nativeAd, NativeAdView adView) {
        adView.setMediaView((MediaView) adView.findViewById(R.id.ad_media));

        // Set other ad assets.
        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setBodyView(adView.findViewById(R.id.ad_body));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
        adView.setIconView(adView.findViewById(R.id.ad_app_icon));
        adView.setPriceView(adView.findViewById(R.id.ad_price));
        adView.setStarRatingView(adView.findViewById(R.id.ad_stars));
        adView.setStoreView(adView.findViewById(R.id.ad_store));
        adView.setAdvertiserView(adView.findViewById(R.id.ad_advertiser));

        // The headline and mediaContent are guaranteed to be in every NativeAd.
        ((TextView) adView.getHeadlineView()).setText(nativeAd.getHeadline());
        adView.getMediaView().setMediaContent(nativeAd.getMediaContent());

        // These assets aren't guaranteed to be in every NativeAd, so it's important to
        // check before trying to display them.
        if (nativeAd.getBody() == null) {
            adView.getBodyView().setVisibility(View.GONE);
        } else {
            adView.getBodyView().setVisibility(View.GONE);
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
            ((ImageView) adView.getIconView()).setImageDrawable(
                    nativeAd.getIcon().getDrawable());
            adView.getIconView().setVisibility(View.VISIBLE);
        }

        if (nativeAd.getPrice() == null) {
            adView.getPriceView().setVisibility(View.GONE);
        } else {
            adView.getPriceView().setVisibility(View.GONE);
            ((TextView) adView.getPriceView()).setText(nativeAd.getPrice());
        }

        if (nativeAd.getStore() == null) {
            adView.getStoreView().setVisibility(View.GONE);
        } else {
            adView.getStoreView().setVisibility(View.GONE);
            ((TextView) adView.getStoreView()).setText(nativeAd.getStore());
        }

        if (nativeAd.getStarRating() == null) {
            adView.getStarRatingView().setVisibility(View.INVISIBLE);
        } else {
            ((RatingBar) adView.getStarRatingView())
                    .setRating(nativeAd.getStarRating().floatValue());
            adView.getStarRatingView().setVisibility(View.VISIBLE);
        }

        if (nativeAd.getAdvertiser() == null) {
            adView.getAdvertiserView().setVisibility(View.INVISIBLE);
        } else {
            ((TextView) adView.getAdvertiserView()).setText(nativeAd.getAdvertiser());
            adView.getAdvertiserView().setVisibility(View.VISIBLE);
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

    @Override
    public void onUserInteraction() {
        super.onUserInteraction();
        userIsInteracting = true;
    }

    private void setLang(String lang) {

      /*  English, French, Spanish, German, Irish , Brazil , hindi, telugu.
            en, 	fr,      se,      de,      ga,     pt, 		hi,   te.
        English, Français, Español, Deutsch, Gaeilge, Brasil, हिंदी, తెలుగు*/

        switch (lang) {
            case "अंग्रेज़ी":
            case "English":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "en").apply();
                setLocale("en");
                break;
            case "हिंदी":
            case "Hindi":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "hi").apply();
                setLocale("hi");
                break;
            case "తెలుగు":
            case "te":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "te").apply();
                setLocale("te");
                break;
            case "Français":
            case "fr":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "fr").apply();
                setLocale("fr");
                break;
            case "Español":
            case "es":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "es").apply();
                setLocale("es");
                break;
            case "Deutsch":
            case "de":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "de").apply();
                setLocale("de");
                break;
            case "Gaeilge":
            case "ga":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ga").apply();
                setLocale("ga");
                break;
            case "Brasil":
            case "pt":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "pt").apply();
                setLocale("pt");
                break;
            case "اردو":
            case "ur":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ur").apply();
                setLocale("ur");
                break;
            case "বাংলা":
            case "bn":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "bn").apply();
                setLocale("bn");
                break;
            case "عربي":
            case "ar":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ar").apply();
                setLocale("ar");
                break;
            case "नेपाली":
            case "ne":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ne").apply();
                setLocale("ne");
                break;
            case "Melayu":
            case "ms":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ms").apply();
                setLocale("ms");
                break;
            case "italiana":
            case "it":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "it").apply();
                setLocale("it");
                break;
            case "मराठी":
            case "mr":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "mr").apply();
                setLocale("mr");
                break;
            case "தமிழ்":
            case "ta":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ta").apply();
                setLocale("ta");
                break;
            case "ગુજરાતી":
            case "gu":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "gu").apply();
                setLocale("gu");
                break;
            case "ಕನ್ನಡ":
            case "kn":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "kn").apply();
                setLocale("kn");
                break;
            case "മലയാളം":
            case "ml":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ml").apply();
                setLocale("ml");
                break;
            case "ଓଡିଆ":
            case "or":
                getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "or").apply();
                setLocale("or");
                break;
        }
    }

    public void setLocale(String lang) {
//        myLocale = new Locale(lang);
        /*Resources res = getResources();
        DisplayMetrics dm = res.getDisplayMetrics();
        Configuration conf = res.getConfiguration();
//        conf.locale = myLocale;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            conf.setLocale(myLocale);
        } else {
            conf.locale = myLocale;
        }
        res.updateConfiguration(conf, dm);
        finishAffinity();
        Intent refresh = new Intent(this, SplashActivity.class);
        refresh.addFlags(FLAG_ACTIVITY_NEW_TASK);
        startActivity(refresh);*/

        LocaleHelper.setLocale(LanguageActivity.this, lang);
//        attachBaseContext(Language.this);
        Intent returnIntent = new Intent();
        returnIntent.putExtra("language", lang);
        setResult(Activity.RESULT_OK, returnIntent);
        finish();

    }

    public void finishLang(View view) {
        if (userIsInteracting) {
            String lang = sprLang.getSelectedItem().toString();
            setLang(lang);
        }

    }

    @Override
    protected void attachBaseContext(Context base) {
        String currentLang = Locale.getDefault().getLanguage();
        if(currentLang.equals("en")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "en"));
        }else if(currentLang.equals("hi")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "hi"));
        }else if(currentLang.equals("te")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "te"));
        }else if(currentLang.equals("fr")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "fr"));
        }else if(currentLang.equals("es")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "es"));
        }else if(currentLang.equals("de")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "de"));
        }else if(currentLang.equals("ga")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "ga"));
        }else if(currentLang.equals("pt")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "pt"));
        }else if(currentLang.equals("ar")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "ar"));
        }else if(currentLang.equals("bn")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "bn"));
        }else if(currentLang.equals("gu")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "gu"));
        }else if(currentLang.equals("it")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "it"));
        }else if(currentLang.equals("kn")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "kn"));
        }else if(currentLang.equals("ml")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "ml"));
        }else if(currentLang.equals("mr")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "mr"));
        }else if(currentLang.equals("ms")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "ms"));
        }else if(currentLang.equals("ne")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "ne"));
        }else if(currentLang.equals("or")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "or"));
        }else if(currentLang.equals("ta")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "ta"));
        }else if(currentLang.equals("ur")){
            super.attachBaseContext(LocaleHelper.onAttach(base, "ur"));
        }else{
            super.attachBaseContext(LocaleHelper.onAttach(base, "en"));
        }
    }



}
