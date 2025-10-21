package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
import static android.content.ContentValues.TAG;
import static android.os.Build.VERSION.SDK_INT;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.occasionFramesList;

import android.Manifest;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.Dialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PersistableBundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.ViewPager;

import com.bumptech.glide.Glide;
import com.google.android.gms.ads.AdInspectorError;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.OnAdInspectorClosedListener;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.BuildConfig;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.BlendFrames;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.FullScreenAdActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.LanguageSelectionActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.No_Ads_Activity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.SelectedCategoryActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.adapter.ViewPagerAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.CustomNative;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.FaceSwapFramesActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.iap.ProductPrice;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.iap.SubcriptionServices;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.interfaces.InterstitialListener;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;


public class Home extends BaseActivity implements NavigationView.OnNavigationItemSelectedListener {
    private static final int PERMISSION_CAMERA_REQUEST_CODE = 201;
    private static final int PERMISSION__STORAGE_REQUEST_CODE = 200;
    private static final int PERMISSION_COLLAGE_EDITOR = 11;
    private static final int STORAGE_PERMISSION_CREATIONS = 3;
    private static final int JOB_ID = 0;

    private static final int REQUEST_CAMERA_PERMISSION = 1;
    private static final int REQUEST_STORAGE_PERMISSION = 2;

    public static String fromFeatureMain = "";
    public static int appOpenAdCount = 0;
    public static Home home;
    //public static BottomSheetBehavior proSheetBehavior;
    public SharedPreferences sharedPrefs;
    FrameLayout native_in_home;
    //    private NativeAd fbNativeAd;
    LinearLayout collage, ourNewAppsLayout;
    LinearLayout more, rate_us, triple_frame, show_occasion_album;
    RelativeLayout single_frame, double_frame, blend_frame, our_apps, share_app;
    ImageView occasionImage1;
    LinearLayout nonIndianApps, indianApps;
    ImageView ind_one, ind_two, ind_three, ind_four;
    ImageView non_ind_one, non_ind_two, non_ind_three, non_ind_four;
    // ImageView starOne, starTwo , starThree, starFour, starFive;
    // LinearLayout rating_layout;
    // String[] adUnitIds;
    //  private int currentAdIndex = 0;
    RelativeLayout rating_relative;
    RelativeLayout our_apps_button;
    // private String[] bannerAdUnits;
    // private int banneradindex = 0;
    //  ImageView lang, show_album;
    SubcriptionServices subcriptionServices;
    CardView beachFrameC, trendingFrameC, bikeFrameC, mountainFrameC, cakeFrameC, villageFrameC, hoardingFrameC, waterFrameC, wildFramesC, gardenFrameC, mountainFrameD, cupFrameD, waterFrameD, bikeFrameD, villageFrameD, wildFrameD, loveFrameD, gardenFrameD, hordingFrameD, beachFrameD, cakeFrameD, trendingFrameB, wildFrameB, mountainFrameB, cakeFrameB, bikeFrameB, villageFrameB, beachFrameB, hordingFrameB, waterFrameB, gardenFrameB, faceSwapOne, faceSwapTwo, faceSwapThree, faceSwapFour, faceSwapFive, faceSwapSix;
    ImageView fsi_one, fsi_two, fsi_three, fsi_four, fsi_five, fsi_six;
    ImageView promo_home_one, gift, noAds;
    NavigationView navView;
    DrawerLayout dLayout;
    ImageView sideNav;
    ViewPager viewPagercat;
    LinearLayout sliderDotspanel;
    /* RelativeLayout singleLinear;
     RelativeLayout doubleLinear;*/ RelativeLayout blendLinear;
    TextView singleText;
    TextView doubleText;
    TextView blendText;
    RelativeLayout creationsImg;
    LinearLayout makeCartoon;
    boolean itemSubscribed;
    TextView aiExplain;
    LinearLayout faceSwapFeature;
    CardView faceSwapAll, newFrames;
    RelativeLayout aiCouplesFrames;
    // LinearLayout allFramesLayout;
    ImageView side_menu_nav;
    CardView single_frames_card, creations_card, blend_frames_card;
    boolean singleFramesClicked = false;
    //  ConstraintLayout proSheet;
    RelativeLayout pro_mainICon;
    // CardView subscribe_now;
    // TextView price_month, remind_meLater;
    private NativeAd nativeAd;
    // public static int number = (int) System.currentTimeMillis();
    private FrameLayout adContainerView, adAtHome, adAtHomeInOptions;
    private AdView adViewBanner;
    private JobScheduler mScheduler;
    private int dotscount;
    private ImageView[] dots;
    Dialog waterRemoveDialogInd;
    private ActivityResultLauncher<Intent> shareLauncher;

    /*public static void openAdInspector(Activity activity) {
        // Open Ad Inspector
        MobileAds.openAdInspector(activity, error -> {
            if (error != null) {
                // There was an error opening Ad Inspector
                Log.e("AdInspector", "Error: " + error.getMessage());
            } else {
                Log.d("AdInspector", "Ad Inspector closed successfully.");
            }
        });
    }*/

    public void populateNativeAdView(NativeAd nativeAd, NativeAdView adView) {
        adView.setMediaView(adView.findViewById(R.id.ad_media));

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
            ((ImageView) adView.getIconView()).setImageDrawable(nativeAd.getIcon().getDrawable());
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

        /*if (CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null) {
                NativeAdManager.getInstance().preloadNativeAd(Home.this, "language", CloudDatabase.getFirebase().getAdNative());
            }
        }*/

        if (nativeAd.getStarRating() == null) {
            adView.getStarRatingView().setVisibility(View.INVISIBLE);
        } else {
            ((RatingBar) adView.getStarRatingView()).setRating(nativeAd.getStarRating().floatValue());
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
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_new);
        Log.d("TimeCount", "Home onCreate: ");
        home = this;
        faceSwapFeature = findViewById(R.id.face_swap_feature);
        faceSwapAll = findViewById(R.id.face_swap_all);
        native_in_home = findViewById(R.id.native_in_home);
        aiCouplesFrames = findViewById(R.id.ai_couples_frames);
        newFrames = findViewById(R.id.newFrames);
        creations_card = findViewById(R.id.creations_card);
        blend_frames_card = findViewById(R.id.blend_frames_card);
        single_frames_card = findViewById(R.id.single_frames_card);
        subcriptionServices = new SubcriptionServices(Home.this, Home.this);
        side_menu_nav = findViewById(R.id.side_menu_nav);
        pro_mainICon = findViewById(R.id.pro_mainICon);

        MobileAds.setRequestConfiguration(
                new RequestConfiguration.Builder()
                        .setTestDeviceIds(Arrays.asList("B5C9504DAFA765E555774D6D5067ACB9"))
                        .build()
        );


        shareLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    // Called when chooser is closed (shared or cancelled)
                    if (CommonMethods.getInstance()!=null){
                        CommonMethods.getInstance().setSkipAppOpenOnce(false);
                    }
                }
        );

