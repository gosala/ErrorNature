package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.adapter.GalleryImageAdapter.REQUEST_CAMERA_PERMISSION;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.ContentUris;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.SharedImageSelection;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.adapter.GalleryImageAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.adapter.GalleryRecentAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.CustomNative;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.face.ImageSaverFromImageView;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.CropperActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.PhotoData;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class InAppGalleryActivity extends BaseActivity {

    // Constants for permission requests and settings
    public static final int REQUEST_STORAGE_PERMISSION = 2;
    private static final int SETTINGS_REQUEST_CODE = 123;
    private final List<String> recentlyAddedImages = new ArrayList<>();
    private GalleryImageAdapter galleryImageAdapter = new GalleryImageAdapter();
    private final String[] appPermissions = {Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE};
    int faceChoice = 0;
    private ExecutorService executorService = Executors.newSingleThreadExecutor();
    private PhotoData photoData;
    private RecyclerView galleryRecyclerview, recentlyUsedRecyclerviewRec;
    private ImageView backiag, help;
    private ImageView demo1Rel, demo2Rel, demo3Rel, demo4Rel;
    private ImageView demo1Tick, demo2Tick, demo3Tick, demo4Tick;
    private Uri demo1Uri, demo2Uri, demo3Uri, demo4Uri;

    private LinearLayout demoViews, recentlyUsedLin;
    ImageView goToCrop;

    private GalleryRecentAdapter galleryRecentAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_in_app_gallery);
        FrameLayout nativeAD = findViewById(R.id.nativeAD);

        SharedImageSelection.clear();

        if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (CloudDatabase.getFirebase().isEnableHigheCPM()) {
                CustomNative.loadNativeAdHigh(InAppGalleryActivity.this, nativeAD, getResources().getString(R.string.in_app_high), getResources().getString(R.string.in_app), CloudDatabase.getFirebase().isEnableHigheCPM());

            } else {
                CustomNative.loadNativeAd(InAppGalleryActivity.this, nativeAD, getResources().getString(R.string.in_app));

            }
//            NativeAdManager.getInstance().showNativeAd("inapp", InAppGalleryActivity.this, nativeAD);
        }

        FirebaseAnalytics.getInstance(InAppGalleryActivity.this).logEvent("screen_view_in_app_gallery", null);
        galleryRecyclerview = findViewById(R.id.galleryRecyclerview);
        recentlyUsedLin = findViewById(R.id.recentlyUsedLin);
        recentlyUsedRecyclerviewRec = findViewById(R.id.recentlyUsedRecyclerviewRec);
        backiag = findViewById(R.id.backiag);
        demo1Rel = findViewById(R.id.demo1Rel);
        demo2Rel = findViewById(R.id.demo2Rel);
        demo3Rel = findViewById(R.id.demo3Rel);
        demo4Rel = findViewById(R.id.demo4Rel);
        demoViews = findViewById(R.id.demoViews);
        goToCrop = findViewById(R.id.goToCrop);
        demo1Tick = findViewById(R.id.demo1Tick);
        demo2Tick = findViewById(R.id.demo2Tick);
        demo3Tick = findViewById(R.id.demo3Tick);
        demo4Tick = findViewById(R.id.demo4Tick);


//        demo1Uri = new ImageSaverFromImageView().saveImageToDevice(this, demo1Rel, "demo1");
//        demo2Uri = new ImageSaverFromImageView().saveImageToDevice(this, demo2Rel, "demo2");
//        demo3Uri = new ImageSaverFromImageView().saveImageToDevice(this, demo3Rel, "demo3");
//        demo4Uri = new ImageSaverFromImageView().saveImageToDevice(this, demo4Rel, "demo4");


        /*if (CloudDatabase.getFirebase()!=null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(InAppGalleryActivity.this, "crop", CloudDatabase.getFirebase().getAdNative());
            }
        }*/

        goToCrop.setOnClickListener(v -> {
            Uri selectedUri = SharedImageSelection.getSelectedImageUri();
            if (selectedUri != null) {
                if (getIntent().hasExtra("fromscreeenss")) {
                    Intent resultIntent = new Intent();
                    resultIntent.putExtra("selected_image_uri", selectedUri.toString());
                    setResult(RESULT_OK, resultIntent);
                    finish();

                } else {
                    Intent intent = new Intent(this, CropperActivity.class);
                    CommonMethods.getInstance().setGalleryUri(selectedUri);
                    intent.putExtra("DATA", selectedUri.toString());
                    intent.putExtra("faceChoice", faceChoice);
                    intent.putExtra("PERSON", "GAL");
                    startActivity(intent);
                    finish();
                    overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                }
            } else {
                Toast.makeText(this, getString(R.string.Please_select), Toast.LENGTH_SHORT).show();
            }
        });

        faceChoice = getIntent().getIntExtra("faceChoice", 0);

        backiag.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

