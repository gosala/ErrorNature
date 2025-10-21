package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.iap.ProductPrice;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.iap.SubcriptionServices;

public class No_Ads_Activity extends BaseActivity {

    public static SharedPreferences sharedPrefer;
    private final String PRODUCT_ID_WEEKLY = "weekly_sub_id";
    private final String PRODUCT_ID_MONTHLY = "monthly_sub_id";
    private final String PRODUCT_ID_YEARLY = "yearly_sub_id";
    public FirebaseAnalytics mFirebaseAnaytics;
    SubcriptionServices subcriptionServices;
    TextView restoreLinear;
    Dialog restoreDialog;
    TextView iapTermsConditions;
    private TextView mostPopular, ruppesCountSelected, finalStartText;
    private RelativeLayout weekly, yearly;
    private String checkPlan;
    private CardView continueBtn;
    private ImageView goHome;
    private ProgressBar noADsSpinner;
    private String produtID;
    private TextView yearlyTextView, weekprice;
    private String fromAct;
    private Bitmap beforeImage;
    private Bitmap afterImage;
    //FrameLayout container;
    private int screenWidth;
    private float progress = 0.5f;
    private boolean adspurchased;
    private RadioButton weekRb, yearRB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_no_ads);

        Window window = getWindow();
        window.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(Color.TRANSPARENT);

        View decorView = getWindow().getDecorView();
        decorView.setOnApplyWindowInsetsListener((v, insets) -> {
            return insets.consumeSystemWindowInsets();
        });

        //   ////getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
        restoreLinear = findViewById(R.id.restore);
        //  container = findViewById(R.id.container);
        mFirebaseAnaytics = FirebaseAnalytics.getInstance(this);
        iapTermsConditions = findViewById(R.id.terms_of_use);

        if (getIntent().hasExtra("fromAct")) {
            fromAct = "yes";
        } else {
            fromAct = "no";
        }

        FirebaseAnalytics.getInstance(No_Ads_Activity.this).logEvent("screen_view_iap", null);
        //   billingService = new BillingService(this);
        subcriptionServices = new SubcriptionServices(No_Ads_Activity.this, (Activity) No_Ads_Activity.this);
        goHome = findViewById(R.id.goHome);
//        mostPopular = findViewById(R.id.mostPopular);
        weekly = findViewById(R.id.weeklySubscriptioncolor);
        finalStartText = findViewById(R.id.finalStartText);
        yearly = findViewById(R.id.yearySubscription);
        yearlyTextView = findViewById(R.id.ne1799);
        weekprice = findViewById(R.id.rs399);
        noADsSpinner = findViewById(R.id.noADsSpinner);
        ruppesCountSelected = findViewById(R.id.ruppesCountSelected);

        continueBtn = findViewById(R.id.continueBtn);
        weekRb = findViewById(R.id.weekRb);
        yearRB = findViewById(R.id.yearRB);

        if (ProductPrice.getProductPrice() != null) {
            if (ProductPrice.getProductPrice().getYearprice() != null) {
                yearlyTextView.setText(ProductPrice.getProductPrice().getYearprice());
            }
        }
        if (ProductPrice.getProductPrice() != null) {
            if (ProductPrice.getProductPrice().getWeekprice() != null) {
                //weekprice.setText(ProductPrice.getProductPrice().getWeekprice() + this.getResources().getString(R.string.week));
                weekprice.setText(ProductPrice.getProductPrice().getWeekprice());

            }
        }

        yearRB.setChecked(false);
        weekRb.setChecked(true);
        checkPlan = "WEEKLY";


//        mostPopular.setVisibility(View.GONE);
//        finalStartText.setText(R.string.start_3_day_free_trial);
        finalStartText.setText(R.string.iap_continue);
        if (ProductPrice.getProductPrice() != null) {
            if (ProductPrice.getProductPrice().getWeekprice() != null) {
                ruppesCountSelected.setText(ProductPrice.getProductPrice().getWeekprice() + this.getResources().getString(R.string.week));
            }
        }


        weekly.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("weekly", getScreenName());
                checkPlan = "WEEKLY";
//                mostPopular.setVisibility(View.GONE);
                finalStartText.setText(R.string.iap_continue);
                if (ProductPrice.getProductPrice() != null) {
                    if (ProductPrice.getProductPrice().getWeekprice() != null) {
                        ruppesCountSelected.setText(ProductPrice.getProductPrice().getWeekprice() + No_Ads_Activity.this.getResources().getString(R.string.week));

                    }
                }

                yearRB.setChecked(false);
                weekRb.setChecked(true);
                yearly.setBackground(getResources().getDrawable(R.drawable.pro_card_bg));
                weekly.setBackground(getResources().getDrawable(R.drawable.pro_normal_card_bg));

            }
        });

        weekRb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("weekRb", getScreenName());
                checkPlan = "WEEKLY";
