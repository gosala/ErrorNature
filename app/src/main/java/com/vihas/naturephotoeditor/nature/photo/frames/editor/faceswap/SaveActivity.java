package com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap;

import static android.widget.Toast.LENGTH_SHORT;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.nameOfcategories;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import com.bumptech.glide.Glide;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.AppHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.CustomNative;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

public class SaveActivity extends BaseActivity {

    ImageView imageSaved, back, facebook, telegram, share, instagram, whatsapp;
    // FrameLayout frameLayout;
    String imagePath;
    String img;
    ImageView previewImage;
    String faceswapSJson = "";
    boolean isRewadshow;
    Dialog ratingDialog;
    FrameLayout nativeAdSave;
    private NativeAd nativeAd;
    private ActivityResultLauncher<Intent> shareLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
        setContentView(R.layout.activity_save);
        AnalyticsLogger.logEvent(SaveActivity.this, "screen_view_save", null);

       /* WaterfallList.clear();
        BeachList.clear();
        BikeList.clear();
        GardenList.clear();
        MountainList.clear();
        VillageList.clear();
        godList.clear();*/
        shareLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    // Called when chooser is closed (shared or cancelled)
                    if (CommonMethods.getInstance()!=null){
                        CommonMethods.getInstance().setSkipAppOpenOnce(false);
                    }
                }
        );

        nameOfcategories.clear();

        imageSaved = findViewById(R.id.imageSaved);
        back = findViewById(R.id.backSave);
        facebook = findViewById(R.id.facebook);
        telegram = findViewById(R.id.telegram);
        share = findViewById(R.id.shareSave);
        instagram = findViewById(R.id.instagram);
        whatsapp = findViewById(R.id.whatsapp);
        previewImage = findViewById(R.id.preview_image);
        nativeAdSave = findViewById(R.id.nativeAdSave);
        // frameLayout = findViewById(R.id.native_ad_save);
        AnalyticsLogger.logEvent(SaveActivity.this, "SaveActivity", null);


        if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().isNativeSave()) {
//            CustomNative.loadNativeAd(this, nativeAdSave);
            if(NativeAdManager.getInstance()!=null) {
                NativeAdManager.getInstance().showNativeAd("save", SaveActivity.this, nativeAdSave);
            }
        } else {
            nativeAdSave.setVisibility(View.GONE);
        }

        if (getIntent().hasExtra("isRewadshow")) {
            isRewadshow = getIntent().getBooleanExtra("isRewadshow", false);
        }

        if (!getIntent().hasExtra("fromGallery")) {
            askRating();
        }



        /*if (!isRewadshow){
            if (CloudDatabase.getFirebase().getInterstitialAfterSaveExp() != null) {
                if (CloudDatabase.getFirebase().getInterstitialAfterSaveExp().equals("true")) {
                    AppHelper.displaAMInterstitial(SaveActivity.this);
                }
            }
        }*/


        img = getIntent().getStringExtra("SAVED_IMG");
        if (img != null) {
            Glide.with(this).load(img)
                    .into(imageSaved);
        }
        File mediaStorageDir = null;
        if (img != null) {
            mediaStorageDir = new File(img);
        }

        if (mediaStorageDir != null) {

            /*Glide.with(this).load(img)
                    .into(imageSaved);*/
            /*Picasso
                    .get()
                    .load(mediaStorageDir)
                    .resize(720, 0)
                    .onlyScaleDown()
                    .into(imageSaved);*/


            Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDir.getAbsolutePath());
            if (myBitmap != null) {
                // imageSaved.setImageBitmap(myBitmap);
            }

        }

        /*if(CommonMethods.getInstance()!=null){
            if(CommonMethods.getInstance().getResultBitmap()!=null){
                imageSaved.setImageBitmap(CommonMethods.getInstance().getResultBitmap());
            }
        }*/

        if (CloudDatabase.getFirebase().getShowNativeAd() != null) {
            if (CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
                // loadUnifiedNativeAD();
            }
        }

        previewImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("previewImage", getScreenName());
                Intent intent = new Intent(SaveActivity.this, Home.class);
                intent.putExtra("fromSave", "true");
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                AnalyticsLogger.logEvent(SaveActivity.this, "navigation_home_from_save", null);
                finish();
            }
        });


        imageSaved.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("imageSaved", getScreenName());
                showFullScreenImage();
            }
        });


        initializeStrings();
