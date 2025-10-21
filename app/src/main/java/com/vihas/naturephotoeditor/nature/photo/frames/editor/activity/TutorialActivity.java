package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.CustomNative;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.NetworkUtils;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.widget.SliderItem;

import java.util.ArrayList;
import java.util.List;

public class TutorialActivity extends BaseActivity {

    private LinearLayout dotsLayout;
    private ViewPager2 viewPager;
    private SliderAdapter sliderAdapter;
    private List<SliderItem> sliderItems;
    private NetworkChangeReceiver networkChangeReceiver;
    private BottomSheetDialog noInternetBottomSheet;
    ImageView next;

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
        setContentView(R.layout.activity_tutorial);
//        hideSystemUI();

        networkChangeReceiver = new NetworkChangeReceiver();
        IntentFilter filter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
        registerReceiver(networkChangeReceiver, filter);

        dotsLayout = findViewById(R.id.dotsLayout);
        viewPager = findViewById(R.id.viewPagerTut);
        next = findViewById(R.id.next_from_tut);

        Intent intent1 = getIntent();
        if (intent1.hasExtra("lang")) {
            String fromValue = intent1.getStringExtra("lang");
            Log.d("Lang", "onCreate: "+fromValue);
        }

        sliderItems = new ArrayList<>();
        sliderItems.add(new SliderItem(R.drawable.tut1, getString(R.string.tutHead1), getString(R.string.tutSub1)));
        sliderItems.add(new SliderItem(R.drawable.tut2, getString(R.string.tutHead2), getString(R.string.tutSub2)));
        sliderItems.add(new SliderItem(R.drawable.tut3, getString(R.string.tutHead3), getString(R.string.tutSub3)));

        sliderAdapter = new SliderAdapter(TutorialActivity.this,sliderItems);
        viewPager.setAdapter(sliderAdapter);

        viewPager.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                viewPager.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                int initialPage = viewPager.getCurrentItem();
                addDotsIndicator(initialPage);
            }
        });

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                addDotsIndicator(position);
            }
        });

        viewPager.setOnClickListener(v -> {
            int currentItem = viewPager.getCurrentItem();
            if (currentItem < sliderItems.size() - 1) {
                viewPager.setCurrentItem(currentItem + 1, true);
            }
        });

        next.setOnClickListener(v -> {
            int currentItem = viewPager.getCurrentItem();
            if (currentItem < sliderItems.size() - 1) {
                viewPager.setCurrentItem(currentItem + 1, true);
            } else if (currentItem == sliderItems.size() - 1) {
                Intent intent = new Intent(TutorialActivity.this, Home.class);
                intent.putExtra("fromSave", "true");
                startActivity(intent);
                finish();

            }
        });
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    private void addDotsIndicator(int position) {
        dotsLayout.removeAllViews();
        ImageView[] dots = new ImageView[sliderItems.size()];
        for (int i = 0; i < dots.length; i++) {
            dots[i] = new ImageView(this);
            dots[i].setImageDrawable(getResources().getDrawable(
                    i == position ? R.drawable.dot_selected : R.drawable.dot_unselected
            ));

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );

            params.setMargins(8, 0, 8, 0);
            dotsLayout.addView(dots[i], params);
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

    public class SliderAdapter extends RecyclerView.Adapter<SliderAdapter.SliderViewHolder> {

        private List<SliderItem> sliderItems;
        Context context;

        public SliderAdapter(Context context, List<SliderItem> sliderItems) {
            this.sliderItems = sliderItems;
            this.context = context;
        }

        @NonNull
        @Override
        public SliderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.slider, parent, false);
            return new SliderViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull SliderViewHolder holder, int position) {
            SliderItem currentItem = sliderItems.get(position);
            holder.imageView.setImageResource(currentItem.getImageResourceId());
            holder.textHead.setText(currentItem.getTitle());
            holder.textSub.setText(currentItem.getSubtitle());
            String adUnitId;
            /*switch (position) {
                case 0:
                    adUnitId = context.getString(R.string.admob_native);
                    break;
                case 1:
                    adUnitId = context.getString(R.string.admob_native);
                    break;
                case 2:
                    adUnitId = context.getString(R.string.admob_native);
                    break;
                default:
                    adUnitId = context.getString(R.string.admob_native);
                    break;
            }*/
            CustomNative.loadNativeAd(context, holder.nativeAdTut, getResources().getString(R.string.common_n));
        }

        @Override
        public int getItemCount() {
            return sliderItems.size();
        }

        class SliderViewHolder extends RecyclerView.ViewHolder {
            ImageView imageView;
            TextView textHead, textSub;
            FrameLayout nativeAdTut;

            public SliderViewHolder(@NonNull View itemView) {
                super(itemView);
                imageView = itemView.findViewById(R.id.image_main);
                textHead = itemView.findViewById(R.id.slider_title1);
                textSub = itemView.findViewById(R.id.slider_title2);
                nativeAdTut = itemView.findViewById(R.id.nativeAdTut);
            }
        }
    }

    private class NetworkChangeReceiver extends BroadcastReceiver {
        @Override
        public void onReceive(Context context, Intent intent) {

            if (!NetworkUtils.isNetworkAvailable(context)) {
                if (!isFinishing()) {
                    noInternetDialog();
                }
            } else {
                if (noInternetBottomSheet != null && noInternetBottomSheet.isShowing()) {
                    noInternetBottomSheet.dismiss();
                }
            }

        }
    }

    private void noInternetDialog() {
        if (isFinishing()) {
            return;
        }

        if (noInternetBottomSheet != null && noInternetBottomSheet.isShowing()) {
            // Check if the view is still attached to the window before dismissing
            if (noInternetBottomSheet.getWindow() != null && noInternetBottomSheet.getWindow().getDecorView().getParent() != null) {
                noInternetBottomSheet.dismiss();
            }
        } else {
            noInternetBottomSheet = new BottomSheetDialog(this);
            noInternetBottomSheet.setContentView(R.layout.no_internet_dialog);
            noInternetBottomSheet.setCancelable(false);

            TextView turnOnButton = noInternetBottomSheet.findViewById(R.id.turnOnButton);

            if (noInternetBottomSheet != null) {
                noInternetBottomSheet.show();
            }

            if (turnOnButton != null) {
                turnOnButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Intent intent = new Intent(android.provider.Settings.ACTION_DATA_ROAMING_SETTINGS);
                        startActivity(intent);
                    }
                });
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(networkChangeReceiver);

    }


}