//        demo1Rel.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                new Handler(Looper.getMainLooper()).post(() -> {
//
//                    /*Uri savedImageUri = new ImageSaverFromImageView().saveImageToDevice(InAppGalleryActivity.this, demo1Rel);
//                    Intent intent = new Intent(InAppGalleryActivity.this, CropperActivity.class);
//                    CommonMethods.getInstance().setGalleryUri(savedImageUri);
//                    intent.putExtra("DATA", savedImageUri.toString());
//                    intent.putExtra("PERSON", "GAL");
//                    intent.putExtra("faceChoice", faceChoice);
//                    intent.putExtra("fromScreen", "findAge");
//                    startActivity(intent);
//                    finish();
//                    overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);*/
//                    SharedImageSelection.setSelectedImageUri(demo1Uri, true);
//                    updateDemoTicks(demo1Uri);
//                });
//
//            }
//        });
        demo1Rel.setOnClickListener(v -> {
            executorService.execute(() -> {
                Uri uri = new ImageSaverFromImageView().saveImageToDevice(this, demo1Rel, "demo1");
                runOnUiThread(() -> {
                    demo1Uri = uri;
                    SharedImageSelection.setSelectedImageUri(uri, true);
                    updateDemoTicks(uri, true);
                });
            });
        });


//        demo2Rel.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                new Handler(Looper.getMainLooper()).post(() -> {
//                    /*Uri savedImageUri = new ImageSaverFromImageView().saveImageToDevice(InAppGalleryActivity.this, demo2Rel);
//                    Intent intent = new Intent(InAppGalleryActivity.this, CropperActivity.class);
//                    CommonMethods.getInstance().setGalleryUri(savedImageUri);
//                    intent.putExtra("DATA", savedImageUri.toString());
//                    intent.putExtra("PERSON", "GAL");
//                    intent.putExtra("faceChoice", faceChoice);
//                    intent.putExtra("fromScreen", "findAge");
//                    startActivity(intent);
//                    finish();
//                    overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);*/
//
//                    SharedImageSelection.setSelectedImageUri(demo2Uri, true);
//                    updateDemoTicks(demo2Uri);
//                });
//            }
//        });
        demo2Rel.setOnClickListener(v -> {
            executorService.execute(() -> {
                Uri uri = new ImageSaverFromImageView().saveImageToDevice(this, demo2Rel, "demo2");
                runOnUiThread(() -> {
                    demo2Uri = uri;
                    SharedImageSelection.setSelectedImageUri(uri, true);
                    updateDemoTicks(uri, true);
                });
            });
        });

//        demo3Rel.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                new Handler(Looper.getMainLooper()).post(() -> {
//                    /*Uri savedImageUri = new ImageSaverFromImageView().saveImageToDevice(InAppGalleryActivity.this, demo3Rel);
//                    Intent intent = new Intent(InAppGalleryActivity.this, CropperActivity.class);
//                    CommonMethods.getInstance().setGalleryUri(savedImageUri);
//                    intent.putExtra("DATA", savedImageUri.toString());
//                    intent.putExtra("faceChoice", faceChoice);
//                    intent.putExtra("PERSON", "GAL");
//                    intent.putExtra("fromScreen", "findAge");
//                    startActivity(intent);
//                    finish();
//                    overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);*/
//
//                    SharedImageSelection.setSelectedImageUri(demo3Uri, true);
//                    updateDemoTicks(demo3Uri);
//                });
//            }
//        });
        demo3Rel.setOnClickListener(v -> {
            executorService.execute(() -> {
                Uri uri = new ImageSaverFromImageView().saveImageToDevice(this, demo3Rel, "demo3");
                runOnUiThread(() -> {
                    demo3Uri = uri;
                    SharedImageSelection.setSelectedImageUri(uri, true);
                    updateDemoTicks(uri, true);
                });
            });
        });

