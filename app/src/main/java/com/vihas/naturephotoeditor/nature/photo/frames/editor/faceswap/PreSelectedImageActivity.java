package com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap;

import static android.content.ContentValues.TAG;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import android.Manifest;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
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
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.appcheck.FirebaseAppCheck;
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory;
import com.google.firebase.messaging.FirebaseMessaging;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.AppHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.BlendFrames;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.InAppGalleryActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.SelectImageActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.PhotoData;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PreSelectedImageActivity extends BaseActivity {

    ImageView portrait_image;
    public String imageUrl, imageFilterUrl;
    ImageView backButton;
    LinearLayout takePicture;
    LinearLayout chooseFromGallery;
    private static final int REQUEST_CAMERA_PERMISSION = 1;
    private static final int REQUEST_STORAGE_PERMISSION = 2;
    public PhotoData photoData;
    private NativeAd nativeAd;
    Dialog goBack;
    private boolean isGallerySelected;
    FrameLayout adAtSelect_ai_frames;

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
        setContentView(R.layout.activity_pre_selected_image);
//        hideSystemUI();
        portrait_image = findViewById(R.id.portrait_image);
        backButton = findViewById(R.id.background_back);
        takePicture = findViewById(R.id.take_picture);
        chooseFromGallery = findViewById(R.id.choose_from_gallery);
        adAtSelect_ai_frames = findViewById(R.id.adAtSelect_ai_frames);
        CommonMethods.getInstance().setUniversalAppOpen(false);

        /*if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(PreSelectedImageActivity.this, "crop", CloudDatabase.getFirebase().getAdNative());
            }
        }*/
        //  DebugAppCheckProviderFactory.getInstance());

        //  PlayIntegrityAppCheckProviderFactory.getInstance());

        /*if (CloudDatabase.getFirebase().getFrameSelectionInterstitial() != null) {
            if (CloudDatabase.getFirebase().getFrameSelectionInterstitial().equals("true")) {
                InterstitialAdManagerDynamic.getInstance().showInterstitialAd(this, "home");
            }
        }*/

        if (CloudDatabase.getFirebase().getShowNativeAd() != null) {
            if (CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
//                loadUnifiedNativeAD();
            } else {
                if (adAtSelect_ai_frames != null) {
                    adAtSelect_ai_frames.setVisibility(View.GONE);
                }
            }
        } else {
            if (adAtSelect_ai_frames != null) {
                adAtSelect_ai_frames.setVisibility(View.GONE);
            }
        }

        imageUrl = getIntent().getStringExtra("selected_image_url");
        imageFilterUrl = getIntent().getStringExtra("selected_image_url_Filter");
        CommonMethods.getInstance().setImageUrl(imageUrl);
        photoData = new PhotoData(this);

        Glide.with(this)
                .load(imageUrl)
                .into(portrait_image);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        takePicture.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isGallerySelected = false;

                if (false) {
                    /*Intent intent =new Intent(TrythisActivity.this,ImageCorrectionActivity.class);
                    intent.putExtra("fromActivity","Trythis");
                    startActivityForResult(intent,112);*/

                    homeDialog();

                } else {
                   /* if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                    } else {


                    }*/
                    if (android.os.Build.VERSION.SDK_INT >= 32) {
                        if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_STORAGE_PERMISSION);
                        } else if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                        } else {
                            openCamera();

                        }
                    } else if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_STORAGE_PERMISSION);
                    } else if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                    } else {
                        openCamera();

                    }
                }


            }
        });
        chooseFromGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                isGallerySelected = true;

                if (false) {
                    /*Intent intent =new Intent(TrythisActivity.this,ImageCorrectionActivity.class);
                    intent.putExtra("fromActivity","Trythis");
                    startActivityForResult(intent,112);*/

                    homeDialog();

                } else {
                    if (android.os.Build.VERSION.SDK_INT >= 32) {
                        if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_STORAGE_PERMISSION);
                        } else if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                        } else {
                            openGallery();

                        }
                    } else if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_STORAGE_PERMISSION);
                    } else if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                    } else {
                        openGallery();

                    }
                }

            }
        });
    }

    public void openGallery() {
        Intent pickIntent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        pickIntent.setType("image/*");
        pickIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        if (pickIntent.resolveActivity(getPackageManager()) != null) {
            try {
                startActivityForResult(pickIntent, 101);
            } catch (ActivityNotFoundException e) {
                Log.e("TAG", "Not Found.");
            }
        }

    }

    private void openCamera() {
        File photo = null;
        try {
          /*  if(cameraAndGallery.isShowing()){
                cameraAndGallery.dismiss();
            }*/
            photo = createImageFiles();
            Uri photoURI = FileProvider.getUriForFile(PreSelectedImageActivity.this, getApplicationContext().getPackageName() + ".provider", photo);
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
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == -1 && requestCode == 11) {
            Uri uri = Uri.fromFile(new File(photoData.getUriPath()));
            if (uri != null) {
                Intent intent1 = new Intent(this, CropperActivity.class);
                CommonMethods.getInstance().setGalleryUri(uri);
                intent1.putExtra("DATA", uri.toString());
                intent1.putExtra("PERSON", "CAM");
                intent1.putExtra("faceChoice", 1);
                startActivityForResult(intent1, 406);
            }


           /* if (!CommonMethods.getInstance().isUniversalAppOpen()) {
                // universalAppOpen = false;
                CommonMethods.getInstance().setMoveToforeground(false);

                if (uri!=null){
                    Intent intent1 = new Intent(this, CropperActivity.class);
                    CommonMethods.getInstance().setGalleryUri(uri);
                    intent1.putExtra("DATA", uri.toString());
                    intent1.putExtra("PERSON", "CAM");
                    intent1.putExtra("faceChoice", 1);
                    startActivityForResult(intent1, 406);
                }

            } else {
                galleryAppOpenHandler(uri);
            }*/


        }

        if (requestCode == 101 && resultCode == -1 && data != null) {
            Intent intent = new Intent(this, CropperActivity.class);
            Uri uri = data.getData();
            Log.d("suryaaa1", "1");
            if (uri != null) {
                CommonMethods.getInstance().setGalleryUri(uri);
                intent.putExtra("DATA", uri.toString());
                intent.putExtra("PERSON", "GAL");
                intent.putExtra("faceChoice", 1);
                startActivityForResult(intent, 406);
            }
           /* if (!CommonMethods.getInstance().isUniversalAppOpen()) {
                // universalAppOpen = false;
                CommonMethods.getInstance().setMoveToforeground(false);

                if (uri!=null){
                    CommonMethods.getInstance().setGalleryUri(uri);
                    intent.putExtra("DATA", uri.toString());
                    intent.putExtra("PERSON", "GAL");
                    intent.putExtra("faceChoice", 1);
                    startActivityForResult(intent, 406);
                }


            } else {
                galleryAppOpenHandlernew(uri);
            }*/


        }

        if (resultCode == RESULT_OK && requestCode == 406) {
            if (imageUrl != null) {
                if (imageFilterUrl != null) {
                    Intent intent = new Intent(PreSelectedImageActivity.this, TrythisActivity.class);
                    intent.putExtra("selected_image_url", imageUrl);
                    intent.putExtra("selected_image_url_Filter", imageFilterUrl);
                    startActivity(intent);
                }

            }


        }


    }

    /*private void galleryAppOpenHandler(Uri uri) {
        if (uri!=null){
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (!CommonMethods.getInstance().isUniversalAppOpen()) {
                        //  universalAppOpen=false;
                        CommonMethods.getInstance().setMoveToforeground(false);


                        Intent intent1 = new Intent(PreSelectedImageActivity.this, CropperActivity.class);
                        //Uri uri = Uri.fromFile(new File(photoData.getUriPath()));
                        CommonMethods.getInstance().setGalleryUri(uri);
                        intent1.putExtra("DATA", uri.toString());
                        intent1.putExtra("PERSON", "CAM");
                        intent1.putExtra("faceChoice", 1);
                        startActivityForResult(intent1, 406);


                    }else{
                        galleryAppOpenHandler(uri);
                    }
                }
            }, 500);
        }


    }*/
    /*private void galleryAppOpenHandlernew(Uri uri) {
        if (uri!=null){
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (!CommonMethods.getInstance().isUniversalAppOpen()) {
                        //  universalAppOpen=false;
                        CommonMethods.getInstance().setMoveToforeground(false);


                        Intent intent = new Intent(PreSelectedImageActivity.this, CropperActivity.class);
                        //Uri uri = Uri.fromFile(new File(photoData.getUriPath()));
                        CommonMethods.getInstance().setGalleryUri(uri);
                        intent.putExtra("DATA", uri.toString());
                        intent.putExtra("PERSON", "GAL");
                        intent.putExtra("faceChoice", 1);
                        startActivityForResult(intent, 406);


                    }else{
                        galleryAppOpenHandler(uri);
                    }
                }
            }, 500);
        }


    }*/

    public boolean isFirstTime() {
        SharedPreferences preferences = getSharedPreferences("isFirsttime", Context.MODE_PRIVATE);
        boolean ranBefore = preferences.getBoolean("RanBefore", false);
        if (!ranBefore) {
            // first time
            SharedPreferences.Editor editor = preferences.edit();
            editor.putBoolean("RanBefore", true);
            editor.commit();
        }
        return !ranBefore;
    }

   /* private void loadUnifiedNativeAD() {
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
                                    if (PreSelectedImageActivity.this.nativeAd != null) {
                                        PreSelectedImageActivity.this.nativeAd.destroy();
                                    }
                                    PreSelectedImageActivity.this.nativeAd = nativeAd;
                                    FrameLayout frameLayout = findViewById(R.id.adAtSelect_ai_frames);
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
                                                    if (adAtSelect_ai_frames!=null){
                                                        adAtSelect_ai_frames.setVisibility(View.GONE);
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


    private void homeDialog() {
        LayoutInflater inflater = getLayoutInflater();
        View alertView = inflater.inflate(R.layout.dialog_confirmation_bad_photo, null);

        goBack = new BottomSheetDialog(this);
        goBack.setContentView(alertView);
        goBack.setCancelable(true);
        final ImageView no = goBack.findViewById(R.id.img_crctn_back);
        // final FrameLayout confirmNative = goBack.findViewById(R.id.native_ad_confirmation);

        //commonMethods.loadNativeAd(Result.this, confirmNative);


        no.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                goBack.dismiss();
                if (isGallerySelected) {
                    if (android.os.Build.VERSION.SDK_INT >= 32) {
                        if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_STORAGE_PERMISSION);
                        } else if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                        } else {
                            openGallery();

                        }
                    } else if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_STORAGE_PERMISSION);
                    } else if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                    } else {
                        openGallery();

                    }
                } else {
                    if (android.os.Build.VERSION.SDK_INT >= 32) {
                        if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_STORAGE_PERMISSION);
                        } else if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                        } else {
                            openCamera();

                        }
                    } else if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_STORAGE_PERMISSION);
                    } else if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                    } else {
                        openCamera();

                    }

                }
            }
        });

        goBack.show();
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
        if (requestCode == REQUEST_STORAGE_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                //openCamera();
                Bundle bundle = new Bundle();
                bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "storage_permissions_done");
                if (mFirebaseAnalytics != null) {
                    mFirebaseAnalytics.logEvent("storage_permissions_done", bundle);
                }

                if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(this,
                            new String[]{Manifest.permission.CAMERA},
                            REQUEST_CAMERA_PERMISSION);
                }
            } else {
                Bundle bundle = new Bundle();
                bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "storage_permissions_cancel");
                if (mFirebaseAnalytics != null) {
                    mFirebaseAnalytics.logEvent("storage_permissions_cancel", bundle);
                }
                showStoragePermisionDialog();

            }
        }
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                //openGallery();
                if (isGallerySelected) {
                    openGallery();
                } else {
                    openCamera();
                }


                Bundle bundles = new Bundle();
                bundles.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "camera_permissions_done");
                if (mFirebaseAnalytics != null) {
                    mFirebaseAnalytics.logEvent("camera_permissions_done", bundles);
                }
            } else {
                Bundle bundle = new Bundle();
                bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "camera_permissions_cancel");
                if (mFirebaseAnalytics != null) {
                    mFirebaseAnalytics.logEvent("camera_permissions_cancel", bundle);
                }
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
                            if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                                ActivityCompat.requestPermissions(PreSelectedImageActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_STORAGE_PERMISSION);
                            }
                        } else if (ContextCompat.checkSelfPermission(PreSelectedImageActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                                != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(PreSelectedImageActivity.this,
                                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
                                            Manifest.permission.READ_EXTERNAL_STORAGE},
                                    REQUEST_STORAGE_PERMISSION);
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
        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);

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