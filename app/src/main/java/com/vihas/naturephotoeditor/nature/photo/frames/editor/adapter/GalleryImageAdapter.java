package com.vihas.naturephotoeditor.nature.photo.frames.editor.adapter;

import android.Manifest;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.face.Face;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.SharedImageSelection;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.InAppGalleryActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.CropperActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.PhotoData;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class GalleryImageAdapter extends RecyclerView.Adapter<GalleryImageAdapter.GalleryImageViewHolder> {

    public static final int REQUEST_CAMERA_PERMISSION = 1001;
    public Context mContext;
    private List<String> imageUris;
    private PhotoData photoData;
    private Activity mActivity;
    private int  faceChoice;

    public GalleryImageAdapter() {
    }

    public GalleryImageAdapter(Activity activity, Context mContext, int faceChoice,
                               List<String> imageUris) {
        this.mActivity = activity;
        this.imageUris = imageUris;
        this.mContext = mContext;
        this.faceChoice = faceChoice;
        photoData = new PhotoData(mContext);

    }

    public int getResourceImage(String imageName) {
        if (imageName != null) {
            return mContext.getResources().getIdentifier(imageName, "drawable", mContext.getPackageName());
        }
        return 0;
    }

    @NonNull
    @Override
    public GalleryImageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.gallery_item_container_recent, parent, false);
        return new GalleryImageViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull GalleryImageViewHolder holder, int position) {
        holder.imageView.setVisibility(View.VISIBLE);

        // Check if the position is valid for the imageUris list
        if (position >= 0 && position < imageUris.size()) {
            if (position == 0 || position == 1) {
                if (position == 0) {
                    holder.chosenOneAn.setVisibility(View.GONE);
                    holder.optionNameGallery.setText(mContext.getString(R.string.camera));
                    holder.progress_bar.setVisibility(View.GONE);
                } else {
                    holder.chosenOneAn.setVisibility(View.GONE);
                    holder.optionNameGallery.setText(mContext.getString(R.string.gallery));
                    holder.progress_bar.setVisibility(View.GONE);
                }

                Glide.with(holder.imageView.getContext()).load(getResourceImage(imageUris.get(position))) // Safely access the list
                        .transition(DrawableTransitionOptions.withCrossFade()) // Apply fade-in effect
                        .into(holder.imageView);
            } else {

                /*holder.optionNameGallery.setText("");

                Glide.with(holder.imageView.getContext()).load(new File(imageUris.get(position))) // Load image from the file path
                        .transition(DrawableTransitionOptions.withCrossFade()) // Apply fade-in effect
                        .into(holder.imageView);*/

                // Load actual image
                holder.optionNameGallery.setText("");
                String path = imageUris.get(position);
                File file = new File(path);
                Uri imageUri = Uri.fromFile(file); // 🔁 Create URI here

                Glide.with(holder.imageView.getContext())
                        .load(file)
                        .transition(DrawableTransitionOptions.withCrossFade())
                        .into(holder.imageView);

                //  Show tick if this image is selected
                Uri selectedUri = SharedImageSelection.getSelectedImageUri();

                boolean isDemo = SharedImageSelection.isDemoImageSelected();

                Uri currentUri = Uri.fromFile(new File(imageUris.get(position)));

                holder.chosenOneAn.setVisibility(
                        !isDemo && selectedUri != null && selectedUri.equals(currentUri) ? View.VISIBLE : View.GONE
                );
            }
        } else {
            // Handle case where position is out of bounds (optional)
            holder.imageView.setVisibility(View.GONE);
            holder.optionNameGallery.setText("");
            holder.progress_bar.setVisibility(View.GONE);
        }
        /*holder.chosenOneAn.setVisibility(
                imageUri.equals(SharedImageSelection.getSelectedImageUri()) ? View.VISIBLE : View.GONE
        );*/

        holder.imageView.setOnClickListener(view -> {
            switch (position) {
                case 0:
                    reqPermissonOpenCamera();
                    break;
                case 1:
                    openGallery();
                    break;
                default:
                    if (position >= 0 && position < imageUris.size()) {
                        /*Uri imageUri = Uri.fromFile(new File(imageUris.get(position))); // Safely access the list
                        if (imageUri != null) {
                            Intent intent = new Intent(mContext, CropperActivity.class);
                            String filePath = Uri.parse(imageUris.get(position)).getPath();
                            Uri fileUri = getFileUri(mContext, filePath);
                            if (fileUri != null) {
                                CommonMethods.getInstance().setGalleryUri(imageUri);
                                intent.putExtra("DATA", imageUri);
                                intent.putExtra("faceChoice", faceChoice);
                                intent.putExtra("PERSON", "GAL");
                                mContext.startActivity(intent);
                                ((Activity) mContext).finish();
                                ((Activity) mContext).overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                            } else {
                                Log.e("GalleryAdapter", "Failed to get URI for file: " + filePath);
                            }
                        } else {
                            Log.d("imageUri", "imageUri is null");
                        }*/

                        Uri imageUri = Uri.fromFile(new File(imageUris.get(position)));
                        SharedImageSelection.setSelectedImageUri(imageUri, false);
                    } else {
                        Log.d("imageUri", "Invalid position: " + position);
                    }
                    break;
            }
        });

    }


    private Uri getFileUri(Context context, String filePath) {
        File file = new File(filePath);

        // Check if the file exists
        if (!file.exists()) {
            Log.e("GalleryAdapter", "File does not exist: " + filePath);
            return null;
        }

        if (filePath.startsWith("/storage/emulated/0/") || filePath.startsWith(context.getExternalFilesDir(null).getAbsolutePath())) {
            // Internal Storage - Use FileProvider
            return FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file);
        } else {
            // SD Card - Use MediaStore URI
            Uri mediaUri = getUriFromMediaStore(context, filePath);
            if (mediaUri != null) {
                return mediaUri;
            } else {
                // If MediaStore fails, fallback to a raw URI (may not work for all apps)
                return Uri.fromFile(file);
            }
        }
    }

    private Uri getUriFromMediaStore(Context context, String filePath) {
        Uri externalUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        String selection = MediaStore.Images.Media.DATA + "=?";
        String[] selectionArgs = new String[]{filePath};

        Cursor cursor = context.getContentResolver().query(externalUri, new String[]{MediaStore.Images.Media._ID}, selection, selectionArgs, null);
        if (cursor != null && cursor.moveToFirst()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow(MediaStore.Images.Media._ID));
            Uri contentUri = Uri.withAppendedPath(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, String.valueOf(id));
            cursor.close();
            return contentUri;
        }
        if (cursor != null) {
            cursor.close();
        }
        return null;
    }



    @Override
    public int getItemCount() {
        return imageUris.size();
    }

    private void reqPermissonOpenCamera() {
        if (ContextCompat.checkSelfPermission(mActivity, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(mActivity, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
        } else {
            openCamera();
        }
    }

    public void openCamera() {
        if (mActivity != null) {
            AnalyticsLogger.logEvent(mActivity, "photo_source_selected_camera", null);
            File photo = null;
            try {
                photo = createImageFiles();
                Uri photoURI = FileProvider.getUriForFile(mActivity, mActivity.getApplicationContext().getPackageName() + ".fileprovider", photo);
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                intent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                photoData.saveUriPath(Uri.fromFile(photo).getPath());
                if (intent.resolveActivity(mActivity.getPackageManager()) != null) {
                    mActivity.startActivityForResult(intent, 11);
                }
            } catch (IOException e) {
                e.printStackTrace();
                //TODO warn the user the photo fail
            }

        } else {
            Log.d("mActivity", "openCamera: null ");
        }
    }

    public void openGallery() {
        if (mActivity != null) {
            AnalyticsLogger.logEvent(mActivity, "photo_source_selected_gallery", null);
            Intent pickIntent = new Intent(Intent.ACTION_PICK);
            pickIntent.setType("image/*");
            if (pickIntent.resolveActivity(mContext.getPackageManager()) != null) {
                try {
                    ((Activity) mContext).startActivityForResult(pickIntent, 101);
                } catch (ActivityNotFoundException e) {
                    Log.e("TAG", "Not Found.");
                }
            }
        } else {
            Log.d("mActivity", "openGallery: null");
        }
    }

    private File createImageFiles() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        return File.createTempFile(imageFileName, ".jpg", storageDir);
    }

    public static class GalleryImageViewHolder extends RecyclerView.ViewHolder {

        ImageView imageView;
        RelativeLayout galleryRelativeLayout;
        ProgressBar progress_bar;
        TextView optionNameGallery;
        ImageView chosenOneAn; // add this to the holder class


        public GalleryImageViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = itemView.findViewById(R.id.imageView);
            progress_bar = itemView.findViewById(R.id.progress_bar);
            chosenOneAn = itemView.findViewById(R.id.chosenOne);
            optionNameGallery = itemView.findViewById(R.id.optionNameGallery);
            galleryRelativeLayout = itemView.findViewById(R.id.galleryRelativeLayout);


        }
    }


}
