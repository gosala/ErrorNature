package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.FramesLoadActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments.BlendFrag;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.widget.BlendBean;
import org.json.JSONArray;
import org.json.JSONObject;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.Home.fromFeatureMain;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.BlendList;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BlendFrames extends BaseActivity {

    FrameLayout frame_container;
    TextView new_frame;
    ImageView frame_back;
    String blendSJson = "";
    String singleSJson = "";
    String doubleSJson = "";
    private final ExecutorService executor = Executors.newSingleThreadExecutor();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_blend_frames);

        frame_container = findViewById(R.id.frame_container);
        new_frame = findViewById(R.id.new_frame);
        frame_back = findViewById(R.id.frame_back);

        executor.execute(() -> {
            initializeStrings();
            addBlendList(blendSJson);
        });

        if (getIntent().hasExtra("FROM_FEATURE")) {
            fromFeatureMain = getIntent().getStringExtra("FROM_FEATURE");
            if ("BLEND".equals(fromFeatureMain)) {
                new_frame.setText(R.string.blend_photo_frame);
            }
        }
        if (new_frame != null) {
            new_frame.setSelected(true);
        }

        // Log screen view
        FirebaseAnalytics.getInstance(BlendFrames.this).logEvent("screen_view_blend_frames", null);

        // Load fragment with arguments
        BlendFrag blendFrag = new BlendFrag();
        Bundle args = new Bundle();
        args.putString("fromFeat", getIntent().getStringExtra("FROM_FEATURE"));
        args.putString("MoveTo", getIntent().hasExtra("MoveTo") ? getIntent().getStringExtra("MoveTo") : "");
        blendFrag.setArguments(args);
        loadFragment(blendFrag);

        frame_back.setOnClickListener(view -> {
            AnalyticsHelper.trackClick("frame_back", getScreenName());
            onBackPressed();
        });
    }

    private void initializeStrings() {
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

        blendSJson = "[\n" +
                "\t{\"catName\" : \"" + sampleT + "\", \"catCount\" : \"20\", \"catPath\" : \"trending\", \"catOri\" : \"land\", \"fPath\" : \"aapthi_blend_\"},\n" +
                "\t{\"catName\" : \"" + sampleM + "\", \"catCount\" : \"14\", \"catPath\" : \"mountain\", \"catOri\" : \"land\", \"fPath\" : \"mountainf_\"},\n" +
                "\t{\"catName\" : \"" + sampleCa + "\", \"catCount\" : \"14\", \"catPath\" : \"cake\", \"catOri\" : \"land\", \"fPath\" : \"cakef_\"},\n" +
                "\t{\"catName\" : \"" + sampleBi + "\", \"catCount\" : \"14\", \"catPath\" : \"bike\", \"catOri\" : \"land\", \"fPath\" : \"bikef_\"},\n" +
                "\t{\"catName\" : \"" + sampleCu + "\", \"catCount\" : \"14\", \"catPath\" : \"coffee\", \"catOri\" : \"portrait\", \"fPath\" : \"coffeef_\"},\n" +
                "\t{\"catName\" : \"" + sampleV + "\", \"catCount\" : \"14\", \"catPath\" : \"village\", \"catOri\" : \"land\", \"fPath\" : \"villagef_\"},\n" +
                "\t{\"catName\" : \"" + sampleBe + "\", \"catCount\" : \"14\", \"catPath\" : \"beach\", \"catOri\" : \"land\", \"fPath\" : \"beachf_\"},\n" +
                "\t{\"catName\" : \"" + sampleH + "\", \"catCount\" : \"14\", \"catPath\" : \"hoarding\", \"catOri\" : \"land\", \"fPath\" : \"hoarding_\"},\n" +
                "\t{\"catName\" : \"" + sampleWa + "\", \"catCount\" : \"14\", \"catPath\" : \"waterfall\", \"catOri\" : \"land\", \"fPath\" : \"waterfall_\"},\n" +
                "\t{\"catName\" : \"" + sampleWi + "\", \"catCount\" : \"14\", \"catPath\" : \"wild\", \"catOri\" : \"land\", \"fPath\" : \"wild_\"},\n" +
                "\t{\"catName\" : \"" + sampleR + "\", \"catCount\" : \"14\", \"catPath\" : \"romantic\", \"catOri\" : \"land\", \"fPath\" : \"love_\"},\n" +
                "\t{\"catName\" : \"" + sampleG + "\", \"catCount\" : \"14\", \"catPath\" : \"garden\", \"catOri\" : \"land\", \"fPath\" : \"garden_\"}\n" +
                "]";
        String dynCount = "60";
        if (CloudDatabase.getFirebase().getTrendingSingleCount() != null) {
            if (!CloudDatabase.getFirebase().getTrendingSingleCount().equals("")) {
                dynCount = CloudDatabase.getFirebase().getTrendingSingleCount();
            }
        }
        singleSJson = "[\n" +
                "\t{\"catName\" : \"" + sampleT + "\", \"catCount\" : \""+dynCount+"\", \"catPath\" : \"trending\", \"catOri\" : \"land\", \"fPath\" : \"aapthi_frame\"},\n" +
                "\t{\"catName\" : \"" + sampleM + "\", \"catCount\" : \"14\", \"catPath\" : \"mountain\", \"catOri\" : \"land\", \"fPath\" : \"mountainf_\"},\n" +
                "\t{\"catName\" : \"" + sampleCa + "\",\"catCount\" : \"14\", \"catPath\" : \"cake\", \"catOri\" : \"land\", \"fPath\" : \"cakef_\"},\n" +
                "\t{\"catName\" : \"" + sampleBi + "\",\"catCount\" : \"14\", \"catPath\" : \"bike\", \"catOri\" : \"land\", \"fPath\" : \"bikef_\"},\n" +
                "\t{\"catName\" : \"" + sampleCu + "\",\"catCount\" : \"14\", \"catPath\" : \"coffee\", \"catOri\" : \"portrait\", \"fPath\" : \"coffeef_\"},\n" +
                "\t{\"catName\" : \"" + sampleV + "\", \"catCount\" : \"14\", \"catPath\" : \"village\", \"catOri\" : \"land\", \"fPath\" : \"villagef_\"},\n" +
                "\t{\"catName\" : \"" + sampleBe + "\",\"catCount\" : \"14\", \"catPath\" : \"beach\", \"catOri\" : \"land\", \"fPath\" : \"beachf_\"},\n" +
                "\t{\"catName\" : \"" + sampleH + "\", \"catCount\" : \"14\", \"catPath\" : \"hoarding\", \"catOri\" : \"land\", \"fPath\" : \"hoarding_\"},\n" +
                "\t{\"catName\" : \"" + sampleWa + "\", \"catCount\" : \"14\", \"catPath\" : \"waterfall\", \"catOri\" : \"land\", \"fPath\" : \"waterfall_\"},\n" +
                "\t{\"catName\" : \"" + sampleWi + "\", \"catCount\" : \"14\", \"catPath\" : \"wild\", \"catOri\" : \"land\", \"fPath\" : \"wild_\"},\n" +
                "\t{\"catName\" : \"" + sampleR + "\",  \"catCount\" : \"14\", \"catPath\" : \"romantic\", \"catOri\" : \"portrait\", \"fPath\" : \"love_\"},\n" +
                "\t{\"catName\" : \"" + sampleG + "\",  \"catCount\" : \"14\", \"catPath\" : \"garden\", \"catOri\" : \"land\", \"fPath\" : \"garden_\"}\n" +
                "]";

        doubleSJson = "[\n" +
                "\t{\"catName\" : \"" + sampleM + "\", \"catCount\" : \"14\", \"catPath\" : \"mountain\", \"catOri\" : \"land\", \"fPath\" : \"mountainf_\"},\n" +
                "\t{\"catName\" : \"" + sampleCa + "\",\"catCount\" : \"14\", \"catPath\" : \"cake\", \"catOri\" : \"land\", \"fPath\" : \"cakef_\"},\n" +
                "\t{\"catName\" : \"" + sampleBi + "\",\"catCount\" : \"14\", \"catPath\" : \"bike\", \"catOri\" : \"land\", \"fPath\" : \"bikef_\"},\n" +
                "\t{\"catName\" : \"" + sampleCu + "\",\"catCount\" : \"14\", \"catPath\" : \"coffee\", \"catOri\" : \"land\", \"fPath\" : \"coffeef_\"},\n" +
                "\t{\"catName\" : \"" + sampleV + "\", \"catCount\" : \"14\", \"catPath\" : \"village\", \"catOri\" : \"land\", \"fPath\" : \"villagef_\"},\n" +
                "\t{\"catName\" : \"" + sampleBe + "\",\"catCount\" : \"14\", \"catPath\" : \"beach\", \"catOri\" : \"land\", \"fPath\" : \"beachf_\"},\n" +
                "\t{\"catName\" : \"" + sampleH + "\", \"catCount\" : \"14\", \"catPath\" : \"hoarding\", \"catOri\" : \"land\", \"fPath\" : \"hoarding_\"},\n" +
                "\t{\"catName\" : \"" + sampleWa + "\", \"catCount\" : \"14\", \"catPath\" : \"waterfall\", \"catOri\" : \"land\", \"fPath\" : \"waterfall_\"},\n" +
                "\t{\"catName\" : \"" + sampleWi + "\", \"catCount\" : \"14\", \"catPath\" : \"wild\", \"catOri\" : \"land\", \"fPath\" : \"wild_\"},\n" +
                "\t{\"catName\" : \"" + sampleR + "\",  \"catCount\" : \"14\", \"catPath\" : \"romantic\", \"catOri\" : \"land\", \"fPath\" : \"love_\"},\n" +
                "\t{\"catName\" : \"" + sampleG + "\",  \"catCount\" : \"14\", \"catPath\" : \"garden\", \"catOri\" : \"land\", \"fPath\" : \"garden_\"}\n" +
                "]";
    }

    private void addBlendList(String frameJson) {
        BlendList.clear();
        try {
            JSONArray blendDynamic = new JSONArray(frameJson);
            if (blendDynamic != null) {
                if (blendDynamic.length() > 0) {
                    for (int cn = 0; cn < blendDynamic.length(); cn++) {
                        JSONObject obj = new JSONObject(blendDynamic.getString(cn));
                        BlendList.add(new BlendBean(obj.getString("catName"),
                                obj.getString("catPath"), obj.getString("catCount"),
                                obj.getString("catOri"), obj.getString("fPath")));
                    }
                }
            }
        } catch (Throwable t) {

        }
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.frame_container, fragment);
        transaction.commit();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();

        FirebaseAnalytics.getInstance(BlendFrames.this).logEvent("navigation_back_blend_frames", null);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        finish();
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