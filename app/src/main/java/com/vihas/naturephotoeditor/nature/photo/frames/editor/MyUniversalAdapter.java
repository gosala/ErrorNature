package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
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
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.CustomNative;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods.returnElevenPath;

public class MyUniversalAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private NativeAd nativeAdUn;
    private static final int TYPE_NATIVE_FB = 10518;
    static final int NATIVE_UnifiedNativeAd = 10519;
    private static final int GOODTIME_VIEW_TYPE = 1;
    private static final int HOLIDAY_VIEW_TYPE = 2;
    private static final int STRING = 404;

    private String fromFeature;
    int FrameType = 0;

    private final Context mContext;

    private final List<Object> mRecyclerViewItems;

    public MyUniversalAdapter(Context mContext,String fromFeature, List<Object> mRecyclerViewItems) {
        this.mContext = mContext;
        this.mRecyclerViewItems = mRecyclerViewItems;
        this.fromFeature = fromFeature;
    }

    @Override
    public int getItemCount() {
        return mRecyclerViewItems.size();
    }

    @Override
    public int getItemViewType(int position) {

        Object recyclerViewItem = mRecyclerViewItems.get(position);
        if (recyclerViewItem instanceof String) {
            return STRING;
        } else if (recyclerViewItem instanceof NativeAd) {
            return NATIVE_UnifiedNativeAd;
        }

        return GOODTIME_VIEW_TYPE;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {

            case NATIVE_UnifiedNativeAd:
                View unifiedNativeLayoutView = LayoutInflater.from(
                        parent.getContext()).inflate(R.layout.ad_unified_recycle,
                        parent, false);
                return new UnifiedNativeAdViewHolder(unifiedNativeLayoutView);

            case TYPE_NATIVE_FB:
//                NativeAdLayout inflatedView = (NativeAdLayout) LayoutInflater.from(mContext)
//                        .inflate(R.layout.native_ad_unit, parent, false);
//                return new AdHolder(inflatedView);

            case STRING:
            default:
                if(fromFeature.equals("OCCASION")){
                    View menuItemLayoutView2 = LayoutInflater.from(parent.getContext()).inflate(
                            R.layout.occasion_item, parent, false);
                    return new StringViewHolder(menuItemLayoutView2);
                }else {
                    View menuItemLayoutView2 = LayoutInflater.from(parent.getContext()).inflate(
                            R.layout.single_string_item, parent, false);
                    return new StringViewHolder(menuItemLayoutView2);
                }

        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, final int position) {
        int viewType = getItemViewType(position);
        switch (viewType) {
            case NATIVE_UnifiedNativeAd:
                NativeAd nativeAd = (NativeAd) mRecyclerViewItems.get(position);
                populateNativeAdView(nativeAd, ((UnifiedNativeAdViewHolder) holder).getAdView());
                break;
            case TYPE_NATIVE_FB:
//                com.facebook.ads.NativeAd ad;
////                    ad = sObj.mNativeAdsManager.nextNativeAd();
//                ad = (com.facebook.ads.NativeAd) mRecyclerViewItems.get(position);
//                ;
//                AdHolder adHolder = (AdHolder) holder;
//                adHolder.adChoicesContainer.removeAllViews();
//
//                if (ad != null) {
//
//                    adHolder.tvAdTitle.setText(ad.getAdvertiserName());
//                    adHolder.tvAdBody.setText(ad.getAdBodyText());
//                    adHolder.tvAdSocialContext.setText(ad.getAdSocialContext());
////                    adHolder.tvAdSponsoredLabel.setText(R.string.sponsored);
//                    adHolder.btnAdCallToAction.setText(ad.getAdCallToAction());
//                    adHolder.btnAdCallToAction.setVisibility(
//                            ad.hasCallToAction() ? View.VISIBLE : View.INVISIBLE);
//                    AdOptionsView adOptionsView =
//                            new AdOptionsView(mContext, ad, adHolder.nativeAdLayout);
//                    adHolder.adChoicesContainer.addView(adOptionsView, 0);
//
//                    List<View> clickableViews = new ArrayList<>();
//                    clickableViews.add(adHolder.ivAdIcon);
//                    clickableViews.add(adHolder.mvAdMedia);
//                    clickableViews.add(adHolder.btnAdCallToAction);
//                    ad.registerViewForInteraction(
//                            adHolder.nativeAdLayout,
//                            adHolder.mvAdMedia,
//                            adHolder.ivAdIcon,
//                            clickableViews);
//                }
//                break;

            case STRING:

            default:
                final StringViewHolder stringViewHolder = (StringViewHolder) holder;
                String holidayItem1 = (String) mRecyclerViewItems.get(position);
                String pos = (String) mRecyclerViewItems.get(position);

//                stringViewHolder.myString.setText(Html.fromHtml(holidayItem1));

//                Glide.with(mContext).load(getImage(mRecyclerViewItems.get(position).toString())).into(stringViewHolder.img);

                final String img1 = mRecyclerViewItems.get(position).toString();
                Animation a = AnimationUtils.loadAnimation(mContext, R.anim.scale_up);

                if (img1.contains("promo_")) {

                    stringViewHolder.download_icon.setVisibility(View.GONE);
                    Glide.with(mContext).load(img1)
                            .placeholder(R.drawable.loading)
//                            .error(R.drawable.double_1)
                            .into(stringViewHolder.img);

                } else if (img1.contains("https")) {
                    String[] paths = img1.split("/");

                    File mediaStorageDir = null;
                    mediaStorageDir = new File(returnElevenPath( mContext.getApplicationContext().getPackageName()
                            + "/Files/" + paths[paths.length - 1]));

                    if (!mediaStorageDir.exists()) {
                        stringViewHolder.download_icon.setVisibility(View.VISIBLE);
                    } else {
                        stringViewHolder.download_icon.setVisibility(View.GONE);
                    }


                    if(fromFeature.equals("OCCASION")){
                        Glide.with(mContext).load(img1)
                                .placeholder(R.drawable.loading_verticle)
                                .into(stringViewHolder.img);
                         /* Picasso
                                .get()
                                .load(img1)
                                .resize(720, 0)
                                .onlyScaleDown()
                                .placeholder(R.drawable.loading_verticle)
                                .into(stringViewHolder.img);*/
                    }else{
                        Glide.with(mContext).load(img1)
                                .placeholder(R.drawable.loading)
                                .into(stringViewHolder.img);

                          /* Picasso
                                .get()
                                .load(img1)
                                .resize(720, 0)
                                .onlyScaleDown()
                                .placeholder(R.drawable.loading)
                                .into(stringViewHolder.img);*/
                    }

                    if (img1.contains("single")) {
                        FrameType = 1;

                    } else if (img1.contains("double")) {
                        FrameType = 2;


                    } else if (img1.contains("triple")) {
                        FrameType = 3;


                    } else if (img1.contains("greetings")) {
                        FrameType = 4;

                    }


                } else {
                    stringViewHolder.download_icon.setVisibility(View.GONE);
                    Glide.with(mContext)
                            .load(getImage(mRecyclerViewItems.get(position).toString()))
//                            .placeholder(R.drawable.loadimg)
                            .into(stringViewHolder.img);
                }

                if (img1.contains(mContext.getString(R.string.app_name))) {
                    Glide.with(mContext)
                            .load(img1)
//                            .placeholder(R.drawable.loadimg)
                            .into(stringViewHolder.img);
                   /* Picasso
                            .get()
                            .load(img1)
                            .resize(720, 0)
                            .onlyScaleDown()
                            .into(stringViewHolder.img);*/

                    stringViewHolder.share_icon.setVisibility(View.VISIBLE);
                    stringViewHolder.delete_icon.setVisibility(View.VISIBLE);
                }

                stringViewHolder.img.startAnimation(a);


                stringViewHolder.img.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (!img1.contains(mContext.getString(R.string.app_name))) {
                            String[] paths = img1.split("/");
                            File mediaStorageDir = null;
                            mediaStorageDir = new File(returnElevenPath( mContext.getApplicationContext().getPackageName()
                                    + "/Files/" + paths[paths.length - 1]));


                            if (img1.contains("promo_")) {
                                if (img1.equals(CloudDatabase.getFirebase().getPromoImgSingle())) {
                                    mContext.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(CloudDatabase.getFirebase().getPromoUrlSingle())));
                                }else if (img1.equals(CloudDatabase.getFirebase().getPromoImgDouble())) {
                                    mContext.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(CloudDatabase.getFirebase().getPromoUrlDouble())));
                                }else if (img1.equals(CloudDatabase.getFirebase().getPromoImgBlend())) {
                                    mContext.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(CloudDatabase.getFirebase().getPromoUrlBlend())));
                                }

                            } else if (img1.contains("https")) {
                                if (!mediaStorageDir.exists()) {

                                    showDownLoadDialog(img1, stringViewHolder, position);

//                                    Toast.makeText(mContext, "Neeed to download the iamge", Toast.LENGTH_LONG).show();
                                } else {
                                    if(fromFeature.equals("OCCASION")){
                                        mContext.startActivity(new Intent(mContext, OccationEdit.class)
                                                .putExtra("POSITION", position)
                                                .putExtra("NAME", mRecyclerViewItems.get(position).toString()));
                                    }else{
                                        mContext.startActivity(new Intent(mContext, EditScreen.class)
                                                .putExtra("POSITION", position)
                                                .putExtra("NAME", mRecyclerViewItems.get(position).toString()));
                                    }
                                }
                            } else {
                                mContext.startActivity(new Intent(mContext, EditScreen.class)
                                        .putExtra("POSITION", position)
                                        .putExtra("NAME", mRecyclerViewItems.get(position).toString()));
                            }
                        }