//        openAdInspector(Home.this);

        creations_card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("creations_card", getScreenName());

                if (android.os.Build.VERSION.SDK_INT >= 32) {
                    if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, STORAGE_PERMISSION_CREATIONS);
                    } else {
                        creation();
                    }
                } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, STORAGE_PERMISSION_CREATIONS);
                } else {
                    creation();
                }
//                openAdInspector(Home.this);


            }
        });

        /*if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null) {
                NativeAdManager.getInstance().preloadNativeAd(Home.this, "language", CloudDatabase.getFirebase().getAdNative());
            }
        }*/

        AnalyticsLogger.logEvent(Home.this, "screen_view_home", null);

        faceSwapAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("faceSwapAll", getScreenName());
               /* if (CommonMethods.getInstance()!=null){

                    if (CloudDatabase.getFirebase().getNewSinglefaceSwapCategoriesJson()!=null) {
                        if (!CloudDatabase.getFirebase().getNewSinglefaceSwapCategoriesJson().equals("")) {
                            String jsonString = CloudDatabase.getFirebase().getNewSinglefaceSwapCategoriesJson();
                            CommonMethods.getInstance().setCommonFaceSwapJson(jsonString);
                        }
                    }

                }*/

                Intent i = new Intent(Home.this, SelectedCategoryActivity.class);
                i.putExtra("selectedCategory", "single");
                startActivity(i);
            }
        });

        aiCouplesFrames.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("aiCouplesFrames", getScreenName());
                Intent i = new Intent(Home.this, SelectedCategoryActivity.class);
                i.putExtra("selectedCategory", "double");
                startActivity(i);

            }
        });

        sharedPrefs = getSharedPreferences("SUBSCRIBE", Context.MODE_PRIVATE);
        itemSubscribed = sharedPrefs.getBoolean("ITEM_OWNED", false);

        if (itemSubscribed) {
            CommonMethods.getInstance().disableAds();
            CommonMethods.getInstance().setUniversalAppOpen(false);
            pro_mainICon.setVisibility(View.GONE);
        }

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            Log.d(TAG, "Permission not granted, requesting");
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1000);
        } else {
            Log.d(TAG, "Permission already granted");
        }

        NotificationChannel channel = null;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            channel = new NotificationChannel("My Notification", "My Notification", NotificationManager.IMPORTANCE_DEFAULT);
            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);
        }

        setAlarm();

        dLayout = findViewById(R.id.drawer_layout); // initiate a DrawerLayout
        navView = findViewById(R.id.nav_view); // initiate a Navigation View
        sideNav = findViewById(R.id.side_menu);
        navView.setNavigationItemSelectedListener(this);
        viewPagercat = findViewById(R.id.viewpager_cat);
        sliderDotspanel = findViewById(R.id.slider_dots);

        side_menu_nav.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("side_menu_nav", getScreenName());
                dLayout.openDrawer(GravityCompat.START);

            }
        });

        ViewPagerAdapter viewPagerAdapter = new ViewPagerAdapter(this);
        viewPagercat.setAdapter(viewPagerAdapter);
        dotscount = viewPagerAdapter.getCount();
        dots = new ImageView[dotscount];
        for (int i = 0; i < dotscount; i++) {
            dots[i] = new ImageView(this);
            dots[i].setImageDrawable(ContextCompat.getDrawable(getApplicationContext(), R.drawable.nonactive_dot));
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            params.setMargins(8, 0, 8, 0);
            sliderDotspanel.addView(dots[i], params);
        }

        dots[0].setImageDrawable(ContextCompat.getDrawable(getApplicationContext(), R.drawable.active_dot));

        viewPagercat.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {

                for (int i = 0; i < dotscount; i++) {
                    dots[i].setImageDrawable(ContextCompat.getDrawable(getApplicationContext(), R.drawable.nonactive_dot));
                }

                dots[position].setImageDrawable(ContextCompat.getDrawable(getApplicationContext(), R.drawable.active_dot));

            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });

        singleText = findViewById(R.id.single_all);
        doubleText = findViewById(R.id.double_all);
        blendText = findViewById(R.id.blend_all);
        aiExplain = findViewById(R.id.ai_explain);

        makeCartoon = findViewById(R.id.makeCartoon);
        blendLinear = findViewById(R.id.blend_linear);
        beachFrameC = findViewById(R.id.beachFrameC);
        trendingFrameC = findViewById(R.id.trendingFrameC);
        mountainFrameC = findViewById(R.id.mountainFrameC);
        cakeFrameC = findViewById(R.id.cakeFrameC);
        villageFrameC = findViewById(R.id.villageFrameC);
        bikeFrameC = findViewById(R.id.bikeFrameC);
        hoardingFrameC = findViewById(R.id.hoardingFrameC);
        wildFramesC = findViewById(R.id.wildFramesC);
        waterFrameC = findViewById(R.id.waterFrameC);
        gardenFrameC = findViewById(R.id.gardenFrameC);
        mountainFrameD = findViewById(R.id.mountainFrameD);
        cupFrameD = findViewById(R.id.cupFrameD);
        waterFrameD = findViewById(R.id.waterFrameD);
        bikeFrameD = findViewById(R.id.bikeFrameD);
        villageFrameD = findViewById(R.id.villageFrameD);
        wildFrameD = findViewById(R.id.wildFrameD);
        loveFrameD = findViewById(R.id.loveFrameD);
        gardenFrameD = findViewById(R.id.gardenFrameD);
        hordingFrameD = findViewById(R.id.hordingFrameD);
        beachFrameD = findViewById(R.id.beachFrameD);
        cakeFrameD = findViewById(R.id.cakeFrameD);
        trendingFrameB = findViewById(R.id.trendingFrameB);
        wildFrameB = findViewById(R.id.wildFrameB);
        mountainFrameB = findViewById(R.id.mountainFrameB);
        cakeFrameB = findViewById(R.id.cakeFrameB);
        bikeFrameB = findViewById(R.id.bikeFrameB);
        villageFrameB = findViewById(R.id.villageFrameB);
        beachFrameB = findViewById(R.id.beachFrameB);
        hordingFrameB = findViewById(R.id.hordingFrameB);
        waterFrameB = findViewById(R.id.waterFrameB);
        gardenFrameB = findViewById(R.id.gardenFrameB);
        faceSwapOne = findViewById(R.id.face_swap_one);
        faceSwapTwo = findViewById(R.id.face_swap_two);
        faceSwapThree = findViewById(R.id.face_swap_three);
        faceSwapFour = findViewById(R.id.face_swap_four);
        faceSwapFive = findViewById(R.id.face_swap_five);
        faceSwapSix = findViewById(R.id.face_swap_six);
        fsi_one = findViewById(R.id.fsi_one);
        fsi_two = findViewById(R.id.fsi_two);
        fsi_three = findViewById(R.id.fsi_three);
        fsi_four = findViewById(R.id.fsi_four);
        fsi_five = findViewById(R.id.fsi_five);
        fsi_six = findViewById(R.id.fsi_six);

        share_app = findViewById(R.id.share_app);
        if (aiExplain != null) {
            aiExplain.setSelected(true);
        }

        pro_mainICon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("pro_mainICon", getScreenName());
                AnalyticsLogger.logEvent(Home.this, "button_click_pro_access", null);

                Intent intent = new Intent(Home.this, No_Ads_Activity.class);
                intent.putExtra("fromAct", "filter");
                startActivityForResult(intent, 112);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        });

        single_frame = findViewById(R.id.single_frame);
        rate_us = findViewById(R.id.rate_us);
        more = findViewById(R.id.more);
        blend_frame = findViewById(R.id.blend_frame);
        double_frame = findViewById(R.id.double_frame);
        our_apps = findViewById(R.id.our_apps);
        adAtHome = findViewById(R.id.adAtHome);
        ourNewAppsLayout = findViewById(R.id.ourNewAppsLayout);
        occasionImage1 = findViewById(R.id.occasion_image_1);
        rating_relative = findViewById(R.id.rate_us_relative);
        creationsImg = findViewById(R.id.creations_button);

        creationsImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("creationsImg", getScreenName());
                if (android.os.Build.VERSION.SDK_INT >= 32) {
                    if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, STORAGE_PERMISSION_CREATIONS);
                    } else {
                        creation();
                    }
                } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, STORAGE_PERMISSION_CREATIONS);
                } else {
                    creation();
                }
            }
        });

        rating_relative.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("rating_relative", getScreenName());
                ratingPlaystore();
            }
        });

        share_app.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sAux = "Hey, you want to make beautiful frames, then try this app and make awesome photo frames.\n" + getString(R.string.app_name) + ": \n";
                sAux = sAux + "https://play.google.com/store/apps/details?id=" + getApplicationContext().getPackageName();
                Intent i = new Intent("android.intent.action.SEND");
                i.setType("text/plain");
                i.putExtra(android.content.Intent.EXTRA_TEXT, sAux);
                startActivity(Intent.createChooser(i, "choose one"));
            }
        });

        our_apps_button = findViewById(R.id.our_app_button);

        our_apps_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent ratingIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/developer?id=Blackhash+Technologies&hl=en"));
                startActivity(ratingIntent);

            }
        });

        if (CloudDatabase.getFirebase().getEnableToonifyFeature() != null) {
            if (CloudDatabase.getFirebase().getEnableToonifyFeature().equals("true")) {
                makeCartoon.setVisibility(View.GONE);
            } else {
                makeCartoon.setVisibility(View.GONE);
            }
        }

        nonIndianApps = findViewById(R.id.nonIndianApps);
        indianApps = findViewById(R.id.indianApps);
        ind_one = findViewById(R.id.ind_one);
        ind_two = findViewById(R.id.ind_two);
        ind_three = findViewById(R.id.ind_three);
        ind_four = findViewById(R.id.ind_four);
        non_ind_one = findViewById(R.id.non_ind_one);
        non_ind_two = findViewById(R.id.non_ind_two);
        non_ind_three = findViewById(R.id.non_ind_three);
        non_ind_four = findViewById(R.id.non_ind_four);

        if (CloudDatabase.getFirebase().getEnableNewOurApps() != null) {
            if (!CloudDatabase.getFirebase().getEnableNewOurApps().equals("true")) {
                ourNewAppsLayout.setVisibility(View.GONE);
            } else {
                ourNewAppsLayout.setVisibility(View.GONE);
            }
        }

        if (CloudDatabase.getFirebase().getOurPromotion() != null) {
            if (!CloudDatabase.getFirebase().getOurPromotion().equals("true")) {
                nonIndianApps.setVisibility(View.GONE);
                indianApps.setVisibility(View.GONE);
            } else {
                nonIndianApps.setVisibility(View.VISIBLE);
                indianApps.setVisibility(View.VISIBLE);
            }
        }

        if (CloudDatabase.getFirebase().getIndOurApp1icon() != null) {
            if (!CloudDatabase.getFirebase().getIndOurApp1icon().equals("")) {
                ind_one.setVisibility(View.VISIBLE);
                Glide.with(Home.this).load(CloudDatabase.getFirebase().getIndOurApp1icon()).placeholder(R.drawable.loading).into(ind_one);
                ind_one.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(CloudDatabase.getFirebase().getIndOurApp1Link())));
                    }
                });
            } else {
                ind_one.setVisibility(View.GONE);
            }

            if (!CloudDatabase.getFirebase().getIndOurApp2icon().equals("")) {
                ind_two.setVisibility(View.VISIBLE);
                Glide.with(Home.this).load(CloudDatabase.getFirebase().getIndOurApp2icon()).placeholder(R.drawable.loading).into(ind_two);
                ind_two.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(CloudDatabase.getFirebase().getIndOurApp2Link())));
                    }
                });
            } else {
                ind_two.setVisibility(View.GONE);
            }

            if (!CloudDatabase.getFirebase().getIndOurApp3icon().equals("")) {
                ind_three.setVisibility(View.VISIBLE);
                Glide.with(Home.this).load(CloudDatabase.getFirebase().getIndOurApp3icon()).placeholder(R.drawable.loading).into(ind_three);
                ind_three.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(CloudDatabase.getFirebase().getIndOurApp3Link())));
                    }
                });
            } else {
                ind_three.setVisibility(View.GONE);
            }

            if (!CloudDatabase.getFirebase().getIndOurApp4icon().equals("")) {
                ind_four.setVisibility(View.VISIBLE);
                Glide.with(Home.this).load(CloudDatabase.getFirebase().getIndOurApp4icon()).placeholder(R.drawable.loading).into(ind_four);
                ind_four.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(CloudDatabase.getFirebase().getIndOurApp4Link())));
                    }
                });
            } else {
                if (ind_three.getVisibility() == View.VISIBLE) {
                    ind_four.setVisibility(View.INVISIBLE);
                } else {
                    ind_four.setVisibility(View.GONE);
                }
            }
        }

        if (CloudDatabase.getFirebase().getNonIndOurApp1icon() != null) {
            if (!CloudDatabase.getFirebase().getNonIndOurApp1icon().equals("")) {
                non_ind_one.setVisibility(View.VISIBLE);
                Glide.with(Home.this).load(CloudDatabase.getFirebase().getNonIndOurApp1icon()).placeholder(R.drawable.loading).into(non_ind_one);
                non_ind_one.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(CloudDatabase.getFirebase().getNonIndOurApp1Link())));
                    }
                });
            } else {
                non_ind_one.setVisibility(View.GONE);
            }

            if (!CloudDatabase.getFirebase().getNonIndOurApp2icon().equals("")) {
                non_ind_two.setVisibility(View.VISIBLE);
                Glide.with(Home.this).load(CloudDatabase.getFirebase().getNonIndOurApp2icon()).placeholder(R.drawable.loading).into(non_ind_two);
                non_ind_two.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(CloudDatabase.getFirebase().getNonIndOurApp2Link())));
                    }
                });
            } else {
                non_ind_two.setVisibility(View.GONE);
            }

            if (!CloudDatabase.getFirebase().getNonIndOurApp3icon().equals("")) {
                non_ind_three.setVisibility(View.VISIBLE);
                Glide.with(Home.this).load(CloudDatabase.getFirebase().getNonIndOurApp3icon()).placeholder(R.drawable.loading).into(non_ind_three);
                non_ind_three.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(CloudDatabase.getFirebase().getNonIndOurApp3Link())));
                    }
                });
            } else {
                non_ind_three.setVisibility(View.GONE);
            }

            if (!CloudDatabase.getFirebase().getNonIndOurApp4icon().equals("")) {
                non_ind_four.setVisibility(View.VISIBLE);
                Glide.with(Home.this).load(CloudDatabase.getFirebase().getNonIndOurApp4icon()).placeholder(R.drawable.loading).into(non_ind_four);
                non_ind_four.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(CloudDatabase.getFirebase().getNonIndOurApp4Link())));
                    }
                });
            } else {
                if (non_ind_three.getVisibility() == View.VISIBLE) {
                    non_ind_four.setVisibility(View.INVISIBLE);
                } else {
                    non_ind_four.setVisibility(View.GONE);
                }
            }
        }

        final Animation animShake = AnimationUtils.loadAnimation(this, R.anim.shake);

        if (CloudDatabase.getFirebase().getOccasionFeature() != null) {
            if (!CloudDatabase.getFirebase().getOccasionFeature().equals("")) {
                if (CloudDatabase.getFirebase().getOccasionFeature().equals("true")) {
                    occasionImage1.setVisibility(View.VISIBLE);
                    Glide.with(Home.this).load(CloudDatabase.getFirebase().getOccasionBanner()).thumbnail(0.05f).placeholder(R.drawable.loading_verticle).into(occasionImage1);

                    Log.v("TEST", "BANNER PATH : " + CloudDatabase.getFirebase().getOccasionBanner());
                } else {
                    occasionImage1.setVisibility(View.GONE);
                }
            } else {
                occasionImage1.setVisibility(View.GONE);
            }
        }
        this.setTitle(R.string.app_name);

        more.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/developer?id=Blackhash+Technologies&hl=en")));

            }
        });

        our_apps.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/developer?id=Blackhash+Technologies&hl=en")));
            }
        });

        occasionImage1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                startActivity(new Intent(Home.this, FramesListActivity.class).putExtra("FROM_FEATURE", "OCCASION").putExtra("FRAME_ID", 5));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        });

        beachFrameC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToSingleFrames(getString(R.string.beach));
            }
        });

        trendingFrameC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToSingleFrames(getString(R.string.trending));
            }
        });

        bikeFrameC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToSingleFrames(getString(R.string.bike));
            }
        });

        mountainFrameC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToSingleFrames(getString(R.string.mountain));
            }
        });

        cakeFrameC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToSingleFrames(getString(R.string.cake));
            }
        });

        villageFrameC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToSingleFrames(getString(R.string.village));
            }
        });

        hoardingFrameC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToSingleFrames(getString(R.string.hoarding));
            }
        });

        waterFrameC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToSingleFrames(getString(R.string.waterfall));
            }
        });

        wildFramesC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToSingleFrames(getString(R.string.wild));
            }
        });

        gardenFrameC.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToSingleFrames(getString(R.string.garden));
            }
        });

        mountainFrameD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToDoubleFrames(getString(R.string.mountain));
            }
        });

        cupFrameD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToDoubleFrames(getString(R.string.cup));
            }
        });

        waterFrameD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToDoubleFrames(getString(R.string.waterfall));
            }
        });

        bikeFrameD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToDoubleFrames(getString(R.string.bike));
            }
        });

        villageFrameD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToDoubleFrames(getString(R.string.village));
            }
        });

        wildFrameD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToDoubleFrames(getString(R.string.wild));
            }
        });

        loveFrameD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToDoubleFrames(getString(R.string.romantic));
            }
        });

        gardenFrameD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToDoubleFrames(getString(R.string.garden));
            }
        });

        hordingFrameD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToDoubleFrames(getString(R.string.hoarding));
            }
        });

        beachFrameD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToDoubleFrames(getString(R.string.beach));
            }
        });

        cakeFrameD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToDoubleFrames(getString(R.string.cake));
            }
        });

        trendingFrameB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToBlendFrames(getString(R.string.trending));
            }
        });

        wildFrameB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToBlendFrames(getString(R.string.wild));
            }
        });

        mountainFrameB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToBlendFrames(getString(R.string.mountain));
            }
        });

        cakeFrameB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToBlendFrames(getString(R.string.cake));
            }
        });

        bikeFrameB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToBlendFrames(getString(R.string.bike));
            }
        });

        villageFrameB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToBlendFrames(getString(R.string.village));
            }
        });

        beachFrameB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToBlendFrames(getString(R.string.beach));
            }
        });

        hordingFrameB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToBlendFrames(getString(R.string.hoarding));
            }
        });

        waterFrameB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToBlendFrames(getString(R.string.waterfall));
            }
        });

        gardenFrameB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                moveToBlendFrames(getString(R.string.garden));
            }
        });

        single_frames_card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("single_frames_card", getScreenName());
                singleFramesClicked = false;
