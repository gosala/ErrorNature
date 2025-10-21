package com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap;

import static java.lang.System.out;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;

import com.canhub.cropper.CropImageView;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.face.Face;
import com.google.mlkit.vision.face.FaceDetection;
import com.google.mlkit.vision.face.FaceDetector;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.CustomNative;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;

public class CropperActivity extends BaseActivity {

    final int[] rotationAngles = {90, 180, 270, 360};
    public Bitmap selectedBitmap;
    public String savePath;
    String result;
    Uri fileUri;
    LinearLayout crop;
    CropImageView cropImageView;
    ImageView cropBack;
    //  String imageType;
    int numFaces;
    Dialog noFaceFound;
    Dialog moreThanOneFace;
    Dialog saving_image;
    ImageView rotate;
    int currentRotationIndex = 0;
    Uri imageUri;
    Bitmap bitmapConverted;
    int faceChoice;
    private boolean isOutSide;
    private ProgressDialog progressDialog;
    private Bitmap resizedBitmap;

    public static Bitmap createBitmap(Bitmap bitmap, float f) {
        Matrix matrix = new Matrix();
        matrix.postRotate(f);
        if (bitmap != null) {
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } else {
            return null;
        }
    }

    private void resizeAndDetectFaces(final Bitmap bitmap) {
        new BitmapProcessingTask().execute(bitmap);
    }

    private void detectFaces(final Bitmap bitmap) {
        new AsyncTask<Void, Void, List<Face>>() {
            @Override
            protected List<Face> doInBackground(Void... voids) {
                // Perform face detection on the resized bitmap
                InputImage image = InputImage.fromBitmap(bitmap, 0);
                FaceDetector detector = FaceDetection.getClient();
                try {
                    return Tasks.await(detector.process(image));
                } catch (ExecutionException | InterruptedException e) {
                    e.printStackTrace();
                    return null;
                }
            }

            @SuppressLint("StaticFieldLeak")
            @Override
            protected void onPostExecute(List<Face> faces) {
                if (faces != null && !faces.isEmpty()) {
                    if (faces.size() > 1) {
                        moreThanOneFaces();
                    } else {
                        bitmapToUri(bitmap,faces.size());
                    }
                } else {
                    noFace();
                }
                dismissProcessingDialog();
            }
        }.execute();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cropper);


        FrameLayout frameLayout = findViewById(R.id.nativeAdView);


