package com.vihas.naturephotoeditor.nature.photo.frames.editor.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Xfermode;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;

public class ItemImageView  extends ImageView {
    private static final String TAG = "ItemImageView";
    private boolean mEnableTouch = true;
    private final GestureDetector mGestureDetector;
    private Bitmap mImage;
    private Matrix mImageMatrix;
    private Bitmap mMaskImage;
    private Matrix mMaskMatrix;
    /* access modifiers changed from: private */
    public OnImageClickListener mOnImageClickListener;
    private RelativeLayout.LayoutParams mOriginalLayoutParams;
    private float mOutputScale = 1.0f;
    private Paint mPaint;
    //private PhotoItem mPhotoItem;
    private Matrix mScaleMaskMatrix;
    private Matrix mScaleMatrix;
    private MultiTouchHandler mTouchHandler;
    private float mViewHeight;
    private float mViewWidth;
    Context mContext;
    private int imageType;

    public interface OnImageClickListener {
        void onDoubleClickImage(ItemImageView itemImageView);

        void onLongClickImage(ItemImageView itemImageView);
    }

    public int getImage(String imageName) {

        int drawableResourceId = getResources().getIdentifier(imageName, "drawable", mContext.getPackageName());

        return drawableResourceId;
    }
    public int getImageType(){
        return this.imageType;
    }

