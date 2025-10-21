package com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments.BlendFragment;

public class FaceSwapAdapter extends FragmentStatePagerAdapter {

    private int mNumOfTabs;
    String fromFea;

    public FaceSwapAdapter(FragmentManager fm, int NoofTabs, String fromF){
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
        FaceSpFragment be = new FaceSpFragment();
        Bundle b = new Bundle();
        b.putInt("POSITION",position);
        b.putString("fromFeat", fromFea);
        be.setArguments(b);
        return be;
    }
}
