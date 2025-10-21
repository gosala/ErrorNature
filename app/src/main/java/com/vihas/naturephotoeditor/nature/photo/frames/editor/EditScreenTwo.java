package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.app.AlertDialog;
import android.content.ContentValues;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.MediaStore.Images.Media;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest.Builder;
//import com.google.android.gms.ads.InterstitialAd;

import java.io.File;
import java.io.FileInputStream;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

import static android.widget.Toast.LENGTH_SHORT;

public class EditScreenTwo extends BaseActivity {
    private static final int CAMERA_REQUEST = 1888;
    /* access modifiers changed from: private */
    public static int RESULT_LOAD_IMAGE = 1;
    public static Uri imageUri;
    private AlertDialog dialog;
    private SandboxView global;
    /* access modifiers changed from: private */
    public File imageFile;
    private boolean isOutSide = false;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_frame);
        LinearLayout l1 = (LinearLayout) findViewById(R.id.imageLay1);
        LinearLayout frame = (LinearLayout) findViewById(R.id.bg_frame);
        final FrameLayout frameLay = (FrameLayout) findViewById(R.id.FrameLayout1);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.bglay);
//        int pos = getIntent().getExtras().getInt(DBhelper.EMP_ID);
        SandboxView imag1 = new SandboxView(this, null, 0);
        imag1.setActivit2(this);
        l1.addView(imag1);
        if (CloudDatabase.getFirebase() != null) {
            if (CloudDatabase.getFirebase().getEnableScreenInterstitials() != null) {
                if (CloudDatabase.getFirebase().getEnableScreenInterstitials().equals("true")) {
                    InterstitialAdManager.getInstance().loadInterstitialAd(EditScreenTwo.this, getResources().getString(R.string.result_inter_high), getResources().getString(R.string.result_inter_n), "result", CloudDatabase.getFirebase().isOnLaunchInterstitial());
                }
            }
        }
