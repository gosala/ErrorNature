package com.vihas.naturephotoeditor.nature.photo.frames.editor.ads;

import android.content.Context;

import androidx.annotation.NonNull;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;

public class RewardAdSingleton {

    private static RewardAdSingleton instance;
    public RewardedAd mRewardedAd;

    private RewardAdSingleton() {}

    public static synchronized RewardAdSingleton getInstance() {
        if (instance == null) {
            instance = new RewardAdSingleton();
        }
        return instance;
    }

    public void loadRewardAd(Context context) {
        String adId = null;
        if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getAdReward() != null) {
            adId = context.getResources().getString(R.string.reward_n);
        }

        if (adId == null) return;

        AdRequest adRequest = new AdRequest.Builder().build();
        RewardedAd.load(context, adId, adRequest, new RewardedAdLoadCallback() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                mRewardedAd = null;
            }

            @Override
            public void onAdLoaded(@NonNull RewardedAd rewardedAd) {
                mRewardedAd = rewardedAd;
            }
        });
    }

    public void loadRewardAdHigh(Context context) {
        String adId = null;
        if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getAdReward() != null) {
            adId = context.getResources().getString(R.string.reward_n_high);
        }

        if (adId == null) return;

        AdRequest adRequest = new AdRequest.Builder().build();
        RewardedAd.load(context, adId, adRequest, new RewardedAdLoadCallback() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                mRewardedAd = null;
                loadRewardAd(context); // Fallback to normal ad
            }

            @Override
            public void onAdLoaded(@NonNull RewardedAd rewardedAd) {
                mRewardedAd = rewardedAd;
            }
        });
    }
}