/*        if (CloudDatabase.getFirebase().isEnableFaceSwap()){
            if (CommonMethods.getInstance()!=null) {
                if (CommonMethods.getInstance().getCommonFaceSwapJson() != null) {
                    if (!CommonMethods.getInstance().getCommonFaceSwapJson().equals("")){
                        initializeStrings();

                        //addBlendList(faceswapSJson);

                        if (nameOfcategories!=null){
                            if (nameOfcategories.size()>0){
                                FaceSwapFragment faceSwapFragment= new FaceSwapFragment();
                                Bundle args = new Bundle();
                                args.putString("fromFeat", getIntent().getStringExtra("FROM_FEATURE"));
                                if(getIntent().hasExtra("MoveTo")){
                                    args.putString("MoveTo", getIntent().getStringExtra("MoveTo"));
                                }else{
                                    args.putString("MoveTo", "");
                                }
                                faceSwapFragment.setArguments(args);
//                                loadFragment(faceSwapFragment);
                            }
                        }
                        else {
//                            closeFrameLayout();
                        }
                    }
                    else {

                    }

                }
                else {
//                    closeFrameLayout();
                }
            }
            else {
//                closeFrameLayout();
            }

        }
        else {
//            closeFrameLayout();
           // faceSwapFeature.setVisibility(View.GONE);
        }*/


        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("back", getScreenName());
                finish();
            }
        });
        /*homeBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });*/

        facebook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Toast.makeText(SaveActivity.this, "Clicked on FaceBook", Toast.LENGTH_SHORT).show();
                AnalyticsHelper.trackClick("facebook", getScreenName());

                if (img != null) {
                    Uri imgUri = FileProvider.getUriForFile(SaveActivity.this, getApplicationContext().getPackageName() + ".provider", new File(img));
                    Intent shareIntent = new Intent(Intent.ACTION_SEND);
                    shareIntent.setType("image/images");
                    String shareMessageForWhatsapp = "I'm using " + getResources().getString(R.string.app_name) + " Install from playstore :- ";
                    shareMessageForWhatsapp = shareMessageForWhatsapp + " : https://play.google.com/store/apps/details?id=" + getApplicationContext().getPackageName();
                    shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessageForWhatsapp);
                    shareIntent.putExtra(Intent.EXTRA_STREAM, imgUri);
                    shareIntent.setPackage("com.facebook.katana"); // set the package name of Facebook app

                    try {
                        if (shareLauncher!=null){
                            if (CommonMethods.getInstance() != null) {
                                CommonMethods.getInstance().setSkipAppOpenOnce(true); // reset after skipping
                            }
                            //startActivity(shareIntent);
                            shareLauncher.launch(Intent.createChooser(shareIntent, "Share via"));
                        }

                    } catch (android.content.ActivityNotFoundException ex) {
                        Toast.makeText(SaveActivity.this, "Facebook have not been installed", LENGTH_SHORT).show();
                    }
                }

            }
        });

        telegram.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //  Toast.makeText(SaveActivity.this, "Clicked on Telegram", Toast.LENGTH_SHORT).show();
                AnalyticsHelper.trackClick("telegram", getScreenName());

                if (img != null) {
                    Uri imgUri = FileProvider.getUriForFile(SaveActivity.this, getApplicationContext().getPackageName() + ".provider", new File(img));
                    Intent shareIntent = new Intent(Intent.ACTION_SEND);
                    shareIntent.setType("image/images");
                    String shareMessageForWhatsapp = "I'm using " + getResources().getString(R.string.app_name) + " Install from playstore :- ";
                    shareMessageForWhatsapp = shareMessageForWhatsapp + " : https://play.google.com/store/apps/details?id=" + getApplicationContext().getPackageName();
                    shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessageForWhatsapp);
                    shareIntent.putExtra(Intent.EXTRA_STREAM, imgUri);
                    shareIntent.setPackage("org.telegram.messenger");
                    try {
                        if (shareLauncher!=null){
                            if (CommonMethods.getInstance() != null) {
                                CommonMethods.getInstance().setSkipAppOpenOnce(true); // reset after skipping
                            }
                            //startActivity(shareIntent);
                            shareLauncher.launch(Intent.createChooser(shareIntent, "Share via"));
                        }
                    } catch (ActivityNotFoundException e) {
                        Toast.makeText(SaveActivity.this, "Instagram is not installed", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        share.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Toast.makeText(SaveActivity.this, "Clicked on Share", Toast.LENGTH_SHORT).show();
                AnalyticsHelper.trackClick("share", getScreenName());

                if (img != null) {
                    Uri imgUri = FileProvider.getUriForFile(SaveActivity.this, getApplicationContext().getPackageName() + ".provider", new File(img));
                    Intent sharingIntent = new Intent(Intent.ACTION_SEND);
                    sharingIntent.setType("text/plain");
                    sharingIntent.putExtra(Intent.EXTRA_TEXT, getResources().getString(R.string.app_name));
                    String shareMessage = "I'm using " + getResources().getString(R.string.app_name) + " Install from playstore :- ";
                    shareMessage = shareMessage + " : https://play.google.com/store/apps/details?id=" + getApplicationContext().getPackageName();
                    sharingIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
                    sharingIntent.putExtra(Intent.EXTRA_STREAM, imgUri);
                    sharingIntent.setType("image/images");
                    sharingIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    try {
                        if (shareLauncher!=null){
                            if (CommonMethods.getInstance() != null) {
                                CommonMethods.getInstance().setSkipAppOpenOnce(true); // reset after skipping
                            }
                            //startActivity(shareIntent);
                            shareLauncher.launch(Intent.createChooser(sharingIntent, "Share via"));
                        }
                    } catch (android.content.ActivityNotFoundException ex) {
                        Toast.makeText(SaveActivity.this, "Not Supported", LENGTH_SHORT).show();
                    }
                }
            }
        });

        instagram.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Toast.makeText(SaveActivity.this, "Clicked on Instagram", Toast.LENGTH_SHORT).show();
                AnalyticsHelper.trackClick("instagram", getScreenName());
                if (img != null) {
                    Uri imgUri = FileProvider.getUriForFile(SaveActivity.this, getApplicationContext().getPackageName() + ".provider", new File(img));
                    Intent shareIntent = new Intent(Intent.ACTION_SEND);
                    shareIntent.setType("image/images");
                    String shareMessageForWhatsapp = "I'm using " + getResources().getString(R.string.app_name) + " Install from playstore :- ";
                    shareMessageForWhatsapp = shareMessageForWhatsapp + " : https://play.google.com/store/apps/details?id=" + getApplicationContext().getPackageName();
                    shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessageForWhatsapp);
                    shareIntent.putExtra(Intent.EXTRA_STREAM, imgUri);
                    shareIntent.setPackage("com.instagram.android");
                    try {
                        if (shareLauncher!=null){
                            if (CommonMethods.getInstance() != null) {
                                CommonMethods.getInstance().setSkipAppOpenOnce(true); // reset after skipping
                            }
                            //startActivity(shareIntent);
                            shareLauncher.launch(Intent.createChooser(shareIntent, "Share via"));
                        }
                    } catch (ActivityNotFoundException e) {
                        Toast.makeText(SaveActivity.this, "Instagram is not installed", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        whatsapp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("whatsapp", getScreenName());
                // Toast.makeText(SaveActivity.this, "Clicked on WhatsApp", Toast.LENGTH_SHORT).show();
                if (img != null) {
                    Uri imgUri = FileProvider.getUriForFile(SaveActivity.this, getApplicationContext().getPackageName() + ".provider", new File(img));
                    Intent whatsappIntent = new Intent(Intent.ACTION_SEND);
                    whatsappIntent.setType("text/plain");
                    whatsappIntent.setPackage("com.whatsapp");
                    String shareMessageForWhatsapp = "I am using " + getResources().getString(R.string.app_name) + " Install from playstore :- ";
                    shareMessageForWhatsapp = shareMessageForWhatsapp + " : https://play.google.com/store/apps/details?id=" + getApplicationContext().getPackageName();
                    whatsappIntent.putExtra(Intent.EXTRA_TEXT, shareMessageForWhatsapp);
                    whatsappIntent.putExtra(Intent.EXTRA_STREAM, imgUri);
                    whatsappIntent.setType("image/images");
                    whatsappIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

                    try {
                        if (shareLauncher!=null){
                            if (CommonMethods.getInstance() != null) {
                                CommonMethods.getInstance().setSkipAppOpenOnce(true); // reset after skipping
                            }
                            //startActivity(shareIntent);
                            shareLauncher.launch(Intent.createChooser(whatsappIntent, "Share via"));
                        }
                    } catch (android.content.ActivityNotFoundException ex) {
                        Toast.makeText(SaveActivity.this, "Whatsapp have not been installed", LENGTH_SHORT).show();
                    }

                }
            }
        });
    }
    /*private void closeFrameLayout(){
        FrameLayout frameLayout=findViewById(R.id.frameLayout);
        frameLayout.setVisibility(View.GONE);

    }*/

    /*private void initializeStrings() {
        String sampleT = getString(R.string.trending);
        String sampleM = getString(R.string.mountain);
        String sampleCa = getString(R.string.cake);
        String sampleBi = getString(R.string.bike);
        String sampleCu = getString(R.string.cup);
        String sampleV = getString(R.string.village);
        String sampleBe = getString(R.string.beach);
        String sampleH = getString(R.string.hoarding);
        String sampleWa = getString(R.string.waterfall);
        String sampleWi = getString(R.string.wild);
        String sampleR = getString(R.string.romantic);
        String sampleG = getString(R.string.garden);

        String mDynCount="20";
        String biDynCount="20";
        String vDynCount="20";
        String beDynCount="20";
        String waDynCount="20";
        String gDynCount="20";

        if (CloudDatabase.getFirebase().getMountainFaceCount() != null) {
            if (!CloudDatabase.getFirebase().getMountainFaceCount().equals("")) {
                mDynCount = CloudDatabase.getFirebase().getMountainFaceCount();
            }
        }
        if (CloudDatabase.getFirebase().getBikeFaceCount() != null) {
            if (!CloudDatabase.getFirebase().getBikeFaceCount().equals("")) {
                biDynCount = CloudDatabase.getFirebase().getBikeFaceCount();
            }
        }
        if (CloudDatabase.getFirebase().getVillageFaceCount() != null) {
            if (!CloudDatabase.getFirebase().getVillageFaceCount().equals("")) {
                vDynCount = CloudDatabase.getFirebase().getVillageFaceCount();
            }
        }  if (CloudDatabase.getFirebase().getBeachFaceCount() != null) {
            if (!CloudDatabase.getFirebase().getBeachFaceCount().equals("")) {
                beDynCount = CloudDatabase.getFirebase().getBeachFaceCount();
            }
        }
        if (CloudDatabase.getFirebase().getWaterfallFaceCount() != null) {
            if (!CloudDatabase.getFirebase().getWaterfallFaceCount().equals("")) {
                waDynCount = CloudDatabase.getFirebase().getWaterfallFaceCount();
            }
        }
        if (CloudDatabase.getFirebase().getGardenFaceCount() != null) {
            if (!CloudDatabase.getFirebase().getGardenFaceCount().equals("")) {
                gDynCount = CloudDatabase.getFirebase().getGardenFaceCount();
            }
        }


        faceswapSJson = "[\n" +
                "\t{\"catName\" : \"" + sampleM + "\", \"catCount\" : \""+mDynCount+"\", \"catPath\" : \"boy\", \"catOri\" : \"land\", \"fPath\" : \"boys\"},\n" +
                "\t{\"catName\" : \"" + sampleBi + "\", \"catCount\" : \""+biDynCount+"\", \"catPath\" : \"cartoon\", \"catOri\" : \"land\", \"fPath\" : \"cartoon\"},\n" +
                "\t{\"catName\" : \"" + sampleV + "\", \"catCount\" : \""+vDynCount+"\", \"catPath\" : \"comic\", \"catOri\" : \"land\", \"fPath\" : \"comic\"},\n" +
                "\t{\"catName\" : \"" + sampleBe + "\", \"catCount\" : \""+beDynCount+"\", \"catPath\" : \"men\", \"catOri\" : \"land\", \"fPath\" : \"men\"},\n" +
                "\t{\"catName\" : \"" + sampleWa + "\", \"catCount\" : \""+waDynCount+"\", \"catPath\" : \"linkedin\", \"catOri\" : \"portrait\", \"fPath\" : \"linkedin\"},\n" +
                "\t{\"catName\" : \"" + sampleG + "\", \"catCount\" : \""+gDynCount+"\", \"catPath\" : \"linkedin\", \"catOri\" : \"land\", \"fPath\" : \"linkedin\"}\n" +
               *//* "\t{\"catName\" : \"" + sampleBe + "\", \"catCount\" : \""+dynCount+"\", \"catPath\" : \"beach\", \"catOri\" : \"land\", \"fPath\" : \"beachf_\"},\n" +
                "\t{\"catName\" : \"" + sampleH + "\", \"catCount\" : \"14\", \"catPath\" : \"hoarding\", \"catOri\" : \"land\", \"fPath\" : \"hoarding_\"},\n" +
                "\t{\"catName\" : \"" + sampleWa + "\", \"catCount\" : \"14\", \"catPath\" : \"waterfall\", \"catOri\" : \"land\", \"fPath\" : \"waterfall_\"},\n" +
                "\t{\"catName\" : \"" + sampleWi + "\", \"catCount\" : \"14\", \"catPath\" : \"wild\", \"catOri\" : \"land\", \"fPath\" : \"wild_\"},\n" +
                "\t{\"catName\" : \"" + sampleR + "\", \"catCount\" : \"14\", \"catPath\" : \"romantic\", \"catOri\" : \"land\", \"fPath\" : \"love_\"},\n" +
                "\t{\"catName\" : \"" + sampleG + "\", \"catCount\" : \"14\", \"catPath\" : \"garden\", \"catOri\" : \"land\", \"fPath\" : \"garden_\"}\n" +*//*
                "]";

    }*/
    private void initializeStrings() {

        if (CommonMethods.getInstance() != null) {
            if (CommonMethods.getInstance().getCommonFaceSwapJson() != null) {
                if (!CommonMethods.getInstance().getCommonFaceSwapJson().equals("")) {
                    String jsonString = CommonMethods.getInstance().getCommonFaceSwapJson();

                    ArrayList<String> categoryNames = getCatList(jsonString);
                    nameOfcategories.addAll(categoryNames);


                }
            } else {

            }
        }


    }

    /*private void initializeStrings() {

        if (CloudDatabase.getFirebase().getFaceSwapCategoriesJson()!=null){
            if (!CloudDatabase.getFirebase().getFaceSwapCategoriesJson().equals("")){
                String  jsonString  = CloudDatabase.getFirebase().getFaceSwapCategoriesJson();

                ArrayList<String> categoryNames = getCategoryNames(jsonString);

                MountainList.addAll(getImageUrlsByCategory(jsonString,categoryNames.get(3)));
                BikeList.addAll(getImageUrlsByCategory(jsonString,categoryNames.get(1)));
                VillageList.addAll(getImageUrlsByCategory(jsonString,categoryNames.get(4)));
                BeachList.addAll(getImageUrlsByCategory(jsonString,categoryNames.get(0)));
                WaterfallList.addAll(getImageUrlsByCategory(jsonString,categoryNames.get(5)));
                GardenList.addAll(getImageUrlsByCategory(jsonString,categoryNames.get(2)));
                godList.addAll(getImageUrlsByCategory(jsonString,categoryNames.get(6)));




                String sampleT = getString(R.string.trending);
                String sampleM = getString(R.string.mountain);
                String sampleCa = getString(R.string.cake);
                String sampleBi = getString(R.string.bike);
                String sampleCu = getString(R.string.cup);
                String sampleV = getString(R.string.village);
                String sampleBe = getString(R.string.beach);
                String sampleH = getString(R.string.hoarding);
                String sampleWa = getString(R.string.waterfall);
                String sampleWi = getString(R.string.wild);
                String sampleR = getString(R.string.romantic);
                String sampleG = getString(R.string.garden);
                String sampleGod = getString(R.string.multiple_faces);

                // String dynCount = "20";
                String mDynCount= String.valueOf(MountainList.size());
                String biDynCount=String.valueOf(BikeList.size());
                String vDynCount=String.valueOf(VillageList.size());
                String beDynCount=String.valueOf(BeachList.size());
                String waDynCount=String.valueOf(WaterfallList.size());
                String gDynCount=String.valueOf(GardenList.size());
                String multiDynCount=String.valueOf(godList.size());
               *//* if (CloudDatabase.getFirebase().getMountainFaceCount() != null) {
                    if (!CloudDatabase.getFirebase().getMountainFaceCount().equals("")) {
                        mDynCount = CloudDatabase.getFirebase().getMountainFaceCount();
                    }
                }
                if (CloudDatabase.getFirebase().getBikeFaceCount() != null) {
                    if (!CloudDatabase.getFirebase().getBikeFaceCount().equals("")) {
                        biDynCount = CloudDatabase.getFirebase().getBikeFaceCount();
                    }
                }
                if (CloudDatabase.getFirebase().getVillageFaceCount() != null) {
                    if (!CloudDatabase.getFirebase().getVillageFaceCount().equals("")) {
                        vDynCount = CloudDatabase.getFirebase().getVillageFaceCount();
                    }
                }  if (CloudDatabase.getFirebase().getBeachFaceCount() != null) {
                    if (!CloudDatabase.getFirebase().getBeachFaceCount().equals("")) {
                        beDynCount = CloudDatabase.getFirebase().getBeachFaceCount();
                    }
                }
                if (CloudDatabase.getFirebase().getWaterfallFaceCount() != null) {
                    if (!CloudDatabase.getFirebase().getWaterfallFaceCount().equals("")) {
                        waDynCount = CloudDatabase.getFirebase().getWaterfallFaceCount();
                    }
                }
                if (CloudDatabase.getFirebase().getGardenFaceCount() != null) {
                    if (!CloudDatabase.getFirebase().getGardenFaceCount().equals("")) {
                        gDynCount = CloudDatabase.getFirebase().getGardenFaceCount();
                    }
                }
*//*
                faceswapSJson = "[\n" +
                        "\t{\"catName\" : \"" + sampleGod + "\", \"catCount\" : \""+multiDynCount+"\", \"catPath\" : \"cartoon\", \"catOri\" : \"land\", \"fPath\" : \"cartoon\"},\n" +
                        "\t{\"catName\" : \"" + sampleWa + "\", \"catCount\" : \""+waDynCount+"\", \"catPath\" : \"linkedin\", \"catOri\" : \"portrait\", \"fPath\" : \"linkedin\"},\n" +
                        "\t{\"catName\" : \"" + sampleBe + "\", \"catCount\" : \""+beDynCount+"\", \"catPath\" : \"men\", \"catOri\" : \"land\", \"fPath\" : \"men\"},\n" +
                        "\t{\"catName\" : \"" + sampleG + "\", \"catCount\" : \""+gDynCount+"\", \"catPath\" : \"linkedin\", \"catOri\" : \"land\", \"fPath\" : \"linkedin\"},\n" +
                        "\t{\"catName\" : \"" + sampleM + "\", \"catCount\" : \""+mDynCount+"\", \"catPath\" : \"boy\", \"catOri\" : \"land\", \"fPath\" : \"boys\"},\n" +
                        "\t{\"catName\" : \"" + sampleV + "\", \"catCount\" : \""+vDynCount+"\", \"catPath\" : \"comic\", \"catOri\" : \"land\", \"fPath\" : \"comic\"},\n" +
                        "\t{\"catName\" : \"" + sampleBi + "\", \"catCount\" : \""+biDynCount+"\", \"catPath\" : \"comic\", \"catOri\" : \"land\", \"fPath\" : \"comic\"}\n" +


               *//* "\t{\"catName\" : \"" + sampleBe + "\", \"catCount\" : \""+dynCount+"\", \"catPath\" : \"beach\", \"catOri\" : \"land\", \"fPath\" : \"beachf_\"},\n" +
                "\t{\"catName\" : \"" + sampleH + "\", \"catCount\" : \"14\", \"catPath\" : \"hoarding\", \"catOri\" : \"land\", \"fPath\" : \"hoarding_\"},\n" +
                "\t{\"catName\" : \"" + sampleWa + "\", \"catCount\" : \"14\", \"catPath\" : \"waterfall\", \"catOri\" : \"land\", \"fPath\" : \"waterfall_\"},\n" +
                "\t{\"catName\" : \"" + sampleWi + "\", \"catCount\" : \"14\", \"catPath\" : \"wild\", \"catOri\" : \"land\", \"fPath\" : \"wild_\"},\n" +
                "\t{\"catName\" : \"" + sampleR + "\", \"catCount\" : \"14\", \"catPath\" : \"romantic\", \"catOri\" : \"land\", \"fPath\" : \"love_\"},\n" +
                "\t{\"catName\" : \"" + sampleG + "\", \"catCount\" : \"14\", \"catPath\" : \"garden\", \"catOri\" : \"land\", \"fPath\" : \"garden_\"}\n" +*//*
                        "]";
            }
        }



    }*/

    private ArrayList<String> getImageUrlsByCategory(String jsonString, String categoryName) {
        ArrayList<String> imageUrls = new ArrayList<>();
        JsonElement jsonElement = JsonParser.parseString(jsonString);
        JsonObject jsonObject = jsonElement.getAsJsonObject();

        if (jsonObject.has(categoryName)) {
            JsonArray categoryArray = jsonObject.getAsJsonArray(categoryName);
            for (JsonElement element : categoryArray) {
                imageUrls.add(element.getAsString());
            }
        }

        return imageUrls;
    }

    private ArrayList<String> getCategoryNames(String jsonString) {
        ArrayList<String> categoryNames = new ArrayList<>();
        JsonElement jsonElement = JsonParser.parseString(jsonString);
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        Set<String> keys = jsonObject.keySet();

        Iterator<String> iterator = keys.iterator();
        while (iterator.hasNext()) {
            categoryNames.add(iterator.next());
        }

        return categoryNames;
    }

   /* private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.frameLayout, fragment);
        transaction.commit();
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
    public void onBackPressed() {
        AnalyticsLogger.logEvent(SaveActivity.this, "navigation_back_save", null);

        finish();
    }

    private void askRating() {
        if (CloudDatabase.getFirebase().getRatingAtHome() != null) {
            if (CloudDatabase.getFirebase().getRatingAtHome().equals("true")) {
                if (!AppHelper.isRatingDone(this)) {
                    if (CommonMethods.getInstance() != null) {
                        int showRating = (int) CloudDatabase.getFirebase().getShowRatingDialogCount();

                        if (showRating != -1) {


                            int maxCountValue = CommonMethods.getInstance().getRatingCount();
                            if (maxCountValue != -1) {
                                if (maxCountValue >= showRating) {
                                    Log.d("maxCountValue1", String.valueOf(maxCountValue));
                                    // startActivity(new Intent(SaveActivity.this, Rating.class));
                                    ratingDialogsave();
                                } else {
                                    maxCountValue++;
                                    CommonMethods.getInstance().setRatingCount(maxCountValue);
                                    Log.d("maxCountValue", String.valueOf(maxCountValue));
                                }
                            }
                        }


                    }

                }
            }
        }
    }

    public void ratingDialogsave() {
        if (!isFinishing()) {
           /* Bundle bundle = new Bundle();
            bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "result_id_null");
            if (mFirebaseAnalytics != null){
                mFirebaseAnalytics.logEvent("result_id_null", bundle);
            }*/
            // ((ProcessingActivity)mcontext).addLoadingText();
            ratingDialog = new Dialog(SaveActivity.this);
            ratingDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            ratingDialog.setContentView(R.layout.rating_dialog);
            ratingDialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            ratingDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            ratingDialog.getWindow().setGravity(Gravity.CENTER);
            ratingDialog.setCanceledOnTouchOutside(false);
            ratingDialog.show();

            final ImageView star_one = ratingDialog.findViewById(R.id.star_one);
            final ImageView star_two = ratingDialog.findViewById(R.id.star_two);
            final ImageView star_three = ratingDialog.findViewById(R.id.star_three);
            final ImageView star_four = ratingDialog.findViewById(R.id.star_four);
            final ImageView star_five = ratingDialog.findViewById(R.id.star_five);
            //submit = findViewById(R.id.submit);


            // cancel.setTag(R.string.cancel);


            star_one.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    // giveFeedback();
                    AnalyticsHelper.trackClick("star_one", getScreenName());

                    star_one.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_two.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_three.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_four.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_five.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    giveFeedback();
                }
            });
            star_two.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    // giveFeedback();
                    AnalyticsHelper.trackClick("star_two", getScreenName());

                    star_one.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_two.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_three.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_four.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_five.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    giveFeedback();
                }
            });
            star_three.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    //giveFeedback();

                    AnalyticsHelper.trackClick("star_three", getScreenName());
                    star_one.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_two.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_three.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_four.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_five.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    giveFeedback();
                }
            });
            star_four.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    // gotoConsole();
                    AnalyticsHelper.trackClick("star_four", getScreenName());

                    star_one.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_two.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_three.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_four.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_five.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    gotoConsole();
                }
            });
            star_five.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    // gotoConsole();
                    AnalyticsHelper.trackClick("star_five", getScreenName());
                    star_one.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_two.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_three.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_four.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_five.setColorFilter(ContextCompat.getColor(SaveActivity.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    gotoConsole();
                }
            });


        }
    }

    private void giveFeedback() {

        /*Intent Email = new Intent(Intent.ACTION_SEND);
        Email.setType("text/email");
        Email.putExtra(Intent.EXTRA_EMAIL, new String[] { getResources().getString(R.string.app_email) });
        Email.putExtra(Intent.EXTRA_SUBJECT, getResources().getString(R.string.app_name) + " Feedback");
        if(Email.resolveActivity(getPackageManager()) != null){
            startActivity(Intent.createChooser(Email, "Send mail to Developer:"));
        }*/
        if (!isFinishing()) {
            if (ratingDialog != null) {
                if (ratingDialog.isShowing()) {
                    ratingDialog.dismiss();
                }
            }
        }


        AppHelper.setRatingDone(SaveActivity.this);
        try {
            if (CommonMethods.getInstance() != null) {
                CommonMethods.getInstance().setSkipAppOpenOnce(true); // reset after skipping
            }
            Intent intent = new Intent(Intent.ACTION_VIEW);
            Uri data = Uri.parse("mailto:" + getResources().getString(R.string.app_email) + "?subject=" + getResources().getString(R.string.app_name) + " Feedback" + "&body=");
            intent.setData(data);
            startActivity(intent);

        } catch (Exception exception) {
            System.out.println(exception);
        }




        /*Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"+getResources().getString(R.string.app_email))); // only email apps should handle this
        intent.putExtra(Intent.EXTRA_EMAIL, "");
        intent.putExtra(Intent.EXTRA_SUBJECT, getResources().getString(R.string.app_name) + " Feedback");
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        }*/

        /*Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("mailto:" + getResources().getString(R.string.app_email)));
        intent.putExtra(Intent.EXTRA_SUBJECT, getResources().getString(R.string.app_name) + " Feedback");
        intent.putExtra(Intent.EXTRA_TEXT, "");
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            System.out.println(e.getMessage());
        }*/


    }

    private void gotoConsole() {
        if (!isFinishing()) {
            if (ratingDialog != null) {
                if (ratingDialog.isShowing()) {
                    ratingDialog.dismiss();
                }
            }
        }
        if (CommonMethods.getInstance() != null) {
            CommonMethods.getInstance().setSkipAppOpenOnce(true); // reset after skipping
        }
        AppHelper.setRatingDone(SaveActivity.this);
        AppHelper.rateOurAPP(SaveActivity.this);

    }

    private void showFullScreenImage() {
        if (img != null) {
            RelativeLayout fullScreenLayout = findViewById(R.id.fullScreenLayout);
            ImageView fullScreenImage = findViewById(R.id.fullScreenImage);
            ImageView closeButton = findViewById(R.id.closeButtonFullScreen);

            Glide.with(this).load(img).into(fullScreenImage);
            File mediaStorageDir = null;
            if (img != null) {
                mediaStorageDir = new File(img);
            }

            if (mediaStorageDir != null) {

            /*Glide.with(this).load(img)
                    .into(imageSaved);*/
                /*Picasso
                        .get()
                        .load(mediaStorageDir)
                        .resize(720, 0)
                        .onlyScaleDown()
                        .into(fullScreenImage);*/
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                /*TransitionSet transitionSet = new TransitionSet();
                Transition changeBounds = new ChangeBounds();
                Transition changeImageTransform = new ChangeImageTransform();
                transitionSet.addTransition(changeBounds);
                transitionSet.addTransition(changeImageTransform);
                transitionSet.setDuration(500);

                View sharedElement = fullScreenImage;

                getWindow().setSharedElementEnterTransition(transitionSet);
                getWindow().setSharedElementReturnTransition(transitionSet);

                TransitionManager.beginDelayedTransition(fullScreenLayout, transitionSet);*/

                fullScreenLayout.setVisibility(View.VISIBLE);
                closeButton.setVisibility(View.VISIBLE);
//                constraintLayout.setVisibility(View.GONE);


                closeButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        // TransitionManager.beginDelayedTransition(fullScreenLayout, transitionSet);
                        fullScreenLayout.setVisibility(View.GONE);
                        closeButton.setVisibility(View.GONE);
//                        constraintLayout.setVisibility(View.VISIBLE);

                    }
                });
            } else {
                fullScreenLayout.setVisibility(View.VISIBLE);
                closeButton.setVisibility(View.VISIBLE);
//                constraintLayout.setVisibility(View.GONE);


                closeButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        fullScreenLayout.setVisibility(View.GONE);
                        closeButton.setVisibility(View.GONE);
//                        constraintLayout.setVisibility(View.VISIBLE);

                    }
                });

            }
        }

    }

    public ArrayList<String> getCatList(String jsonString) {
        if (jsonString != null) {

            String jsonInfo = null;
            jsonInfo = jsonString;
            ArrayList<String> categoriesList = new ArrayList<>();
//        if (jsonInfo!= null && CommonMethods.getInstance().getJsonString() != null) {
//            jsonInfo = CommonMethods.getInstance().getJsonString();
            if (jsonInfo != null && jsonInfo.length() > 0) {
                try {
                    // Parse the JSON data
                    JSONObject jsonDataObject = new JSONObject(jsonInfo);

                    // Iterate through the JSON object
                    Iterator<String> keys = jsonDataObject.keys();
                    while (keys.hasNext()) {
                        String category = keys.next();
                        JSONObject categoryData = jsonDataObject.getJSONObject(category);

                        // Get the dynamic key for URLs from the JSON data
                        String urlsKey = categoryData.keys().next();

                        // Add category to the list
                        categoriesList.add(category);
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
//            }
            }
            return categoriesList;

        }
        return null;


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