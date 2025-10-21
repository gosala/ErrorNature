package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.views.CropView;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.views.HoverView;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

public class ImageEdit extends BaseActivity implements View.OnClickListener {

//    Interpreter interpreter;
    Bitmap pickedImg;

    private ContentResolver mContentResolver;
    private Bitmap mBitmap;
    public HoverView mHoverView;
    double mDensity;
    int viewWidth;
    int viewHeight;
    int bmWidth;
    int bmHeight;
    int actionBarHeight;
    int bottombarHeight;
    double bmRatio;
    double viewRatio;
    public LinearLayout magicWind, eraser, eraserDone, mirror, zoom;
    public TextView magicWindTxt, eraserTxt, eraserDoneTxt, mirrorTxt, zoomTxt;
    public ImageView magicWindImg, eraserImg, eraserDoneImg, mirrorImg, zoomImg;
    ImageView eraserSubButton, unEraserSubButton;
    ImageView brushSize1Button, brushSize2Button, brushSize3Button, brushSize4Button;
    ImageView magicRemoveButton, magicRestoreButton;
    ImageView undoButton, redoButton;
    ImageView colorButton, magicAImg;
    public SeekBar magicSeekBar, brushSizeSeekBar, brushOffsetSeekBar;
    public RelativeLayout eraserLayout, magicLayout, zoomLayout;
    RelativeLayout mLayout;
    LinearLayout backToImgCrop, eraseLinear, unEraseLinear;
    private Bitmap resultingImage;
    private boolean crop;
    private FrameLayout adViewContainer;
    private ScaleGestureDetector mScaleGestureDetector;
    private float mScaleFactor = 1.0f;
    private TextView eraseBtnTxt,unEraseBtnTxt;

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
        setContentView(R.layout.activity_image_edit);
//        hideSystemUI();
        pickedImg = EraseImage.getDataInstance().getPicKImage();


        //mBitmap = getBitmap(PickedImage.getDataInstance().getImagePath());
        mBitmap = EraseImage.getDataInstance().getPicKImage();


        mLayout = findViewById(R.id.mainLayout);
        mScaleGestureDetector = new ScaleGestureDetector(this, new ScaleListener());
        mDensity = getResources().getDisplayMetrics().density;
        actionBarHeight = (int) (110 * mDensity);
        bottombarHeight = (int) (60 * mDensity);
        viewWidth = getResources().getDisplayMetrics().widthPixels;
        viewHeight = getResources().getDisplayMetrics().heightPixels - actionBarHeight - bottombarHeight;
        viewRatio = (double) viewHeight / (double) viewWidth;
        if (mBitmap != null) {
            bmRatio = (double) mBitmap.getHeight() / (double) mBitmap.getWidth();
            if (bmRatio < viewRatio) {
                bmWidth = viewWidth;
                bmHeight = (int) (((double) viewWidth) * ((double) (mBitmap.getHeight()) / (double) (mBitmap.getWidth())));
            } else {
                bmHeight = viewHeight;
                bmWidth = (int) (((double) viewHeight) * ((double) (mBitmap.getWidth()) / (double) (mBitmap.getHeight())));
            }
            mBitmap = Bitmap.createScaledBitmap(mBitmap, bmWidth, bmHeight, false);
            mHoverView = new HoverView(this, mBitmap, bmWidth, bmHeight, viewWidth, viewHeight);
            mHoverView.setLayoutParams(new ViewGroup.LayoutParams(viewWidth, viewHeight));
            mLayout.addView(mHoverView);
        }

        eraseBtnTxt = findViewById(R.id.erase_btn_txt);
        unEraseBtnTxt = findViewById(R.id.un_erase_btn_txt);
        eraseLinear = findViewById(R.id.eraser_linear);
        unEraseLinear = findViewById(R.id.un_eraser_linear);

