package com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;
import com.facebook.shimmer.Shimmer;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;

import java.util.ArrayList;

public class NewFaceSwapAdapter extends RecyclerView.Adapter<NewFaceSwapAdapter.ImageViewHolder> {

    private final ArrayList<String> frameItems;
    private final Context mContext;

    public NewFaceSwapAdapter(Context mContext, ArrayList<String> mRecyclerViewItems) {
        this.mContext = mContext;
        this.frameItems = mRecyclerViewItems;


    }


    @NonNull
    @Override
    public NewFaceSwapAdapter.ImageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View itemView = inflater.inflate(R.layout.background_adapter, parent, false);


        return new ImageViewHolder(itemView, viewType);
    }

    @Override
    public void onBindViewHolder(@NonNull NewFaceSwapAdapter.ImageViewHolder holder, int position) {

        final String frame = frameItems.get(position);

        final String img1 = frame;
        final String mainPath = frame;



        if (img1 != null) {

            RequestOptions requestOptions = new RequestOptions().diskCacheStrategy(DiskCacheStrategy.DATA);
            Glide.with(mContext.getApplicationContext())
                    .load(img1)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .apply(requestOptions)
                    .listener(new RequestListener<Drawable>() {
                        @Override
                        public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                            return false;
                        }

                        @Override
                        public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                            holder.shimmerLayout.stopShimmer();
                            holder.shimmerLayout.setVisibility(View.GONE);
                            return false;
                        }
                    })
                    .into(holder.imageView);
        }

       /* Glide.with(mContext).load(img1)
                .placeholder(R.drawable.loading_verticle)
                .into(holder.imageView);*/


        holder.imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (img1 != null) {

                    if (CommonMethods.getInstance() != null) {
                        CommonMethods.getInstance().setSelectedImageUrl(img1);
                    }

                    Intent intent = new Intent(mContext, TrythisActivity.class);
                    intent.putExtra("clearSelections",true);
                    intent.putExtra("selected_image_url", img1);
                    intent.putExtra("selected_image_url_Filter", mainPath);
                    mContext.startActivity(intent);

                }


            }
        });

    }

    @Override
    public int getItemCount() {
        return frameItems.size();
    }

    public class ImageViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        ShimmerFrameLayout shimmerLayout;

        public ImageViewHolder(@NonNull View itemView, int viewType) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageView);
            shimmerLayout = itemView.findViewById(R.id.shimmer_layout);
        }
    }
}
