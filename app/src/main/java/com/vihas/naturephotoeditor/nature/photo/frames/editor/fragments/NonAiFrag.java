package com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.FaceSwapFragment;

public class NonAiFrag extends Fragment {

    public NonAiFrag() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_non_ai, container, false);
        Bundle args = new Bundle();
        args.putString("fromFeat", getActivity().getIntent().getStringExtra("FROM_FEATURE"));

        if (getActivity().getIntent().hasExtra("MoveTo")) {
            args.putString("MoveTo", getActivity().getIntent().getStringExtra("MoveTo"));
        } else {
            args.putString("MoveTo", "");
            Log.d("fromFeat", "bundleParams: "  +"is MoveTo  Null  "+"101");
        }
        BlendFrag blendFrag = new BlendFrag();
        loadFragment(blendFrag);
        return view;
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.frames_container, fragment);
        transaction.commit();
    }
}
