package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.ads.nativead.NativeAd;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.Home.fromFeatureMain;

import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.AppHelper.getAdSize;

//public class FramesListActivity extends BaseActivity {
//
//    private RecyclerView categoryRecyclerView;
//
//    // The number of AdMob native ads to load.
//    public static final int NUMBER_OF_AD_MOB_ADS = 4;
//    private static final int RC_HANDLE_CAMERA_PERM = 2;
//    private static final int PERMISSION_REQUEST_CODE = 200;
//    private static final int PERMISSION_CAMERA_REQUEST_CODE = 201;
//    private static final int CAMERA_REQUEST = 1888;
//
//    public static String title;
//    Locale myLocale;
//    boolean adLoaded, dataLoaded;
//    TextView head_fl;
////    Ad fbAd;
//    RecyclerView frames_recycle;
//    ArrayList<Object> framesList = new ArrayList<>();
//    MyUniversalAdapter framesListAdapter;
//    ImageView list_back;
////    private NativeAdsManager mNativeAdsManager;
//    private AdLoader adLoader;
//    // List of native ads that have been successfully loaded.
//    private List<NativeAd> mNativeAds = new ArrayList<>();
////    private NativeAd fbNativeAd;
//    private ShimmerFrameLayout mShimmerViewContainer;
//    LinearLayout head;
//
//    private void hideSystemUI() {
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
//            getWindow().setDecorFitsSystemWindows(false);
//            getWindow().getInsetsController().hide(WindowInsets.Type.systemBars());
//            getWindow().getInsetsController().setSystemBarsBehavior(
//                    WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
//            );
//        } else {
//            View decorView = getWindow().getDecorView();
//            decorView.setSystemUiVisibility(
//                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
//                            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
//                            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
//                            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
//                            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
//                            | View.SYSTEM_UI_FLAG_FULLSCREEN
//            );
//        }
//    }
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_frames_list);
////        hideSystemUI();
//
//        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
//        String app_lang = getSharedPreferences("PHOTOFR", MODE_PRIVATE).getString("Lang", "en");
//    }
//
//    void initView() {
//        frames_recycle = findViewById(R.id.frames_recycle);
//
//        head_fl = findViewById(R.id.hed_fl);
//        head = findViewById(R.id.head);
//        head_fl.setText(R.string.app_name);
//        if (getIntent().hasExtra("FROM_FEATURE")) {
//            fromFeatureMain = getIntent().getStringExtra("FROM_FEATURE");
//        }
//        if (getIntent().hasExtra("TITLE")) {
//            title = getIntent().getStringExtra("TITLE");
//        }
//
//        mShimmerViewContainer = findViewById(R.id.shimmer_view_container);
//        list_back = findViewById(R.id.list_back);
//
//        list_back.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                onBackPressed();
//            }
//        });
//        int a = getIntent().getIntExtra("FRAME_ID", 1);
//
//        this.setTitle(R.string.app_name);
//        framesList.clear();
//
//        if (a == 1) {
//            framesList.addAll(SplashActivity.singleFramesList);
//            this.setTitle(R.string.single_frame);
//            head_fl.setText(R.string.single_frame);
//        } else if (a == 2) {
//            framesList.addAll(SplashActivity.greetngsFramesList);
//            this.setTitle(R.string.blend_frame);
//        } else if (a == 4) {
//            framesList.addAll(SplashActivity.doubleFramesList);
//            this.setTitle(R.string.double_frame);
//            head_fl.setText(R.string.double_frame);
//        } else if (a == 5) {
//            framesList.addAll(SplashActivity.occasionFramesList);
//            this.setTitle(fromFeatureMain);
//            head_fl.setText(fromFeatureMain +"Photo Frames");
//            head.setBackgroundColor(getResources().getColor(R.color.oc_bg));
//        }
//        else if (a == 6) {
//            framesList.addAll(SplashActivity.occasionFramesList);
//            this.setTitle(fromFeatureMain);
//            head_fl.setText(title);
//            head.setBackgroundColor(getResources().getColor(R.color.oc_bg));
//        }
//
//        dataLoaded = true;
//        adLoaded = true;
//        prepareList();
//
//        if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
//                != PackageManager.PERMISSION_GRANTED) {
//            ActivityCompat.requestPermissions(this,
//                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
//                            Manifest.permission.READ_EXTERNAL_STORAGE},
//                    PERMISSION_REQUEST_CODE);
//        }
//    }
//
//    public boolean checkStoragePermission() {
//        int result = ContextCompat.checkSelfPermission(this, READ_EXTERNAL_STORAGE);
//        int result1 = ContextCompat.checkSelfPermission(this, WRITE_EXTERNAL_STORAGE);
//
//        return result == PackageManager.PERMISSION_GRANTED && result1 == PackageManager.PERMISSION_GRANTED;
//    }
//
//    public void requestStoragePermission() {
//        ActivityCompat.requestPermissions((Activity) this, new String[]{READ_EXTERNAL_STORAGE, WRITE_EXTERNAL_STORAGE}, PERMISSION_REQUEST_CODE);
//
//    }
//
//    @Override
//    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
//        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
//
//        switch (requestCode) {
//            case PERMISSION_REQUEST_CODE:
//                if (grantResults.length > 0) {
//                    boolean readAccepted = grantResults[0] == PackageManager.PERMISSION_GRANTED;
//                    boolean writeAccepted = grantResults[1] == PackageManager.PERMISSION_GRANTED;
//                    if (readAccepted && writeAccepted) {
////                        initializeView();
////                        if (!checkCameraPermission()) {
////                            requestCameraPermission();
////
////                        }
//                    } else {
////                        Toast.makeText(this, "Permission Denied, You cannot download the pictures", Toast.LENGTH_LONG).show();
//                        showPermisionDialog();
////
//                    }
//
//                }
//                break;
//
//            case PERMISSION_CAMERA_REQUEST_CODE:
//                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
////                    Toast.makeText(getApplicationContext(), "Permission Granted", Toast.LENGTH_SHORT).show();
//
//                    // main logic
//                } else {
//                    showPermisionDialog1();
//                }
//                break;
//        }
//    }
//
//
//    private void showPermisionDialog() {
//        android.app.AlertDialog.Builder dialog = new android.app.AlertDialog.Builder(this);
//        dialog.setMessage(getString(R.string.permission_request_msg));
//        dialog.setTitle(getString(R.string.permission_request));
//        dialog.setPositiveButton(getString(R.string.ok),
//                new DialogInterface.OnClickListener() {
//                    public void onClick(DialogInterface dialog,
//                                        int which) {
//                        requestStoragePermission();
//
//                    }
//                });
//        dialog.setNegativeButton(getString(R.string.cancel), new DialogInterface.OnClickListener() {
//            @Override
//            public void onClick(DialogInterface dialog, int which) {
//                dialog.dismiss();
//                finish();
//            }
//        });
//        android.app.AlertDialog alertDialog = dialog.create();
//        alertDialog.show();
//    }
//
//    public void showPermisionDialog1() {
//        android.app.AlertDialog.Builder dialog = new android.app.AlertDialog.Builder(this);
//        dialog.setMessage(getString(R.string.permission_request_msg));
//        dialog.setTitle(R.string.permission_request);
//        dialog.setPositiveButton(getString(R.string.ok),
//                new DialogInterface.OnClickListener() {
//                    public void onClick(DialogInterface dialog,
//                                        int which) {
////                        if (!checkCameraPermission()) {
////                            requestCameraPermission();
////
////                        }
//
//                    }
//                });
//        dialog.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() {
//            @Override
//            public void onClick(DialogInterface dialog, int which) {
//                dialog.dismiss();
//                finish();
//            }
//        });
//        android.app.AlertDialog alertDialog = dialog.create();
//        alertDialog.show();
//    }
//
//
//    @Override
//    protected void onResume() {
//        super.onResume();
//        if (mShimmerViewContainer!=null){
//            mShimmerViewContainer.startShimmer();
//        }
//
//    }
//
//    private void prepareList() {
//
//        if (adLoaded && dataLoaded) {
//
//
//            //add ad to cautionList
//            if (framesList.size() > 0 && mNativeAds.size() > 0 && framesList.size() > 3) {
//                framesList.add(4, mNativeAds.get(0));
//            }
//            if (framesList.size() > 8 && mNativeAds.size() > 1) {
//                framesList.add(8, mNativeAds.get(1));
//            }
//            if (framesList.size() > 12 && mNativeAds.size() > 2) {
//                framesList.add(12, mNativeAds.get(2));
//            }
//            if (framesList.size() > 16 && mNativeAds.size() > 3) {
//                framesList.add(16, mNativeAds.get(3));
//            }
//
////            if (mNativeAdsManager != null) {
////                if (framesList.size() > 0 && mNativeAdsManager.isLoaded()) {
////                    if(framesList.size() > 4)
////                    framesList.add(4, mNativeAdsManager.nextNativeAd());
////                    if(framesList.size() > 8)
////                    framesList.add(8, mNativeAdsManager.nextNativeAd());
////                    if(framesList.size() > 12)
////                    framesList.add(12, mNativeAdsManager.nextNativeAd());
////                    if(framesList.size() > 16)
////                    framesList.add(16, mNativeAdsManager.nextNativeAd());
////                }
////            }
//
////            frames_recycle.setHasFixedSize(true);
//            LinearLayoutManager linearVertical = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
//
//            framesListAdapter = new MyUniversalAdapter(FramesListActivity.this, fromFeatureMain, framesList);
////            framesListAdapter = new MyUniversalAdapter(FramesListActivity.this, framesList);
//
//            if(getIntent().getIntExtra("FRAME_ID", 1)==6) {
////                frames_recycle.setLayoutManager(linearVertical);
//                    frames_recycle.setItemAnimator(new DefaultItemAnimator());
//                    frames_recycle.setAdapter(framesListAdapter);
//                    mShimmerViewContainer.stopShimmer();
//                    mShimmerViewContainer.setVisibility(View.GONE);
//                    frames_recycle.setVisibility(View.VISIBLE);
////                frames_recycle.setLayoutManager(linearVertical);
//                if (fromFeatureMain.equals("OCCASION")) {
//                    frames_recycle.setLayoutManager(new GridLayoutManager(this, 2));
//                } else {
//                    frames_recycle.setLayoutManager(new GridLayoutManager(this, 1));
//                }
//                frames_recycle.setItemAnimator(new DefaultItemAnimator());
//                frames_recycle.setAdapter(framesListAdapter);
//                mShimmerViewContainer.stopShimmer();
//                mShimmerViewContainer.setVisibility(View.GONE);
//                frames_recycle.setVisibility(View.VISIBLE);
//            }else{
//                frames_recycle.setLayoutManager(linearVertical);
////              frames_recycle.setLayoutManager(new GridLayoutManager(this, 2));
//                frames_recycle.setItemAnimator(new DefaultItemAnimator());
//                frames_recycle.setAdapter(framesListAdapter);
//                mShimmerViewContainer.stopShimmer();
//                mShimmerViewContainer.setVisibility(View.GONE);
//                frames_recycle.setVisibility(View.VISIBLE);
//            }
//        }
//    }
//
//    public boolean onOptionsItemSelected(MenuItem item) {
//        int id = item.getItemId();
//
//        if (id == android.R.id.home) {
//            onBackPressed();
//        }
//        return true;
//    }
//
//
//    @Override
//    public void onBackPressed() {
//        super.onBackPressed();
////        AppHelper.displayFBAD(FramesListActivity.this);
//        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
//    }
//
//    public void setLocale(String lang) {
//        myLocale = new Locale(lang);
//        Resources res = getResources();
//        DisplayMetrics dm = res.getDisplayMetrics();
//        Configuration conf = res.getConfiguration();
////        conf.locale = myLocale;
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
//            conf.setLocale(myLocale);
//        } else {
//            conf.locale = myLocale;
//        }
////        res.updateConfiguration(conf, dm);
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
//            getApplicationContext().createConfigurationContext(conf);
//        } else {
//            res.updateConfiguration(conf, dm);
//        }
//
//        initView();
////        Intent refresh = new Intent(this, StartingActivity.class);
////        startActivity(refresh);
//    }
//
//    @Override
//    protected void onRestart() {
//        super.onRestart();
//        String app_lang = getSharedPreferences("PHOTOFR", MODE_PRIVATE).getString("Lang", "en");
//    }
//
//
//    @Override
//    public void onConfigurationChanged(Configuration newConfig) {
//        // refresh your views here
//        super.onConfigurationChanged(newConfig);
//    }
//
//    @Override
//    protected void attachBaseContext(Context base) {
//        super.attachBaseContext(LocaleHelper.onAttach(base));
//    }
//
//}
import android.content.SharedPreferences;
import android.os.AsyncTask;
import androidx.appcompat.app.AlertDialog;

