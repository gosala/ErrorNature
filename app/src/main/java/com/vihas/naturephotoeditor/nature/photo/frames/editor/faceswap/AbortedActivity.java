package com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;

public class AbortedActivity extends BaseActivity {
    Dialog faceIssue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aborted);
        aborted();
    }
    public void aborted(){
        Log.d("checkbroadcastttt","true");
        if ( !(isFinishing())) {
            if (CommonMethods.getInstance()!=null){
                CommonMethods.getInstance().setResultscreenOpen(false);
            }

            Bundle bundle = new Bundle();
            bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "Request_failed");
            if (mFirebaseAnalytics != null){
                mFirebaseAnalytics.logEvent("FaceSwapRequestFailedAborted", bundle);
            }

            faceIssue = new Dialog(this);
            faceIssue.requestWindowFeature(Window.FEATURE_NO_TITLE);
            faceIssue.setContentView(R.layout.dialog_face_issue);
            faceIssue.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            faceIssue.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            faceIssue.getWindow().setGravity(Gravity.CENTER);
            faceIssue.setCancelable(false);
            faceIssue.show();

            final TextView cancel_dialog = faceIssue.findViewById(R.id.ok_no_faces_issue);
            cancel_dialog.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (faceIssue.isShowing()) {
                        faceIssue.dismiss();
                    }
                    // faceIssue.dismiss();

                    if (CommonMethods.getInstance()!=null){
                        CommonMethods.getInstance().setFCMcome(false);
                        CommonMethods.getInstance().setFCMnotCome(false);

                        Intent intent = new Intent(AbortedActivity.this, Home.class);
                        intent.putExtra("fromSave", "true");
                       // intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        startActivity(intent);
                        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                        finish();
                    }



                }
            });
        }

    }
}