//                if (android.os.Build.VERSION.SDK_INT >= 32) {
//                    if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
//                        ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_STORAGE_PERMISSION);
//                    } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
//                        ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
//                    } else {

//                startActivity(new Intent(Home.this, FramesListActivity.class)
//                        .putExtra("FROM_FEATURE", "DOUBLE")
//                        .putExtra("FRAME_ID", 4));
                AnalyticsLogger.logEvent(Home.this, "button_click_faceswap_double", null);

                startActivity(new Intent(Home.this, FramesLoadActivity.class)
                        .putExtra("FROM_FEATURE", "DOUBLE")
                        .putExtra("FRAME_ID", 3));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
//                        finish();

//                    }
//                } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
//                    ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_STORAGE_PERMISSION);
//                } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
//                    ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
//                } else {
//
//
//                    startActivity(new Intent(Home.this, FramesLoadActivity.class)
//                            .putExtra("FROM_FEATURE", "DOUBLE")
//                            .putExtra("FRAME_ID", 3));
//                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
////                    finish();
//
//                }
            }
        });

        newFrames.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("newFrames", getScreenName());
                singleFramesClicked = true;
//                if (android.os.Build.VERSION.SDK_INT >= 32) {
//                    if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
//                        ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_STORAGE_PERMISSION);
//                    } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
//                        ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
//                    } else {

                AnalyticsLogger.logEvent(Home.this, "button_click_faceswap_single", null);

                Intent i = new Intent(Home.this, FramesLoadActivity.class);
                i.putExtra("FROM_FEATURE", "SINGLE");
                i.putExtra("FRAME_ID", 1);
                startActivity(i);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