        if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            CustomNative.loadNativeAd(CropperActivity.this, frameLayout, getResources().getString(R.string.crop_n));
        } else {
            frameLayout.setVisibility(View.GONE);
        }
        AnalyticsLogger.logEvent(CropperActivity.this, "screen_view_crop", null);
        crop = findViewById(R.id.crop);
        cropImageView = findViewById(R.id.cropImageView);
        cropBack = findViewById(R.id.backCrop);
        rotate = findViewById(R.id.rotate);
        faceChoice = getIntent().getIntExtra("faceChoice", 0);


        if (CommonMethods.getInstance() != null && CommonMethods.getInstance().getGalleryUri() != null) {
            imageUri = CommonMethods.getInstance().getGalleryUri();
            if (imageUri != null) {
                try {
                    Bitmap bitmap = handleSamplingAndRotationBitmap(this, imageUri);
                    if (bitmap != null) {
                        int maxWidth = 720;
                        int maxHeight = 1080;
                        resizedBitmap = bitmap;
                        if (resizedBitmap != null) {
                            while (resizedBitmap.getWidth() > maxWidth || resizedBitmap.getHeight() > maxHeight) {
                                resizedBitmap = Bitmap.createScaledBitmap(resizedBitmap, resizedBitmap.getWidth() / 2, resizedBitmap.getHeight() / 2, true);
                            }
                        }
                        if (resizedBitmap != null) {
                            cropImageView.setImageBitmap(resizedBitmap);
                        }
                    } else {
                        Toast.makeText(CropperActivity.this, "Please try again", Toast.LENGTH_SHORT).show();
                        finish();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                Toast.makeText(this, "Restart Application", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Restart Application", Toast.LENGTH_SHORT).show();
        }

        Window window = CropperActivity.this.getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        window.setStatusBarColor(ContextCompat.getColor(CropperActivity.this, R.color.colorPrimary));
        readIntent();

        rotate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("rotate", getScreenName());
                if (bitmapConverted != null) {
                    rotate.setClickable(false);

                    if (bitmapConverted != null) {
                        if (currentRotationIndex != -1) {
                            if (currentRotationIndex <= 3) {
                                if (rotationAngles.length == 4) {
                                    rotateBitmap(bitmapConverted, rotationAngles[currentRotationIndex]);
                                }
                            }
                        }
                    }


                }
            }
        });


        rotate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("rotate", getScreenName());
                Bitmap rotatedBitmap = rotateBitmap(resizedBitmap, rotationAngles[currentRotationIndex]);
                if (rotatedBitmap != null) {
                    cropImageView.setImageBitmap(rotatedBitmap);
                    currentRotationIndex = (currentRotationIndex + 1) % rotationAngles.length;
                } else {
                    Log.d("rotateBitmap", "onClick: 1");
                }
            }
        });


        crop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("crop", getScreenName());
                AnalyticsLogger.logEvent(CropperActivity.this, "crop_applied", null);
                crop.setClickable(false);

                if (cropImageView.getWidth() == 0 || cropImageView.getHeight() == 0) {
                    crop.setClickable(true);
                    Toast.makeText(CropperActivity.this, "Image not ready yet. Please wait.", Toast.LENGTH_SHORT).show();
                    return;
                }

                selectedBitmap = cropImageView.getCroppedImage();
                //  savingImage();
                // new saveAndGoimag().execute();
                if (selectedBitmap != null) {
                    //CommonMethods.getInstance().setSelectedBitmapface(selectedBitmap);
                    showProcessingDialog();
                    Bitmap selectedBitmapFace = selectedBitmap.copy(Bitmap.Config.ARGB_8888, false);

                    new Thread(new Runnable() {
                        @Override
                        public void run() {
                            if (selectedBitmapFace != null) {
                                updateFaceDetection(selectedBitmapFace);
                            }


                        }
                    }).start();


                } else {
                    crop.setClickable(true);
                }


            }
        });

        cropBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("cropBack", getScreenName());
                onBackPressed();
            }
        });


    }

    int numOffaces=0;
    private void updateFaceDetection(Bitmap bitmap) {
        if (bitmap != null) {
            InputImage image = InputImage.fromBitmap(bitmap, 0);
            FaceDetector detector = FaceDetection.getClient();

            final Task<List<Face>> result = detector.process(image).addOnSuccessListener(new OnSuccessListener<List<Face>>() {
                        @Override
                        public void onSuccess(List<Face> faces) {

                            numOffaces = faces.size();
                            if (numOffaces != -1) {
                                if (numOffaces > 1) {
                                    runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            dismissProcessingDialog();
                                            moreThanOneFaces();
                                        }
                                    });

                                } else if (numOffaces == 0) {
                                    runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            dismissProcessingDialog();
                                            noFace();
                                        }
                                    });

                                } else if (numOffaces == 1) {
                                    //removeBackground(bitmap);
                                    runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            // handleFaceDetectionResult(selectedBitmapFace, numFaces);
                                            moveNextActivity(bitmap);
                                        }
                                    });

                                } else {
                                    runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            dismissProcessingDialog();
                                            noFace();
                                        }
                                    });
                                }
                            }


                        }

                    }).

                    addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            // removeBackground(bitmap);
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    // handleFaceDetectionResult(selectedBitmapFace, numFaces);
                                    moveNextActivity(bitmap);
                                }
                            });
                            /*setImageBitmap(resultBitmap);

                            Toast.makeText(getContext().getApplicationContext(), "Failed", Toast.LENGTH_LONG).show();*/
                        }
                    });
            // System.out.println(faceRectsNew);
        }

    }

    private void moveNextActivity(Bitmap foregroundBitmap) {
        if (foregroundBitmap != null) {
            if (CommonMethods.getInstance() != null) {
                String destinationPath = bitmapToUri(foregroundBitmap,faceChoice);
                // CommonMethods.getInstance().setSelectedBitmapface(foregroundBitmap);
                CommonMethods.getInstance().setSelectedBitmapface(foregroundBitmap);


                CommonMethods.getInstance().setSelectedStringFace(destinationPath);
                dismissProcessingDialog();
                //crop.setClickable(true);

                if (destinationPath != null) {
                    Log.d("Aapthi tech", "checkFailCondition: " + destinationPath);
                    if (faceChoice == 1) {
                        CommonMethods.getInstance().setUserImagePathOne(destinationPath);
                    } else if (faceChoice == 2) {
                        CommonMethods.getInstance().setUserImagePathTwo(destinationPath);
                    } else if (faceChoice == 3) {
                        CommonMethods.getInstance().setUserImagePathThree(destinationPath);
                    } else if (faceChoice == 4) {
                        CommonMethods.getInstance().setUserImagePathFour(destinationPath);
                    } else {
                        CommonMethods.getInstance().setUserImageFinalPath(destinationPath);

                    }
                } else {
                    Log.d("Fusak", "checkFailCondition:    --> null" + destinationPath);
                }
                crop.setClickable(true);
                setResult(RESULT_OK);
                finish();
            }


        }


    }

    private Bitmap rotateBitmap(Bitmap originalBitmap, int rotationAngle) {


        final float nAngle = rotationAngle;
        if (originalBitmap != null) {
            Handler handler = new Handler();
            Runnable r = new Runnable() {
                @Override
                public void run() {
                    Bitmap nbitmap = createBitmap(originalBitmap, (float) nAngle);
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (nbitmap != null) {
                                setImageToCropImageView(nbitmap);
                            }
                        }
                    });
                }

            };

            Thread t = new Thread(r);
            t.start();
        }

        return originalBitmap;
    }

    private void setImageToCropImageView(Bitmap selectedImageBitmap1) {
        if (selectedImageBitmap1 != null) {
            cropImageView.setImageBitmap(selectedImageBitmap1);
            if (currentRotationIndex != -1) {
                if (rotationAngles.length == 4) {
                    currentRotationIndex = (currentRotationIndex + 1) % rotationAngles.length;
                }
            }
            rotate.setClickable(true);
        }
    }


