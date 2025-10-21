package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;

import static android.content.ContentValues.TAG;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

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
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.FramesLoadActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.FaceSwapFramesActivity;

public class ExitNewActivity extends BaseActivity {

    private FrameLayout adAtExit;
    private NativeAd nativeAd;
    private RelativeLayout aiFeatures;
    private  RelativeLayout framesFeature;
    private TextView goBack;
    private TextView exitApp;
    private static final int PERMISSION_CAMERA_REQUEST_CODE = 201;
    private static final int PERMISSION__STORAGE_REQUEST_CODE = 200;

    private void hideSystemUI() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            getWindow().setDecorFitsSystemWindows(false);
            getWindow().getInsetsController().hide(WindowInsets.Type.systemBars());
            getWindow().getInsetsController().setSystemBarsBehavior(
                    WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            );
        } else {
            View decorView = getWindow().getDecorView();
            decorView.setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_FULLSCREEN
            );
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exit_new);
//        hideSystemUI();
        adAtExit=findViewById(R.id.adAtExitscreen);
        aiFeatures=findViewById(R.id.ai_features);
        framesFeature=findViewById(R.id.frames_features);
        goBack=findViewById(R.id.go_back);
        exitApp=findViewById(R.id.ext_app);

        if (CloudDatabase.getFirebase().getShowNativeAd() != null) {
            if (CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
               // loadUnifiedNativeAD();
            }
            else {
                if (adAtExit!=null){
                    adAtExit.setVisibility(View.GONE);
                }

            }
        }
        else {
            if (adAtExit!=null){
                adAtExit.setVisibility(View.GONE);
            }
        }
      //  loadUnifiedNativeAD();
        if (CloudDatabase.getFirebase().isEnableFaceSwap()) {
            aiFeatures.setVisibility(View.VISIBLE);
        } else {
            aiFeatures.setVisibility(View.GONE);
        }

        aiFeatures.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (CommonMethods.getInstance()!=null){

                    if (CloudDatabase.getFirebase().getNewSinglefaceSwapCategoriesJson()!=null) {
                        if (!CloudDatabase.getFirebase().getNewSinglefaceSwapCategoriesJson().equals("")) {
                            String jsonString = CloudDatabase.getFirebase().getNewSinglefaceSwapCategoriesJson();
                            CommonMethods.getInstance().setCommonFaceSwapJson(jsonString);
                        }
                    }

                }

                Intent i = new Intent(ExitNewActivity.this, FramesLoadActivity.class);
