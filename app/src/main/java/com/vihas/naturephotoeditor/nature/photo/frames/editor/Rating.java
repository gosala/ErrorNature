package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.Locale;


public class Rating extends BaseActivity {

    ImageView star_one, star_two, star_three, star_four, star_five;
    int ratingCnt = 0;
  //  Button submit, cancel;
    ImageView cancel;
    Locale myLocale;
    String app_lang, phone_lang;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rating);
        getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.WRAP_CONTENT);
        setFinishOnTouchOutside(false);
        if (android.os.Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        }

        app_lang = getSharedPreferences("PHOTOFR", MODE_PRIVATE).getString("Lang", "en");
        phone_lang = Locale.getDefault().getLanguage();
        if (app_lang.equals(phone_lang)) {
            onInit();
        } else {
            switch (app_lang) {
                case "hi":
                    setLocale("hi");
                    break;
                case "te":
                    setLocale("te");
                    break;
                case "se":
                    setLocale("se");
                    break;
                case "fr":
                    setLocale("fr");
                    break;
                case "de":
                    setLocale("de");
                    break;
                case "ga":
                    setLocale("ga");
                    break;
                case "pt":
                    setLocale("pt");
                    break;
                default:
                    setLocale("en");
                    break;
            }
        }


    }

    void onInit() {
       /* exit_msg = findViewById(R.id.exit_msg);
        exit_msg.setText(R.string.exit_msg_dis);*/

        star_one = findViewById(R.id.star_one);
        star_two = findViewById(R.id.star_two);
        star_three = findViewById(R.id.star_three);
        star_four = findViewById(R.id.star_four);
        star_five = findViewById(R.id.star_five);
        //submit = findViewById(R.id.submit);
        cancel = findViewById(R.id.cancel_new);

       // cancel.setTag(R.string.cancel);


        star_one.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               // giveFeedback();
                ratingCnt = 1;
                star_one.setColorFilter(ContextCompat.getColor(Rating.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_two.setColorFilter(ContextCompat.getColor(Rating.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_three.setColorFilter(ContextCompat.getColor(Rating.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_four.setColorFilter(ContextCompat.getColor(Rating.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_five.setColorFilter(ContextCompat.getColor(Rating.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                giveFeedback();
            }
        });
        star_two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               // giveFeedback();
                ratingCnt = 2;
                star_one.setColorFilter(ContextCompat.getColor(Rating.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_two.setColorFilter(ContextCompat.getColor(Rating.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_three.setColorFilter(ContextCompat.getColor(Rating.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_four.setColorFilter(ContextCompat.getColor(Rating.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_five.setColorFilter(ContextCompat.getColor(Rating.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                giveFeedback();
            }
        });
        star_three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //giveFeedback();
                ratingCnt = 3;
                star_one.setColorFilter(ContextCompat.getColor(Rating.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_two.setColorFilter(ContextCompat.getColor(Rating.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_three.setColorFilter(ContextCompat.getColor(Rating.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_four.setColorFilter(ContextCompat.getColor(Rating.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_five.setColorFilter(ContextCompat.getColor(Rating.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                giveFeedback();
            }
        });
        star_four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               // gotoConsole();
                ratingCnt = 4;
                star_one.setColorFilter(ContextCompat.getColor(Rating.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_two.setColorFilter(ContextCompat.getColor(Rating.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_three.setColorFilter(ContextCompat.getColor(Rating.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_four.setColorFilter(ContextCompat.getColor(Rating.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_five.setColorFilter(ContextCompat.getColor(Rating.this, R.color.unselected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                gotoConsole();
            }
        });
        star_five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               // gotoConsole();
                ratingCnt = 5;
                star_one.setColorFilter(ContextCompat.getColor(Rating.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_two.setColorFilter(ContextCompat.getColor(Rating.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_three.setColorFilter(ContextCompat.getColor(Rating.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_four.setColorFilter(ContextCompat.getColor(Rating.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                star_five.setColorFilter(ContextCompat.getColor(Rating.this, R.color.selected_star), android.graphics.PorterDuff.Mode.MULTIPLY);
                gotoConsole();
            }
        });
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                onBackPressed();
            }
        });

      /*  rate_us_text.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (ratingCnt > 3) {
                    gotoConsole();
                } else if (ratingCnt == 0) {
                    Toast.makeText(Rating.this, "Select rating", Toast.LENGTH_SHORT).show();
                } else {
                    giveFeedback();
                }


            }
        });*/
    }

    private void giveFeedback() {

        /*Intent Email = new Intent(Intent.ACTION_SEND);
        Email.setType("text/email");
        Email.putExtra(Intent.EXTRA_EMAIL, new String[] { getResources().getString(R.string.app_email) });
        Email.putExtra(Intent.EXTRA_SUBJECT, getResources().getString(R.string.app_name) + " Feedback");
        if(Email.resolveActivity(getPackageManager()) != null){
            startActivity(Intent.createChooser(Email, "Send mail to Developer:"));
        }*/
        AppHelper.setRatingDone(Rating.this);
        try{
            Intent intent = new Intent(Intent.ACTION_VIEW);
            Uri data = Uri.parse("mailto:"+getResources().getString(R.string.app_email)+"?subject=" + getResources().getString(R.string.app_name) + " Feedback" + "&body=");
            intent.setData(data);
            startActivity(intent);

        }catch (Exception exception){
            System.out.println(exception);
        }




        /*Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"+getResources().getString(R.string.app_email))); // only email apps should handle this
        intent.putExtra(Intent.EXTRA_EMAIL, "");
        intent.putExtra(Intent.EXTRA_SUBJECT, getResources().getString(R.string.app_name) + " Feedback");
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        }*/

        /*Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("mailto:" + getResources().getString(R.string.app_email)));
        intent.putExtra(Intent.EXTRA_SUBJECT, getResources().getString(R.string.app_name) + " Feedback");
        intent.putExtra(Intent.EXTRA_TEXT, "");
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            System.out.println(e.getMessage());
        }*/
        finish();
    }

    private void gotoConsole() {
        AppHelper.setRatingDone(Rating.this);
        AppHelper.rateOurAPP(Rating.this);
        finish();
    }


    @Override
    public void onBackPressed() {
        super.onBackPressed();
//        showAdMobInterstitialAd();
    }


    public void setLocale(String lang) {
        /*myLocale = new Locale(lang);
        Resources res = getResources();
        DisplayMetrics dm = res.getDisplayMetrics();
        Configuration conf = res.getConfiguration();
//        conf.locale = myLocale;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            conf.setLocale(myLocale);
        } else {
            conf.locale = myLocale;
        }
//        res.updateConfiguration(conf, dm);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            getApplicationContext().createConfigurationContext(conf);
        } else {
            res.updateConfiguration(conf, dm);
        }
//        Intent refresh = new Intent(this, StartingActivity.class);
//        startActivity(refresh);*/

        onInit();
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