//                mostPopular.setVisibility(View.GONE);
                finalStartText.setText(R.string.iap_continue);
                if (ProductPrice.getProductPrice() != null) {
                    if (ProductPrice.getProductPrice().getWeekprice() != null) {
                        ruppesCountSelected.setText(ProductPrice.getProductPrice().getWeekprice() + No_Ads_Activity.this.getResources().getString(R.string.week));

                    }
                }

                yearRB.setChecked(false);
                weekRb.setChecked(true);
                yearly.setBackground(getResources().getDrawable(R.drawable.pro_card_bg));
                weekly.setBackground(getResources().getDrawable(R.drawable.pro_normal_card_bg));
            }
        });

        yearly.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("yearly", getScreenName());
                checkPlan = "YEARLY";
                yearRB.setChecked(true);
                weekRb.setChecked(false);
                finalStartText.setText(R.string.iap_continue);
                if (ProductPrice.getProductPrice() != null) {
                    if (ProductPrice.getProductPrice().getYearprice() != null) {
                        ruppesCountSelected.setText(ProductPrice.getProductPrice().getYearprice() + No_Ads_Activity.this.getResources().getString(R.string.year));
                    }
                }
                yearly.setBackground(getResources().getDrawable(R.drawable.pro_normal_card_bg));
                weekly.setBackground(getResources().getDrawable(R.drawable.pro_card_bg));
            }
        });

        yearRB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("yearRB", getScreenName());
                checkPlan = "YEARLY";
                yearRB.setChecked(true);
                weekRb.setChecked(false);
                finalStartText.setText(R.string.iap_continue);
                if (ProductPrice.getProductPrice() != null) {
                    if (ProductPrice.getProductPrice().getYearprice() != null) {
                        ruppesCountSelected.setText(ProductPrice.getProductPrice().getYearprice() + No_Ads_Activity.this.getResources().getString(R.string.year));
                    }
                }
                yearly.setBackground(getResources().getDrawable(R.drawable.pro_normal_card_bg));
                weekly.setBackground(getResources().getDrawable(R.drawable.pro_card_bg));
            }
        });


        continueBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("continueBtn", getScreenName());
                FirebaseAnalytics.getInstance(No_Ads_Activity.this).logEvent("button_click_iap_continue", null);
                if (checkPlan.equals("WEEKLY")) {
                    produtID = PRODUCT_ID_WEEKLY;
                    subcriptionServices.getBillingConnection(No_Ads_Activity.this, produtID);
                    FirebaseAnalytics.getInstance(No_Ads_Activity.this).logEvent("button_click_iap_weekly", null);

                } else if (checkPlan.equals("YEARLY")) {
                    produtID = PRODUCT_ID_YEARLY;
                    subcriptionServices.getBillingConnection(No_Ads_Activity.this, produtID);
                    FirebaseAnalytics.getInstance(No_Ads_Activity.this).logEvent("button_click_iap_yearly", null);
                }
            }
        });

        goHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("goHome", getScreenName());
                FirebaseAnalytics.getInstance(No_Ads_Activity.this).logEvent("navigation_back_iap", null);
                if (fromAct != null) {
                    if (fromAct.equals("yes")) {
                        goHome.setVisibility(View.GONE);
                        noADsSpinner.setVisibility(View.VISIBLE);
                        onBackPressed();
                        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                    } else {
                        /*Intent splashTOHome = new Intent(No_Ads_Activity.this, Home.class);
                        splashTOHome.putExtra("SPLASH", "FROMSPLASH");
                        startActivity(splashTOHome);
                        logAfterSplashSubScriptionDialog();*/
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        finish();
                    }
                }

            }
        });

        restoreLinear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("restoreLinear", getScreenName());

                if (subcriptionServices != null) {
                    subcriptionServices.checkPurchaseHistory(No_Ads_Activity.this);
                }
                sharedPrefer = getSharedPreferences("SUBSCRIBE", Context.MODE_PRIVATE);
                adspurchased = sharedPrefer.getBoolean("ITEM_OWNED", false);

                if (adspurchased) {
                    CommonMethods.getInstance().disableAds();
                    //  universalAppOpen = true;
                    CommonMethods.getInstance().setUniversalAppOpen(false);

                } else {
                    showRestoreDialog();
                }
            }
        });

        iapTermsConditions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("iapTermsConditions", getScreenName());

                Intent intent = new Intent(No_Ads_Activity.this, PrivacyPolicy.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);

            }
        });
    }


    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocaleHelper.onAttach(base));
    }

    @Override
    public void onBackPressed() {

        if (fromAct != null) {
            if (fromAct.equals("yes")) {
                Intent returnIntent = new Intent();
                setResult(Activity.RESULT_OK, returnIntent);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                No_Ads_Activity.this.finish();
            } else {
            }
        }

    }


    @Override
    protected void onResume() {
        super.onResume();
        if (subcriptionServices != null) {
            subcriptionServices.onResume();
        }
    }

    private void showRestoreDialog() {
        restoreDialog = new Dialog(this);
        restoreDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        restoreDialog.setContentView(R.layout.restore_layout);


        restoreDialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        restoreDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        restoreDialog.getWindow().setGravity(Gravity.CENTER);


        restoreDialog.setCancelable(false);
        final TextView okRes = restoreDialog.findViewById(R.id.ok_res);

        if (restoreDialog != null && !restoreDialog.isShowing()) {
            restoreDialog.show();
        }
        okRes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (restoreDialog != null && restoreDialog.isShowing()) {
                    restoreDialog.dismiss();
                }
            }
        });
    }


}