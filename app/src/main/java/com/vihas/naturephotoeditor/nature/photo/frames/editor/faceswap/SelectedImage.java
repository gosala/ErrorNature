package com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap;

import static android.content.ContentValues.TAG;
import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import android.Manifest;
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
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.common.InputImage;


import com.vihas.naturephotoeditor.nature.photo.frames.editor.AppHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.InAppGalleryActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.SelectImageActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.PhotoData;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class SelectedImage extends BaseActivity {

    ImageView selectedImage, userImage, back;
    CardView replace;
    public  CardView generate;
    String imageUrl;
    Bitmap userSelectedImage;
    private NativeAd nativeAd;
    Dialog cameraAndGallery;
    private static final int REQUEST_CAMERA_PERMISSION = 1;
    private static final int REQUEST_STORAGE_PERMISSION = 2;
    public PhotoData photoData;

    private Dialog watchRewaradDialog;
    private Dialog loadingADS;
    private RewardedAd mRewardedAd;
    boolean rewardShown;
    private static boolean canRewarded = false;
    private static boolean rewardVideoComplete = false;

    ImageView faceoneImg, faceTwoImg, faceThreeImg, faceFourImg;
    LinearLayout faceOneLay, faceTwoLay, faceThreeLay, faceFourLay;
    int faceSwapFacesCount;
    LinearLayout facesCompleteLayout;
  //  Dialog saving_image;
    Dialog unlicensedCopyDialog;
    int numFaces=0;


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
        //getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
        setContentView(R.layout.activity_selected_image);
//        hideSystemUI();


        /*if (CloudDatabase.getFirebase()!=null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(SelectedImage.this, "crop", CloudDatabase.getFirebase().getAdNative());
            }
        }*/

        cameraAndGallery = new Dialog(this);
        photoData = new PhotoData(this);

        selectedImage = findViewById(R.id.selectedImage);
        userImage = findViewById(R.id.userImage);
        generate = findViewById(R.id.generate);
        replace = findViewById(R.id.replaceImage);
        back = findViewById(R.id.backSi);

        faceSwapFacesCount = getIntent().getIntExtra("facesSwapCount", 0);
        Log.d("faceSwapFacesCount", "onCreate:      "+faceSwapFacesCount);
        faceoneImg = findViewById(R.id.face_one_img);
        faceTwoImg = findViewById(R.id.face_two_img);
        faceThreeImg = findViewById(R.id.face_three_img);
        faceFourImg = findViewById(R.id.face_four_img);

        faceOneLay = findViewById(R.id.faceOne_img_lay);
        faceTwoLay = findViewById(R.id.facetwo_imag_lay);
        faceThreeLay = findViewById(R.id.faceThree_img_lay);
        faceFourLay = findViewById(R.id.faceFour_img_lay);

        facesCompleteLayout = findViewById(R.id.faces_complete_layout);

        checkFaceSwapFaceCount(faceSwapFacesCount);


        // AppHelper.displayFBAD(SelectedImage.this);



        if (CloudDatabase.getFirebase().getShowNativeAd() != null) {
            if (CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
              //  loadUnifiedNativeAD();
            }
        }

        // Access the imageUrl from NextActivity
        if ( CommonMethods.getInstance().getImageUrl() != null) {
            imageUrl =  CommonMethods.getInstance().getImageUrl();
           /* Glide.with(this)
                    .load(imageUrl)
                    .into(selectedImage);*/
           /* Picasso
                    .get()
                    .load(imageUrl)
                    .resize(720, 0)
                    .onlyScaleDown()
                    .into(selectedImage);*/
        }



        if (CommonMethods.getInstance().getSelectedBitmapface() != null) {
          //  userImage.setImageBitmap(CommonMethods.getInstance().getSelectedBitmapface());
            userSelectedImage = CommonMethods.getInstance().getSelectedBitmapface();
           /* Glide.with(this)
                    .load(userSelectedImage)
                    .into(userImage);*/
        }

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        replace.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Toast.makeText(SelectedImage.this, "Clicked on Replace", Toast.LENGTH_SHORT).show();

                openCameraAndGalleryDialog();
            }
        });

        generate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                rewardAdDialog();
               // savingImage();
                if (checkIsItInstallFromValidSource()){
                    generate.setClickable(false);
                    facesCompleteLayout.setDrawingCacheEnabled(true);
                    facesCompleteLayout.buildDrawingCache();

                    Bitmap bitmap = Bitmap.createBitmap(facesCompleteLayout.getDrawingCache());
                    facesCompleteLayout.setDrawingCacheEnabled(false);



                    if (bitmap != null) {
                        Log.d("Aapthi tech drawingCache success ", "drawingCache success");
                        CommonMethods.getInstance().setSelectedBitmapface(bitmap);
                        // removeBackground( bitmap);
                        String destinationPath = bitmapToUri(bitmap);
                        if (destinationPath != null) {
                            CommonMethods.getInstance().setUserImageFinalPath(destinationPath);
                            if (CloudDatabase.getFirebase().isEnableFaceSwapWithEnhancer()){
                                callProcessing();
                            }
                            else {
                                // watchAdtoremowatrmark();
                                callProcessing();
                            }
                            Log.d("Aapthi tech ", "destinationPath: success" + destinationPath);
                        } else {
                            generate.setClickable(true);
                            Log.d("Aapthi tech ", "destinationPath: " + destinationPath);
                        }

                    } else {
                        generate.setClickable(true);
                        Log.d("Aapthi tech bitmap Fialed ", "drawingCache Failed");
                    }
                }
                else {
                  /*  Intent intent=new Intent(SelectedImage.this,ResultActivity.class);
                    intent.putExtra("isNotLicenced","true");
                    startActivity(intent);*/
                    generate.setClickable(false);
                    facesCompleteLayout.setDrawingCacheEnabled(true);
                    facesCompleteLayout.buildDrawingCache();

                    Bitmap bitmap = Bitmap.createBitmap(facesCompleteLayout.getDrawingCache());
                    facesCompleteLayout.setDrawingCacheEnabled(false);



                    if (bitmap != null) {
                        Log.d("Aapthi tech drawingCache success ", "drawingCache success");
                        CommonMethods.getInstance().setSelectedBitmapface(bitmap);
                        // removeBackground( bitmap);
                        String destinationPath = bitmapToUri(bitmap);
                        if (destinationPath != null) {
                            CommonMethods.getInstance().setUserImageFinalPath(destinationPath);
                            if (CloudDatabase.getFirebase().isEnableFaceSwapWithEnhancer()){
                                callProcessing();
                            }
                            else {
                                // watchAdtoremowatrmark();
                                callProcessing();
                            }
                            Log.d("Aapthi tech ", "destinationPath: success" + destinationPath);
                        } else {
                            generate.setClickable(true);
                            Log.d("Aapthi tech ", "destinationPath: " + destinationPath);
                        }

                    } else {
                        generate.setClickable(true);
                        Log.d("Aapthi tech bitmap Fialed ", "drawingCache Failed");
                    }
                }

            }
        });
    }

    private void unlicensedCopyDialog() {
        Log.d("ToonifyMe", "noServerFound() called");

        // Check if the activity is finishing or has finished
        if (isFinishing() || isDestroyed()) {
            Log.d("ToonifyMe", "Activity is finishing or destroyed, returning");
            return;
        }
        if (!isFinishing()) {
            unlicensedCopyDialog = new Dialog(this);
            unlicensedCopyDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            unlicensedCopyDialog.setContentView(R.layout.unlicened_copy_dialog);
            unlicensedCopyDialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            unlicensedCopyDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            unlicensedCopyDialog.getWindow().setGravity(Gravity.CENTER);
            unlicensedCopyDialog.setCancelable(false);

            final TextView restartApp = unlicensedCopyDialog.findViewById(R.id.goPro);

            restartApp.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent ratingIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + getPackageName()));
                    startActivity(ratingIntent);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);

                    if (unlicensedCopyDialog != null && unlicensedCopyDialog.isShowing()) {
                        unlicensedCopyDialog.dismiss();
                    }

                }
            });

            if (!isFinishing() && !isDestroyed()) {
                if (unlicensedCopyDialog != null && !unlicensedCopyDialog.isShowing()) {
                    unlicensedCopyDialog.show();
                }
            }
        }

    }

    private boolean checkIsItInstallFromValidSource() {
        List<String> validInstallers = new ArrayList<>(Arrays.asList("com.android.vending", "com.google.android.feedback"));
        final String installer = getPackageManager().getInstallerPackageName(getPackageName());
        return installer != null && validInstallers.contains(installer);
      //  return true;
    }

    /*private void removeBackground(Bitmap bitmap) {
        if (bitmap != null) {
            try {


                InputImage image = InputImage.fromBitmap(bitmap, 0);
                SubjectSegmenterOptions options = new SubjectSegmenterOptions.Builder()
                        .enableForegroundConfidenceMask()
                        .enableForegroundBitmap()
                        .build();
                SubjectSegmenter segmenter = SubjectSegmentation.getClient(options);
                segmenter.process(image).
                        addOnSuccessListener(new OnSuccessListener<SubjectSegmentationResult>() {
                                                 @Override
                                                 public void onSuccess(SubjectSegmentationResult subjectSegmentationResult) {
                                                     Bitmap foregroundBitmap = subjectSegmentationResult.getForegroundBitmap();
                                                     if (foregroundBitmap != null) {
                                                     *//*faceImage.setVisibility(GONE);
                                                     imageView.setImageBitmap(foregroundBitmap);*//*
                                                         runOnUiThread(new Runnable() {
                                                             @Override
                                                             public void run() {
                                                                 // handleFaceDetectionResult(selectedBitmapFace, numFaces);
                                                                 moveNextActivity(foregroundBitmap);
                                                             }
                                                         });

                                                     } else {
                                                         runOnUiThread(new Runnable() {
                                                             @Override
                                                             public void run() {
                                                                 // handleFaceDetectionResult(selectedBitmapFace, numFaces);
                                                                 moveNextActivity(bitmap);
                                                             }
                                                         });

                                                         // dismissProcessingDialog();
                                                         // Toast.makeText(CropperActivity.this, "foregroundBitmap   Failed ", Toast.LENGTH_LONG).show();
                                                     }
                                                 }
                                             }
                        ).addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {

                                runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        // handleFaceDetectionResult(selectedBitmapFace, numFaces);
                                        moveNextActivity(bitmap);
                                    }
                                });


                                // dismissProcessingDialog();
                                //System.out.println("Exception  +" + e);
                                //Toast.makeText(CropperActivity.this,  "Please try again", Toast.LENGTH_LONG).show();
                            }
                        });
            } catch (SecurityException e) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        // handleFaceDetectionResult(selectedBitmapFace, numFaces);
                        moveNextActivity(bitmap);
                    }
                });
                e.printStackTrace();
            } catch (Exception e) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        // handleFaceDetectionResult(selectedBitmapFace, numFaces);
                        moveNextActivity(bitmap);
                    }
                });
                e.printStackTrace();
            }
        }
    }*/
    private void moveNextActivity(Bitmap bitmap){


        String destinationPath = bitmapToUri(bitmap);
        if (destinationPath != null) {
            CommonMethods.getInstance().setUserImageFinalPath(destinationPath);
            if (CloudDatabase.getFirebase().isEnableFaceSwapWithEnhancer()){
                callProcessing();
            }
            else {
                // watchAdtoremowatrmark();
                callProcessing();
            }
            Log.d("Aapthi tech ", "destinationPath: success" + destinationPath);
        } else {
            Log.d("Aapthi tech ", "destinationPath: " + destinationPath);
        }

    }

    /*public void savingImage() {
        if (!isFinishing()){
            saving_image = new Dialog(SelectedImage.this);
            saving_image.requestWindowFeature(Window.FEATURE_NO_TITLE);
            saving_image.setContentView(R.layout.please_wait_dialog);
            saving_image.setCancelable(false);
            saving_image.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, MATCH_PARENT);
            saving_image.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            saving_image.getWindow().setGravity(Gravity.CENTER);
            saving_image.show();
        }

    }
    public void closeDialog(){
        if (!isFinishing()){
            if (saving_image!=null)
            if (saving_image.isShowing()) {
                saving_image.dismiss();
            }
        }
    }*/



