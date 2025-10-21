package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods.returnElevenPath;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.sObj;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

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
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.SelectImageActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.RewardAdSingleton;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class NewFrameAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private NativeAd nativeAdUn;
    private static final int TYPE_NATIVE_FB = 10518;
    static final int NATIVE_UnifiedNativeAd = 10519;
    private static final int GOODTIME_VIEW_TYPE = 1;
    private static final int HOLIDAY_VIEW_TYPE = 2;
    private static final int STRING = 404;

    private String fromFeature;
    int FrameType = 0;

    private final Context mContext;

    private final ArrayList<NewFrameBean> frameItems;
    NewFrameBean selectedBean;
    int selectedPosition;
    StringViewHolder selStringView;
    Dialog dialog;
    private RewardedAd mRewardedAd;
    AlertDialog dialogs;
    private static boolean canRewarded = false;
    private static boolean rewardVideoComplete = false;
    int frameRewardStart = 0;

    public NewFrameAdapter(Context mContext, String fromFeature, ArrayList<NewFrameBean> mRecyclerViewItems) {
        this.mContext = mContext;
        this.frameItems = mRecyclerViewItems;
        this.fromFeature = fromFeature;
    }

    @Override
    public int getItemCount() {
        return frameItems.size();
    }

    @Override
    public int getItemViewType(int position) {

        Object recyclerViewItem = frameItems.get(position);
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
                        parent.getContext()).inflate(R.layout.ad_unified_main_home,
                        parent, false);
                return new UnifiedNativeAdViewHolder(unifiedNativeLayoutView);

            case TYPE_NATIVE_FB:
//                NativeAdLayout inflatedView = (NativeAdLayout) LayoutInflater.from(mContext)
//                        .inflate(R.layout.native_ad_unit, parent, false);
//                return new AdHolder(inflatedView);

            case STRING:
            default:

                if (frameItems.get(0).getOrient().equals("portrait")) {
                    View menuItemLayoutView2 = LayoutInflater.from(parent.getContext()).inflate(
                            R.layout.occasion_item_newframe, parent, false);
                    return new StringViewHolder(menuItemLayoutView2);
                } else {
                    View menuItemLayoutView2 = LayoutInflater.from(parent.getContext()).inflate(
                            R.layout.single_string_item_newframe, parent, false);
                    return new StringViewHolder(menuItemLayoutView2);
                }

        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, final int position) {
        setFadeAnimation(holder.itemView);
        final NewFrameBean frame = frameItems.get(position);
        int viewType = getItemViewType(position);
        switch (viewType) {
            case STRING:

            default:
                final StringViewHolder stringViewHolder = (StringViewHolder) holder;

                final String img1 = frame.getThumbPath();
                // Log.d("thumbsssuri",img1);
                final String mainPath = frame.getMainPath();
                Animation a = AnimationUtils.loadAnimation(mContext, R.anim.scale_up);

                if (img1.contains("promo_")) {

                    stringViewHolder.download_icon.setVisibility(View.GONE);
                    Glide.with(mContext).load(img1)
                            .placeholder(R.drawable.loading)
//                            .error(R.drawable.double_1)
                            .into(stringViewHolder.img);

                } else if (mainPath.contains("https")) {
                    String[] paths = mainPath.split("/");

                    File mediaStorageDir = null;
                    mediaStorageDir = new File(returnElevenPath(mContext.getApplicationContext().getPackageName()
                            + "/Files/" + fromFeature + "/" + paths[paths.length - 1]));

                    if (!mediaStorageDir.exists()) {

                        if (CloudDatabase.getFirebase().getRewardCount() != null) {
                            if (CloudDatabase.getFirebase().getRewardAtDownloadExp().equals("true")) {
                                frameRewardStart = Integer.parseInt(CloudDatabase.getFirebase().getRewardCount());
                            }
                        }
                        if (position > frameRewardStart) {
                            if (CloudDatabase.getFirebase().getRewardAtDownloadExp() != null) {
                                if (CloudDatabase.getFirebase().getRewardAtDownloadExp().equals("true")) {
                                    stringViewHolder.download_icon.setVisibility(View.VISIBLE);
                                    stringViewHolder.download_icon.setImageResource(R.drawable.ic_reward);
                                } else {
                                    stringViewHolder.download_icon.setVisibility(View.VISIBLE);
                                    stringViewHolder.download_icon.setImageResource(R.drawable.download_circular_button);
                                }
                            }
                        } else {
                            stringViewHolder.download_icon.setVisibility(View.VISIBLE);
                            stringViewHolder.download_icon.setImageResource(R.drawable.download_circular_button);
                        }
                    } else {
                        stringViewHolder.download_icon.setVisibility(View.GONE);
                    }


                    if (frame.getOrient().equals("portrait")) {
                        Glide.with(mContext).load(img1)
                                .placeholder(R.drawable.loading_verticle)
                                .into(stringViewHolder.img);
                    } else {
                        Glide.with(mContext).load(img1)
                                .placeholder(R.drawable.loading)
                                .into(stringViewHolder.img);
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
                            .load(getImage(frame.getThumbPath()))
                            .into(stringViewHolder.img);
                }

                if (img1.contains(mContext.getString(R.string.app_name))) {
                    Glide.with(mContext)
                            .load(img1)
//                            .placeholder(R.drawable.loadimg)
                            .into(stringViewHolder.img);

                    stringViewHolder.share_icon.setVisibility(View.VISIBLE);
                    stringViewHolder.delete_icon.setVisibility(View.VISIBLE);
                }

                stringViewHolder.img.startAnimation(a);


                stringViewHolder.img.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (!mainPath.contains(mContext.getString(R.string.app_name))) {
                            String[] paths = mainPath.split("/");
                            File mediaStorageDir = null;
                            mediaStorageDir = new File(returnElevenPath(mContext.getApplicationContext().getPackageName()
                                    + "/Files/" + fromFeature + "/" + paths[paths.length - 1]));


                            if (img1.contains("promo_")) {
                                if (img1.equals(CloudDatabase.getFirebase().getPromoImgSingle())) {
                                    mContext.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(CloudDatabase.getFirebase().getPromoUrlSingle())));
                                } else if (img1.equals(CloudDatabase.getFirebase().getPromoImgDouble())) {
                                    mContext.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(CloudDatabase.getFirebase().getPromoUrlDouble())));
                                } else if (img1.equals(CloudDatabase.getFirebase().getPromoImgBlend())) {
                                    mContext.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(CloudDatabase.getFirebase().getPromoUrlBlend())));
                                }

                            } else if (mainPath.contains("https")) {
                                if (!mediaStorageDir.exists()) {
                                    if (fromFeature.equals("single")) {
                                        if (CloudDatabase.getFirebase().getRewardCount() != null) {
                                            if (CloudDatabase.getFirebase().getRewardAtDownloadExp().equals("true")) {
                                                frameRewardStart = Integer.parseInt(CloudDatabase.getFirebase().getRewardCount());
                                            }
                                        }
                                        if (position > frameRewardStart) {
                                            if (CloudDatabase.getFirebase().getRewardAtDownloadExp() != null) {
                                                if (CloudDatabase.getFirebase().getRewardAtDownloadExp().equals("true")) {
                                                    showVideoDialog(mainPath, stringViewHolder, position, frame);
                                                } else {
                                                    showDownLoadDialog(mainPath, stringViewHolder, position, frame);
                                                }
                                            }
                                            selectedBean = frame;
                                            selectedPosition = position;
                                            selStringView = stringViewHolder;
                                        } else {
                                            showDownLoadDialog(mainPath, stringViewHolder, position, frame);
                                            selectedBean = frame;
                                            selectedPosition = position;
                                            selStringView = stringViewHolder;
                                        }
                                        /*ArrayList<String> imgList = new ArrayList<>();
                                        imgList.add(mainPath);
                                        imgList.add(mainPath.replace("/main/", "/background/"));
                                        DownloadMultpleImagesFromURL downloadImages = new DownloadMultpleImagesFromURL(mContext);
                                        downloadImages.execute(imgList);*/
                                    } else {
                                        if (CloudDatabase.getFirebase().getRewardCount() != null) {
                                            if (CloudDatabase.getFirebase().getRewardAtDownloadExp().equals("true")) {
                                                frameRewardStart = Integer.parseInt(CloudDatabase.getFirebase().getRewardCount());
                                            }
                                        }
                                        if (position > frameRewardStart) {
                                            //Log.d("checkdjdjsjs","jndssn");
                                            if (CloudDatabase.getFirebase().getRewardAtDownloadExp() != null) {
                                                if (CloudDatabase.getFirebase().getRewardAtDownloadExp().equals("true")) {
                                                    showVideoDialog(mainPath, stringViewHolder, position, frame);
                                                } else {
                                                    showDownLoadDialog(mainPath, stringViewHolder, position, frame);
                                                }
                                            }
                                            // showVideoDialog(mainPath, stringViewHolder, position, frame);
                                            selectedBean = frame;
                                            selectedPosition = position;
                                            selStringView = stringViewHolder;
                                        } else {
                                            showDownLoadDialog(mainPath, stringViewHolder, position, frame);
                                            selectedBean = frame;
                                            selectedPosition = position;
                                            selStringView = stringViewHolder;
                                        }
                                    }
                                } else {
                                    Bundle bundle = new Bundle();
                                    bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, frame.getMainCate() + "/" + frame.getSubCate() + "/" + paths[paths.length - 1]);
                                    if (mFirebaseAnalytics != null) {
                                        mFirebaseAnalytics.logEvent("Nature_Frames", bundle);
                                    }

                                    if(CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().isCommonScreenInterstitial()){
                                        InterstitialAdManager.getInstance().loadInterstitialAd((Activity) mContext, mContext.getResources().getString(R.string.select_img), mContext.getResources().getString(R.string.select_img), "imageSel", CloudDatabase.getFirebase().isCommonScreenInterstitial());
                                    }

                                    mContext.startActivity(new Intent(mContext, SelectImageActivity.class)
                                            .putExtra("POSITION", position)
                                            .putExtra("fromFea", fromFeature)
                                            .putExtra("NAME", frame.getMainPath())
                                            .putExtra("showAd", "true")
                                            .putExtra("sub_category", frame.getSubCate())
                                            .putExtra("thumbnail", frame.getThumbPath())
                                            .putExtra("orientation_check", frame.getOrient()));

                                   /* if (frame.getOrient().equals("portrait")) {
                                        mContext.startActivity(new Intent(mContext, OccationEdit.class)
                                                .putExtra("POSITION", position)
                                                .putExtra("fromFea", fromFeature)
                                                .putExtra("NAME", frame.getMainPath()));
                                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                                    } else {
                                        mContext.startActivity(new Intent(mContext, EditScreen.class)
                                                .putExtra("POSITION", position)
                                                .putExtra("fromFea", frame.getMainCate())
                                                .putExtra("NAME", frame.getMainPath()));
                                        ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                                    }*/
                                }
                            } else {
                                mContext.startActivity(new Intent(mContext, EditScreen.class)
                                        .putExtra("POSITION", position)
                                        .putExtra("fromFea", frame.getMainCate())
                                        .putExtra("NAME", frame.getMainPath()));
                                ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                            }
                        }
                    }
                });


                stringViewHolder.download_icon.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (CloudDatabase.getFirebase().getRewardCount() != null) {
                            if (CloudDatabase.getFirebase().getRewardAtDownloadExp().equals("true")) {
                                frameRewardStart = Integer.parseInt(CloudDatabase.getFirebase().getRewardCount());
                            }
                        }
                        if (position > frameRewardStart) {
                            if (CloudDatabase.getFirebase().getRewardAtDownloadExp() != null) {
                                if (CloudDatabase.getFirebase().getRewardAtDownloadExp().equals("true")) {
                                    showVideoDialog(mainPath, stringViewHolder, position, frame);
                                } else {
                                    showDownLoadDialog(mainPath, stringViewHolder, position, frame);
                                }
                            }
                        } else {
                            showDownLoadDialog(mainPath, stringViewHolder, position, frame);
                        }
                    }
                });

                stringViewHolder.share_icon.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        shareImage(mainPath);
                    }
                });
                stringViewHolder.delete_icon.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        deleteImage(mainPath, position);
                    }
                });
                break;
        }

    }

    private void showVideoDialog(final String img, final StringViewHolder stringViewHolder1, final int position1, final NewFrameBean frameB) {
        perPermissionDialog();
        RewardAdSingleton rewardAd = RewardAdSingleton.getInstance();

        if (rewardAd != null) {
            if (rewardAd.mRewardedAd != null) {
                showRewardType(rewardAd.mRewardedAd, img, stringViewHolder1, position1, frameB);
            } else {
                //sObj.loadRewardAd();
                if (CloudDatabase.getFirebase()!=null){
                    if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                        rewardAd.loadRewardAdHigh(mContext);
                    }
                    else {
                        rewardAd.loadRewardAd(mContext);
                    }
                }
                if (dialogs != null) {
                    if (dialogs.isShowing() && !((Activity) mContext).isFinishing()) {
                        dialogs.dismiss();
                    }
                }
                showDownLoadDialog(img, stringViewHolder1, position1, frameB);
            }
        }
    }

    private void showRewardType(RewardedAd mRewardedAdType, String img, StringViewHolder stringViewHolder1, int position1, NewFrameBean frameB) {
        if (mRewardedAdType != null) {
            RewardAdSingleton rewardAd = RewardAdSingleton.getInstance();

            if (dialogs != null) {
                if (dialogs.isShowing() && !((Activity) mContext).isFinishing()) {
                    dialogs.dismiss();
                }
            }

            mRewardedAdType.show((Activity) mContext, new OnUserEarnedRewardListener() {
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
                        // sObj.loadRewardAd();
                        if (CloudDatabase.getFirebase()!=null){
                            if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                                rewardAd.loadRewardAdHigh(mContext);
                            }
                            else {
                                rewardAd.loadRewardAd(mContext);
                            }
                        }
                    }

                    showDownLoadDialog(img, stringViewHolder1, position1, frameB);
                }

                @Override
                public void onAdFailedToShowFullScreenContent(AdError adError) {
                    if (rewardAd!=null){
                        rewardAd.mRewardedAd = null;
                        // sObj.loadRewardAd();
                        if (CloudDatabase.getFirebase()!=null){
                            if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                                rewardAd.loadRewardAdHigh(mContext);
                            }
                            else {
                                rewardAd.loadRewardAd(mContext);
                            }
                        }
                    }

                }
            });
        }
    }

    private void showDownLoadDialog(final String img, final StringViewHolder stringViewHolder1, final int position1, final NewFrameBean frameB) {

        LayoutInflater inflater = ((Activity) mContext).getLayoutInflater();
        View alertView = inflater.inflate(R.layout.download_dialog, null);

        if (CloudDatabase.getFirebase().getNativeAdOnDownloadDailog() != null) {
            if (CloudDatabase.getFirebase().getNativeAdOnDownloadDailog().equals("true")) {
                loadUnifiedNativeAD(alertView);
            } else {
                FrameLayout frameLayout = alertView.findViewById(R.id.adAtDownLoad);
                frameLayout.setVisibility(View.GONE);
            }
        } else {
            FrameLayout frameLayout = alertView.findViewById(R.id.adAtDownLoad);
            frameLayout.setVisibility(View.GONE);
        }
        dialog = new AlertDialog.Builder(mContext)
                .setView(alertView)
                .create();
        dialog.show();
        dialog.setCancelable(false);
        if (fromFeature.equals("single")) {
            ArrayList<String> imgList = new ArrayList<>();
            imgList.add(img);
//            imgList.add(img.replace("/main/", "/background/"));
            DownloadMultpleImagesFromURL downloadImages = new DownloadMultpleImagesFromURL(dialog, mContext, stringViewHolder1, frameB, position1);
            downloadImages.execute(imgList);
        } else if (fromFeature.equals("blend")) {
            ArrayList<String> imgList = new ArrayList<>();
            imgList.add(img);
            DownloadMultpleImagesFromURL downloadImages = new DownloadMultpleImagesFromURL(dialog, mContext, stringViewHolder1, frameB, position1);
            downloadImages.execute(imgList);
        } else {
            ArrayList<String> imgList = new ArrayList<>();
            imgList.add(img);
            DownloadMultpleImagesFromURL downloadImages = new DownloadMultpleImagesFromURL(dialog, mContext, stringViewHolder1, frameB, position1);
            downloadImages.execute(imgList);
        }
    }

    private void perPermissionDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
        builder.setCancelable(false);
        final View customLayout = ((Activity) mContext).getLayoutInflater().inflate(R.layout.videocard_card, null);
        builder.setView(customLayout);
        dialogs = builder.create();
        dialogs.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialogs.show();
    }

    private void loadUnifiedNativeAD(final View alertView1) {
        String adUnitId;
//        AdLoader.Builder builder = new AdLoader.Builder(this, "ca-app-pub-3940256099942544/2247696110");
        if (CloudDatabase.getFirebase() != null) {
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
                                                FrameLayout frameLayout = alertView1.findViewById(R.id.adAtDownLoad);
                                                frameLayout.setVisibility(View.GONE);
                                            }
                                        })
                                .build();

                adLoader.loadAd(new AdRequest.Builder().build());
            }
        }

    }

    private void shareImage(String img1) {
        mContext.startActivity(new Intent(mContext, ShareFrame.class)
                .putExtra("SAVED_IMG", img1));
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
        frameItems.remove(position);
        notifyDataSetChanged();
        if (frameItems.size() == 0 && mContext != null) {
            ((Activity) mContext).finish();
        }
    }

    private void saveBitMap(final Bitmap resource, final String path) {
        AsyncTask.execute(new Runnable() {
            @Override
            public void run() {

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
                } catch (FileNotFoundException e) {
                    System.out.println(e.getMessage());
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
        });
    }

    private File getOutputMediaFile(String path) {
        String[] paths = path.split("/");
        File mediaStorageDir = null;
        mediaStorageDir = new File(returnElevenPath(mContext.getApplicationContext().getPackageName()
                + "/Files/" + fromFeature + "/"));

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
        File mediaFile;
        String mImageName;
        if (fromFeature.equals("single") && path.contains("/background/")) {
            mImageName = "back_" + paths[paths.length - 1];
        } else {
            mImageName = paths[paths.length - 1];
        }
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

       /* if (nativeAd.getAdvertiser() == null) {
            adView.getAdvertiserView().setVisibility(View.INVISIBLE);
        } else {
            ((TextView) adView.getAdvertiserView()).setText(nativeAd.getAdvertiser());
            adView.getAdvertiserView().setVisibility(View.VISIBLE);
        }*/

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

    private void setAnimation(View viewToAnimate, int position) {
        // If the bound view wasn't previously displayed on screen, it's animated
        ScaleAnimation anim = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
        anim.setDuration(new Random().nextInt(501));//to make duration random number between [0,501)
        viewToAnimate.startAnimation(anim);
    }


    public class DownloadMultpleImagesFromURL extends AsyncTask<List<String>, Void, List<String>> {
        Context ctx;
        private AsyncTask<Object, Object, Object> task;
        Dialog downloadLog;
        StringViewHolder stringViewHolderN;
        NewFrameBean frameSe;
        int positionSe;

        public DownloadMultpleImagesFromURL(Dialog dialog, Context ctx, StringViewHolder stringViewHolder, NewFrameBean frameSe, int positionSe) {
            this.downloadLog = dialog;
            this.ctx = ctx;
            this.stringViewHolderN = stringViewHolder;
            this.frameSe = frameSe;
            this.positionSe = positionSe;
        }

        @Override
        protected List<String> doInBackground(List<String>... lists) {
            List<String> Imagelocations = new ArrayList<>();
            List<String> imageList = new ArrayList<>();
            imageList = lists[0];
            if (!imageList.isEmpty()) {
                for (String imgurl : imageList) {
                    String ImgePaths = DonwloadImage(imgurl);
                    Imagelocations.add(ImgePaths);
                }
            }
            return Imagelocations;
        }

        public String DonwloadImage(String imageURL) {
            if (imageURL != null) {
                imageURL = imageURL;
                Bitmap bitmap = null;
                try {
                    // Download Image from URL
                    InputStream input = new java.net.URL(imageURL).openStream();
                    // Decode Bitmap
                    bitmap = BitmapFactory.decodeStream(input);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                /*File direct = new File(Environment.getExternalStorageDirectory() + "/ROOT_DIRNAME", "FOLDERNAME");
                if (!direct.exists()) {
                    File wallpaperDirectory = new File("/sdcard/ROOT_DIRNAME", "FOLDERNAME");
                    wallpaperDirectory.mkdirs();
                }
                Random generator = new Random();
                int n = 10000;
                n = generator.nextInt(n);
                int index = imageURL.lastIndexOf("/");
                String imageURL1 = imageURL.substring(index + 1);
                String fname = imageURL1 + ".jpg";
                File file = new File(direct + "/", fname);
                if (file.exists())
                    file.delete();*/
                File pictureFile = getOutputMediaFile(imageURL);
                String outputPath = pictureFile.toString();
                String mimeType = "image/*";

//                MediaScannerConnection.scanFile(mContext, new String[]{outputPath}, new String[]{mimeType}, null);

                try {
                    FileOutputStream out = new FileOutputStream(pictureFile);
                    bitmap.compress(Bitmap.CompressFormat.PNG, 90, out);
                    out.flush();
                    out.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return imageURL;
            } else {
                return null;
            }
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(List<String> result) {
            stringViewHolderN.download_icon.setVisibility(View.GONE);
            int delay = 2000;
            if (CloudDatabase.getFirebase().getDownloadDialogDelay() != null) {
                delay = Integer.parseInt(CloudDatabase.getFirebase().getDownloadDialogDelay());
            }
            final Handler handler = new Handler();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (!((Activity) mContext).isFinishing()) {
                       /* if ( dialog != null && dialog.isShowing()) {
                            dialog.dismiss();
                        }*/
                        dismissDialog();

                        String[] paths = frameSe.getMainPath().split("/");
                        Bundle bundle = new Bundle();
                        bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, frameSe.getMainCate() + "/" + frameSe.getSubCate() + "/" + paths[paths.length - 1]);
                        if (mFirebaseAnalytics != null) {
                            mFirebaseAnalytics.logEvent("Nature_Frames", bundle);
                        }

                        mContext.startActivity(new Intent(mContext, SelectImageActivity.class)
                                .putExtra("POSITION", positionSe)
                                .putExtra("fromFea", fromFeature)
                                .putExtra("NAME", frameSe.getMainPath())
                                .putExtra("showAd", "true")
                                .putExtra("sub_category", frameSe.getSubCate())
                                .putExtra("thumbnail", frameSe.getThumbPath())
                                .putExtra("orientation_check", frameSe.getOrient()));

                       /* if (frameSe.getOrient().equals("portrait")) {
                            mContext.startActivity(new Intent(mContext, OccationEdit.class)
                                    .putExtra("POSITION", positionSe)
                                    .putExtra("fromFea", fromFeature)
                                    .putExtra("NAME", frameSe.getMainPath()));
                            ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            mContext.startActivity(new Intent(mContext, EditScreen.class)
                                    .putExtra("POSITION", positionSe)
                                    .putExtra("fromFea", frameSe.getMainCate())
                                    .putExtra("NAME", frameSe.getMainPath()));
                            ((Activity) mContext).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        }*/
                    }
                    setAnimation(stringViewHolderN.img, positionSe);
                    if (CloudDatabase.getFirebase().getInterstitialAfterDownloadExp() != null) {
                        if (CloudDatabase.getFirebase().getInterstitialAfterDownloadExp().equals("true")) {
                            if (CloudDatabase.getFirebase().getRewardAtDownloadExp() != null) {
                                if (CloudDatabase.getFirebase().getRewardAtDownloadExp().equals("true")) {
                                    if (positionSe <= frameRewardStart) {
                                        //.putExtra("showAd","true") ==> make false when enable below line
//                                        AppHelper.displaAMInterstitial(mContext);
                                    }
                                } else {
//                                    AppHelper.displaAMInterstitial(mContext);
                                }
                            }
                        }
                    }

                }
            }, delay);

        }

    }

    public void dismissDialog() {
        if (!((Activity) mContext).isFinishing()) {
            if (dialog != null) {
                if (dialog.isShowing()) {
                    dialog.dismiss();
                }
            }
        }
    }

    public void setFadeAnimation(View view) {
        AlphaAnimation anim = new AlphaAnimation(0.0f, 1.0f);
        anim.setDuration(500);
        view.startAnimation(anim);
    }

}
