package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;


public class CategoryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int STRING = 3;
    private final Context mContext;
    private final List<Object> mRecyclerViewItems;
    int FrameType = 0;
    int code;

    ImageFilters imgFilter = new ImageFilters();

    public CategoryAdapter(Context mContext, List<Object> mRecyclerViewItems) {
        this.mContext = mContext;
        this.mRecyclerViewItems = mRecyclerViewItems;
        this.code = code;
    }

    public static File savebitmap(Bitmap bmp, String fileName) throws IOException {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        bmp.compress(Bitmap.CompressFormat.JPEG, 60, bytes);
        File f = new File(Environment.getExternalStorageDirectory()
                + File.separator + fileName + ".jpg");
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

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View menuItemLayoutView2 = LayoutInflater.from(parent.getContext()).inflate(
                R.layout.category_item, parent, false);
        return new CategoryViewHolder(menuItemLayoutView2);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, final int position) {
        // int viewType = getItemViewType(position);
        CategoryViewHolder categoryViewHolder = (CategoryViewHolder) holder;
        final CategoryBean categoryBean = (CategoryBean) mRecyclerViewItems.get(position);
        String name = categoryBean.getName();
        if(name .equals("Nature Frames")){
            categoryViewHolder.cat_name.setText(categoryBean.getName());
            categoryViewHolder.cat_name.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
//                    sngleObj.createList(categoryBean, position);
                }
            });
        }else {
//            Glide.with(mContext).load(categoryBean.getBanner()).into(categoryViewHolder.img);
            categoryViewHolder.cat_name.setText(categoryBean.getName()+" Frames");
            categoryViewHolder.cat_name.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
//                    sngleObj.createList(categoryBean, position);
                }
            });
        }


//        Glide.with(mContext)
//                .load(img1)
//                            .placeholder(R.drawable.loadimg)
//                .into(stringViewHolder.img);
    }

    public int getImage(String imageName) {

        int drawableResourceId = mContext.getResources().getIdentifier(imageName, "drawable", mContext.getPackageName());

        return drawableResourceId;
    }

    public class CategoryViewHolder extends RecyclerView.ViewHolder {
        private ImageView img;
        TextView cat_name;

        CategoryViewHolder(View view) {
            super(view);
            img = view.findViewById(R.id.cat_image);
            cat_name = view.findViewById(R.id.cat_name);

        }
    }


}
