package com.vihas.naturephotoeditor.nature.photo.frames.editor.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Xfermode;
import android.graphics.drawable.BitmapDrawable;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.EditScreen;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.DoubleFrameActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.SingleFrameActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.SinglePortFrameActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.cartoon.myTouch.MultiTouchListener2;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.ImageUtils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PhotoLayout  extends RelativeLayout implements ItemImageView.OnImageClickListener {

    public float mOutputScaleRatio = 1.0f;

    /* access modifiers changed from: private */
    private Bitmap mTemplateImage;
    /* access modifiers changed from: private */
    public int mViewHeight;
    /* access modifiers changed from: private */
    public int mViewWidth;
    private int mImageHeight;
    private int mImageWidth;
    private List<ItemImageView> mItemImageViews;
    private Bitmap mBackgroundImage;
    private float mInternalScaleRatio = 1.0f;
    public ProgressBar mProgressBar;
    private double x;
    private double y;

    private double Dx;
    private double Dy;
    private boolean isDouble;

    static Context context;


    public PhotoLayout(Context context, Bitmap bitmap,double xValue,double yValue,boolean isDouble) {
        super(context);
        this.context=context;
        this.x=xValue;
        this.y=yValue;
        this.isDouble=isDouble;
        init( bitmap);
    }

    public PhotoLayout(Context context, Bitmap bitmap,double xValue,double yValue,double dxValue,double dyValue,boolean isDouble) {
        super(context);
        this.context=context;
        this.x=xValue;
        this.y=yValue;
        this.isDouble=isDouble;
        this.Dx=dxValue;
        this.Dy=dyValue;

        init( bitmap);
    }

    private void init( Bitmap bitmap) {
        this.mTemplateImage = bitmap;
        this.mImageWidth = bitmap.getWidth();
        this.mImageHeight = this.mTemplateImage.getHeight();
       /* this.mImageWidth = w;
        this.mImageHeight = h;*/
        this.mItemImageViews = new ArrayList();
        setLayerType(View.LAYER_TYPE_HARDWARE, (Paint) null);
        //createQuickAction();
    }

    public void setBackgroundImage(Bitmap bitmap) {
        this.mBackgroundImage = bitmap;
    }

    public void build(int i, int i2, float f) {
        if (i >= 1 && i2 >= 1) {
            this.mViewWidth = i;
            this.mViewHeight = i2;
            this.mOutputScaleRatio = f;
            this.mItemImageViews.clear();
            this.mInternalScaleRatio = 1.0f / calculateScaleRatio(this.mImageWidth, this.mImageHeight, i, i2);

           /* Log.d("checkkinter1", String.valueOf(this.mImageWidth));
            Log.d("checkkinter2", String.valueOf(this.mImageHeight));
            Log.d("checkkinter3", String.valueOf(i));
            Log.d("checkkinter4", String.valueOf(i2));
            Log.d("checkkinter5", String.valueOf(calculateScaleRatio(this.mImageWidth, this.mImageHeight, i, i2)));
            Log.d("checkkinter6", String.valueOf(mInternalScaleRatio));*/

           // addPhotoItemView( this.mInternalScaleRatio, this.mOutputScaleRatio);
            if (isDouble){
                this.mItemImageViews.add(addPhotoItemView( this.mInternalScaleRatio, this.mOutputScaleRatio,x,y,1));
                this.mItemImageViews.add(addPhotoItemView( this.mInternalScaleRatio, this.mOutputScaleRatio,Dx,Dy,2));
            }
            else {
                this.mItemImageViews.add(addPhotoItemView( this.mInternalScaleRatio, this.mOutputScaleRatio,x,y,1));
            }

            ImageView imageView = new ImageView(getContext());
            if (Build.VERSION.SDK_INT >= 16) {
                imageView.setBackground(new BitmapDrawable(getResources(), this.mTemplateImage));
            } else {
                imageView.setBackgroundDrawable(new BitmapDrawable(getResources(), this.mTemplateImage));
            }
            addView(imageView, new RelativeLayout.LayoutParams(-1, -1));

            /*this.mBackgroundImageView.setOnImageClickListener(new TransitionImageView.OnImageClickListener() {
                public void onLongClickImage(TransitionImageView transitionImageView) {
                }

                public void onDoubleClickImage(TransitionImageView transitionImageView) {
                    if ((transitionImageView.getImage() == null || transitionImageView.getImage().isRecycled()) && PhotoLayout.this.mQuickActionClickListener != null) {
                        PhotoLayout.this.mQuickActionClickListener.onChangeBackgroundActionClick(transitionImageView);
                        return;
                    }
                    PhotoLayout.this.mBackgroundQuickAction.show(transitionImageView, (int) (((double) transitionImageView.getWidth()) / 2.0d), (int) (((double) transitionImageView.getHeight()) / 2.0d));
                    PhotoLayout.this.mBackgroundQuickAction.setAnimStyle(4);
                }
            });*/

        }
    }

    public static float calculateScaleRatio(int i, int i2, int i3, int i4) {
        return Math.max(((float) i) / ((float) i3), ((float) i2) / ((float) i4));


    }

    private ItemImageView addPhotoItemView( float f, float f2,double x, double y,int imageType) {

        //ALog.d(TAG, "addPhotoItemView, item.x=" + photoItem.x + ", item.y=" + photoItem.y + ", scale=" + f);

        ItemImageView itemImageView = new ItemImageView(getContext(),imageType);
        itemImageView.setOnImageClickListener(this);
        Bitmap itemBitmap=itemImageView.getMaskImage();
        if (itemBitmap!=null){
            float width = ((float) itemBitmap.getWidth()) * f;
            float height = ((float) itemBitmap.getHeight()) * f;
            itemImageView.init(width, height, f2);
            // itemImageView.setOnImageClickListener(this);
            Log.d("marginvalue_in_device", String.valueOf( f));
            // Log.d("heightttt", String.valueOf( itemImageView.getImage().getHeight()));
            // Log.d("heighttt", String.valueOf((int) (f * photoItem.y)));


            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
            layoutParams.leftMargin = (int) (x * f);
            layoutParams.topMargin = (int) (f *  y);
            itemImageView.setOriginalLayoutParams(layoutParams);
            addView(itemImageView, layoutParams);
        }


        /*if (isDouble){
            ItemImageView itemImageViews = new ItemImageView(getContext(),2);
            float widths = ((float) itemImageViews.getMaskImage().getWidth()) * f;
            float heights = ((float) itemImageViews.getMaskImage().getHeight()) * f;
            itemImageViews.init(widths, heights, f2);
            itemImageViews.setOnImageClickListener(this);
            // itemImageView.setOnImageClickListener(this);
            Log.d("widthhhhh", String.valueOf( f));
            // Log.d("heightttt", String.valueOf( itemImageView.getImage().getHeight()));
            // Log.d("heighttt", String.valueOf((int) (f * photoItem.y)));


            RelativeLayout.LayoutParams layoutParamsS = new RelativeLayout.LayoutParams((int) widths, (int) heights);
            layoutParamsS.leftMargin = (int) (Dx * f);
            layoutParamsS.topMargin = (int) (f *  Dy);
            itemImageViews.setOriginalLayoutParams(layoutParamsS);
            addView(itemImageViews, layoutParamsS);

        }*/


       /* ImageView imageView = new ImageView(context);


        // Set the image resource (replace with your actual image resource)
        imageView.setImageResource(R.drawable.single_trending_1);

        RelativeLayout.LayoutParams imageParams = new RelativeLayout.LayoutParams((int) width, (int) height);
       // imageParams.leftMargin = (int) (photoItem.x * f);
        //imageParams.topMargin = (int) (f * photoItem.y);


        // Add the ImageView to the RelativeLayout
        addView(imageView, imageParams);

        MultiTouchListener2 multiTouchListener2m = new MultiTouchListener2(imageView, context);
        imageView.setOnTouchListener(multiTouchListener2m);*/

        return itemImageView;

    }


    @Override
    public void onDoubleClickImage(ItemImageView itemImageView) {
        if (context!=null){
            if (context instanceof SingleFrameActivity) {
                ((SingleFrameActivity)context).openCamGaldialog(1);
            }
            else if (context instanceof DoubleFrameActivity){
                int photoType=itemImageView.getImageType();
                if (photoType!=-1){
                    ((DoubleFrameActivity)context).openCamGaldialog(photoType)  ;
                }

            }
            else if (context instanceof SinglePortFrameActivity) {
                ((SinglePortFrameActivity)context).openCamGaldialog(1);
            }
        }



    }

    @Override
    public void onLongClickImage(ItemImageView itemImageView) {

    }

    public Bitmap createImage() {
        Iterator<ItemImageView> it;
        float f = this.mOutputScaleRatio;
        Bitmap createBitmap = Bitmap.createBitmap((int) (((float) this.mViewWidth) * f), (int) (f * ((float) this.mViewHeight)), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
       /* if (this.mBackgroundImageView.getImage() != null && !this.mBackgroundImageView.getImage().isRecycled()) {
            canvas.drawBitmap(this.mBackgroundImageView.getImage(), this.mBackgroundImageView.getScaleMatrix(), paint);
        }*/
        canvas.saveLayer(0.0f, 0.0f, (float) createBitmap.getWidth(), (float) createBitmap.getHeight(), paint, Canvas.ALL_SAVE_FLAG);
        Iterator<ItemImageView> it2 = this.mItemImageViews.iterator();
        while (it2.hasNext()) {
            ItemImageView next = it2.next();
            if (next.getImage() == null || next.getImage().isRecycled()) {
                it = it2;
            } else {
                if (next.getMaskImage()!=null && next.getImage()!=null ){
                    int left = (int) (((float) next.getLeft()) * this.mOutputScaleRatio);
                    int top = (int) (((float) next.getTop()) * this.mOutputScaleRatio);
                    int width = (int) (((float) next.getWidth()) * this.mOutputScaleRatio);
                    int height = (int) (((float) next.getHeight()) * this.mOutputScaleRatio);
                    float f2 = (float) left;
                    float f3 = (float) top;
                    it = it2;
                    float f4 = f3;
                    canvas.saveLayer(f2, f3, (float) (left + width), (float) (top + height), paint, Canvas.ALL_SAVE_FLAG);
                    canvas.save();
                    canvas.translate(f2, f4);
                    canvas.clipRect(0, 0, width, height);
                    canvas.drawBitmap(next.getImage(), next.getScaleMatrix(), paint);
                    canvas.restore();
                    canvas.save();
                    canvas.translate(f2, f4);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                    canvas.drawBitmap(next.getMaskImage(), next.getScaleMaskMatrix(), paint);
                    paint.setXfermode((Xfermode) null);
                    canvas.restore();
                    canvas.restore();
                    it2 = it;
                }

            }

        }
        Bitmap bitmap = this.mTemplateImage;
        if (bitmap != null) {
            float f5 = this.mOutputScaleRatio;
            canvas.drawBitmap(bitmap, ImageUtils.createMatrixToDrawImageInCenterView(((float) this.mViewWidth) * f5, f5 * ((float) this.mViewHeight), (float) bitmap.getWidth(), (float) this.mTemplateImage.getHeight()), paint);
        }
        canvas.restore();
        return createBitmap;
    }
}
