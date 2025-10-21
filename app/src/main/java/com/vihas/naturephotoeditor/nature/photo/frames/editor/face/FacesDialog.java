package com.vihas.naturephotoeditor.nature.photo.frames.editor.face;

import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;

import com.google.mlkit.vision.face.Face;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;

import java.util.List;

public class FacesDialog extends Dialog {

    private final Context context;
    private final List<Face> faces;
    private final Bitmap originalBitmap;
    private int bitmapSelectedPosition;
    ImageView closeFilterDialog;

    public FacesDialog(@NonNull Context context, List<Face> faces, Bitmap originalBitmap) {
        super(context);
        this.context = context;
        this.faces = faces;
        this.originalBitmap = originalBitmap;

        if (faces == null || originalBitmap == null) {
            throw new IllegalArgumentException("Faces and Bitmap cannot be null");
        }

        init();

    }

    private void init() {
        if (context instanceof Activity && !((Activity) context).isFinishing()) {
            setContentView(R.layout.dialog_faces);

            Window window = getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
                window.setLayout(ActionBar.LayoutParams.MATCH_PARENT, ActionBar.LayoutParams.MATCH_PARENT);
                window.setWindowAnimations(R.style.RatingDialogAnimation);
            }
            closeFilterDialog = findViewById(R.id.closeFilterDialog);
            // Initialize views with null safety checks
            CardView face1CardV = findViewById(R.id.face1_1);
            LinearLayout face2LinearL = findViewById(R.id.face2LinearL);
            LinearLayout face3LinearLay = findViewById(R.id.face3LinearLay);
            ImageView face1 = findViewById(R.id.face1);
            ImageView face2_1 = findViewById(R.id.face2_1);
            ImageView face2_2 = findViewById(R.id.face2_2);
            ImageView face3_1 = findViewById(R.id.face3_1);
            ImageView face3_2 = findViewById(R.id.face3_2);
            ImageView face3_3 = findViewById(R.id.face3_3);
            ImageView face3_4 = findViewById(R.id.face3_4);

            ImageView face3_1_rel_layout = findViewById(R.id.face3_border_1);
            ImageView face3_1_img_tick = findViewById(R.id.face3_1_img_tick);

            ImageView face3_2_rel_layout = findViewById(R.id.face3_border_3_2);
            ImageView face3_2_img_tick = findViewById(R.id.face3_2_img_tick);

            ImageView face3_3_rel_layout = findViewById(R.id.face3_border_3);
            ImageView face3_3_img_tick = findViewById(R.id.face3_3_img_tick);

            ImageView face3_4_rel_layout = findViewById(R.id.face3_border_4);
            ImageView face3_4_img_tick = findViewById(R.id.face3_4_img_tick);

            ImageView face2_1_rel_layout = findViewById(R.id.face2_border_1);
            ImageView face2_2_rel_layout = findViewById(R.id.face2_border_2);
            ImageView face2_1_img_tick = findViewById(R.id.face2_1_img_tick);
            ImageView face2_2_img_tick = findViewById(R.id.face2_2_img_tick);

            TextView done = findViewById(R.id.unlimitedAccessText);
            TextView tryAnotherImage = findViewById(R.id.tryAnotherImage);

            // Check if all views are not null to avoid null pointer crashes
            if (face1CardV == null || face2LinearL == null || face3LinearLay == null || face1 == null || face2_1 == null || face2_2 == null || face3_1 == null || face3_2 == null || face3_3 == null || face3_4 == null || done == null || tryAnotherImage == null) {
                Log.e("FacesDialog", "One or more views are null!");
                return;
            }
            closeFilterDialog.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (context instanceof Activity && !((Activity) context).isFinishing()) {
                        dismiss();
                    }
                }
            });
            int faceCount = faces.size();
            int maxFacesToShow = Math.min(faceCount, 4);

            switch (maxFacesToShow) {

                case 1:

                    face2LinearL.setVisibility(View.GONE);
                    face3LinearLay.setVisibility(View.GONE);
                    face1CardV.setVisibility(View.VISIBLE);
                    face1.setImageBitmap(getFaceAndAddPadding(originalBitmap, 0));
                    break;

                case 2:

                    setBitmapSelectedPosition(0);
                    face1CardV.setVisibility(View.GONE);
                    face3LinearLay.setVisibility(View.GONE);
                    face2LinearL.setVisibility(View.VISIBLE);
                    face2_1.setImageBitmap(getFaceAndAddPadding(originalBitmap, 0));
                    face2_2.setImageBitmap(getFaceAndAddPadding(originalBitmap, 1));

                    // Set up listeners safely
                    setFaceClickListeners(face2_1, face2_1_rel_layout, face2_1_img_tick, face2_2_rel_layout, face2_2_img_tick, 0);
                    setFaceClickListeners(face2_2, face2_2_rel_layout, face2_2_img_tick, face2_1_rel_layout, face2_1_img_tick, 1);

                    break;
                case 3:

                    setBitmapSelectedPosition(0);
                    face3LinearLay.setVisibility(View.VISIBLE);
                    face2LinearL.setVisibility(View.GONE);
                    face1CardV.setVisibility(View.GONE);

                    face3_1.setImageBitmap(getFaceAndAddPadding(originalBitmap, 0));
                    face3_2.setImageBitmap(getFaceAndAddPadding(originalBitmap, 1));
                    face3_3.setImageBitmap(getFaceAndAddPadding(originalBitmap, 2));

                    // Setup face click listeners for face3 group
                    setFaceClickListeners(face3_1, face3_1_rel_layout, face3_1_img_tick, face3_2_rel_layout, face3_2_img_tick, face3_3_rel_layout, face3_3_img_tick, 0);
                    setFaceClickListeners(face3_2, face3_2_rel_layout, face3_2_img_tick, face3_1_rel_layout, face3_1_img_tick, face3_3_rel_layout, face3_3_img_tick, 1);
                    setFaceClickListeners(face3_3, face3_3_rel_layout, face3_3_img_tick, face3_2_rel_layout, face3_2_img_tick, face3_1_rel_layout, face3_1_img_tick, 2);

                    break;
                case 4:

                    setBitmapSelectedPosition(0);
                    face2LinearL.setVisibility(View.GONE);
                    face1CardV.setVisibility(View.GONE);
                    face3LinearLay.setVisibility(View.VISIBLE);
                    face3_1.setImageBitmap(getFaceAndAddPadding(originalBitmap, 0));
                    face3_2.setImageBitmap(getFaceAndAddPadding(originalBitmap, 1));
                    face3_3.setImageBitmap(getFaceAndAddPadding(originalBitmap, 2));
                    face3_4.setImageBitmap(getFaceAndAddPadding(originalBitmap, 3));

                    // Setup face click listeners for face4 group
                    setFaceClickListeners(face3_1, face3_1_rel_layout, face3_1_img_tick, face3_2_rel_layout, face3_2_img_tick, face3_3_rel_layout, face3_3_img_tick, face3_4_rel_layout, face3_4_img_tick, 0);
                    setFaceClickListeners(face3_2, face3_2_rel_layout, face3_2_img_tick, face3_1_rel_layout, face3_1_img_tick, face3_3_rel_layout, face3_3_img_tick, face3_4_rel_layout, face3_4_img_tick, 1);
                    setFaceClickListeners(face3_3, face3_3_rel_layout, face3_3_img_tick, face3_2_rel_layout, face3_2_img_tick, face3_1_rel_layout, face3_1_img_tick, face3_4_rel_layout, face3_4_img_tick, 2);
                    setFaceClickListeners(face3_4, face3_4_rel_layout, face3_4_img_tick, face3_3_rel_layout, face3_3_img_tick, face3_2_rel_layout, face3_2_img_tick, face3_1_rel_layout, face3_1_img_tick, 3);


                    break;
            }


            tryAnotherImage.setOnClickListener(v -> {
                if (context instanceof Activity && !((Activity) context).isFinishing()) {
                    dismiss();
                }

            });


            done.setOnClickListener(v -> {
                if (!faces.isEmpty() && getBitmapSelectedPosition() < faces.size() && originalBitmap != null) {
                    Log.d("BitmapSaver", "save clicked: " + getBitmapSelectedPosition());



                    // we have to start activity here

                }
                if (context instanceof Activity && !((Activity) context).isFinishing()) {
                    dismiss();
                }
                /*((Activity) context).finish();
                ((Activity) context).overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);*/
            });
        }
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    private void setFaceClickListeners(ImageView face, ImageView faceRelLayout, ImageView faceImgTick, ImageView otherFaceRelLayout, ImageView otherFaceImgTick, int position) {
        face.setOnClickListener(v -> {
            setBitmapSelectedPosition(position);
            faceRelLayout.setBackground(context.getResources().getDrawable(R.drawable.theme_right));
            faceImgTick.setVisibility(View.VISIBLE);
            otherFaceRelLayout.setBackground(null);
            otherFaceImgTick.setVisibility(View.GONE);
        });
    }


    @SuppressLint("UseCompatLoadingForDrawables")
    private void setFaceClickListeners(ImageView face, ImageView faceRelLayout, ImageView faceImgTick,
                                       ImageView otherFaceRelLayout, ImageView otherFaceImgTick,
                                       ImageView otherFaceRelLayout1, ImageView otherFaceImgTick1,
                                       ImageView otherFaceRelLayout2, ImageView otherFaceImgTick2,

                                       int position) {
        face.setOnClickListener(v -> {
            setBitmapSelectedPosition(position);
            faceRelLayout.setBackground(context.getResources().getDrawable(R.drawable.theme_right));
            faceImgTick.setVisibility(View.VISIBLE);
            otherFaceRelLayout.setBackground(null);
            otherFaceRelLayout1.setBackground(null);
            otherFaceRelLayout2.setBackground(null);
            otherFaceImgTick.setVisibility(View.GONE);
            otherFaceImgTick1.setVisibility(View.GONE);
            otherFaceImgTick2.setVisibility(View.GONE);
        });
    }


    @SuppressLint("UseCompatLoadingForDrawables")
    private void setFaceClickListeners(ImageView face, ImageView faceRelLayout, ImageView faceImgTick,
                                       ImageView otherFaceRelLayout, ImageView otherFaceImgTick,
                                       ImageView otherFaceRelLayout1, ImageView otherFaceImgTick1,

                                       int position) {
        face.setOnClickListener(v -> {
            setBitmapSelectedPosition(position);
            faceRelLayout.setBackground(context.getResources().getDrawable(R.drawable.theme_right));
            faceImgTick.setVisibility(View.VISIBLE);
            otherFaceRelLayout.setBackground(null);
            otherFaceRelLayout1.setBackground(null);
            otherFaceImgTick.setVisibility(View.GONE);
            otherFaceImgTick1.setVisibility(View.GONE);

        });
    }





    private Bitmap getFaceAndAddPadding(Bitmap bitmap, int position) {
        if (bitmap == null || bitmap.isRecycled() || position < 0 || position >= faces.size()) {
            Log.e("FacesDialog", "Invalid bitmap or position");
            return null;
        }

        Face face = faces.get(position);
        Rect boundingBox = face.getBoundingBox();
        if (boundingBox == null) {
            Log.e("FacesDialog", "BoundingBox is null");
            return null;
        }

        int left = Math.max(boundingBox.left - 30, 0);
        int top = Math.max(boundingBox.top - 50, 0);
        int right = Math.min(boundingBox.right + 30, bitmap.getWidth());
        int bottom = Math.min(boundingBox.bottom + 40, bitmap.getHeight());

        // Ensure the bitmap is safe to use
        Bitmap safeBitmap = bitmap.copy(bitmap.getConfig(), true);

        try {
            return Bitmap.createBitmap(safeBitmap, left, top, right - left, bottom - top);
        } catch (IllegalArgumentException e) {
            // Log the error and report to Firebase Crashlytics
            Log.e("FacesDialog", "Error creating bitmap: " + e.getMessage());
            return null;    // Rethrow to allow the app to crash
        }
    }


    private int getBitmapSelectedPosition() {
        return bitmapSelectedPosition;
    }

    private void setBitmapSelectedPosition(int bitmapSelectedPosition) {
        this.bitmapSelectedPosition = bitmapSelectedPosition;
    }
}




