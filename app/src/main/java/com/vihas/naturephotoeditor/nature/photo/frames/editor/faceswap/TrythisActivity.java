package com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap;

import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.sObj;

import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;

import com.bumptech.glide.Glide;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.AlbumActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.FramesLoadActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.OccationEdit;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.InAppGalleryActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.No_Ads_Activity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.RewardAdSingleton;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.PhotoData;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class TrythisActivity extends BaseActivity {

    private static final int REQUEST_CAMERA_PERMISSION = 1;
    private static final int REQUEST_STORAGE_PERMISSION = 2;
    public static SplashActivity splashActivity;
    private static boolean canRewarded = false;
    private static boolean rewardVideoComplete = false;
    public PhotoData photoData;
    public String imageUrl, imageFilterUrl;
    public Bitmap userSelected;
    public SharedPreferences sharedPrefs;
    public int clickCount;
    ImageView selectedImage, back;
    TextView tryThis;
    Context context;
    Dialog cameraAndGallery;
    Dialog goBack, loadingADS;
    boolean itemSubscribed;
    int maxCountValue = 1;
    SharedPreferences.Editor editor;
    SharedPreferences sharedPreferences1;
    long lastClickTimestamp;
    String dummaypath, imagePathOne, imagePathTwo, imagePathThree, imagePathFour;
    CardView cardViewone, cardViewTwo, cardViewThree, cardViewFour;
    ImageView faceImageOne, faceImageTwo, swapChoices, faceImagethree, faceImageFour;
    int faceSwapFacesCount;
    int faceChoice;
    float radiusApply = 65f;
    Dialog rewardAd;
    private NativeAd nativeAd;
    private NativeAd nativeAdUn;
    private String userSelectedImage;
    private RewardedAd mRewardedAd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
        setContentView(R.layout.activity_trythis);
        faceSwapFacesCount = 1;

        /*if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(TrythisActivity.this, "crop", CloudDatabase.getFirebase().getAdNative());
            }
        }*/
        AnalyticsLogger.logEvent(TrythisActivity.this, "TrythisActivity", null);


        FirebaseAnalytics.getInstance(TrythisActivity.this).logEvent("screen_view_try_this", null);

        cardViewone = findViewById(R.id.card_one);
        cardViewTwo = findViewById(R.id.card_two);
        faceImageOne = findViewById(R.id.face_image);
        faceImageTwo = findViewById(R.id.face_image2);
        swapChoices = findViewById(R.id.swap_choices);

        swapChoices.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("swapChoices", getScreenName());
                if (imagePathOne != null && imagePathTwo != null) {
                    dummaypath = imagePathOne;
                    imagePathOne = imagePathTwo;
                    imagePathTwo = dummaypath;
                    CommonMethods.getInstance().setUserImagePathOne(imagePathOne);
                    CommonMethods.getInstance().setUserImagePathTwo(imagePathTwo);
                    Glide.with(TrythisActivity.this).load(imagePathOne).into(faceImageOne);
                    Glide.with(TrythisActivity.this).load(imagePathTwo).into(faceImageTwo);
                    Log.d("Appthi tech Swap", "onClick: " + "Swap from here ");

                } else {
                    if (imagePathOne != null && imagePathTwo == null) {
                        imagePathTwo = imagePathOne;
                        imagePathOne = null;
                        CommonMethods.getInstance().setUserImagePathOne(imagePathOne);
                        CommonMethods.getInstance().setUserImagePathTwo(imagePathTwo);
                        Glide.with(TrythisActivity.this).load(imagePathTwo).into(faceImageTwo);

                        Log.d("Appthi tech Swap", "onClick: " + "Swap from  2 ");
                        faceImageOne.setImageDrawable(getDrawable(R.drawable.user_upload_icon));
                        cardViewone.setRadius(0f);
                        cardViewTwo.setRadius(radiusApply);
                    } else if (imagePathOne == null && imagePathTwo != null) {
                        Log.d("Appthi tech Swap", "onClick: " + "Swap from 3 ");
                        imagePathOne = imagePathTwo;
                        imagePathTwo = null;
                        CommonMethods.getInstance().setUserImagePathOne(imagePathOne);
                        CommonMethods.getInstance().setUserImagePathTwo(imagePathTwo);
                        Glide.with(TrythisActivity.this).load(imagePathOne).into(faceImageOne);
                        faceImageTwo.setImageDrawable(getDrawable(R.drawable.user_upload_icon));
                        cardViewTwo.setRadius(0f);
                        cardViewone.setRadius(radiusApply);
                    } else {
                        //  Toast.makeText(ImageChoosen.this, ImageChoosen.this.getString(R.string.sel_atleast_one_img), Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
        imageUrl = getIntent().getStringExtra("selected_image_url");
        imageFilterUrl = getIntent().getStringExtra("selected_image_url_Filter");
        CommonMethods.getInstance().setImageUrl(imageUrl);
        photoData = new PhotoData(this);
//        if (CommonMethods.getInstance() != null) {
//            if (CommonMethods.getInstance().getUserImagePathOne() != null) {
//                imagePathOne = CommonMethods.getInstance().getUserImagePathOne();
//                cardViewone.setRadius(radiusApply);
//                Glide.with(TrythisActivity.this).load(CommonMethods.getInstance().getUserImagePathOne()).into(faceImageOne);
//            }
//
//            if (CommonMethods.getInstance().getUserImagePathTwo() != null) {
//                imagePathTwo = CommonMethods.getInstance().getUserImagePathTwo();
//                cardViewTwo.setRadius(radiusApply);
//                Glide.with(TrythisActivity.this).load(CommonMethods.getInstance().getUserImagePathTwo()).into(faceImageTwo);
//            }
//        }
        boolean clearSelections = getIntent().getBooleanExtra("clearSelections", false);
        if (clearSelections) {
            // clear old images
            CommonMethods.getInstance().setUserImagePathOne(null);
            CommonMethods.getInstance().setUserImagePathTwo(null);
            imagePathOne = null;
            imagePathTwo = null;

            // reset UI placeholders
            faceImageOne.setImageDrawable(getDrawable(R.drawable.user_upload_icon));
            faceImageTwo.setImageDrawable(getDrawable(R.drawable.user_upload_icon));
            cardViewone.setRadius(0f);
            cardViewTwo.setRadius(0f);
        }

        clickCount = 0;
        maxCountValue = 1;
        sharedPrefs = getSharedPreferences("SUBSCRIBE", Context.MODE_PRIVATE);
        itemSubscribed = sharedPrefs.getBoolean("ITEM_OWNED", false);
        if (itemSubscribed) {
            CommonMethods.getInstance().disableAds();
            CommonMethods.getInstance().setUniversalAppOpen(false);
        }
        if (CommonMethods.getInstance() != null) {
            maxCountValue = CommonMethods.getInstance().getDailyLimitCount();
        }
        sharedPreferences1 = getSharedPreferences("daily_limit", getApplicationContext().MODE_PRIVATE);
        editor = sharedPreferences1.edit();
        lastClickTimestamp = sharedPreferences1.getLong("lastClickTimestamp", 0);
        long currentTimestamp = System.currentTimeMillis();
        if (!isSameDay(lastClickTimestamp, currentTimestamp)) {
            checkDailyLimit();
        }
        clickCount = sharedPreferences1.getInt("clickCount", 0);
        cameraAndGallery = new Dialog(this);
        selectedImage = findViewById(R.id.imageselected);
        tryThis = findViewById(R.id.generate_image);
        back = findViewById(R.id.backTryThis);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("back", getScreenName());
                onBackPressed();
            }
        });
        photoData = new PhotoData(this);
        imageUrl = getIntent().getStringExtra("selected_image_url");
        imageFilterUrl = getIntent().getStringExtra("selected_image_url_Filter");
        CommonMethods.getInstance().setImageUrl(imageUrl);
        Glide.with(this)
                .load(imageUrl)
                .into(selectedImage);
        if (imageFilterUrl != null) {
            String[] paths = imageFilterUrl.split("/");
            userSelectedImage = paths[paths.length - 2] + "/" + paths[paths.length - 1];

        }
        if (userSelectedImage != null) {
            CommonMethods.getInstance().setUserSelectedImageName(userSelectedImage);
        }
        checkTheFileNameContains(userSelectedImage);
        faceImageOne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("faceImageOne", getScreenName());
                faceChoice = 1;
                FirebaseAnalytics.getInstance(TrythisActivity.this).logEvent("button_click_select_image", null);
                Intent intent = new Intent(TrythisActivity.this, InAppGalleryActivity.class);
                intent.putExtra("faceChoice", 1);
                startActivityForResult(intent, 406);

            }
        });
        faceImageTwo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                faceChoice = 2;
                AnalyticsHelper.trackClick("faceImageTwo", getScreenName());

                Intent intent = new Intent(TrythisActivity.this, InAppGalleryActivity.class);
                intent.putExtra("faceChoice", 2);
                startActivityForResult(intent, 406);

                /* if (false) {
                 *//*Intent intent =new Intent(TrythisActivity.this,ImageCorrectionActivity.class);
                    intent.putExtra("fromActivity","Trythis");
                    startActivityForResult(intent,112);*//*
                    homeDialog();

                } else {
                    openCameraAndGalleryDialog();
                }*/
            }
        });

        tryThis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("tryThis", getScreenName());
                FirebaseAnalytics.getInstance(TrythisActivity.this).logEvent("button_click_continue", null);
                if (imagePathOne == null && imagePathTwo == null) {
                    Toast.makeText(TrythisActivity.this, getString(R.string.Please_select_image_first), Toast.LENGTH_SHORT).show();
                    return; // stop, don't check limits or ads
                }
                lastClickTimestamp = sharedPreferences1.getLong("lastClickTimestamp", 0);
                long currentTimestamp = System.currentTimeMillis();
                if (!isSameDay(lastClickTimestamp, currentTimestamp)) {
                    checkDailyLimit();
                }
                clickCount = sharedPreferences1.getInt("clickCount", 0);
                if (CommonMethods.getInstance() != null && CloudDatabase.getFirebase() != null) {
                    int localCount = CloudDatabase.getFirebase().getSuccessfullCounts();
                    Log.d("localCount", "onClick: " + localCount);
                    if (localCount >= CloudDatabase.getFirebase().getRewardAdCount()) {
                        rewardAdDialog();
                    } else {
                        if (clickCount > maxCountValue && !itemSubscribed) {
                            if (!CommonMethods.getInstance().isDialyLimitReached()) {

                            }
                            dailyLimitdialog();
                        } else {
                            processToNext();
                        }
                    }
                }
            }
        });

        if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().isCommonScreenInterstitial()) {
            InterstitialAdManager.getInstance().showInterstitialAd(this, "imageSel");
        }

        /*if (CloudDatabase.getFirebase().getShowNativeAd() != null) {
            if (CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
                // loadUnifiedNativeAD();
            }
        }*/

    }

    public void rewardAdDialog() {
        if (!isFinishing()) {
            rewardAd = new Dialog(this);
            rewardAd.setContentView(R.layout.bottom_reward_ad_dialog);
            rewardAd.setCancelable(true);
            rewardAd.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            rewardAd.getWindow().setGravity(Gravity.BOTTOM);
            rewardAd.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            final RelativeLayout watchAd = rewardAd.findViewById(R.id.watch_reward_ad);
            final LinearLayout goPro = rewardAd.findViewById(R.id.go_premium);
            if (!isFinishing()) {
                rewardAd.show();
            }

            watchAd.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    //  showRewardAdHere();
                    AnalyticsHelper.trackClick("watchAd", getScreenName());
                    loadingAdDialog();
                    RewardAdSingleton rewardAd = RewardAdSingleton.getInstance();

                    if (rewardAd != null) {
                        if (rewardAd.mRewardedAd != null) {
                            showRewardType(rewardAd.mRewardedAd);
                        } else {

                            //sObj.loadRewardAd();
                            if (CloudDatabase.getFirebase()!=null){
                                if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                                    rewardAd.loadRewardAdHigh(TrythisActivity.this);
                                }
                                else {
                                    rewardAd.loadRewardAd(TrythisActivity.this);
                                }
                            }

                            if (loadingADS != null) {
                                if (loadingADS.isShowing()) {
                                    loadingADS.dismiss();
                                }
                            }
                            processToNext();


                        }
                    }
                }
            });

            goPro.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    AnalyticsHelper.trackClick("goPro", getScreenName());
                    if (rewardAd.isShowing() && rewardAd != null) {
                        rewardAd.dismiss();
                    }
                    Intent intent = new Intent(TrythisActivity.this, No_Ads_Activity.class);
                    startActivity(intent);
                }
            });
        }
    }

    private void showRewardType(RewardedAd mRewardedAdType) {
        if (mRewardedAdType != null) {

            if (loadingADS != null) {
                if (loadingADS.isShowing()) {
                    loadingADS.dismiss();
                }
            }
            RewardAdSingleton rewardAd = RewardAdSingleton.getInstance();


            Activity activity = TrythisActivity.this;

            mRewardedAdType.show(activity, new OnUserEarnedRewardListener() {
                @Override
                public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
                    canRewarded = true;
                    rewardVideoComplete = true;
                }
            });
            mRewardedAdType.setFullScreenContentCallback(new FullScreenContentCallback() {
                @Override
                public void onAdDismissedFullScreenContent() {
                    if (rewardVideoComplete && canRewarded) {
                    } else {
                        rewardVideoComplete = false;
                        canRewarded = false;
                    }
                    if (rewardAd!=null){
                        rewardAd.mRewardedAd = null;
                        //sObj.loadRewardAd();
                        if (CloudDatabase.getFirebase()!=null){
                            if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                                rewardAd.loadRewardAdHigh(TrythisActivity.this);
                            }
                            else {
                                rewardAd.loadRewardAd(TrythisActivity.this);
                            }
                        }
                    }


                    processToNext();
                }

                @Override
                public void onAdFailedToShowFullScreenContent(AdError adError) {

                    if (rewardAd!=null){
                        rewardAd.mRewardedAd = null;
                        //sObj.loadRewardAd();
                        if (CloudDatabase.getFirebase()!=null){
                            if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                                rewardAd.loadRewardAdHigh(TrythisActivity.this);
                            }
                            else {
                                rewardAd.loadRewardAd(TrythisActivity.this);
                            }
                        }
                    }
                    processToNext();
                }
            });
        } else {
            if (loadingADS != null) {
                if (loadingADS.isShowing()) {
                    loadingADS.dismiss();
                }
            }
            processToNext();
        }
    }

    private void processToNext() {
        if (faceSwapFacesCount == 1) {
            checkImagepathAndContinue();
        } else if (faceSwapFacesCount == 2) {
            checkImagePathsTwoAndContinue();
        } else {
            checkImagepathAndContinue();
        }
    }

    public void loadingAdDialog() {
        if (!isFinishing()) {
            loadingADS = new Dialog(TrythisActivity.this);
            loadingADS.requestWindowFeature(Window.FEATURE_NO_TITLE);
            loadingADS.setContentView(R.layout.loadingad_dialog);
            loadingADS.setCancelable(true);
            loadingADS.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, MATCH_PARENT);
            loadingADS.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            loadingADS.getWindow().setGravity(Gravity.CENTER);
            loadingADS.show();
        }
    }


    private boolean checkIsItInstallFromValidSource() {
        List<String> validInstallers = new ArrayList<>(Arrays.asList("com.android.vending", "com.google.android.feedback"));
        final String installer = getPackageManager().getInstallerPackageName(getPackageName());
        return installer != null && validInstallers.contains(installer);
        // return true;
    }

    private void checkImagepathAndContinue() {
        if (imagePathOne != null) {

            if (checkIsItInstallFromValidSource()) {
                if (CommonMethods.getInstance() != null) {
                    if (CommonMethods.getInstance().getSelectedBitmapface() != null) {
                        if (imagePathOne != null) {
                            CommonMethods.getInstance().setUserImageFinalPath(imagePathOne);
                            Intent intent = new Intent(TrythisActivity.this, ProcessingActivity.class);
                            intent.putExtra("isEnahnce", false);
                            intent.putExtra("faceCountValue", 1);
                            startActivity(intent);
                            finish();
                        }
                    }
                }
            } else {
                // unlicensedCopyDialog();

                if (CommonMethods.getInstance() != null) {
                    if (CommonMethods.getInstance().getSelectedBitmapface() != null) {
                        if (imagePathOne != null) {
                            CommonMethods.getInstance().setUserImageFinalPath(imagePathOne);
                            Intent intent = new Intent(TrythisActivity.this, ProcessingActivity.class);
                            intent.putExtra("isEnahnce", false);
                            intent.putExtra("faceCountValue", 1);
                            startActivity(intent);
                            finish();
                        }
                    }
                }

            }
        } else {
            Toast.makeText(this, getString(R.string.Please_upload), Toast.LENGTH_SHORT).show();
        }
    }


    private void checkImagePathsTwoAndContinue() {
        if (imagePathOne != null && imagePathTwo != null) {
            Intent intent = new Intent(TrythisActivity.this, SelectedImage.class);
            intent.putExtra("facesSwapCount", faceSwapFacesCount);
            startActivity(intent);
            finish();

        } else {
            if (imagePathOne != null && imagePathTwo == null) {
                Toast.makeText(this, getString(R.string.Upload_Another_Image), Toast.LENGTH_SHORT).show();
            } else if (imagePathOne == null && imagePathTwo != null) {
                Toast.makeText(this, getString(R.string.Upload_Another_Image), Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,getString(R.string.Upload_Another_Image) , Toast.LENGTH_SHORT).show();
            }
        }
    }


    private void checkTheFileNameContains(String name) {


        if (name != null) {
            if (name.contains("two")) {
                faceSwapFacesCount = 1;
               /* cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.GONE);
                cardViewThree.setVisibility(View.GONE);
                cardViewFour.setVisibility(View.GONE);*/
                checkTwoImageConditions(name);
            } else if (name.contains("three")) {
                Log.d("checkkkkk1111", name);
                checkThreeImageConditions(name);
            } else if (name.contains("four")) {
                checkFourImageConditions(name);
            } else if (name.contains("dual")) {
                faceSwapFacesCount = 2;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                // cardViewThree.setVisibility(View.GONE);
                // cardViewFour.setVisibility(View.GONE);
            } else {
                faceSwapFacesCount = 1;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.GONE);
                swapChoices.setVisibility(View.GONE);
                // cardViewThree.setVisibility(View.GONE);
                //  cardViewFour.setVisibility(View.GONE);
            }
        }


    }

    private void checkFourImageConditions(String name) {
        if (name != null) {
            if (name.contains("four_1234")) {
                faceSwapFacesCount = 4;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                //   cardViewThree.setVisibility(View.VISIBLE);
                //  cardViewFour.setVisibility(View.VISIBLE);

            } else if (name.contains("four_123")) {
                faceSwapFacesCount = 3;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                //  cardViewThree.setVisibility(View.VISIBLE);
                //   cardViewFour.setVisibility(View.GONE);

            } else if (name.contains("four_124")) {
                faceSwapFacesCount = 3;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                //   cardViewThree.setVisibility(View.VISIBLE);
                //   cardViewFour.setVisibility(View.GONE);

            } else if (name.contains("four_134")) {
                faceSwapFacesCount = 3;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                //  cardViewThree.setVisibility(View.VISIBLE);
                //  cardViewFour.setVisibility(View.GONE);

            } else if (name.contains("four_234")) {
                faceSwapFacesCount = 3;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                //  cardViewThree.setVisibility(View.VISIBLE);
                //   cardViewFour.setVisibility(View.GONE);

            } else if (name.contains("four_12")) {
                faceSwapFacesCount = 2;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                //   cardViewThree.setVisibility(View.GONE);
                //    cardViewFour.setVisibility(View.GONE);
                // Case "12"
            } else if (name.contains("four_13")) {
                faceSwapFacesCount = 2;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                //   cardViewThree.setVisibility(View.GONE);
                //   cardViewFour.setVisibility(View.GONE);
                // Case "13"
            } else if (name.contains("four_14")) {
                faceSwapFacesCount = 2;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                // cardViewThree.setVisibility(View.GONE);
                //  cardViewFour.setVisibility(View.GONE);
                // Case "14"
            } else if (name.contains("four_23")) {
                faceSwapFacesCount = 2;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                //    cardViewThree.setVisibility(View.GONE);
                //    cardViewFour.setVisibility(View.GONE);
                // Case "23"
            } else if (name.contains("four_24")) {
                faceSwapFacesCount = 2;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                //   cardViewThree.setVisibility(View.GONE);
                //   cardViewFour.setVisibility(View.GONE);

            } else if (name.contains("four_34")) {
                faceSwapFacesCount = 2;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                //   cardViewThree.setVisibility(View.GONE);
                //   cardViewFour.setVisibility(View.GONE);

            } else {
                faceSwapFacesCount = 1;

                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.GONE);
                swapChoices.setVisibility(View.GONE);
                //   cardViewThree.setVisibility(View.GONE);
                //   cardViewFour.setVisibility(View.GONE);
            }
        }
    }

    private void checkTwoImageConditions(String name) {
        if (name != null) {
            if (name.contains("two_12")) {
                faceSwapFacesCount = 2;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                //    cardViewThree.setVisibility(View.GONE);
                //   cardViewFour.setVisibility(View.GONE);

            } else {
                faceSwapFacesCount = 1;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.GONE);
                swapChoices.setVisibility(View.GONE);
                //   cardViewThree.setVisibility(View.GONE);
                //   cardViewFour.setVisibility(View.GONE);
            }
        }
    }

    private void checkThreeImageConditions(String name) {
        if (name != null) {
            if (name.contains("three_123")) {
                faceSwapFacesCount = 3;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                //   cardViewThree.setVisibility(View.VISIBLE);
                //   cardViewFour.setVisibility(View.GONE);

            } else if (name.contains("three_12")) {
                faceSwapFacesCount = 2;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                //   cardViewThree.setVisibility(View.GONE);
                //   cardViewFour.setVisibility(View.GONE);

            } else if (name.contains("three_13")) {
                faceSwapFacesCount = 2;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                //   cardViewThree.setVisibility(View.GONE);
                //   cardViewFour.setVisibility(View.GONE);

            } else if (name.contains("three_23")) {
                faceSwapFacesCount = 2;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.VISIBLE);
                //    cardViewThree.setVisibility(View.GONE);
                //    cardViewFour.setVisibility(View.GONE);
                // Case "12"
            } else if (name.contains("three_1")) {
                faceSwapFacesCount = 1;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.GONE);
                swapChoices.setVisibility(View.GONE);
                //    cardViewThree.setVisibility(View.GONE);
                //    cardViewFour.setVisibility(View.GONE);
                // Case "13"
            } else if (name.contains("three_2")) {
                faceSwapFacesCount = 1;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.GONE);
                swapChoices.setVisibility(View.GONE);
                // Case "14"
            } else if (name.contains("three_3")) {
                faceSwapFacesCount = 1;
                cardViewone.setVisibility(View.VISIBLE);
                cardViewTwo.setVisibility(View.GONE);
                swapChoices.setVisibility(View.GONE);
                // Case "23"
            } else {
                faceSwapFacesCount = 1;
                cardViewone.setVisibility(View.VISIBLE);
            }
        }
    }

    public void dailyLimitdialog() {
        if (CommonMethods.getInstance() != null) {
            CommonMethods.getInstance().setDialyLimitReached(true);
        }
        if (!isFinishing()) {
            Dialog dailyLimit = new Dialog(this);
            dailyLimit.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dailyLimit.setContentView(R.layout.daily_limit_new_dialog);
            dailyLimit.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            dailyLimit.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dailyLimit.getWindow().setGravity(Gravity.CENTER);
            dailyLimit.setCancelable(true);
            final LinearLayout goPro = dailyLimit.findViewById(R.id.goPro);
            ImageView closeDilog = dailyLimit.findViewById(R.id.close_daily_limit);
            dailyLimit.show();

            closeDilog.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    AnalyticsHelper.trackClick("closeDilog", getScreenName());
                    dailyLimit.dismiss();
                }
            });


            goPro.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    AnalyticsHelper.trackClick("goPro", getScreenName());
                    Intent intent = new Intent(TrythisActivity.this, No_Ads_Activity.class);
                    String dataToPass = "IAPFLAGENABLE";
                    intent.putExtra("FROMCARTOONEDITIAPFLAG", dataToPass);
                    intent.putExtra("fromAct", "filter");
                    startActivityForResult(intent, 111);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                }
            });
        }

    }

    public void checkDailyLimit() {


        if (clickCount > maxCountValue) {
            // Check if it has been more than 24 hours since the last click
            long currentTimestamp = System.currentTimeMillis();
            if (!isSameDay(lastClickTimestamp, currentTimestamp)) {
                // Reset click count in SharedPreferences
                editor.putLong("lastClickTimestamp", System.currentTimeMillis());
                editor.putInt("clickCount", 0);
                editor.apply();
            }
        }
    }

    public boolean isSameDay(long timestamp1, long timestamp2) {
        Calendar cal1 = Calendar.getInstance();
        cal1.setTime(new Date(timestamp1));

        Calendar cal2 = Calendar.getInstance();
        cal2.setTime(new Date(timestamp2));

        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
                cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR);
    }


    private void openCamera() {
        File photo = null;
        try {
            if (cameraAndGallery.isShowing()) {
                cameraAndGallery.dismiss();
            }
            photo = createImageFiles();
            Uri photoURI = FileProvider.getUriForFile(TrythisActivity.this, getApplicationContext().getPackageName() + ".provider", photo);
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            intent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            photoData.saveUriPath(Uri.fromFile(photo).getPath());
            if (intent.resolveActivity(getPackageManager()) != null) {
                // Start the image capture intent to take photo
                startActivityForResult(intent, 11);
            }

        } catch (IOException e) {
            //TODO warn the user the photo fail
        }
    }

    public void openGallery() {
        Intent pickIntent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        pickIntent.setType("image/*");
        pickIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        if (pickIntent.resolveActivity(getPackageManager()) != null) {
            try {
                if (cameraAndGallery.isShowing()) {
                    cameraAndGallery.dismiss();
                }
                startActivityForResult(pickIntent, 101);
            } catch (ActivityNotFoundException e) {
                Log.e("TAG", "Not Found.");
            }
        }

    }

    private File createImageFiles() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */);
        return image;
    }


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCamera();
            } else {
                Toast.makeText(TrythisActivity.this, getString(R.string.Camera_permission), Toast.LENGTH_SHORT).show();
            }
        }

        if (requestCode == REQUEST_STORAGE_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openGallery();
            } else {
                Toast.makeText(TrythisActivity.this, getString(R.string.Gallery_permission_denied), Toast.LENGTH_SHORT).show();
            }
        }
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == -1 && requestCode == 11) {
            Uri uri = Uri.fromFile(new File(photoData.getUriPath()));
            if (uri != null) {
                Intent intent1 = new Intent(this, CropperActivity.class);
                CommonMethods.getInstance().setGalleryUri(uri);
                intent1.putExtra("DATA", uri.toString());
                intent1.putExtra("PERSON", "CAM");
                intent1.putExtra("faceChoice", faceChoice);
                startActivityForResult(intent1, 406);
            }

        }

        if (requestCode == 101 && resultCode == -1 && data != null) {
            Intent intent = new Intent(this, CropperActivity.class);
            Uri uri = data.getData();
            if (uri != null) {
                CommonMethods.getInstance().setGalleryUri(uri);
                intent.putExtra("DATA", uri.toString());
                intent.putExtra("PERSON", "GAL");
                intent.putExtra("faceChoice", faceChoice);
                startActivityForResult(intent, 406);
            }

        }

        if (requestCode == 406) {
            if (CommonMethods.getInstance() != null) {
                if (faceChoice == 1) {
                    if (CommonMethods.getInstance().getUserImagePathOne() != null) {
                        imagePathOne = CommonMethods.getInstance().getUserImagePathOne();
                        cardViewone.setRadius(radiusApply);
                        Glide.with(TrythisActivity.this).load(CommonMethods.getInstance().getUserImagePathOne()).into(faceImageOne);
                    }
                } else if (faceChoice == 2) {
                    if (CommonMethods.getInstance().getUserImagePathTwo() != null) {
                        imagePathTwo = CommonMethods.getInstance().getUserImagePathTwo();
                        cardViewTwo.setRadius(radiusApply);
                        Glide.with(TrythisActivity.this).load(CommonMethods.getInstance().getUserImagePathTwo()).into(faceImageTwo);
                    }
                } else {
                    if (CommonMethods.getInstance().getUserImageFinalPath() != null) {
                        imagePathOne = CommonMethods.getInstance().getUserImageFinalPath();
                        cardViewone.setRadius(radiusApply);
                        Glide.with(TrythisActivity.this).load(CommonMethods.getInstance().getUserImageFinalPath()).into(faceImageOne);
                    }
                }
            }
        }

    }


    @Override
    public void onBackPressed() {


        /*Intent intent = new Intent(TrythisActivity.this, Home.class);
        intent.putExtra("fromSave", "true");
        startActivity(intent);*/
        FirebaseAnalytics.getInstance(TrythisActivity.this).logEvent("navigation_back_try_this", null);
        finish();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        finish();

        //super.onBackPressed();
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("onPauseeeee", "1");
        if (CommonMethods.getInstance() != null) {
            CommonMethods.getInstance().setUniversalAppOpen(true);
        }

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