package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.SeekBar;


public class ImageWorkActivity extends AppCompatActivity {


    SeekBar blend_bar;

    private void hideSystemUI() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            getWindow().setDecorFitsSystemWindows(false);
            getWindow().getInsetsController().hide(WindowInsets.Type.systemBars());
            getWindow().getInsetsController().setSystemBarsBehavior(
                    WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            );
        } else {
            View decorView = getWindow().getDecorView();
            decorView.setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_FULLSCREEN
            );
        }
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_work);
//        hideSystemUI();

        blend_bar  = findViewById(R.id.blend_bar);


        myMethod();

        Bitmap bmp= BitmapFactory.decodeResource(getResources(), R.drawable.double_ban_1);

        // lets create a new empty bitmap
        Bitmap newBitmap = Bitmap.createBitmap(bmp.getWidth(), bmp.getHeight(), Bitmap.Config.ARGB_8888);
//        // create a canvas where we can draw on
        Canvas canvas = new Canvas(newBitmap);

        Shader shader = new LinearGradient(0, 0, 0, 100, Color.WHITE, Color.BLACK, Shader.TileMode.CLAMP);
        Shader shader1 = new LinearGradient(0, 0, 100, newBitmap.getHeight(), Color.WHITE, Color.BLACK, Shader.TileMode.REPEAT);
        Shader shader2 = new LinearGradient(0, 0, 0, 100, Color.WHITE, Color.BLACK, Shader.TileMode.CLAMP);
        Shader shader3 = new LinearGradient(0, 0, 0, 100, Color.WHITE, Color.BLACK, Shader.TileMode.CLAMP);
        Paint paint = new Paint();
        paint.setShader(shader);
        Paint paint1 = new Paint();
        paint1.setShader(shader1);
        canvas.drawRect(new RectF(0, 0, newBitmap.getWidth(), 100), paint);
        canvas.drawRect(new RectF(0, 0, 100, newBitmap.getHeight()), paint1);
//        canvas.drawRect(new RectF(newBitmap.getWidth()-100, 0,newBitmap.getWidth(), newBitmap.getHeight()), paint);
//        canvas.drawRect(new RectF(0, newBitmap.getHeight()-100,newBitmap.getWidth(), newBitmap.getHeight()), paint);
//        canvas.drawRect(new RectF(0, newBitmap.getHeight()-100,newBitmap.getWidth(), 100), paint);


        System.out.println("canvas");

        Bitmap resizedbitmap1= Bitmap.createBitmap(bmp, 0,0,500, 500);

        System.out.println(resizedbitmap1);

//        // lets create a new empty bitmap
////        Bitmap newBitmap = Bitmap.createBitmap(bmp.getWidth(), bmp.getHeight(), Bitmap.Config.ARGB_8888);
//        // create a canvas where we can draw on
//        Canvas canvas1 = new Canvas(newBitmap);
//// create a paint instance with alpha
//        Paint alphaPaint = new Paint();
//        alphaPaint.setAlpha(100);
//// now lets draw using alphaPaint instance
//        canvas1.drawBitmap(bmp, 0, 0, alphaPaint);
//
//        System.out.println(resizedbitmap1);
//
//        Bitmap dBitmap = getCroppedBitmap(bmp);
//        System.out.println(dBitmap);
//
//
////
//        Canvas myCanvas = new Canvas(resizedbitmap1);
//// create a paint instance with alpha
//
//        Paint framePaint = new Paint();
//        for(int i = 1; i < 5; i++){
//            setFramePaint(framePaint, i, 50, 50);
////            myCanvas.drawPaint(framePaint);
//        }
//
//// now lets draw using alphaPaint instance
//        myCanvas.drawBitmap(bmp, 0, 0, framePaint);
//
//        System.out.println(myCanvas);
//



    }

    private void myMethod() {
        int n = 500;
        Paint paint = new Paint();
       /*Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.aapthi_blend_1);
        Shader shaderA = new LinearGradient(bitmap.getWidth()- n, 0, bitmap.getWidth(), 0, 0xffffffff, 0x00ffffff, Shader.TileMode.CLAMP);
        Shader shaderB = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);


//        Shader shaderC = new LinearGradient(0, 0, 100, bitmap.getHeight(), 0x00ffffff, 0xffffffff, Shader.TileMode.CLAMP);
        Shader shaderC = new LinearGradient(0, 0, 0, n, 0x00ffffff, 0xffffffff, Shader.TileMode.CLAMP);
        Shader shaderD = new LinearGradient(0, 0, n, 0, 0x00ffffff, 0xffffffff, Shader.TileMode.CLAMP);
        Shader shaderE = new LinearGradient(0, bitmap.getHeight()-n, 0, bitmap.getHeight(), 0xffffffff, 0x00ffffff, Shader.TileMode.CLAMP);
        Shader shader1 = new ComposeShader(shaderA, shaderB, PorterDuff.Mode.SRC_IN);
        Shader shader2 = new ComposeShader(shaderC, shader1, PorterDuff.Mode.SRC_IN);
        Shader shader3 = new ComposeShader(shaderD, shader2, PorterDuff.Mode.SRC_IN);

        paint.setShader(new ComposeShader(shaderE, shader3, PorterDuff.Mode.SRC_IN));

        // lets create a new empty bitmap
        Bitmap newBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
//        // create a canvas where we can draw on
        Canvas canvas = new Canvas(newBitmap);

        canvas.drawRect(0, 0, bitmap.getWidth(), bitmap.getHeight(), paint);

        System.out.println("check");*/




    }

    private void setFramePaint(Paint p, int side, float iw, float ih){
        // paint, side of rect, image width, image height

        p.setShader(null);
        p.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));

        float borderSize = 0.1f; //relative size of border
        //use the smaller image size to calculate the actual border size
        float bSize = (iw > ih)? ih * borderSize: ih * borderSize;
        float g1x = 0;
        float g1y = 0;
        float g2x = 0;
        float g2y = 0;
        int c1 = 0, c2 = 0;

        if (side == 1){
            //left
            g1x = 0;
            g1y = ih/2;
            g2x = bSize;
            g2y = ih/2;
            c1 = Color.TRANSPARENT;
            c2 = Color.BLACK;

        }else if(side == 2){
            //top
            g1x = iw/2;
            g1y = 0;
            g2x = iw/2;
            g2y = bSize;
            c1 = Color.TRANSPARENT;
            c2 = Color.BLACK;


        }else if(side == 3){
            //right
            g1x = iw;
            g1y = ih/2;
            g2x = iw - bSize;
            g2y = ih/2;
            c1 = Color.TRANSPARENT;
            c2 = Color.BLACK;


        }else if(side == 4){
            //bottom
            g1x = iw/2;
            g1y = ih;
            g2x = iw/2;
            g2y = ih - bSize;
            c1 = Color.TRANSPARENT;
            c2 = Color.BLACK;
        }

        p.setShader(new LinearGradient(g1x, g1y, g2x, g2y, c1, c2, Shader.TileMode.CLAMP));

    }
    public Bitmap getCroppedBitmap(Bitmap bitmap) {
        Bitmap output = Bitmap.createBitmap(bitmap.getWidth(),
                bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(output);

        final int color = 0xff424242;
        final Paint paint = new Paint();
        final Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());

        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(color);
        // canvas.drawRoundRect(rectF, roundPx, roundPx, paint);
        canvas.drawCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2,
                bitmap.getWidth() / 2, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        //Bitmap _bmp = Bitmap.createScaledBitmap(output, 60, 60, false);
        //return _bmp;
        return output;
    }
}
