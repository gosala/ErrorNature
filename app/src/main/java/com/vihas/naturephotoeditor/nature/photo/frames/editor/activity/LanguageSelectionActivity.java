package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.AppHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LanguageActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.CustomNative;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.interfaces.InterstitialListener;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.onboarding.CachedNativeAd;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.onboarding.OnBoardingActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger;

import java.util.Objects;

public class LanguageSelectionActivity extends BaseActivity {

    LinearLayout englishLinear, frenchLinear, spanishLinear, germanLinear, gaeilgeLinear, brasilLinear, hindiLinear, teluguLinear, bengaliLinear, nepaliLinear, malayLinear, italiLinear, maratiLinear, tamilLinear, gujaratiLinear, kannadaLinear, malayalamLinear, oriaLinear;
    RadioButton english, french, spanish, german, gaeilge, brasil, hindi, telugu, urdu, bengali, arabic, nepali, malay, itali, marati, tamil, gujarati, kannada, malayalam, oria;
    String chooseLan = "en";
    ImageView checkLanguage;
    String app_lang;
    String fromScreen;
    ImageView backLanguage;
    FrameLayout native_ad_language_selection;
    RelativeLayout urduLinear, arabicLinear;
    Dialog waterRemoveDialogInd;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_language_selection);

        Log.d("TimeCount", "LanguageSelectionActivity onCreate: ");


        checkLanguage = findViewById(R.id.languageCheck);
        backLanguage = findViewById(R.id.backLanguage);
        native_ad_language_selection = findViewById(R.id.native_ad_language_selection);

        if (CloudDatabase.getFirebase() != null) {
            if (CloudDatabase.getFirebase().isShowNativeAdOnLanguage()) {
                if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                    CustomNative.loadNativeAdHigh(LanguageSelectionActivity.this, native_ad_language_selection, getResources().getString(R.string.language_high),getResources().getString(R.string.language_n),CloudDatabase.getFirebase().isEnableHigheCPM());

                }
                else {
                    CustomNative.loadNativeAdaLL(LanguageSelectionActivity.this, native_ad_language_selection,getResources().getString(R.string.language_n));

                }

//                NativeAdManager.getInstance().showNativeAd("language", LanguageSelectionActivity.this, native_ad_language_selection);
            } else {
                if (native_ad_language_selection != null) {
                    native_ad_language_selection.setVisibility(View.GONE);
                }
            }
        } else {
            if (native_ad_language_selection != null) {
                native_ad_language_selection.setVisibility(View.GONE);
            }
        }

        if (getIntent().hasExtra("isFrom")) {
            fromScreen = getIntent().getStringExtra("isFrom");
        }
        if (fromScreen != null) {
            if (fromScreen.equals("splash")) {
                backLanguage.setVisibility(View.GONE);
                if (CloudDatabase.getFirebase()!=null){
                    if (CloudDatabase.getFirebase().isEnableHigheCPM()){

                        CachedNativeAd.preloadNativeAdOB1high(
                                LanguageSelectionActivity.this, getString(R.string.native_ob1_high),getString(R.string.native_ob1_n));
                        CachedNativeAd.preloadNativeAdFullhigh(
                                LanguageSelectionActivity.this, getString(R.string.native_full_high),getString(R.string.native_full));
                        CachedNativeAd.preloadNativeAdOB2high(
                                LanguageSelectionActivity.this,getString(R.string.native_ob2_high), getString(R.string.native_ob2_n));
                        CachedNativeAd.preloadNativeAdOB3high(
                                LanguageSelectionActivity.this, getString(R.string.native_ob3_high),getString(R.string.native_ob3_n));
                    }
                    else {
                        CachedNativeAd.preloadNativeAdOB1(
                                LanguageSelectionActivity.this, getString(R.string.native_ob1_n));
                        CachedNativeAd.preloadNativeAdFull(
                                LanguageSelectionActivity.this, getString(R.string.native_full));
                        CachedNativeAd.preloadNativeAdOB2(
                                LanguageSelectionActivity.this, getString(R.string.native_ob2_n));
                        CachedNativeAd.preloadNativeAdOB3(
                                LanguageSelectionActivity.this, getString(R.string.native_ob3_n));
                    }
                }

            }
        }
        AnalyticsLogger.logEvent(LanguageSelectionActivity.this, "LnaguageScreen", null);

        AnalyticsLogger.logEvent(LanguageSelectionActivity.this, "screen_view_language", null);


        backLanguage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        english = findViewById(R.id.english);
        french = findViewById(R.id.french);
        spanish = findViewById(R.id.spanish);
        german = findViewById(R.id.german);
        gaeilge = findViewById(R.id.gaeilge);
        brasil = findViewById(R.id.brasil);
        hindi = findViewById(R.id.hindi);
        telugu = findViewById(R.id.telugu);
        urdu = findViewById(R.id.urdu);
        arabic = findViewById(R.id.arabic);
        nepali = findViewById(R.id.nepali);
        malay = findViewById(R.id.malay);
        itali = findViewById(R.id.itali);
        marati = findViewById(R.id.marati);
        tamil = findViewById(R.id.tamil);
        gujarati = findViewById(R.id.gujarati);
        kannada = findViewById(R.id.kannada);
        malayalam = findViewById(R.id.malayalam);
        oria = findViewById(R.id.oria);
        bengali = findViewById(R.id.bengali);


        englishLinear = findViewById(R.id.englishLinear);
        frenchLinear = findViewById(R.id.frenchLinear);
        spanishLinear = findViewById(R.id.spanishLinear);
        germanLinear = findViewById(R.id.germanLinear);
        gaeilgeLinear = findViewById(R.id.gaeilgeLinear);
        brasilLinear = findViewById(R.id.brasilLinear);
        hindiLinear = findViewById(R.id.hindiLinear);
        teluguLinear = findViewById(R.id.teluguLinear);
        urduLinear = findViewById(R.id.urduLinear);
        bengaliLinear = findViewById(R.id.bengaliLinear);
        arabicLinear = findViewById(R.id.arabicLinear);
        nepaliLinear = findViewById(R.id.nepaliLinear);
        malayLinear = findViewById(R.id.malayLinear);
        italiLinear = findViewById(R.id.italiLinear);
        maratiLinear = findViewById(R.id.maratiLinear);
        tamilLinear = findViewById(R.id.tamilLinear);
        gujaratiLinear = findViewById(R.id.gujaratiLinear);
        kannadaLinear = findViewById(R.id.kannadaLinear);
        malayalamLinear = findViewById(R.id.malayalamLinear);
        oriaLinear = findViewById(R.id.oriaLinear);
        if (fromScreen != null) {
            if (fromScreen.equals("splash")) {
//                showOnlauncAd();
                if(CloudDatabase.getFirebase()!=null && CloudDatabase.getFirebase().isOnLaunchInterstitial()){
                    /*noWater();
                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                        if (waterRemoveDialogInd != null && waterRemoveDialogInd.isShowing()) {
                            waterRemoveDialogInd.dismiss();
                        }
                        AnalyticsLogger.logEvent(LanguageSelectionActivity.this, "lang_Interstitial_show", null);
                        InterstitialAdManagerDynamic.getInstance().showInterstitialAd(this, "lang");
                    }, 1000);*/
//                    InterstitialAdManager.getInstance().showInterstitialAd(this, "language");

                    InterstitialAdManager.getInstance().showInterstitialAdSeparateCheck(this, "language", new InterstitialListener() {
                        @Override
                        public void onAdShown(String placement) {

                            Log.d("LangActivity", "✅ Ad shown for " + placement);
                            // continue flow
                        }

                        @Override
                        public void onAdNotShown(String placement, String reason) {
                            Log.d("LangActivity", "❌ Ad NOT shown for " + placement + ". Reason: " + reason);
                            if(CloudDatabase.getFirebase().isShowNativeIfInterstitialNotLoaded()){
                                startActivity(new Intent(LanguageSelectionActivity.this, FullScreenAdActivity.class));
                            }
                        }
                    });

                }

                if (CloudDatabase.getFirebase()!=null && CloudDatabase.getFirebase().getShowNativeAdOnMainScreen() != null && CloudDatabase.getFirebase().getShowNativeAdOnMainScreen().equals("true")) {
                    if (NativeAdManager.getInstance() != null) {
                        NativeAdManager.getInstance().preloadNativeAd(LanguageSelectionActivity.this, "home", getResources().getString(R.string.home_n));
                    }
                }
            }
        }

        checkLanguage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                setLocale(chooseLan);
                Log.d("check languageess", chooseLan);
                AnalyticsHelper.trackClick("checkLanguage", getScreenName());
                AnalyticsLogger.logEvent(LanguageSelectionActivity.this, "LnaguAgeSelected", null);
                if (fromScreen != null) {
                    if (fromScreen.equals("homeScreen")) {
                       /* Intent returnIntent = new Intent();
                        returnIntent.putExtra("language", chooseLan);
                        setResult(Activity.RESULT_OK, returnIntent);*/
                        // finish();

                        Intent intent = new Intent(LanguageSelectionActivity.this, Home.class);
                        intent.putExtra("fromSave", "true");
                        startActivity(intent);
                    } else {
                        if (CloudDatabase.getFirebase() != null) {
                            if (CloudDatabase.getFirebase().isEnableTutorial()) {
                                FirebaseAnalytics.getInstance(LanguageSelectionActivity.this).logEvent("button_click_language_check", null);
                                Intent intent = new Intent(LanguageSelectionActivity.this, OnBoardingActivity.class);
                                intent.putExtra("language", chooseLan);
                                startActivity(intent);
                            } else {
                                Intent intent = new Intent(LanguageSelectionActivity.this, Home.class);
                                intent.putExtra("froms", "tut");
                                startActivity(intent);
                            }
                        } else {
                            Intent intent = new Intent(LanguageSelectionActivity.this, Home.class);
                            intent.putExtra("froms", "tut");
                            startActivity(intent);
                        }
                    }
                } else {
                    if (CloudDatabase.getFirebase() != null) {
                        if (CloudDatabase.getFirebase().isEnableTutorial()) {
                            FirebaseAnalytics.getInstance(LanguageSelectionActivity.this).logEvent("button_click_language_check", null);
                            Intent intent = new Intent(LanguageSelectionActivity.this, OnBoardingActivity.class);
                            intent.putExtra("language", chooseLan);
                            startActivity(intent);
                        } else {
                            Intent intent = new Intent(LanguageSelectionActivity.this, Home.class);
                            intent.putExtra("froms", "tut");
                            startActivity(intent);

                        }
                    } else {
                        Intent intent = new Intent(LanguageSelectionActivity.this, Home.class);
                        intent.putExtra("froms", "tut");
                        startActivity(intent);
                    }
                }

                finish();
            }
        });


        // changeBackgroundforLayouts();
        // changeColorforRadioButtons();


        app_lang = getSharedPreferences("PHOTOFR", MODE_PRIVATE).getString("Lang", "en");
        System.out.println(app_lang);
        chooseLan = app_lang;

        switch (app_lang) {
            case "hi":
                hindiLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                hindi.setChecked(true);

                break;
            case "te":
                teluguLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                telugu.setChecked(true);

                break;
            case "es":
                spanishLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                spanish.setChecked(true);

                break;
            case "fr":
                frenchLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                french.setChecked(true);

                break;
            case "de":
                germanLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                german.setChecked(true);

                break;
            case "ga":
                gaeilgeLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                gaeilge.setChecked(true);

                break;
            case "pt":
                brasilLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                brasil.setChecked(true);

                break;
            case "ur":
                urduLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                urdu.setChecked(true);

                break;
            case "bn":
                bengaliLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                bengali.setChecked(true);

                break;
            case "ar":
                arabicLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                arabic.setChecked(true);

                break;
            case "ne":
                nepaliLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                nepali.setChecked(true);

                break;
            case "ms":
                malayLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                malay.setChecked(true);

                break;
            case "it":
                italiLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                itali.setChecked(true);

                break;
            case "mr":
                maratiLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                marati.setChecked(true);

                break;
            case "ta":
                tamilLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                tamil.setChecked(true);

                break;
            case "gu":

                gujaratiLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                gujarati.setChecked(true);

                break;
            case "kn":

                kannadaLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                kannada.setChecked(true);

                break;
            case "ml":

                malayalamLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                malayalam.setChecked(true);

                break;
            case "or":

                oriaLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                oria.setChecked(true);

                break;
            default:
                englishLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                english.setChecked(true);
                break;
        }

        englishLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // changeBackgroundforLayouts();
                // changeColorforRadioButtons();
                englishLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                english.setChecked(true);
                //  getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "en").apply();
                //setLocale("en");
                chooseLan = "en";


                // englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                // english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);


            }
        });
        frenchLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // changeBackgroundforLayouts();
                // changeColorforRadioButtons();
                frenchLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                french.setChecked(true);
                //   getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "fr").apply();
                chooseLan = "fr";

                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                // french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);


            }
        });

        spanishLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                spanishLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                spanish.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "es").apply();
                chooseLan = "es";

                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                // spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        germanLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                germanLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                german.setChecked(true);
                //  getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "de").apply();
                chooseLan = "de";

                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                // german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        gaeilgeLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                gaeilgeLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                gaeilge.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ga").apply();
                chooseLan = "ga";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                // gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        brasilLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                brasilLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                brasil.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "pt").apply();
                chooseLan = "pt";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                // brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                // brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        hindiLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // changeBackgroundforLayouts();
                // changeColorforRadioButtons();
                hindiLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                hindi.setChecked(true);
                //  getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "hi").apply();
                chooseLan = "hi";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                // hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        teluguLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                teluguLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                telugu.setChecked(true);
                //  getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "te").apply();
                chooseLan = "te";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                //  teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                // telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        urduLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //   changeBackgroundforLayouts();
                //   changeColorforRadioButtons();
                urduLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                urdu.setChecked(true);
                //  getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ur").apply();
                chooseLan = "ur";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                //  urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                // urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        bengaliLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // changeBackgroundforLayouts();
                // changeColorforRadioButtons();
                bengaliLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                bengali.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "bn").apply();
                chooseLan = "bn";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                //   bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                //  bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        arabicLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                arabicLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                arabic.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ar").apply();
                chooseLan = "ar";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                // arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                // arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        nepaliLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                nepaliLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                nepali.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ne").apply();
                chooseLan = "ne";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                //nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                //  nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        malayLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //    changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                malayLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                malay.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ms").apply();
                chooseLan = "ms";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                //  malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        italiLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // changeBackgroundforLayouts();
                // changeColorforRadioButtons();
                italiLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                itali.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "it").apply();
                chooseLan = "it";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                // itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        maratiLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                maratiLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                marati.setChecked(true);
                //getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "mr").apply();
                chooseLan = "mr";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                //  marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        tamilLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                // changeColorforRadioButtons();
                tamilLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                tamil.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ta").apply();
                chooseLan = "ta";

                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                //  tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                //  tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        gujaratiLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                gujaratiLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                gujarati.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "gu").apply();
                chooseLan = "gu";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                //  gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                //  gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        kannadaLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //   changeBackgroundforLayouts();
                //   changeColorforRadioButtons();
                kannadaLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                kannada.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "kn").apply();
                chooseLan = "kn";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                //  kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                // kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        malayalamLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //   changeBackgroundforLayouts();
                //   changeColorforRadioButtons();
                malayalamLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                malayalam.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ml").apply();
                chooseLan = "ml";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                //  malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                //  malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        oriaLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // changeBackgroundforLayouts();
                // changeColorforRadioButtons();
                oriaLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                oria.setChecked(true);
                //getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "or").apply();
                chooseLan = "or";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                // oria.setChecked(false);

            }
        });


        english.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // changeBackgroundforLayouts();
                // changeColorforRadioButtons();
                englishLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                english.setChecked(true);
                //  getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "en").apply();
                //setLocale("en");
                chooseLan = "en";


                // englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                // english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);


            }
        });
        french.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // changeBackgroundforLayouts();
                // changeColorforRadioButtons();
                frenchLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                french.setChecked(true);
                //   getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "fr").apply();
                chooseLan = "fr";

                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                // french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);


            }
        });

        spanish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                spanishLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                spanish.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "es").apply();
                chooseLan = "es";

                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                // spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        german.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                germanLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                german.setChecked(true);
                //  getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "de").apply();
                chooseLan = "de";

                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                // german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        gaeilge.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                gaeilgeLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                gaeilge.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ga").apply();
                chooseLan = "ga";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                // gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        brasil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                brasilLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                brasil.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "pt").apply();
                chooseLan = "pt";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                // brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                // brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        hindi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // changeBackgroundforLayouts();
                // changeColorforRadioButtons();
                hindiLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                hindi.setChecked(true);
                //  getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "hi").apply();
                chooseLan = "hi";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                // hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        telugu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                teluguLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                telugu.setChecked(true);
                //  getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "te").apply();
                chooseLan = "te";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                //  teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                // telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        urdu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //   changeBackgroundforLayouts();
                //   changeColorforRadioButtons();
                urduLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                urdu.setChecked(true);
                //  getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ur").apply();
                chooseLan = "ur";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                //  urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                // urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        bengali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // changeBackgroundforLayouts();
                // changeColorforRadioButtons();
                bengaliLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                bengali.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "bn").apply();
                chooseLan = "bn";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                //   bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                //  bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        arabic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                arabicLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                arabic.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ar").apply();
                chooseLan = "ar";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                // arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                // arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        nepali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                nepaliLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                nepali.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ne").apply();
                chooseLan = "ne";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                //nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                //  nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        malay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //    changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                malayLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                malay.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ms").apply();
                chooseLan = "ms";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                //  malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        itali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // changeBackgroundforLayouts();
                // changeColorforRadioButtons();
                italiLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                itali.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "it").apply();
                chooseLan = "it";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                // itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        marati.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                maratiLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                marati.setChecked(true);
                //getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "mr").apply();
                chooseLan = "mr";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                //  marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        tamil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                // changeColorforRadioButtons();
                tamilLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                tamil.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ta").apply();
                chooseLan = "ta";

                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                //  tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                //  tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        gujarati.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  changeBackgroundforLayouts();
                //  changeColorforRadioButtons();
                gujaratiLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                gujarati.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "gu").apply();
                chooseLan = "gu";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                //  gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                //  gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        kannada.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //   changeBackgroundforLayouts();
                //   changeColorforRadioButtons();
                kannadaLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                kannada.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "kn").apply();
                chooseLan = "kn";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                //  kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                // kannada.setChecked(false);
                malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        malayalam.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //   changeBackgroundforLayouts();
                //   changeColorforRadioButtons();
                malayalamLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                malayalam.setChecked(true);
                // getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "ml").apply();
                chooseLan = "ml";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                //  malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                //  malayalam.setChecked(false);
                oria.setChecked(false);

            }
        });
        oria.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                // changeBackgroundforLayouts();
                // changeColorforRadioButtons();
                oriaLinear.setBackground(getDrawable(R.drawable.lang_bg_selected));
                oria.setChecked(true);
                //getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", "or").apply();
                chooseLan = "or";


                englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

                tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
                // oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));


                english.setChecked(false);
                french.setChecked(false);
                spanish.setChecked(false);
                german.setChecked(false);
                gaeilge.setChecked(false);

                brasil.setChecked(false);
                hindi.setChecked(false);
                telugu.setChecked(false);
                urdu.setChecked(false);
                bengali.setChecked(false);

                arabic.setChecked(false);
                nepali.setChecked(false);
                malay.setChecked(false);
                itali.setChecked(false);
                marati.setChecked(false);

                tamil.setChecked(false);
                gujarati.setChecked(false);
                kannada.setChecked(false);
                malayalam.setChecked(false);
                // oria.setChecked(false);

            }
        });


    }

    public void setLocale(String lang) {

        getSharedPreferences("PHOTOFR", MODE_PRIVATE).edit().putString("Lang", lang).apply();

        LocaleHelper.setLocale(LanguageSelectionActivity.this, lang);
        // this.recreate();


    }

    private void changeBackgroundforLayouts() {

        englishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        frenchLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        spanishLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        germanLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        gaeilgeLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

        brasilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        hindiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        teluguLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        urduLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        bengaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

        arabicLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        nepaliLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        malayLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        italiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        maratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

        tamilLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        gujaratiLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        kannadaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        malayalamLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));
        oriaLinear.setBackground(getDrawable(R.drawable.app_primary_tab_unselected));

    }

    private void changeColorforRadioButtons() {


        english.setChecked(false);
        french.setChecked(false);
        spanish.setChecked(false);
        german.setChecked(false);
        gaeilge.setChecked(false);

        brasil.setChecked(false);
        hindi.setChecked(false);
        telugu.setChecked(false);
        urdu.setChecked(false);
        bengali.setChecked(false);

        arabic.setChecked(false);
        nepali.setChecked(false);
        malay.setChecked(false);
        itali.setChecked(false);
        marati.setChecked(false);

        tamil.setChecked(false);
        gujarati.setChecked(false);
        kannada.setChecked(false);
        malayalam.setChecked(false);
        oria.setChecked(false);

    }

    /*private void loadUnifiedNativeAD() {
        //   String adUnitId = adUnitIds[currentAdIndex];
//        AdLoader.Builder builder = new AdLoader.Builder(this, "ca-app-pub-3940256099942544/2247696110");
        if (CloudDatabase.getFirebase()!=null) {
            if (CloudDatabase.getFirebase().getAdNative() != null) {
                if (!CloudDatabase.getFirebase().getAdNative().equals("")) {
                    AdLoader.Builder builder = new AdLoader.Builder(this, CloudDatabase.getFirebase().getAdNative());
                    builder.forNativeAd(
                            new NativeAd.OnNativeAdLoadedListener() {
                                // OnLoadedListener implementation.
                                @Override
                                public void onNativeAdLoaded(NativeAd nativeAd) {
                                    //   currentAdIndex = 0;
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
                                    if (LanguageSelectionActivity.this.nativeAd != null) {
                                        LanguageSelectionActivity.this.nativeAd.destroy();
                                    }
                                    LanguageSelectionActivity.this.nativeAd = nativeAd;
                                    FrameLayout frameLayout = findViewById(R.id.native_ad_language_selection);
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
                                                    if (native_ad_language_selection!=null){
                                                        native_ad_language_selection.setVisibility(View.GONE);
                                                    }
                                      *//*  if (currentAdIndex <2) {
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

    /*@Override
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
    }*/

    private void noWater() {
        LayoutInflater inflater = getLayoutInflater();
        View alertView = inflater.inflate(R.layout.dialog_interstitial_dialog, null);
        waterRemoveDialogInd = new Dialog(LanguageSelectionActivity.this);
        waterRemoveDialogInd.requestWindowFeature(Window.FEATURE_NO_TITLE);
        waterRemoveDialogInd.setContentView(alertView);
        Objects.requireNonNull(waterRemoveDialogInd.getWindow()).setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        waterRemoveDialogInd.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        waterRemoveDialogInd.setCancelable(false);
        if (waterRemoveDialogInd != null) {
            if (!waterRemoveDialogInd.isShowing()) {
                waterRemoveDialogInd.show();
            }
        }
    }
    @Override
    public void onBackPressed() {
        super.onBackPressed();


        // overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        // refresh your views here
        super.onConfigurationChanged(newConfig);
    }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocaleHelper.onAttach(base));
    }


}