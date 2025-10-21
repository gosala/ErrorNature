package com.vihas.naturephotoeditor.nature.photo.frames.editor.widget;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.TaskStackBuilder;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

import androidx.core.app.NotificationCompat;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity;

public class AlarmReceiver extends BroadcastReceiver {

    String[] title = {
            "Photo editor helps you edit photos with free of cost",
            "Free Online Photo Editor to edit photos and add photo effects, frames, text, & more",
            "Use the Nature frame free online app for quick and easy photo enhancement",
            "Add text, stickers and filters to your pictures, or frame to your photos. quick and easy, without registration.",
            "Use Nature frames, a NoCode image editing solution"
    };

    @Override
    public void onReceive(Context context, Intent intent) {

        SharedPreferences sharedpreferencesCount = context.getSharedPreferences("NATURE_MESSAGE_COUNT", Context.MODE_PRIVATE);
        int mn = sharedpreferencesCount.getInt("Message", 0);

        RemoteViews remoteViewCollapse = new RemoteViews(context.getPackageName(), R.layout.notification_collapse);
        remoteViewCollapse.setTextViewText(R.id.n_date_day, title[mn]);

        RemoteViews remoteViewExpand = new RemoteViews(context.getPackageName(), R.layout.notification_expand);
        remoteViewExpand.setTextViewText(R.id.n_date_day, title[mn]);

        Intent launchIntent = new Intent(context, SplashActivity.class);
        int importance = NotificationManager.IMPORTANCE_HIGH;
        String channelId = "channel-369";
        String channelName = "Edit Nature";
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        NotificationCompat.Builder mBuilder = new NotificationCompat.Builder(context, channelId)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setAutoCancel(true)
                .setPriority(Notification.PRIORITY_HIGH)
                .setStyle(new NotificationCompat.DecoratedCustomViewStyle())
                .setCustomContentView(remoteViewCollapse)
                .setCustomBigContentView(remoteViewExpand);
        TaskStackBuilder stackBuilder = TaskStackBuilder.create(context);
        stackBuilder.addNextIntent(launchIntent);
        PendingIntent resultPendingIntent = stackBuilder.getPendingIntent(
                0,
                PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT
        );
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            NotificationChannel mChannel = new NotificationChannel(
                    channelId, channelName, importance);
            notificationManager.createNotificationChannel(mChannel);
        }
        mBuilder.setContentIntent(resultPendingIntent);
        notificationManager.notify(1, mBuilder.build());


        mn++;
        if(mn>4){
            SharedPreferences sharedpreferences = context.getSharedPreferences("NATURE_MESSAGE_COUNT", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedpreferences.edit();
            editor.putInt("Message", 0);
            editor.apply();
        }else{
            SharedPreferences sharedpreferences = context.getSharedPreferences("NATURE_MESSAGE_COUNT", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedpreferences.edit();
            editor.putInt("Message", mn);
            editor.apply();
        }

    }

}