//                        finish();

//                    }
//                } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
//                    ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_STORAGE_PERMISSION);
//                } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
//                    ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
//                } else {
//
//                    Intent i = new Intent(Home.this, FramesLoadActivity.class);
//                    i.putExtra("FROM_FEATURE", "SINGLE");
//                    i.putExtra("FRAME_ID", 1);
//                    startActivity(i);
//                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
////                    finish();
//
//                }
            }
        });

        singleText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent i = new Intent(Home.this, BlendFrames.class);
                i.putExtra("FROM_FEATURE", "SINGLE");
                i.putExtra("FRAME_ID", 1);
                startActivity(i);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);


            }
        });

        doubleText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                startActivity(new Intent(Home.this, FramesListActivity.class)
//                        .putExtra("FROM_FEATURE", "DOUBLE")
//                        .putExtra("FRAME_ID", 4));
                AnalyticsLogger.logEvent(Home.this, "button_click_blend_frames", null);

                startActivity(new Intent(Home.this, BlendFrames.class).putExtra("FROM_FEATURE", "DOUBLE").putExtra("FRAME_ID", 3));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
//                startActivity(i);


            }
        });


      /*  double_frames_card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                singleFramesClicked = false;



                startActivity(new Intent(Home.this, FramesLoadActivity.class)
                        .putExtra("FROM_FEATURE", "DOUBLE")
                        .putExtra("FRAME_ID", 3));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);





            }
        });*/

        blendText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(Home.this, BlendFrames.class).putExtra("FROM_FEATURE", "BLEND").putExtra("FRAME_ID", 2));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);

            }
        });

        blend_frames_card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("blend_frames_card", getScreenName());
                startActivity(new Intent(Home.this, BlendFrames.class).putExtra("FROM_FEATURE", "BLEND").putExtra("FRAME_ID", 2));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);


            }
        });

        single_frame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent i = new Intent(Home.this, BlendFrames.class);
                i.putExtra("FROM_FEATURE", "SINGLE");
                i.putExtra("FRAME_ID", 1);
                startActivity(i);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);


            }
        });

        blend_frame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