//                        Bundle bundle = new Bundle();
//                        bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, ""+position);
//                        bundle.putString("Activity", "FramesList");
//                        if (mFirebaseAnalytics != null)
//                            mFirebaseAnalytics.logEvent("Nature_Frames", bundle);
                    }
                });


                stringViewHolder.download_icon.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        showDownLoadDialog(img1, stringViewHolder, position);
//                        //perform download
//                        android.app.AlertDialog.Builder dialogPermision = new android.app.AlertDialog.Builder(mContext);
//                        dialogPermision.setMessage(R.string.download_msg);
//                        dialogPermision.setTitle(R.string.require_attention);
//                        dialogPermision.setPositiveButton(R.string.ok,
//                                new DialogInterface.OnClickListener() {
//                                    public void onClick(DialogInterface dialogPermision,
//                                                        int which) {
//                                        LayoutInflater inflater = ((Activity) mContext).getLayoutInflater();
//                                        View alertView = inflater.inflate(R.layout.download_dialog, null);
//
//                                        final Dialog dialog = new AlertDialog.Builder(mContext)
//                                                .setView(alertView)
//                                                .create();
//                                        dialog.show();
//
//                                        Glide.with(mContext)
//                                                .asBitmap()
//                                                .load(img1)
//                                                .into(new CustomTarget<Bitmap>() {
//                                                    @Override
//                                                    public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
//                                                        saveBitMap(resource, img1);
//                                                        stringViewHolder.download_icon.setVisibility(View.GONE);
//                                                        final Handler handler = new Handler();
//                                                        handler.postDelayed(new Runnable() {
//                                                            @Override
//                                                            public void run() {
//                                                                dialog.dismiss();
//                                                                setAnimation(stringViewHolder.img, position);
//                                                                AppHelper.displayFBAD(mContext);
//                                                            }
//                                                        }, 1000);
//                                                    }
//
//                                                    @Override
//                                                    public void onLoadCleared(@Nullable Drawable placeholder) {
//                                                    }
//                                                });
//                                    }
//                                });
//                        dialogPermision.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() {
//                            @Override
//                            public void onClick(DialogInterface dialogPermision, int which) {
//                                dialogPermision.dismiss();
//                            }
//                        });
//                        android.app.AlertDialog alertDialog = dialogPermision.create();
//                        alertDialog.show();

