package com.vihas.naturephotoeditor.nature.photo.frames.editor.adapter;


import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.Home.fromFeatureMain;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.categoryList;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.CategoryBean;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments.BeachFragment;

public class TabsAdapter extends FragmentStatePagerAdapter {

    private int mNumOfTabs;

    public TabsAdapter(FragmentManager fm, int NoofTabs){
        super(fm);
        this.mNumOfTabs = NoofTabs;
    }
    @Override
    public int getCount() {
        return mNumOfTabs;
    }
    @Override
    public Fragment getItem(int position){
//        switch (position){
//            case 0:
//                BeachFragment be = new BeachFragment();
//                Bundle b = new Bundle();
//                b.putInt("POSITION",1);
//                be.setArguments(b);
////                be.prepareList(0);
//                return be;
//
//            case 1:
//                return new BeachFragment();
//            case 2:
//                return new BeachFragment();
//            case 4:
//                return new BeachFragment();
//            case 5:
//                return new BeachFragment();
//            default:
//                return null;
//        }
        BeachFragment be = new BeachFragment();
        Bundle b = new Bundle();
        b.putInt("POSITION",position);

        be.setArguments(b);
//
//        if(position == 0){
//            fromFeatureMain = "SFRAME";
//        }else {
//            fromFeatureMain = "OCCASION";
////            CategoryBean categoryBean = (CategoryBean) categoryList.get(position);
////            CloudDatabase.getFirebase().setOccasionName(categoryBean.getName());
//        }
        return be;
    }
}