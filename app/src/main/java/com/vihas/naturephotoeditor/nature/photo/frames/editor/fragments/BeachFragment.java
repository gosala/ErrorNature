package com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CategoryBean;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.MyUniversalAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.Single_All_FramesActivity;

import java.util.ArrayList;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.categoryList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.Single_All_FramesActivity.FRAME_ID;


public class BeachFragment extends Fragment {
    private  String fromFeature;
    MyUniversalAdapter framesListAdapter;
    RecyclerView frames_recycle;
    ArrayList<Object> drawableImg = new ArrayList<>();
    String pathUrl, subPathUrl;
//    SaveMultiBGAdapter saveMultiBGAdapter;
    int position;
    ArrayList<Object> framesList = new ArrayList<>();
    static ArrayList<Object> occasionFramesList = new ArrayList<>();


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_beach, container, false);
        frames_recycle = view.findViewById(R.id.beachBGlayout);
         ;
//        pathUrl = RemoteConfigValues.getOurRemote().getImageUrl() + "background/";
//        subPathUrl = "beach_";

        Bundle bundle = this.getArguments();
        if (bundle != null) {
            position = bundle.getInt("POSITION", 0);

        }
        CategoryBean categoryBean = (CategoryBean) categoryList.get(position);
        addDresses(categoryBean);

        return view;
    }


    private void addDresses(CategoryBean categoryBean) {

        framesList.clear();
        if(position == 0){
            FRAME_ID = 1;
            fromFeature = "SFRAME";
        }else{
            FRAME_ID = 6;
        }

        if (FRAME_ID == 6) {
            int c = Integer.parseInt(categoryBean.getCount());
            occasionFramesList.clear();
            for (int i = 1; i <= c; i++) {
                occasionFramesList.add(categoryBean.getPath() + categoryBean.getName() + "_" + i + ".png");
            }
//            CloudDatabase.getFirebase().setOccasionName(categoryBean.getName());
            String orientation = categoryBean.getOrientation();
            String b = "";

            if (orientation.equals("portrait")) {
                fromFeature = "OCCASION";
            } else {
                fromFeature = "";
            }

            if (occasionFramesList.size() > 0) {
                framesList.addAll(occasionFramesList);

            }
        }else if (FRAME_ID == 1){
            framesList.addAll(SplashActivity.singleFramesList);
        }
        prepareList();
    }


    private void prepareList() {

            LinearLayoutManager linearVertical = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);

            framesListAdapter = new MyUniversalAdapter(getActivity(),fromFeature, framesList);

            if(FRAME_ID == 6) {
//                frames_recycle.setLayoutManager(linearVertical);
                frames_recycle.setItemAnimator(new DefaultItemAnimator());
                frames_recycle.setAdapter(framesListAdapter);
                frames_recycle.setVisibility(View.VISIBLE);
//                frames_recycle.setLayoutManager(linearVertical);
                if (fromFeature.equals("OCCASION")) {
                    frames_recycle.setLayoutManager(new GridLayoutManager(getActivity(), 2));
                } else {
                    frames_recycle.setLayoutManager(new GridLayoutManager(getActivity(), 1));
                }
                frames_recycle.setItemAnimator(new DefaultItemAnimator());
                frames_recycle.setAdapter(framesListAdapter);
                frames_recycle.setVisibility(View.VISIBLE);
            }else{
                frames_recycle.setLayoutManager(linearVertical);
//              frames_recycle.setLayoutManager(new GridLayoutManager(this, 2));
                frames_recycle.setItemAnimator(new DefaultItemAnimator());
                frames_recycle.setAdapter(framesListAdapter);
                frames_recycle.setVisibility(View.VISIBLE);
            }
    }
}