//                if (android.os.Build.VERSION.SDK_INT >= 32) {
//                    if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
//                        ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, PERMISSION__STORAGE_REQUEST_CODE);
//                    } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
//                        ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA_REQUEST_CODE);
//
//                    } else {
                startActivity(new Intent(Home.this, BlendFrames.class).putExtra("FROM_FEATURE", "BLEND").putExtra("FRAME_ID", 2));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
//                    }
//                } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
//                    ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE}, PERMISSION__STORAGE_REQUEST_CODE);
//                } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
//                    ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA_REQUEST_CODE);
//
//                } else {
//                    startActivity(new Intent(Home.this, BlendFrames.class).putExtra("FROM_FEATURE", "BLEND").putExtra("FRAME_ID", 2));
//                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
//                }


            }
        });

        double_frame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                startActivity(new Intent(Home.this, BlendFrames.class).putExtra("FROM_FEATURE", "DOUBLE").putExtra("FRAME_ID", 3));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
//                startActivity(i);


            }
        });

        blendLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

//                if (android.os.Build.VERSION.SDK_INT >= 32) {
//                    if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
//                        ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, PERMISSION__STORAGE_REQUEST_CODE);
//                    } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
//                        ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA_REQUEST_CODE);
//
//                    } else {
                startActivity(new Intent(Home.this, BlendFrames.class).putExtra("FROM_FEATURE", "BLEND").putExtra("FRAME_ID", 2));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
