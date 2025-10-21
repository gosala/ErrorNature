package com.vihas.naturephotoeditor.nature.photo.frames.editor.image;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.google.android.material.tabs.TabLayout;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;

public class CustomTabLayout extends TabLayout {

    public CustomTabLayout(Context context) {
        super(context);
    }

    public CustomTabLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public CustomTabLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @NonNull
    @Override
    public Tab newTab() {
        Tab tab = super.newTab();
        tab.setCustomView(R.layout.customtab);
        if(getTabTextColors() != null){
            //apply our color treatment to tabs when we create them.
            setTabTextColor(tab, getTabTextColors());
        }
        return tab;
    }

    @Override
    public void setTabTextColors(ColorStateList textColor) {
        super.setTabTextColors(textColor);

        //Custom views don't get the color treatment set it here whenever setTabTextColors gets called
        for(int tabIter = 0; tabIter < this.getTabCount(); tabIter++){
            setTabTextColor(getTabAt(tabIter), textColor);
        }
    }

    private void setTabTextColor(Tab tab, ColorStateList textColor){
        TextView textView = (TextView) tab.getCustomView().findViewById(android.R.id.text1);
        if(textView != null){
            textView.setTextColor(textColor);
        }
    }
}