//    public String bitmapToUri(Bitmap bitmap) {
//        // String SAVE_PATH = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() : Environment.getExternalStorageDirectory().toString();
//
//        File imagesDirectory = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "MyAppImages");
//        if (!imagesDirectory.exists()) {
//            imagesDirectory.mkdirs();
//        }
//
//        String imageName = "image_" + System.currentTimeMillis() + ".jpg";
//        File imageFile = new File(imagesDirectory, imageName);
//
//        try (FileOutputStream outputStream = new FileOutputStream(imageFile)) {
//            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream);
//            outputStream.flush();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        Log.d("pathsssss", imageFile.getAbsolutePath());
//
//        return imageFile.getAbsolutePath();
//    }
public String bitmapToUri(Bitmap bitmap) {
    // Always save in MyAppImages (primary)
    String mainPath = saveBitmap(bitmap, "MyAppImages");

    return mainPath; // return the primary path
}

    private String saveBitmap(Bitmap bitmap, String folderName) {
        File imagesDirectory = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), folderName);
        if (!imagesDirectory.exists()) {
            imagesDirectory.mkdirs();
        }

        String imageName = "image_" + System.currentTimeMillis() + ".jpg";
        File imageFile = new File(imagesDirectory, imageName);

        try (FileOutputStream outputStream = new FileOutputStream(imageFile)) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream);
            outputStream.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }

        Log.d("pathsssss", folderName + " → " + imageFile.getAbsolutePath());
        return imageFile.getAbsolutePath();
    }




    private void checkFaceSwapFaceCount(int faceCount) {
        if (faceCount == 1) {
            if (CommonMethods.getInstance() != null) {
                if (CommonMethods.getInstance().getUserImagePathOne() != null) {
                    Glide.with(this).load(CommonMethods.getInstance().getUserImagePathOne()).into(faceoneImg);
                }
            }
            faceOneLay.setVisibility(View.VISIBLE);
            faceTwoLay.setVisibility(View.GONE);
            faceThreeLay.setVisibility(View.GONE);
            faceFourLay.setVisibility(View.GONE);
            faceoneImg.setVisibility(View.VISIBLE);
            faceTwoImg.setVisibility(View.GONE);

        } else if (faceCount == 2) {
            if (CommonMethods.getInstance() != null) {
                if (CommonMethods.getInstance().getUserImagePathOne() != null) {
                    Glide.with(this).load(CommonMethods.getInstance().getUserImagePathOne()).into(faceoneImg);
                }
                if (CommonMethods.getInstance().getUserImagePathTwo() != null) {
                    Glide.with(this).load(CommonMethods.getInstance().getUserImagePathTwo()).into(faceTwoImg);
                }
            }
            faceOneLay.setVisibility(View.VISIBLE);
            faceTwoLay.setVisibility(View.VISIBLE);
            faceThreeLay.setVisibility(View.GONE);
            faceFourLay.setVisibility(View.GONE);
        } else if (faceCount == 3) {
            if (CommonMethods.getInstance() != null) {
                if (CommonMethods.getInstance().getUserImagePathOne() != null) {
                    Glide.with(this).load(CommonMethods.getInstance().getUserImagePathOne()).into(faceoneImg);
                }
                if (CommonMethods.getInstance().getUserImagePathTwo() != null) {
                    Glide.with(this).load(CommonMethods.getInstance().getUserImagePathTwo()).into(faceTwoImg);
                }
                if (CommonMethods.getInstance().getUserImagePathThree() != null) {
                    Glide.with(this).load(CommonMethods.getInstance().getUserImagePathThree()).into(faceThreeImg);
                }
            }
            faceOneLay.setVisibility(View.VISIBLE);
            faceTwoLay.setVisibility(View.VISIBLE);
            faceThreeLay.setVisibility(View.VISIBLE);
            faceFourLay.setVisibility(View.GONE);
        } else if (faceCount == 4) {
            if (CommonMethods.getInstance() != null) {
                if (CommonMethods.getInstance().getUserImagePathOne() != null) {
                    Glide.with(this).load(CommonMethods.getInstance().getUserImagePathOne()).into(faceoneImg);
                }
                if (CommonMethods.getInstance().getUserImagePathTwo() != null) {
                    Glide.with(this).load(CommonMethods.getInstance().getUserImagePathTwo()).into(faceTwoImg);
                }
                if (CommonMethods.getInstance().getUserImagePathThree() != null) {
                    Glide.with(this).load(CommonMethods.getInstance().getUserImagePathThree()).into(faceThreeImg);
                }
                if (CommonMethods.getInstance().getUserImagePathFour() != null) {
                    Glide.with(this).load(CommonMethods.getInstance().getUserImagePathFour()).into(faceThreeImg);
                }
            }
            faceOneLay.setVisibility(View.VISIBLE);
            faceTwoLay.setVisibility(View.VISIBLE);
            faceThreeLay.setVisibility(View.VISIBLE);
            faceFourLay.setVisibility(View.VISIBLE);
        } else {
            if (CommonMethods.getInstance() != null) {
                if (CommonMethods.getInstance().getUserImagePathOne() != null) {
                    Glide.with(this).load(CommonMethods.getInstance().getUserImagePathOne()).into(faceoneImg);
                }

            }
            faceOneLay.setVisibility(View.VISIBLE);
            faceTwoLay.setVisibility(View.GONE);
            faceThreeLay.setVisibility(View.GONE);
            faceFourLay.setVisibility(View.GONE);
            faceoneImg.setVisibility(View.VISIBLE);
            faceTwoImg.setVisibility(View.GONE);
        }
    }



    private void callProcessing(){
       // closeDialog();
        Log.d("checkIsboolean1","ok");
        Intent intent = new Intent(SelectedImage.this, ProcessingActivity.class);
        intent.putExtra("isEnahnce",false);
        intent.putExtra("faceCountValue",faceSwapFacesCount);
        startActivity(intent);
        finish();
    }

    private void callProcessingreward(){
        Log.d("checkIsboolean2","ok");
        Intent intent = new Intent(SelectedImage.this, ProcessingActivity.class);
        intent.putExtra("isEnahnce",true);
        intent.putExtra("faceCountValue",faceSwapFacesCount);
        startActivity(intent);
        finish();
    }

    public void openCameraAndGalleryDialog() {
        /*LayoutInflater inflater = getLayoutInflater();
        View alertView = inflater.inflate(R.layout.dialog_gallery, null);

        cameraAndGallery = new Dialog(this);
        cameraAndGallery.requestWindowFeature(Window.FEATURE_NO_TITLE);
        cameraAndGallery.setContentView(alertView);
        cameraAndGallery.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cameraAndGallery.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        cameraAndGallery.getWindow().setGravity(Gravity.CENTER);
        cameraAndGallery.setCancelable(true);
        final LinearLayout dialog_camera = cameraAndGallery.findViewById(R.id.dialog_camera);
        final LinearLayout dialog_gallery = cameraAndGallery.findViewById(R.id.dialog_gallery);
        final ImageView cancel_dialog = cameraAndGallery.findViewById(R.id.cancel_dialog);
        final FrameLayout native_ad_on_select_image = cameraAndGallery.findViewById(R.id.native_ad_on_select_image);

        if (CloudDatabase.getFirebase().getShowNativeAd() != null) {
            if (CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
               // loadUnifiedNativeAD();
               // loadUnifiedNativeAD(alertView);
            }
        }



      //  commonMethods.loadNativeAd(getApplicationContext(), native_ad_on_select_image);

        dialog_gallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (android.os.Build.VERSION.SDK_INT >= 32) {
                    if (ContextCompat.checkSelfPermission(TrythisActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(TrythisActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_STORAGE_PERMISSION);
                    } else {
                        openGallery();
                        cameraAndGallery.dismiss();
                    }
                } else if (ContextCompat.checkSelfPermission(TrythisActivity.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(TrythisActivity.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_STORAGE_PERMISSION);
                } else {
                    openGallery();
                    cameraAndGallery.dismiss();
                }
            }
        });

        dialog_camera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (ContextCompat.checkSelfPermission(TrythisActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(TrythisActivity.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                } else {
                    openCamera();
                    cameraAndGallery.dismiss();
                }

            }
        });

        cancel_dialog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cameraAndGallery.dismiss();
            }
        });

        cameraAndGallery.show();*/

        if (cameraAndGallery == null || !cameraAndGallery.isShowing()) {


            cameraAndGallery.getWindow().setBackgroundDrawableResource(R.drawable.dialog_rounded_background);
            cameraAndGallery.setCancelable(true);
            cameraAndGallery.setContentView(R.layout.select_image_portraite);
            RelativeLayout galleryImage = cameraAndGallery.findViewById(R.id.select_gallery_port);
            RelativeLayout cameraImage = cameraAndGallery.findViewById(R.id.select_camera_port);
            ImageView closeDialog=cameraAndGallery.findViewById(R.id.img_crctn_back);
            closeDialog.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    cameraAndGallery.dismiss();
                }
            });

            galleryImage.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    if (android.os.Build.VERSION.SDK_INT >= 32) {
                        if (ContextCompat.checkSelfPermission(SelectedImage.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(SelectedImage.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_STORAGE_PERMISSION);
                        } else {
                            openGallery();
                            cameraAndGallery.dismiss();
                        }
                    } else if (ContextCompat.checkSelfPermission(SelectedImage.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(SelectedImage.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_STORAGE_PERMISSION);
                    } else {
                        openGallery();
                        cameraAndGallery.dismiss();
                    }

                }
            });
            cameraImage.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    if (ContextCompat.checkSelfPermission(SelectedImage.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(SelectedImage.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                    } else {
                        openCamera();
                        cameraAndGallery.dismiss();
                    }

                }
            });
            cameraAndGallery.show();


