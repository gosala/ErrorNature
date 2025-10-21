package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;

import static android.widget.Toast.LENGTH_SHORT;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.OccationEdit;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;

import yuku.ambilwarna.AmbilWarnaDialog;

public class LandscapeTextActivity extends BaseActivity {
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
    int slectTypess = 1;
    ImageView fontView;
    ImageView shadowView;
    TextView fontString;
    TextView shadowString;
    CardView sdFtCard;
    ImageView colorView;
    TextView colorString;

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
        setContentView(R.layout.activity_landscape_text);
//        hideSystemUI();

        createFonts();

        enteredText = (TextView) findViewById(R.id.land_text);
        editeEnter = (EditText) findViewById(R.id.enter_text);
        horizontalScrollView = (HorizontalScrollView) findViewById(R.id.font_horizon);
        type_one = (TextView) findViewById(R.id.type_one);
        type_two = (TextView) findViewById(R.id.type_two);
        type_three = (TextView) findViewById(R.id.type_three);
        type_four = (TextView) findViewById(R.id.type_four);
        type_five = (TextView) findViewById(R.id.type_five);
        type_six = (TextView) findViewById(R.id.type_six);
        type_seven = (TextView) findViewById(R.id.type_seven);
        type_eight = (TextView) findViewById(R.id.type_eight);
        type_nine = (TextView) findViewById(R.id.type_nine);
        type_ten = (TextView) findViewById(R.id.type_ten);
        type_eleven = (TextView) findViewById(R.id.type_eleven);
        type_twelve = (TextView) findViewById(R.id.type_twelve);
        type_thirteen = (TextView) findViewById(R.id.type_thirteen);
        shadowText = (LinearLayout) findViewById(R.id.shadow_text_layout);
        shadowSeekbar = (SeekBar) findViewById(R.id.shadow_bg);
        colorImage = (LinearLayout) findViewById(R.id.color_text);
        fontImage = (LinearLayout) findViewById(R.id.font_image);
        shadowTextt = (LinearLayout) findViewById(R.id.shadow_textt);
        shadowSeekbar = (SeekBar) findViewById(R.id.shadow_bg);
        saveText = (LinearLayout) findViewById(R.id.save_text);
        fontView = (ImageView) findViewById(R.id.font_view);
        fontString = (TextView) findViewById(R.id.font_string);
        shadowView = (ImageView) findViewById(R.id.shadow_view);
        shadowString = (TextView) findViewById(R.id.shadow_string);
        sdFtCard = (CardView) findViewById(R.id.sd_ft_card);
        colorView = (ImageView) findViewById(R.id.color_view);
        colorString = (TextView) findViewById(R.id.color_string);

        if (getIntent().hasExtra("textedit")) {
            String textEdit = getIntent().getStringExtra("textedit");
            if (textEdit != null) {
                editeEnter.setText(textEdit.toString());
                enteredText.setText(textEdit.toString());
            }
        }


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

                AmbilWarnaDialog dialog = new AmbilWarnaDialog(LandscapeTextActivity.this, currentColor, true, new AmbilWarnaDialog.OnAmbilWarnaListener() {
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
                slectTypess = 1;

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
                slectTypess = 2;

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
                slectTypess = 3;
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
                slectTypess = 4;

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
                slectTypess = 5;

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
                slectTypess = 6;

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
                slectTypess = 7;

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
                slectTypess = 8;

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
                slectTypess = 9;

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
                slectTypess = 10;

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
                slectTypess = 11;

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
                slectTypess = 12;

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
                type_twelve.setTextColor(Color.parseColor("#0AA3E4"));
                type_thirteen.setTextColor(Color.parseColor("#000000"));
            }
        });
        type_thirteen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("type_thirteen", getScreenName());
                enteredText.setTypeface(type_13);
                selectedType = type_13;
                slectTypess = 13;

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

                String originalText = enteredText.getText().toString();
                if (!originalText.isEmpty()) {
                    Intent returnIntent = new Intent();
                    returnIntent.putExtra("originalText", enteredText.getText().toString());
                    returnIntent.putExtra("textColor", currentColor);
                    returnIntent.putExtra("shadowValue", shadowValue);
                    returnIntent.putExtra("typeFace", slectTypess);
                    setResult(Activity.RESULT_OK, returnIntent);
                    finish();
                } else {
                    Toast.makeText(LandscapeTextActivity.this, "Please enter some text", LENGTH_SHORT).show();
                }

            }
        });

        enteredText.setTypeface(type_1);
        selectedType = type_1;
        slectTypess = 1;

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
}