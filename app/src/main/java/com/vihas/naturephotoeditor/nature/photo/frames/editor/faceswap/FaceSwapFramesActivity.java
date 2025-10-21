package com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.AppHelper.getAdSize;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.BeachList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.BikeList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.BlendList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.GardenList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.MountainList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.VillageList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.WaterfallList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.godList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.nameOfcategories;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.widget.BlendBean;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;

public class FaceSwapFramesActivity extends BaseActivity {

    FrameLayout frame_container;
    TextView new_frame;
    ImageView frame_back;
    String faceswapSJson = "";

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
        //getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
        setContentView(R.layout.activity_face_swap_frames);
//        hideSystemUI();
        nameOfcategories.clear();

        frame_container = findViewById(R.id.frame_container);
        frame_back = findViewById(R.id.frame_back);
        frame_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        Executors.newSingleThreadExecutor().execute(()->{
            initializeStrings();
        });

       // addBlendList(faceswapSJson);
        if (nameOfcategories!=null){
            if (nameOfcategories.size()>0){
                FaceSwapFragment faceSwapFragment= new FaceSwapFragment();
                Bundle args = new Bundle();
                args.putString("fromFeat", getIntent().getStringExtra("FROM_FEATURE"));
                if(getIntent().hasExtra("MoveTo")){
                    args.putString("MoveTo", getIntent().getStringExtra("MoveTo"));
                }else{
                    args.putString("MoveTo", "");
                }
                faceSwapFragment.setArguments(args);
                loadFragment(faceSwapFragment);
            }
        }

    }

    private void initializeStrings() {
        if (CommonMethods.getInstance()!=null){
            if (CommonMethods.getInstance().getCommonFaceSwapJson()!=null){
                if (!CommonMethods.getInstance().getCommonFaceSwapJson().equals("")){
                    String  jsonString  = CommonMethods.getInstance().getCommonFaceSwapJson();

                    ArrayList<String> categoryNames = getCatList(jsonString);
                    if (categoryNames!=null){
                        nameOfcategories.addAll(categoryNames);
                    }

                }
            }
        }
    }

    private ArrayList<String> getImageUrlsByCategory(String jsonString, String categoryName) {
        ArrayList<String> imageUrls = new ArrayList<>();
        JsonElement jsonElement = JsonParser.parseString(jsonString);
        JsonObject jsonObject = jsonElement.getAsJsonObject();

        if (jsonObject.has(categoryName)) {
            JsonArray categoryArray = jsonObject.getAsJsonArray(categoryName);
            for (JsonElement element : categoryArray) {
                imageUrls.add(element.getAsString());
            }
        }

        return imageUrls;
    }

    public ArrayList<String> getCatList(String jsonString) {
        if (jsonString!=null){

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

    private ArrayList<String> getCategoryNames(String jsonString) {
        ArrayList<String> categoryNames = new ArrayList<>();
        JsonElement jsonElement = JsonParser.parseString(jsonString);
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        Set<String> keys = jsonObject.keySet();

        Iterator<String> iterator = keys.iterator();
        while (iterator.hasNext()) {
            categoryNames.add(iterator.next());
        }

        return categoryNames;
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.frame_container, fragment);
        transaction.commit();
    }

    @Override
    public void onBackPressed() {
       // super.onBackPressed();
        Intent intent = new Intent(FaceSwapFramesActivity.this, Home.class);
        intent.putExtra("fromSave", "true");
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        finish();


       // overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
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