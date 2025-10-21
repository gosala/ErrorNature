package com.vihas.naturephotoeditor.nature.photo.frames.editor.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;

public class BeforeAfterImageViewiap extends View {

    private Bitmap beforeImage;
    private Bitmap afterImage;
    private float progress = 0.5f;
    private Paint linePaint;
    private float linePosition;
    private Drawable directionIcon;
    private Paint textPaint;
    private String topRightText;
    private String topLeftText;
    Context context;

    public BeforeAfterImageViewiap(Context context) {
        super(context);
        this.context = context;
        topRightText = context.getString(R.string.after);
        topLeftText = context.getString(R.string.before);
        Log.d("before", "BeforeAfterImageView: topRightText"+context.getString(R.string.after));
        Log.d("before", "BeforeAfterImageView: topLeftText"+context.getString(R.string.before));

        Log.d("before", "BeforeAfterImageView: "+topRightText);
        Log.d("before", "BeforeAfterImageView: "+topLeftText);
        init();
    }

    private void init() {
        linePaint = new Paint();
        linePaint.setColor(Color.WHITE);
        linePaint.setStrokeWidth(8f);
        directionIcon = getResources().getDrawable(R.drawable.before_after_slider);
        textPaint = new Paint();
        textPaint.setColor(Color.WHITE);
        textPaint.setTextSize(30);
    }

    public void setImages(Bitmap beforeImage, Bitmap afterImage) {
        this.beforeImage = beforeImage;
        this.afterImage = afterImage;
        invalidate();
    }

    public void setProgress(float progress) {
        this.progress = progress;
        invalidate();
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        // Update the progress based on the touch position
        progress = event.getX() / getWidth();
        linePosition = event.getX();
        invalidate();
        return true;
    }


    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        if (beforeImage != null && afterImage != null) {
            // Calculate the position to split the images based on the progress
            int splitPosition = (int) (getWidth() * progress);

            // Calculate the position for the text
            float topRightTextWidth = textPaint.measureText(topRightText);
            float topRightTextX = linePosition - topRightTextWidth / 2;
            float topRightTextY = 50; // Adjust the vertical position as needed

            float topLeftTextX = linePosition - topRightTextWidth / 2;
            float topLeftTextY = 50; // Adjust the vertical position as needed

            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int screenWidth = displayMetrics.widthPixels; // Get the screen width

// Calculate the desired width (adjust this as needed)
            int desiredWidth = (int) (screenWidth * 1);

            beforeImage = Bitmap.createScaledBitmap(beforeImage, desiredWidth, desiredWidth + 20, true);
            afterImage = Bitmap.createScaledBitmap(afterImage, desiredWidth, desiredWidth + 20, true);

            // Draw the before and after images
            canvas.drawBitmap(beforeImage, new Rect(0, 0, splitPosition, getHeight()), new Rect(0, 0, splitPosition, getHeight()), null);
            canvas.drawBitmap(afterImage, new Rect(splitPosition, 0, getWidth(), getHeight()), new Rect(splitPosition, 0, getWidth(), getHeight()), null);
            linePosition = splitPosition;
            canvas.drawLine(linePosition, 0, linePosition, beforeImage.getHeight(), linePaint);
            drawDirectionIcon(canvas);

            if (linePosition - topRightTextWidth / 2 < getWidth()) {
                topRightTextX = Math.min(Math.max(topRightTextWidth / 2, linePosition + 15), getWidth() - topRightTextWidth / 2);
                canvas.drawText(topRightText, topRightTextX, topRightTextY, textPaint);
            }

            // Draw text on the top left corner
            if (linePosition - topRightTextWidth / 2 > 0) {
                topLeftTextX = Math.max(Math.min(getWidth() - topRightTextWidth / 2, linePosition - 105), topRightTextWidth / 2);
                canvas.drawText(topLeftText, topLeftTextX, topLeftTextY, textPaint);
            }
        }
    }

    private void drawDirectionIcon(Canvas canvas) {
        int iconWidth = directionIcon.getIntrinsicWidth();
        int iconHeight = directionIcon.getIntrinsicHeight();
        int iconLeft = (int) (linePosition - iconWidth / 2f);
        int iconTop = beforeImage.getHeight() / 2 - iconHeight / 2;

        // Set the bounds for the direction icon
        directionIcon.setBounds(iconLeft, iconTop, iconLeft + iconWidth, iconTop + iconHeight);

        // Draw the direction icon
        directionIcon.draw(canvas);
    }

}
