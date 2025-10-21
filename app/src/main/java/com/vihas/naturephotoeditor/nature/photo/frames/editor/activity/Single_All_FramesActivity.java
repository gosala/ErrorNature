package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.ImageView;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CategoryAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.MyUniversalAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments.BackFrag;

import java.util.ArrayList;
import java.util.List;

import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;

public class Single_All_FramesActivity extends BaseActivity {

    private static final int PERMISSION_REQUEST_CODE = 200;
    private static final int PERMISSION_CAMERA_REQUEST_CODE = 201;

    ImageView list_back;

    public  static int FRAME_ID;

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
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_single__all__frames);
//        hideSystemUI();

        if (!checkStoragePermission()) {
            requestStoragePermission();
        }


        list_back = findViewById(R.id.list_back);

        list_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });


        loadFragment(new BackFrag());
    }


    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.frame_container, fragment);
//        transaction.addToBackStack(null);
        transaction.commit();
    }




/*


    public void createList(CategoryBean categoryBean,int position) {
        framesList.clear();
        if(position == 0){
            FRAME_ID = 1;
            fromFeature = "SFRAME";
        }else{
            FRAME_ID = 6;
        }

        if (FRAME_ID == 6) {
            int c = Integer.parseInt(categoryBean.getCount());
            occasionFramesList.clear();
            for (int i = 1; i <= c; i++) {
                occasionFramesList.add(categoryBean.getPath() + categoryBean.getName() + "_" + i + ".png");
            }
            CloudDatabase.getFirebase().setOccasionName(categoryBean.getName());
            String orientation = categoryBean.getOrientation();
            String b = "";

            if (orientation.equals("portrait")) {
                fromFeature = "OCCASION";
            } else {
                fromFeature = "";
            }

            if (occasionFramesList.size() > 0) {
                framesList.addAll(occasionFramesList);

            }
        }else if (FRAME_ID == 1){
            framesList.addAll(SplashActivity.singleFramesList);
        }
        setSubList();



    }

    private void setSubList( ) {

        frames_recycle = findViewById(R.id.frames_recycle);
        adLoaded = true; dataLoaded = true;

        prepareList();
    }


    private void prepareList() {

        if (adLoaded && dataLoaded) {


            //add ad to cautionList
            if (framesList.size() > 0 && mNativeAds.size() > 0 && framesList.size() > 3) {
                framesList.add(4, mNativeAds.get(0));
            }
            if (framesList.size() > 8 && mNativeAds.size() > 1) {
                framesList.add(8, mNativeAds.get(1));
            }
            if (framesList.size() > 12 && mNativeAds.size() > 2) {
                framesList.add(12, mNativeAds.get(2));
            }
            if (framesList.size() > 16 && mNativeAds.size() > 3) {
                framesList.add(16, mNativeAds.get(3));
            }

//            if (mNativeAdsManager != null) {
//                if (framesList.size() > 0 && mNativeAdsManager.isLoaded()) {
//                    if(framesList.size() > 4)
//                    framesList.add(4, mNativeAdsManager.nextNativeAd());
//                    if(framesList.size() > 8)
//                    framesList.add(8, mNativeAdsManager.nextNativeAd());
//                    if(framesList.size() > 12)
//                    framesList.add(12, mNativeAdsManager.nextNativeAd());
//                    if(framesList.size() > 16)
//                    framesList.add(16, mNativeAdsManager.nextNativeAd());
//                }
//            }

//            frames_recycle.setHasFixedSize(true);
            LinearLayoutManager linearVertical = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);

            framesListAdapter = new MyUniversalAdapter(Single_All_FramesActivity.this, framesList);
//            framesListAdapter = new MyUniversalAdapter(Single_All_FramesActivity.this, framesList);

            if(FRAME_ID == 6) {
//                frames_recycle.setLayoutManager(linearVertical);
                frames_recycle.setItemAnimator(new DefaultItemAnimator());
                frames_recycle.setAdapter(framesListAdapter);
                mShimmerViewContainer.stopShimmer();
                mShimmerViewContainer.setVisibility(View.GONE);
                frames_recycle.setVisibility(View.VISIBLE);
//                frames_recycle.setLayoutManager(linearVertical);
                if (fromFeature.equals("OCCASION")) {
                    frames_recycle.setLayoutManager(new GridLayoutManager(this, 2));
                } else {
                    frames_recycle.setLayoutManager(new GridLayoutManager(this, 1));
                }
                frames_recycle.setItemAnimator(new DefaultItemAnimator());
                frames_recycle.setAdapter(framesListAdapter);
                mShimmerViewContainer.stopShimmer();
                mShimmerViewContainer.setVisibility(View.GONE);
                frames_recycle.setVisibility(View.VISIBLE);
            }else{
                frames_recycle.setLayoutManager(linearVertical);
//              frames_recycle.setLayoutManager(new GridLayoutManager(this, 2));
                frames_recycle.setItemAnimator(new DefaultItemAnimator());
                frames_recycle.setAdapter(framesListAdapter);
                mShimmerViewContainer.stopShimmer();
                mShimmerViewContainer.setVisibility(View.GONE);
                frames_recycle.setVisibility(View.VISIBLE);
            }
        }
    }
*/



    public boolean checkStoragePermission() {
        int result = ContextCompat.checkSelfPermission(this, READ_EXTERNAL_STORAGE);
        int result1 = ContextCompat.checkSelfPermission(this, WRITE_EXTERNAL_STORAGE);

        return result == PackageManager.PERMISSION_GRANTED && result1 == PackageManager.PERMISSION_GRANTED;
    }

    public void requestStoragePermission() {
        ActivityCompat.requestPermissions((Activity) this, new String[]{READ_EXTERNAL_STORAGE, WRITE_EXTERNAL_STORAGE}, PERMISSION_REQUEST_CODE);

    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        switch (requestCode) {
            case PERMISSION_REQUEST_CODE:
                if (grantResults.length > 0) {
                    boolean readAccepted = grantResults[0] == PackageManager.PERMISSION_GRANTED;
                    boolean writeAccepted = grantResults[1] == PackageManager.PERMISSION_GRANTED;
                    if (readAccepted && writeAccepted) {
//                        initializeView();
//                        if (!checkCameraPermission()) {
//                            requestCameraPermission();
//
//                        }
                    } else {
//                        Toast.makeText(this, "Permission Denied, You cannot download the pictures", Toast.LENGTH_LONG).show();
                        showPermisionDialog();
//
                    }

                }
                break;

            case PERMISSION_CAMERA_REQUEST_CODE:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//                    Toast.makeText(getApplicationContext(), "Permission Granted", Toast.LENGTH_SHORT).show();

                    // main logic
                } else {
                    showPermisionDialog1();
                }
                break;
        }
    }


    private void showPermisionDialog() {
        android.app.AlertDialog.Builder dialog = new android.app.AlertDialog.Builder(this);
        dialog.setMessage(getString(R.string.permission_request_msg));
        dialog.setTitle(getString(R.string.permission_request));
        dialog.setPositiveButton(getString(R.string.ok),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,
                                        int which) {
                        requestStoragePermission();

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
        dialog.setPositiveButton(getString(R.string.ok),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,
                                        int which) {
//                        if (!checkCameraPermission()) {
//                            requestCameraPermission();
//
//                        }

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
    public void onConfigurationChanged(Configuration newConfig) {
        // refresh your views here
        super.onConfigurationChanged(newConfig);
    }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocaleHelper.onAttach(base));
    }

}