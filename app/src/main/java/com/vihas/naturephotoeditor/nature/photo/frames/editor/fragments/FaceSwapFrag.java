package com.vihas.naturephotoeditor.nature.photo.frames.editor.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.FaceSwapFragment;

public class FaceSwapFrag extends Fragment {

    View view;
    public FaceSwapFrag() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
          view = inflater.inflate(R.layout.fragment_face_swap, container, false);
        Bundle args = new Bundle();
        Bundle bundle = this.getArguments();
        args.putString("fromFeat", getActivity().getIntent().getStringExtra("FROM_FEATURE"));
        if (getActivity().getIntent().hasExtra("MoveTo")) {
            args.putString("MoveTo", getActivity().getIntent().getStringExtra("MoveTo"));
        } else {
            args.putString("MoveTo", "");
        }
        FaceSwapFragment faceSwapFragment= new FaceSwapFragment();
        loadFragment(faceSwapFragment);
        return view;
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.face_swap_list_Frags, fragment);
        transaction.commit();
    }
}