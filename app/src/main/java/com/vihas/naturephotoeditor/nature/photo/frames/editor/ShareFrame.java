package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import static android.widget.Toast.LENGTH_SHORT;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.app.WallpaperManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.AsyncTask;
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
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import com.bumptech.glide.Glide;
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
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.LandscapePreview;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.CustomNative;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.SaveActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger;

import java.io.File;
import java.io.IOException;
import java.util.Locale;

public class ShareFrame extends BaseActivity {

    LinearLayout share_button, faceb, whats, twit, inst, preview_button;
    ImageView image_to_share, share_back, go_to_home;
    // ImageView image_to_share_occasion, image_to_share_album;
    String img;
    String sAux;
    TextView share_frame, t_fb, t_w, t_t, t_in, t_more;
    String app_lang, phone_lang;
    Locale myLocale;
    private NativeAd nativeAd;
    CardView image_occation_card, image_album_card;
    //    private NativeAd fbNativeAd;
    String[] adUnitIds;
    private int currentAdIndex = 0;
    TextView previewText, homeText, shareText;
    LinearLayout setWallpaper;

    TextView setWalltext;
    Dialog ratingDialog;
    FrameLayout adAtShare;
    private ActivityResultLauncher<Intent> shareLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_share_frame);

        adAtShare = findViewById(R.id.adAtShare);
        setWallpaper = findViewById(R.id.set_wallpaper);
        preview_button = findViewById(R.id.preview_button);
        setWalltext = findViewById(R.id.set_wall_text);
        app_lang = getSharedPreferences("PHOTOFR", MODE_PRIVATE).getString("Lang", "en");
        phone_lang = Locale.getDefault().getLanguage();

        previewText = (TextView) findViewById(R.id.previe_text);
        // homeText=(TextView) findViewById(R.id.home_text);
        shareText = (TextView) findViewById(R.id.share_text);
        previewText.setSelected(true);
        // homeText.setSelected(true);
        shareText.setSelected(true);

        shareLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    // Called when chooser is closed (shared or cancelled)
                    if (CommonMethods.getInstance()!=null){
                        CommonMethods.getInstance().setSkipAppOpenOnce(false);
                    }
                }
        );



        if (!getIntent().hasExtra("fromGallery")) {
            askRatingnew();
        }

        AnalyticsLogger.logEvent(ShareFrame.this, "screen_view_frames_save", null);

        if(getIntent().hasExtra("fromScreenLog")){
            if(getIntent().getStringExtra("fromScreenLog").equals("SinglePortFrame")){
                AnalyticsLogger.logEvent(ShareFrame.this, "screen_view_frames_save_from_singleportframe", null);
            }
        }

        if (app_lang.equals(phone_lang)) {
            onInit();
        } else {
            switch (app_lang) {
                case "hi":
                    setLocale("hi");
                    break;
                case "te":
                    setLocale("te");
                    break;
                case "se":
                    setLocale("se");
                    break;
                case "fr":
                    setLocale("fr");
                    break;
                case "de":
                    setLocale("de");
                    break;
                case "ga":
                    setLocale("ga");
                    break;
                case "pt":
                    setLocale("pt");
                    break;
                default:
                    setLocale("en");
                    break;
            }
        }
        if (CloudDatabase.getFirebase().getInterstitialAfterSaveExp() != null) {
            if (CloudDatabase.getFirebase().getInterstitialAfterSaveExp().equals("true")) {
                InterstitialAdManager.getInstance().showInterstitialAd(this, "result");
            }
        }


    }

    void onInit() {
        sAux = "Hey, you want to make your photo like this, then try this app and make awesome photo frames.\n" + getString(R.string.app_name) + ": \n";
        sAux = sAux + "https://play.google.com/store/apps/details?id=" + getApplicationContext().getPackageName();

        img = getIntent().getStringExtra("SAVED_IMG");


        File mediaStorageDir = null;
        if (img != null) {
            mediaStorageDir = new File(img);
        }

        share_back = findViewById(R.id.share_back);
        share_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("share_back", getScreenName());

                onBackPressed();
            }
        });

        image_to_share = findViewById(R.id.image_to_share);
        if (img != null) {
            Glide.with(this).load(img)
                    .into(image_to_share);
        }
        // image_to_share_occasion = findViewById(R.id.image_to_share_occasion);
        // image_to_share_album = findViewById(R.id.image_to_share_album);
        go_to_home = findViewById(R.id.go_to_home);

        go_to_home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("go_to_home", getScreenName());

                Intent intent = new Intent(ShareFrame.this, Home.class);
                intent.putExtra("fromSave", "true");
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                AnalyticsLogger.logEvent(ShareFrame.this, "navigation_home_from_frames_save", null);
                finish();
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                finish();
            }
        });


        preview_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("preview_button", getScreenName());

               // AnalyticsLogger.logEvent(ShareFrame.this, "button_click_preview", null);

                if (getIntent().hasExtra("fromScreen")) {
                    if (getIntent().getStringExtra("fromScreen").equals("Occasion")) {
                        //image_to_share_occasion.setVisibility(View.VISIBLE);
                        //image_to_share.setVisibility(View.GONE);
                        startActivity(new Intent(ShareFrame.this, LandscapePreview.class).putExtra("imgS", getIntent().getStringExtra("SAVED_IMG"))
                                .putExtra("orient", "portrait"));
                    } else if (getIntent().getStringExtra("fromScreen").equals("Album")) {
                       /* image_to_share_album.setVisibility(View.VISIBLE);
                        image_to_share_occasion.setVisibility(View.GONE);
                        image_to_share.setVisibility(View.GONE);*/
                        startActivity(new Intent(ShareFrame.this, LandscapePreview.class).putExtra("imgS", getIntent().getStringExtra("SAVED_IMG"))
                                .putExtra("orient", "land"));
                    }
                } else {
                    startActivity(new Intent(ShareFrame.this, LandscapePreview.class).putExtra("imgS", getIntent().getStringExtra("SAVED_IMG"))
                            .putExtra("orient", "land"));
                }
               /* if (image_to_share.getVisibility() == View.VISIBLE || image_to_share_album.getVisibility() == View.VISIBLE) {
                    startActivity(new Intent(ShareFrame.this, LandscapePreview.class).putExtra("imgS", getIntent().getStringExtra("SAVED_IMG"))
                            .putExtra("orient", "land"));
                } else {
                    startActivity(new Intent(ShareFrame.this, LandscapePreview.class).putExtra("imgS", getIntent().getStringExtra("SAVED_IMG"))
                            .putExtra("orient", "portrait"));
                }*/
            }
        });

        /*image_to_share_album.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ShareFrame.this, LandscapePreview.class).putExtra("imgS", getIntent().getStringExtra("SAVED_IMG"))
                        .putExtra("orient", "land"));
            }
        });

        image_to_share_occasion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ShareFrame.this, LandscapePreview.class).putExtra("imgS", getIntent().getStringExtra("SAVED_IMG"))
                        .putExtra("orient", "portrait"));
            }
        });*/

       /* if (getIntent().hasExtra("fromScreen")) {
            if (getIntent().getStringExtra("fromScreen").equals("Occasion")) {
                image_to_share_occasion.setVisibility(View.VISIBLE);
                image_to_share.setVisibility(View.GONE);
            } else if (getIntent().getStringExtra("fromScreen").equals("Album")) {
                image_to_share_album.setVisibility(View.VISIBLE);
                image_to_share_occasion.setVisibility(View.GONE);
                image_to_share.setVisibility(View.GONE);
            }
        }*/
