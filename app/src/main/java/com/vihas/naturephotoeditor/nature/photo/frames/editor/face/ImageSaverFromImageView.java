package com.vihas.naturephotoeditor.nature.photo.frames.editor.face;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Environment;
import android.widget.ImageView;
import android.widget.Toast;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ImageSaverFromImageView {

    // Function to save the image from the ImageView to the app's private storage and return the Uri
    public Uri saveImageToDevice(Context context, ImageView imageView) {
        BitmapDrawable drawable = (BitmapDrawable) imageView.getDrawable();
        if (drawable != null) {
            Bitmap bitmap = drawable.getBitmap();

            String currentTime = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
            String fileName = "Image_" + currentTime + ".jpg";

            try {
                File storageDir = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "FaceSwapImages");
                if (!storageDir.exists()) {
                    storageDir.mkdirs();
                }

                File imageFile = new File(storageDir, fileName);
                OutputStream fos = new FileOutputStream(imageFile);

                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
                fos.close();

                // Return the Uri of the saved file
                return Uri.fromFile(imageFile);

            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(context, R.string.Failed_image, Toast.LENGTH_SHORT).show();
                return null;
            }
        } else {
            Toast.makeText(context, R.string.No_imag, Toast.LENGTH_SHORT).show();
            return null;
        }
    }
    public Uri saveImageToDevice(Context context, ImageView imageView, String nameTag) {
        BitmapDrawable drawable = (BitmapDrawable) imageView.getDrawable();
        if (drawable != null) {
            Bitmap bitmap = drawable.getBitmap();

            // Use nameTag instead of timestamp to generate a unique filename per demo image
            String fileName = "Image_" + nameTag + ".jpg";

            try {
                File storageDir = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), "FaceSwapImages");
                if (!storageDir.exists()) {
                    storageDir.mkdirs();
                }

                File imageFile = new File(storageDir, fileName);

                // Overwrite if it already exists
                if (imageFile.exists()) {
                    imageFile.delete();
                }

                OutputStream fos = new FileOutputStream(imageFile);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
                fos.close();

                return Uri.fromFile(imageFile);
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(context, R.string.Failed_image, Toast.LENGTH_SHORT).show();
                return null;
            }
        } else {
            Toast.makeText(context, R.string.No_imag, Toast.LENGTH_SHORT).show();
            return null;
        }
    }

}