//        demo4Rel.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                new Handler(Looper.getMainLooper()).post(() -> {
//                    /*Uri savedImageUri = new ImageSaverFromImageView().saveImageToDevice(InAppGalleryActivity.this, demo4Rel);
//                    Intent intent = new Intent(InAppGalleryActivity.this, CropperActivity.class);
//                    CommonMethods.getInstance().setGalleryUri(savedImageUri);
//                    intent.putExtra("DATA", savedImageUri.toString());
//                    intent.putExtra("faceChoice", faceChoice);
//                    intent.putExtra("PERSON", "GAL");
//                    intent.putExtra("fromScreen", "findAge");
//                    startActivity(intent);
//                    finish();
//                    overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);*/
//
//                    SharedImageSelection.setSelectedImageUri(demo4Uri, true);
//                    updateDemoTicks(demo4Uri);
//
//                });
//            }
//        });
        demo4Rel.setOnClickListener(v -> {
            executorService.execute(() -> {
                Uri uri = new ImageSaverFromImageView().saveImageToDevice(this, demo4Rel, "demo4");
                runOnUiThread(() -> {
                    demo4Uri = uri;
                    SharedImageSelection.setSelectedImageUri(uri, true);
                    updateDemoTicks(uri, true);
                });
            });
        });

        findViewById(R.id.fileGoToSetting).setOnClickListener(v -> {
            Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            Uri uri = Uri.fromParts("package", getPackageName(), null);
            intent.setData(uri);
            startActivityForResult(intent, SETTINGS_REQUEST_CODE);

        });


        photoData = new PhotoData(this);

        // Check and request permissions if necessary
        if (checkAndRequestPermission()) {
            fetchLatestImages();
            setRecentlyUsed();
        }


        // Apply slide-in animations
        setSlideInAnimation(galleryRecyclerview);
        setSlideInAnimation(demoViews);


    }

    //    private void updateDemoTicks(Uri selectedUri) {
