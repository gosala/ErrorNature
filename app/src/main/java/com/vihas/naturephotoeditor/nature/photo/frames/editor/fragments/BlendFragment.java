package com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.BlendList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.Single_All_FramesActivity.FRAME_ID;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.NewFrameAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.NewFrameBean;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.widget.BlendBean;

import java.util.ArrayList;


public class BlendFragment extends Fragment {
    static ArrayList<Object> BlendFrag = new ArrayList<>();
    NewFrameAdapter framesListAdapter;
    RecyclerView frames_recycle;
    int position;
    ArrayList<Object> framesList = new ArrayList<>();
    ArrayList<NewFrameBean> frameItems = new ArrayList<>();
    private String fromFeature, fromParam;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_blends, container, false);
        frames_recycle = view.findViewById(R.id.blendLayout);

        /*if (CloudDatabase.getFirebase()!=null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(getContext(), "selectimage", CloudDatabase.getFirebase().getAdNative());
            }
        }*/

        Bundle bundle = this.getArguments();
        if (bundle != null) {
            position = bundle.getInt("POSITION", 0);
            fromParam = bundle.getString("fromFeat");
            fromParam = getActivity().getIntent().getStringExtra("FROM_FEATURE");
            if (fromParam != null) {
                Log.d("fromFeat", "onCreate: " + "fromParam" + fromParam);
                if (BlendList.size()>position){
                    if (fromParam.equals("SINGLE")) {
                        BlendBean blendL = (BlendBean) BlendList.get(position);
                        addDresses(blendL, fromParam.toLowerCase());
                    } else if (fromParam.equals("BLEND")) {
                        BlendBean blendL = (BlendBean) BlendList.get(position);
                        addDresses(blendL, fromParam.toLowerCase());
                    } else if (fromParam.equals("DOUBLE")) {
                        BlendBean blendL = (BlendBean) BlendList.get(position);
                        addDresses(blendL, fromParam.toLowerCase());
                    } else {
                        Log.d("fromFeat", "onCreate: " + "is null 0202");
                    }
                }

            }

        } else {
            Log.d("FaceSwap", "BlendBean: " + "no Data  BlendBean   BlendBean 0XXX02");
        }
        return view;
    }

    private void addDresses(BlendBean categoryBean, String mainP) {
        if (CloudDatabase.getFirebase().getMainFramePath() != null) {
            if (!CloudDatabase.getFirebase().getMainFramePath().equals("")) {
                fromFeature = fromParam.toLowerCase();
                int c = Integer.parseInt(categoryBean.getCatCount());
                frameItems.clear();
                for (int i = c; i >= 1; i--) {
                    String mPath = CloudDatabase.getFirebase().getMainFramePath() + mainP + "/" + categoryBean.getCatPath() + "/" + categoryBean.getfPath() + i + ".png";
                    String sPath = CloudDatabase.getFirebase().getThumbFramePath() + mainP + "/" + categoryBean.getCatPath() + "/" + categoryBean.getfPath() + i + ".jpg";
                    frameItems.add(new NewFrameBean(fromParam, categoryBean.getCatPath(), sPath, mPath, categoryBean.getCatOrie()));
                    // Log.d("mainPathhh",mPath);
                    // Log.d("subPathhhh",sPath);
                }

                prepareList(categoryBean);
            } else {
                Log.d("FaceSwap", "BlendBean: " + "no Data  BlendBean   BlendBean 0XXX0000    25");
            }
        } else {
            Log.d("FaceSwap", "BlendBean: " + "no Data  BlendBean   BlendBean  0101010101 ");
        }


    }


    private void prepareList(BlendBean categoryBean) {

        LinearLayoutManager linearVertical = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);

        framesListAdapter = new NewFrameAdapter(getActivity(), fromFeature, frameItems);

        if (FRAME_ID == 6) {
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

        } else {
            if (categoryBean.getCatOrie().equals("portrait")) {
                frames_recycle.setLayoutManager(new GridLayoutManager(getActivity(), 2));
            } else {
                frames_recycle.setLayoutManager(new GridLayoutManager(getActivity(), 1));
            }
//                frames_recycle.setLayoutManager(linearVertical);
//              frames_recycle.setLayoutManager(new GridLayoutManager(this, 2));
            frames_recycle.setItemAnimator(new DefaultItemAnimator());
            frames_recycle.setAdapter(framesListAdapter);
            frames_recycle.setVisibility(View.VISIBLE);

        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (framesListAdapter != null) {
            framesListAdapter.dismissDialog();
        }
    }


    @Override
    public void onDestroy() {
        if (framesListAdapter != null) {
            framesListAdapter.dismissDialog();
        }
        super.onDestroy();
    }
}