//            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, 17367057, new String[]{"Take from Camera", "Select from Gallery"});
          /*  ArrayAdapter<String> adapter = new ArrayAdapter<>(OccationEdit.this, android.R.layout.simple_list_item_1, new String[]{getString(R.string.take_camera), getString(R.string.select_gallery),});
            AlertDialog.Builder builder = new AlertDialog.Builder(OccationEdit.this);
            builder.setTitle(getString(R.string.select_option));
            builder.setAdapter(adapter, new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int which) {
                    File photo;
                    if (which == 0) {
                        Intent cameraIntent = new Intent("android.media.action.IMAGE_CAPTURE");

                        ContentValues localContentValues = new ContentValues();
                        localContentValues.put(PlusShare.KEY_CONTENT_DEEP_LINK_METADATA_TITLE, getString(R.string.new_picture));
                        localContentValues.put(PlusShare.KEY_CONTENT_DEEP_LINK_METADATA_DESCRIPTION, getString(R.string.from_camera));
                        imageUri = getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, localContentValues);
                        cameraIntent.putExtra("output", imageUri);
                        if (cameraIntent.resolveActivity(getPackageManager()) != null) {
                            startActivityForResult(cameraIntent, CAMERA_REQUEST);
                        }
                    }
                    if (which == 1) {
                        try {
                            Intent pickIntent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                            if (pickIntent.resolveActivity(getPackageManager()) != null) {
                                startActivityForResult(pickIntent, RESULT_LOAD_IMAGE);
                            }
                        } catch (ActivityNotFoundException e) {
                            e.printStackTrace();
                        }

                    }
                }
            });
            dialog = builder.create();
            dialog.show();*/
        }

    }

    private void openCamera() {
        File photo = null;
        try {
            if(cameraAndGallery.isShowing()){
                cameraAndGallery.dismiss();
            }
            photo = createImageFiles();
            Uri photoURI = FileProvider.getUriForFile(SelectedImage.this, getApplicationContext().getPackageName() + ".provider", photo);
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
        Intent pickIntent =new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        pickIntent.setType("image/*");
        pickIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        if (pickIntent.resolveActivity(getPackageManager()) != null) {
            try {
                if(cameraAndGallery.isShowing()){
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
                Toast.makeText(SelectedImage.this, "Camera permission denied", Toast.LENGTH_SHORT).show();
            }
        }

        if (requestCode == REQUEST_STORAGE_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openGallery();
            } else {
                Toast.makeText(SelectedImage.this, "Gallery permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == -1 && requestCode == 11) {
            Intent intent1 = new Intent(this, CropperActivity.class);
            Uri uri = Uri.fromFile(new File(photoData.getUriPath()));
            if (uri!=null){
                CommonMethods.getInstance().setGalleryUri(uri);
                intent1.putExtra("DATA", uri.toString());
                intent1.putExtra("PERSON", "CAM");
                startActivity(intent1);
                finish();
            }


          /*  if (CommonMethods.getInstance().isUniversalAppOpen()) {
                // universalAppOpen = false;
                CommonMethods.getInstance().setUniversalAppOpen(false);
                try {
                    cameraBitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), uri);
                    PickedImage.getDataInstance().setCameraPicKImage(cameraBitmap);
                    intent1.putExtra("DATA", uri.toString());
                    intent1.putExtra("PERSON", "CAM");
                    intent1.putExtra("modelName", modelName);
                    intent1.putExtra("finalFlag", finalFlag+"");

                    startActivity(intent1);
                    finish();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                galleryAppOpenHandler(uri);
            }*/

            /*cameraBitmap = null;
            if (uri != null) {
                try {
                    cameraBitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), uri);
                    if (universalAppOpen) {
                        universalAppOpen = false;
                        if(cameraAndGallery.isShowing()){
                            cameraAndGallery.dismiss();
                        }
                        intent1.putExtra("DATA", uri.toString());
                        intent1.putExtra("PERSON", "CAM");
                        startActivity(intent1);
                    } else {
                        checkAppoenAdabdLoad(uri, "CAM");
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }*/
        }

        if (requestCode == 101 && resultCode == -1 && data != null) {
            Intent intent = new Intent(this, CropperActivity.class);
            Uri uri = data.getData();
            if (uri!=null){
                CommonMethods.getInstance().setGalleryUri(uri);
                intent.putExtra("DATA", uri.toString());
                intent.putExtra("PERSON", "GAL");
                startActivity(intent);
                finish();
            }


           /* if (CommonMethods.getInstance().isUniversalAppOpen()) {
                // universalAppOpen = false;
                CommonMethods.getInstance().setUniversalAppOpen(false);

                intent.putExtra("DATA", uri.toString());
                intent.putExtra("PERSON", "GAL");
                intent.putExtra("modelName", modelName);
                intent.putExtra("finalFlag", finalFlag + "");

                startActivity(intent);
                finish();
            } else {
                galleryAppOpenHandlers(uri);
            }*/


            /*galleryBitmap = null;
            if (uri != null) {
                try {
                    galleryBitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), uri);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (uri != null) {
                if (universalAppOpen) {
                    universalAppOpen = false;
                    if(cameraAndGallery.isShowing()){
                        cameraAndGallery.dismiss();
                    }
                    intent.putExtra("DATA", uri.toString());
                    intent.putExtra("PERSON", "GAL");
                    startActivity(intent);
                } else {
                    checkAppoenAdabdLoad(uri, "GAL");
                }
            }*/
        }

      /*  if (requestCode==112){
            if (resultCode == Activity.RESULT_OK) {
               openCameraAndGalleryDialog();


            }
            if (resultCode == Activity.RESULT_CANCELED) {
                // Write your code if there's no result
            }
        }*/

    }

    /*private void loadUnifiedNativeAD() {
        //   String adUnitId = adUnitIds[currentAdIndex];
//        AdLoader.Builder builder = new AdLoader.Builder(this, "ca-app-pub-3940256099942544/2247696110");
        if (CloudDatabase.getFirebase()!=null) {
            if (CloudDatabase.getFirebase().getAdNative() != null) {
                if (!CloudDatabase.getFirebase().getAdNative().equals("")) {
                    AdLoader.Builder builder = new AdLoader.Builder(this,CloudDatabase.getFirebase().getAdNative());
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
                                    if (SelectedImage.this.nativeAd != null) {
                                        SelectedImage.this.nativeAd.destroy();
                                    }
                                    SelectedImage.this.nativeAd = nativeAd;
                                    FrameLayout frameLayout = findViewById(R.id.native_ad_selected_image);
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

   /* private void watchAdtoremowatrmark() {
        // logSaveActivityLogEvents("save_screen_remove_watermark_clicked");
        watchRewaradDialog = new Dialog(this);
        watchRewaradDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        watchRewaradDialog.setContentView(R.layout.ask_to_watch_ad_watermark_enhancer);
        watchRewaradDialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        watchRewaradDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        watchRewaradDialog.getWindow().setGravity(Gravity.CENTER);
        watchRewaradDialog.setCancelable(true);

        watchRewaradDialog.show();

        ImageView cancel_dialog = watchRewaradDialog.findViewById(R.id.cancel_dialog);
       // TextView removeADPermanantly = watchRewaradDialog.findViewById(R.id.removeADPermanantly);
        CardView watchAdandremove = watchRewaradDialog.findViewById(R.id.watchAdandremove);
        CardView withoutEnhance=watchRewaradDialog.findViewById(R.id.without_enhance);
        ImageView rewardIcons=watchRewaradDialog.findViewById(R.id.reward_iconss);

        if (CloudDatabase.getFirebase().getRewardAtenhancer() != null) {
            if (CloudDatabase.getFirebase().getRewardAtenhancer().equals("true")) {
                // watchAdtoremowatrmark();
               // removeWaterMark();
            }
            else {
                //callProcessingreward();
                rewardIcons.setVisibility(View.GONE);
            }
        }
        else {
            rewardIcons.setVisibility(View.GONE);
        }


        cancel_dialog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                watchRewaradDialog.dismiss();
            }
        });


        *//*removeADPermanantly.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                watchRewaradDialog.dismiss();

            }
        });*//*
        withoutEnhance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                watchRewaradDialog.dismiss();
                Bundle bundle = new Bundle();
                bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "standard_download_clicked");
                bundle.putString("Activity", "SelectedImage");
                if (mFirebaseAnalytics != null){
                    mFirebaseAnalytics.logEvent("standard_download", bundle);
                }

                callProcessing();
            }
        });

        watchAdandremove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // fileValue = 1;
                Bundle bundle = new Bundle();
                bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "download_hd_clicked");
                bundle.putString("Activity", "SelectedImage");
                if (mFirebaseAnalytics != null){
                    mFirebaseAnalytics.logEvent("download_hd", bundle);
                }

                if (rewardShown){
                    callProcessingreward();
                }
                else {
                    if (CloudDatabase.getFirebase().getRewardAtenhancer() != null) {
                        if (CloudDatabase.getFirebase().getRewardAtenhancer().equals("true")) {
                           // watchAdtoremowatrmark();
                            removeWaterMark();
                        }
                        else {
                            callProcessingreward();
                        }
                    }
                    else {
                        callProcessingreward();
                    }

                }
                watchRewaradDialog.dismiss();

            }
        });


    }

    private void removeWaterMark() {
        //  logSaveActivityLogEvents("save_screen_remove_watermark_clicked_done");
        if (CloudDatabase.getFirebase()!=null) {
            if (CloudDatabase.getFirebase().getAdReward() != null) {
                if (!CloudDatabase.getFirebase().getAdReward().equals("")) {
                    if (CloudDatabase.getFirebase().getRewardAtenhancer() != null) {
                        if (CloudDatabase.getFirebase().getRewardAtenhancer().equals("true")) {
                            loadingAdDialog();
                            //loadingADS.show();
                            AdRequest adRequest = new AdRequest.Builder().build();
                            RewardedAd.load(SelectedImage.this, CloudDatabase.getFirebase().getAdReward(), adRequest, new RewardedAdLoadCallback() {
                                @Override
                                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                                    // Handle the error.
                                    Log.d(TAG, loadAdError.toString());
                                    mRewardedAd = null;
                                    if (loadingADS!=null){
                                        if (loadingADS.isShowing()){
                                            loadingADS.dismiss();
                                        }
                                    }

                       *//* saveImageWithoutWaterMarkInLocal();
                        deleteImageByName(LASTSAVEIMAGE);
                        if (beforeAfterFinalBitmaps!=null){
                            savedImage.setImageBitmap(beforeAfterFinalBitmaps);
                        }*//*
                       *//* if (savedBitmap!=null){
                            isEnhancerWorking=true;
                            new ResultActivity.ApplyfilterToImageAsyncTask().execute();
                        }*//*
                                    callProcessingreward();

                                    //regenerate.setVisibility(View.GONE);
                                }
                                @Override
                                public void onAdLoaded(@NonNull RewardedAd rewardedAd) {

                                    mRewardedAd = rewardedAd;
                                    Log.d(TAG, "Ad was loaded.");
                                    if (mRewardedAd != null) {

                                        mRewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                                            @Override
                                            public void onAdClicked() {
                                                // Called when a click is recorded for an ad.
                                                Log.d(TAG, "Ad was clicked.");
                                            }

                                            @Override
                                            public void onAdDismissedFullScreenContent() {
                                                // Called when ad is dismissed.
                                                // Set the ad reference to null so you don't show the ad a second time.
                                                // logSaveActivityLogEvents("save_screen_reward_ad_shown");
                                                Log.d(TAG, "Ad dismissed fullscreen content.");
                                                if (rewardVideoComplete && canRewarded) {
                                                } else {
                                                    rewardVideoComplete = false;
                                                    canRewarded = false;
                                                }
                                                mRewardedAd = null;
                                                rewardShown = true;

                                                if (loadingADS!=null){
                                                    if (loadingADS.isShowing()){
                                                        loadingADS.dismiss();
                                                    }
                                                }

                                    *//*if (savedBitmap!=null){
                                        isEnhancerWorking=true;
                                        new ResultActivity.ApplyfilterToImageAsyncTask().execute();
                                    }*//*
                                                callProcessingreward();
                                            }

                                            @Override
                                            public void onAdFailedToShowFullScreenContent(AdError adError) {
                                                // Called when ad fails to show.
                                                // logSaveActivityLogEvents("save_screen_reward_ad_failed");
                                                Log.e(TAG, "Ad failed to show fullscreen content.");
                                                mRewardedAd = null;
                                                loadingADS.dismiss();

                                                if (loadingADS!=null){
                                                    if (loadingADS.isShowing()){
                                                        loadingADS.dismiss();
                                                    }
                                                }

                                   *//* if (savedBitmap!=null){
                                        isEnhancerWorking=true;
                                        new ResultActivity.ApplyfilterToImageAsyncTask().execute();
                                    }*//*
                                                callProcessingreward();
                                            }

                                            @Override
                                            public void onAdImpression() {
                                                // Called when an impression is recorded for an ad.
                                                Log.d(TAG, "Ad recorded an impression.");
                                            }

                                            @Override
                                            public void onAdShowedFullScreenContent() {
                                                // Called when ad is shown.
                                                Log.d(TAG, "Ad showed fullscreen content.");
                                            }
                                        });

                                        if (mRewardedAd != null) {
                                            Activity activityContext = SelectedImage.this;
                                            mRewardedAd.show(activityContext, new OnUserEarnedRewardListener() {
                                                @Override
                                                public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
                                                    Log.d(TAG, "The user earned the reward.");
                                                    canRewarded = true;
                                                    rewardVideoComplete = true;
                                                }
                                            });
                                        } else {
                                            Log.d(TAG, "The rewarded ad wasn't ready yet.");
                                            // loadingADS.dismiss();
                                            if (loadingADS!=null){
                                                if (loadingADS.isShowing()){
                                                    loadingADS.dismiss();
                                                }
                                            }

                                        }

                                    } else {
                                        if (loadingADS!=null){
                                            if (loadingADS.isShowing()){
                                                loadingADS.dismiss();
                                            }
                                        }

                           *//* if (savedBitmap!=null){
                                isEnhancerWorking=true;
                                new ResultActivity.ApplyfilterToImageAsyncTask().execute();
                            }*//*
                                        callProcessingreward();
                                    }


                                }
                            });
                        } else {


                            if (loadingADS!=null){
                                if (loadingADS.isShowing()){
                                    loadingADS.dismiss();
                                }
                            }

               *//* if (savedBitmap!=null){
                    isEnhancerWorking=true;
                    new ResultActivity.ApplyfilterToImageAsyncTask().execute();
                }*//*
                            callProcessingreward();

                        }

                    } else {

                        if (loadingADS!=null){
                            if (loadingADS.isShowing()){
                                loadingADS.dismiss();
                            }
                        }

           *//* if (savedBitmap!=null){
                isEnhancerWorking=true;
                new ResultActivity.ApplyfilterToImageAsyncTask().execute();
            }*//*
                        callProcessingreward();
                    }
                }
            }
        }

    }*/
    public void loadingAdDialog() {
        if(!isFinishing()){
            loadingADS = new Dialog(SelectedImage.this);
            loadingADS.requestWindowFeature(Window.FEATURE_NO_TITLE);
            loadingADS.setContentView(R.layout.loadingad_dialog);
            loadingADS.setCancelable(true);
            loadingADS.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, MATCH_PARENT);
            loadingADS.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            loadingADS.getWindow().setGravity(Gravity.CENTER);
            loadingADS.show();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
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