//        demo1Tick.setVisibility(Objects.equals(demo1Uri, selectedUri) ? View.VISIBLE : View.GONE);
//        demo2Tick.setVisibility(Objects.equals(demo2Uri, selectedUri) ? View.VISIBLE : View.GONE);
//        demo3Tick.setVisibility(Objects.equals(demo3Uri, selectedUri) ? View.VISIBLE : View.GONE);
//        demo4Tick.setVisibility(Objects.equals(demo4Uri, selectedUri) ? View.VISIBLE : View.GONE);
//    }
    private void updateDemoTicks(@Nullable Uri selectedUri, boolean isDemo) {
        if (!isDemo || selectedUri == null) {
            demo1Tick.setVisibility(View.GONE);
            demo2Tick.setVisibility(View.GONE);
            demo3Tick.setVisibility(View.GONE);
            demo4Tick.setVisibility(View.GONE);
            return;
        }

        demo1Tick.setVisibility(Objects.equals(demo1Uri, selectedUri) ? View.VISIBLE : View.GONE);
        demo2Tick.setVisibility(Objects.equals(demo2Uri, selectedUri) ? View.VISIBLE : View.GONE);
        demo3Tick.setVisibility(Objects.equals(demo3Uri, selectedUri) ? View.VISIBLE : View.GONE);
        demo4Tick.setVisibility(Objects.equals(demo4Uri, selectedUri) ? View.VISIBLE : View.GONE);
    }


    public boolean checkAndRequestPermission() {
        if (android.os.Build.VERSION.SDK_INT >= 32) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_STORAGE_PERMISSION);
                return false;
            } else {
                return true;
            }
        } else {
            ArrayList<String> permissionsToRequest = new ArrayList<>();
            for (String permission : appPermissions) {
                if (ContextCompat.checkSelfPermission(this, permission) != PackageManager.PERMISSION_GRANTED) {
                    permissionsToRequest.add(permission);
                }
            }
            if (permissionsToRequest.isEmpty()) {
                return true;
            }
            ActivityCompat.requestPermissions(this, permissionsToRequest.toArray(new String[0]), REQUEST_STORAGE_PERMISSION);
            return false;
        }
    }

    private void setSlideInAnimation(View view) {
        Animation animation = new TranslateAnimation(Animation.RELATIVE_TO_PARENT, -0.6f, // Start point (from left)
                Animation.RELATIVE_TO_PARENT, 0.0f,  // End point (to original position)
                Animation.RELATIVE_TO_PARENT, 0.0f,  // No vertical translation
                Animation.RELATIVE_TO_PARENT, 0.0f);
        animation.setDuration(600); // Animation duration in milliseconds
        view.startAnimation(animation);
    }


    // Handle permission request results
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_STORAGE_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                fetchLatestImages();
                setRecentlyUsed();
            } else {
                findViewById(R.id.inAppGalRecView).setVisibility(View.GONE);
                findViewById(R.id.recentlyUsedLin).setVisibility(View.GONE);
                findViewById(R.id.ManuallyGalleryPermission_Layout).setVisibility(View.VISIBLE);

            }
        }

        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                galleryImageAdapter.openCamera();
            } else {
                Toast.makeText(this, getString(R.string.Camera_permission), Toast.LENGTH_SHORT).show();
            }
        }

        if (requestCode == REQUEST_STORAGE_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                galleryImageAdapter.openGallery();
            } else {
                Toast.makeText(this, getString(R.string.Permission_denied), Toast.LENGTH_SHORT).show();
            }
        }
    }


    @SuppressLint("StaticFieldLeak")
    private void fetchLatestImages() {
        new AsyncTask<Void, Void, List<String>>() {
            @Override
            protected List<String> doInBackground(Void... voids) {
                List<String> imagePaths = new ArrayList<>();
                imagePaths.add("camera_iag"); // Placeholder for camera
                imagePaths.add("gallery_iag"); // Placeholder for gallery

                String[] projection = {MediaStore.Images.Media._ID, MediaStore.Images.Media.DATA};
                String orderBy = MediaStore.Images.Media.DATE_TAKEN + " DESC";


                String selection = MediaStore.Images.Media.MIME_TYPE + " IN (?, ?, ?)";
                String[] selectionArgs = new String[]{"image/jpeg", "image/png", "image/jpg"};


                Cursor cameraAndGalleryCursor = getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, projection, selection, selectionArgs, orderBy);

                if (cameraAndGalleryCursor != null) {
                    while (cameraAndGalleryCursor.moveToNext()) {
                        int columnIndex = cameraAndGalleryCursor.getColumnIndex(MediaStore.Images.Media.DATA);
                        String imagePath = cameraAndGalleryCursor.getString(columnIndex);
                        imagePaths.add(imagePath); // Add the image path as a string
                    }
                    cameraAndGalleryCursor.close();
                }
                return imagePaths; // Return the list of image paths
            }

            @Override
            protected void onPostExecute(List<String> imagePaths) {
                // Check if the RecyclerView and imagePaths are not null
                if (galleryRecyclerview != null && imagePaths != null && !imagePaths.isEmpty()) {
                    GridLayoutManager ss = new GridLayoutManager(InAppGalleryActivity.this, 4); // 4 columns in the grid
                    galleryRecyclerview.setLayoutManager(ss);
                    galleryImageAdapter = new GalleryImageAdapter(InAppGalleryActivity.this, InAppGalleryActivity.this, faceChoice, imagePaths);
                    galleryRecyclerview.setAdapter(galleryImageAdapter);

                    // Notify the adapter that the dataset has changed

                    if (galleryImageAdapter != null) {
                        galleryImageAdapter.notifyDataSetChanged();
                    }
                    if (galleryRecentAdapter != null) {
                    }
                    setupSharedImageListener();
                } else {
                    // Handle the null or empty state here, for example:
                    Log.e("Gallery", "RecyclerView or imagePaths is null/empty");
                    // You could also show a message to the user if needed
                }
            }
        }.execute();
    }
