package com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.Home.fromFeatureMain;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.facebook.shimmer.ShimmerFrameLayout;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.MyAlbumAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.MyUniversalAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;


public class AlbumListFragment extends Fragment {
    static ArrayList<Object> occasionFramesList = new ArrayList<>();
    MyUniversalAdapter framesListAdapter;
    RecyclerView frames_recycle;
    RelativeLayout no_creations;
    MyAlbumAdapter occasionListAdapter;
    ArrayList<Object> framesList1 = new ArrayList<>();
    private String fromFeature;
    private String from = "";
    private ShimmerFrameLayout mShimmerViewContainer;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_album_list, container, false);
        frames_recycle = view.findViewById(R.id.beachBGlayout);
        mShimmerViewContainer = view.findViewById(R.id.shimmer_view_container);
        no_creations = view.findViewById(R.id.no_creations_new);

        if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                if (getContext()!=null) {
                    NativeAdManager.getInstance().preloadNativeAd((Activity) getContext(), "save", getContext().getResources().getString(R.string.save_img_n));
                }
            }
        }

        int position = 0;
        Bundle bundle = this.getArguments();
        if (bundle != null) {
            position = bundle.getInt("POSITION", 0);

        }
        prepareList(position);

        return view;
    }


    private void prepareList(int position) {
        if (position == 0) {
            getAllCreations("");
            from = "Album";

        } else if (position == 1) {
            getAllCreations("occasion");
            from = "Occasion";

        } else {
            getAllCreations("cartoon");
            from = "Cartoon";

        }

        if (framesList1.size() > 0) {
            no_creations.setVisibility(View.GONE);
            displayCreations();
        } else {
            no_creations.setVisibility(View.VISIBLE);
            frames_recycle.setVisibility(View.GONE);
            mShimmerViewContainer.setVisibility(View.GONE);
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            int screenHeight = displayMetrics.heightPixels;  // height in pixels
            LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) no_creations.getLayoutParams();
            params.height =(int) (screenHeight*0.75); // set in pixels, or use dp conversion below
            no_creations.setLayoutParams(params);
        }
    }


    private void getAllCreations(String from) {
        String path = "";
        String pathCon = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) ?
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath()
                : Environment.getExternalStorageDirectory().toString();

//        path = Environment.getExternalStorageDirectory().toString() + "/" + getString(R.string.app_name);
        if (from.equals("occasion")) {
            path = pathCon + "/" + getString(R.string.app_name) + " occasion";
        } else if (from.equals("cartoon")) {
            path = pathCon + "/" + "Nature_Cartoon" + "/Cartoon";
        } else {
            path = pathCon + "/" + getString(R.string.app_name);
        }
        Log.d("Files", "Path: " + path);
        File directory = new File(path);

        if (directory.exists()) {
            File[] files = directory.listFiles();
            if (files != null) {
                if (files.length > 0) {
                    Arrays.sort(files, new Comparator() {
                        public int compare(Object o1, Object o2) {
                            if (((File) o1).lastModified() > ((File) o2).lastModified()) {
                                return -1;
                            } else if (((File) o1).lastModified() < ((File) o2).lastModified()) {
                                return +1;
                            } else {
                                return 0;
                            }
                        }
                    });
                    for (File file : files) {
                        Log.d("Files", "FileName:" + file.getName());
                        framesList1.add(path + "/" + file.getName());
                    }
                    System.out.println(files.length);
                } else {
                    //Toast.makeText(getActivity(), "No albums found.", Toast.LENGTH_SHORT).show();
                }
            } else {
                // Toast.makeText(getActivity(), "No albums found.", Toast.LENGTH_SHORT).show();
            }
        }
//        Collections.reverse(framesList1);


    }

    private void displayCreations() {
        fromFeatureMain = "";
        frames_recycle.setHasFixedSize(true);
        LinearLayoutManager linearVertical = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);


        occasionListAdapter = new MyAlbumAdapter(getContext(), from, framesList1);

        if (from.equals("Album")) {
            frames_recycle.setLayoutManager(new GridLayoutManager(getActivity(), 1));
        } else if (from.equals("Occasion")) {
            frames_recycle.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        } else if (from.equals("Cartoon")) {
            frames_recycle.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        }


//            frames_recycle.setLayoutManager(linearVertical);
        frames_recycle.setItemAnimator(new DefaultItemAnimator());
        frames_recycle.setAdapter(occasionListAdapter);
        frames_recycle.setVisibility(View.VISIBLE);
        mShimmerViewContainer.setVisibility(View.GONE);


    }

}