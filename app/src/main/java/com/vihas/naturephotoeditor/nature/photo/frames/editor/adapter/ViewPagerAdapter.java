package com.vihas.naturephotoeditor.nature.photo.frames.editor.adapter;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.BlendFrames;

public class ViewPagerAdapter  extends PagerAdapter {

    private Context context;
    private LayoutInflater layoutInflater;
    private Integer [] images = {R.drawable.single_frame,R.drawable.double_frame,R.drawable.blend_frame};

    public ViewPagerAdapter(Context context) {
        this.context = context;
    }

    @Override
    public int getCount() {
        return images.length;
    }

    @Override
    public boolean isViewFromObject(View view, Object object) {
        return view == object;
    }

    @Override
    public Object instantiateItem(ViewGroup container, final int position) {

        layoutInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View view = layoutInflater.inflate(R.layout.custom_layout, null);
        ImageView imageView = (ImageView) view.findViewById(R.id.image_view_cat);
        imageView.setImageResource(images[position]);

        imageView.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                //this will log the page number that was click
               if (position==0){


                   Bundle bundle = new Bundle();
                   bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "single_frames");
                   if (mFirebaseAnalytics != null)
                       mFirebaseAnalytics.logEvent("Nature_Frames", bundle);

                   Intent i = new Intent(context, BlendFrames.class);
                   i.putExtra("FROM_FEATURE", "SINGLE");
                   i.putExtra("FRAME_ID", 1);
                   context.startActivity(i);
                  // context.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);

               }
               else if (position==1){

                   Bundle bundle = new Bundle();
                   bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "double_frames");
                   bundle.putString("Activity", "home");
                   if (mFirebaseAnalytics != null)
                       mFirebaseAnalytics.logEvent("Nature_Frames", bundle);

//                startActivity(new Intent(Home.this, FramesListActivity.class)
//                        .putExtra("FROM_FEATURE", "DOUBLE")
//                        .putExtra("FRAME_ID", 4));

                   context.startActivity(new Intent(context, BlendFrames.class)
                           .putExtra("FROM_FEATURE", "DOUBLE")
                           .putExtra("FRAME_ID", 3));

               }
               else if (position==2){

                   Bundle bundle = new Bundle();
                   bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "blend_frame");
                   if (mFirebaseAnalytics != null)
                       mFirebaseAnalytics.logEvent("Nature_Frames", bundle);
                  context.startActivity(new Intent(context, BlendFrames.class)
                           .putExtra("FROM_FEATURE", "BLEND")
                           .putExtra("FRAME_ID", 2));

               }
            }
        });


        ViewPager vp = (ViewPager) container;
        vp.addView(view, 0);
        return view;

    }

    @Override
    public void destroyItem(ViewGroup container, int position, Object object) {

        ViewPager vp = (ViewPager) container;
        View view = (View) object;
        vp.removeView(view);

    }
}