//    private void setRecentlyUsed() {
//        // Clear existing imageUrisCartoon list if needed
//        recentlyAddedImages.clear();
//        executorService.execute(() -> {
//            String[] projection = {
//                    MediaStore.Images.Media._ID, MediaStore.Images.Media.DATA
//            };
//            String orderBy = MediaStore.Images.Media.DATE_TAKEN + " DESC";
//            String selection = MediaStore.Images.Media.DATA + " LIKE ? OR " + MediaStore.Images.Media.DATA + " LIKE ?";
//            String[] selectionArgs = new String[]{"%fsmUserPhoto%", "%facePacksPhoto%"};
//            Cursor faceSwapCursor = null;
//            try {
//                faceSwapCursor = getContentResolver().query( MediaStore.Images.Media.EXTERNAL_CONTENT_URI, projection, selection, selectionArgs, orderBy );
//                if (faceSwapCursor != null) {
//                    while (faceSwapCursor.moveToNext()) {
//                        int columnIndex = faceSwapCursor.getColumnIndex(MediaStore.Images.Media.DATA);
//                        String imagePath = faceSwapCursor.getString(columnIndex);
//                        Uri imageUri = Uri.parse("file://" + imagePath);
//                        recentlyAddedImages.add(0, imageUri.toString());
//            // Add at the 0th position
//            } } } catch (Exception e) { Log.e("setRecentlyUsedAsync", "Error querying MediaStore", e);
//            } finally {
//                if (faceSwapCursor != null) {
//                    faceSwapCursor.close();
//                }
//            }
//             runOnUiThread(this::updateUI);
//        });
//    }

//    private void setRecentlyUsed() {
//        Log.d("InAppGallery",""+recentlyAddedImages);
//        recentlyAddedImages.clear();
//
//        executorService.execute(() -> {
//            //  Get MediaStore images
//            String[] projection = { MediaStore.Images.Media._ID, MediaStore.Images.Media.DATA };
//            String orderBy = MediaStore.Images.Media.DATE_TAKEN + " DESC";
//            String selection = MediaStore.Images.Media.DATA + " LIKE ? OR " + MediaStore.Images.Media.DATA + " LIKE ?";
//            String[] selectionArgs = new String[]{"%fsmUserPhoto%", "%facePacksPhoto%"};
//
//            Cursor cursor = null;
//            try {
//                cursor = getContentResolver().query(
//                        MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
//                        projection,
//                        selection,
//                        selectionArgs,
//                        orderBy
//                );
//
//                if (cursor != null) {
//                    while (cursor.moveToNext()) {
//                        int columnIndex = cursor.getColumnIndex(MediaStore.Images.Media.DATA);
//                        String imagePath = cursor.getString(columnIndex);
//                        Uri imageUri = Uri.parse("file://" + imagePath);
//                        recentlyAddedImages.add(0, imageUri.toString()); // add at 0 to have newest first
//                    }
//                }
//            } catch (Exception e) {
//                Log.e("setRecentlyUsedAsync", "Error querying MediaStore", e);
//            } finally {
//                if (cursor != null) cursor.close();
//            }
//
//            //  Add cropped images from MyAppImages folder
//            File croppedFolder = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "MyAppImages");
//            if (croppedFolder.exists() && croppedFolder.isDirectory()) {
//                File[] files = croppedFolder.listFiles();
//                if (files != null) {
//                    // Sort files by last modified descending (most recent first)
//                    Arrays.sort(files, (f1, f2) -> Long.compare(f2.lastModified(), f1.lastModified()));
//                    for (File file : files) {
//                        if (file.isFile()) {
//                            Uri uri = Uri.fromFile(file);
//                            recentlyAddedImages.add(0, uri.toString());
//                        }
//                    }
//                }
//            }
//
//            // Update UI on main thread
//            runOnUiThread(this::updateUI);
//        });
//    }
//private void setRecentlyUsed() {
//    recentlyAddedImages.clear();
//    Log.d("InAppGallery", "Loading recently used images...");
//
//    executorService.execute(() -> {
//        //  Get MediaStore images
//        String[] projection = { MediaStore.Images.Media._ID, MediaStore.Images.Media.DATA };
//        String orderBy = MediaStore.Images.Media.DATE_TAKEN + " DESC";
//        String selection = MediaStore.Images.Media.DATA + " LIKE ? OR " + MediaStore.Images.Media.DATA + " LIKE ?";
//        String[] selectionArgs = new String[]{"%fsmUserPhoto%", "%facePacksPhoto%"};
//
//        Cursor cursor = null;
//        try {
//            cursor = getContentResolver().query(
//                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
//                    projection,
//                    selection,
//                    selectionArgs,
//                    orderBy
//            );
//
//            if (cursor != null) {
//                while (cursor.moveToNext()) {
//                    int columnIndex = cursor.getColumnIndex(MediaStore.Images.Media.DATA);
//                    String imagePath = cursor.getString(columnIndex);
//                    Uri imageUri = Uri.parse("file://" + imagePath);
//                    recentlyAddedImages.add(0, imageUri.toString()); // newest first
//                    Log.d("RecentlyUsed", "MediaStore Image: " + imageUri.toString());
//                }
//            }
//        } catch (Exception e) {
//            Log.e("setRecentlyUsedAsync", "Error querying MediaStore", e);
//        } finally {
//            if (cursor != null) cursor.close();
//        }
//
//        //  Add cropped images from MyAppImages folder

    /// /        File croppedFolder = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "MyAppImages");
