package com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap;

import static android.content.Context.MODE_PRIVATE;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.nameOfcategories;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Iterator;

public class FaceSwapFragment extends Fragment {

    ViewPager viewPager;
    TabLayout tabLayout;
    // public static Context businessContext;
    String fromF = "";
    String moveTabTo = "";
    // int[] imageResId;
    int selectedOption = 0;
    TabLayout.Tab chosenTab;
    ArrayList<String> categoryNamesArrylist = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_blendfrag_face, container, false);

        //  businessContext = view.getContext();
        tabLayout = (TabLayout) view.findViewById(R.id.tab_layout);
        Bundle bundleParams = this.getArguments();
        if (bundleParams != null) {
            fromF = bundleParams.getString("fromFeat");
            moveTabTo = bundleParams.getString("MoveTo");
        }
        categoryNamesArrylist.clear();
        if (CommonMethods.getInstance() != null) {
            if (CommonMethods.getInstance().getCommonFaceSwapJson() != null) {
                if (!CommonMethods.getInstance().getCommonFaceSwapJson().equals("")) {
                    String jsonString = CommonMethods.getInstance().getCommonFaceSwapJson();
                    Log.d("FaceSwap", "onCreateView: " + "     jsonString" + jsonString);
                    categoryNamesArrylist.addAll(loadLocalisedCatNameString(getContext(), jsonString));
                } else {
                    Log.d("FaceSwap", "onCreateView: " + "no Data  01");
                }
            } else {
                Log.d("FaceSwap", "onCreateView: " + "no Data  02");
            }
        }


        if (nameOfcategories != null) {
            if (nameOfcategories.size() > 0) {
                for (int c = 0; c < nameOfcategories.size(); c++) {

                    TabLayout.Tab firstTab = tabLayout.newTab();

                    if (categoryNamesArrylist != null) {
                        if (categoryNamesArrylist.size() > 0) {
                            firstTab.setText(categoryNamesArrylist.get(c));
                        } else {
                            firstTab.setText(nameOfcategories.get(c));
                        }
                    } else {
                        firstTab.setText(nameOfcategories.get(c));
                    }

                    tabLayout.addTab(firstTab);
                    if (moveTabTo.equals(nameOfcategories.get(c))) {
                        chosenTab = firstTab;
                        selectedOption = c;
                    }
                }
            } else {
                Log.d("FaceSwap", "onCreateView: " + "no Data  03");
            }
        } else {
            Log.d("FaceSwap", "onCreateView: " + "no Data  04");
        }


        tabLayout.setTabGravity(TabLayout.GRAVITY_FILL);
        tabLayout.setTabRippleColor(null);
        if (chosenTab != null) {
            tabLayout.selectTab(chosenTab);
        }
        int betweenSpace = 20;

        ViewGroup slidingTabStrip = (ViewGroup) tabLayout.getChildAt(0);

        for (int i = 0; i < slidingTabStrip.getChildCount() - 1; i++) {
            View v = slidingTabStrip.getChildAt(i);
            ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
            params.rightMargin = betweenSpace;
        }
        int edgePadding = 25; // in px, convert if you want dp
        slidingTabStrip.setPadding(edgePadding, 0, edgePadding, 0);
        slidingTabStrip.setClipToPadding(false);

        viewPager = (ViewPager) view.findViewById(R.id.pager);
        final FaceSwapAdapter adapter = new FaceSwapAdapter(getChildFragmentManager(), tabLayout.getTabCount(), fromF);
        viewPager.setAdapter(adapter);
        viewPager.setOffscreenPageLimit(0);

        Bundle bundle = this.getArguments();
        if (bundle != null) {
            int i = bundle.getInt("open", 0);
            viewPager.setCurrentItem(i);
        }
        viewPager.setCurrentItem(selectedOption);
        viewPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int i, float v, int i1) {
                System.out.println(i);
            }

            @Override
            public void onPageSelected(int i) {
                System.out.println(i);
            }

            @Override
            public void onPageScrollStateChanged(int i) {
                System.out.println(i);
            }
        });

        viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
        tabLayout.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });

//        setCustomFont();
        return view;

    }

    public ArrayList<String> loadLocalisedCatNameString(Context context, String json) {
        String storedLanguage = "";
        String jsonData = "";
        jsonData = json;
        ArrayList<String> localisedList = new ArrayList<>();
        ArrayList<String> localisedListFinal = new ArrayList<>();
        SharedPreferences sharedPreferences = context.getSharedPreferences("PHOTOFR", MODE_PRIVATE);
        storedLanguage = sharedPreferences.getString("Lang", "en");
//        if (CommonMethods.getInstance() != null && CommonMethods.getInstance().getJsonString() != null) {
//            jsonData = CommonMethods.getInstance().getJsonString();
        if (jsonData != null && jsonData.length() > 0 && !jsonData.isEmpty()) {


            try {
                JSONObject jsonDataObj = new JSONObject(jsonData);

                Iterator<String> categoryKeys = jsonDataObj.keys();
                while (categoryKeys.hasNext()) {
                    String categoryKey = categoryKeys.next();
                    JSONObject category = jsonDataObj.getJSONObject(categoryKey);

                    Iterator<String> categoryDataKeys = category.keys();
                    while (categoryDataKeys.hasNext()) {
                        String dataKey = categoryDataKeys.next();

                        if (category.get(dataKey) instanceof JSONObject) {
                            JSONObject dataObject = category.getJSONObject(dataKey);
                            Iterator<String> catNameKeys = dataObject.keys();
                            while (catNameKeys.hasNext()) {
                                String catNameKey = catNameKeys.next();
                                String categoryName = dataObject.getString(catNameKey);

                                localisedList.add(categoryName);
                                System.out.println(categoryName);
                                System.out.println(localisedList);

                                if (category.has(dataKey)) {
                                    JSONObject catNameLocalised = category.getJSONObject(dataKey);

                                    if (catNameKey.equals(storedLanguage)) {
                                        String categoryNameL =
                                                catNameLocalised.getString(storedLanguage);
                                        localisedListFinal.add(categoryNameL);
                                        System.out.println(categoryNameL);
                                        System.out.println(categoryNameL);
                                    }
                                }
                            }
                        }
                    }
                }
                System.out.println("Aapthi Tech " + localisedListFinal);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
//        }
        return localisedListFinal;
    }
}
