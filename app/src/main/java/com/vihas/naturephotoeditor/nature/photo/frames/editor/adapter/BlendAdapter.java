package com.vihas.naturephotoeditor.nature.photo.frames.editor.adapter;


import android.os.Bundle;
import android.util.Log;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments.BeachFragment;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments.BlendFragment;

public class BlendAdapter extends FragmentStatePagerAdapter {

    private int mNumOfTabs;
    String fromFea;

    public BlendAdapter(FragmentManager fm, int NoofTabs, String fromF){
        super(fm);
        this.mNumOfTabs = NoofTabs;
        this.fromFea = fromF;
    }
    @Override
    public int getCount() {
        return mNumOfTabs;
    }
    @Override
    public Fragment getItem(int position){
        Log.d("fromFeat", "bundleParams: "  +"is bundleParams fromFea"+fromFea);
        BlendFragment be = new BlendFragment();
        Bundle b = new Bundle();
        b.putInt("POSITION",position);
        b.putString("fromFeat", fromFea);
        be.setArguments(b);
        return be;
    }
}