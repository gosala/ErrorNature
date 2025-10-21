package com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CategoryBean;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.adapter.BlendAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.widget.BlendBean;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.BlendList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.categoryList;

public class BlendFrag extends Fragment {


    ViewPager viewPager;
    TabLayout tabLayout;
    public static Context businessContext;
    String fromF = "";
    String moveTabTo = "";
    int[] imageResId;
    int selectedOption=0;
    TabLayout.Tab chosenTab;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_blendfrag, container, false);

        businessContext = view.getContext();
        tabLayout = (TabLayout) view.findViewById(R.id.tab_layout);
        Bundle bundleParams = this.getArguments();
        if (bundleParams != null) {
            fromF = bundleParams.getString("fromFeat");
            moveTabTo = bundleParams.getString("MoveTo");
        }

        /*if(fromF.equals("SINGLE")){
                        imageResId = new int[]{R.drawable.trending_1, R.drawable.mountain_1, R.drawable.cake_1,R.drawable.bike_1,R.drawable.cup_1,R.drawable.village_1,R.drawable.beach_1,R.drawable.hoarding_1,R.drawable.waterfall_1,R.drawable.wild_1,R.drawable.romantic_1,R.drawable.garden_1};

        }else */
        if(fromF.equals("BLEND")){
            imageResId = new int[]{R.drawable.trending_1, R.drawable.mountain_1, R.drawable.cake_1,R.drawable.bike_1,R.drawable.cup_1,R.drawable.village_1,R.drawable.beach_1,R.drawable.hoarding_1,R.drawable.waterfall_1,R.drawable.wild_1,R.drawable.romantic_1,R.drawable.garden_1};
        }/*else if(fromF.equals("DOUBLE")){
            imageResId = new int[]{ R.drawable.mountain_1, R.drawable.cake_1,R.drawable.bike_1,R.drawable.cup_1,R.drawable.village_1,R.drawable.beach_1,R.drawable.hoarding_1,R.drawable.waterfall_1,R.drawable.wild_1,R.drawable.romantic_1,R.drawable.garden_1};

        }*/

        if(BlendList != null) {
            if (BlendList.size() > 0) {
                for(int c = 0; c < BlendList.size(); c++){
                    BlendBean blend = (BlendBean) BlendList.get(c);

                    TabLayout.Tab firstTab = tabLayout.newTab();
                    firstTab.setText(blend.getCatName());
                    tabLayout.addTab(firstTab);
                    if(moveTabTo.equals(blend.getCatName())){
                        chosenTab = firstTab;
                        selectedOption = c;
                    }
                }
            }
        }


        tabLayout.setTabGravity(TabLayout.GRAVITY_FILL);
        tabLayout.setTabRippleColor(null);
        if(chosenTab!=null){
            tabLayout.selectTab(chosenTab);
        }
//        int betweenSpace = 15;
//
//        ViewGroup slidingTabStrip = (ViewGroup) tabLayout.getChildAt(0);
//
//        for (int i=0; i<slidingTabStrip.getChildCount()-1; i++) {
//            View v = slidingTabStrip.getChildAt(i);
//            ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
//            params.rightMargin = betweenSpace;
//        }
        int betweenSpace = 15;

        ViewGroup slidingTabStrip = (ViewGroup) tabLayout.getChildAt(0);

        // Add spacing between tabs
        for (int i = 0; i < slidingTabStrip.getChildCount() - 1; i++) {
            View v = slidingTabStrip.getChildAt(i);
            ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
            params.rightMargin = betweenSpace;
        }

        // Add padding at start & end
        int edgePadding = 25; // in px, convert if you want dp
        slidingTabStrip.setPadding(edgePadding, 0, edgePadding, 0);
        slidingTabStrip.setClipToPadding(false);

        viewPager = (ViewPager) view.findViewById(R.id.pager);
        final BlendAdapter adapter = new BlendAdapter(getChildFragmentManager(), tabLayout.getTabCount(), fromF);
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

        return  view;

    }

}