//        frame.setBackgroundResource(UtilMy.imageIDs[pos].intValue());
       // frame.setBackgroundResource(R.drawable.single_1);
        /*((ImageView) findViewById(R.id.whatsapp)).setOnClickListener(new OnClickListener() {
            public void onClick(View v) {
                frameLay.setDrawingCacheEnabled(true);
                Bitmap save = frameLay.getDrawingCache();

                String imgPath = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R)?
                        Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath()
                        :Environment.getExternalStorageDirectory().toString();

                File sdCardFile = new File(imgPath);
//                File sdCardFile = Environment.getExternalStorageDirectory();
                if (sdCardFile.canWrite()) {
                    File viewerFile = new File(sdCardFile, "WeddingPhotoFrames");
                    viewerFile.mkdirs();
                    EditScreenTwo.this.imageFile = new File(viewerFile, "WeddingPhotoFrames.png");
                    if (EditScreenTwo.this.imageFile.exists()) {
                        EditScreenTwo.this.imageFile.delete();
                    }
                    try {
                        EditScreenTwo.this.imageFile.createNewFile();
                        FileOutputStream fileStream = new FileOutputStream(EditScreenTwo.this.imageFile);
                        save.compress(CompressFormat.PNG, 100, fileStream);
                        fileStream.close();
                        Intent i = new Intent("android.intent.action.SEND");
                        i.setType("image/*");

                        Uri uri = FileProvider.getUriForFile(EditScreenTwo.this, BuildConfig.APPLICATION_ID + ".provider", EditScreenTwo.this.imageFile);

                        i.putExtra("android.intent.extra.STREAM", uri);

                        EditScreenTwo.this.startActivity(i);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                frameLay.setDrawingCacheEnabled(false);
            }
        });
        ((ImageView) findViewById(R.id.save)).setOnClickListener(new OnClickListener() {
            public void onClick(View v) {
                final InterstitialAd mInterstitial = new InterstitialAd(EditScreenTwo.this);
                mInterstitial.setAdUnitId("ca-app-pub-1243010554847983/6189086712");
                mInterstitial.setAdListener(new AdListener() {
                    public void onAdLoaded() {
                        super.onAdLoaded();
                        if (mInterstitial.isLoaded()) {
                            mInterstitial.show();
                        }
                    }

                    public void onAdFailedToLoad(int errorCode) {
                        super.onAdFailedToLoad(errorCode);
                    }
                });
                mInterstitial.loadAd(new Builder().build());
                frameLay.setDrawingCacheEnabled(true);
                if (EditScreenTwo.this.saveImageToSDCard(frameLay.getDrawingCache())) {
                    Toast.makeText(EditScreenTwo.this, "Saved successfully", LENGTH_SHORT).show();
                }
                frameLay.setDrawingCacheEnabled(false);
            }
        });*/
    }

    public boolean saveImageToSDCard(Bitmap b) {
        if (b != null) {
            try {
                String imgPath = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R)?
                        Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath()
                        :Environment.getExternalStorageDirectory().toString();

                File sdCardFile = new File(imgPath);
//                File sdCardFile = Environment.getExternalStorageDirectory();
                if (sdCardFile.canWrite()) {
                    File viewerFile = new File(sdCardFile, "WeddingPhotoFrames");
                    viewerFile.mkdirs();
                    int i = 0;
                    while (true) {
                        if (i >= Integer.MAX_VALUE) {
                            break;
                        }
                        this.imageFile = new File(viewerFile, "WeddingPhotoFrames" + i + ".png");
                        if (!this.imageFile.exists()) {
                            this.imageFile.createNewFile();
                            if (Build.VERSION.SDK_INT < 29) {
                                ContentValues values = new ContentValues();
                                values.put("_data", this.imageFile.getAbsolutePath());
                                values.put("mime_type", "image/jpeg");
                                getContentResolver().insert(Media.EXTERNAL_CONTENT_URI, values);
                            }
                            break;
                        }
                        i++;
                    }
                    FileOutputStream fileStream = new FileOutputStream(this.imageFile);
                    b.compress(CompressFormat.JPEG, 70, fileStream);
                    fileStream.close();
                } else {
                    Log.e("", "IOUtility - Cannot write to SD Card");
                }
                return true;
            } catch (Exception e) {
                Log.e("", "IOUtility - Error - " + e);
                e.printStackTrace();
                Media.insertImage(getContentResolver(), b, "WeddingPhotoFrames", "edited by WeddingPhotoFrames");
            }
        }
        return false;
    }

    public void showDialog(SandboxView s) {
        if (this.dialog == null || !this.dialog.isShowing()) {
            this.global = s;
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new String[]{"Select from Gallery"});
//            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new String[]{"Take from Camera", "Select from Gallery"});
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Select Option");
            builder.setAdapter(adapter, new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int which) {
                    File photo;
                    if (which == 0) {
                        EditScreenTwo.this.startActivityForResult(new Intent("android.intent.action.PICK", Media.EXTERNAL_CONTENT_URI), EditScreenTwo.RESULT_LOAD_IMAGE);
                        /*Intent cameraIntent = new Intent("android.media.action.IMAGE_CAPTURE");
                        if (Environment.getExternalStorageState().equals("mounted")) {
                            photo = new File(Environment.getExternalStorageDirectory(), "FotoFunIMP.png");
                        } else {
                            photo = new File(EditScreenTwo.this.getCacheDir(), "FotoFunIMP.png");
                        }
                        if (photo != null) {

                            Uri uri = FileProvider.getUriForFile(EditScreenTwo.this, BuildConfig.APPLICATION_ID + ".provider", photo);

                            EditScreenTwo.imageUri = uri;
//                            EditScreenTwo.imageUri = Uri.fromFile(photo);

                            cameraIntent.putExtra("output", EditScreenTwo.imageUri);
                        }
                        EditScreenTwo.this.startActivityForResult(cameraIntent, EditScreenTwo.CAMERA_REQUEST);*/
                    }
                    /*if (which == 1) {
                        EditScreenTwo.this.startActivityForResult(new Intent("android.intent.action.PICK", Media.EXTERNAL_CONTENT_URI), EditScreenTwo.RESULT_LOAD_IMAGE);
                    }*/
                }
            });
            this.dialog = builder.create();
            this.dialog.show();
        }
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == RESULT_LOAD_IMAGE && resultCode == -1 && data != null) {
            Uri selectedImage = data.getData();
            String[] filePathColumn = {"_data"};
            Cursor cursor = getContentResolver().query(selectedImage, filePathColumn, null, null, null);
            cursor.moveToFirst();
            String string = cursor.getString(cursor.getColumnIndex(filePathColumn[0]));
            cursor.close();
            imageUri = selectedImage;
            this.global.setBitmap(convertBitmap(imageUri, true));
        }
        if (requestCode == CAMERA_REQUEST && resultCode == -1) {
            this.global.setBitmap(convertBitmap(imageUri, true));
        }
    }

    public Bitmap convertBitmap(Uri uri, boolean fromCamera) {
        Bitmap bitmap = null;
        Options bfOptions = new Options();
        bfOptions.inDither = false;
        bfOptions.inPurgeable = true;
        bfOptions.inInputShareable = true;
        File file = null;
        if (this.isOutSide) {
            try {
                file = new File(new URI(uri.toString()));
            } catch (URISyntaxException e) {
                e.printStackTrace();
            }
            this.isOutSide = false;
        } else {
            file = new File(getRealPathFromURI(uri));
        }
        FileInputStream fs = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            fs = fileInputStream;
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        }
        if (fs != null) {
            try {
                bitmap = BitmapFactory.decodeFileDescriptor(fs.getFD(), null, bfOptions);
            } catch (IOException e3) {
                e3.printStackTrace();
                if (fs != null) {
                    try {
                        fs.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
            } catch (Throwable th) {
                if (fs != null) {
                    try {
                        fs.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
        }
        if (fs != null) {
            try {
                fs.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
        }
        ExifInterface exif = null;
        try {
            exif = new ExifInterface(file.getCanonicalPath());
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        int rotate = 0;
        switch (exif.getAttributeInt("Orientation", 1)) {
            case 3:
                rotate = 180;
                break;
            case 6:
                rotate = 90;
                break;
            case 8:
                rotate = 270;
                break;
        }
        Bitmap bitmap2 = getResizedBitmap(bitmap, getWindowManager().getDefaultDisplay().getWidth() / 2, getWindowManager().getDefaultDisplay().getHeight() / 2);
        if (rotate == 0) {
            return bitmap2;
        }
        int w = bitmap2.getWidth();
        int h = bitmap2.getHeight();
        Matrix mtx = new Matrix();
        mtx.preRotate((float) rotate);
        return Bitmap.createBitmap(bitmap2, 0, 0, w, h, mtx, false).copy(Config.ARGB_8888, true);
    }

    private String getRealPathFromURI(Uri contentURI) {
        Cursor cursor = getContentResolver().query(contentURI, null, null, null, null);
        if (cursor == null) {
            return contentURI.getPath();
        }
        cursor.moveToFirst();
        return cursor.getString(cursor.getColumnIndex("_data"));
    }

    public Bitmap getResizedBitmap(Bitmap bm, int newHeight, int newWidth) {
        int width = bm.getWidth();
        int height = bm.getHeight();
        if (newWidth > newHeight) {
            int scaleWidth = newWidth;
            return Bitmap.createScaledBitmap(bm, scaleWidth, (height * scaleWidth) / width, true);
        }
        int scaleHeight = newHeight;
        return Bitmap.createScaledBitmap(bm, (width * scaleHeight) / height, scaleHeight, true);
    }
}