//                    }
//                } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
//                    ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE}, PERMISSION__STORAGE_REQUEST_CODE);
//                } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
//                    ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA_REQUEST_CODE);
//
//                } else {
//                    startActivity(new Intent(Home.this, BlendFrames.class).putExtra("FROM_FEATURE", "BLEND").putExtra("FRAME_ID", 2));
//                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
//                }


            }
        });

        rate_us.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!AppHelper.isRatingDone(Home.this)) {
                    startActivity(new Intent(Home.this, Rating.class));
                } else {
//                    Toast.makeText(Home.this, "Rating given.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        /*if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(Home.this, "exit", CloudDatabase.getFirebase().getAdNative());
            }
        }*/

        if (CloudDatabase.getFirebase() != null) {
            if (CloudDatabase.getFirebase().getShowNativeAdOnMainScreen() != null) {
                if (CloudDatabase.getFirebase().getShowNativeAdOnMainScreen().equals("true")) {
                    if (NativeAdManager.getInstance() != null) {
                        NativeAdManager.getInstance().showNativeAd("home", Home.this, native_in_home);
                    }
                } else {
                    native_in_home.setVisibility(View.GONE);
                }
            } else {
                native_in_home.setVisibility(View.GONE);
            }
        }

        Intent intent = getIntent();
        if (getIntent().hasExtra("froms")){
            if ("splash".equals(intent.getStringExtra("froms"))) {
//                InterstitialAdManager.getInstance().showInterstitialAd(this, "home");

                InterstitialAdManager.getInstance().showInterstitialAdSeparateCheck(this, "home", new InterstitialListener() {
                    @Override
                    public void onAdShown(String placement) {

                        Log.d("LangActivity", "✅ Ad shown for " + placement);
                        // continue flow
                    }

                    @Override
                    public void onAdNotShown(String placement, String reason) {
                        Log.d("LangActivity", "❌ Ad NOT shown for " + placement + ". Reason: " + reason);
                        if(CloudDatabase.getFirebase().isShowNativeIfInterstitialNotLoaded()) {
                            startActivity(new Intent(Home.this, FullScreenAdActivity.class));
                        }
                    }
                });

               /* if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().isOnLaunchInterstitial()) {
                    noWater();
                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                        if (waterRemoveDialogInd != null && waterRemoveDialogInd.isShowing()) {
                            waterRemoveDialogInd.dismiss();
                        }
                        AnalyticsLogger.logEvent(Home.this, "home_Interstitial_show", null);
                        InterstitialAdManagerDynamic.getInstance().showInterstitialAd(Home.this, "home");

                    }, 500); // 1 second delay
                    // InterstitialAdManagerDynamic.getInstance().showInterstitialAd(this, "home");
                }*/
            }
            /*else if ("tut".equals(intent.getStringExtra("froms"))) {
                InterstitialAdManager.getInstance().showInterstitialAd(this, "home");
               *//* if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().isInterstitialAfterTut()) {
                    // InterstitialAdManagerDynamic.getInstance().showInterstitialAd(this, "home");
                    noWater();
                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                        if (waterRemoveDialogInd != null && waterRemoveDialogInd.isShowing()) {
                            waterRemoveDialogInd.dismiss();
                        }
                        AnalyticsLogger.logEvent(Home.this, "home_Interstitial_show", null);
                        InterstitialAdManagerDynamic.getInstance().showInterstitialAd(Home.this, "home");

                    }, 500); // 1 second delay
                }*//*
            }*/
        }

    }

    private void noWater() {
        LayoutInflater inflater = getLayoutInflater();
        View alertView = inflater.inflate(R.layout.dialog_interstitial_dialog, null);
        waterRemoveDialogInd = new Dialog(Home.this);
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
    protected void onStart() {
        super.onStart();
    }

    private void setAlarm() {
        SharedPreferences prefs = getSharedPreferences("Notifications_Frame", MODE_PRIVATE);
        boolean startServ = prefs.getBoolean("STARTSERVICE", true);
        if (startServ) {
            AlarmManager alarmMgr = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
            Intent receiverIntent = new Intent(getApplicationContext(), AlarmReceiverMorn.class);
            PendingIntent alarmIntent = PendingIntent.getBroadcast(getApplicationContext(), 0, receiverIntent, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
            long nextNotificationTime = System.currentTimeMillis() + (24 * 60 * 60 * 1000);

            if (alarmMgr != null) {
                alarmMgr.setRepeating(AlarmManager.RTC_WAKEUP, nextNotificationTime, 24 * 60 * 60 * 1000, alarmIntent);
            }
            SharedPreferences.Editor editorService = getSharedPreferences("Notifications_Frame", MODE_PRIVATE).edit();
            editorService.putBoolean("STARTSERVICE", false);
            editorService.apply();
        }
    }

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

    private void creation() {
        startActivity(new Intent(Home.this, AlbumActivity.class));
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    public void moveToSingleFrames(String toTab) {
        Intent i = new Intent(Home.this, BlendFrames.class);
        i.putExtra("FROM_FEATURE", "SINGLE");
        i.putExtra("MoveTo", toTab);
        i.putExtra("FRAME_ID", 1);
        startActivity(i);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    public void moveToFaceSwapFrames(String toTab) {
        Intent i = new Intent(Home.this, FaceSwapFramesActivity.class);
        i.putExtra("FROM_FEATURE", "FACE_SWAP");
        i.putExtra("MoveTo", toTab);
        i.putExtra("FRAME_ID", 1);
        startActivity(i);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    public void moveToDoubleFrames(String toTab) {
        Intent i = new Intent(Home.this, BlendFrames.class);
        i.putExtra("FROM_FEATURE", "DOUBLE");
        i.putExtra("MoveTo", toTab);
        i.putExtra("FRAME_ID", 1);
        startActivity(i);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    public void moveToBlendFrames(String toTab) {
        Intent i = new Intent(Home.this, BlendFrames.class);
        i.putExtra("FROM_FEATURE", "BLEND");
        i.putExtra("MoveTo", toTab);
        i.putExtra("FRAME_ID", 1);
        startActivity(i);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    public boolean checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_DENIED) {
            return false;
        }

        // Permission is not granted
        return ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED;
    }

    public void requestCameraPermission() {
        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA_REQUEST_CODE);
    }

    public void requestCameraPermissionnew() {
        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
    }

    public void cancelJobs() {
        if (SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            mScheduler = (JobScheduler) getSystemService(JOB_SCHEDULER_SERVICE);
            if (mScheduler != null) {
                mScheduler.cancelAll();
                mScheduler = null;
            }
        }
    }

    private void setService(long newT) {
        if (SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            mScheduler = (JobScheduler) getSystemService(JOB_SCHEDULER_SERVICE);
            ComponentName serviceName = new ComponentName(getPackageName(), NotificationJobService.class.getName());
            JobInfo.Builder builder = new JobInfo.Builder(JOB_ID, serviceName);
            if (SDK_INT >= Build.VERSION_CODES.N) {
                PersistableBundle bundle = new PersistableBundle();
                bundle.putString("first", "true");
                JobInfo myJobInfo = builder.setMinimumLatency(newT).setRequiredNetworkType(JobInfo.NETWORK_TYPE_ANY).setExtras(bundle).build();
                mScheduler.schedule(myJobInfo);
            } else {
                PersistableBundle bundle = new PersistableBundle();
                bundle.putString("first", "true");
                JobInfo myJobInfo = builder.setMinimumLatency(newT).setRequiredNetworkType(JobInfo.NETWORK_TYPE_ANY).setExtras(bundle).build();
                mScheduler.schedule(myJobInfo);
            }
        }
    }

    private void openFeedback() {
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(this);
        alertDialog.setTitle("App Feedback");
        alertDialog.setMessage("Please give us your feedback we will improve ");
        alertDialog.setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                //  CommonMethods.getInstance().ratingDone(Home.this);
                // rating_layout.setVisibility(View.GONE);
                Intent intent = new Intent(Intent.ACTION_VIEW);
                Uri data = Uri.parse("mailto:siriramisetty1255@gmail.com?subject= Nature Photo Frames Feedback ");
                intent.setData(data);
                PackageManager packageManager = getPackageManager();
                if (intent.resolveActivity(packageManager) != null) {
                    startActivity(intent);
                }
            }
        });
        alertDialog.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        alertDialog.show();
    }

    private void ratingPlaystore() {
        //   CommonMethods.getInstance().ratingDone(Home.this);
        //rating_layout.setVisibility(View.GONE);
        Intent ratingIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + getPackageName()));
        startActivity(ratingIntent);
    }

    @Override
    public void onBackPressed() {
//        super.onBackPressed();
//        startActivityForResult(new Intent(Home.this, ExitAppActivity.class), 1024);
//        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
//        startActivity(new Intent(Home.this, ExitAppActivity.class));

        if (dLayout.isDrawerOpen(GravityCompat.START)) {
            dLayout.closeDrawer(GravityCompat.START);
        } else {
            showBottomSheetDialog();
            AnalyticsLogger.logEvent(Home.this, "navigation_back_home", null);

        }

    }

    private void showpurchaseDialog() {
       /* Intent intent = new Intent(this, ExitNewActivity.class);
        startActivity(intent);*/
        if (!isFinishing()) {
            final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
            bottomSheetDialog.setContentView(R.layout.pro_sheet);
            bottomSheetDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

            TextView price_month = bottomSheetDialog.findViewById(R.id.price_month);
            CardView subscribe_now = bottomSheetDialog.findViewById(R.id.subscribe_now);
            TextView remind_meLater = bottomSheetDialog.findViewById(R.id.remind_meLater);
            // Button cancel = bottomSheetDialog.findViewById(R.id.sheet_cancel);
            subscribe_now.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    continueBilling();
                }
            });

            if (ProductPrice.getProductPrice() != null) {
                if (ProductPrice.getProductPrice().getWeekprice() != null) {
                    price_month.setText(ProductPrice.getProductPrice().getWeekprice());
                }
            }
            remind_meLater.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    bottomSheetDialog.dismiss();
                }
            });


            bottomSheetDialog.show();

        }
    }

    private void showBottomSheetDialog() {
       /* Intent intent = new Intent(this, ExitNewActivity.class);
        startActivity(intent);*/
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        bottomSheetDialog.setContentView(R.layout.bottom_sheet_dialog_layout);


        Button exit = bottomSheetDialog.findViewById(R.id.sheet_exit);
        Button cancel = bottomSheetDialog.findViewById(R.id.sheet_cancel);
        FrameLayout adAtExitSheet = bottomSheetDialog.findViewById(R.id.adAtExitSheet);

        exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                bottomSheetDialog.dismiss();
                //Home.super.onBackPressed();
                AnalyticsHelper.trackClick("exit", getScreenName());
                finishAffinity();
            }
        });
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("cancel", getScreenName());
                bottomSheetDialog.dismiss();
            }
        });

        bottomSheetDialog.show();

        if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            CustomNative.loadNativeAd(this, adAtExitSheet, getResources().getString(R.string.home_back));
