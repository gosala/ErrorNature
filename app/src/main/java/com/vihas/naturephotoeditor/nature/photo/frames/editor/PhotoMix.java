package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.ContentValues;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.plus.PlusShare;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.PhotoData;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import yuku.ambilwarna.BuildConfig;

import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
import static android.widget.Toast.LENGTH_SHORT;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods.returnElevenPath;

public class PhotoMix extends BaseActivity {
    private ArrayList<View> mViews;
    ImageView foreGround, backGround, backImage, foreImage, go_to_save, close;
    TextView blend, add_fpic, add_bpic;
    LinearLayout blend_layout, mixing, menu, emptyImg;
    private AlertDialog dialog;
    private static final int PERMISSION_REQUEST_CODE = 200;
    private static final int PERMISSION_CAMERA_REQUEST_CODE = 201;
    private static final int CAMERA_REQUEST = 1888;
    public static int RESULT_LOAD_IMAGE = 1;
    Bitmap selBmp;
    String fromOption = "";
    SeekBar outerTrans, opacitybar;
    public StickerView mCurrentView;
    private float xCoOrdinate, yCoOrdinate;
    RelativeLayout add_fore, add_back;
    FrameLayout frame;
    File imageFileN = null;
    String savedImage;
    Boolean imageChoose = false;
    String chosenOrient = "";
    String forSel, backSel;

    private ScaleGestureDetector scaleGestureDetector;
    private float mScaleFactor = 1.0f;
    private Dialog dialog_new;
    private PhotoData photoData;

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

    @SuppressLint("ClickableViewAccessibility")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_photo_mix);
//        hideSystemUI();
        mViews = new ArrayList<>();
        foreGround = findViewById(R.id.foreGround);
        foreGround.setVisibility(View.GONE);