        backToImgCrop = findViewById(R.id.back_to_img_crop);
        backToImgCrop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        initButton();
//        getBitmap();
//        initModel();
    }
    public Bitmap getBitmap(String path) {
        Bitmap bitmap=null;
        try {
            File f= new File(path);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = false;
            options.inDither = false;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            bitmap = BitmapFactory.decodeStream(new FileInputStream(f), null, options);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bitmap ;
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        return mScaleGestureDetector.onTouchEvent(event);
    }

    private class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {

        // when a scale gesture is detected, use it to resize the image
        @Override
        public boolean onScale(ScaleGestureDetector scaleGestureDetector){
            mScaleFactor *= scaleGestureDetector.getScaleFactor();
            mLayout.setScaleX(mScaleFactor);
            mLayout.setScaleY(mScaleFactor);
            return true;
        }
    }

    private void initModel() {

        /*interpreter = new Interpreter(loadModelFile(getAssets(), mModelPath));
        ImageSegmenter.ImageSegmenterOptions options = ImageSegmenter.ImageSegmenterOptions.builder().setOutputType(OutputType.CONFIDENCE_MASK).build();
        ImageSegmenter imageSegmenter = null;
        try {
            imageSegmenter = ImageSegmenter.createFromFileAndOptions(getApplicationContext(), mModelPath, options);
            List<Segmentation> results = imageSegmenter.segment(TensorImage.fromBitmap(pickedImg));
            System.out.println(results);
        } catch (IOException e) {
            e.printStackTrace();
        }*/

    }

    private void getBitmap() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            crop = extras.getBoolean("crop");
        }
        int widthOfscreen = 0;
        int heightOfScreen = 0;

        DisplayMetrics dm = new DisplayMetrics();
        try {
            getWindowManager().getDefaultDisplay().getMetrics(dm);
        } catch (Exception ex) {
        }
        widthOfscreen = dm.widthPixels;
        heightOfScreen = dm.heightPixels;


        Bitmap bitmap2 = EraseImage.getDataInstance().getPicKImage();

        resultingImage = Bitmap.createBitmap(widthOfscreen,
                heightOfScreen, bitmap2.getConfig());

        Canvas canvas = new Canvas(resultingImage);
        Paint paint = new Paint();
        paint.setAntiAlias(true);

        Path path = new Path();
        for (int i = 0; i < CropView.points.size(); i++) {
            path.lineTo(CropView.points.get(i).x, CropView.points.get(i).y);
        }
        canvas.drawPath(path, paint);
        if (crop) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));

        } else {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
        }
        canvas.drawBitmap(bitmap2, 0, 0, paint);
    }

    public void initButton() {


        magicWind = findViewById(R.id.button_magic);
        eraser = findViewById(R.id.button_eraser);
        eraserDone = findViewById(R.id.button_eraser_done);
        mirror = findViewById(R.id.button_mirror);
        zoom = findViewById(R.id.button_zoom);

        magicWind.setOnClickListener(this);
        eraser.setOnClickListener(this);
        eraserDone.setOnClickListener(this);
        mirror.setOnClickListener(this);
        zoom.setOnClickListener(this);

        magicWindTxt = findViewById(R.id.magic_btn_txt);
        eraserTxt = findViewById(R.id.eraser_btn_txt);
        eraserDoneTxt = findViewById(R.id.eraser_done_btn_txt);
        mirrorTxt = findViewById(R.id.mirror_btn_txt);
        zoomTxt = findViewById(R.id.zoom_btn_txt);

        magicWindImg = findViewById(R.id.magic_button_img);
        eraserImg = findViewById(R.id.eraser_button_img);
        eraserDoneImg = findViewById(R.id.eraser_done_button_img);
        mirrorImg = findViewById(R.id.mirror_button_img);
        zoomImg = findViewById(R.id.zoom_button_img);

        magicAImg = findViewById(R.id.magic_button_img);

        eraserSubButton = findViewById(R.id.erase_sub_button);

        /*eraseLinear.setBackgroundColor(this.getResources().getColor(R.color.black_transparent));
        //eraseBtnTxt.setBackgroundColor(this.getResources().getColor(R.color.white));
        eraseBtnTxt.setTextColor(this.getResources().getColor(R.color.white));*/

        eraserSubButton.setOnClickListener(this);
        unEraserSubButton = findViewById(R.id.unerase_sub_button);
        unEraserSubButton.setOnClickListener(this);

        brushSizeSeekBar = findViewById(R.id.brush_siz_seekbar);
        brushSizeSeekBar.incrementProgressBy(20);
        brushSizeSeekBar.setMax(200);
        brushSizeSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                if(seekBar!=null) {
                    if (mHoverView != null) {
                        mHoverView.setEraseBrushSize(seekBar.getProgress());
                    }
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            }
        });

        brushOffsetSeekBar = findViewById(R.id.brush_offset_seekbar);
        brushOffsetSeekBar.incrementProgressBy(20);
        brushOffsetSeekBar.setMax(200);
        brushOffsetSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                if(seekBar!=null){
                    if(mHoverView!=null){
                        mHoverView.setPointerOffset(seekBar.getProgress());
                    }
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            }
        });
        magicSeekBar = findViewById(R.id.magic_seekbar);
        magicSeekBar.setProgress(15);
        magicSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                if(mHoverView!=null){
                    mHoverView.setMagicThreshold(seekBar.getProgress());
                    if (mHoverView.getMode() == mHoverView.MAGIC_MODE)
                        mHoverView.magicEraseBitmap();//null
                    else if (mHoverView.getMode() == mHoverView.MAGIC_MODE_RESTORE)
                        mHoverView.magicRestoreBitmap();
                    mHoverView.invalidateView();
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            }
        });
        magicRemoveButton = findViewById(R.id.magic_remove_button);
        magicRemoveButton.setOnClickListener(this);
        magicRestoreButton = findViewById(R.id.magic_restore_button);
        magicRestoreButton.setOnClickListener(this);
        undoButton = findViewById(R.id.undoButton);
        undoButton.setOnClickListener(this);

        redoButton = findViewById(R.id.redoButton);
        redoButton.setOnClickListener(this);
        updateRedoButton();
        eraserLayout = findViewById(R.id.eraser_layout);
        magicLayout = findViewById(R.id.magicWand_layout);