//        Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDir);
        Bitmap myBitmap = null;

        if (mediaStorageDir != null) {
            myBitmap = BitmapFactory.decodeFile(mediaStorageDir.getAbsolutePath());
            BitmapDrawable background = new BitmapDrawable(myBitmap);


            /*Matrix matrix = new Matrix();
            RectF src = new RectF(0, 0, myBitmap.getWidth(), myBitmap.getHeight());
            RectF dst = new RectF(0, 0, 400, 200);
            matrix.setRectToRect(src, dst, Matrix.ScaleToFit.CENTER);
            image_to_share.setImageMatrix(matrix);
            image_to_share.setScaleType(ImageView.ScaleType.MATRIX);*/
            if (myBitmap != null) {
                Bitmap bMapScaled = Bitmap.createScaledBitmap(myBitmap, 1000, 500, true);
                if (bMapScaled != null) {
                    // image_to_share.setImageBitmap(myBitmap);
                }
            }


//            image_to_share.setBackgroundDrawable(background);
            //  image_to_share_album.setBackgroundDrawable(background);
            //  image_to_share_occasion.setBackgroundDrawable(background);
        }
        Bitmap finalMyBitmap = myBitmap;
        setWallpaper.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("setWallpaper", getScreenName());
                if (finalMyBitmap != null) {
                    AnalyticsLogger.logEvent(ShareFrame.this, "button_click_set_wallpaper", null);
                    SetWallpaperTask task = new SetWallpaperTask(ShareFrame.this, finalMyBitmap, "WALL");
                    task.execute();
                }
            }
        });


        share_button = findViewById(R.id.share_button);
        faceb = findViewById(R.id.faceb);
        whats = findViewById(R.id.whats);
        twit = findViewById(R.id.twit);
        inst = findViewById(R.id.inst);
        share_frame = findViewById(R.id.share_frame);
        //share_frame.setText(R.string.share_beautiful_fram);
        t_fb = findViewById(R.id.t_fb);
        t_in = findViewById(R.id.t_in);
        t_more = findViewById(R.id.t_more);

        t_fb.setText(R.string.facebook);
        t_in.setText(R.string.instagram);
        t_more.setText(R.string.more);
        if (setWalltext != null) {
            setWalltext.setSelected(true);
        }

        faceb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (img != null) {
                    Intent fbIntent = new Intent(Intent.ACTION_SEND);
                    fbIntent.setType("text/plain");
                    fbIntent.setPackage("com.facebook.katana");
                    fbIntent.putExtra("android.intent.extra.STREAM", Uri.parse(img));
                    fbIntent.putExtra(Intent.EXTRA_TEXT, "The text you wanted to share");
                    try {
                        startActivity(fbIntent);
                    } catch (android.content.ActivityNotFoundException ex) {
                        Toast.makeText(ShareFrame.this, getString(R.string.Facebook_not_found), Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
        whats.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (img != null) {
                    Intent whatsappIntent = new Intent(Intent.ACTION_SEND);
                    whatsappIntent.setType("text/plain");
                    whatsappIntent.setPackage("com.whatsapp");
                    whatsappIntent.putExtra("android.intent.extra.STREAM", Uri.parse(img));
                    whatsappIntent.putExtra(Intent.EXTRA_TEXT, sAux);
                    whatsappIntent.putExtra(Intent.EXTRA_TITLE, getString(R.string.app_name));
                    try {
                        startActivity(whatsappIntent);
                    } catch (android.content.ActivityNotFoundException ex) {
                        Toast.makeText(ShareFrame.this, getString(R.string.WhatsApp_not_found), Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
        twit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (img != null) {
                    Intent twitterIntent = new Intent(Intent.ACTION_SEND);
                    twitterIntent.setType("text/plain");
                    twitterIntent.setPackage("com.twitter.android");
                    twitterIntent.putExtra("android.intent.extra.STREAM", Uri.parse(img));
                    twitterIntent.putExtra(Intent.EXTRA_TEXT, sAux);
                    try {
                        startActivity(twitterIntent);
                    } catch (android.content.ActivityNotFoundException ex) {
                        Toast.makeText(ShareFrame.this, getString(R.string.Twitter), Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
        inst.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (img != null) {
                    Intent instagramIntent = new Intent(Intent.ACTION_SEND);
                    instagramIntent.setType("text/plain");
                    instagramIntent.setPackage("com.instagram.android");
                    instagramIntent.putExtra("android.intent.extra.STREAM", Uri.parse(img));
                    instagramIntent.putExtra(Intent.EXTRA_TEXT, sAux);
                    try {
                        startActivity(instagramIntent);
                    } catch (android.content.ActivityNotFoundException ex) {
                        Toast.makeText(ShareFrame.this, getString(R.string.Instagram), Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
        share_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (img != null) {
                    AnalyticsHelper.trackClick("share_button", getScreenName());
                    // AnalyticsLogger.logEvent(ShareFrame.this, "button_click_share_result", null);
                   /* Uri imgUri;
                    imgUri = FileProvider.getUriForFile(ShareFrame.this, getApplicationContext().getPackageName() + ".provider", new File(img));
                    Intent i = new Intent(Intent.ACTION_SEND);
                    i.setType("image/images");
                    i.putExtra(android.content.Intent.EXTRA_TEXT, sAux);
                    i.putExtra("android.intent.extra.STREAM", imgUri);
                    startActivity(i);*/
                    Uri imgUri = FileProvider.getUriForFile(ShareFrame.this, getApplicationContext().getPackageName() + ".provider", new File(img));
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

                            // startActivity(Intent.createChooser(sharingIntent, "Share Image"));
                            shareLauncher.launch(Intent.createChooser(sharingIntent, "Share Image"));
                        }

                    } catch (android.content.ActivityNotFoundException ex) {
                        Toast.makeText(ShareFrame.this, getString(R.string.Not_Supported), LENGTH_SHORT).show();
                    }
                }
            }
        });

        if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null) {
                NativeAdManager.getInstance().showNativeAd("album", ShareFrame.this, adAtShare);
            } else {
                if (adAtShare != null) {
                    adAtShare.setVisibility(View.GONE);
                }
            }
        } else {
            if (adAtShare != null) {
                adAtShare.setVisibility(View.GONE);
            }
        }

    }

    public void setLocale(String lang) {
        /*myLocale = new Locale(lang);
        Resources res = getResources();
        DisplayMetrics dm = res.getDisplayMetrics();
        Configuration conf = res.getConfiguration();
//        conf.locale = myLocale;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            conf.setLocale(myLocale);
        } else {
            conf.locale = myLocale;
        }
//        res.updateConfiguration(conf, dm);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            getApplicationContext().createConfigurationContext(conf);
        } else {
            res.updateConfiguration(conf, dm);
        }
//        Intent refresh = new Intent(this, StartingActivity.class);
//        startActivity(refresh);*/

        onInit();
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


    @Override
    protected void onRestart() {
        super.onRestart();
        //askRating();
    }


    private void askRatingnew() {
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
                                    // startActivity(new Intent(ShareFrame.this, Rating.class));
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
            ratingDialog = new Dialog(ShareFrame.this);
            ratingDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            ratingDialog.setContentView(R.layout.rating_dialog);
            ratingDialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            ratingDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            ratingDialog.getWindow().setGravity(Gravity.CENTER);
            ratingDialog.setCancelable(true);
            ratingDialog.setCanceledOnTouchOutside(true);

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

                    star_one.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_two.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_three.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_four.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_five.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    giveFeedback();
                }
            });
            star_two.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    // giveFeedback();

                    star_one.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_two.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_three.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_four.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_five.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    giveFeedback();
                }
            });
            star_three.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    //giveFeedback();

                    star_one.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_two.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_three.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_four.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_five.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    giveFeedback();
                }
            });
            star_four.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    // gotoConsole();

                    star_one.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_two.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_three.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_four.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_five.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    gotoConsole();
                }
            });
            star_five.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    // gotoConsole();
                    star_one.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_two.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_three.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_four.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                    star_five.setColorFilter(ContextCompat.getColor(ShareFrame.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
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


        AppHelper.setRatingDone(ShareFrame.this);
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
        AppHelper.setRatingDone(ShareFrame.this);
        AppHelper.rateOurAPP(ShareFrame.this);

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        AnalyticsLogger.logEvent(ShareFrame.this, "navigation_back_frames_save", null);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }

    public class SetWallpaperTask extends AsyncTask<Void, Void, Boolean> {

        private Context context;
        private Bitmap bitmap;
        String type;
        private ProgressDialog progressDialog;

        public SetWallpaperTask(Context context, Bitmap bitmap, String type) {
            this.context = context;
            this.bitmap = bitmap;
            this.type = type;
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = new ProgressDialog(context);
            progressDialog.setMessage("Setting Wallpaper...");
            progressDialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
            progressDialog.setCancelable(false);

            progressDialog.show();
        }

        @Override
        protected Boolean doInBackground(Void... voids) {
            if (type != null) {
                if (type.equals("WALL")) {


                    WallpaperManager wallpaperManager = WallpaperManager.getInstance(context);
                    try {
//                        wallpaperManager.setBitmap(bitmap);
                        wallpaperManager.setBitmap(bitmap, null, true, WallpaperManager.FLAG_SYSTEM);
                        // from.setState(BottomSheetBehavior.STATE_HIDDEN);

                        return true;
                    } catch (IOException e) {
                        e.printStackTrace();
                        return false;
                    }
                } else if (type.equals("LOCK")) {
                    WallpaperManager wallpaperManager = WallpaperManager.getInstance(context);
                    try {
//                        wallpaperManager.setBitmap(bitmap);
                        wallpaperManager.setBitmap(bitmap, null, true, WallpaperManager.FLAG_LOCK);
                        // from.setState(BottomSheetBehavior.STATE_HIDDEN);

                        return true;
                    } catch (IOException e) {
                        e.printStackTrace();
                        return false;
                    }

                } else if (type.equals("BOTH")) {
                    WallpaperManager wallpaperManager = WallpaperManager.getInstance(context);
                    try {
//                        wallpaperManager.setBitmap(bitmap);
                        wallpaperManager.setBitmap(bitmap, null, true, WallpaperManager.FLAG_SYSTEM);
                        wallpaperManager.setBitmap(bitmap, null, true, WallpaperManager.FLAG_LOCK);
                        //  from.setState(BottomSheetBehavior.STATE_HIDDEN);

                        return true;
                    } catch (IOException e) {
                        e.printStackTrace();
                        return false;
                    }
                }
            }
            return false;
        }

        @Override
        protected void onPostExecute(Boolean result) {
            super.onPostExecute(result);
            if (!isFinishing()) {
                if (progressDialog != null && progressDialog.isShowing()) {
                    // progressDialog.dismiss();
                    try {
                        progressDialog.dismiss();
                    } catch (IllegalArgumentException e) {
                        // Catch and handle the exception if the window token is invalid
                        e.printStackTrace();
                    }
                }
                if (result) {
                    setWallpaper.setClickable(true);
                    Toast.makeText(context, getString(R.string.Wallpaper_set_successfully), Toast.LENGTH_SHORT).show();
                } else {
                    setWallpaper.setClickable(true);
                    Toast.makeText(context, getString(R.string.Failed_wallpaper), Toast.LENGTH_SHORT).show();
                }
            }

        }

        @Override
        protected void onCancelled() {
            super.onCancelled();

            if (!isFinishing()) {
                if (progressDialog != null && progressDialog.isShowing()) {
                    // progressDialog.dismiss();
                    try {
                        progressDialog.dismiss();
                    } catch (IllegalArgumentException e) {
                        // Catch and handle the exception if the window token is invalid
                        e.printStackTrace();
                    }

                }
                setWallpaper.setClickable(true);
            }

        }
    }
}
