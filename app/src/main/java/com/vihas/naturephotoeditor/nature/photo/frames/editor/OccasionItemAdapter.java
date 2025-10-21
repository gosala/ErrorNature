package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaScannerConnection;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods.returnElevenPath;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.EditScreen.eds;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.Home.fromFeatureMain;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.OccationEdit.edsOcc;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.localCordinates;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.SinglePortFrameActivity.spfa;

public class OccasionItemAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int STRING = 3;
    private final Context mContext;
    private final List<Object> mRecyclerViewItems;
    int FrameType = 0;
    int numberOfDownloads = 0;
    int code;
    private final List<Object> mRecyclerViewItemsThumb;
    ImageFilters imgFilter = new ImageFilters();
    private int selectedItemPosition = -1;
    private int startInterstitialAfterCountForBackground;
    private int clickCount=0;

    public OccasionItemAdapter(Context mContext,List<Object> mRecyclerViewItemsThumb, List<Object> mRecyclerViewItems, int code) {
        this.mContext = mContext;
        this.mRecyclerViewItems = mRecyclerViewItems;
        this.mRecyclerViewItemsThumb=mRecyclerViewItemsThumb;
        this.code = code;
        this.startInterstitialAfterCountForBackground=3;
    }

    public static File savebitmap(Bitmap bmp, String fileName) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        bmp.compress(Bitmap.CompressFormat.JPEG, 60, bytes);
        File f = new File(returnElevenPath( File.separator + fileName + ".jpg"));
        f.createNewFile();
        FileOutputStream fo = new FileOutputStream(f);
        fo.write(bytes.toByteArray());
        fo.close();
        return f;
    }

    public static Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }

        // We ask for the bounds if they have been set as they would be most
        // correct, then we check we are  > 0
        final int width = !drawable.getBounds().isEmpty() ?
                drawable.getBounds().width() : drawable.getIntrinsicWidth();

        final int height = !drawable.getBounds().isEmpty() ?
                drawable.getBounds().height() : drawable.getIntrinsicHeight();

        // Now we check we are > 0
        final Bitmap bitmap = Bitmap.createBitmap(width <= 0 ? 1 : width, height <= 0 ? 1 : height,
                Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);

        return bitmap;
    }

    @Override
    public int getItemCount() {
        return mRecyclerViewItems.size();
    }

    @Override
    public int getItemViewType(int position) {

        Object recyclerViewItem = mRecyclerViewItems.get(position);
        if (recyclerViewItem instanceof String) {
            return STRING;
        }

        return STRING;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        switch (viewType) {


            case STRING:
            default:
                View menuItemLayoutView2 = menuItemLayoutView2 = LayoutInflater.from(parent.getContext()).inflate(
                        R.layout.single_string_item1, parent, false);

                if (code == 1 || code == 2010) {
                    menuItemLayoutView2 = LayoutInflater.from(parent.getContext()).inflate(
                            R.layout.single_string_item1, parent, false);
                } else if (code == 1010) {
                    menuItemLayoutView2 = LayoutInflater.from(parent.getContext()).inflate(
                            R.layout.single_string_item2, parent, false);
                } else if (code == 3010) {
                    menuItemLayoutView2 = LayoutInflater.from(parent.getContext()).inflate(
                            R.layout.single_filter_item, parent, false);
                }else if (code == 1201 || code == 1202) {
                    menuItemLayoutView2 = LayoutInflater.from(parent.getContext()).inflate(
                            R.layout.o_string_item, parent, false);
                }

                return new StringViewHolder(menuItemLayoutView2);

        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, final int position) {
        int viewType = getItemViewType(position);
        switch (viewType) {

            case STRING:

            default:

                final StringViewHolder stringViewHolder = (StringViewHolder) holder;
                if (code == 301) {
                   
                }
//                stringViewHolder.myString.setText(Html.fromHtml(holidayItem1));

//                Glide.with(mContext).load(getImage(mRecyclerViewItems.get(position).toString())).into(stringViewHolder.img);

                if(code == 1201){
                    Animation a = AnimationUtils.loadAnimation(mContext, R.anim.scale_up);
                   /* File mediaStorageDir = null;
                    mediaStorageDir = new File(returnElevenPath(mContext.getApplicationContext().getPackageName()
                            + "/Files/" + "single/" + mRecyclerViewItems.get(position).toString()));
                    if (mRecyclerViewItems.get(position).toString().contains("coffeef") || mRecyclerViewItems.get(position).toString().contains("love")) {
                        Glide.with(mContext)
                                .load(mediaStorageDir)
                                .into(stringViewHolder.img);
                        stringViewHolder.img.startAnimation(a);
                    }*/

                    final String mainPath = mRecyclerViewItems.get(position).toString();
                    final  String thumbPath=mRecyclerViewItemsThumb.get(position).toString();

                    if (mainPath.contains("https")) {
                        String[] paths = mainPath.split("/");

                        File mediaStorageDir = null;
                        mediaStorageDir = new File(returnElevenPath(mContext.getApplicationContext().getPackageName()
                                + "/Files/" + "single" + "/" + paths[paths.length - 1]));

                        if (!mediaStorageDir.exists()) {
                            stringViewHolder.download_icon.setVisibility(View.VISIBLE);
                        } else {
                            stringViewHolder.download_icon.setVisibility(View.GONE);
                        }

                        Glide.with(mContext).load(thumbPath)
                                .placeholder(R.drawable.loading_verticle)
                                .into(stringViewHolder.img);
                        stringViewHolder.img.startAnimation(a);


                    }
                }
                if(code == 1202){
                    Animation a = AnimationUtils.loadAnimation(mContext, R.anim.scale_up);
                   /* File mediaStorageDir = null;
                    mediaStorageDir = new File(returnElevenPath(mContext.getApplicationContext().getPackageName()
                            + "/Files/" + "blend/" + mRecyclerViewItems.get(position).toString()));
                    if (mRecyclerViewItems.get(position).toString().contains("coffeef")) {
                        Glide.with(mContext)
                                .load(mediaStorageDir)
                                .into(stringViewHolder.img);
                        stringViewHolder.img.startAnimation(a);
                    }*/

                    final String mainPath = mRecyclerViewItems.get(position).toString();
                    final  String thumbPath=mRecyclerViewItemsThumb.get(position).toString();

                    if (mainPath.contains("https")) {
                        String[] paths = mainPath.split("/");

                        File mediaStorageDir = null;
                        mediaStorageDir = new File(returnElevenPath(mContext.getApplicationContext().getPackageName()
                                + "/Files/" + "blend" + "/" + paths[paths.length - 1]));

                        if (!mediaStorageDir.exists()) {
                            stringViewHolder.download_icon.setVisibility(View.VISIBLE);
                        } else {
                            stringViewHolder.download_icon.setVisibility(View.GONE);
                        }

                        Glide.with(mContext).load(thumbPath)
                                .placeholder(R.drawable.loading_verticle)
                                .into(stringViewHolder.img);
                        stringViewHolder.img.startAnimation(a);


                    }
                }
                if (code == 1) {
                    Animation a = AnimationUtils.loadAnimation(mContext, R.anim.scale_up);
                    if (mRecyclerViewItems.get(position).toString().contains("aapthi_frame")) {
                        File mediaStorageDir = null;
                        mediaStorageDir = new File(returnElevenPath( mContext.getApplicationContext().getPackageName()
                                + "/Files/" + mRecyclerViewItems.get(position).toString()));
                        if(mediaStorageDir.exists()) {
                            Glide.with(mContext)
                                    .load(mediaStorageDir)
                                    .into(stringViewHolder.img);
                            stringViewHolder.img.startAnimation(a);
                        }else {
                            Glide.with(mContext)
                                    .load(getImage(mRecyclerViewItems.get(position).toString()))
//                            .placeholder(R.drawable.loadimg)
                                    .into(stringViewHolder.img);
                            stringViewHolder.img.startAnimation(a);
                        }
                    }else if (mRecyclerViewItems.get(position).toString().contains("aapthi_blend_")) {
                        File mediaStorageDir = null;
                        mediaStorageDir = new File(returnElevenPath( mContext.getApplicationContext().getPackageName()
                                + "/Files/" + mRecyclerViewItems.get(position).toString()));
                        if (mediaStorageDir.exists()) {
                            Glide.with(mContext)
                                    .load(mediaStorageDir)
                                    .into(stringViewHolder.img);
                            stringViewHolder.img.startAnimation(a);
                        }else {
                            Glide.with(mContext)
                                    .load(getImage(mRecyclerViewItems.get(position).toString()))
//                            .placeholder(R.drawable.loadimg)
                                    .into(stringViewHolder.img);
                            stringViewHolder.img.startAnimation(a);
                        }
                    }
                    else {
                        Glide.with(mContext)
                                .load(getImage(mRecyclerViewItems.get(position).toString()))
//                            .placeholder(R.drawable.loadimg)
                                .into(stringViewHolder.img);
                        stringViewHolder.img.startAnimation(a);
                    }
                } else if (code == 1010) {
                    final String img1 = mRecyclerViewItems.get(position).toString();
                    Animation a = AnimationUtils.loadAnimation(mContext, R.anim.scale_up);
                    Glide.with(mContext)
                            .load(getImage(mRecyclerViewItems.get(position).toString()))
//                            .placeholder(R.drawable.loadimg)
                            .into(stringViewHolder.img);
                    stringViewHolder.img.startAnimation(a);
                } else if (code == 2010) {
                    final String img1 = mRecyclerViewItems.get(position).toString();
                    Animation a = AnimationUtils.loadAnimation(mContext, R.anim.scale_up);
                    Glide.with(mContext)
                            .load(getImage(mRecyclerViewItems.get(position).toString()))
//                            .placeholder(R.drawable.loadimg)
                            .into(stringViewHolder.img);
                    stringViewHolder.img.startAnimation(a);
                } else if (code == 3010) {
                    final String img1 = mRecyclerViewItems.get(position).toString();
                    Animation a = AnimationUtils.loadAnimation(mContext, R.anim.scale_up);
                    Glide.with(mContext)
                            .load(getImage(mRecyclerViewItems.get(position).toString()))
//                            .placeholder(R.drawable.loadimg)
                            .into(stringViewHolder.img);
                    stringViewHolder.img.startAnimation(a);
                } else if (code == 1001) {
                    Animation a = AnimationUtils.loadAnimation(mContext, R.anim.scale_up);
                    String occName = "";
                    if (CloudDatabase.getFirebase().getOccasionName() != null) {
                        if (!CloudDatabase.getFirebase().getOccasionName().equals("")) {
                            occName = CloudDatabase.getFirebase().getOccasionName();
                        }
                    }
                    if (mRecyclerViewItems.get(position).toString().contains(occName)) {
                        File mediaStorageDir = null;
                        mediaStorageDir = new File(returnElevenPath( mContext.getApplicationContext().getPackageName()
                                + "/Files/" + mRecyclerViewItems.get(position).toString()));
                        if(mediaStorageDir.exists()) {
                            Glide.with(mContext)
                                    .load(mediaStorageDir)
                                    .into(stringViewHolder.img);
                            stringViewHolder.img.startAnimation(a);
                        }else {
                            Glide.with(mContext)
                                    .load(getImage(mRecyclerViewItems.get(position).toString()))
//                            .placeholder(R.drawable.loadimg)
                                    .into(stringViewHolder.img);
                            stringViewHolder.img.startAnimation(a);
                        }
                    }
                }

                stringViewHolder.img.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if(code == 1202){
                            String mainPath= mRecyclerViewItems.get(position).toString();
                            String[] paths = mainPath.split("/");
                            String imtemNaeme=paths[paths.length - 1]+"";
                            Animation a = AnimationUtils.loadAnimation(mContext, R.anim.scale_up);
                            File mediaStorageDir = null;
                            mediaStorageDir = new File(returnElevenPath( mContext.getApplicationContext().getPackageName()
                                    + "/Files/" + "blend/" +paths[paths.length - 1]));
                            if(mediaStorageDir.exists()){
                                if (imtemNaeme.contains("coffeef")) {
                                    Drawable downloadBit = Drawable.createFromPath(mediaStorageDir.getAbsolutePath());
                                    edsOcc.frame.setBackground(downloadBit);
                                }
                            }
                            else {
                                LayoutInflater inflater = ((Activity) mContext).getLayoutInflater();
                                View alertView = inflater.inflate(R.layout.download_dialog_new, null);

                                Dialog dialog = new AlertDialog.Builder(mContext)
                                        .setView(alertView)
                                        .create();
                                dialog.show();
                                dialog.setCancelable(false);

                                if (code==1202){

                                    ArrayList<String> imgList = new ArrayList<>();
                                    imgList.add(mainPath);
                                    DownloadMultpleImagesFromURL downloadImages = new DownloadMultpleImagesFromURL(mainPath,dialog, mContext, stringViewHolder, position);
                                    downloadImages.execute(imgList);
                                }

                            }
                        }
                        if(code == 1201){

                            String mainPath= mRecyclerViewItems.get(position).toString();
                            String[] paths = mainPath.split("/");
                            String imtemNaeme=paths[paths.length - 1]+"";
                            Animation a = AnimationUtils.loadAnimation(mContext, R.anim.scale_up);
                            File mediaStorageDir = null;
                            mediaStorageDir = new File(returnElevenPath( mContext.getApplicationContext().getPackageName()
                                    + "/Files/" + "single/" + paths[paths.length - 1]));


                            /*File mediaStorageDirBackOc = null;
                            mediaStorageDirBackOc = new File(returnElevenPath( mContext.getApplicationContext().getPackageName()
                                    + "/Files/" + "single/" + "back_"+ paths[paths.length - 1]));
                            if(mediaStorageDirBackOc.exists()){
                                Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDirBackOc.getAbsolutePath());
                                BitmapDrawable background = new BitmapDrawable(myBitmap);
                                edsOcc.l2.setBackgroundDrawable(background);
                            }*/

                            if(mediaStorageDir.exists()){
                                if (imtemNaeme.contains("coffeef") || imtemNaeme.contains("love")) {
                                    Drawable downloadBit = Drawable.createFromPath(mediaStorageDir.getAbsolutePath());
                                   //edsOcc.frame.setBackground(downloadBit);
                                    Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDir.getAbsolutePath());
                                    spfa.universalBitmap=myBitmap;
                                    spfa.setBitmapfromAdapter(position);

                                }
                            }
                            else {
                                LayoutInflater inflater = ((Activity) mContext).getLayoutInflater();
                                View alertView = inflater.inflate(R.layout.download_dialog_new, null);

                                Dialog dialog = new AlertDialog.Builder(mContext)
                                        .setView(alertView)
                                        .create();
                                dialog.show();
                                dialog.setCancelable(false);

                                ArrayList<String> imgList = new ArrayList<>();
                                imgList.add(mainPath);
//                                imgList.add(mainPath.replace("/main/", "/background/"));
                                DownloadMultpleImagesFromURL downloadImages = new DownloadMultpleImagesFromURL(mainPath,dialog, mContext, stringViewHolder, position);
                                downloadImages.execute(imgList);
                            }

                        }

                        if (code == 1) {
                            if (mRecyclerViewItems.get(position).toString().contains("aapthi_blend_")) {
                                File mediaStorageDir = null;
                                mediaStorageDir = new File(returnElevenPath( mContext.getApplicationContext().getPackageName()
                                        + "/Files/" + mRecyclerViewItems.get(position).toString()));
                                if (mediaStorageDir.exists()) {
                                    Drawable downloadBit = Drawable.createFromPath(mediaStorageDir.getAbsolutePath());
//                                    Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDir.getAbsolutePath());
                                    edsOcc.frame.setBackground(downloadBit);
                                }else {
                                    Drawable drawable = mContext.getResources().getDrawable(mContext.getResources()
                                            .getIdentifier(mRecyclerViewItems.get(position).toString(), "drawable", mContext.getPackageName()));
                                    edsOcc.frame.setBackground(drawable);
                                }

                            }else if (mRecyclerViewItems.get(position).toString().contains("aapthi_frame")) {
                                File mediaStorageDir = null;
                                mediaStorageDir = new File(returnElevenPath( mContext.getApplicationContext().getPackageName()
                                        + "/Files/" + mRecyclerViewItems.get(position).toString()));
                                if (mediaStorageDir.exists()) {
                                    Drawable downloadBit = Drawable.createFromPath(mediaStorageDir.getAbsolutePath());
//                                    Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDir.getAbsolutePath());
                                    edsOcc.frame.setBackground(downloadBit);
                                }
                                String serverImage = mRecyclerViewItems.get(position).toString();
                                String requiredString = serverImage.substring(serverImage.indexOf("e") + 1, serverImage.indexOf("."));
                                int  a = Integer.parseInt(requiredString);
                                String serverCoordinates = CloudDatabase.getFirebase().getServerCoordinates();
                                if(serverCoordinates != null && !serverCoordinates.equals("")){
                                    String[] a1 = serverCoordinates.split(",");
                                    String[] a2 = new String[a1.length];
                                    for(int i = a1.length-1 , j = 0; i>= 0 ; i--,j++){
                                        a2[j] = a1[i];
                                    }
                                    System.out.println(a2.length);

                                    String coordString = a2[a-1];

                                    coordString = coordString.split("_")[1];
                                    System.out.println(coordString);

//                                    String coordString = serverCoordinates.substring(serverCordinates.indexOf(requiredString + "_") + 3, serverCordinates.indexOf(",", serverCordinates.indexOf(requiredString + "_") + 1));

                                    int xCoord = 0, yCoord = 0;
                                    xCoord = Integer.parseInt(coordString.split(";")[0]);
                                    yCoord = Integer.parseInt(coordString.split(";")[1]);

                                    if (xCoord != 0) {
                                        if (edsOcc.global != null) {
                                            edsOcc.global.setBitmap(edsOcc.global.getBitmap(), xCoord, yCoord);
                                        }
                                    }
                                }


                            } else {
                                int xCoord = 0, yCoord = 0;
                                if (fromFeatureMain != null) {
                                    if (fromFeatureMain.equals("SFRAME")) {
                                        String coord = localCordinates[position];
                                        xCoord = Integer.parseInt(coord.split(";")[0]);
                                        yCoord = Integer.parseInt(coord.split(";")[1]);
                                    }
                                }
                                if (xCoord != 0) {
                                    Drawable drawable = mContext.getResources().getDrawable(mContext.getResources()
                                            .getIdentifier(mRecyclerViewItems.get(position).toString(), "drawable", mContext.getPackageName()));
                                    edsOcc.frame.setBackground(drawable);

                                    Bitmap myBitmap = drawableToBitmap(drawable);
                                    /*int startX = 100;
                                    int startY = 50;
                                    for (int x = 0; x < myBitmap.getWidth(); x++) {
                                        for (int y = 0; y < myBitmap.getHeight(); y++) {
                                            if (myBitmap.getPixel(x, y) == Color.TRANSPARENT) {
                                                startX = x;
                                                startY = y;
                                                System.out.println("COORDINATES: " + x + " : " + y);
                                            }
                                        }
                                    }*/
                                    if (edsOcc.global != null) {
                                        edsOcc.global.setBitmap(edsOcc.global.getBitmap(), xCoord, yCoord);
                                    }
                                } else {
                                    Drawable drawable = mContext.getResources().getDrawable(mContext.getResources()
                                            .getIdentifier(mRecyclerViewItems.get(position).toString(), "drawable", mContext.getPackageName()));
                                    edsOcc.frame.setBackground(drawable);
                                }

                            }
                        } else if (code == 1001) {

                            String occNamed = "";
                            if (CloudDatabase.getFirebase().getOccasionName() != null) {
                                if (!CloudDatabase.getFirebase().getOccasionName().equals("")) {
                                    occNamed = CloudDatabase.getFirebase().getOccasionName();
                                }
                            }
                            if (mRecyclerViewItems.get(position).toString().contains(occNamed)) {
                                File mediaStorageDir = null;
                                mediaStorageDir = new File(returnElevenPath( mContext.getApplicationContext().getPackageName()
                                        + "/Files/" + mRecyclerViewItems.get(position).toString()));
                                if (mediaStorageDir.exists()) {
                                    Drawable downloadBit = Drawable.createFromPath(mediaStorageDir.getAbsolutePath());
//                                    Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDir.getAbsolutePath());
                                    edsOcc.frame.setBackground(downloadBit);
                                }else {
                                    Drawable drawable = mContext.getResources().getDrawable(mContext.getResources()
                                            .getIdentifier(mRecyclerViewItems.get(position).toString(), "drawable", mContext.getPackageName()));
                                    edsOcc.frame.setBackground(drawable);
                                }

                            }
                        }
                        if (code == 1010) {
                            Drawable drawable = mContext.getResources().getDrawable(mContext.getResources()
                                    .getIdentifier(mRecyclerViewItems.get(position).toString(), "drawable", mContext.getPackageName()));
                            int id = mContext.getResources().getIdentifier(mRecyclerViewItems.get(position).toString(), "drawable", mContext.getPackageName());
                            edsOcc.addStickerView(id);
                        }
                        if (code == 2010) {
                            Drawable drawable = mContext.getResources().getDrawable(mContext.getResources()
                                    .getIdentifier(OccationEdit.bordersShortList1.get(position).toString(), "drawable", mContext.getPackageName()));
                            if (OccationEdit.bordersShortList.get(position).toString().contains("empty")) {
                                edsOcc.border_linear.setVisibility(View.GONE);
                            } else {
                                edsOcc.border_linear.setVisibility(View.VISIBLE);
                                edsOcc.border_linear.setBackground(drawable);
                            }

                        }
                        if (code == 3010) {

                            PhotoFilter photoFilter = new PhotoFilter();
                            if (position == 0) {
                               if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap != null && mContext!= null) {
                                   edsOcc.global.setBitmap(edsOcc.filterBitMap);
                               }
                            } else if (position == 1) {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap != null && mContext!= null) {
                                    edsOcc.global.setBitmap(photoFilter.filter1(mContext, edsOcc.filterBitMap));
                                }
                            } else if (position == 2) {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap != null && mContext!= null) {
                                    edsOcc.global.setBitmap(photoFilter.filter2(mContext, edsOcc.filterBitMap));
                                }

                            } else if (position == 3) {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap != null && mContext!= null) {
                                    edsOcc.global.setBitmap(photoFilter.filter3(mContext, edsOcc.filterBitMap));
                                }
                            } else if (position == 4) {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap != null && mContext!= null) {
                                    edsOcc.global.setBitmap(photoFilter.filter4(mContext, edsOcc.filterBitMap));
                                }
                            } else if (position == 5) {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap != null && mContext!= null) {
                                    edsOcc.global.setBitmap(photoFilter.filter5(mContext, edsOcc.filterBitMap));
                                }
                            } else if (position == 6) {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap != null && mContext!= null) {
                                    edsOcc.global.setBitmap(photoFilter.filter6(mContext, edsOcc.filterBitMap));
                                }
                            } else if (position == 7) {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap != null) {
                                    edsOcc.global.setBitmap(photoFilter.filter7(mContext, edsOcc.filterBitMap));
                                }
                            } else if (position == 8) {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap != null && mContext!= null) {
                                    edsOcc.global.setBitmap(photoFilter.filter8(mContext, edsOcc.filterBitMap));
                                }
                            } else if (position == 9) {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap != null && mContext!= null) {
                                    edsOcc.global.setBitmap(photoFilter.filter9(mContext, edsOcc.filterBitMap));
                                }
                            } else if (position == 10) {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap != null && mContext!= null) {
                                    edsOcc.global.setBitmap(photoFilter.filter10(mContext, edsOcc.filterBitMap));
                                }
                            } else if (position == 11) {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap != null && mContext!= null) {
                                    edsOcc.global.setBitmap(photoFilter.filter11(mContext, edsOcc.filterBitMap));
                                }
                            } else if (position == 12) {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap!= null && mContext!= null) {
                                    edsOcc.global.setBitmap(photoFilter.filter12(mContext, edsOcc.filterBitMap));
                                }
                            } else if (position == 13) {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap!= null && mContext!= null) {
                                    edsOcc.global.setBitmap(photoFilter.filter13(mContext, edsOcc.filterBitMap));
                                }
                            } else if (position == 14) {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap!= null && mContext!= null) {
                                    edsOcc.global.setBitmap(photoFilter.filter14(mContext, edsOcc.filterBitMap));
                                }
                            } else if (position == 15) {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap!= null && mContext!= null) {
                                    edsOcc.global.setBitmap(photoFilter.filter15(mContext, edsOcc.filterBitMap));
                                }
                            } else {
                                if (edsOcc != null && edsOcc.global != null && edsOcc.filterBitMap!= null && mContext!= null) {
                                    edsOcc.global.setBitmap(photoFilter.filter16(mContext, edsOcc.filterBitMap));
                                }
                            }