    public ItemImageView(Context context,int imageType) {
        super(context);
        mContext=context;
        this.imageType=imageType;
        String filePath;
        if (imageType==1){
             filePath= CommonMethods.getInstance().getFilePaths();
        }
        else {
            filePath= CommonMethods.getInstance().getSecondFilepath();
        }
        if (filePath!=null){
            this.mImage = decodeFileToBitmap(filePath);
        }




        String selectImageBack=CommonMethods.getInstance().getSelectImageBack();
       // Log.d("checkFinalImage",selectImageBack);
        if (selectImageBack != null) {

            Bitmap image2 = BitmapFactory.decodeResource(getResources(), getImage(selectImageBack));

            // Bitmap image2 = ResultContainer.getInstance().getImage(photoItem.maskPath);
            this.mMaskImage = image2;
        }


        /*if (image2 == null || image2.isRecycled()) {
            this.mMaskImage = PhotoUtils.decodePNGImage(context, photoItem.maskPath);
            ResultContainer.getInstance().putImage(photoItem.maskPath, this.mMaskImage);
            //ALog.d(TAG, "create ItemImageView, decode mask image");
        } else {
            //ALog.d(TAG, "create ItemImageView, use decoded mask image");
        }*/


        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setFilterBitmap(true);
        this.mPaint.setAntiAlias(true);
        setScaleType(ImageView.ScaleType.MATRIX);
        setLayerType(View.LAYER_TYPE_HARDWARE, this.mPaint);
        this.mImageMatrix = new Matrix();
        this.mScaleMatrix = new Matrix();
        this.mMaskMatrix = new Matrix();
        this.mScaleMaskMatrix = new Matrix();
        this.mGestureDetector = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() {
            @Override
            public void onLongPress(MotionEvent motionEvent) {
                if (ItemImageView.this.mOnImageClickListener != null) {
                    ItemImageView.this.mOnImageClickListener.onLongClickImage(ItemImageView.this);
                }
            }
            @Override
            public boolean onDoubleTap(MotionEvent motionEvent) {
                if (ItemImageView.this.mOnImageClickListener == null) {
                    return true;
                }
                ItemImageView.this.mOnImageClickListener.onDoubleClickImage(ItemImageView.this);
                return true;
            }
            @Override
            public boolean onSingleTapUp(MotionEvent motionEvent){
                if (ItemImageView.this.mOnImageClickListener == null) {
                    return true;
                }
                ItemImageView.this.mOnImageClickListener.onDoubleClickImage(ItemImageView.this);
                return true;

            }
        });
    }




    public void setOriginalLayoutParams(RelativeLayout.LayoutParams layoutParams) {
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(layoutParams.width, layoutParams.height);
        this.mOriginalLayoutParams = layoutParams2;
        layoutParams2.leftMargin = layoutParams.leftMargin;
        this.mOriginalLayoutParams.topMargin = layoutParams.topMargin;
    }

    public RelativeLayout.LayoutParams getOriginalLayoutParams() {
        if (this.mOriginalLayoutParams == null) {
            return (RelativeLayout.LayoutParams) getLayoutParams();
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.mOriginalLayoutParams.width, this.mOriginalLayoutParams.height);
        layoutParams.leftMargin = this.mOriginalLayoutParams.leftMargin;
        layoutParams.topMargin = this.mOriginalLayoutParams.topMargin;
        return layoutParams;
    }

    public void setImage(Bitmap bitmap) {
        this.mImage = bitmap;
    }



    public Bitmap getImage() {
        return this.mImage;
    }

    public Bitmap getMaskImage() {
        return this.mMaskImage;
    }

    public Matrix getImageMatrix() {
        return this.mImageMatrix;
    }



    public void init(float f, float f2, float f3) {
        this.mViewWidth = f;
        this.mViewHeight = f2;
        this.mOutputScale = f3;
        Bitmap bitmap = this.mImage;
        if (bitmap != null) {
            this.mImageMatrix.set(createMatrixToDrawImageInCenterView(f, f2, (float) bitmap.getWidth(), (float) this.mImage.getHeight()));
            this.mScaleMatrix.set(createMatrixToDrawImageInCenterView(f3 * f, f3 * f2, (float) this.mImage.getWidth(), (float) this.mImage.getHeight()));
        }
        Bitmap bitmap2 = this.mMaskImage;
        if (bitmap2 != null) {
            this.mMaskMatrix.set(createMatrixToDrawImageInCenterView(f, f2, (float) bitmap2.getWidth(), (float) this.mMaskImage.getHeight()));
            this.mScaleMaskMatrix.set(createMatrixToDrawImageInCenterView(f * f3, f2 * f3, (float) this.mMaskImage.getWidth(), (float) this.mMaskImage.getHeight()));
        }
        MultiTouchHandler multiTouchHandler = new MultiTouchHandler();
        this.mTouchHandler = multiTouchHandler;
        multiTouchHandler.setMatrices(this.mImageMatrix, this.mScaleMatrix);
        this.mTouchHandler.setScale(f3);
        this.mTouchHandler.setEnableRotation(true);
        invalidate();
    }


    public void resetImageMatrix() {
        this.mImageMatrix.set(createMatrixToDrawImageInCenterView(this.mViewWidth, this.mViewHeight, (float) this.mImage.getWidth(), (float) this.mImage.getHeight()));
        Matrix matrix = this.mScaleMatrix;
        float f = this.mOutputScale;
        matrix.set(createMatrixToDrawImageInCenterView(this.mViewWidth * f, f * this.mViewHeight, (float) this.mImage.getWidth(), (float) this.mImage.getHeight()));
        this.mTouchHandler.setMatrices(this.mImageMatrix, this.mScaleMatrix);
        invalidate();
    }



    private void recycleMainImage() {
        Bitmap bitmap = this.mImage;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.mImage.recycle();
            this.mImage = null;
            System.gc();
        }
    }

    private void recycleMaskImage() {
        Bitmap bitmap = this.mMaskImage;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.mMaskImage.recycle();
            this.mMaskImage = null;
            System.gc();
        }
    }



    /* access modifiers changed from: protected */
    @Override
    protected void onDraw(Canvas canvas) {
        Bitmap bitmap;
        super.onDraw(canvas);
        Bitmap bitmap2 = this.mImage;
        if (bitmap2 != null && !bitmap2.isRecycled() && (bitmap = this.mMaskImage) != null && !bitmap.isRecycled()) {
            canvas.drawBitmap(this.mImage, this.mImageMatrix, this.mPaint);
            this.mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(this.mMaskImage, this.mMaskMatrix, this.mPaint);
            this.mPaint.setXfermode((Xfermode) null);
        }
    }
    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Bitmap bitmap;
        if (!this.mEnableTouch) {
            return super.onTouchEvent(motionEvent);
        }
        this.mGestureDetector.onTouchEvent(motionEvent);
        if (!(this.mTouchHandler == null || (bitmap = this.mImage) == null || bitmap.isRecycled())) {
            this.mTouchHandler.touch(motionEvent);
            this.mImageMatrix.set(this.mTouchHandler.getMatrix());
            this.mScaleMatrix.set(this.mTouchHandler.getScaleMatrix());
            invalidate();
        }
        return true;
    }



    public static Bitmap decodeFileToBitmap(String str) throws OutOfMemoryError {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i = 1;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            int i2 = options.outWidth;
            int i3 = options.outHeight;
            int i4 = 256;
            while (true) {
                if (i2 / 2 <= i4) {
                    break;
                } else if (i3 / 2 <= i4) {
                    break;
                } else {
                    i2 /= 2;
                    i3 /= 2;
                    i *= 2;
                }
            }
            options.inJustDecodeBounds = false;
            options.inSampleSize = i;
            return BitmapFactory.decodeFile(str, options);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
            throw e2;
        }
    }

    public Matrix getScaleMatrix() {
        return this.mScaleMatrix;
    }

    public Matrix getScaleMaskMatrix() {
        return this.mScaleMaskMatrix;
    }
    public static Matrix createMatrixToDrawImageInCenterView(float f, float f2, float f3, float f4) {
        float max = Math.max(f / f3, f2 / f4);
        Matrix matrix = new Matrix();
        matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
        matrix.postScale(max, max, f / 2.0f, f2 / 2.0f);
        return matrix;
    }
    public void setOnImageClickListener(OnImageClickListener onImageClickListener) {
        this.mOnImageClickListener = onImageClickListener;
    }
}

