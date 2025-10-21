package com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.BeachList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.BikeList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.BlendList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.GardenList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.MountainList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.VillageList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.WaterfallList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.godList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.nameOfcategories;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.Single_All_FramesActivity.FRAME_ID;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.NewFrameAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.NewFrameBean;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.widget.BlendBean;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class FaceSpFragment extends Fragment {
    private  String fromFeature, fromParam;
    NewFaceSwapAdapter newFaceSwapAdapter;
    RecyclerView frames_recycle;
    int position;
    ArrayList<Object> framesList = new ArrayList<>();
    ArrayList<NewFrameBean> frameItems = new ArrayList<>();
    static ArrayList<Object> BlendFrag = new ArrayList<>();


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_blends_face, container, false);
        frames_recycle = view.findViewById(R.id.blendLayout);

        Bundle bundle = this.getArguments();
        if (bundle != null) {
            position = bundle.getInt("POSITION", 0);
            fromParam = bundle.getString("fromFeat");
            if (CommonMethods.getInstance()!=null){
                if (CommonMethods.getInstance().getCommonFaceSwapJson()!=null) {
                    if (!CommonMethods.getInstance().getCommonFaceSwapJson().equals("")) {
                        String jsonString = CommonMethods.getInstance().getCommonFaceSwapJson();


                        if(nameOfcategories != null) {
                            if (nameOfcategories.size() > 0) {
                                if (position<nameOfcategories.size()){

                                    prepareList(getFrameUrlPaths(jsonString,nameOfcategories.get(position)));

                                }
                            }
                        }


                    }
                }
            }



        }
        return view;
    }




    private void prepareList(ArrayList<String> frames) {
        if (frames!=null){
            if (frames.size()>0){

                newFaceSwapAdapter = new NewFaceSwapAdapter(getActivity(), frames);
                StaggeredGridLayoutManager gridLayoutManager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
                frames_recycle.setLayoutManager(gridLayoutManager);
                frames_recycle.setItemAnimator(new DefaultItemAnimator());
                frames_recycle.setAdapter(newFaceSwapAdapter);
                frames_recycle.setVisibility(View.VISIBLE);

            }
        }



    }


    @Override
    public void onPause() {
        super.onPause();

    }


    @Override
    public void onDestroy() {

        super.onDestroy();
    }

    public ArrayList<String> getFrameUrlPaths(String jsonData, String category) {
        ArrayList<String> casualUrls = new ArrayList<>();
        if (jsonData != null && jsonData.length() > 0 && !jsonData.isEmpty()) {
            try {
                // Parse the JSON data
                JSONObject jsonDataObject = new JSONObject(jsonData);

                // Check if "Casual" category exists in the JSON
                if (jsonDataObject.has(category)) {
                    JSONObject casualData = jsonDataObject.getJSONObject(category);
                    String urlsKey = casualData.keys().next();
                    // Add corresponding URLs to the list
                    JSONArray urlsArray = casualData.getJSONArray(urlsKey);
                    for (int i = 0; i < urlsArray.length(); i++) {
                        casualUrls.add(urlsArray.getString(i));
                    }

                    // Print or use the list as needed
                    System.out.println("https: " + "DON");
                } else {
                    System.out.println("https: " + "DON1");
                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return casualUrls;
    }
}
