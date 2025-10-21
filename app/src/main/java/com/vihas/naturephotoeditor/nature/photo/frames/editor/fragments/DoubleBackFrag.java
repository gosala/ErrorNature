package com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CategoryBean;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.adapter.TabsAdapter;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.Home.fromFeatureMain;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.doubleCategoryList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.doubleCategoryList;

public class DoubleBackFrag extends Fragment {


    public static Context businessContext;
    ViewPager viewPager;
    TabLayout tabLayout;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_backfrag, container, false);

        businessContext = view.getContext();
        tabLayout = (TabLayout) view.findViewById(R.id.tab_layout);
        int a = doubleCategoryList.size();
        for (int i = 0; i < a; i++) {
            CategoryBean bean = (CategoryBean) doubleCategoryList.get(i);
            tabLayout.addTab(tabLayout.newTab().setText(bean.getName()));
        }
//        tabLayout.addTab(tabLayout.newTab().setText("Nature Frames"));
//        tabLayout.addTab(tabLayout.newTab().setText(getString(R.string.city)));
//        tabLayout.addTab(tabLayout.newTab().setText(getString(R.string.car)));
//        tabLayout.addTab(tabLayout.newTab().setText(getString(R.string.famous)));
        tabLayout.setTabGravity(TabLayout.GRAVITY_FILL);
        tabLayout.setTabRippleColor(null);

        int betweenSpace = 60;

        ViewGroup slidingTabStrip = (ViewGroup) tabLayout.getChildAt(0);

        for (int i = 0; i < slidingTabStrip.getChildCount() - 1; i++) {
            View v = slidingTabStrip.getChildAt(i);
            ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
            params.rightMargin = betweenSpace;
        }

        viewPager = (ViewPager) view.findViewById(R.id.pager);
        final TabsAdapter adapter = new TabsAdapter(getChildFragmentManager(), tabLayout.getTabCount());
        viewPager.setAdapter(adapter);
        viewPager.setOffscreenPageLimit(0);

        Bundle bundle = this.getArguments();
        if (bundle != null) {
            int i = bundle.getInt("open", 0);
            viewPager.setCurrentItem(i);
        }
        viewPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int i, float v, int i1) {
                System.out.println(i);
                updateData();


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
                System.out.println(tab);

            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                System.out.println(tab);
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                System.out.println(tab);
            }
        });

//        setCustomFont();
        return view;

    }

    private void updateData() {

        int  position = viewPager.getCurrentItem();
        CategoryBean categoryBean = (CategoryBean) doubleCategoryList.get(position);
            CloudDatabase.getFirebase().setOccasionName(categoryBean.getName());

        if(position == 0){
            fromFeatureMain = "SFRAME";
        }else {
            fromFeatureMain = "OCCASION";

        }

    }

    private void setCustomFont() {
        ViewGroup vg = (ViewGroup) tabLayout.getChildAt(0);
        int tabsCount = vg.getChildCount();

        for (int j = 0; j < tabsCount; j++) {
            ViewGroup vgTab = (ViewGroup) vg.getChildAt(j);

            int tabChildsCount = vgTab.getChildCount();

            for (int i = 0; i < tabChildsCount; i++) {
                View tabViewChild = vgTab.getChildAt(i);
                if (tabViewChild instanceof TextView) {
                    //Put your font in assests folder
                    //assign name of the font here (Must be case sensitive)
                    ((TextView) tabViewChild).setTypeface(Typeface.createFromAsset(getActivity().getAssets(), "fonts/Avenir-Medium.ttf"));
                    ((TextView) tabViewChild).setAllCaps(false);
                }
            }
        }
    }
}
