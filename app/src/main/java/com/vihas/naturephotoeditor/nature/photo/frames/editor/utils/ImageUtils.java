package com.vihas.naturephotoeditor.nature.photo.frames.editor.utils;

import android.graphics.Matrix;

public class ImageUtils {

    private static final float MIN_OUTPUT_IMAGE_SIZE = 640.0f;

    public static float calculateOutputScaleFactor(int i, int i2) {
        float min = ((float) Math.min(i, i2)) / MIN_OUTPUT_IMAGE_SIZE;
        float f = 1.0f;
        if (min < 1.0f && min > 0.0f) {
            f = 1.0f / min;
        }
        //  ALog.d("ImageUtils", "calculateOutputScaleFactor, viewWidth=" + i + ", viewHeight=" + i2 + ", ratio=" + f);
        return f;
    }

    public static Matrix createMatrixToDrawImageInCenterView(float f, float f2, float f3, float f4) {
        float max = Math.max(f / f3, f2 / f4);
        Matrix matrix = new Matrix();
        matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
        matrix.postScale(max, max, f / 2.0f, f2 / 2.0f);
        return matrix;
    }
}
