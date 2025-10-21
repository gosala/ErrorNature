package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;

import static android.widget.Toast.LENGTH_SHORT;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaScannerConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.OccationEdit;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ShareFrame;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.StickerView;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

import yuku.ambilwarna.AmbilWarnaDialog;

public class PortraiteTextActivity extends BaseActivity {

    TextView enteredText;
    EditText editeEnter;
    HorizontalScrollView horizontalScrollView;
    TextView type_one;
    TextView type_two;
    TextView type_three;
    TextView type_four;
    TextView type_five;
    TextView type_six;
    TextView type_seven;
    TextView type_eight;
    TextView type_nine;
    TextView type_ten;
    TextView type_eleven;
    TextView type_twelve;
    TextView type_thirteen;
    LinearLayout shadowText;
    SeekBar shadowSeekbar;
    private int currentColor = Color.parseColor("#00ff00");
    LinearLayout colorImage;
    LinearLayout fontImage;
    Typeface type_1, type_2, type_3, type_4, type_5, type_6, type_7, type_8, type_9, type_10, type_11, type_12,
            type_13, type_14, type_15, type_16, type_17, type_18, type_19, type_20, type_21, type_22, selectedType;
    LinearLayout shadowTextt;
    //  SeekBar shadowSeekbar;
    int shadowValue = 0;
    LinearLayout saveText;
    int slectTypess=1;
    ImageView fontView;
    ImageView shadowView;
    TextView fontString;
    TextView shadowString;
    CardView sdFtCard;
    ImageView colorView;
    TextView colorString;
    ImageView backText;
    TextView portTexview;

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
        setContentView(R.layout.activity_portraite_text);

        TextView save=findViewById(R.id.save_done);
        save.setSelected(true);
        portTexview=findViewById(R.id.new_frame);
        if (portTexview!=null){
            portTexview.setSelected(true);
        }
        createFonts();
        enteredText=(TextView)findViewById(R.id.land_text);
        editeEnter=(EditText)findViewById(R.id.enter_text);
        horizontalScrollView=(HorizontalScrollView)findViewById(R.id.font_horizon);
        type_one=(TextView)findViewById(R.id.type_one);
        type_two=(TextView)findViewById(R.id.type_two);
        type_three=(TextView)findViewById(R.id.type_three);
        type_four=(TextView)findViewById(R.id.type_four);
        type_five=(TextView)findViewById(R.id.type_five);
        type_six=(TextView)findViewById(R.id.type_six);
        type_seven=(TextView)findViewById(R.id.type_seven);
        type_eight=(TextView)findViewById(R.id.type_eight);
        type_nine=(TextView)findViewById(R.id.type_nine);
        type_ten=(TextView)findViewById(R.id.type_ten);
        type_eleven=(TextView)findViewById(R.id.type_eleven);
        type_twelve=(TextView)findViewById(R.id.type_twelve);
        type_thirteen=(TextView)findViewById(R.id.type_thirteen);
        shadowText=(LinearLayout)findViewById(R.id.shadow_text_layout);
        shadowSeekbar=(SeekBar)findViewById(R.id.shadow_bg);
        colorImage=(LinearLayout)findViewById(R.id.color_text);
        fontImage=(LinearLayout)findViewById(R.id.font_image);
        shadowTextt=(LinearLayout)findViewById(R.id.shadow_textt);
        shadowSeekbar=(SeekBar)findViewById(R.id.shadow_bg);
        saveText=(LinearLayout)findViewById(R.id.save_text);
        fontView=(ImageView)findViewById(R.id.font_view);
        fontString=(TextView) findViewById(R.id.font_string);
        fontString.setSelected(true);
        shadowView=(ImageView)findViewById(R.id.shadow_view);
        shadowString=(TextView)findViewById(R.id.shadow_string);
        shadowString.setSelected(true);
        sdFtCard=(CardView)findViewById(R.id.sd_ft_card);
        colorView=(ImageView)findViewById(R.id.color_view);
        colorString=(TextView)findViewById(R.id.color_string);
        colorString.setSelected(true);
        backText=(ImageView)findViewById(R.id.text_back);

        if (getIntent().hasExtra("textedit")){
            String textEdit=getIntent().getStringExtra("textedit");
            if (textEdit!=null){
                editeEnter.setText(textEdit.toString());
                enteredText.setText(textEdit.toString());
            }

        }