//    public String bitmapToUri(Bitmap bitmap) {
//        // String SAVE_PATH = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() : Environment.getExternalStorageDirectory().toString();
//
//        File imagesDirectory = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "MyAppImages");
//        if (!imagesDirectory.exists()) {
//            imagesDirectory.mkdirs();
//        }
//
//        String imageName = "image_" + System.currentTimeMillis() + ".jpg";
//        File imageFile = new File(imagesDirectory, imageName);
//
//        try (FileOutputStream outputStream = new FileOutputStream(imageFile)) {
//            bitmap.compress(Bitmap.CompressFormat.JPEG, 50, outputStream);
//            outputStream.flush();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        Log.d("pathsssss", imageFile.getAbsolutePath());
//
//        return imageFile.getAbsolutePath();
//    }
public String bitmapToUri(Bitmap bitmap, int faceCount) {
    // Always save to MyAppImages
    File imagesDirectory = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "MyAppImages");
    if (!imagesDirectory.exists()) {
        imagesDirectory.mkdirs();
    }

    String imageName = "image_" + System.currentTimeMillis() + ".jpg";
    File imageFile = new File(imagesDirectory, imageName);

    try (FileOutputStream outputStream = new FileOutputStream(imageFile)) {
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream);
        outputStream.flush();
    } catch (IOException e) {
        e.printStackTrace();
    }

    Log.d("pathsssss", "Saved in MyAppImages: " + imageFile.getAbsolutePath());

    //if only 1 face, also save in SingleFaceImages
    if (faceCount == 1) {
        File singleFaceDir = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "SingleFaceImages");
        if (!singleFaceDir.exists()) {
            singleFaceDir.mkdirs();
        }

        File singleFaceFile = new File(singleFaceDir, imageName);
        try (FileOutputStream outputStream = new FileOutputStream(singleFaceFile)) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream);
            outputStream.flush();
            Log.d("pathsssss", "Also saved in SingleFaceImages: " + singleFaceFile.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Return path from MyAppImages (primary save location)
    return imageFile.getAbsolutePath();
}



    private void showProcessingDialog() {
        if (!(isFinishing())) {
            progressDialog = new ProgressDialog(CropperActivity.this);
            progressDialog.setMessage("Running Face Detection...");
            progressDialog.setCancelable(false);
            progressDialog.show();
        }

    }

    private void dismissProcessingDialog() {
        if (!(isFinishing())) {
            if (progressDialog != null && progressDialog.isShowing()) {
                progressDialog.dismiss();
            }
        }

    }

    private void noFace() {
        if (!isFinishing()) {
            LayoutInflater inflater = getLayoutInflater();
            View alertView = inflater.inflate(R.layout.dialog_no_face, null);
            noFaceFound = new Dialog(CropperActivity.this);
            noFaceFound.requestWindowFeature(Window.FEATURE_NO_TITLE);
            noFaceFound.setContentView(alertView);
            Objects.requireNonNull(noFaceFound.getWindow()).setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            noFaceFound.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            noFaceFound.getWindow().setGravity(Gravity.CENTER);
            noFaceFound.setCancelable(false);
            final TextView ok = noFaceFound.findViewById(R.id.ok_no_faces_in);

            ok.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    AnalyticsHelper.trackClick("ok", getScreenName());
                    if (noFaceFound != null && noFaceFound.isShowing()) {
                        noFaceFound.dismiss();
                    }
                    onBackPressed();
                }
            });
            noFaceFound.show();
        }
    }

    private void moreThanOneFaces() {
        if (!isFinishing()) {
            LayoutInflater inflater = getLayoutInflater();
            View alertView = inflater.inflate(R.layout.dialog_more_than_one_face, null);
            moreThanOneFace = new Dialog(CropperActivity.this);
            moreThanOneFace.requestWindowFeature(Window.FEATURE_NO_TITLE);
            moreThanOneFace.setContentView(alertView);
            moreThanOneFace.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            moreThanOneFace.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            moreThanOneFace.getWindow().setGravity(Gravity.CENTER);
            moreThanOneFace.setCancelable(false);
            final TextView ok = moreThanOneFace.findViewById(R.id.ok_more_faces);

            ok.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    AnalyticsHelper.trackClick("ok", getScreenName());
                    if (moreThanOneFace != null && !moreThanOneFace.isShowing()) {
                        moreThanOneFace.dismiss();
                    }
                    onBackPressed();
                }
            });
            moreThanOneFace.show();
        }
    }


    private void readIntent() {
        Intent intent = getIntent();
        result = intent.getStringExtra("DATA");
        if (result != null) {
            fileUri = Uri.parse(result);
        }
    }

    public void openNextActivity() {
        if (saving_image.isShowing()) {
            saving_image.dismiss();
        }

        Log.d("pathhhhhh", savePath);

        CommonMethods.getInstance().setSelectedStringFace(savePath);

        CommonMethods.getInstance().setSelectedBitmapface(selectedBitmap);

        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
//                if (numFaces != -1) {
//                    if (numFaces > 1) {
//                        moreThanOneFaces();
//                    } else if (numFaces == 0) {
//                        noFace();
//                    } else {
//                        Intent intent = new Intent(CropperActivity.this, SelectedImage.class);
//                        startActivity(intent);
//                    }
//                }

                if (numFaces != -1) {
                    if (numFaces > 1) {
                        moreThanOneFaces();
                    } else if (numFaces == 0) {
                        noFace();
                    }
                    else{
                        Intent intent = new Intent(CropperActivity.this, SelectedImage.class);
                        intent.putExtra("numFaces",numFaces);
                        startActivity(intent);
                    }
                }

            }
        }, 3000);


    }


    public String savePhoto() {
        String str = "";
        if (selectedBitmap != null) {
            try {
                /*outputImage.setDrawingCacheEnabled(true);
                outputImage.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);*/
                Bitmap drawingCache = selectedBitmap;//outputImage.getDrawingCache();
                String str2 = "FS" + String.valueOf(System.currentTimeMillis()) + ".png";
                File file = new File(pathtoSave());

                //setImagePath(file + "/" + str2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file.getAbsolutePath() + File.separator + str2);
                // saveImageToGallery(this, file2);

                try (FileOutputStream out = new FileOutputStream(file2)) {
                    drawingCache.compress(Bitmap.CompressFormat.PNG, 100, out);
                    str = file.getAbsolutePath() + File.separator + str2;
                    if (Build.VERSION.SDK_INT < 29) {
                        addImageGallery(str);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                // outputImage.setDrawingCacheEnabled(false);
            } catch (Exception unused) {
            }

        }

        return str;

    }

    private void addImageGallery(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", str);
        contentValues.put("mime_type", "image/jpeg");
        getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
    }

    public String pathtoSave() {

        String SAVE_PATH = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() : Environment.getExternalStorageDirectory().toString();
        return new File(SAVE_PATH + "/Nature_Cartoon" + "/Cartoonface").getPath();
    }

    /*public static String pathtoSave() {
        String SAVE_PATH = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath() : Environment.getExternalStorageDirectory().toString();
        return new File(SAVE_PATH + "/Faceswap").getPath();
    }*/

    public void onBackPressed() {
        super.onBackPressed();
        AnalyticsLogger.logEvent(CropperActivity.this, "navigation_back_crop", null);
    }

    /*public static Bitmap getSelectedBitmap() {
        return selectedBitmap;
    }*/

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        // refresh your views here
        super.onConfigurationChanged(newConfig);
    }

    private Bitmap resizeBitmap(Bitmap bitmap, int targetWidth, int targetHeight) {
        if (bitmap == null) return null;
        return Bitmap.createScaledBitmap(bitmap, targetWidth, targetHeight, true);
    }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocaleHelper.onAttach(base));
    }


    public Bitmap handleSamplingAndRotationBitmap(Context context, Uri selectedImage) throws IOException {
        if (context == null || selectedImage == null) {
            throw new IllegalArgumentException("Context and selectedImage must not be null");
        }

        int MAX_HEIGHT = 1080;
        int MAX_WIDTH = 720;

        final BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;

        InputStream imageStream = null;
        try {
            imageStream = context.getContentResolver().openInputStream(selectedImage);
            if (imageStream == null) {
                throw new IOException("Unable to open input stream for the provided Uri");
            }
            BitmapFactory.decodeStream(imageStream, null, options);
        } catch (SecurityException e) {
            // Handle the security exception
            throw new IOException("Permission denied to access the URI", e);
        } finally {
            if (imageStream != null) {
                imageStream.close();
            }
        }

        // Calculate inSampleSize
        options.inSampleSize = calculateInSampleSize(options, MAX_WIDTH, MAX_HEIGHT);

        // Decode bitmap with inSampleSize set
        options.inJustDecodeBounds = false;
        Bitmap img = null;
        try {
            imageStream = context.getContentResolver().openInputStream(selectedImage);
            if (imageStream == null) {
                throw new IOException("Unable to open input stream for the provided Uri");
            }
            img = BitmapFactory.decodeStream(imageStream, null, options);
            if (img == null) {
                throw new IOException("Failed to decode bitmap from the provided Uri");
            }
        } catch (SecurityException e) {
            // Handle the security exception
            throw new IOException("Permission denied to access the URI", e);
        } finally {
            if (imageStream != null) {
                imageStream.close();
            }
        }

        // Rotate the image if required
        return rotateImageIfRequired(context, img, selectedImage);
    }

    private int calculateInSampleSize(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        final int height = options.outHeight;
        final int width = options.outWidth;
        int inSampleSize = 1;

        if (height > reqHeight || width > reqWidth) {
            final int halfHeight = height / 2;
            final int halfWidth = width / 2;

            while ((halfHeight / inSampleSize) >= reqHeight && (halfWidth / inSampleSize) >= reqWidth) {
                inSampleSize *= 2;
            }
        }

        return inSampleSize;
    }

    private Bitmap rotateImageIfRequired(Context context, Bitmap img, Uri selectedImage) throws IOException {
        InputStream input = context.getContentResolver().openInputStream(selectedImage);
        ExifInterface ei;
        if (Build.VERSION.SDK_INT > 23)
            ei = new ExifInterface(input);
        else
            ei = new ExifInterface(selectedImage.getPath());

        int orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL);

        switch (orientation) {
            case ExifInterface.ORIENTATION_ROTATE_90:
                return rotateImage(img, 90);
            case ExifInterface.ORIENTATION_ROTATE_180:
                return rotateImage(img, 180);
            case ExifInterface.ORIENTATION_ROTATE_270:
                return rotateImage(img, 270);
            default:
                return img;
        }
    }

    private Bitmap rotateImage(Bitmap img, int degree) {
        Matrix matrix = new Matrix();
        matrix.postRotate(degree);
        return Bitmap.createBitmap(img, 0, 0, img.getWidth(), img.getHeight(), matrix, true);
    }

    public class saveAndGoimag extends AsyncTask<Void, Void, String> {
        @Override
        public String doInBackground(Void... voidArr) {
            CropperActivity result = CropperActivity.this;
            result.savePath = result.savePhoto();
            out.println(savePath);
            return "";
        }

        @Override
        public void onPreExecute() {
            super.onPreExecute();
        }

        @SuppressLint("WrongConstant")
        @Override
        public void onPostExecute(String str) {
            if (CropperActivity.this.savePath.equals("")) {
                Toast.makeText(CropperActivity.this, "Couldn't save photo, error", 0).show();
            } else {
                openNextActivity();
            }
        }
    }

    private class BitmapProcessingTask extends AsyncTask<Bitmap, Void, Bitmap> {
        @Override
        protected Bitmap doInBackground(Bitmap... bitmaps) {
            if (bitmaps.length == 0 || bitmaps[0] == null) {
                return null;
            }
            Bitmap originalBitmap = bitmaps[0];
            Bitmap resizedBitmap = resizeBitmap(originalBitmap, 512, 512);
            return resizedBitmap;
        }

        @Override
        protected void onPostExecute(Bitmap resizedBitmap) {
            if (resizedBitmap != null) {
                detectFaces(resizedBitmap);
            } else {
                dismissProcessingDialog();
                Log.e("BitmapProcessingTask", "Failed to resize bitmap");
            }
        }
    }


}