//                            Drawable drawable = mContext.getResources().getDrawable(mContext.getResources()
//                                    .getIdentifier(OccationEdit.singleFramesShortList.get(position).toString(), "drawable", mContext.getPackageName()));

//                            imgFilter.applyBoostEffect(edsOcc.filterBitMap, 2, 30);
//                            edsOcc.global.setBitmap( imgFilter.applyBoostEffect(edsOcc.filterBitMap, 3, 67));
                        }
//                        edsOcc.edit_recycle.setVisibility(View.GONE);
                    }
                });

                break;


        }

    }

    public int getImage(String imageName) {

        int drawableResourceId = mContext.getResources().getIdentifier(imageName, "drawable", mContext.getPackageName());

        return drawableResourceId;
    }

    public class StringViewHolder extends RecyclerView.ViewHolder {
        private TextView myString;
        private ImageView img;
        private ImageView download_icon;

        StringViewHolder(View view) {
            super(view);
//            myString = view.findViewById(R.id.string_text);
            img = view.findViewById(R.id.frame_img);
            download_icon=view.findViewById(R.id.download_icon_thumb);


        }
    }

    public class DownloadMultpleImagesFromURL extends AsyncTask<List<String>, Void, List<String>> {
        Context ctx;
        private AsyncTask<Object, Object, Object> task;
        Dialog downloadLog;
        StringViewHolder stringViewHolderN;
        String pathss;
        int positionSe;

        public DownloadMultpleImagesFromURL(String mainPath, Dialog dialog, Context ctx, StringViewHolder stringViewHolder, int positionSe) {
            this.downloadLog = dialog;
            this.ctx = ctx;
            this.stringViewHolderN = stringViewHolder;
            this.positionSe = positionSe;
            this.pathss=mainPath;
        }

        @Override
        protected List<String> doInBackground(List<String>... lists) {
            List<String> Imagelocations = new ArrayList<>();
            List<String> imageList = new ArrayList<>();
            imageList = lists[0];
            if (!imageList.isEmpty()) {
                for (String imgurl : imageList) {
                    String ImgePaths = DonwloadImage(imgurl);
                    Imagelocations.add(ImgePaths);
                }
            }
            return Imagelocations;
        }

        public String DonwloadImage(String imageURL) {

            if (imageURL != null) {
                imageURL = imageURL;
                Bitmap bitmap = null;
                try {
                    // Download Image from URL
                    InputStream input = new java.net.URL(imageURL).openStream();
                    // Decode Bitmap
                    bitmap = BitmapFactory.decodeStream(input);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                /*File direct = new File(Environment.getExternalStorageDirectory() + "/ROOT_DIRNAME", "FOLDERNAME");
                if (!direct.exists()) {
                    File wallpaperDirectory = new File("/sdcard/ROOT_DIRNAME", "FOLDERNAME");
                    wallpaperDirectory.mkdirs();
                }
                Random generator = new Random();
                int n = 10000;
                n = generator.nextInt(n);
                int index = imageURL.lastIndexOf("/");
                String imageURL1 = imageURL.substring(index + 1);
                String fname = imageURL1 + ".jpg";
                File file = new File(direct + "/", fname);
                if (file.exists())
                    file.delete();*/
                File pictureFile = getOutputMediaFile(imageURL);
                String outputPath = pictureFile.toString();
                String mimeType = "image/*";

//                MediaScannerConnection.scanFile(mContext, new String[]{outputPath}, new String[]{mimeType}, null);

                try {
                    FileOutputStream out = new FileOutputStream(pictureFile);
                    bitmap.compress(Bitmap.CompressFormat.PNG, 90, out);
                    out.flush();
                    out.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return imageURL;
            } else {
                return null;
            }
        }

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }

        @Override
        protected void onPostExecute(List<String> result) {
            stringViewHolderN.download_icon.setVisibility(View.GONE);
            int delay = 2000;
            if (CloudDatabase.getFirebase().getDownloadDialogDelay() != null) {
                delay = Integer.parseInt(CloudDatabase.getFirebase().getDownloadDialogDelay());
            }
            final Handler handler = new Handler();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (!((Activity) mContext).isFinishing() && downloadLog != null) {
                        if (CloudDatabase.getFirebase().getDownloadframefromeditscreen() != null) {
                            if (CloudDatabase.getFirebase().getDownloadframefromeditscreen().equals("true")) {

                                numberOfDownloads++;
                                if (numberOfDownloads == Integer.parseInt(CloudDatabase.getFirebase().getDownloadframefromeditscreenvalue())) {
                                   // AppHelper.displayFBAD(mContext);
                                    numberOfDownloads = 0;
                                }

                            }
                        }
                        if (downloadLog.isShowing()) {
                            downloadLog.dismiss();
                        }

                       /* String[] paths = frameSe.getMainPath().split("/");
                        Bundle bundle = new Bundle();
                        bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, frameSe.getMainCate() + "/" + frameSe.getSubCate() + "/" + paths[paths.length - 1]);
                        if (mFirebaseAnalytics != null) {
                            mFirebaseAnalytics.logEvent("Nature_Frames", bundle);
                        }*/
                        String[] paths = pathss.split("/");
                        if (code==1201){
                            String imtemNaeme=paths[paths.length - 1]+"";

                            File mediaStorageDir = null;
                            mediaStorageDir = new File(returnElevenPath( mContext.getApplicationContext().getPackageName()
                                    + "/Files/" + "single/" + paths[paths.length - 1]));


                            /*File mediaStorageDirBackOc = null;
                            mediaStorageDirBackOc = new File(returnElevenPath( mContext.getApplicationContext().getPackageName()
                                    + "/Files/" + "single/" + "back_"+ paths[paths.length - 1]));
                            if(mediaStorageDirBackOc.exists()){
                                Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDirBackOc.getAbsolutePath());
                                BitmapDrawable background = new BitmapDrawable(myBitmap);
                                edsOcc.l2.setBackgroundDrawable(background);
                            }*/

                            if(mediaStorageDir.exists()){
                                if (imtemNaeme.contains("coffeef") || imtemNaeme.contains("love")) {
                                    Drawable downloadBit = Drawable.createFromPath(mediaStorageDir.getAbsolutePath());
                                   // edsOcc.frame.setBackground(downloadBit);
                                    Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDir.getAbsolutePath());
                                    spfa.universalBitmap=myBitmap;
                                    spfa.setBitmapfromAdapter(positionSe);
                                }
                            }
                        }
                        else if (code==1202){


                            String imtemNaeme=paths[paths.length - 1]+"";
                            Animation a = AnimationUtils.loadAnimation(mContext, R.anim.scale_up);
                            File mediaStorageDir = null;
                            mediaStorageDir = new File(returnElevenPath( mContext.getApplicationContext().getPackageName()
                                    + "/Files/" + "blend/" +paths[paths.length - 1]));
                            if(mediaStorageDir.exists()){
                                if (imtemNaeme.contains("coffeef")) {
                                    Drawable downloadBit = Drawable.createFromPath(mediaStorageDir.getAbsolutePath());
                                    edsOcc.frame.setBackground(downloadBit);
                                }
                            }

                        }


                    }
                    // setAnimation(stringViewHolderN.img, positionSe);
                   /* if (CloudDatabase.getFirebase().getInterstitialAfterDownload() != null) {
                        if (CloudDatabase.getFirebase().getInterstitialAfterDownload().equals("true")) {
                            AppHelper.displayFBAD(mContext);
                        }
                    }*/

                   /* if (selectedItemPosition!=positionSe){

                    }
                    selectedItemPosition=positionSe;*/
                    clickCount++;
                    if(clickCount % startInterstitialAfterCountForBackground == 0){
                        if (CloudDatabase.getFirebase().getInterstitialAfterDownloadExp() != null) {
                            if (CloudDatabase.getFirebase().getInterstitialAfterDownloadExp().equals("true")) {
//                                AppHelper.displaAMInterstitial(mContext);
                            }
                        }
                    }


                }
            }, delay);

        }

    }

    private File getOutputMediaFile(String path) {
        String[] paths = path.split("/");
        File mediaStorageDir = null;
        if (code==1201){
            mediaStorageDir = new File(returnElevenPath(mContext.getApplicationContext().getPackageName()
                    + "/Files/" + "single" + "/"));

        }

        else if (code==1202){

            mediaStorageDir = new File(returnElevenPath(mContext.getApplicationContext().getPackageName()
                    + "/Files/" + "blend" + "/"));

        }


        if (!mediaStorageDir.exists()) {
            if (mediaStorageDir.mkdirs()) {
//                return null;
//                File myDir = new File(getCacheDir(), "folder");
//                myDir.mkdir();
            }
        }
        // To be safe, you should check that the SDCard is mounted
        // using Environment.getExternalStorageState() before doing this.

        File mediaFile;
        String mImageName;
        if (code==1201 && path.contains("/background/")) {
            mImageName = "back_" + paths[paths.length - 1];
        } else {
            mImageName = paths[paths.length - 1];
        }
        mediaFile = new File(mediaStorageDir.getPath() + File.separator + mImageName);
        return mediaFile;
    }


}
