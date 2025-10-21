package com.vihas.naturephotoeditor.nature.photo.frames.editor.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.SharedImageSelection;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.CropperActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.PhotoData;

import java.util.List;
import java.util.Objects;

public class GalleryRecentAdapter extends RecyclerView.Adapter<GalleryRecentAdapter.GalleryImageViewHolder> {

    public Context mContext;

    private List<String> imageUris;
    private PhotoData photoData;
    private Activity mActivity;
    private int faceChoice;
    private int selectedPosition = -1; // Track selected index

    public GalleryRecentAdapter() {
    }

    public GalleryRecentAdapter(Activity activity, Context mContext, List<String> imageUris, int faceChoice) {
        this.mActivity = activity;
        this.imageUris = imageUris;
        this.mContext = mContext;
        this.faceChoice = faceChoice;
        photoData = new PhotoData(mContext);
    }

    @NonNull
    @Override
    public GalleryImageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.gallery_item_container_recent, parent, false);
        return new GalleryImageViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull GalleryImageViewHolder holder, int position) {
        if (position < 0 || position >= imageUris.size()) {
            Log.e("GalleryAdapter", "Invalid position: " + position);
            return;
        }

        holder.optionNameGallery.setText("");

        String imageUriString = imageUris.get(position);
        if (imageUriString != null) {
            Uri imageUri = Uri.parse(imageUriString);

            Glide.with(holder.imageView.getContext())
                    .load(imageUri)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .into(holder.imageView);


            // Show or hide chosenOne tick
            // Show tick if selected
            Uri selectedUri = SharedImageSelection.getSelectedImageUri();
            boolean isDemo = SharedImageSelection.isDemoImageSelected();
            Uri currentUri = Uri.parse(imageUris.get(position));

//            holder.chosenOne.setVisibility(
//                    !isDemo && selectedUri != null && Objects.equals(selectedUri.getPath(), currentUri.getPath())
//                            ? View.VISIBLE : View.GONE
//            );
            holder.chosenOne.setVisibility(
                    !isDemo && selectedUri != null && selectedUri.toString().equals(currentUri.toString())
                            ? View.VISIBLE : View.GONE
            );


            holder.imageView.setOnClickListener(v -> {
                Uri currentUriC = Uri.parse(imageUris.get(position));
                SharedImageSelection.setSelectedImageUri(currentUriC, false);
            });

            /*holder.imageView.setOnClickListener(view -> {
                Intent intent = new Intent(mContext, CropperActivity.class);
                CommonMethods.getInstance().setGalleryUri(imageUri);
                intent.putExtra("DATA", imageUri.toString());
                intent.putExtra("faceChoice", faceChoice);
                intent.putExtra("PERSON", "GAL");
                intent.putExtra("fromScreen", "findAge");
                mContext.startActivity(intent);
                if (mContext instanceof Activity) {
                    ((Activity) mContext).finish();
                    ((Activity) mContext).overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                }
            });*/

        } else {
            Log.e("GalleryAdapter", "Invalid imageUriString at position: " + position);
        }
    }
    public String getSelectedImageUri() {
        if (selectedPosition >= 0 && selectedPosition < imageUris.size()) {
            return imageUris.get(selectedPosition);
        }
        return null;
    }


    private void finishActvity() {
        if (mActivity != null) {
            mActivity.finish();
            mActivity.overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        }
    }


    @Override
    public int getItemCount() {
        return imageUris.size();

    }


    public static class GalleryImageViewHolder extends RecyclerView.ViewHolder {

        ImageView imageView, chosenOne;
        RelativeLayout galleryRelativeLayout;
        ProgressBar progress_bar;
        TextView optionNameGallery;

        public GalleryImageViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = itemView.findViewById(R.id.imageView);
            chosenOne = itemView.findViewById(R.id.chosenOne);
            progress_bar = itemView.findViewById(R.id.progress_bar);
            optionNameGallery = itemView.findViewById(R.id.optionNameGallery);
            galleryRelativeLayout = itemView.findViewById(R.id.galleryRelativeLayout);


        }
    }


}
