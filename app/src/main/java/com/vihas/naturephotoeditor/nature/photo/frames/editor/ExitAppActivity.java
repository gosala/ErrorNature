package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;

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

import java.util.ArrayList;
import java.util.List;

public class ExitAppActivity extends BaseActivity {

    Button cancel, exit;

    private NativeAd nativeAd;
    LinearLayout nonIndianApps, indianApps;
    ImageView ind_one, ind_two, ind_three, ind_four;
    ImageView non_ind_one, non_ind_two, non_ind_three, non_ind_four,home_act;
//    private NativeAd fbNativeAd;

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
        setContentView(R.layout.activity_exit_app);
//        hideSystemUI();
        // Hide status bar


//        AppHelper.displayFBAD(ExitAppActivity.this);

       // getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);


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
        home_act=findViewById(R.id.home_back);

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
                Glide.with(ExitAppActivity.this).load(CloudDatabase.getFirebase().getIndOurApp1icon())
                        .placeholder(R.drawable.loading)
                        .into(ind_one);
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
                Glide.with(ExitAppActivity.this).load(CloudDatabase.getFirebase().getIndOurApp2icon())
                        .placeholder(R.drawable.loading)
                        .into(ind_two);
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
                Glide.with(ExitAppActivity.this).load(CloudDatabase.getFirebase().getIndOurApp3icon())
                        .placeholder(R.drawable.loading)
                        .into(ind_three);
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
                Glide.with(ExitAppActivity.this).load(CloudDatabase.getFirebase().getIndOurApp4icon())
                        .placeholder(R.drawable.loading)
                        .into(ind_four);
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
                Glide.with(ExitAppActivity.this).load(CloudDatabase.getFirebase().getNonIndOurApp1icon())
                        .placeholder(R.drawable.loading)
                        .into(non_ind_one);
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
                Glide.with(ExitAppActivity.this).load(CloudDatabase.getFirebase().getNonIndOurApp2icon())
                        .placeholder(R.drawable.loading)
                        .into(non_ind_two);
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
                Glide.with(ExitAppActivity.this).load(CloudDatabase.getFirebase().getNonIndOurApp3icon())
                        .placeholder(R.drawable.loading)
                        .into(non_ind_three);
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
                Glide.with(ExitAppActivity.this).load(CloudDatabase.getFirebase().getNonIndOurApp4icon())
                        .placeholder(R.drawable.loading)
                        .into(non_ind_four);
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

        cancel = findViewById(R.id.cancel);
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
//        rate = findViewById(R.id.rate_exit);
        exit = findViewById(R.id.exit_exit);

        /*rate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rateUs();
            }
        });*/
        exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
                finishAffinity();
            }
        });
        home_act.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ExitAppActivity.this, Home.class);
                intent.putExtra("fromSave", "true");
                startActivity(intent);
                onBackPressed();
            }
        });

        if (CloudDatabase.getFirebase().getShowNative() != null) {
            if (CloudDatabase.getFirebase().getShowNative().equals("true")) {
                if (CloudDatabase.getFirebase().getAdRotationPolicyNative() != null &&
                        CloudDatabase.getFirebase().getNativeOnlyGoogle() != null &&
                        CloudDatabase.getFirebase().getNativeOnlyFB() != null) {
                    if (CloudDatabase.getFirebase().getAdRotationPolicyNative().equals("true")) {
                        if (CloudDatabase.getFirebase().isFbNative()) {
                            CloudDatabase.getFirebase().setFbNative(false);
//                            loadNativeFBAd();
                        } else {
                            CloudDatabase.getFirebase().setFbNative(true);
                            //loadUnifiedNativeAD();
                        }
                    } else if (CloudDatabase.getFirebase().getNativeOnlyFB().equals("true")) {
//                        loadNativeFBAd();
                    } else if (CloudDatabase.getFirebase().getNativeOnlyGoogle().equals("true")) {
                        //loadUnifiedNativeAD();
                    }
                }
            }
        }

    }



/*    private void loadUnifiedNativeAD() {
//        AdLoader.Builder builder = new AdLoader.Builder(this, "ca-app-pub-3940256099942544/2247696110");
        if (CloudDatabase.getFirebase()!=null){
            if (CloudDatabase.getFirebase().getAdNative()!=null){
                if (!CloudDatabase.getFirebase().getAdNative().equals("")){

                    AdLoader.Builder builder = new AdLoader.Builder(this, CloudDatabase.getFirebase().getAdNative());
                    builder.forNativeAd(
                            new NativeAd.OnNativeAdLoadedListener() {
                                // OnLoadedListener implementation.
                                @Override
                                public void onNativeAdLoaded(NativeAd nativeAd) {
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
                                    if (ExitAppActivity.this.nativeAd != null) {
                                        ExitAppActivity.this.nativeAd.destroy();
                                    }
                                    ExitAppActivity.this.nativeAd = nativeAd;
                                    FrameLayout frameLayout = findViewById(R.id.adAtExit);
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

    private void rateUs() {
        if(!AppHelper.isRatingDone(ExitAppActivity.this)){
            AppHelper.rateOurAPP(ExitAppActivity.this);
        }
//        finish();
    }


    @Override
    public void onBackPressed() {
        super.onBackPressed();
    }
}