//                i.putExtra("FROM_FEATURE", "FACE_SWAP");
                i.putExtra("FROM_FEATURE", "SINGLE");
                i.putExtra("FRAME_ID", 1);
                startActivity(i);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
            }
        });
        framesFeature.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {



                if (android.os.Build.VERSION.SDK_INT >= 32) {
                    if (ContextCompat.checkSelfPermission(ExitNewActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(ExitNewActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, PERMISSION__STORAGE_REQUEST_CODE);
                    }
                    else if (ContextCompat.checkSelfPermission(ExitNewActivity.this, Manifest.permission.CAMERA)
                            != PackageManager.PERMISSION_GRANTED){
                        ActivityCompat.requestPermissions(ExitNewActivity.this,
                                new String[]{Manifest.permission.CAMERA},
                                PERMISSION_CAMERA_REQUEST_CODE);

                    }
                    else {
                        startActivity(new Intent(ExitNewActivity.this, FramesLoadActivity.class)
                                .putExtra("FROM_FEATURE", "DOUBLE")
                                .putExtra("FRAME_ID", 3));
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        finish();
                    }
                } else if (ContextCompat.checkSelfPermission(ExitNewActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(ExitNewActivity.this,
                            new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
                                    Manifest.permission.READ_EXTERNAL_STORAGE},
                            PERMISSION__STORAGE_REQUEST_CODE);
                }
                else if (ContextCompat.checkSelfPermission(ExitNewActivity.this, Manifest.permission.CAMERA)
                        != PackageManager.PERMISSION_GRANTED){
                    ActivityCompat.requestPermissions(ExitNewActivity.this,
                            new String[]{Manifest.permission.CAMERA},
                            PERMISSION_CAMERA_REQUEST_CODE);

                }
                else {
                    startActivity(new Intent(ExitNewActivity.this, FramesLoadActivity.class)
                            .putExtra("FROM_FEATURE", "DOUBLE")
                            .putExtra("FRAME_ID", 3));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();
                }
            }
        });
        goBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        exitApp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finishAffinity();
            }
        });

    }

    /*private void loadUnifiedNativeAD() {
        //  String adUnitId = adUnitIds[currentAdIndex];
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
                                    // currentAdIndex = 0;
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
                                    if (ExitNewActivity.this.nativeAd != null) {
                                        ExitNewActivity.this.nativeAd.destroy();
                                    }
                                    ExitNewActivity.this.nativeAd = nativeAd;
                                    FrameLayout frameLayout = findViewById(R.id.adAtExitscreen);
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
                                                    if (adAtExit!=null){
                                                        adAtExit.setVisibility(View.GONE);
                                                    }
                                       *//* if (currentAdIndex <2) {
                                            currentAdIndex++;
                                            loadUnifiedNativeADBottom(bottomSheetDialog);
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
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == 1000) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Log.d(TAG, "Permission granted");

            } else {
                Log.d(TAG, "Permission denied");
            }
        }
        if (requestCode == PERMISSION__STORAGE_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                //openCamera();

                if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(this,
                            new String[]{Manifest.permission.CAMERA},
                            PERMISSION_CAMERA_REQUEST_CODE);
                }
            } else {
                showStoragePermisionDialog();

            }
        }
        if (requestCode == PERMISSION_CAMERA_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                //openGallery();


                startActivity(new Intent(ExitNewActivity.this, FramesLoadActivity.class)
                        .putExtra("FROM_FEATURE", "DOUBLE")
                        .putExtra("FRAME_ID", 3));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();


            } else {

                showPermisionDialog1();
            }
        }





    }

    private void showStoragePermisionDialog() {
        android.app.AlertDialog.Builder dialog = new android.app.AlertDialog.Builder(this);
        dialog.setMessage(getString(R.string.permission_request_msg));
        dialog.setTitle(getString(R.string.permission_request));
        dialog.setCancelable(false);
        dialog.setPositiveButton(getString(R.string.ok),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,
                                        int which) {
                        dialog.dismiss();
//                        requestStoragePermission(0);
                        if (android.os.Build.VERSION.SDK_INT >= 32) {
                            if (ContextCompat.checkSelfPermission(ExitNewActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                                ActivityCompat.requestPermissions(ExitNewActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, PERMISSION__STORAGE_REQUEST_CODE);
                            }
                        } else if (ContextCompat.checkSelfPermission(ExitNewActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                                != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(ExitNewActivity.this,
                                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
                                            Manifest.permission.READ_EXTERNAL_STORAGE},
                                    PERMISSION__STORAGE_REQUEST_CODE);
                        }
                    }
                });
        dialog.setNegativeButton(getString(R.string.cancel), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                finish();
            }
        });
        android.app.AlertDialog alertDialog = dialog.create();
        alertDialog.show();
    }


    public void showPermisionDialog1() {
        android.app.AlertDialog.Builder dialog = new android.app.AlertDialog.Builder(this);
        dialog.setMessage(getString(R.string.permission_request_msg));
        dialog.setTitle(R.string.permission_request);
        dialog.setCancelable(false);
        dialog.setPositiveButton(getString(R.string.ok),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,
                                        int which) {
                        if (!checkCameraPermission()) {
                            requestCameraPermission();

                        }

                    }
                });
        dialog.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                finish();
            }
        });
        android.app.AlertDialog alertDialog = dialog.create();
        alertDialog.show();
    }

    public boolean checkCameraPermission() {

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_DENIED) {
            return false;
        }

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            // Permission is not granted
            return false;
        }
        return true;
    }

    public void requestCameraPermission() {
        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA_REQUEST_CODE);

    }
}