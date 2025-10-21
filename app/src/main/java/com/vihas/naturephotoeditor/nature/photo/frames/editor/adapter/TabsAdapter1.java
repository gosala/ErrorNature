package com.vihas.naturephotoeditor.nature.photo.frames.editor.adapter;


import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments.AlbumListFragment;

public class TabsAdapter1 extends FragmentStatePagerAdapter {

    private int mNumOfTabs;

    public TabsAdapter1(FragmentManager fm, int NoofTabs) {
        super(fm);
        this.mNumOfTabs = NoofTabs;
    }

    @Override
    public int getCount() {
        return mNumOfTabs;
    }

    @Override
    public Fragment getItem(int position) {
//        switch (position) {
//            case 0:
//                return new AlbumListFragment();
//
//            case 1:
//                return new BeachFragment();
//
//            default:
//                return null;
//        }
            AlbumListFragment be = new AlbumListFragment();
            Bundle b = new Bundle();
            b.putInt("POSITION", position);

            be.setArguments(b);

            return be;
        }
    }