//        scaleGestureDetector = new ScaleGestureDetector(this, new ScaleListener());

        backGround = findViewById(R.id.backGround);
        add_fpic = findViewById(R.id.add_fpic);
        add_bpic = findViewById(R.id.add_bpic);
        blend = findViewById(R.id.blend);
        blend_layout = findViewById(R.id.blend_layout);
        opacitybar = findViewById(R.id.opacitybar);
        outerTrans = findViewById(R.id.outerTrans);
        add_fore = findViewById(R.id.add_fore);
        add_back = findViewById(R.id.add_back);
        backImage = findViewById(R.id.backImage);
        foreImage = findViewById(R.id.foreImage);
        mixing = findViewById(R.id.mixing);
        menu = findViewById(R.id.menu);
        frame = findViewById(R.id.frame);
        emptyImg = findViewById(R.id.emptyImg);
        go_to_save = findViewById(R.id.go_to_save);
        close = findViewById(R.id.share_back);
        frame.setDrawingCacheEnabled(true);
        photoData = new PhotoData(this);
        dialog_new = new Dialog(this);

        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        if (CloudDatabase.getFirebase()!=null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(PhotoMix.this, "album", getResources().getString(R.string.common_n));
            }
        }

        go_to_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                reoveStickerBorders();
                frame.buildDrawingCache();
                if (saveImageToSDCard(frame.getDrawingCache())) {

                    startActivity(new Intent(PhotoMix.this, ShareFrame.class)
                            .putExtra("fromScreen", "Occasion")
                            .putExtra("SAVED_IMG", savedImage));
                    finish();
                }
                frame.setDrawingCacheEnabled(false);
            }
        });

        add_fpic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                blend_layout.setVisibility(View.GONE);
                fromOption = "fore";
                showPicDialog();
            }
        });
        mixing.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(chosenOrient.equals("landscape")){
                    Intent landInt = new Intent(PhotoMix.this, PhotoMixLand.class);
                    if(forSel!=null){
                        /*ByteArrayOutputStream stream = new ByteArrayOutputStream();
                        forSel.compress(Bitmap.CompressFormat.PNG, 100, stream);
                        byte[] byteArrayFore = stream.toByteArray();*/
                        landInt.putExtra("foreB", forSel);
                    }
                    if(backSel!=null){
                        /*ByteArrayOutputStream stream = new ByteArrayOutputStream();
                        backSel.compress(Bitmap.CompressFormat.PNG, 100, stream);
                        byte[] byteArrayBack = stream.toByteArray();*/
                        landInt.putExtra("backB", backSel);
                    }

                    startActivity(landInt);
//                    finish();
                }else{
                    menu.setVisibility(View.VISIBLE);
                    frame.setVisibility(View.VISIBLE);
                    go_to_save.setVisibility(View.VISIBLE);
                    emptyImg.setVisibility(View.GONE);
                    mixing.setVisibility(View.GONE);
                }
            }
        });

        add_fore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                blend_layout.setVisibility(View.GONE);
                fromOption = "fore";
                showPicDialog();
            }
        });
        add_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                blend_layout.setVisibility(View.GONE);
                fromOption = "back";
                showPicDialog();
            }
        });

        foreGround.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent event) {
                switch (event.getActionMasked()) {
                    case MotionEvent.ACTION_DOWN:
                        xCoOrdinate = view.getX() - event.getRawX();
                        yCoOrdinate = view.getY() - event.getRawY();
                        break;
                    case MotionEvent.ACTION_MOVE:
                        view.animate().x(event.getRawX() + xCoOrdinate).y(event.getRawY() + yCoOrdinate).setDuration(0).start();
                        break;
                    default:
                        return false;
                }
                return true;
            }
        });

        add_bpic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                blend_layout.setVisibility(View.GONE);
                fromOption = "back";
                showPicDialog();
            }
        });

        blend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                blend_layout.setVisibility(View.VISIBLE);
            }
        });

        opacitybar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            int opacity = 100; // from 0 to 255

            @Override
            public void onProgressChanged(SeekBar seekBar, int progresValue, boolean fromUser) {
                changeOPacity(progresValue);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }

        });

        outerTrans.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                myMethod(i);
                System.out.println(i);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                System.out.println(seekBar);
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                System.out.println(seekBar);
            }
        });

    }

    public void showPicDialog() {

        if (dialog_new == null || !dialog_new.isShowing()) {


            dialog_new.getWindow().setBackgroundDrawableResource(R.drawable.dialog_rounded_background);
            dialog_new.setCancelable(true);
            dialog_new.setContentView(R.layout.select_image_portraite);
            RelativeLayout galleryImage = dialog_new.findViewById(R.id.select_gallery_port);
          //  RelativeLayout cameraImage = dialog_new.findViewById(R.id.select_camera_port);
            ImageView closeDialog=dialog_new.findViewById(R.id.img_crctn_back);
            closeDialog.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog_new.dismiss();
                }
            });
            galleryImage.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    Intent pickIntent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    if (pickIntent.resolveActivity(getPackageManager()) != null) {
                        try{
                            startActivityForResult(pickIntent, RESULT_LOAD_IMAGE);
                        }catch (ActivityNotFoundException e){
                            Log.e("TAG", "Not Found.");
                        }
                    }


                    dialog_new.dismiss();

                }
            });
          /*  cameraImage.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {


                    if (checkCameraPermission() && checkStoragePermission()) {
                        launchCamera();
                    }
                    else {
                        requestCameraPermission();
                    }


                    dialog_new.dismiss();

                }
            });*/
            dialog_new.show();




           /* ArrayAdapter<String> adapter = new ArrayAdapter<>(PhotoMix.this, android.R.layout.simple_list_item_1, new String[]{getString(R.string.take_camera), getString(R.string.select_gallery),});
            AlertDialog.Builder builder = new AlertDialog.Builder(PhotoMix.this);
            builder.setTitle(getString(R.string.select_option));
            builder.setAdapter(adapter, new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int which) {
                    if (which == 0) {

                        if (checkCameraPermission() && checkStoragePermission()) {
                            launchCamera();
                        }
                    }
                    if (which == 1) {
                        Intent pickIntent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                        if (pickIntent.resolveActivity(getPackageManager()) != null) {
                            try{
                                startActivityForResult(pickIntent, RESULT_LOAD_IMAGE);
                            }catch (ActivityNotFoundException e){
                                Log.e("TAG", "Not Found.");
                            }
                        }

                    }
                }
            });
            dialog = builder.create();
            dialog.show();*/
        }
    }

    public void launchCamera() {
        if (ContextCompat.checkSelfPermission(PhotoMix.this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
          /*  File path = new File(returnElevenPath(getApplicationContext().getPackageName()+ "/temp data"));
            if (!path.exists()) path.mkdirs();
            File image = new File(path, "image_pic_frame.jpg");
            Uri imageUri = FileProvider.getUriForFile(PhotoMix.this.getApplicationContext(), getApplicationContext().getPackageName() + ".provider", image);
            Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri);
            startActivityForResult(cameraIntent, CAMERA_REQUEST);*/

            File photo = null;
            try {
                photo = createImageFiles();
                Uri photoURI = FileProvider.getUriForFile(PhotoMix.this, getApplicationContext().getPackageName() + ".provider", photo);
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                // intent.putExtra(MediaStore.EXTRA_OUTPUT, Uri.fromFile(photo));
                intent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                photoData.saveUriPath(Uri.fromFile(photo).getPath());
                if (intent.resolveActivity(getPackageManager()) != null) {
                    // Start the image capture intent to take photo
                    startActivityForResult(intent, CAMERA_REQUEST);
                }

            } catch (IOException e) {
                //TODO warn the user the photo fail
            }
        }
    }

    private File createImageFiles() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );

        // Save a file: path for use with ACTION_VIEW intents
        // currentPhotoPaths = image.getAbsolutePath();
        return image;
    }

    private void myMethod(int n) {
        if (mCurrentView != null) {
            if (mCurrentView.opacityBitmap) {
                if (mCurrentView.effectBitmap != null) {
                    Bitmap bitmap = mCurrentView.effectBitmap;
                    Shader shaderA = new LinearGradient(mCurrentView.effectBitmap.getWidth() - n, 0, mCurrentView.effectBitmap.getWidth(), 0, 0xffffffff, 0x00ffffff, Shader.TileMode.CLAMP);
                    Shader shaderB = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
                    //Shader shaderC = new LinearGradient(0, 0, 100, bitmap.getHeight(), 0x00ffffff, 0xffffffff, Shader.TileMode.CLAMP);
                    Shader shaderC = new LinearGradient(0, 0, 0, n, 0x00ffffff, 0xffffffff, Shader.TileMode.CLAMP);
                    Shader shaderD = new LinearGradient(0, 0, n, 0, 0x00ffffff, 0xffffffff, Shader.TileMode.CLAMP);
                    Shader shaderE = new LinearGradient(0, bitmap.getHeight() - n, 0, bitmap.getHeight(), 0xffffffff, 0x00ffffff, Shader.TileMode.CLAMP);
                    Shader shader1 = new ComposeShader(shaderA, shaderB, PorterDuff.Mode.SRC_IN);
                    Shader shader2 = new ComposeShader(shaderC, shader1, PorterDuff.Mode.SRC_IN);
                    Shader shader3 = new ComposeShader(shaderD, shader2, PorterDuff.Mode.SRC_IN);
                    Paint paint = new Paint();
                    paint.setShader(new ComposeShader(shaderE, shader3, PorterDuff.Mode.SRC_IN));
                    //lets create a new empty bitmap
                    Bitmap newBitmap = Bitmap.createBitmap(mCurrentView.effectBitmap.getWidth(), mCurrentView.effectBitmap.getHeight(), Bitmap.Config.ARGB_8888);
//        // create a canvas where we can draw on
                    Canvas canvas = new Canvas(newBitmap);

                    canvas.drawRect(0, 0, bitmap.getWidth(), bitmap.getHeight(), paint);
//                mCurrentView.effectBitmap = newBitmap;
                    foreGround.setImageBitmap(newBitmap);
                    mCurrentView.setBitmap(newBitmap, "blend");
                    mCurrentView.styleBitmpa = true;
                }
            } else {
                if (mCurrentView.originalBitmap != null) {
                    Bitmap bitmap = mCurrentView.originalBitmap;
                    Paint paint = new Paint();
                    Shader shaderA = new LinearGradient(mCurrentView.getBitmap().getWidth() - n, 0, mCurrentView.getBitmap().getWidth(), 0, 0xffffffff, 0x00ffffff, Shader.TileMode.CLAMP);
                    Shader shaderB = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
                    //Shader shaderC = new LinearGradient(0, 0, 100, bitmap.getHeight(), 0x00ffffff, 0xffffffff, Shader.TileMode.CLAMP);
                    Shader shaderC = new LinearGradient(0, 0, 0, n, 0x00ffffff, 0xffffffff, Shader.TileMode.CLAMP);
                    Shader shaderD = new LinearGradient(0, 0, n, 0, 0x00ffffff, 0xffffffff, Shader.TileMode.CLAMP);
                    Shader shaderE = new LinearGradient(0, bitmap.getHeight() - n, 0, bitmap.getHeight(), 0xffffffff, 0x00ffffff, Shader.TileMode.CLAMP);
                    Shader shader1 = new ComposeShader(shaderA, shaderB, PorterDuff.Mode.SRC_IN);
                    Shader shader2 = new ComposeShader(shaderC, shader1, PorterDuff.Mode.SRC_IN);
                    Shader shader3 = new ComposeShader(shaderD, shader2, PorterDuff.Mode.SRC_IN);
                    paint.setShader(new ComposeShader(shaderE, shader3, PorterDuff.Mode.SRC_IN));
                    // lets create a new empty bitmap
                    Bitmap newBitmap = Bitmap.createBitmap(mCurrentView.getBitmap().getWidth(), mCurrentView.getBitmap().getHeight(), Bitmap.Config.ARGB_8888);
//        // create a canvas where we can draw on
                    Canvas canvas = new Canvas(newBitmap);
                    canvas.drawRect(0, 0, bitmap.getWidth(), bitmap.getHeight(), paint);
                    mCurrentView.effectBitmap = newBitmap;
                    foreGround.setImageBitmap(newBitmap);
                    mCurrentView.setBitmap(newBitmap, "blend");
                    mCurrentView.styleBitmpa = true;
                }
            }
        }
    }


    private void changeOPacity(int progresValue) {
        if (mCurrentView != null) {
            Bitmap newBitmap = null;
            mCurrentView.opacityBitmap = true;
            if (mCurrentView.styleBitmpa) {
                newBitmap = Bitmap.createBitmap(mCurrentView.effectBitmap.getWidth(), mCurrentView.effectBitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(newBitmap);
                Paint alphaPaint = new Paint();
                alphaPaint.setAlpha(progresValue);
                canvas.drawBitmap(mCurrentView.effectBitmap, 0, 0, alphaPaint);
//                mCurrentView.effectBitmap = newBitmap;

            } else {
                if (mCurrentView.originalBitmap != null) {
                    newBitmap = Bitmap.createBitmap(mCurrentView.originalBitmap.getWidth(), mCurrentView.originalBitmap.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(newBitmap);
                    Paint alphaPaint = new Paint();
                    alphaPaint.setAlpha(progresValue);
                    canvas.drawBitmap(mCurrentView.originalBitmap, 0, 0, alphaPaint);
                    mCurrentView.effectBitmap = mCurrentView.originalBitmap;
                }
            }

            if (newBitmap != null) {
                foreGround.setImageBitmap(newBitmap);
                mCurrentView.setBitmap(newBitmap, "blend");
            }

        }
    }

    public boolean checkStoragePermission() {
        int result = ContextCompat.checkSelfPermission(this, READ_EXTERNAL_STORAGE);
        int result1 = ContextCompat.checkSelfPermission(this, WRITE_EXTERNAL_STORAGE);

        return result == PackageManager.PERMISSION_GRANTED && result1 == PackageManager.PERMISSION_GRANTED;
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


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        switch (requestCode) {

            case PERMISSION_CAMERA_REQUEST_CODE:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                } else {
                    showCamPermisionDialog();
                }
                break;
        }
    }

    private void showCamPermisionDialog() {
        android.app.AlertDialog.Builder dialog = new android.app.AlertDialog.Builder(PhotoMix.this);
        dialog.setMessage(getString(R.string.permission_request_msg));
        dialog.setCancelable(false);
        dialog.setTitle(getString(R.string.permission_request));
        dialog.setPositiveButton(getString(R.string.ok),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,
                                        int which) {
                        requestCameraPermission();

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
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == RESULT_LOAD_IMAGE) {
                //TODO: action
                if (data != null) {
                    Uri imageUri = data.getData();
                    try {
                        selBmp = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);

                        //orientation

                        ExifInterface exif = null;
                        try {
                            if(imageUri!=null){
                                File pictureFile = new File(getPath(imageUri));
                                exif = new ExifInterface(pictureFile.getAbsolutePath());
                            }
                        } catch (IOException e) {
                            e.printStackTrace();
                        }

                        int orientation = ExifInterface.ORIENTATION_NORMAL;

                        if (exif != null)
                            orientation = exif.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL);

                        switch (orientation) {
                            case ExifInterface.ORIENTATION_ROTATE_90:
                                selBmp = rotateBitmap(selBmp, 90);
                                break;
                            case ExifInterface.ORIENTATION_ROTATE_180:
                                selBmp = rotateBitmap(selBmp, 180);
                                break;

                            case ExifInterface.ORIENTATION_ROTATE_270:
                                selBmp = rotateBitmap(selBmp, 270);
                                break;
                        }

                        //orientation logic end

                        if (fromOption.equals("fore")) {
                            forSel = getPath(imageUri);
                            foreGround.setImageBitmap(selBmp);
                            foreImage.setImageBitmap(selBmp);
                            addPicStickerView(selBmp);
                            if(mCurrentView!=null) {
                                mCurrentView.originalBitmap = selBmp;
                            }
                            imageChoose = true;
                        } else {
                            backSel = getPath(imageUri);
                            chosenOrient = getOrientation(selBmp);
                            BitmapDrawable background = new BitmapDrawable(getResources(), selBmp);
                            backGround.setBackground(background);
                            backImage.setImageBitmap(selBmp);
                            imageChoose = true;
                        }

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (requestCode == CAMERA_REQUEST) {
                Bitmap bitmapFromMedia = null;
              /*  File path = new File(returnElevenPath(getApplicationContext().getPackageName()+ "/temp data"));
                if (!path.exists()) path.mkdirs();
                File imageFile = new File(path, "dress_image_capture.jpg");

                Uri stringUri = Uri.fromFile(imageFile);

                try {
                    bitmapFromMedia = MediaStore.Images.Media.getBitmap(PhotoMix.this.getContentResolver(), stringUri);
                } catch (IOException e) {
                    e.printStackTrace();
                }*/
                bitmapFromMedia = BitmapFactory.decodeFile(photoData.getUriPath());
                Matrix matrix = new Matrix();
                if (bitmapFromMedia != null) {
                    bitmapFromMedia = Bitmap.createBitmap(bitmapFromMedia, 0, 0, bitmapFromMedia.getWidth(), bitmapFromMedia.getHeight(), matrix, true);
                    selBmp = bitmapFromMedia;
                }

                if (fromOption.equals("fore")) {
                   // forSel = getPath(stringUri);
                    forSel = photoData.getUriPath();
                    foreGround.setImageBitmap(selBmp);
                    addPicStickerView(selBmp);
                    if(mCurrentView!=null){
                        mCurrentView.originalBitmap = selBmp;
                    }
                    foreImage.setImageBitmap(selBmp);
                    imageChoose = true;
                } else {
                    chosenOrient = getOrientation(selBmp);
                   // backSel = getPath(stringUri);
                    backSel = photoData.getUriPath();
                    BitmapDrawable background = new BitmapDrawable(getResources(), selBmp);
                    backGround.setBackground(background);
                    backImage.setImageBitmap(selBmp);
                    imageChoose = true;
                }
            }

        }
    }

    private String getOrientation(Bitmap bm){
        String orientation = "landscape";
        if(bm!=null){
            if(bm.getWidth() > bm.getHeight())
            {
                orientation = "landscape";
            }else
                orientation = "portrait";
        }
        return orientation;
    }

    public boolean saveImageToSDCard(Bitmap b) {

        if (b != null) {
            try {
                String imgPath = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R)?
                        Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath()
                        :Environment.getExternalStorageDirectory().toString();

                File sdCardFile = new File(imgPath);
                if (sdCardFile.canWrite()) {
                    File viewerFile = new File(sdCardFile, getString(R.string.app_name) + " occasion");
                    viewerFile.mkdirs();
                    int i = 0;
                    while (true) {
                        if (i >= Integer.MAX_VALUE) {
                            break;
                        }
                        imageFileN = new File(viewerFile, "occasion" + i + ".png");
                        if (!imageFileN.exists()) {
                            imageFileN.createNewFile();
                            savedImage = imageFileN.getAbsolutePath();
                            if (Build.VERSION.SDK_INT < 29) {
                                ContentValues values = new ContentValues();
                                values.put("_data", imageFileN.getAbsolutePath());
                                values.put("mime_type", "image/jpeg");
                                getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
                            }

                            break;
                        }
                        i++;
                    }
                    FileOutputStream fileStream = new FileOutputStream(imageFileN);
                    b.compress(Bitmap.CompressFormat.JPEG, 70, fileStream);
                    fileStream.close();
                } else {
                    Log.e("", "IOUtility - Cannot write to SD Card");
                }
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return false;
    }


    public String getPath(Uri uri)
    {
        if(uri!=null){
            String[] projection = { MediaStore.Images.Media.DATA };
            Cursor cursor = getContentResolver().query(uri, projection, null, null, null);
            if (cursor == null) return null;
            int column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
            cursor.moveToFirst();
            String s=cursor.getString(column_index);
            cursor.close();
            if(s==null){
                return "";
            }else{
                return s;
            }
        }
        return "";
    }

    public Bitmap rotateBitmap(Bitmap bitmap, int degrees) {
        Matrix matrix = new Matrix();
        matrix.postRotate(degrees);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public void addPicStickerView(Bitmap bitmap) {
        if(bitmap!=null){
            final StickerView stickerView = new StickerView(this);
            stickerView.setBitmap(bitmap);
//            mCurrentView = stickerView;
            stickerView.setOperationListener(new StickerView.OperationListener() {
                @Override
                public void onDeleteClick() {
                    mViews.remove(stickerView);
                    frame.removeView(stickerView);
                }

                @Override
                public void onEdit(StickerView stickerView) {

                    mCurrentView.setInEdit(false);
                    mCurrentView = stickerView;
                    mCurrentView.setInEdit(true);
                }

                @Override
                public void onTop(StickerView stickerView) {
                    int position = mViews.indexOf(stickerView);
                    if (position == mViews.size() - 1) {
                        return;
                    }
                    if (position>=0 && position < mViews.size()) {
                        StickerView stickerTemp = (StickerView) mViews.remove(position);
                        mViews.add(mViews.size(), stickerTemp);
                    }
                }
            });
            RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.MATCH_PARENT);
            frame.addView(stickerView, lp);
            mViews.add(stickerView);
            setCurrentEdit(stickerView);
        }
    }

    private void setCurrentEdit(StickerView stickerView) {
        if (mCurrentView != null) {
            mCurrentView.setInEdit(false);
        }

        mCurrentView = stickerView;
        stickerView.setInEdit(true);
    }


    private class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        @Override
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            mScaleFactor *= scaleGestureDetector.getScaleFactor();
            mScaleFactor = Math.max(0.1f, Math.min(mScaleFactor, 10.0f));
            foreGround.setScaleX(mScaleFactor);
            foreGround.setScaleY(mScaleFactor);
            return true;
        }
    }


    public void reoveStickerBorders() {

        if (mCurrentView != null)
            mCurrentView.setInEdit(false);




    }
}