public class FramesListActivity extends AppCompatActivity {

    private RecyclerView frames_recycle;
    public static final int NUMBER_OF_AD_MOB_ADS = 4;
    private static final int PERMISSION_REQUEST_CODE = 200;
    private static final int PERMISSION_CAMERA_REQUEST_CODE = 201;
    private static final int CAMERA_REQUEST = 1888;

    public static String title;
    private Locale myLocale;
    private boolean adLoaded, dataLoaded;
    private TextView head_fl;
    private RecyclerView.Adapter framesListAdapter;
    private ImageView list_back;
    private AdLoader adLoader;
    private final List<NativeAd> mNativeAds = new ArrayList<>();
    private ShimmerFrameLayout mShimmerViewContainer;
    private LinearLayout head;

    private final ArrayList<Object> framesList = new ArrayList<>();
    private String fromFeatureMain = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_frames_list);

        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);

        SharedPreferences prefs = getSharedPreferences("PHOTOFR", MODE_PRIVATE);
        String app_lang = prefs.getString("Lang", "en");

        initView();
    }

    private void initView() {
        frames_recycle = findViewById(R.id.frames_recycle);
        head_fl = findViewById(R.id.hed_fl);
        head = findViewById(R.id.head);
        head_fl.setText(R.string.app_name);

        if (getIntent().hasExtra("FROM_FEATURE")) {
            fromFeatureMain = getIntent().getStringExtra("FROM_FEATURE");
        }
        if (getIntent().hasExtra("TITLE")) {
            title = getIntent().getStringExtra("TITLE");
        }

        mShimmerViewContainer = findViewById(R.id.shimmer_view_container);
        list_back = findViewById(R.id.list_back);

        list_back.setOnClickListener(view -> onBackPressed());

        int frameId = getIntent().getIntExtra("FRAME_ID", 1);

        framesList.clear();

        switch (frameId) {
            case 1:
                framesList.addAll(SplashActivity.singleFramesList);
                setTitle(R.string.single_frame);
                head_fl.setText(R.string.single_frame);
                break;
            case 2:
                framesList.addAll(SplashActivity.greetngsFramesList);
                setTitle(R.string.blend_frame);
                head_fl.setText(R.string.blend_frame);
                break;
            case 4:
                framesList.addAll(SplashActivity.doubleFramesList);
                setTitle(R.string.double_frame);
                head_fl.setText(R.string.double_frame);
                break;
            case 5:
                framesList.addAll(SplashActivity.occasionFramesList);
                setTitle(fromFeatureMain);
                head_fl.setText(fromFeatureMain + " Photo Frames");
                head.setBackgroundColor(getResources().getColor(R.color.oc_bg));
                break;
            case 6:
                framesList.addAll(SplashActivity.occasionFramesList);
                setTitle(fromFeatureMain);
                head_fl.setText(title);
                head.setBackgroundColor(getResources().getColor(R.color.oc_bg));
                break;
            default:
                break;
        }

        dataLoaded = true;
        adLoaded = true;

        // Prepare list safely on background thread
        new PrepareListTask().execute(frameId);

        // Permission check
        if (!checkStoragePermission()) {
            requestStoragePermission();
        }
    }

    private class PrepareListTask extends AsyncTask<Integer, Void, ArrayList<Object>> {

        @Override
        protected ArrayList<Object> doInBackground(Integer... params) {
            int frameId = params[0];
            ArrayList<Object> finalList = new ArrayList<>(framesList);

            // Inject ads in background
            if (adLoaded && dataLoaded && mNativeAds.size() > 0) {
                if (finalList.size() > 3) finalList.add(4, mNativeAds.get(0));
                if (finalList.size() > 8 && mNativeAds.size() > 1) finalList.add(8, mNativeAds.get(1));
                if (finalList.size() > 12 && mNativeAds.size() > 2) finalList.add(12, mNativeAds.get(2));
                if (finalList.size() > 16 && mNativeAds.size() > 3) finalList.add(16, mNativeAds.get(3));
            }

            return finalList;
        }

        @Override
        protected void onPostExecute(ArrayList<Object> result) {
            super.onPostExecute(result);

            framesListAdapter = new MyUniversalAdapter(FramesListActivity.this, fromFeatureMain, result);

            if (getIntent().getIntExtra("FRAME_ID", 1) == 6) {
                if (fromFeatureMain.equals("OCCASION")) {
                    frames_recycle.setLayoutManager(new GridLayoutManager(FramesListActivity.this, 2));
                } else {
                    frames_recycle.setLayoutManager(new GridLayoutManager(FramesListActivity.this, 1));
                }
            } else {
                frames_recycle.setLayoutManager(new LinearLayoutManager(FramesListActivity.this, LinearLayoutManager.VERTICAL, false));
            }

            frames_recycle.setItemAnimator(new DefaultItemAnimator());
            frames_recycle.setAdapter(framesListAdapter);

            if (mShimmerViewContainer != null) {
                mShimmerViewContainer.stopShimmer();
                mShimmerViewContainer.setVisibility(View.GONE);
            }
            frames_recycle.setVisibility(View.VISIBLE);
        }
    }

    private boolean checkStoragePermission() {
        int result = ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE);
        int result1 = ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE);
        return result == android.content.pm.PackageManager.PERMISSION_GRANTED &&
                result1 == android.content.pm.PackageManager.PERMISSION_GRANTED;
    }

    private void requestStoragePermission() {
        ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE},
                PERMISSION_REQUEST_CODE);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 1) {
                boolean readAccepted = grantResults[0] == android.content.pm.PackageManager.PERMISSION_GRANTED;
                boolean writeAccepted = grantResults[1] == android.content.pm.PackageManager.PERMISSION_GRANTED;
                if (!readAccepted || !writeAccepted) {
                    showPermisionDialog();
                }
            }
        } else if (requestCode == PERMISSION_CAMERA_REQUEST_CODE) {
            if (!(grantResults.length > 0 && grantResults[0] == android.content.pm.PackageManager.PERMISSION_GRANTED)) {
                showPermisionDialog1();
            }
        }
    }

    private void showPermisionDialog() {
        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setMessage(getString(R.string.permission_request_msg));
        dialog.setTitle(getString(R.string.permission_request));
        dialog.setPositiveButton(getString(R.string.ok), (d, which) -> requestStoragePermission());
        dialog.setNegativeButton(getString(R.string.cancel), (d, which) -> {
            d.dismiss();
            finish();
        });
        dialog.show();
    }

    private void showPermisionDialog1() {
        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setMessage(getString(R.string.permission_request_msg));
        dialog.setTitle(R.string.permission_request);
        dialog.setPositiveButton(getString(R.string.ok), (d, which) -> {
            // Optionally request camera permission again
        });
        dialog.setNegativeButton(R.string.cancel, (d, which) -> {
            d.dismiss();
            finish();
        });
        dialog.show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mShimmerViewContainer != null) {
            mShimmerViewContainer.startShimmer();
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
        }
        return true;
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }

    public void setLocale(String lang) {
        myLocale = new Locale(lang);
        Resources res = getResources();
        DisplayMetrics dm = res.getDisplayMetrics();
        Configuration conf = res.getConfiguration();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            conf.setLocale(myLocale);
        } else {
            conf.locale = myLocale;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            getApplicationContext().createConfigurationContext(conf);
        } else {
            res.updateConfiguration(conf, dm);
        }

        recreate(); // safer than re-calling initView()
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        SharedPreferences prefs = getSharedPreferences("PHOTOFR", MODE_PRIVATE);
        String app_lang = prefs.getString("Lang", "en");
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocaleHelper.onAttach(base));
    }
}
