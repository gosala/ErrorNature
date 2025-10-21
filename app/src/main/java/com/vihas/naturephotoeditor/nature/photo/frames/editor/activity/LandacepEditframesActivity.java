package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;

import static android.widget.Toast.LENGTH_SHORT;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.airbnb.lottie.L;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.AlbumActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.EditScreen;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.EraseImage;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ItemAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.OccationEdit;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ShareFrame;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.interfaces.EditTextportandland;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.multitouchts.MultiTouchListener2;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LandacepEditframesActivity extends BaseActivity {

    ImageView backgroundImage;
    Bitmap commonBitmapNature;
   public static ArrayList<Object> stickersShortList = new ArrayList<>();
   public static ArrayList<Object> bordersShortList = new ArrayList<>();
   public static ArrayList<Object> bordersShortList1 = new ArrayList<>();

    TextView stickers,borders,text,save;
    RecyclerView edit_recycle;
    private int currentColor = Color.parseColor("#00ff00");
    int shadowValue = 0;
    Typeface type_1, type_2, type_3, type_4, type_5, type_6, type_7, type_8, type_9, type_10, type_11, type_12,
            type_13, type_14, type_15, type_16, type_17, type_18, type_19, type_20, type_21, type_22, selectedType;
    String app_lang;
    public TextView textViewStikcers;
    FrameLayout frameLay;
    public FrameLayout border_linear;
    androidx.appcompat.app.AlertDialog dialog_save;
    public File imageFile;
    String savedImage;
    public static LandacepEditframesActivity lea;
    EditTextportandland listener;
    public RelativeLayout delete_text_lay;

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
        setContentView(R.layout.activity_landacep_editframes);
//        hideSystemUI();
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
        delete_text_lay = findViewById(R.id.delete_text_lay);
        lea=this;
        app_lang = "";
        stickersShortList.clear();
        bordersShortList.clear();
        bordersShortList1.clear();
        bordersShortList1.add("border_empty");
        bordersShortList.add("border_empty");
        backgroundImage=findViewById(R.id.bg_frame);
        stickers=findViewById(R.id.stickers);
        borders=findViewById(R.id.border);
        text=findViewById(R.id.text_style);
        border_linear = findViewById(R.id.border_linear);
        save = findViewById(R.id.save);
        edit_recycle = findViewById(R.id.edit_recycle);
        frameLay = (FrameLayout) findViewById(R.id.FrameLayout1);
        commonBitmapNature= CommonMethods.getInstance().getCommonBitmapNature();
        if (commonBitmapNature!=null){
            BitmapDrawable background = new BitmapDrawable(commonBitmapNature);
            backgroundImage.setBackgroundDrawable(background);
        }
        new Thread(() -> {
            createFonts();
        }).start();


        if (CloudDatabase.getFirebase() != null) {
            if (CloudDatabase.getFirebase().getEnableScreenInterstitials() != null) {
                if (CloudDatabase.getFirebase().getEnableScreenInterstitials().equals("true")) {
                    InterstitialAdManager.getInstance().loadInterstitialAd(LandacepEditframesActivity.this, getResources().getString(R.string.result_inter_high), getResources().getString(R.string.result_inter_n), "result", CloudDatabase.getFirebase().isOnLaunchInterstitial());
                }
            }
        }

        if (CloudDatabase.getFirebase()!=null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(LandacepEditframesActivity.this, "album", getResources().getString(R.string.common_n));
            }
        }

        for (int j = 1; j < 36; j++) {
            /*if (j <= 15) {
                filtersShortList.add("filter_rj_" + j);
            }*/
            stickersShortList.add("n_" + j);
            if (j <= 20) {
                bordersShortList.add("border_icon_" + j);
                bordersShortList1.add("border_" + j);
            }
        }
        stickers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               // reoveStickerBorders();
                AnalyticsHelper.trackClick("stickers", getScreenName());
                openStickers();
            }
        });
        backgroundImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                reoveStickerBorders();
            }
        });

        borders.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("borders", getScreenName());

               // reoveStickerBorders();
                openBorders();
              //  blend_layout.setVisibility(View.GONE);

            }
        });
        text.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("text", getScreenName());

                reoveStickerBorders();



                // frameLay.setDrawingCacheEnabled(true);

               /* if (selcBitmap == null) {
                    Toast.makeText(EditScreen.this, "Add Image", LENGTH_SHORT).show();
                }
                else {
                    AsyncTask.execute(new Runnable() {
                        @Override
                        public void run() {
                            startActivityForResult(new Intent(EditScreen.this, LandscapeTextActivity.class),111);
                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        }
                    });
                }*/
                AsyncTask.execute(new Runnable() {
                    @Override
                    public void run() {
                        startActivityForResult(new Intent(LandacepEditframesActivity.this, LandscapeTextActivity.class),111);
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    }
                });
            }
        });

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("save", getScreenName());

                reoveStickerBorders();

                withoutMark();
            }
        });

    }

    public void withoutMark() {
        frameLay.setDrawingCacheEnabled(true);

        // Show saving dialog
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(LandacepEditframesActivity.this);
        builder.setCancelable(false);
        final View customLayout = getLayoutInflater().inflate(R.layout.saving_card_port, null);
        builder.setView(customLayout);
        dialog_save = builder.create();
        dialog_save.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog_save.show();

        // Create bitmap on background thread to avoid UI freeze
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(() -> {
            Bitmap b = Bitmap.createBitmap(frameLay.getDrawingCache());

            // Now save the image in the background
            boolean isSaved = saveImageToSDCard(b);

            // Switch back to UI thread for updates
            runOnUiThread(() -> {
                if (dialog_save != null && dialog_save.isShowing() && !isFinishing()) {
                    dialog_save.dismiss();
                }

                if (isSaved) {
                    // Open ShareFrame activity
                    startActivity(new Intent(LandacepEditframesActivity.this, ShareFrame.class)
                            .putExtra("SAVED_IMG", savedImage));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();

                    Toast.makeText(LandacepEditframesActivity.this,
                            getResources().getString(R.string.saved_succesfully_album),
                            Toast.LENGTH_SHORT).show();
                }
            });
        });

        frameLay.setDrawingCacheEnabled(false);
    }

    public boolean saveImageToSDCard(Bitmap b) {
        if (b != null) {
            try {
                String imgPath = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() : Environment.getExternalStorageDirectory().toString();
                File sdCardFile = new File(imgPath);
                if (sdCardFile.canWrite()) {
                    File viewerFile = new File(sdCardFile, getString(R.string.app_name));
                    viewerFile.mkdirs();
                    int i = 0;
                    while (true) {
                        if (i >= Integer.MAX_VALUE) {
                            break;
                        }
                        this.imageFile = new File(viewerFile, getString(R.string.app_name) + String.format("%d.png", System.currentTimeMillis()));
                        if (!this.imageFile.exists()) {
                            this.imageFile.createNewFile();
                            savedImage = this.imageFile.getAbsolutePath();
                            if (Build.VERSION.SDK_INT < 29) {
                                ContentValues values = new ContentValues();
                                values.put("_data", this.imageFile.getAbsolutePath());
                                values.put("mime_type", "image/jpeg");
                                getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
                            }
                            String outputPath = this.imageFile.getAbsolutePath();
                            String mimeType = "image/*";
                            break;
                        }
                        i++;
                    }
                    saveImageToGallery(this, this.imageFile);
                    FileOutputStream fileStream = new FileOutputStream(this.imageFile);
                    b.compress(Bitmap.CompressFormat.JPEG, 70, fileStream);
                    fileStream.close();
                } else {
                    Log.e("", "IOUtility - Cannot write to SD Card");
                }
                return true;
            } catch (Exception e) {
                Log.e("", "IOUtility - Error - " + e);
                e.printStackTrace();
                MediaStore.Images.Media.insertImage(getContentResolver(), b, "LoveLockets", "edited by LoveLockets");
            }
        }
        return false;
    }

    public static void saveImageToGallery(Context context, File imageFile) {
        scanMediaFile(context, imageFile);
    }

    private static void scanMediaFile(Context context, File imageFile) {
        MediaScannerConnection.scanFile(
                context,
                new String[]{imageFile.getAbsolutePath()},
                null,
                new MediaScannerConnection.OnScanCompletedListener() {
                    public void onScanCompleted(String path, Uri uri) {
                        // This method will be called when the scan is completed.
                        // You can perform any additional actions here if needed.
                    }
                }
        );
    }

    private void openStickers() {
        new Thread(() -> {
            prepareList(stickersShortList, stickersShortList, 1011);
        }).start();
    }
    private void openBorders() {
        new Thread(() -> {
            prepareList(bordersShortList, bordersShortList, 2011);
        }).start();
    }

    private void prepareList(ArrayList listThumb, ArrayList list, int code) {


        edit_recycle.setHasFixedSize(true);

        LinearLayoutManager linearVertical = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        ItemAdapter framesAdapter = new ItemAdapter(LandacepEditframesActivity.this, listThumb, list, code);

//            edit_recycle.setLayoutManager(linearVertical);
        edit_recycle.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        edit_recycle.setItemAnimator(new DefaultItemAnimator());
        edit_recycle.setAdapter(framesAdapter);
        edit_recycle.setVisibility(View.VISIBLE);
       /* if(scrollTOPos>0){
            edit_recycle.scrollToPosition(scrollTOPos);
        }*/

    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);


        if (requestCode == 111) {
            if (resultCode == Activity.RESULT_OK) {
                String originaText = data.getStringExtra("originalText");
                int textColor=data.getIntExtra("textColor", Color.parseColor("#00ff00"));
                int shadowColor=data.getIntExtra("shadowValue",0);
                int typeFace=data.getIntExtra("typeFace",1);

                currentColor=textColor;
                shadowValue=shadowColor;
                if (typeFace==1){
                    selectedType=type_1;
                }
                else if (typeFace==2){
                    selectedType=type_2;
                }
                else if (typeFace==3){
                    selectedType=type_3;
                }
                else if (typeFace==4){
                    selectedType=type_4;
                }
                else if (typeFace==5){
                    selectedType=type_5;
                }
                else if (typeFace==6){
                    selectedType=type_6;
                }
                else if (typeFace==7){
                    selectedType=type_7;
                }
                else if (typeFace==8){
                    selectedType=type_8;
                }
                else if (typeFace==9){
                    selectedType=type_9;
                }
                else if (typeFace==10){
                    selectedType=type_10;
                }
                else if (typeFace==11){
                    selectedType=type_11;
                }
                else if (typeFace==12){
                    selectedType=type_12;
                }
                else if (typeFace==13){
                    selectedType=type_13;
                }
                addStickerView(originaText, currentColor, selectedType);


            }
            if (resultCode == Activity.RESULT_CANCELED) {
                // Write your code if there's no result
            }
        }
        if (requestCode==112){
            if (resultCode == Activity.RESULT_OK) {
                String originaText = data.getStringExtra("originalText");
                int textColor=data.getIntExtra("textColor",Color.parseColor("#00ff00"));
                int shadowColor=data.getIntExtra("shadowValue",0);
                int typeFace=data.getIntExtra("typeFace",1);

                currentColor=textColor;
                shadowValue=shadowColor;
                if (typeFace==1){
                    selectedType=type_1;
                }
                else if (typeFace==2){
                    selectedType=type_2;
                }
                else if (typeFace==3){
                    selectedType=type_3;
                }
                else if (typeFace==4){
                    selectedType=type_4;
                }
                else if (typeFace==5){
                    selectedType=type_5;
                }
                else if (typeFace==6){
                    selectedType=type_6;
                }
                else if (typeFace==7){
                    selectedType=type_7;
                }
                else if (typeFace==8){
                    selectedType=type_8;
                }
                else if (typeFace==9){
                    selectedType=type_9;
                }
                else if (typeFace==10){
                    selectedType=type_10;
                }
                else if (typeFace==11){
                    selectedType=type_11;
                }
                else if (typeFace==12){
                    selectedType=type_12;
                }
                else if (typeFace==13){
                    selectedType=type_13;
                }
                if (originaText!=null && currentColor!=-1 && selectedType!=null&&shadowValue!=-1){
                    if (listener!=null){
                        listener.onEditTextUpdatedportLand(originaText,currentColor,selectedType,shadowValue);
                    }

                }
                // addStickerView(originaText, currentColor, selectedType);


            }
            if (resultCode == Activity.RESULT_CANCELED) {
                // Write your code if there's no result
            }
        }





    }

    public void addStickerView(int mResource) {

        ImageView stickerImageView= new ImageView(this);

        int width = 200;
        int height = 200;
        stickerImageView.setImageResource(mResource);
        stickerImageView.setLayoutParams(new ViewGroup.LayoutParams(width, height));

      /*  RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(width, height);
        params.addRule(RelativeLayout.CENTER_IN_PARENT);
        params.setMargins(20, 20, 20, 20);
        stickerImageView.setLayoutParams(params);*/

        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(
                width, height);
        layoutParams.gravity = Gravity.CENTER;
        layoutParams.setMargins(20, 20, 20, 20);
        stickerImageView.setLayoutParams(layoutParams);

        frameLay.addView(stickerImageView);


        MultiTouchListener2 multiTouchListener2view = new MultiTouchListener2(LandacepEditframesActivity.this, stickerImageView);
        stickerImageView.setOnTouchListener(multiTouchListener2view);


        /*final StickerView stickerView = new StickerView(this);
        stickerView.setImageResource(mResource);
        stickerView.setOperationListener(new StickerView.OperationListener() {
            @Override
            public void onDeleteClick() {
                if (stickerView!=null){
                    if (stickerView.getIsedit()){
                        mViews.remove(stickerView);
                        frameLay.removeView(stickerView);
                    }
                }

            }

            @Override
            public void onEdit(StickerView stickerView) {
                if (mCurrentEditTextView != null) {
                    mCurrentEditTextView.setInEdit(false);
                }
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
                if (position >= 0 && position < mViews.size()) {
                    StickerView stickerTemp = (StickerView) mViews.remove(position);
                    mViews.add(mViews.size(), stickerTemp);
                }
            }
        });
        RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.MATCH_PARENT);
        frameLay.addView(stickerView, lp);
        mViews.add(stickerView);
        setCurrentEdit(stickerView);*/
    }

    private void addStickerView(String text, int currentColor, Typeface selectedType) {


        if (text!=null && selectedType!=null && shadowValue!=-1 && currentColor!=-1){
            textViewStikcers = new TextView(LandacepEditframesActivity.this);
            textViewStikcers.setText(text);
            textViewStikcers.setTextSize(40);
            textViewStikcers.setPadding(10, 10, 10, 10);
            textViewStikcers.setGravity(Gravity.CENTER);
            textViewStikcers.setTextColor(currentColor);
            textViewStikcers.setTypeface(selectedType);
            textViewStikcers.setShadowLayer(1, shadowValue, shadowValue, Color.BLACK);

            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.WRAP_CONTENT,
                    FrameLayout.LayoutParams.WRAP_CONTENT);
            layoutParams.gravity = Gravity.CENTER;
            layoutParams.setMargins(20, 20, 20, 20);
            textViewStikcers.setLayoutParams(layoutParams);

            /*RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(
                    RelativeLayout.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            params.addRule(RelativeLayout.CENTER_IN_PARENT);
            params.setMargins(20, 20, 20, 20);
            textViewStikcers.setLayoutParams(params);*/
            frameLay.addView(textViewStikcers);


                          /*  Log.d(TAG, "onCreate checkValueText: " + GettersSetters.getInstance().isStickerZoom());
                            Log.d(TAG, "onCreate isUserImageZoomText: " + GettersSetters.getInstance().isUserImageZoom());
                            Log.d(TAG, "onCreate isTextText " + GettersSetters.getInstance().isTextZoom());*/

            MultiTouchListener2 multiTouchListener2view = new MultiTouchListener2(LandacepEditframesActivity.this, textViewStikcers, textViewStikcers,currentColor);
            textViewStikcers.setOnTouchListener(multiTouchListener2view);
        }


     /*   final StickerView stickerView = new StickerView(this);
        StringBuilder sb = new StringBuilder(text);
        int i = 0;
        while ((i = sb.indexOf(" ", i + 20)) != -1) {
            sb.replace(i, i + 1, "\n");
        }
        text = sb.toString();

        Bitmap bitmap = textAsBitmap(text, 34, currentColor, selectedType);
//        Bitmap bitmap = drawMultilineTextToBitmap(ImageEditActivity.this, R.mipmap.transparent, text, currentColor, selectedType);
        stickerView.setBitmap(bitmap);
//        stickerView.setImageResource(imageName);
        stickerView.setOperationListener(new StickerView.OperationListener() {
            @Override
            public void onDeleteClick() {
                if (stickerView!=null){
                    if (stickerView.getIsedit()){
                        mViews.remove(stickerView);
                        frame.removeView(stickerView);
                    }
                }

            }

            @Override
            public void onEdit(StickerView stickerView) {
                if (mCurrentEditTextView != null) {
                    mCurrentEditTextView.setInEdit(false);
                }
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
                StickerView stickerTemp = (StickerView) mViews.remove(position);
                mViews.add(mViews.size(), stickerTemp);
            }
        });
        RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.MATCH_PARENT);

        lp.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM, RelativeLayout.TRUE);

        frame.addView(stickerView, lp);
        mViews.add(stickerView);
        setCurrentEdit(stickerView);*/
    }

    public  void showEditDialog(Context context, String initialText,
                                int txtColor,final EditTextportandland listener){
        this.listener=listener;
        Intent intent =new Intent(LandacepEditframesActivity.this,LandscapeTextActivity.class);
        intent.putExtra("textedit",initialText);
        startActivityForResult(intent,112);

    }

    private void createFonts() {
        if (app_lang.equals("hi")) {
           /* Typeface.createFromAsset(getAssets(), "fonts/font1.ttf");
            type_1 = Typeface.createFromAsset(getAssets(), "fonts/font1.ttf");
            type_2 = Typeface.createFromAsset(getAssets(), "fonts/font2.ttf");
            type_3 = Typeface.createFromAsset(getAssets(), "fonts/himali.ttf");
            type_4 = Typeface.createFromAsset(getAssets(), "fonts/ruchi.ttf");
            type_5 = Typeface.createFromAsset(getAssets(), "fonts/samarkan.ttf");
            type_6 = Typeface.createFromAsset(getAssets(), "fonts/vimale.ttf");*/

            selectedType = Typeface.createFromAsset(getAssets(), "fonts/new_five.ttf");

            type_1 = Typeface.createFromAsset(getAssets(), "fonts/BrushScriptStd.otf");
            type_2 = Typeface.createFromAsset(getAssets(), "fonts/FancyPantsNF.otf");
            type_3 = Typeface.createFromAsset(getAssets(), "fonts/Fiddums Family.ttf");
            type_4 = Typeface.createFromAsset(getAssets(), "fonts/Fortunaschwein_complete.ttf");
            type_5 = Typeface.createFromAsset(getAssets(), "fonts/FUNDR__.TTF");
            type_6 = Typeface.createFromAsset(getAssets(), "fonts/HoboStd.otf");
            type_7 = Typeface.createFromAsset(getAssets(), "fonts/hotpizza.ttf");

            type_8 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Bold.otf");
            type_9 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCond.otf");
            type_10 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCondItalic.otf");
            type_11 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Cond.otf");
            type_12 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-CondItalic.otf");
            type_13 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Italic.otf");

        } else if (app_lang.equals("te")) {

            //   type_1 = Typeface.createFromAsset(getAssets(), "fonts/suravaram.ttf");
            //  type_2 = Typeface.createFromAsset(getAssets(), "fonts/gidugu.ttf");
//            type_3 = Typeface.createFromAsset(getAssets(), "fonts/gurajada.ttf");
//            type_4 = Typeface.createFromAsset(getAssets(), "fonts/lakkireddy.ttf");
//            type_5 = Typeface.createFromAsset(getAssets(), "fonts/mallanna.ttf");
//            type_6 = Typeface.createFromAsset(getAssets(), "fonts/ntr.ttf");
//            type_7 = Typeface.createFromAsset(getAssets(), "fonts/ramabhadra.ttf");
//            type_8 = Typeface.createFromAsset(getAssets(), "fonts/raviprakash.ttf");
//            type_9 =
//            type_10 = Typeface.createFromAsset(getAssets(), "fonts/suravaram.ttf");
//            type_11 = Typeface.createFromAsset(getAssets(), "fonts/tenaliramakrishna.ttf");
//            type_12 = Typeface.createFromAsset(getAssets(), "fonts/timmana.ttf");

            selectedType = Typeface.createFromAsset(getAssets(), "fonts/new_five.ttf");

            type_1 = Typeface.createFromAsset(getAssets(), "fonts/BrushScriptStd.otf");
            type_2 = Typeface.createFromAsset(getAssets(), "fonts/FancyPantsNF.otf");
            type_3 = Typeface.createFromAsset(getAssets(), "fonts/Fiddums Family.ttf");
            type_4 = Typeface.createFromAsset(getAssets(), "fonts/Fortunaschwein_complete.ttf");
            type_5 = Typeface.createFromAsset(getAssets(), "fonts/FUNDR__.TTF");
            type_6 = Typeface.createFromAsset(getAssets(), "fonts/HoboStd.otf");
            type_7 = Typeface.createFromAsset(getAssets(), "fonts/hotpizza.ttf");

            type_8 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Bold.otf");
            type_9 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCond.otf");
            type_10 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCondItalic.otf");
            type_11 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Cond.otf");
            type_12 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-CondItalic.otf");
            type_13 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Italic.otf");

        } else {

            selectedType = Typeface.createFromAsset(getAssets(), "fonts/new_five.ttf");

            type_1 = Typeface.createFromAsset(getAssets(), "fonts/BrushScriptStd.otf");
            type_2 = Typeface.createFromAsset(getAssets(), "fonts/FancyPantsNF.otf");
            type_3 = Typeface.createFromAsset(getAssets(), "fonts/Fiddums Family.ttf");
            type_4 = Typeface.createFromAsset(getAssets(), "fonts/Fortunaschwein_complete.ttf");
            type_5 = Typeface.createFromAsset(getAssets(), "fonts/FUNDR__.TTF");
            type_6 = Typeface.createFromAsset(getAssets(), "fonts/HoboStd.otf");
            type_7 = Typeface.createFromAsset(getAssets(), "fonts/hotpizza.ttf");

            type_8 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Bold.otf");
            type_9 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCond.otf");
            type_10 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCondItalic.otf");
            type_11 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Cond.otf");
            type_12 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-CondItalic.otf");
            type_13 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Italic.otf");

        }


    }

    public void reoveStickerBorders() {
        edit_recycle.setVisibility(View.GONE);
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