package com.vihas.naturephotoeditor.nature.photo.frames.editor.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.text.SpannableString;
import android.widget.RemoteViews;
import android.widget.Toast;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class AboutAppReminderBroadcast  extends BroadcastReceiver {

    public static SharedPreferences sharedPrefs;
    public static SharedPreferences.Editor editors;
    private String shuffle;
    int randomImages;
    private Context mContex;
    int i;
    public static int NOTIFICATION_ID = 0;
    public static int number = (int) System.currentTimeMillis();
    public static String NOTIFICATION_NAME = "";
    public static String FROMNOTIFICATION = "NOTIFICATON";
    private SharedPreferences sharedPreferences;
    String defaultlangCode;
    int textColor;
    Context localizedContext;
    SpannableString spannableString;

    @SuppressLint("MissingPermission")
    @Override
    public void onReceive(Context context, Intent intent) {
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

        System.out.println("https: " + "DON3");


//        System.out.println(Arrays.toString(messages));
        List<String> daysList = Arrays.asList(messages);
        List<Integer> imagesList = Arrays.asList(imageIds);
        int len = daysList.size();
        int len1 = imagesList.size();
        System.out.println("Shuffled array...");
        if (messages.length == imageIds.length) {
            for (i = 0; i < messages.length; i++) {
                int index = new Random().nextInt(len);
                int randomImage = new Random().nextInt(len1);
                switch (index) {
                    case 0:
                        randomImage = index;
                        textColor = Color.WHITE;
                        NOTIFICATION_NAME = "NOTIFY_ENHANCE";
                        System.out.println(imagesList);
                        System.out.println(NOTIFICATION_NAME);
                        break;
                    case 1:
                        randomImage = index;
                        textColor = Color.WHITE;
                        NOTIFICATION_NAME = "NOTIFY_CARTOON";
                        System.out.println(imagesList);
                        System.out.println(NOTIFICATION_NAME);
                        break;
                    case 2:
                        randomImage = index;
                        textColor = Color.BLACK;
                        NOTIFICATION_NAME = "NOTIFY_DESCRATCH";
                        System.out.println(imagesList);
                        System.out.println(NOTIFICATION_NAME);
                        break;
                    case 3:
                        randomImage = index;
                        textColor = Color.WHITE;
                        NOTIFICATION_NAME = "NOTIFY_COLORIZE";
                        System.out.println(imagesList);
                        System.out.println(NOTIFICATION_NAME);
                        break;
                    case 4:
                        randomImage = index;
                        textColor = Color.BLACK;
                        NOTIFICATION_NAME = "NOTIFY_CHANGE_BG";
                        System.out.println(imagesList);
                        System.out.println(NOTIFICATION_NAME);
                        break;

                }
                shuffle = daysList.get(index);
                System.out.println(shuffle);
                randomImages = imagesList.get(randomImage);
            }
        } else {
            Toast.makeText(context, "Nooo", Toast.LENGTH_SHORT).show();
        }

        Intent tooSplash = new Intent(context, SplashActivity.class);
        intent.putExtra("Notification", "NotificationDetails");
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
        managerCompat.notify(number, builder.build());
        try {
            TimeUnit.MILLISECONDS.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
