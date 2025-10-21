package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import static android.content.Context.MODE_PRIVATE;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.TaskStackBuilder;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.util.Log;
import android.widget.RemoteViews;
import android.widget.Toast;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class AlarmReceiverMorn extends BroadcastReceiver {

    String[] title = {
            "Photo editor helps you edit photos with free of cost",
            "Free Online Photo Editor to edit photos and add photo effects, frames, text, & more",
            "Use the Nature frame free online app for quick and easy photo enhancement",
            "Add text, stickers and filters to your pictures, or frame to your photos. quick and easy, without registration.",
            "Use Nature frames, a NoCode image editing solution"
    };
    Context localizedContext;
    private String shuffle;
    int randomImages;

    @Override
    public void onReceive(Context context, Intent intent) {
        SharedPreferences prefs = context.getSharedPreferences("Nature_Notifications_Cal_check", MODE_PRIVATE);
        boolean startServ = prefs.getBoolean("STARTSERVICE", false);
      //  startServ=true;
        Log.d("checkComeTOscree5","yhe");
        if (true) {
            Log.d("checkComeTOscree","yhe");
            localizedContext = LocaleHelper.onAttach(context);

            String localizedString = localizedContext.getString(R.string.notification_1);
            String localizedString1 = localizedContext.getString(R.string.notification_2);
            String localizedString2 = localizedContext.getString(R.string.notification_3);
            String localizedString3 = localizedContext.getString(R.string.notification_4);
            String localizedString4 = localizedContext.getString(R.string.notification_5);

            String localizedString5 = localizedContext.getString(R.string.notification_6);
            String localizedString6 = localizedContext.getString(R.string.notification_7);
            String localizedString7 = localizedContext.getString(R.string.notification_8);
            String localizedString8 = localizedContext.getString(R.string.notification_9);

            String[] messages = {localizedString, localizedString1, localizedString2, localizedString3, localizedString4,localizedString5, localizedString6, localizedString7, localizedString8};
            int[] textColors = {0xFFFFFFFF, 0xFFFFFFFF, 0xFF000000, 0xFFFFFFFF, 0xFF000000, 0xFFFFFFFF, 0xFF000000, 0xFFFFFFFF, 0xFF000000};

            Integer[] imageIds = {R.drawable.notification_image_1, R.drawable.notification_image_2, R.drawable.notification_image_3, R.drawable.notification_image_4,
                    R.drawable.notification_image_5, R.drawable.notification_image_6, R.drawable.notification_image_7, R.drawable.notification_image_8, R.drawable.notification_image_9};

            List<String> daysList = Arrays.asList(messages);
            List<Integer> imagesList = Arrays.asList(imageIds);
            int len = daysList.size();
            int len1 = imagesList.size();

            int index = new Random().nextInt(len);
            int randomImage = new Random().nextInt(len1);

            shuffle = daysList.get(index);
            System.out.println(shuffle);
            randomImages = imagesList.get(randomImage);


            Intent tooSplash = new Intent(context, SplashActivity.class);
           // intent.putExtra("Notification", "NotificationDetails");
            PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, tooSplash, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
//        RemoteViews remoteViewCollapse = new RemoteViews(context.getPackageName(), R.layout.notification_collapse2);
//        remoteViewCollapse.setTextViewText(R.id.disscription, shuffle);
            @SuppressLint("RemoteViewLayout") RemoteViews remoteViewExpand = new RemoteViews(context.getPackageName(), R.layout.full_notification);
            remoteViewExpand.setTextViewText(R.id.disscription, shuffle);
            remoteViewExpand.setTextViewText(R.id.click_to_open, localizedContext.getString(R.string.click_to_open));
            // remoteViewExpand.setTextViewText(R.id.click_toopen, localizedContext.getString(R.string.click_to_open));
            remoteViewExpand.setImageViewResource(R.id.notify_image, randomImages);
            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "My Notification");
            builder.setContentTitle(context.getResources().getString(R.string.app_name));
//        builder.setCustomContentView(remoteViewCollapse);
            builder.setCustomBigContentView(remoteViewExpand);
            builder.setSmallIcon(R.drawable.notification_icon);
            builder.setLargeIcon(BitmapFactory.decodeResource(context.getResources(), randomImages));
            builder.setAutoCancel(true);
            builder.setContentIntent(pendingIntent);
            NotificationManagerCompat managerCompat = NotificationManagerCompat.from(context);
            managerCompat.notify(1, builder.build());
            try {
                TimeUnit.MILLISECONDS.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }


           /* SharedPreferences sharedpreferencesCount = context.getSharedPreferences("NATURE_MESSAGE_COUNT", MODE_PRIVATE);
            int mn = sharedpreferencesCount.getInt("Message", 0);*/

           /* RemoteViews remoteViewCollapse = new RemoteViews(context.getPackageName(), R.layout.notification_collapse);
            remoteViewCollapse.setTextViewText(R.id.n_date_day, title[mn]);

            RemoteViews remoteViewExpand = new RemoteViews(context.getPackageName(), R.layout.notification_expand);
            remoteViewExpand.setTextViewText(R.id.n_date_day, title[mn]);*/

           /* Intent launchIntent = new Intent(context, SplashActivity.class);
            int importance = NotificationManager.IMPORTANCE_HIGH;
            String channelId = "channel-369";
            String channelName = "Edit Nature";
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
            NotificationCompat.Builder mBuilder = new NotificationCompat.Builder(context, channelId)
                    .setSmallIcon(R.mipmap.ic_launcher)
                    .setAutoCancel(true)
                    .setPriority(Notification.PRIORITY_HIGH)
                    .setStyle(new NotificationCompat.DecoratedCustomViewStyle())
                  //  .setCustomContentView(remoteViewCollapse)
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
            notificationManager.notify(1, mBuilder.build());*/


           /* mn++;
            if (mn > 4) {
                SharedPreferences sharedpreferences = context.getSharedPreferences("NATURE_MESSAGE_COUNT", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedpreferences.edit();
                editor.putInt("Message", 0);
                editor.apply();
            } else {
                SharedPreferences sharedpreferences = context.getSharedPreferences("NATURE_MESSAGE_COUNT", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedpreferences.edit();
                editor.putInt("Message", mn);
                editor.apply();
            }*/
        } else {
            SharedPreferences.Editor editor = context.getSharedPreferences("Nature_Notifications_Cal_check", MODE_PRIVATE).edit();
            editor.putBoolean("STARTSERVICE", true);
            editor.apply();
        }

    }

}