//        zoomLayout = findViewById(R.id.zoom_layout);

        colorButton = findViewById(R.id.colorButton);
        colorButton.setOnClickListener(this);

        if (mHoverView != null)
            mHoverView.switchMode(HoverView.ERASE_MODE);
        resetSubEraserButtonState();

        eraserSubButton.setSelected(true);
        eraseLinear.setBackgroundColor(this.getResources().getColor(R.color.black_transparent));
        eraseBtnTxt.setTextColor(this.getResources().getColor(R.color.white));

        unEraseLinear.setBackgroundColor(this.getResources().getColor(R.color.white));
        unEraseBtnTxt.setTextColor(this.getResources().getColor(R.color.black));
    }

    public void resetSeekBar() {
        magicSeekBar.setProgress(0);
        if (mHoverView != null){
            mHoverView.setMagicThreshold(0);
        }
    }

    int currentColor = 0;

    public void setBackGroundColor(int color) {
        switch (color) {
            case 0:
                mLayout.setBackgroundResource(R.drawable.bg);
                colorButton.setBackgroundResource(R.drawable.white_drawable);
                break;
            case 1:
                mLayout.setBackgroundColor(Color.WHITE);
                colorButton.setBackgroundResource(R.drawable.black_drawable);
                break;
            case 2:
                mLayout.setBackgroundColor(Color.BLACK);
                colorButton.setBackgroundResource(R.drawable.transparent_drawable);
                break;

            default:
                break;
        }

        currentColor = color;
    }

    public void resetSubEraserButtonState() {
        eraseLinear.setBackgroundColor(this.getResources().getColor(R.color.white));
        eraseBtnTxt.setTextColor(this.getResources().getColor(R.color.black));

        unEraseLinear.setBackgroundColor(this.getResources().getColor(R.color.white));
        unEraseBtnTxt.setTextColor(this.getResources().getColor(R.color.black));

        eraserSubButton.setSelected(false);
        //eraserSubButton.setColorFilter(this.getResources().getColor(R.color.white));
       // unEraserSubButton.setColorFilter(this.getResources().getColor(R.color.white));
        unEraserSubButton.setSelected(false);
    }

    public void resetSubMagicButtonState() {
        magicRemoveButton.setSelected(false);
        magicRestoreButton.setSelected(false);
    }

    public void updateUndoButton() {
        if(mHoverView!=null){
            if (mHoverView.checkUndoEnable()) {
                undoButton.setEnabled(true);
                undoButton.setAlpha(1.0f);
            } else {
                undoButton.setEnabled(false);
                undoButton.setAlpha(0.3f);
            }
        }
    }

    public void updateRedoButton() {
        if (mHoverView != null) {
            if (mHoverView.checkRedoEnable()) {
                redoButton.setEnabled(true);
                redoButton.setAlpha(1.0f);
            } else {
                redoButton.setEnabled(false);
                redoButton.setAlpha(0.3f);
            }
        }
    }

    @Override
    public void onClick(View v) {
        updateUndoButton();
        updateRedoButton();
        /*switch (v.getId()) {
            case R.id.button_eraser:
//                zoomLayout.setVisibility(View.GONE);
                if(mHoverView!=null){
                    mHoverView.switchMode(mHoverView.ERASE_MODE);  //null
                }
                if (eraserLayout.getVisibility() == View.VISIBLE) {
                    eraserLayout.setVisibility(View.GONE);
                } else {
                    eraserLayout.setVisibility(View.VISIBLE);
                }
                magicLayout.setVisibility(View.GONE);
                resetSubEraserButtonState();
                eraserSubButton.setSelected(true);

                eraseLinear.setBackgroundColor(this.getResources().getColor(R.color.black_transparent));
                eraseBtnTxt.setTextColor(this.getResources().getColor(R.color.white));

                unEraseLinear.setBackgroundColor(this.getResources().getColor(R.color.white));
                unEraseBtnTxt.setTextColor(this.getResources().getColor(R.color.black));

             //   eraserSubButton.setColorFilter(this.getResources().getColor(R.color.blue_2));

                eraserImg.setBackgroundColor(getResources().getColor(R.color.blue_2));
                eraserTxt.setBackgroundColor(getResources().getColor(R.color.blue_2));
                eraserTxt.setTextColor(getResources().getColor(R.color.white));

                eraserDoneImg.setBackgroundColor(getResources().getColor(R.color.white));
                eraserDoneTxt.setBackgroundColor(getResources().getColor(R.color.white));
                eraserDoneTxt.setTextColor(getResources().getColor(R.color.black));

                mirrorImg.setBackgroundColor(getResources().getColor(R.color.white));
                mirrorTxt.setBackgroundColor(getResources().getColor(R.color.white));
                mirrorTxt.setTextColor(getResources().getColor(R.color.black));

                zoomImg.setBackgroundColor(getResources().getColor(R.color.white));
                zoomTxt.setBackgroundColor(getResources().getColor(R.color.white));
                zoomTxt.setTextColor(getResources().getColor(R.color.black));

                *//*if(imageCropActivity!=null) {
                    imageCropActivity.setColorFilter(eraserImg, eraserTxt);
                    imageCropActivity.removeColorFilter(magicWindImg, magicWindTxt);
                    imageCropActivity.removeColorFilter(eraserDoneImg, eraserDoneTxt);
                    imageCropActivity.removeColorFilter(mirrorImg, mirrorTxt);
                    imageCropActivity.removeColorFilter(zoomImg, zoomTxt);
                }*//*
                break;
            case R.id.button_magic:
//                zoomLayout.setVisibility(View.GONE);
                if(mHoverView!=null){
                    mHoverView.switchMode(HoverView.MAGIC_MODE);//null
                }
                if (magicLayout.getVisibility() == View.VISIBLE) {
                    magicLayout.setVisibility(View.GONE);
                } else {
                    magicLayout.setVisibility(View.VISIBLE);
                }
                eraserLayout.setVisibility(View.GONE);
                resetSubMagicButtonState();
                resetSeekBar();
                magicRemoveButton.setSelected(true);
                *//*if(imageCropActivity!=null) {
                    imageCropActivity.removeColorFilter(eraserImg, eraserTxt);
                    imageCropActivity.setColorFilter(magicWindImg, magicWindTxt);
                    imageCropActivity.removeColorFilter(eraserDoneImg, eraserDoneTxt);
                    imageCropActivity.removeColorFilter(mirrorImg, mirrorTxt);
                    imageCropActivity.removeColorFilter(zoomImg, zoomTxt);
                }*//*
                break;
            case R.id.button_mirror:
//                zoomLayout.setVisibility(View.GONE);
                findViewById(R.id.eraser_layout).setVisibility(View.GONE);
                findViewById(R.id.magicWand_layout).setVisibility(View.GONE);
                if(mHoverView!=null){
                    mHoverView.mirrorImage();  //OutOfMemoryError
                }


                eraserImg.setBackgroundColor(getResources().getColor(R.color.white));
                eraserTxt.setBackgroundColor(getResources().getColor(R.color.white));
                eraserTxt.setTextColor(getResources().getColor(R.color.black));

                eraserDoneImg.setBackgroundColor(getResources().getColor(R.color.white));
                eraserDoneTxt.setBackgroundColor(getResources().getColor(R.color.white));
                eraserDoneTxt.setTextColor(getResources().getColor(R.color.black));

                mirrorImg.setBackgroundColor(getResources().getColor(R.color.blue_2));
                mirrorTxt.setBackgroundColor(getResources().getColor(R.color.blue_2));
                mirrorTxt.setTextColor(getResources().getColor(R.color.white));

                zoomImg.setBackgroundColor(getResources().getColor(R.color.white));
                zoomTxt.setBackgroundColor(getResources().getColor(R.color.white));
                zoomTxt.setTextColor(getResources().getColor(R.color.black));

                *//*if(imageCropActivity!=null){
                    imageCropActivity.removeColorFilter(eraserImg, eraserTxt);
                    imageCropActivity.removeColorFilter(magicWindImg, magicWindTxt);
                    imageCropActivity.removeColorFilter(eraserDoneImg, eraserDoneTxt);
                    imageCropActivity.setColorFilter(mirrorImg, mirrorTxt);
                    imageCropActivity.removeColorFilter(zoomImg, zoomTxt);
                }*//*
                break;
            case R.id.button_zoom:
                if(mHoverView!=null){
                    mHoverView.switchMode(HoverView.MOVING_MODE);
                }
                findViewById(R.id.magicWand_layout).setVisibility(View.GONE);
//                findViewById(R.id.zoom_layout).setVisibility(View.VISIBLE);
                findViewById(R.id.eraser_layout).setVisibility(View.GONE);


                eraserImg.setBackgroundColor(getResources().getColor(R.color.white));
                eraserTxt.setBackgroundColor(getResources().getColor(R.color.white));
                eraserTxt.setTextColor(getResources().getColor(R.color.black));

                eraserDoneImg.setBackgroundColor(getResources().getColor(R.color.white));
                eraserDoneTxt.setBackgroundColor(getResources().getColor(R.color.white));
                eraserDoneTxt.setTextColor(getResources().getColor(R.color.black));

                mirrorImg.setBackgroundColor(getResources().getColor(R.color.white));
                mirrorTxt.setBackgroundColor(getResources().getColor(R.color.white));
                mirrorTxt.setTextColor(getResources().getColor(R.color.black));

                zoomImg.setBackgroundColor(getResources().getColor(R.color.blue_2));
                zoomTxt.setBackgroundColor(getResources().getColor(R.color.blue_2));
                zoomTxt.setTextColor(getResources().getColor(R.color.white));

                *//*if(imageCropActivity!=null) {
                    imageCropActivity.removeColorFilter(eraserImg, eraserTxt);
                    imageCropActivity.removeColorFilter(magicWindImg, magicWindTxt);
                    imageCropActivity.removeColorFilter(eraserDoneImg, eraserDoneTxt);
                    imageCropActivity.removeColorFilter(mirrorImg, mirrorTxt);
                    imageCropActivity.setColorFilter(zoomImg, zoomTxt);
                }*//*
                break;

            case R.id.erase_sub_button:
              //  eraserSubButton.setColorFilter(this.getResources().getColor(R.color.blue_2));
             //   eraserSubButton.setColorFilter(this.getResources().getColor(R.color.white));


                if(mHoverView!=null) {
                    mHoverView.switchMode(HoverView.ERASE_MODE);//null
                }
                resetSubEraserButtonState();
                eraseLinear.setBackgroundColor(this.getResources().getColor(R.color.black_transparent));
                eraseBtnTxt.setTextColor(this.getResources().getColor(R.color.white));

                unEraseLinear.setBackgroundColor(this.getResources().getColor(R.color.white));
                unEraseBtnTxt.setTextColor(this.getResources().getColor(R.color.black));
                eraserSubButton.setSelected(true);
                break;
            case R.id.unerase_sub_button:
                if(mHoverView!=null) {
                    mHoverView.switchMode(HoverView.UNERASE_MODE);//null
                }
                resetSubEraserButtonState();
                unEraserSubButton.setSelected(true);
                //unEraserSubButton.setColorFilter(this.getResources().getColor(R.color.blue_2));
                //eraserSubButton.setColorFilter(this.getResources().getColor(R.color.white));

               *//* eraseLinear.setBackgroundColor(this.getResources().getColor(R.color.white));
                eraseBtnTxt.setTextColor(this.getResources().getColor(R.color.black));*//*

                unEraseLinear.setBackgroundColor(this.getResources().getColor(R.color.black_transparent));
                unEraseBtnTxt.setTextColor(this.getResources().getColor(R.color.white));

                eraseLinear.setBackgroundColor(this.getResources().getColor(R.color.white));
                eraseBtnTxt.setTextColor(this.getResources().getColor(R.color.black));
                break;
            case R.id.magic_remove_button:
                resetSubMagicButtonState();
                magicRemoveButton.setSelected(true);
                if(mHoverView!=null){
                    mHoverView.switchMode(HoverView.MAGIC_MODE);
                }
                resetSeekBar();
                break;

            case R.id.magic_restore_button:
                resetSubMagicButtonState();
                magicRestoreButton.setSelected(true);
                if(mHoverView!=null){
                    mHoverView.switchMode(HoverView.MAGIC_MODE_RESTORE);
                }
                resetSeekBar();
                break;

            case R.id.button_eraser_done:
                *//*if(imageCropActivity!=null){
                    imageCropActivity.removeColorFilter(eraserImg, eraserTxt);
                    imageCropActivity.removeColorFilter(magicWindImg, magicWindTxt);
                    imageCropActivity.setColorFilter(eraserDoneImg, eraserDoneTxt);
                    imageCropActivity.removeColorFilter(mirrorImg, mirrorTxt);
                    imageCropActivity.removeColorFilter(zoomImg, zoomTxt);
                }*//*
                if(mHoverView!=null){
                    mHoverView.saveDrawnBitmap();
                }
//                Intent intent = new Intent(getApplicationContext(), DressEdit.class);
//                intent.putExtra("ActivityFrom", "ImageEdit");
//                startActivity(intent);
                setResult(102);
                finish();
                break;

            case R.id.colorButton:
                setBackGroundColor((currentColor + 1) % 3);
                break;

            case R.id.undoButton:
                findViewById(R.id.eraser_layout).setVisibility(View.GONE);
                findViewById(R.id.magicWand_layout).setVisibility(View.GONE);
                if(mHoverView!=null){
                    mHoverView.undo();
                    if (mHoverView.checkUndoEnable()) {
                        undoButton.setEnabled(true);
                        undoButton.setAlpha(1.0f);
                    } else {
                        undoButton.setEnabled(false);
                        undoButton.setAlpha(0.3f);
                    }
                }
                updateRedoButton();
                break;
            case R.id.redoButton:
                findViewById(R.id.eraser_layout).setVisibility(View.GONE);
                findViewById(R.id.magicWand_layout).setVisibility(View.GONE);
                if(mHoverView!=null){
                    mHoverView.redo();//null
                }
                updateUndoButton();
                updateRedoButton();
                break;
        }*/
        int id = v.getId();

        if (id == R.id.button_eraser) {
            if (mHoverView != null) {
                mHoverView.switchMode(mHoverView.ERASE_MODE);
            }
            if (eraserLayout.getVisibility() == View.VISIBLE) {
                eraserLayout.setVisibility(View.GONE);
            } else {
                eraserLayout.setVisibility(View.VISIBLE);
            }
            magicLayout.setVisibility(View.GONE);
            resetSubEraserButtonState();
            eraserSubButton.setSelected(true);

            eraseLinear.setBackgroundColor(getResources().getColor(R.color.black_transparent));
            eraseBtnTxt.setTextColor(getResources().getColor(R.color.white));

            unEraseLinear.setBackgroundColor(getResources().getColor(R.color.white));
            unEraseBtnTxt.setTextColor(getResources().getColor(R.color.black));

            eraserImg.setBackgroundColor(getResources().getColor(R.color.blue_2));
            eraserTxt.setBackgroundColor(getResources().getColor(R.color.blue_2));
            eraserTxt.setTextColor(getResources().getColor(R.color.white));

            eraserDoneImg.setBackgroundColor(getResources().getColor(R.color.white));
            eraserDoneTxt.setBackgroundColor(getResources().getColor(R.color.white));
            eraserDoneTxt.setTextColor(getResources().getColor(R.color.black));

            mirrorImg.setBackgroundColor(getResources().getColor(R.color.white));
            mirrorTxt.setBackgroundColor(getResources().getColor(R.color.white));
            mirrorTxt.setTextColor(getResources().getColor(R.color.black));

            zoomImg.setBackgroundColor(getResources().getColor(R.color.white));
            zoomTxt.setBackgroundColor(getResources().getColor(R.color.white));
            zoomTxt.setTextColor(getResources().getColor(R.color.black));

        } else if (id == R.id.button_magic) {
            if (mHoverView != null) {
                mHoverView.switchMode(HoverView.MAGIC_MODE);
            }
            if (magicLayout.getVisibility() == View.VISIBLE) {
                magicLayout.setVisibility(View.GONE);
            } else {
                magicLayout.setVisibility(View.VISIBLE);
            }
            eraserLayout.setVisibility(View.GONE);
            resetSubMagicButtonState();
            resetSeekBar();
            magicRemoveButton.setSelected(true);

        } else if (id == R.id.button_mirror) {
            findViewById(R.id.eraser_layout).setVisibility(View.GONE);
            findViewById(R.id.magicWand_layout).setVisibility(View.GONE);
            if (mHoverView != null) {
                mHoverView.mirrorImage(); // Potential OutOfMemoryError
            }

            eraserImg.setBackgroundColor(getResources().getColor(R.color.white));
            eraserTxt.setBackgroundColor(getResources().getColor(R.color.white));
            eraserTxt.setTextColor(getResources().getColor(R.color.black));

            eraserDoneImg.setBackgroundColor(getResources().getColor(R.color.white));
            eraserDoneTxt.setBackgroundColor(getResources().getColor(R.color.white));
            eraserDoneTxt.setTextColor(getResources().getColor(R.color.black));

            mirrorImg.setBackgroundColor(getResources().getColor(R.color.blue_2));
            mirrorTxt.setBackgroundColor(getResources().getColor(R.color.blue_2));
            mirrorTxt.setTextColor(getResources().getColor(R.color.white));

            zoomImg.setBackgroundColor(getResources().getColor(R.color.white));
            zoomTxt.setBackgroundColor(getResources().getColor(R.color.white));
            zoomTxt.setTextColor(getResources().getColor(R.color.black));

        } else if (id == R.id.button_zoom) {
            if (mHoverView != null) {
                mHoverView.switchMode(HoverView.MOVING_MODE);
            }
            findViewById(R.id.magicWand_layout).setVisibility(View.GONE);
            findViewById(R.id.eraser_layout).setVisibility(View.GONE);

            eraserImg.setBackgroundColor(getResources().getColor(R.color.white));
            eraserTxt.setBackgroundColor(getResources().getColor(R.color.white));
            eraserTxt.setTextColor(getResources().getColor(R.color.black));

            eraserDoneImg.setBackgroundColor(getResources().getColor(R.color.white));
            eraserDoneTxt.setBackgroundColor(getResources().getColor(R.color.white));
            eraserDoneTxt.setTextColor(getResources().getColor(R.color.black));

            mirrorImg.setBackgroundColor(getResources().getColor(R.color.white));
            mirrorTxt.setBackgroundColor(getResources().getColor(R.color.white));
            mirrorTxt.setTextColor(getResources().getColor(R.color.black));

            zoomImg.setBackgroundColor(getResources().getColor(R.color.blue_2));
            zoomTxt.setBackgroundColor(getResources().getColor(R.color.blue_2));
            zoomTxt.setTextColor(getResources().getColor(R.color.white));

        } else if (id == R.id.erase_sub_button) {
            if (mHoverView != null) {
                mHoverView.switchMode(HoverView.ERASE_MODE);
            }
            resetSubEraserButtonState();
            eraseLinear.setBackgroundColor(getResources().getColor(R.color.black_transparent));
            eraseBtnTxt.setTextColor(getResources().getColor(R.color.white));

            unEraseLinear.setBackgroundColor(getResources().getColor(R.color.white));
            unEraseBtnTxt.setTextColor(getResources().getColor(R.color.black));
            eraserSubButton.setSelected(true);

        } else if (id == R.id.unerase_sub_button) {
            if (mHoverView != null) {
                mHoverView.switchMode(HoverView.UNERASE_MODE);
            }
            resetSubEraserButtonState();
            unEraserSubButton.setSelected(true);

            unEraseLinear.setBackgroundColor(getResources().getColor(R.color.black_transparent));
            unEraseBtnTxt.setTextColor(getResources().getColor(R.color.white));

            eraseLinear.setBackgroundColor(getResources().getColor(R.color.white));
            eraseBtnTxt.setTextColor(getResources().getColor(R.color.black));

        } else if (id == R.id.magic_remove_button) {
            resetSubMagicButtonState();
            magicRemoveButton.setSelected(true);
            if (mHoverView != null) {
                mHoverView.switchMode(HoverView.MAGIC_MODE);
            }
            resetSeekBar();

        } else if (id == R.id.magic_restore_button) {
            resetSubMagicButtonState();
            magicRestoreButton.setSelected(true);
            if (mHoverView != null) {
                mHoverView.switchMode(HoverView.MAGIC_MODE_RESTORE);
            }
            resetSeekBar();

        } else if (id == R.id.button_eraser_done) {
            if (mHoverView != null) {
                mHoverView.saveDrawnBitmap();
            }
            setResult(102);
            finish();

        } else if (id == R.id.colorButton) {
            setBackGroundColor((currentColor + 1) % 3);

        } else if (id == R.id.undoButton) {
            findViewById(R.id.eraser_layout).setVisibility(View.GONE);
            findViewById(R.id.magicWand_layout).setVisibility(View.GONE);
            if (mHoverView != null) {
                mHoverView.undo();
                if (mHoverView.checkUndoEnable()) {
                    undoButton.setEnabled(true);
                    undoButton.setAlpha(1.0f);
                } else {
                    undoButton.setEnabled(false);
                    undoButton.setAlpha(0.3f);
                }
            }
            updateRedoButton();

        } else if (id == R.id.redoButton) {
            findViewById(R.id.eraser_layout).setVisibility(View.GONE);
            findViewById(R.id.magicWand_layout).setVisibility(View.GONE);
            if (mHoverView != null) {
                mHoverView.redo();
            }
            updateUndoButton();
            updateRedoButton();
        }


    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        /*if (FreeImageCropActivity != null && imageCropActivity!=null) {
            imageCropActivity.removeColorFilter(FreeImageCropActivity.freeDoneImg, FreeImageCropActivity.freeDoneTxt);
            imageCropActivity.removeColorFilter(FreeImageCropActivity.freeRotateImg, FreeImageCropActivity.freeRotateTxt);
        }
        if(imageCropActivity!=null){
            imageCropActivity.removeColorFilter(imageCropActivity.doneImg, imageCropActivity.doneTxt);
        }*/
    }

    private MappedByteBuffer loadModelFile(AssetManager assetManager, String modelPath) {

        try {
            AssetFileDescriptor fileDescriptor = assetManager.openFd(modelPath);
            FileInputStream inputStream = new FileInputStream(fileDescriptor.getFileDescriptor());
            FileChannel fileChannel = inputStream.getChannel();
            long startOffset = fileDescriptor.getStartOffset();
            long declaredLength = fileDescriptor.getDeclaredLength();
            return fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

}