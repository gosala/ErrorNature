package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;

import static android.content.ContentValues.TAG;
import static androidx.core.content.ContextCompat.getSystemService;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.sObj;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.AlarmReceiverMorn;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.CustomNative;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.FaceSwapFramesActivity;

public class PreHomeActivity extends BaseActivity {

    RelativeLayout aiFeatures;
    RelativeLayout framesFeature;
    RelativeLayout homeButton;
    RelativeLayout singleFrames;
    RelativeLayout blendFrames;
    private NativeAd nativeAd;
    public SharedPreferences sharedPrefs;

    boolean itemSubscribed;

    private static final int PERMISSION_CAMERA_REQUEST_CODE = 201;
    private static final int PERMISSION__STORAGE_REQUEST_CODE = 200;
    private static final int PERMISSION_COLLAGE_EDITOR = 11;
    private static final int STORAGE_PERMISSION_CREATIONS = 3;

    private boolean isSingleFrameSelected;
    private boolean isDoubleFrameSelected;
    private boolean isBlendFrameSelected;
    FrameLayout ad_at_pre_home;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pre_home);

        aiFeatures = findViewById(R.id.ai_features);
        framesFeature = findViewById(R.id.frames_features);
        homeButton = findViewById(R.id.home_button);
        singleFrames = findViewById(R.id.single_frmaes);
        blendFrames = findViewById(R.id.blend_frames);
        ad_at_pre_home = findViewById(R.id.ad_at_pre_home);

        isSingleFrameSelected = false;
        isDoubleFrameSelected = false;
        isBlendFrameSelected = false;

        sharedPrefs = getSharedPreferences("SUBSCRIBE", Context.MODE_PRIVATE);


        itemSubscribed = sharedPrefs.getBoolean("ITEM_OWNED", false);

        // CommonMethods.getInstance().disableAds();

        if (itemSubscribed) {
            CommonMethods.getInstance().disableAds();
            CommonMethods.getInstance().setUniversalAppOpen(false);
        }
        if (CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            CustomNative.loadNativeAd(this, ad_at_pre_home, getResources().getString(R.string.common_n));
        } else {
            if (ad_at_pre_home != null) {
                ad_at_pre_home.setVisibility(View.GONE);
            }
        }
        //loadUnifiedNativeAD();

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


        if (CloudDatabase.getFirebase().isEnableFaceSwap()) {
            aiFeatures.setVisibility(View.VISIBLE);
        } else {
            aiFeatures.setVisibility(View.GONE);
        }
        homeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                homeButton.setClickable(false);
                singleFrames.setClickable(false);
                framesFeature.setClickable(false);
                aiFeatures.setClickable(false);
                blendFrames.setClickable(false);
                Intent intent = new Intent(PreHomeActivity.this, Home.class);
                intent.putExtra("fromSave", "true");
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
            }
        });
        aiFeatures.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (CommonMethods.getInstance() != null) {

                    if (CloudDatabase.getFirebase().getNewSinglefaceSwapCategoriesJson() != null) {
                        if (!CloudDatabase.getFirebase().getNewSinglefaceSwapCategoriesJson().equals("")) {
                            String jsonString = CloudDatabase.getFirebase().getNewSinglefaceSwapCategoriesJson();
                            CommonMethods.getInstance().setCommonFaceSwapJson(jsonString);
                        }
                    }

                }


                Intent i = new Intent(PreHomeActivity.this, FaceSwapFramesActivity.class);
                i.putExtra("FROM_FEATURE", "FACE_SWAP");
                i.putExtra("FRAME_ID", 1);
                startActivity(i);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();

            }
        });
        framesFeature.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                isSingleFrameSelected = false;
                isDoubleFrameSelected = true;
                isBlendFrameSelected = false;

                if (android.os.Build.VERSION.SDK_INT >= 32) {
                    if (ContextCompat.checkSelfPermission(PreHomeActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(PreHomeActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, PERMISSION__STORAGE_REQUEST_CODE);
                    } else if (ContextCompat.checkSelfPermission(PreHomeActivity.this, Manifest.permission.CAMERA)
                            != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(PreHomeActivity.this,
                                new String[]{Manifest.permission.CAMERA},
                                PERMISSION_CAMERA_REQUEST_CODE);

                    } else {
                        startActivity(new Intent(PreHomeActivity.this, BlendFrames.class)
                                .putExtra("FROM_FEATURE", "DOUBLE")
                                .putExtra("FRAME_ID", 3));
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        finish();

                    }
                } else if (ContextCompat.checkSelfPermission(PreHomeActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(PreHomeActivity.this,
                            new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
                                    Manifest.permission.READ_EXTERNAL_STORAGE},
                            PERMISSION__STORAGE_REQUEST_CODE);
                } else if (ContextCompat.checkSelfPermission(PreHomeActivity.this, Manifest.permission.CAMERA)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(PreHomeActivity.this,
                            new String[]{Manifest.permission.CAMERA},
                            PERMISSION_CAMERA_REQUEST_CODE);

                } else {
                    startActivity(new Intent(PreHomeActivity.this, BlendFrames.class)
                            .putExtra("FROM_FEATURE", "DOUBLE")
                            .putExtra("FRAME_ID", 3));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();

                }
            }
        });
        singleFrames.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                isSingleFrameSelected = true;
                isDoubleFrameSelected = false;
                isBlendFrameSelected = false;


                if (android.os.Build.VERSION.SDK_INT >= 32) {
                    if (ContextCompat.checkSelfPermission(PreHomeActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(PreHomeActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, PERMISSION__STORAGE_REQUEST_CODE);
                    } else if (ContextCompat.checkSelfPermission(PreHomeActivity.this, Manifest.permission.CAMERA)
                            != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(PreHomeActivity.this,
                                new String[]{Manifest.permission.CAMERA},
                                PERMISSION_CAMERA_REQUEST_CODE);

                    } else {
                        Intent i = new Intent(PreHomeActivity.this, BlendFrames.class);
                        i.putExtra("FROM_FEATURE", "SINGLE");
                        i.putExtra("FRAME_ID", 1);
                        startActivity(i);
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        finish();

                    }
                } else if (ContextCompat.checkSelfPermission(PreHomeActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(PreHomeActivity.this,
                            new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
                                    Manifest.permission.READ_EXTERNAL_STORAGE},
                            PERMISSION__STORAGE_REQUEST_CODE);
                } else if (ContextCompat.checkSelfPermission(PreHomeActivity.this, Manifest.permission.CAMERA)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(PreHomeActivity.this,
                            new String[]{Manifest.permission.CAMERA},
                            PERMISSION_CAMERA_REQUEST_CODE);

                } else {
                    Intent i = new Intent(PreHomeActivity.this, BlendFrames.class);
                    i.putExtra("FROM_FEATURE", "SINGLE");
                    i.putExtra("FRAME_ID", 1);
                    startActivity(i);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();

                }

            }
        });
        blendFrames.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                isSingleFrameSelected = false;
                isDoubleFrameSelected = false;
                isBlendFrameSelected = true;


                if (android.os.Build.VERSION.SDK_INT >= 32) {
                    if (ContextCompat.checkSelfPermission(PreHomeActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(PreHomeActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, PERMISSION__STORAGE_REQUEST_CODE);
                    } else if (ContextCompat.checkSelfPermission(PreHomeActivity.this, Manifest.permission.CAMERA)
                            != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(PreHomeActivity.this,
                                new String[]{Manifest.permission.CAMERA},
                                PERMISSION_CAMERA_REQUEST_CODE);

                    } else {
                        startActivity(new Intent(PreHomeActivity.this, BlendFrames.class)
                                .putExtra("FROM_FEATURE", "BLEND")
                                .putExtra("FRAME_ID", 2));
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        finish();

                    }
                } else if (ContextCompat.checkSelfPermission(PreHomeActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(PreHomeActivity.this,
                            new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
                                    Manifest.permission.READ_EXTERNAL_STORAGE},
                            PERMISSION__STORAGE_REQUEST_CODE);
                } else if (ContextCompat.checkSelfPermission(PreHomeActivity.this, Manifest.permission.CAMERA)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(PreHomeActivity.this,
                            new String[]{Manifest.permission.CAMERA},
                            PERMISSION_CAMERA_REQUEST_CODE);

                } else {
                    startActivity(new Intent(PreHomeActivity.this, BlendFrames.class)
                            .putExtra("FROM_FEATURE", "BLEND")
                            .putExtra("FRAME_ID", 2));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();

                }

            }
        });
        if (!getIntent().hasExtra("fromSave")) {
            showOnlauncAd();
        } else {
           /* if (CloudDatabase.getFirebase().getRatingAtHome() != null) {
                if (CloudDatabase.getFirebase().getRatingAtHome().equals("true")) {
                    if (!AppHelper.isRatingDone(this)) {
                        startActivity(new Intent(Home.this, Rating.class));
                    }
                }
            }*/
        }

    }

    private void showOnlauncAd() {
        if (CloudDatabase.getFirebase().getShowInterstitialOnLaunchExp() != null) {
            if (CloudDatabase.getFirebase().getShowInterstitialOnLaunchExp().equals("true")) {
                if (sObj != null) {
                }
//                startActivity(new Intent(Home.this, LoadingAd.class));
            }
        }
    }

    @Override
    public void onBackPressed() {
        // super.onBackPressed();
        Intent intent = new Intent(PreHomeActivity.this, Home.class);
        intent.putExtra("fromSave", "true");
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        finish();


        // overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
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
        if (requestCode == PERMISSION__STORAGE_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                //openCamera();

                if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(this,
                            new String[]{Manifest.permission.CAMERA},
                            PERMISSION_CAMERA_REQUEST_CODE);
                }
            } else {

                showStoragePermisionDialog();

            }
        }
        if (requestCode == PERMISSION_CAMERA_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                //openGallery();



                if (isSingleFrameSelected) {

                    Intent i = new Intent(PreHomeActivity.this, BlendFrames.class);
                    i.putExtra("FROM_FEATURE", "SINGLE");
                    i.putExtra("FRAME_ID", 1);
                    startActivity(i);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();

                } else if (isDoubleFrameSelected) {
                    startActivity(new Intent(PreHomeActivity.this, BlendFrames.class)
                            .putExtra("FROM_FEATURE", "DOUBLE")
                            .putExtra("FRAME_ID", 3));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();
                } else {

                    startActivity(new Intent(PreHomeActivity.this, BlendFrames.class)
                            .putExtra("FROM_FEATURE", "BLEND")
                            .putExtra("FRAME_ID", 2));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();


                }


            } else {
                Bundle bundle = new Bundle();
                bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "camera_permissions_cancel");
                if (mFirebaseAnalytics != null) {
                    mFirebaseAnalytics.logEvent("camera_permissions_cancel", bundle);
                }
                showPermisionDialog1();
            }
        }
        if (requestCode == STORAGE_PERMISSION_CREATIONS) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // creation();
            } else {
                Toast.makeText(PreHomeActivity.this, getString(R.string.Gallery_denied), Toast.LENGTH_SHORT).show();
            }
        }


    }

    private void showStoragePermisionDialog() {
        android.app.AlertDialog.Builder dialog = new android.app.AlertDialog.Builder(this);
        dialog.setMessage(getString(R.string.permission_request_msg));
        dialog.setTitle(getString(R.string.permission_request));
        dialog.setCancelable(false);
        dialog.setPositiveButton(getString(R.string.ok),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,
                                        int which) {
                        dialog.dismiss();
//                        requestStoragePermission(0);
                        if (android.os.Build.VERSION.SDK_INT >= 32) {
                            if (ContextCompat.checkSelfPermission(PreHomeActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                                ActivityCompat.requestPermissions(PreHomeActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, PERMISSION__STORAGE_REQUEST_CODE);
                            }
                        } else if (ContextCompat.checkSelfPermission(PreHomeActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                                != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(PreHomeActivity.this,
                                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
                                            Manifest.permission.READ_EXTERNAL_STORAGE},
                                    PERMISSION__STORAGE_REQUEST_CODE);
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
        dialog.setPositiveButton(getString(R.string.ok),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,
                                        int which) {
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

    public boolean checkCameraPermission() {

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_DENIED) {
            return false;
        }

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            // Permission is not granted
            return false;
        }
        return true;
    }

    public void requestCameraPermission() {
        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA_REQUEST_CODE);

    }

    private void setAlarm() {

        SharedPreferences prefs = getSharedPreferences("Notifications_Frame", MODE_PRIVATE);
        boolean startServ = prefs.getBoolean("STARTSERVICE", true);
        if (startServ) {
            Log.d("checkComeTOscree", "yhe");

            Log.d("checkComeTOscree1", "yhe");
            AlarmManager alarmMgr = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
            Intent receiverIntent = new Intent(getApplicationContext(), AlarmReceiverMorn.class);
            PendingIntent alarmIntent = PendingIntent.getBroadcast(getApplicationContext(), 0, receiverIntent, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
           /* Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(Calendar.HOUR_OF_DAY, 8);
            calendar.set(Calendar.MINUTE, 30);
            if (alarmMgr != null) {
                alarmMgr.setRepeating(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(),AlarmManager.INTERVAL_DAY, alarmIntent);
            }*/
            long nextNotificationTime = System.currentTimeMillis() + (24 * 60 * 60 * 1000);

            if (alarmMgr != null) {
                alarmMgr.setRepeating(AlarmManager.RTC_WAKEUP, nextNotificationTime, 24 * 60 * 60 * 1000, alarmIntent);
            }
            SharedPreferences.Editor editorService = getSharedPreferences("Notifications_Frame", MODE_PRIVATE).edit();
            editorService.putBoolean("STARTSERVICE", false);
            editorService.apply();





            /*Calendar c = Calendar.getInstance();
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String reg_date = df.format(c.getTime());
            long old = c.getTimeInMillis();
            c.add(Calendar.DATE, 0);  // number of days to add
            c.set(Calendar.HOUR_OF_DAY, 0);
            c.set(Calendar.MINUTE, 5);
            c.set(Calendar.SECOND, 0);
            String end_date = df.format(c.getTime());
            long newT = c.getTimeInMillis();
//            cancelJobs();
//            setService(newT - old);

            SharedPreferences sharedpreferences = getSharedPreferences("NATURE_MESSAGE_COUNT", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedpreferences.edit();
            editor.putInt("Message", 0);
            editor.apply();

//            Toast.makeText(Home.this, "RECEIVER", Toast.LENGTH_LONG).show();

            AlarmManager alarmMgr = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
            Intent receiverIntent = new Intent(getApplicationContext(), AlarmReceiverMorn.class);
            PendingIntent alarmIntent = PendingIntent.getBroadcast(getApplicationContext(), 0, receiverIntent, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(Calendar.HOUR_OF_DAY, 8);
            calendar.set(Calendar.MINUTE, 30);
            if (alarmMgr != null) {
                alarmMgr.setRepeating(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(),
                        AlarmManager.INTERVAL_DAY, alarmIntent);

            }
            SharedPreferences.Editor editorService = getSharedPreferences("Notifications_Frame", MODE_PRIVATE).edit();
            editorService.putBoolean("STARTSERVICE", false);
            editorService.apply();*/


            // Log.d("checkkknum",number+"");


           /* Intent intent = new Intent(this, AboutAppReminderBroadcast.class);
            PendingIntent pendingIntent = PendingIntent.getBroadcast(this, number, intent, PendingIntent.FLAG_IMMUTABLE );
            AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());*/

//            long nextNotificationTime = System.currentTimeMillis() + (24 * 60 * 60 * 1000);

           /* alarmManager.setRepeating(AlarmManager.RTC_WAKEUP,nextNotificationTime ,  24 * 60 * 60 * 1000, pendingIntent);
            SharedPreferences.Editor editorService = getSharedPreferences("Notifications_Frame", MODE_PRIVATE).edit();
            editorService.putBoolean("STARTSERVICE", true);
            editorService.apply();*/


            /*if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                Log.d("checkComeTOscree1","yhe");
                AlarmManager alarmMgr = (AlarmManager) getSystemService(Context.ALARM_SERVICE);

                if (true){
                    Log.d("checkComeTOscree2","yhe");
                    Intent receiverIntent = new Intent(getApplicationContext(), AlarmReceiverMorn.class);
                    PendingIntent alarmIntent = PendingIntent.getBroadcast(getApplicationContext(), 0, receiverIntent, PendingIntent.FLAG_IMMUTABLE);
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    calendar.set(Calendar.HOUR_OF_DAY, 8);
                    calendar.set(Calendar.MINUTE, 30);
                    if (alarmMgr != null) {
                        alarmMgr.setRepeating(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(),
                                AlarmManager.INTERVAL_DAY, alarmIntent);

                        SharedPreferences.Editor editorService = getSharedPreferences("Notifications_Frame", MODE_PRIVATE).edit();
                        editorService.putBoolean("STARTSERVICE", false);
                        editorService.apply();
                    }
                }

            }
            else {
                Log.d("checkComeTOscree3","yhe");
                AlarmManager alarmMgr = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
                Intent receiverIntent = new Intent(getApplicationContext(), AlarmReceiverMorn.class);
                PendingIntent alarmIntent = PendingIntent.getBroadcast(getApplicationContext(), 0, receiverIntent, PendingIntent.FLAG_IMMUTABLE );
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                calendar.set(Calendar.HOUR_OF_DAY, 8);
                calendar.set(Calendar.MINUTE, 30);
                if (alarmMgr != null) {
                    alarmMgr.setRepeating(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(),AlarmManager.INTERVAL_DAY, alarmIntent);
                }
                SharedPreferences.Editor editorService = getSharedPreferences("Notifications_Frame", MODE_PRIVATE).edit();
                editorService.putBoolean("STARTSERVICE", false);
                editorService.apply();
            }*/







            /*AlarmManager alarmMgr = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
            Intent receiverIntent = new Intent(getApplicationContext(), AlarmReceiverMorn.class);
            PendingIntent alarmIntent = PendingIntent.getBroadcast(getApplicationContext(), 0, receiverIntent, 0);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            calendar.set(Calendar.HOUR_OF_DAY, 7);

            if (alarmMgr != null) {
                alarmMgr.setRepeating(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(),
                        AlarmManager.INTERVAL_DAY, alarmIntent);
            }*/

        }

       /* SharedPreferences prefs = getSharedPreferences("Notifications_Cal", MODE_PRIVATE);
        boolean startServ = prefs.getBoolean("STARTSERVICE", true);
        if (startServ) {
            *//**
         1.This will fire only simple notification with text and image it only app about feature notification.
         2.As per Requirement you can change the Notification Design and Everything in AboutAppReminderBroadcast Class
         3.inculcated Android 13 Permissions
         *//*

            Intent intent = new Intent(this, AboutAppReminderBroadcast.class);
            PendingIntent pendingIntent = PendingIntent.getBroadcast(this, number, intent, PendingIntent.FLAG_IMMUTABLE);
            AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());

            // Calculate the time for the next notification after 24 hours
            long nextNotificationTime = System.currentTimeMillis() + (24 * 60 * 60 * 1000);

            alarmManager.setRepeating(AlarmManager.RTC_WAKEUP, nextNotificationTime, 24 * 60 * 60 * 1000, pendingIntent);
            SharedPreferences.Editor editor = getSharedPreferences("Notifications_Cal", MODE_PRIVATE).edit();
            editor.putBoolean("STARTSERVICE", false);
            editor.apply();

        }*/
    }
}