        backText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("backText", getScreenName());
                onBackPressed();
            }
        });


        enteredText.setTextColor(currentColor);
        editeEnter.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                enteredText.setText(editeEnter.getText().toString());
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
        colorImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("colorImage", getScreenName());
                sdFtCard.setVisibility(View.GONE);
                fontView.setImageResource(R.drawable.font_disable);
                fontString.setTextColor(Color.parseColor("#DCDCDC"));
                shadowView.setImageResource(R.drawable.shadow_disable);
                shadowString.setTextColor(Color.parseColor("#DCDCDC"));
                colorView.setImageResource(R.drawable.add_colorr);
                colorString.setTextColor(Color.parseColor("#FFFFFF"));

                AmbilWarnaDialog dialog = new AmbilWarnaDialog(PortraiteTextActivity.this, currentColor, true, new AmbilWarnaDialog.OnAmbilWarnaListener() {
                    @Override
                    public void onOk(AmbilWarnaDialog dialog, int color) {
                        currentColor = color;
                        enteredText.setTextColor(currentColor);
//                        colorLayout.setBackgroundColor(color);
                    }

                    @Override
                    public void onCancel(AmbilWarnaDialog dialog) {
                        Toast.makeText(getApplicationContext(), "Action canceled!", LENGTH_SHORT).show();
                    }
                });
                dialog.show();
            }
        });

        type_one.setTypeface(type_1);
        type_two.setTypeface(type_2);
        type_three.setTypeface(type_3);
        type_four.setTypeface(type_4);
        type_five.setTypeface(type_5);

        type_six.setTypeface(type_6);
        type_seven.setTypeface(type_7);
        type_eight.setTypeface(type_8);
        type_nine.setTypeface(type_9);
        type_ten.setTypeface(type_10);
        type_eleven.setTypeface(type_11);
        type_twelve.setTypeface(type_12);
        type_thirteen.setTypeface(type_13);
        fontImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("fontImage", getScreenName());
                sdFtCard.setVisibility(View.VISIBLE);
                horizontalScrollView.setVisibility(View.VISIBLE);
                shadowText.setVisibility(View.GONE);
                fontView.setImageResource(R.drawable.add_fontt);
                fontString.setTextColor(Color.parseColor("#FFFFFF"));
                shadowView.setImageResource(R.drawable.shadow_disable);
                shadowString.setTextColor(Color.parseColor("#DCDCDC"));
                colorView.setImageResource(R.drawable.color_disable);
                colorString.setTextColor(Color.parseColor("#DCDCDC"));


            }
        });


        type_one.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("type_one", getScreenName());
                enteredText.setTypeface(type_1);
                selectedType = type_1;
                slectTypess=1;


                type_one.setTextColor(Color.parseColor("#0AA3E4"));
                type_two.setTextColor(Color.parseColor("#000000"));
                type_three.setTextColor(Color.parseColor("#000000"));
                type_four.setTextColor(Color.parseColor("#000000"));
                type_five.setTextColor(Color.parseColor("#000000"));
                type_six.setTextColor(Color.parseColor("#000000"));
                type_seven.setTextColor(Color.parseColor("#000000"));
                type_eight.setTextColor(Color.parseColor("#000000"));
                type_nine.setTextColor(Color.parseColor("#000000"));
                type_ten.setTextColor(Color.parseColor("#000000"));
                type_eleven.setTextColor(Color.parseColor("#000000"));
                type_twelve.setTextColor(Color.parseColor("#000000"));
                type_thirteen.setTextColor(Color.parseColor("#000000"));
            }
        });

        type_two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("type_two", getScreenName());
                enteredText.setTypeface(type_2);
                selectedType = type_2;
                slectTypess=2;


                type_one.setTextColor(Color.parseColor("#000000"));
                type_two.setTextColor(Color.parseColor("#0AA3E4"));
                type_three.setTextColor(Color.parseColor("#000000"));
                type_four.setTextColor(Color.parseColor("#000000"));
                type_five.setTextColor(Color.parseColor("#000000"));
                type_six.setTextColor(Color.parseColor("#000000"));
                type_seven.setTextColor(Color.parseColor("#000000"));
                type_eight.setTextColor(Color.parseColor("#000000"));
                type_nine.setTextColor(Color.parseColor("#000000"));
                type_ten.setTextColor(Color.parseColor("#000000"));
                type_eleven.setTextColor(Color.parseColor("#000000"));
                type_twelve.setTextColor(Color.parseColor("#000000"));
                type_thirteen.setTextColor(Color.parseColor("#000000"));
            }
        });


        type_three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("type_three", getScreenName());
                enteredText.setTypeface(type_3);
                selectedType = type_3;
                slectTypess=3;


                type_one.setTextColor(Color.parseColor("#000000"));
                type_two.setTextColor(Color.parseColor("#000000"));
                type_three.setTextColor(Color.parseColor("#0AA3E4"));
                type_four.setTextColor(Color.parseColor("#000000"));
                type_five.setTextColor(Color.parseColor("#000000"));
                type_six.setTextColor(Color.parseColor("#000000"));
                type_seven.setTextColor(Color.parseColor("#000000"));
                type_eight.setTextColor(Color.parseColor("#000000"));
                type_nine.setTextColor(Color.parseColor("#000000"));
                type_ten.setTextColor(Color.parseColor("#000000"));
                type_eleven.setTextColor(Color.parseColor("#000000"));
                type_twelve.setTextColor(Color.parseColor("#000000"));
                type_thirteen.setTextColor(Color.parseColor("#000000"));
            }
        });

        type_four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("type_four", getScreenName());
                enteredText.setTypeface(type_4);
                selectedType = type_4;
                slectTypess=4;


                type_one.setTextColor(Color.parseColor("#000000"));
                type_two.setTextColor(Color.parseColor("#000000"));
                type_three.setTextColor(Color.parseColor("#000000"));
                type_four.setTextColor(Color.parseColor("#0AA3E4"));
                type_five.setTextColor(Color.parseColor("#000000"));
                type_six.setTextColor(Color.parseColor("#000000"));
                type_seven.setTextColor(Color.parseColor("#000000"));
                type_eight.setTextColor(Color.parseColor("#000000"));
                type_nine.setTextColor(Color.parseColor("#000000"));
                type_ten.setTextColor(Color.parseColor("#000000"));
                type_eleven.setTextColor(Color.parseColor("#000000"));
                type_twelve.setTextColor(Color.parseColor("#000000"));
                type_thirteen.setTextColor(Color.parseColor("#000000"));
            }
        });

        type_five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("type_five", getScreenName());
                enteredText.setTypeface(type_5);
                selectedType = type_5;
                slectTypess=5;


                type_one.setTextColor(Color.parseColor("#000000"));
                type_two.setTextColor(Color.parseColor("#000000"));
                type_three.setTextColor(Color.parseColor("#000000"));
                type_four.setTextColor(Color.parseColor("#000000"));
                type_five.setTextColor(Color.parseColor("#0AA3E4"));
                type_six.setTextColor(Color.parseColor("#000000"));
                type_seven.setTextColor(Color.parseColor("#000000"));
                type_eight.setTextColor(Color.parseColor("#000000"));
                type_nine.setTextColor(Color.parseColor("#000000"));
                type_ten.setTextColor(Color.parseColor("#000000"));
                type_eleven.setTextColor(Color.parseColor("#000000"));
                type_twelve.setTextColor(Color.parseColor("#000000"));
                type_thirteen.setTextColor(Color.parseColor("#000000"));
            }
        });




        type_six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("type_six", getScreenName());
                enteredText.setTypeface(type_6);
                selectedType = type_6;
                slectTypess=6;


                type_one.setTextColor(Color.parseColor("#000000"));
                type_two.setTextColor(Color.parseColor("#000000"));
                type_three.setTextColor(Color.parseColor("#000000"));
                type_four.setTextColor(Color.parseColor("#000000"));
                type_five.setTextColor(Color.parseColor("#000000"));
                type_six.setTextColor(Color.parseColor("#0AA3E4"));
                type_seven.setTextColor(Color.parseColor("#000000"));
                type_eight.setTextColor(Color.parseColor("#000000"));
                type_nine.setTextColor(Color.parseColor("#000000"));
                type_ten.setTextColor(Color.parseColor("#000000"));
                type_eleven.setTextColor(Color.parseColor("#000000"));
                type_twelve.setTextColor(Color.parseColor("#000000"));
                type_thirteen.setTextColor(Color.parseColor("#000000"));
            }
        });

        type_seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("type_seven", getScreenName());
                enteredText.setTypeface(type_7);
                selectedType = type_7;
                slectTypess=7;


                type_one.setTextColor(Color.parseColor("#000000"));
                type_two.setTextColor(Color.parseColor("#000000"));
                type_three.setTextColor(Color.parseColor("#000000"));
                type_four.setTextColor(Color.parseColor("#000000"));
                type_five.setTextColor(Color.parseColor("#000000"));
                type_six.setTextColor(Color.parseColor("#000000"));
                type_seven.setTextColor(Color.parseColor("#0AA3E4"));
                type_eight.setTextColor(Color.parseColor("#000000"));
                type_nine.setTextColor(Color.parseColor("#000000"));
                type_ten.setTextColor(Color.parseColor("#000000"));
                type_eleven.setTextColor(Color.parseColor("#000000"));
                type_twelve.setTextColor(Color.parseColor("#000000"));
                type_thirteen.setTextColor(Color.parseColor("#000000"));
            }
        });

        type_eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("type_eight", getScreenName());
                enteredText.setTypeface(type_8);
                selectedType = type_8;
                slectTypess=8;


                type_one.setTextColor(Color.parseColor("#000000"));
                type_two.setTextColor(Color.parseColor("#000000"));
                type_three.setTextColor(Color.parseColor("#000000"));
                type_four.setTextColor(Color.parseColor("#000000"));
                type_five.setTextColor(Color.parseColor("#000000"));
                type_six.setTextColor(Color.parseColor("#000000"));
                type_seven.setTextColor(Color.parseColor("#000000"));
                type_eight.setTextColor(Color.parseColor("#0AA3E4"));
                type_nine.setTextColor(Color.parseColor("#000000"));
                type_ten.setTextColor(Color.parseColor("#000000"));
                type_eleven.setTextColor(Color.parseColor("#000000"));
                type_twelve.setTextColor(Color.parseColor("#000000"));
                type_thirteen.setTextColor(Color.parseColor("#000000"));
            }
        });

        type_nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("type_nine", getScreenName());
                enteredText.setTypeface(type_9);
                selectedType = type_9;
                slectTypess=9;


                type_one.setTextColor(Color.parseColor("#000000"));
                type_two.setTextColor(Color.parseColor("#000000"));
                type_three.setTextColor(Color.parseColor("#000000"));
                type_four.setTextColor(Color.parseColor("#000000"));
                type_five.setTextColor(Color.parseColor("#000000"));
                type_six.setTextColor(Color.parseColor("#000000"));
                type_seven.setTextColor(Color.parseColor("#000000"));
                type_eight.setTextColor(Color.parseColor("#000000"));
                type_nine.setTextColor(Color.parseColor("#0AA3E4"));
                type_ten.setTextColor(Color.parseColor("#000000"));
                type_eleven.setTextColor(Color.parseColor("#000000"));
                type_twelve.setTextColor(Color.parseColor("#000000"));
                type_thirteen.setTextColor(Color.parseColor("#000000"));
            }
        });
        type_ten.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("type_ten", getScreenName());
                enteredText.setTypeface(type_10);
                selectedType = type_10;
                slectTypess=10;


                type_one.setTextColor(Color.parseColor("#000000"));
                type_two.setTextColor(Color.parseColor("#000000"));
                type_three.setTextColor(Color.parseColor("#000000"));
                type_four.setTextColor(Color.parseColor("#000000"));
                type_five.setTextColor(Color.parseColor("#000000"));
                type_six.setTextColor(Color.parseColor("#000000"));
                type_seven.setTextColor(Color.parseColor("#000000"));
                type_eight.setTextColor(Color.parseColor("#000000"));
                type_nine.setTextColor(Color.parseColor("#000000"));
                type_ten.setTextColor(Color.parseColor("#0AA3E4"));
                type_eleven.setTextColor(Color.parseColor("#000000"));
                type_twelve.setTextColor(Color.parseColor("#000000"));
                type_thirteen.setTextColor(Color.parseColor("#000000"));
            }
        });
        type_eleven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("type_eleven", getScreenName());
                enteredText.setTypeface(type_11);
                selectedType = type_11;
                slectTypess=11;


                type_one.setTextColor(Color.parseColor("#000000"));
                type_two.setTextColor(Color.parseColor("#000000"));
                type_three.setTextColor(Color.parseColor("#000000"));
                type_four.setTextColor(Color.parseColor("#000000"));
                type_five.setTextColor(Color.parseColor("#000000"));
                type_six.setTextColor(Color.parseColor("#000000"));
                type_seven.setTextColor(Color.parseColor("#000000"));
                type_eight.setTextColor(Color.parseColor("#000000"));
                type_nine.setTextColor(Color.parseColor("#000000"));
                type_ten.setTextColor(Color.parseColor("#000000"));
                type_eleven.setTextColor(Color.parseColor("#0AA3E4"));
                type_twelve.setTextColor(Color.parseColor("#000000"));
                type_thirteen.setTextColor(Color.parseColor("#000000"));
            }
        });
        type_twelve.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("type_twelve", getScreenName());
                enteredText.setTypeface(type_12);
                selectedType = type_12;
                slectTypess=12;


                type_one.setTextColor(Color.parseColor("#000000"));
                type_two.setTextColor(Color.parseColor("#000000"));
                type_three.setTextColor(Color.parseColor("#000000"));
                type_four.setTextColor(Color.parseColor("#000000"));
                type_five.setTextColor(Color.parseColor("#000000"));
                type_six.setTextColor(Color.parseColor("#000000"));
                type_seven.setTextColor(Color.parseColor("#000000"));
                type_eight.setTextColor(Color.parseColor("#000000"));
                type_nine.setTextColor(Color.parseColor("#000000"));
                type_ten.setTextColor(Color.parseColor("#000000"));
                type_eleven.setTextColor(Color.parseColor("#000000"));
                type_twelve.setTextColor(Color.parseColor("#000000"));
                type_thirteen.setTextColor(Color.parseColor("#0AA3E4"));
            }
        });
        type_thirteen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("type_thirteen", getScreenName());
                enteredText.setTypeface(type_13);
                selectedType = type_13;
                slectTypess=13;


                type_one.setTextColor(Color.parseColor("#0AA3E4"));
                type_two.setTextColor(Color.parseColor("#000000"));
                type_three.setTextColor(Color.parseColor("#000000"));
                type_four.setTextColor(Color.parseColor("#000000"));
                type_five.setTextColor(Color.parseColor("#000000"));
                type_six.setTextColor(Color.parseColor("#000000"));
                type_seven.setTextColor(Color.parseColor("#000000"));
                type_eight.setTextColor(Color.parseColor("#000000"));
                type_nine.setTextColor(Color.parseColor("#000000"));
                type_ten.setTextColor(Color.parseColor("#000000"));
                type_eleven.setTextColor(Color.parseColor("#000000"));
                type_twelve.setTextColor(Color.parseColor("#000000"));
                type_thirteen.setTextColor(Color.parseColor("#000000"));
            }
        });
        shadowTextt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("shadowTextt", getScreenName());
                sdFtCard.setVisibility(View.VISIBLE);
                horizontalScrollView.setVisibility(View.GONE);
                shadowText.setVisibility(View.VISIBLE);
                fontView.setImageResource(R.drawable.font_disable);
                fontString.setTextColor(Color.parseColor("#DCDCDC"));
                shadowView.setImageResource(R.drawable.add_shadow);
                shadowString.setTextColor(Color.parseColor("#FFFFFF"));
                colorView.setImageResource(R.drawable.color_disable);
                colorString.setTextColor(Color.parseColor("#DCDCDC"));

            }
        });

        shadowSeekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progresValue, boolean fromUser) {
                enteredText.setShadowLayer(1, progresValue / 5, progresValue / 5, Color.BLACK);
                shadowValue = progresValue / 5;
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }

        });
        saveText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("saveText", getScreenName());

                String originalText=enteredText.getText().toString();
                if (!originalText.isEmpty()){
                    Intent returnIntent = new Intent();
                    returnIntent.putExtra("originalText", enteredText.getText().toString());
                    returnIntent.putExtra("textColor",currentColor);
                    returnIntent.putExtra("shadowValue",shadowValue);
                    returnIntent.putExtra("typeFace",slectTypess);
                    setResult(Activity.RESULT_OK, returnIntent);
                    finish();
                }
                else {
                    Toast.makeText(PortraiteTextActivity.this,"Please enter some text", LENGTH_SHORT).show();
                }

            }
        });

        enteredText.setTypeface(type_1);
        selectedType = type_1;
        slectTypess=1;

    }

    private void createFonts() {
        selectedType = Typeface.createFromAsset(getAssets(), "fonts/new_five.ttf");
        type_1 = Typeface.createFromAsset(getAssets(), "fonts/BrushScriptStd.otf");
        type_2 = Typeface.createFromAsset(getAssets(), "fonts/FancyPantsNF.otf");
        type_3 = Typeface.createFromAsset(getAssets(), "fonts/Fiddums Family.ttf");
        type_4 = Typeface.createFromAsset(getAssets(), "fonts/Fortunaschwein_complete.ttf");
        type_5 = Typeface.createFromAsset(getAssets(), "fonts/FUNDR__.TTF");
        type_6 = Typeface.createFromAsset(getAssets(), "fonts/HoboStd.otf");
        type_7 = Typeface.createFromAsset(getAssets(), "fonts/hotpizza.ttf");
//            type_12 = Typeface.createFromAsset(getAssets(), "fonts/micross.ttf");
        type_8 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Bold.otf");
        type_9 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCond.otf");
        type_10 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCondItalic.otf");
        type_11 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Cond.otf");
        type_12 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-CondItalic.otf");
        type_13 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Italic.otf");


    }

   /* private void showWaterMarkDialog() {
        final Dialog dialog = new Dialog(PortraiteTextActivity.this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.save_mark);

        TextView markImg = dialog.findViewById(R.id.mark);
        TextView noMarkImg = dialog.findViewById(R.id.nomark);
        noMarkImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startRewardVideoAd();
                dialog.dismiss();
            }
        });
        markImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                withMark();
            }
        });

        dialog.show();
    }

    private void createFonts() {
        selectedType = Typeface.createFromAsset(getAssets(), "fonts/new_five.ttf");
        type_1 = Typeface.createFromAsset(getAssets(), "fonts/BrushScriptStd.otf");
        type_2 = Typeface.createFromAsset(getAssets(), "fonts/FancyPantsNF.otf");
        type_3 = Typeface.createFromAsset(getAssets(), "fonts/Fiddums Family.ttf");
        type_4 = Typeface.createFromAsset(getAssets(), "fonts/Fortunaschwein_complete.ttf");
        type_5 = Typeface.createFromAsset(getAssets(), "fonts/FUNDR__.TTF");
        type_6 = Typeface.createFromAsset(getAssets(), "fonts/HoboStd.otf");
        type_7 = Typeface.createFromAsset(getAssets(), "fonts/hotpizza.ttf");
//            type_12 = Typeface.createFromAsset(getAssets(), "fonts/micross.ttf");
        type_8 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Bold.otf");
        type_9 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCond.otf");
        type_10 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCondItalic.otf");
        type_11 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Cond.otf");
        type_12 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-CondItalic.otf");
        type_13 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Italic.otf");


    }

    private void openAlertDialognew(){

        final AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = (this).getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.alert_label_editor_new, null);
        final EditText enteredText = (EditText) dialogView.findViewById(R.id.text_view_new);
        final TextView textView = (TextView) dialogView.findViewById(R.id.text_new);
        final ImageButton cancelBtn = (ImageButton) dialogView.findViewById(R.id.cancel_text_btn_new);

        textView.setTypeface(type_1);
        enteredText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() > 0) {
                    cancelBtn.setVisibility(View.VISIBLE);
                } else {
                    cancelBtn.setVisibility(View.INVISIBLE);
                }
                textView.setText(enteredText.getText().toString());
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
//

        currentColor = ContextCompat.getColor(this, R.color.colorAccent);
        cancelBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                enteredText.setText("");
            }
        });
        builder.setView(dialogView);
        builder.setPositiveButton(getString(R.string.ok), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String text = enteredText.getText().toString();
                if (!text.isEmpty()) {
//                    addBubble(text, currentColor, selectedType);
                    real_text=text;
                    selectedType=type_1;
                    addStickerView(text, currentColor, type_1);
                } else {
                    enteredText.setError("This should not be empty");
                }
            }
        });
        builder.setNegativeButton(getString(R.string.cancel), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
            }
        });
        builder.create();
        builder.show();

    }

    private void addStickerView(String text, int currentColor, Typeface selectedType) {

        final StickerView stickerView = new StickerView(this);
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
                mViews.remove(stickerView);
                frame.removeView(stickerView);
                int sizee=mViews.size();
                if (sizee==0){
                   // fontTextBtn.setVisibility(View.INVISIBLE);
                   // colorTextBtn.setVisibility(View.INVISIBLE);
                   // shadowTextBtn.setVisibility(View.INVISIBLE);
                    fontTextBtn.setEnabled(false);
                    colorTextBtn.setEnabled(false);
                    shadowTextBtn.setEnabled(false);
                    saveLinear.setEnabled(false);
                    fontImage.setBackground(getResources().getDrawable(R.drawable.ic_disable_back));
                    colorImage.setBackground(getResources().getDrawable(R.drawable.ic_disable_back));
                    shadowImage.setBackground(getResources().getDrawable(R.drawable.ic_disable_back));
                    fontText.setTextColor(Color.parseColor("#DCDCDC"));
                    colorText.setTextColor(Color.parseColor("#DCDCDC"));
                    shadowTextColor.setTextColor(Color.parseColor("#DCDCDC"));

                }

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
                StickerView stickerTemp = (StickerView) mViews.remove(position);
                mViews.add(mViews.size(), stickerTemp);
            }
        });
        RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.MATCH_PARENT);

        lp.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM, RelativeLayout.TRUE);

        frame.addView(stickerView, lp);
        mViews.add(stickerView);
        if (mViews.size()==1){
            fontTextBtn.setEnabled(true);
            colorTextBtn.setEnabled(true);
            shadowTextBtn.setEnabled(true);
            saveLinear.setEnabled(true);
            fontImage.setBackground(getResources().getDrawable(R.drawable.ic_edite_icons_back));
            colorImage.setBackground(getResources().getDrawable(R.drawable.ic_edite_icons_back));
            shadowImage.setBackground(getResources().getDrawable(R.drawable.ic_edite_icons_back));

            fontText.setTextColor(Color.parseColor("#FFFFFF"));
            colorText.setTextColor(Color.parseColor("#FFFFFF"));
            shadowTextColor.setTextColor(Color.parseColor("#FFFFFF"));

        }
        setCurrentEdit(stickerView);
    }

    public Bitmap textAsBitmap(String text, float textSize, int textColor, Typeface selectedType) {
        Paint paint = new TextPaint();
        DisplayMetrics dm = getResources().getDisplayMetrics();
        paint.setTextSize(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, textSize, dm));
        paint.setTypeface(selectedType);
        paint.setColor(textColor);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setAntiAlias(true);
        paint.setShadowLayer(1, shadowValue, shadowValue, Color.BLACK);
        float baseline = -paint.ascent(); // ascent() is negative
        int width = (int) (paint.measureText(text) + 0.0f); // round
        int height = (int) (baseline + paint.descent() + 140.0f);
        Bitmap image = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(image);

        canvas.drawText(text, 0, baseline, paint);
        return image;
    }
    private void setCurrentEdit(StickerView stickerView) {
        if (mCurrentView != null) {
            mCurrentView.setInEdit(false);
        }

        mCurrentView = stickerView;
        stickerView.setInEdit(true);
    }

    public void reoveStickerBorders() {

        if (mCurrentView != null){
            mCurrentView.setInEdit(false);
        }


        shadowText.setVisibility(View.GONE);
        horizontalScrollView.setVisibility(View.GONE);



//        l2.setVisibility(View.INVISIBLE);


    }

    private void withMark() {
        water_mark.setVisibility(View.VISIBLE);
        reoveStickerBorders();
        frameLay.setDrawingCacheEnabled(true);
        if (PortraiteTextActivity.this.saveImageToSDCard(frameLay.getDrawingCache())) {
            startActivity(new Intent(PortraiteTextActivity.this, ShareFrame.class)
                    .putExtra("fromScreen", "Occasion")
                    .putExtra("SAVED_IMG", savedImage));
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            finish();
            Toast.makeText(PortraiteTextActivity.this, "Saved successfully in Album", LENGTH_SHORT).show();
        }
        frameLay.setDrawingCacheEnabled(false);
    }


    private void startRewardVideoAd() {
        alertDialog.setMessage("please wait..until Ad is load...");
        alertDialog.setCancelable(false);
        alertDialog.setIcon(R.drawable.icon);
        alertDialog.show();


        if (mRewardedVideoAd == null) {
            AdRequest adRequest = new AdRequest.Builder().build();
            RewardedAd.load(
                    PortraiteTextActivity.this,
                    getString(R.string.admob_reward_id),
                    adRequest,
                    new RewardedAdLoadCallback() {
                        @Override
                        public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                            mRewardedVideoAd = null;
                            if (alertDialog != null) {
                                if (alertDialog.isShowing() && !isFinishing()) {
                                    alertDialog.dismiss();
                                }
                            }
                        }

                        @Override
                        public void onAdLoaded(@NonNull RewardedAd rewardedAd) {
                            if (alertDialog != null) {
                                if (alertDialog.isShowing() && !isFinishing()) {
                                    alertDialog.dismiss();
                                }
                            }
                            mRewardedVideoAd = rewardedAd;
                            showRewardedVideo();
                        }
                    });
        }

    }

    private void showRewardedVideo() {
        if (mRewardedVideoAd == null) {
            Log.d("TAG", "The rewarded ad wasn't ready yet.");
            return;
        }

        mRewardedVideoAd.setFullScreenContentCallback(
                new FullScreenContentCallback() {
                    @Override
                    public void onAdShowedFullScreenContent() {
                    }

                    @Override
                    public void onAdFailedToShowFullScreenContent(AdError adError) {
                        mRewardedVideoAd = null;
                    }

                    @Override
                    public void onAdDismissedFullScreenContent() {
                        if (rewardVideoComplete && canRewarded) {
                            withoutMark();
                        } else {
                            rewardVideoComplete = false;
                            canRewarded = false;
                        }
                        mRewardedVideoAd = null;
                    }
                });
        mRewardedVideoAd.show(
                PortraiteTextActivity.this,
                new OnUserEarnedRewardListener() {
                    @Override
                    public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
                        canRewarded = true;
                        rewardVideoComplete = true;
                    }
                });
    }

    private void withoutMark() {

        reoveStickerBorders();
        frameLay.setDrawingCacheEnabled(true);
        if (PortraiteTextActivity.this.saveImageToSDCard(frameLay.getDrawingCache())) {
            startActivity(new Intent(PortraiteTextActivity.this, ShareFrame.class)
                    .putExtra("fromScreen", "Occasion")
                    .putExtra("SAVED_IMG", savedImage));
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            finish();
            Toast.makeText(PortraiteTextActivity.this, "Saved successfully in Album", LENGTH_SHORT).show();
        }
        frameLay.setDrawingCacheEnabled(false);
    }*/

   /* public boolean saveImageToSDCard(Bitmap b) {
        if (b != null) {
            try {
                String imgPath = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) ?
                        Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath()
                        : Environment.getExternalStorageDirectory().toString();

                File sdCardFile = new File(imgPath);
//                File sdCardFile = Environment.getExternalStorageDirectory();
                if (sdCardFile.canWrite()) {
                    File viewerFile = new File(sdCardFile, getString(R.string.app_name) + " occasion");
//                    File viewerFile = new File(sdCardFile, getString(R.string.app_name));
                    viewerFile.mkdirs();
                    int i = 0;
                    while (true) {
                        if (i >= Integer.MAX_VALUE) {
                            break;
                        }
                        this.imageFile = new File(viewerFile, "occasion" + String.format("%d.png", System.currentTimeMillis()));
//                        this.imageFile = new File(viewerFile, getString(R.string.app_name) + i + ".png");
                        if (!this.imageFile.exists()) {
                            this.imageFile.createNewFile();
                            ContentValues values = new ContentValues();
                            savedImage = this.imageFile.getAbsolutePath();
                            values.put("_data", this.imageFile.getAbsolutePath());
                            values.put("mime_type", "image/jpeg");
                            getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);

                            String outputPath = this.imageFile.getAbsolutePath();
                            String mimeType = "image/*";

                            MediaScannerConnection.scanFile(PortraiteTextActivity.this, new String[]{outputPath}, new String[]{mimeType}, null);

                            break;
                        }
                        i++;
                    }
                    FileOutputStream fileStream = new FileOutputStream(this.imageFile);
                    b.compress(Bitmap.CompressFormat.JPEG, 70, fileStream);
                    fileStream.close();
                } else {
                    Log.e("", "IOUtility - Cannot write to SD Card");
                }
//                askRating();
                return true;
            } catch (Exception e) {
                Log.e("", "IOUtility - Error - " + e);
                e.printStackTrace();
                MediaStore.Images.Media.insertImage(getContentResolver(), b, "LoveLockets", "edited by LoveLockets");
            }
        }

        return false;
    }*/
   /*@Override
   public void onConfigurationChanged(Configuration newConfig) {
       // refresh your views here
       super.onConfigurationChanged(newConfig);
   }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocaleHelper.onAttach(base));
    }*/
}