//            NativeAdManager.getInstance().showNativeAd("exit", Home.this, adAtExitSheet);
        } else {
            adAtExitSheet.setVisibility(View.GONE);
        }

    }

    public void openLang(View view) {
        startActivity(new Intent(Home.this, LanguageActivity.class));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
//        getMenuInflater().inflate(R.menu.home_menu, menu);
        return true;
    }

    public void createList(CategoryBean categoryBean) {
//        ArrayList<String> subCategoryList = new ArrayList<>();

        int c = Integer.parseInt(categoryBean.getCount());
        occasionFramesList.clear();
        for (int i = 1; i <= c; i++) {
            occasionFramesList.add(categoryBean.getPath() + categoryBean.getName() + "_" + i + ".png");
        }
        CloudDatabase.getFirebase().setOccasionName(categoryBean.getName());
        String orientation = categoryBean.getOrientation();
        String b = "";

        if (orientation.equals("portrait")) {
            b = "OCCASION";
        } else {
            b = "";
        }

        if (occasionFramesList.size() > 0) {
            startActivity(new Intent(Home.this, FramesListActivity.class).putExtra("FROM_FEATURE", b).putExtra("FRAME_ID", 6).putExtra("TITLE", categoryBean.getHeader()));
        }
    }

    public boolean checkStoragePermission() {
        int result = ContextCompat.checkSelfPermission(this, READ_EXTERNAL_STORAGE);
        int result1 = ContextCompat.checkSelfPermission(this, WRITE_EXTERNAL_STORAGE);
        return result == PackageManager.PERMISSION_GRANTED && result1 == PackageManager.PERMISSION_GRANTED;
    }

    public void requestStoragePermission(int tag) {
        if (tag == 0)
            ActivityCompat.requestPermissions(this, new String[]{READ_EXTERNAL_STORAGE, WRITE_EXTERNAL_STORAGE}, PERMISSION__STORAGE_REQUEST_CODE);
        else
            ActivityCompat.requestPermissions(this, new String[]{READ_EXTERNAL_STORAGE, WRITE_EXTERNAL_STORAGE}, PERMISSION_COLLAGE_EDITOR);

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
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(this,
                            new String[]{Manifest.permission.CAMERA},
                            REQUEST_CAMERA_PERMISSION);
                }
            } else {
                showStoragePermisionDialognew();

            }
        }
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                //openGallery();
                if (singleFramesClicked) {

                    Intent i = new Intent(Home.this, FramesLoadActivity.class);
                    i.putExtra("FROM_FEATURE", "SINGLE");
                    i.putExtra("FRAME_ID", 1);
                    startActivity(i);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
//                    finish();
                } else {

                    startActivity(new Intent(Home.this, FramesLoadActivity.class)
                            .putExtra("FROM_FEATURE", "DOUBLE")
                            .putExtra("FRAME_ID", 3));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
//                    finish();
                }

            } else {
                showPermisionDialognew1();
            }
        }

        if (requestCode == PERMISSION__STORAGE_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA_REQUEST_CODE);
                }
            } else {
                showStoragePermisionDialog();

            }
        }
        if (requestCode == PERMISSION_CAMERA_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                //openGallery();
                startActivity(new Intent(Home.this, BlendFrames.class).putExtra("FROM_FEATURE", "BLEND").putExtra("FRAME_ID", 2));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);




               /* NotificationChannel channel = null;
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    channel = new NotificationChannel("My Notification", "My Notification", NotificationManager.IMPORTANCE_DEFAULT);
                    NotificationManager manager = getSystemService(NotificationManager.class);
                    manager.createNotificationChannel(channel);
                }*/

                /*NotificationChannel channel = null;
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    channel = new NotificationChannel("Nature Frames Notify", "Nature Frames Notify", NotificationManager.IMPORTANCE_DEFAULT);
                    NotificationManager manager = getSystemService(NotificationManager.class);
                    manager.createNotificationChannel(channel);
                }*/


            } else {
                showPermisionDialog1();
            }
        }
        if (requestCode == STORAGE_PERMISSION_CREATIONS) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                creation();
            } else {
                Toast.makeText(Home.this, getString(R.string.Gallery_permission_denied), Toast.LENGTH_SHORT).show();
            }
        }



        /*switch (requestCode) {
            case PERMISSION__STORAGE_REQUEST_CODE:
                if (grantResults.length > 0) {
                    boolean readAccepted = grantResults[0] == PackageManager.PERMISSION_GRANTED;
                    boolean writeAccepted = grantResults[1] == PackageManager.PERMISSION_GRANTED;
                    if (readAccepted && writeAccepted) {
                        //  setupViewPager(designViewpager);
//                        initializeView();
                        if (!checkCameraPermission()) {
                            requestCameraPermission();

                        }
                    } else {

                        showStoragePermisionDialog();
                    }

                }
                break;

            case PERMISSION_CAMERA_REQUEST_CODE:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                } else {
                    showPermisionDialog1();
                }
                break;
        }*/
    }

    private void showStoragePermisionDialog() {
        android.app.AlertDialog.Builder dialog = new android.app.AlertDialog.Builder(this);
        dialog.setMessage(getString(R.string.permission_request_msg));
        dialog.setTitle(getString(R.string.permission_request));
        dialog.setCancelable(false);
        dialog.setPositiveButton(getString(R.string.ok), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
//                        requestStoragePermission(0);
                if (android.os.Build.VERSION.SDK_INT >= 32) {
                    if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, PERMISSION__STORAGE_REQUEST_CODE);
                    }
                } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE}, PERMISSION__STORAGE_REQUEST_CODE);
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

    private void showStoragePermisionDialognew() {
        android.app.AlertDialog.Builder dialog = new android.app.AlertDialog.Builder(this);
        dialog.setMessage(getString(R.string.permission_request_msg));
        dialog.setTitle(getString(R.string.permission_request));
        dialog.setCancelable(false);
        dialog.setPositiveButton(getString(R.string.ok), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
//                        requestStoragePermission(0);
                if (android.os.Build.VERSION.SDK_INT >= 32) {
                    if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_STORAGE_PERMISSION);
                    }
                } else if (ContextCompat.checkSelfPermission(Home.this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(Home.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_STORAGE_PERMISSION);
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
        dialog.setPositiveButton(getString(R.string.ok), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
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

    public void showPermisionDialognew1() {
        android.app.AlertDialog.Builder dialog = new android.app.AlertDialog.Builder(this);
        dialog.setMessage(getString(R.string.permission_request_msg));
        dialog.setTitle(R.string.permission_request);
        dialog.setCancelable(false);
        dialog.setPositiveButton(getString(R.string.ok), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                if (!checkCameraPermission()) {
                    requestCameraPermissionnew();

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

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1) {
            if (resultCode == Activity.RESULT_OK) {
                String result = data.getStringExtra("language");
                this.recreate();
            }
            if (resultCode == Activity.RESULT_CANCELED) {
                // Write your code if there's no result
            }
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

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.creationss) {
            AnalyticsHelper.trackClick("creationss", getScreenName());
            startActivity(new Intent(Home.this, AlbumActivity.class));
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);

            AnalyticsLogger.logEvent(Home.this, "button_click_my_creations", null);
        } else if (itemId == R.id.change_lng) {
            AnalyticsHelper.trackClick("change_lng", getScreenName());
            Intent intent = new Intent(Home.this, LanguageSelectionActivity.class);
            intent.putExtra("isFrom", "homeScreen");
            startActivityForResult(intent, 1);
            // startActivityForResult(new Intent(Home.this, LanguageActivity.class), 1);
            AnalyticsLogger.logEvent(Home.this, "button_click_language_settings", null);

        } else if (itemId == R.id.rateus) {
            if (CommonMethods.getInstance() != null) {
                CommonMethods.getInstance().setSkipAppOpenOnce(true); // reset after skipping
            }
            AnalyticsHelper.trackClick("rateus", getScreenName());
            AnalyticsLogger.logEvent(Home.this, "button_click_rate_us", null);
            Intent ratingIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=" + getPackageName()));
            startActivity(ratingIntent);


        } else if (itemId == R.id.ourapps) {
            if (CommonMethods.getInstance() != null) {
                CommonMethods.getInstance().setSkipAppOpenOnce(true); // reset after skipping
            }
            AnalyticsHelper.trackClick("ourapps", getScreenName());
             AnalyticsLogger.logEvent(Home.this, "button_click_our_apps", null);

            Intent ratingIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/developer?id=Blackhash+Technologies&hl=en"));
            startActivity(ratingIntent);

        } else if (itemId == R.id.share_nav) {
            AnalyticsHelper.trackClick("share_nav", getScreenName());
            AnalyticsLogger.logEvent(Home.this, "button_click_share_app", null);
            String sAux = "Hey, you want to make beautiful frames, then try this app and make awesome photo frames.\n" + getString(R.string.app_name) + ": \n";
            sAux = sAux + "https://play.google.com/store/apps/details?id=" + getApplicationContext().getPackageName();

            Intent i = new Intent("android.intent.action.SEND");
            i.setType("text/plain");
            i.putExtra(android.content.Intent.EXTRA_TEXT, sAux);
           // startActivity(Intent.createChooser(i, "choose one"));
            if (shareLauncher!=null){
                if (CommonMethods.getInstance() != null) {
                    CommonMethods.getInstance().setSkipAppOpenOnce(true); // reset after skipping
                }

                // startActivity(Intent.createChooser(sharingIntent, "Share Image"));
                shareLauncher.launch(Intent.createChooser(i, "choose one"));
            }


        }


        dLayout.closeDrawer(GravityCompat.START);

        return true;
    }

    public void continueBilling() {
        if (subcriptionServices != null) {
            subcriptionServices.getBillingConnection(Home.this, "weekly_sub_id");
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        Glide.with(this).pauseRequests();

    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Glide.with(this).resumeRequests();
    }

    @Override
//    protected void onDestroy() {
//        super.onDestroy();
//        Glide.get(this).clearMemory();
//        new Thread(() -> Glide.get(this).clearDiskCache()).start();
//    }
    protected void onDestroy() {
        super.onDestroy();

        // Post to the main looper so it runs after teardown
        new Handler(Looper.getMainLooper()).post(() -> Glide.get(this).clearMemory());
        new Thread(() -> Glide.get(this).clearDiskCache()).start();
    }
    @Override
    public void onLowMemory() {
        super.onLowMemory();
        Glide.get(this).clearMemory();
    }

    @Override
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        Glide.get(this).trimMemory(level);  // more fine-grained control
    }

}