//        File croppedFolder = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "SingleFaceImages");
//        if (croppedFolder.exists() && croppedFolder.isDirectory()) {
//            File[] files = croppedFolder.listFiles();
//            if (files != null) {
//                // Sort files by last modified descending (most recent first)
//                Arrays.sort(files, (f1, f2) -> Long.compare(f2.lastModified(), f1.lastModified()));
//                for (File file : files) {
//                    if (file.isFile()) {
//                        Uri uri = Uri.fromFile(file);
//                        recentlyAddedImages.add(0, uri.toString());
//                        Log.d("RecentlyUsed", "Cropped Image: " + uri.toString());
//                    }
//                }
//            }
//        }
//
//        //  Log all URLs at once (optional, for double-check)
//        Log.d("RecentlyUsed_All", "Total images: " + recentlyAddedImages.size());
//        for (String url : recentlyAddedImages) {
//            Log.d("RecentlyUsed_All", url);
//        }
//
//        //  Update UI on main thread
//        runOnUiThread(this::updateUI);
//    });
//}
    private void setRecentlyUsed() {
        recentlyAddedImages.clear();
        Log.d("InAppGallery", "Loading recently used images...");

        executorService.execute(() -> {
            List<Pair<String, Long>> tempList = new ArrayList<>();

            // 1) Get MediaStore images
            String[] projection = {MediaStore.Images.Media._ID, MediaStore.Images.Media.DATA, MediaStore.Images.Media.DATE_TAKEN};
            String orderBy = MediaStore.Images.Media.DATE_TAKEN + " DESC";
            String selection = MediaStore.Images.Media.DATA + " LIKE ? OR " + MediaStore.Images.Media.DATA + " LIKE ?";
            String[] selectionArgs = new String[]{"%fsmUserPhoto%", "%facePacksPhoto%"};

//        Cursor cursor = null;
//        try {
//            cursor = getContentResolver().query(
//                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
//                    projection,
//                    selection,
//                    selectionArgs,
//                    orderBy
//            );
//
//            if (cursor != null) {
//                int dataIndex = cursor.getColumnIndex(MediaStore.Images.Media.DATA);
//                int dateIndex = cursor.getColumnIndex(MediaStore.Images.Media.DATE_TAKEN);
//                while (cursor.moveToNext()) {
//                    String imagePath = cursor.getString(dataIndex);
//                    long dateTaken = cursor.getLong(dateIndex);
//                    Uri imageUri = Uri.fromFile(new File(imagePath));
//                    tempList.add(new Pair<>(imageUri.toString(), dateTaken));
//                }
//            }
//        } catch (Exception e) {
//            Log.e("setRecentlyUsedAsync", "Error querying MediaStore", e);
//        } finally {
//            if (cursor != null) cursor.close();
//        }
            Cursor cursor = null;
            try {
                cursor = getContentResolver().query(
                        MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                        new String[]{
                                MediaStore.Images.Media._ID,
                                MediaStore.Images.Media.DATE_TAKEN
                        },
                        selection,
                        selectionArgs,
                        orderBy
                );

                if (cursor != null) {
                    int idIndex = cursor.getColumnIndexOrThrow(MediaStore.Images.Media._ID);
                    int dateIndex = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATE_TAKEN);

                    while (cursor.moveToNext()) {
                        long id = cursor.getLong(idIndex);
                        long dateTaken = cursor.getLong(dateIndex);

                        Uri imageUri = ContentUris.withAppendedId(
                                MediaStore.Images.Media.EXTERNAL_CONTENT_URI, id);

                        tempList.add(new Pair<>(imageUri.toString(), dateTaken));
                        Log.d("RecentlyUsed_Debug", "Added from MediaStore: " + imageUri);
                    }
                }
            } catch (Exception e) {
                Log.e("setRecentlyUsedAsync", "Error querying MediaStore", e);
            } finally {
                if (cursor != null) cursor.close();
            }


            //Add cropped images from SingleFaceImages
            File croppedFolder = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "SingleFaceImages");
            if (croppedFolder.exists() && croppedFolder.isDirectory()) {
                File[] files = croppedFolder.listFiles();
                if (files != null) {
                    for (File file : files) {
                        if (file.isFile()) {
                            tempList.add(new Pair<>(Uri.fromFile(file).toString(), file.lastModified()));
                        }
                    }
                }
            }

            // 3) Sort everything by timestamp descending
            Collections.sort(tempList, (p1, p2) -> Long.compare(p2.second, p1.second));

            // 4) Push into recentlyAddedImages
            for (Pair<String, Long> pair : tempList) {
                recentlyAddedImages.add(pair.first);
            }

            Log.d("RecentlyUsed_All", "Total images: " + recentlyAddedImages.size());

            // Update UI
            runOnUiThread(this::updateUI);
        });
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        executorService.shutdownNow();
    }

    @SuppressLint("NotifyDataSetChanged")
    private void updateUI() {
        if (!isFinishing() && !isDestroyed()) {
            if (recentlyAddedImages.isEmpty()) {
                recentlyUsedLin.setVisibility(View.GONE);
            } else {
                recentlyUsedLin.setVisibility(View.VISIBLE);
            }
            if (recentlyUsedRecyclerviewRec != null && !recentlyAddedImages.isEmpty()) {
                LinearLayoutManager recentlyUsedLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
                recentlyUsedRecyclerviewRec.setLayoutManager(recentlyUsedLayoutManager);
                galleryRecentAdapter = new GalleryRecentAdapter(this, this, recentlyAddedImages, faceChoice);
                recentlyUsedRecyclerviewRec.setAdapter(galleryRecentAdapter);
                galleryRecentAdapter.notifyDataSetChanged();

                // Call only if galleryImageAdapter is already set
                if (galleryImageAdapter != null) {
                    setupSharedImageListener();
                }
            }
        }
    }

    private void setupSharedImageListener() {
        SharedImageSelection.setListener(() -> {
            if (galleryImageAdapter != null) {
                galleryImageAdapter.notifyDataSetChanged();
            }
            if (galleryRecentAdapter != null) {
                galleryRecentAdapter.notifyDataSetChanged();
            }
            // Call demo tick update too
            Uri selectedUri = SharedImageSelection.getSelectedImageUri();
            boolean isDemo = SharedImageSelection.isDemoImageSelected();
            if (isDemo) {
                updateDemoTicks(selectedUri, true);
                Log.d("InAppGAllery", "" + isDemo);
            } else {
                updateDemoTicks(null, false); // hide all demo ticks
                Log.d("InAppGAllery", "" + isDemo);
            }
        });
    }

    // Handle results from the settings activity and other activities
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);


        if (requestCode == SETTINGS_REQUEST_CODE) {
            if (android.os.Build.VERSION.SDK_INT >= 32) {
                if (ContextCompat.checkSelfPermission(InAppGalleryActivity.this, Manifest.permission.READ_MEDIA_IMAGES) == PackageManager.PERMISSION_GRANTED) {
                    findViewById(R.id.ManuallyGalleryPermission_Layout).setVisibility(View.GONE);
                    findViewById(R.id.inAppGalRecView).setVisibility(View.VISIBLE);
                    findViewById(R.id.recentlyUsedLin).setVisibility(View.VISIBLE);
                    fetchLatestImages();
                    setRecentlyUsed();


                } else {
                    findViewById(R.id.inAppGalRecView).setVisibility(View.GONE);
                    findViewById(R.id.recentlyUsedLin).setVisibility(View.GONE);
                    findViewById(R.id.ManuallyGalleryPermission_Layout).setVisibility(View.VISIBLE);

                }
            } else {
                if (ContextCompat.checkSelfPermission(InAppGalleryActivity.this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                    findViewById(R.id.ManuallyGalleryPermission_Layout).setVisibility(View.GONE);
                    findViewById(R.id.inAppGalRecView).setVisibility(View.VISIBLE);
                    findViewById(R.id.recentlyUsedLin).setVisibility(View.VISIBLE);
                    fetchLatestImages();
                    setRecentlyUsed();


                } else {
                    findViewById(R.id.inAppGalRecView).setVisibility(View.GONE);
                    findViewById(R.id.recentlyUsedLin).setVisibility(View.GONE);
                    findViewById(R.id.ManuallyGalleryPermission_Layout).setVisibility(View.VISIBLE);
                }
            }

        }

        if (requestCode == 101 && resultCode == -1 && data != null) {
            Uri uri = data.getData();
            if (uri != null) {
                //gallery
                Log.d("uri_checking", "called runface detection ");
                if (getIntent().hasExtra("fromscreeenss")) {
                    Intent resultIntent = new Intent();
                    resultIntent.putExtra("selected_image_uri", uri.toString());
                    setResult(RESULT_OK, resultIntent);
                    finish();

                } else {
                    Intent intent = new Intent(InAppGalleryActivity.this, CropperActivity.class);
                    CommonMethods.getInstance().setGalleryUri(uri);
                    intent.putExtra("DATA", uri);
                    intent.putExtra("PERSON", "GAL");
                    intent.putExtra("faceChoice", faceChoice);
                    intent.putExtra("fromScreen", "findAge");
                    startActivity(intent);
                    finish();
                    overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                }


            } else {
                Log.d("uri_checking", "onActivityResult: null2 ");

            }
        } else if (resultCode == -1 && requestCode == 11) {
            if (photoData != null && photoData.getUriPath() != null) {
                Uri uri = Uri.fromFile(new File(photoData.getUriPath()));
                if (uri != null) {
                    if (getIntent().hasExtra("fromscreeenss")) {
                        Intent resultIntent = new Intent();
                        resultIntent.putExtra("selected_image_uri", uri.toString());
                        setResult(RESULT_OK, resultIntent);
                        finish();

                    } else {
                        Intent intent = new Intent(InAppGalleryActivity.this, CropperActivity.class);
                        CommonMethods.getInstance().setGalleryUri(uri);
                        intent.putExtra("DATA", uri);
                        intent.putExtra("PERSON", "CAM");
                        intent.putExtra("fromScreen", "findAge");
                        intent.putExtra("faceChoice", faceChoice);
                        startActivity(intent);
                        finish();
                        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                    }

                }

                //camera
            } else {
                Log.d("uri_checking", "onActivityResult: null1 ");
            }
        } else {
            Log.d("uri_checking", "photodata: null1 ");
        }

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        AnalyticsLogger.logEvent(this, "navigation_back_in_app_gallery", null);
//        FirebaseAnalytics.getInstance(InAppGalleryActivity.this).logEvent("navigation_back_in_app_gallery", null);
        finish();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);

    }

}

