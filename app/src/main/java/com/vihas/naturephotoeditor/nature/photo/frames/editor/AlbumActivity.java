package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.Manifest;
import android.app.Activity;
import android.app.PendingIntent;
import android.app.RecoverableSecurityException;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.SaveActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments.AlbumBackFrag;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments.BackFrag;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.interfaces.DelgalleryImage;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AndroidXI;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.Datastore;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.AppHelper.getAdSize;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.Home.fromFeatureMain;

public class AlbumActivity extends BaseActivity implements DelgalleryImage {

    private static final int PERMISSION_REQUEST_CODE = 200;
    LinearLayout nonIndianApps, indianApps;
    ImageView ind_one, ind_two, ind_three, ind_four;
    ImageView non_ind_one, non_ind_two, non_ind_three, non_ind_four;
    ImageView c_back;
    List<Object> framesList1 = new ArrayList<>();
    RecyclerView frames_recycle;
    MyUniversalAdapter framesListAdapter;
    MyAlbumAdapter occasionListAdapter;
    LinearLayout no_imgs;
    String fromOption = "";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_album);

        if (CloudDatabase.getFirebase()!=null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(AlbumActivity.this, "album", getResources().getString(R.string.common_n));
            }
        }

        Datastore.getOurRemote().setDelgalleryImage((DelgalleryImage) this);
        CommonMethods.getInstance().setRemovePos(-1);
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

        if (CloudDatabase.getFirebase().getOurPromotion() != null) {
            if (!CloudDatabase.getFirebase().getOurPromotion().equals("true")) {
                nonIndianApps.setVisibility(View.GONE);
                indianApps.setVisibility(View.GONE);
            } else {
                nonIndianApps.setVisibility(View.VISIBLE);
                indianApps.setVisibility(View.VISIBLE);
            }
        }

        /*if (!checkStoragePermission()) {
            requestStoragePermission();
        }*/

        AnalyticsLogger.logEvent(AlbumActivity.this, "screen_view_creations", null);

        if (android.os.Build.VERSION.SDK_INT >= 32) {
            if (ContextCompat.checkSelfPermission(AlbumActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(AlbumActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, PERMISSION_REQUEST_CODE);
            }
        } else if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
                            Manifest.permission.READ_EXTERNAL_STORAGE},
                    PERMISSION_REQUEST_CODE);
        }

        c_back = findViewById(R.id.c_back);
        c_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("c_back", getScreenName());
                //AnalyticsLogger.logEvent(SaveActivity.this, "screen_view_save", null);
                onBackPressed();
            }
        });

        if (CloudDatabase.getFirebase().getIndOurApp1icon() != null) {
            if (!CloudDatabase.getFirebase().getIndOurApp1icon().equals("")) {
                ind_one.setVisibility(View.VISIBLE);
                Glide.with(AlbumActivity.this).load(CloudDatabase.getFirebase().getIndOurApp1icon())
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
                Glide.with(AlbumActivity.this).load(CloudDatabase.getFirebase().getIndOurApp2icon())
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
                Glide.with(AlbumActivity.this).load(CloudDatabase.getFirebase().getIndOurApp3icon())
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
                Glide.with(AlbumActivity.this).load(CloudDatabase.getFirebase().getIndOurApp4icon())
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
                Glide.with(AlbumActivity.this).load(CloudDatabase.getFirebase().getNonIndOurApp1icon())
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
                Glide.with(AlbumActivity.this).load(CloudDatabase.getFirebase().getNonIndOurApp2icon())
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
                Glide.with(AlbumActivity.this).load(CloudDatabase.getFirebase().getNonIndOurApp3icon())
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
                Glide.with(AlbumActivity.this).load(CloudDatabase.getFirebase().getNonIndOurApp4icon())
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

        loadFragment(new AlbumBackFrag());

    }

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
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                   /* boolean readAccepted = grantResults[0] == PackageManager.PERMISSION_GRANTED;
                    boolean writeAccepted = grantResults[1] == PackageManager.PERMISSION_GRANTED;
                    if (readAccepted && writeAccepted) {

                    } else {
                        finish();
                    }*/

                } else {
                    finish();
                }
                break;
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
//        askRating();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
//        AppHelper.displayFBAD(AlbumActivity.this);
        AnalyticsLogger.logEvent(AlbumActivity.this, "navigation_back_creations", null);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }

    private void askRating() {
        if (!AppHelper.isRatingDone(this)) {
            // startActivity(new Intent(AlbumActivity.this, Rating.class));
        }
    }

    private final ActivityResultLauncher<IntentSenderRequest> launcher = registerForActivityResult(
            new ActivityResultContracts.StartIntentSenderForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK) {
                    Toast.makeText(this, getString(R.string.deleted), Toast.LENGTH_SHORT).show();

                    if (Datastore.getOurRemote().getUpPosition() != null) {
                        Datastore.getOurRemote().getUpPosition().updatePosition(0);
                    }
                }
            });

    @Override
    public void deletemyImage(Uri uri) {
        delete(launcher, uri);
    }

    public void delete(ActivityResultLauncher<IntentSenderRequest> launcher, Uri uri) {

        ContentResolver contentResolver = getContentResolver();

        try {

            //delete object using resolver
            contentResolver.delete(uri, null, null);
            loadFragment(new AlbumBackFrag());
        } catch (SecurityException e) {

            PendingIntent pendingIntent = null;

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {

                ArrayList<Uri> collection = new ArrayList<>();
                collection.add(uri);
                pendingIntent = MediaStore.createDeleteRequest(contentResolver, collection);

            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {

                //if exception is recoverable then again send delete request using intent
                if (e instanceof RecoverableSecurityException) {
                    RecoverableSecurityException exception = (RecoverableSecurityException) e;
                    pendingIntent = exception.getUserAction().getActionIntent();
                }
            }

            if (pendingIntent != null) {
                IntentSender sender = pendingIntent.getIntentSender();
                IntentSenderRequest request = new IntentSenderRequest.Builder(sender).build();
                launcher.launch(request);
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

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.frame_container, fragment);
//        transaction.addToBackStack(null);
        transaction.commit();
    }

}
