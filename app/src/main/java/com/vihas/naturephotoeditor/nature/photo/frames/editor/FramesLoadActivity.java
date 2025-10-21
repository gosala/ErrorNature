package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.Home.fromFeatureMain;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.BlendList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.nameOfcategories;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.concurrent.ExecutorService;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.bumptech.glide.Glide;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments.FaceSwapFrag;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments.NonAiFrag;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.widget.BlendBean;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;

public class FramesLoadActivity extends BaseActivity {
    ViewPager viewPager;
    TabLayout tabLayout;
    ArrayList<String> categoryNamesArrylist = new ArrayList<>();
    ArrayList<String> categoryArrylist = new ArrayList<>();
    ArrayList<Integer> tabicon = new ArrayList<>();
    String fromFeature;
    ImageView tabIcon;
    TextView tabText;
    String blendSJson = "";
    String singleSJson = "";
    String doubleSJson = "";
    ShimmerFrameLayout progress_bar;

    private String fromFeaturess;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_frames_load);


        viewPager = findViewById(R.id.viewPager);
        tabLayout = findViewById(R.id.tabLayout);
        progress_bar = findViewById(R.id.progress_bar);
        fromFeature = getIntent().getStringExtra("FROM_FEATURE");

        /*if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(FramesLoadActivity.this, "inapp", CloudDatabase.getFirebase().getAdNative());
            }
        }*/

        findViewById(R.id.backSeeAll).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("backSeeAll", getScreenName());
                onBackPressed();
            }
        });

        categoryNamesArrylist.clear();
        categoryArrylist.clear();
        tabicon.clear();
        if (fromFeature != null) {
            if (fromFeature.equals("SINGLE")) {
                FirebaseAnalytics.getInstance(FramesLoadActivity.this).logEvent("screen_view_see_all_faceswap_single", null);
                if (CloudDatabase.getFirebase().isEnableFaceSwap()) {
                    if (CommonMethods.getInstance() != null) {
                        if (CloudDatabase.getFirebase().getNewSinglefaceSwapCategoriesJson() != null) {
                            if (!CloudDatabase.getFirebase().getNewSinglefaceSwapCategoriesJson().equals("")) {
                                String jsonString = CloudDatabase.getFirebase().getNewSinglefaceSwapCategoriesJson();
                                CommonMethods.getInstance().setCommonFaceSwapJson(jsonString);
                            }
                        }

                    }
                }
                tabicon.add(R.drawable.single_frame);
                tabicon.add(R.drawable.double_frame);

                if (CloudDatabase.getFirebase()!=null){
                    if (CloudDatabase.getFirebase().isEanbleFrames()){
                        categoryNamesArrylist.add(getString(R.string.single_frame));
                        categoryNamesArrylist.add("    " + this.getString(R.string.f_swap) + "   ");
                    }
                    else {
                        categoryNamesArrylist.add("    " + this.getString(R.string.f_swap) + "   ");
                        categoryNamesArrylist.add(getString(R.string.single_frame));

                    }
                }

            } else if (fromFeature.equals("DOUBLE")) {
                FirebaseAnalytics.getInstance(FramesLoadActivity.this).logEvent("screen_view_see_all_faceswap_double", null);
                if (CloudDatabase.getFirebase().isEnableCoupleFaceSwap()) {
                    if (CommonMethods.getInstance() != null) {

                        if (CloudDatabase.getFirebase().getFaceSwapCoupleJson() != null) {
                            if (!CloudDatabase.getFirebase().getFaceSwapCoupleJson().equals("")) {
                                String jsonString = CloudDatabase.getFirebase().getFaceSwapCoupleJson();
                                // Log.d("coupleeeeeeeeeeeeee",jsonString);
                                CommonMethods.getInstance().setCommonFaceSwapJson(jsonString);
                            }
                        }

                    }
                }
                tabicon.add(R.drawable.single_frame);
                tabicon.add(R.drawable.double_frame);

//                if (CloudDatabase.getFirebase()!=null){
//                    if (CloudDatabase.getFirebase().isEanbleFrames()){
//                        categoryNamesArrylist.add(this.getString(R.string.double_frames));
//                        categoryNamesArrylist.add(this.getString(R.string.dual_faceswap));
//                        Log.d("FramesLoad","Double");
//                    }
//                    else {
//                        categoryNamesArrylist.add(this.getString(R.string.dual_faceswap));
//                        categoryNamesArrylist.add(this.getString(R.string.double_frames));
//                        Log.d("FramesLoad","Double");
//                    }
//                }
                if (CloudDatabase.getFirebase()!=null){
                    if (CloudDatabase.getFirebase().isEanbleFrames()){
                        categoryNamesArrylist.add(getString(R.string.double_frames));
                        categoryNamesArrylist.add("    " + this.getString(R.string.dual_faceswap) + "   ");
                        Log.d("FramesLoad","Categories: " + categoryNamesArrylist.toString());
                    }
                    else {
                        categoryNamesArrylist.add("    " + this.getString(R.string.dual_faceswap) + "   ");
                        categoryNamesArrylist.add(getString(R.string.dual_frames));
                        Log.d("FramesLoad","Categories: " + categoryNamesArrylist.toString());

                    }
                }


            }
        }


        initializeStrings();
        if (getIntent().hasExtra("FROM_FEATURE")) {
            fromFeatureMain = getIntent().getStringExtra("FROM_FEATURE");
            if (getIntent().getStringExtra("FROM_FEATURE").equals("SINGLE")) {
                addBlendList(singleSJson);

            } else if (getIntent().getStringExtra("FROM_FEATURE").equals("DOUBLE")) {
                addBlendList(doubleSJson);

            }
        }
        Bundle args = new Bundle();
        args.putString("fromFeat", getIntent().getStringExtra("FROM_FEATURE"));
        if (getIntent().hasExtra("MoveTo")) {
            args.putString("MoveTo", getIntent().getStringExtra("MoveTo"));
        } else {

            args.putString("MoveTo", "");
        }
        Log.d("fromFeat", "bundleParams: " + "is FROM_FEATURE  Null  " + getIntent().getStringExtra("FROM_FEATURE"));


        Executors.newSingleThreadExecutor().execute(() -> {
            runOnUiThread(() -> {
                setupViewPager(viewPager);
                tabLayout.setupWithViewPager(viewPager);
            });
        });


        if (tabicon != null && categoryNamesArrylist != null) {
            for (int i = 0; i < categoryNamesArrylist.size(); i++) {
                LinearLayout tabView = (LinearLayout) LayoutInflater.from(this).inflate(R.layout.custom_view_tab, null);
                tabIcon = tabView.findViewById(R.id.tabIcon);
                tabIcon.setVisibility(View.GONE);
                tabText = tabView.findViewById(R.id.tabText);
                tabView.setLayoutParams(new ViewGroup.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
//                tabIcon.setImageResource(tabicon.get(i));
                // Set size in dp
                int iconSizeInDp = 40;
// Convert dp to pixels
                float scale = getResources().getDisplayMetrics().density;
                int iconSizeInPixels = (int) (iconSizeInDp * scale + 0.5f);

// Get existing LayoutParams
                ViewGroup.LayoutParams layoutParams = tabIcon.getLayoutParams();

// Check if LayoutParams are of type MarginLayoutParams
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    // If so, update the width and height
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.width = iconSizeInPixels;
                    marginLayoutParams.height = iconSizeInPixels;
                } else {
                    // If not, create new LayoutParams with the specified size
                    layoutParams = new ViewGroup.LayoutParams(iconSizeInPixels, iconSizeInPixels);


                }
// Update LayoutParams for tabIcon
                tabIcon.setLayoutParams(layoutParams);
                Glide.with(this).load(tabicon.get(i)).into(tabIcon);
                tabText.setText(categoryNamesArrylist.get(i));
                TabLayout.Tab tab = tabLayout.getTabAt(i);
                if (tab != null) {
                    tab.setCustomView(tabView);
                } else {
                    Log.d("setupTabIcons", "setupTabIcons: null ");
                }
            }

        }
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                // Highlight the selected tab
                highlightTab(tab, true);
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                // Set the unselected tab to normal state
                highlightTab(tab, false);
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                // Optionally handle tab reselection
            }
        });

        // Highlight the first tab by default
        TabLayout.Tab firstTab = tabLayout.getTabAt(0);
        if (firstTab != null) {
            highlightTab(firstTab, true);
        }

    }

    @Override
    protected void onResume() {
        super.onResume();

        if (CloudDatabase.getFirebase()!=null) {
            Log.d("screeeeeeeeeeeeeen", "222222222");
            if (CloudDatabase.getFirebase().getMainFramePath() == null) {
                finish();
            }
            else {
                if (BlendList!=null){
                    if (BlendList.size()==0){
                        finish();
                    }
                }

            }


        }
        if(CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().isCommonScreenInterstitial()){
            InterstitialAdManager.getInstance().loadInterstitialAd(FramesLoadActivity.this, getResources().getString(R.string.frame_sec), getResources().getString(R.string.frame_sec), "imageSel", CloudDatabase.getFirebase().isCommonScreenInterstitial());
        }
        /*if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(FramesLoadActivity.this, "inapp", CloudDatabase.getFirebase().getAdNative());
            }
        }*/
    }

    private void highlightTab(TabLayout.Tab tab, boolean isSelected) {
        View customTabView = tab.getCustomView();
        if (customTabView != null) {
            if (isSelected) {
            } else {
            }
        }
    }

    private void setupViewPager(ViewPager viewPager) {


//        new Handler().postDelayed(() -> {

        progress_bar.stopShimmer();
        progress_bar.animate().alpha(0f).setDuration(100).withEndAction(() -> progress_bar.setVisibility(View.GONE)).start();
        ViewPagerAdapterCat adapter = new ViewPagerAdapterCat(getSupportFragmentManager());
        if (CloudDatabase.getFirebase()!=null && (fromFeature.equals("SINGLE"))){
            if (CloudDatabase.getFirebase().isEanbleFrames()){
                adapter.addFragment(new NonAiFrag(), getString(R.string.single_frame));
                adapter.addFragment(new FaceSwapFrag(), getString(R.string.f_swap));
            }
            else {
                adapter.addFragment(new FaceSwapFrag(), getString(R.string.f_swap));
                adapter.addFragment(new NonAiFrag(), getString(R.string.single_frame));
            }
        }
        if (CloudDatabase.getFirebase()!=null && (fromFeature.equals("DOUBLE"))){
            if (CloudDatabase.getFirebase().isEanbleFrames()){
                adapter.addFragment(new NonAiFrag(), getString(R.string.dual_frames));
                adapter.addFragment(new FaceSwapFrag(), getString(R.string.dual_faceswap));
            }
            else {
                adapter.addFragment(new FaceSwapFrag(), getString(R.string.dual_faceswap));
                adapter.addFragment(new NonAiFrag(), getString(R.string.dual_frames));
            }
        }

        viewPager.setAdapter(adapter);

//        }, 1000);
    }

    private void addBlendList(String frameJson) {
        BlendList.clear();
        try {
            JSONArray blendDynamic = new JSONArray(frameJson);
            if (blendDynamic != null) {
                if (blendDynamic.length() > 0) {
                    for (int cn = 0; cn < blendDynamic.length(); cn++) {
                        JSONObject obj = new JSONObject(blendDynamic.getString(cn));
                        BlendList.add(new BlendBean(obj.getString("catName"), obj.getString("catPath"), obj.getString("catCount"), obj.getString("catOri"), obj.getString("fPath")));
                    }
                }
            }
        } catch (Throwable t) {

        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        FirebaseAnalytics.getInstance(FramesLoadActivity.this).logEvent("navigation_back_see_all", null);
//        finish();
    }

    public ArrayList<String> getCatList(String jsonString) {
        if (jsonString != null) {

            String jsonInfo = null;
            jsonInfo = jsonString;
            ArrayList<String> categoriesList = new ArrayList<>();
//        if (jsonInfo!= null && CommonMethods.getInstance().getJsonString() != null) {
//            jsonInfo = CommonMethods.getInstance().getJsonString();
            if (jsonInfo != null && jsonInfo.length() > 0) {
                try {
                    // Parse the JSON data
                    JSONObject jsonDataObject = new JSONObject(jsonInfo);

                    // Iterate through the JSON object
                    Iterator<String> keys = jsonDataObject.keys();
                    while (keys.hasNext()) {
                        String category = keys.next();
                        JSONObject categoryData = jsonDataObject.getJSONObject(category);

                        // Get the dynamic key for URLs from the JSON data
                        String urlsKey = categoryData.keys().next();

                        // Add category to the list
                        categoriesList.add(category);
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
//            }
            }
            return categoriesList;

        }
        return null;


    }

    private void initializeStrings() {
        nameOfcategories.clear();
        if (CommonMethods.getInstance() != null) {
            if (CommonMethods.getInstance().getCommonFaceSwapJson() != null) {
                if (!CommonMethods.getInstance().getCommonFaceSwapJson().equals("")) {
                    String jsonString = CommonMethods.getInstance().getCommonFaceSwapJson();

                    ArrayList<String> categoryNames = getCatList(jsonString);
                    if (categoryNames != null) {
                        nameOfcategories.addAll(categoryNames);
                    }

                } else {
                    Log.d("FaceSwap", "nameOfcategories: " + "no Data  nameOfcategories   0011");
                }
            } else {
                Log.d("FaceSwap", "nameOfcategories: " + "no Data  nameOfcategories   0222");
            }
        }
        String sampleT = getString(R.string.trending);
        String sampleM = getString(R.string.mountain);
        String sampleCa = getString(R.string.cake);
        String sampleBi = getString(R.string.bike);
        String sampleCu = getString(R.string.cup);
        String sampleV = getString(R.string.village);
        String sampleBe = getString(R.string.beach);
        String sampleH = getString(R.string.hoarding);
        String sampleWa = getString(R.string.waterfall);
        String sampleWi = getString(R.string.wild);
        String sampleR = getString(R.string.romantic);
        String sampleG = getString(R.string.garden);

        blendSJson = "[\n" + "\t{\"catName\" : \"" + sampleT + "\", \"catCount\" : \"20\", \"catPath\" : \"trending\", \"catOri\" : \"land\", \"fPath\" : \"aapthi_blend_\"},\n" + "\t{\"catName\" : \"" + sampleM + "\", \"catCount\" : \"14\", \"catPath\" : \"mountain\", \"catOri\" : \"land\", \"fPath\" : \"mountainf_\"},\n" + "\t{\"catName\" : \"" + sampleCa + "\", \"catCount\" : \"14\", \"catPath\" : \"cake\", \"catOri\" : \"land\", \"fPath\" : \"cakef_\"},\n" + "\t{\"catName\" : \"" + sampleBi + "\", \"catCount\" : \"14\", \"catPath\" : \"bike\", \"catOri\" : \"land\", \"fPath\" : \"bikef_\"},\n" + "\t{\"catName\" : \"" + sampleCu + "\", \"catCount\" : \"14\", \"catPath\" : \"coffee\", \"catOri\" : \"portrait\", \"fPath\" : \"coffeef_\"},\n" + "\t{\"catName\" : \"" + sampleV + "\", \"catCount\" : \"14\", \"catPath\" : \"village\", \"catOri\" : \"land\", \"fPath\" : \"villagef_\"},\n" + "\t{\"catName\" : \"" + sampleBe + "\", \"catCount\" : \"14\", \"catPath\" : \"beach\", \"catOri\" : \"land\", \"fPath\" : \"beachf_\"},\n" + "\t{\"catName\" : \"" + sampleH + "\", \"catCount\" : \"14\", \"catPath\" : \"hoarding\", \"catOri\" : \"land\", \"fPath\" : \"hoarding_\"},\n" + "\t{\"catName\" : \"" + sampleWa + "\", \"catCount\" : \"14\", \"catPath\" : \"waterfall\", \"catOri\" : \"land\", \"fPath\" : \"waterfall_\"},\n" + "\t{\"catName\" : \"" + sampleWi + "\", \"catCount\" : \"14\", \"catPath\" : \"wild\", \"catOri\" : \"land\", \"fPath\" : \"wild_\"},\n" + "\t{\"catName\" : \"" + sampleR + "\", \"catCount\" : \"14\", \"catPath\" : \"romantic\", \"catOri\" : \"land\", \"fPath\" : \"love_\"},\n" + "\t{\"catName\" : \"" + sampleG + "\", \"catCount\" : \"14\", \"catPath\" : \"garden\", \"catOri\" : \"land\", \"fPath\" : \"garden_\"}\n" + "]";
        String dynCount = "60";
        if (CloudDatabase.getFirebase().getTrendingSingleCount() != null) {
            if (!CloudDatabase.getFirebase().getTrendingSingleCount().equals("")) {
                dynCount = CloudDatabase.getFirebase().getTrendingSingleCount();
            }
        }
        singleSJson = "[\n" + "\t{\"catName\" : \"" + sampleT + "\", \"catCount\" : \"" + dynCount + "\", \"catPath\" : \"trending\", \"catOri\" : \"land\", \"fPath\" : \"aapthi_frame\"},\n" + "\t{\"catName\" : \"" + sampleM + "\", \"catCount\" : \"14\", \"catPath\" : \"mountain\", \"catOri\" : \"land\", \"fPath\" : \"mountainf_\"},\n" + "\t{\"catName\" : \"" + sampleCa + "\",\"catCount\" : \"14\", \"catPath\" : \"cake\", \"catOri\" : \"land\", \"fPath\" : \"cakef_\"},\n" + "\t{\"catName\" : \"" + sampleBi + "\",\"catCount\" : \"14\", \"catPath\" : \"bike\", \"catOri\" : \"land\", \"fPath\" : \"bikef_\"},\n" + "\t{\"catName\" : \"" + sampleCu + "\",\"catCount\" : \"14\", \"catPath\" : \"coffee\", \"catOri\" : \"portrait\", \"fPath\" : \"coffeef_\"},\n" + "\t{\"catName\" : \"" + sampleV + "\", \"catCount\" : \"14\", \"catPath\" : \"village\", \"catOri\" : \"land\", \"fPath\" : \"villagef_\"},\n" + "\t{\"catName\" : \"" + sampleBe + "\",\"catCount\" : \"14\", \"catPath\" : \"beach\", \"catOri\" : \"land\", \"fPath\" : \"beachf_\"},\n" + "\t{\"catName\" : \"" + sampleH + "\", \"catCount\" : \"14\", \"catPath\" : \"hoarding\", \"catOri\" : \"land\", \"fPath\" : \"hoarding_\"},\n" + "\t{\"catName\" : \"" + sampleWa + "\", \"catCount\" : \"14\", \"catPath\" : \"waterfall\", \"catOri\" : \"land\", \"fPath\" : \"waterfall_\"},\n" + "\t{\"catName\" : \"" + sampleWi + "\", \"catCount\" : \"14\", \"catPath\" : \"wild\", \"catOri\" : \"land\", \"fPath\" : \"wild_\"},\n" + "\t{\"catName\" : \"" + sampleR + "\",  \"catCount\" : \"14\", \"catPath\" : \"romantic\", \"catOri\" : \"portrait\", \"fPath\" : \"love_\"},\n" + "\t{\"catName\" : \"" + sampleG + "\",  \"catCount\" : \"14\", \"catPath\" : \"garden\", \"catOri\" : \"land\", \"fPath\" : \"garden_\"}\n" + "]";

        doubleSJson = "[\n" + "\t{\"catName\" : \"" + sampleM + "\", \"catCount\" : \"14\", \"catPath\" : \"mountain\", \"catOri\" : \"land\", \"fPath\" : \"mountainf_\"},\n" + "\t{\"catName\" : \"" + sampleCa + "\",\"catCount\" : \"14\", \"catPath\" : \"cake\", \"catOri\" : \"land\", \"fPath\" : \"cakef_\"},\n" + "\t{\"catName\" : \"" + sampleBi + "\",\"catCount\" : \"14\", \"catPath\" : \"bike\", \"catOri\" : \"land\", \"fPath\" : \"bikef_\"},\n" + "\t{\"catName\" : \"" + sampleCu + "\",\"catCount\" : \"14\", \"catPath\" : \"coffee\", \"catOri\" : \"land\", \"fPath\" : \"coffeef_\"},\n" + "\t{\"catName\" : \"" + sampleV + "\", \"catCount\" : \"14\", \"catPath\" : \"village\", \"catOri\" : \"land\", \"fPath\" : \"villagef_\"},\n" + "\t{\"catName\" : \"" + sampleBe + "\",\"catCount\" : \"14\", \"catPath\" : \"beach\", \"catOri\" : \"land\", \"fPath\" : \"beachf_\"},\n" + "\t{\"catName\" : \"" + sampleH + "\", \"catCount\" : \"14\", \"catPath\" : \"hoarding\", \"catOri\" : \"land\", \"fPath\" : \"hoarding_\"},\n" + "\t{\"catName\" : \"" + sampleWa + "\", \"catCount\" : \"14\", \"catPath\" : \"waterfall\", \"catOri\" : \"land\", \"fPath\" : \"waterfall_\"},\n" + "\t{\"catName\" : \"" + sampleWi + "\", \"catCount\" : \"14\", \"catPath\" : \"wild\", \"catOri\" : \"land\", \"fPath\" : \"wild_\"},\n" + "\t{\"catName\" : \"" + sampleR + "\",  \"catCount\" : \"14\", \"catPath\" : \"romantic\", \"catOri\" : \"land\", \"fPath\" : \"love_\"},\n" + "\t{\"catName\" : \"" + sampleG + "\",  \"catCount\" : \"14\", \"catPath\" : \"garden\", \"catOri\" : \"land\", \"fPath\" : \"garden_\"}\n" + "]";
    }

    class ViewPagerAdapterCat extends FragmentPagerAdapter {
        private final List<Fragment> mFragmentList = new ArrayList<>();
        private final List<String> mFragmentTitleList = new ArrayList<>();

        public ViewPagerAdapterCat(FragmentManager manager) {
            super(manager);
        }

        @Override
        public Fragment getItem(int position) {
            NonAiFrag nonAiFrag = new NonAiFrag();

            Bundle b = new Bundle();
            b.putInt("POSITION", position);
            b.putString("fromFeat", fromFeatureMain);
            nonAiFrag.setArguments(b);
            return mFragmentList.get(position);
        }

        @Override
        public int getCount() {
            return mFragmentList.size();
        }

        public void addFragment(Fragment fragment, String title) {
            mFragmentList.add(fragment);
            mFragmentTitleList.add(title);
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return mFragmentTitleList.get(position);
        }
    }

}


