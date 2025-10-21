package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class UpdateV extends BaseActivity {

    Button update;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_v);

        update = findViewById(R.id.update);
        update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (CloudDatabase.getFirebase().getPackageName() != null) {
                    if (!CloudDatabase.getFirebase().getPackageName().equals("")) {
                        String url = "https://play.google.com/store/apps/details?id=" + CloudDatabase.getFirebase().getPackageName();
                        Intent i = new Intent(Intent.ACTION_VIEW);
                        i.setData(Uri.parse(url));
                        startActivity(i);
                    } else {
                        String url = "https://play.google.com/store/apps/details?id=" + getPackageName();
                        Intent i = new Intent(Intent.ACTION_VIEW);
                        i.setData(Uri.parse(url));
                        startActivity(i);
                    }
                }
            }
        });
    }
}