//                        imageDownload image = new imageDownload(mContext);
//                        image.execute(img1);


                    }
                });

                stringViewHolder.share_icon.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        shareImage(img1);
                    }
                });
                stringViewHolder.delete_icon.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        deleteImage(img1, position);
                    }
                });
                break;
        }

    }

    private void showDownLoadDialog(final String img, final StringViewHolder stringViewHolder1, final int position1) {

        android.app.AlertDialog.Builder dialogPermision = new android.app.AlertDialog.Builder(mContext);
        dialogPermision.setCancelable(false);
        dialogPermision.setMessage(R.string.download_msg);
        dialogPermision.setTitle(R.string.require_attention);
        dialogPermision.setPositiveButton(R.string.ok,
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialogPermision,
                                        int which) {
                        LayoutInflater inflater = ((Activity) mContext).getLayoutInflater();
                        View alertView = inflater.inflate(R.layout.download_dialog, null);

                        if (CloudDatabase.getFirebase().getNativeAdOnDownloadDailog() != null) {
                            if (CloudDatabase.getFirebase().getNativeAdOnDownloadDailog().equals("true")) {
                                loadUnifiedNativeAD(alertView);
//                                CustomNative.loadNativeAd(mContext, alertView);
                            }
                        }

                        final Dialog dialog = new AlertDialog.Builder(mContext)
                                .setView(alertView)
                                .create();
                        dialog.show();
                        dialog.setCancelable(false);

                        Glide.with(mContext)
                                .asBitmap()
                                .load(img)
                                .into(new CustomTarget<Bitmap>() {
                                    @Override
                                    public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                                        saveBitMap(resource, img);
                                        stringViewHolder1.download_icon.setVisibility(View.GONE);
                                        int delay = 2000;
                                        if (CloudDatabase.getFirebase().getDownloadDialogDelay() != null) {
                                            delay = Integer.parseInt(CloudDatabase.getFirebase().getDownloadDialogDelay());
                                        }
                                        final Handler handler = new Handler();
                                        handler.postDelayed(new Runnable() {
                                            @Override
                                            public void run() {
                                                if(!((Activity) mContext).isFinishing() && dialog!=null) {
                                                    if (dialog.isShowing()) {
                                                        dialog.dismiss();
                                                    }
                                                }
                                                setAnimation(stringViewHolder1.img, position1);
                                                if (CloudDatabase.getFirebase().getInterstitialAfterDownloadExp() != null) {
                                                    if (CloudDatabase.getFirebase().getInterstitialAfterDownloadExp().equals("true")) {
//                                                        AppHelper.displaAMInterstitial(mContext);
                                                    }
                                                }

                                            }
                                        }, delay);
                                    }

                                    @Override
                                    public void onLoadCleared(@Nullable Drawable placeholder) {
                                    }
                                });
                    }
                });
        dialogPermision.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogPermision, int which) {
                dialogPermision.dismiss();
            }
        });
        android.app.AlertDialog alertDialog = dialogPermision.create();
        alertDialog.show();
    }

    private void loadUnifiedNativeAD(final View alertView1) {
        String adUnitId;
//        AdLoader.Builder builder = new AdLoader.Builder(this, "ca-app-pub-3940256099942544/2247696110");

        if (CloudDatabase.getFirebase()!=null) {
            if (CloudDatabase.getFirebase().getAdNative() != null) {
                adUnitId = mContext.getResources().getString(R.string.download_img);
                AdLoader.Builder builder = new AdLoader.Builder(mContext, adUnitId);
                builder.forNativeAd(
                        new NativeAd.OnNativeAdLoadedListener() {
                            // OnLoadedListener implementation.
                            @Override
                            public void onNativeAdLoaded(NativeAd nativeAd) {
                                // currentAdIndex = 0;
                                // If this callback occurs after the activity is destroyed, you must call
                                // destroy and return or you may get a memory leak.
                                boolean isDestroyed = false;
                        /*if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
                            isDestroyed = isDestroyed();
                        }*/
                                if (isDestroyed || ((Activity) mContext).isFinishing() || ((Activity) mContext).isChangingConfigurations()) {
                                    nativeAd.destroy();
                                    return;
                                }
                                // You must call destroy on old ads when you are done with them,
                                // otherwise you will have a memory leak.
                                if (nativeAdUn != null) {
                                    nativeAdUn.destroy();
                                }
                                nativeAdUn = nativeAd;
                                FrameLayout frameLayout = alertView1.findViewById(R.id.adAtDownLoad);
                                NativeAdView adView =
                                        (NativeAdView) ((Activity) mContext).getLayoutInflater().inflate(R.layout.unified_ad, null);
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

    public static void populateUnifiedNativeAdView(NativeAd nativeAd, NativeAdView adView) {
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
            adView.getBodyView().setVisibility(View.INVISIBLE);
        } else {
            adView.getBodyView().setVisibility(View.VISIBLE);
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
            adView.getPriceView().setVisibility(View.INVISIBLE);
        } else {
            adView.getPriceView().setVisibility(View.VISIBLE);
            ((TextView) adView.getPriceView()).setText(nativeAd.getPrice());
        }

        if (nativeAd.getStore() == null) {
            adView.getStoreView().setVisibility(View.INVISIBLE);
        } else {
            adView.getStoreView().setVisibility(View.VISIBLE);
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

    private void editImgAler() {

    }

    private void shareImage(String img1) {
        mContext.startActivity(new Intent(mContext, ShareFrame.class)
                .putExtra("SAVED_IMG", img1));

//        Intent i = new Intent("android.intent.action.SEND");
//        i.setType("image/*");
//        String sAux = "" + mContext.getString(R.string.app_name) + ": \n";
//        sAux = sAux + "https://play.google.com/store/apps/details?id=" + mContext.getApplicationContext().getPackageName();
//        i.putExtra(Intent.EXTRA_TEXT, sAux);
//        i.putExtra("android.intent.extra.STREAM", Uri.parse(img1));
//        mContext.startActivity(Intent.createChooser(i, mContext.getString(R.string.share)));
    }

    private void deleteImage(final String img1, final int positon1) {

        android.app.AlertDialog.Builder alertDialog = new android.app.AlertDialog.Builder(mContext);
        alertDialog.setCancelable(false);
        alertDialog.setTitle("Confirm Delete...");

        alertDialog.setMessage("Are you sure you want delete the image form album");

        alertDialog.setIcon(R.drawable.ic_baseline_delete_outline_24);

        alertDialog.setPositiveButton("YES", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {

                deleteImageItem(img1, positon1);

            }
        });

        alertDialog.setNegativeButton("NO", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {

                dialog.cancel();

            }
        });

        if (mContext != null) {
            alertDialog.show();
        }

    }

    private void deleteImageItem(String img1, int position) {
        File fdelete = new File(img1);
        if (fdelete.exists()) {
            if (fdelete.delete()) {
                System.out.println("file Deleted :" + img1);
            } else {
                System.out.println("file not Deleted :" + img1);
            }
        }
        mRecyclerViewItems.remove(position);
        notifyDataSetChanged();
        if (mRecyclerViewItems.size() == 0 && mContext != null) {
            ((Activity) mContext).finish();
        }
    }

    private void saveBitMap(Bitmap resource, String path) {


        Bitmap r = resource;
        String p = path;

        File pictureFile = getOutputMediaFile(p);
        if (pictureFile == null) {

            return;
        }
        try {
            FileOutputStream fos = new FileOutputStream(pictureFile);
            r.compress(Bitmap.CompressFormat.PNG, 90, fos);
            fos.close();
//            notifyDataSetChanged();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Create a File for saving an image or video
     */

    private File getOutputMediaFile(String path) {

        String[] paths = path.split("/");

        File mediaStorageDir = null;
        mediaStorageDir = new File(returnElevenPath(mContext.getApplicationContext().getPackageName()
                + "/Files/"));

        if (!mediaStorageDir.exists()) {
            if (mediaStorageDir.mkdirs()) {
//                return null;
//                File myDir = new File(getCacheDir(), "folder");
//                myDir.mkdir();
            }
        }
        // To be safe, you should check that the SDCard is mounted
        // using Environment.getExternalStorageState() before doing this.
        if (FrameType == 1) {
            FrameType = 1;

        } else if (FrameType == 2) {
            FrameType = 2;

        } else if (FrameType == 3) {
            FrameType = 3;

        } else if (FrameType == 4) {
            FrameType = 4;

        }


//        // Create a media file name
//        String timeStamp = new SimpleDateFormat("ddMMyyyy_HHmm").format(new Date());
        File mediaFile;
        String mImageName = paths[paths.length - 1];
        mediaFile = new File(mediaStorageDir.getPath() + File.separator + mImageName);
        return mediaFile;
    }

    public class StringViewHolder extends RecyclerView.ViewHolder {
        private TextView myString;
        private ImageView img, download_icon, share_icon, delete_icon;

        StringViewHolder(View view) {
            super(view);
//            myString = view.findViewById(R.id.string_text);
            img = view.findViewById(R.id.frame_img);
            download_icon = view.findViewById(R.id.download_icon);
            share_icon = view.findViewById(R.id.share_icon);
            delete_icon = view.findViewById(R.id.delete_icon);


        }
    }

//    private static class AdHolder extends RecyclerView.ViewHolder {
//
//        NativeAdLayout nativeAdLayout;
//        MediaView mvAdMedia;
//        MediaView ivAdIcon;
//        TextView tvAdTitle;
//        TextView tvAdBody;
//        TextView tvAdSocialContext;
//        TextView tvAdSponsoredLabel;
//        Button btnAdCallToAction;
//        LinearLayout adChoicesContainer;
//
//        AdHolder(NativeAdLayout adLayout) {
//            super(adLayout);
//
//            nativeAdLayout = adLayout;
//            mvAdMedia = adLayout.findViewById(R.id.native_ad_media);
//            tvAdTitle = adLayout.findViewById(R.id.native_ad_title);
//            tvAdBody = adLayout.findViewById(R.id.native_ad_body);
//            tvAdSocialContext = adLayout.findViewById(R.id.native_ad_social_context);
//            tvAdSponsoredLabel = adLayout.findViewById(R.id.native_ad_sponsored_label);
//            btnAdCallToAction = adLayout.findViewById(R.id.native_ad_call_to_action);
//            ivAdIcon = adLayout.findViewById(R.id.native_ad_icon);
//            adChoicesContainer = adLayout.findViewById(R.id.ad_choices_container);
//        }
//    }

    public static void populateNativeAdView(NativeAd nativeAd, NativeAdView adView) {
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

    public int getImage(String imageName) {

        int drawableResourceId = mContext.getResources().getIdentifier(imageName, "drawable", mContext.getPackageName());

        return drawableResourceId;
    }

    class imageDownload extends AsyncTask<String, Integer, Bitmap> {
        Context context;
        ProgressDialog pd;

        Bitmap bitmap;
        InputStream in = null;
        int responseCode = -1;

        //constructor.
        public imageDownload(Context context) {
            this.context = context;

        }

        @Override
        protected void onPreExecute() {
            pd = new ProgressDialog(mContext);
            pd.setMessage("loading");
            pd.show();

        }

        @Override
        protected Bitmap doInBackground(String... params) {

            URL url = null;
            try {
                url = new URL(params[0]);

                bitmap = downloadUrl(params[0]);

//                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
//                httpURLConnection.setDoOutput(true);
//                httpURLConnection.connect();
//                responseCode = httpURLConnection.getResponseCode();
//                if (responseCode == HttpURLConnection.HTTP_OK) {
//                    in = httpURLConnection.getInputStream();
//                    bitmap = BitmapFactory.decodeStream(in);
//                    in.close();
//                }

            } catch (MalformedURLException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return bitmap;

        }

        @Override
        protected void onPostExecute(Bitmap data) {
//            imageView.setImageBitmap(data);

            if (pd != null) {
                pd.dismiss();
            }

        }
    }

    private Bitmap downloadUrl(String strUrl) throws IOException {
        Bitmap bitmap = null;
        InputStream iStream = null;
        try {
            URL url = new URL(strUrl);
            /** Creating an http connection to communcate with url */
            HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();

            /** Connecting to url */
            urlConnection.connect();

            /** Reading data from url */
            iStream = urlConnection.getInputStream();

            /** Creating a bitmap from the stream returned from the url */
            bitmap = BitmapFactory.decodeStream(iStream);

        } catch (Exception e) {
            Log.d("Exception", e.toString());
        } finally {
            iStream.close();
        }

        return bitmap;
    }

    private void setAnimation(View viewToAnimate, int position) {
        // If the bound view wasn't previously displayed on screen, it's animated
        ScaleAnimation anim = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
        anim.setDuration(new Random().nextInt(501));//to make duration random number between [0,501)
        viewToAnimate.startAnimation(anim);
    }
}
