package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.successIds;

import android.app.ActivityOptions;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.No_Ads_Activity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.NotifyDialogActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.ProcessingActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.ResultActivity;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class MyFirebaseMessagingService extends FirebaseMessagingService {

    private static final String TAG = "MyFirebaseMsgService";
    private Handler mHandler;

    @Override
    public void onCreate() {
        super.onCreate();
        mHandler = new Handler(Looper.getMainLooper());
    }


    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        Log.d("messageReceived", "onMessageReceived()");

        if (remoteMessage.getData().size() > 0) {
            if (/* Check if data needs to be processed by long running job */ true) {
                // For long-running tasks (10 seconds or more) use WorkManager.
                scheduleJob();
            } else {
                // Handle message within 10 seconds
                handleNow();
            }

        }

        if (remoteMessage.getNotification() != null) {
            if (remoteMessage.getNotification().getBody() != null) {
                Log.d("messageReceived", "Notification received: " + remoteMessage.getNotification().getBody());
                String notificationBody = remoteMessage.getNotification().getBody();
                if (notificationBody.contains("Output_Image_Name")) {
                    handleNotification(notificationBody);

                   /* mHandler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            handleNotification(notificationBody);
                        }
                    }, 1*60000);*/


                } else {
                    sendNotification(notificationBody);
                }

            }
        }

        // Check if message contains a notification payload.
        /*if (remoteMessage.getNotification() != null) {
            Log.d(TAG, "Message Notification Body: " + remoteMessage.getNotification().getBody());
            String notificationBody = remoteMessage.getNotification().getBody();
            if (remoteMessage.getNotification().getBody() != null) {
                sendNotification(notificationBody);
            }
        }*/
    }

    @Override
    public void onNewToken(String token) {
        Log.d(TAG, "Refreshed token: " + token);
        sendRegistrationToServer(token);
    }

    private void scheduleJob() {
        OneTimeWorkRequest work = new OneTimeWorkRequest.Builder(MyWorker.class)
                .build();
        WorkManager.getInstance(this).beginWith(work).enqueue();
    }

    private void handleNow() {
        Log.d(TAG, "Short lived task is done.");
    }

    private void sendRegistrationToServer(String token) {
        // TODO: Implement this method to send token to your app server.
    }


    private void sendNotification(String messageBody) {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0 /* Request code */, intent,
                PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);

        Uri defaultSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
        NotificationCompat.Builder notificationBuilder =
                new NotificationCompat.Builder(this, "nature_frames_channel")
                        .setSmallIcon(R.mipmap.ic_launcher)
                        .setContentTitle("Nature Photo Frames")
                        .setContentText(messageBody)
                        .setAutoCancel(true)
                        .setSound(defaultSoundUri)
                        .setContentIntent(pendingIntent);

        NotificationManager notificationManager =
                (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        // Since android Oreo notification channel is needed.
        NotificationChannel channel = new NotificationChannel("nature_frames_channel",
                "Photo Editor",
                NotificationManager.IMPORTANCE_DEFAULT);
        notificationManager.createNotificationChannel(channel);

        notificationManager.notify(0 /* ID of notification */, notificationBuilder.build());
    }

    private void handleNotification(String message) {
        String[] parts = message.split(":");
        String imageName = parts[parts.length - 1].trim();
        if (message.contains("Aborted")) {
            Log.d("errorrCoddee", "yes");
            Intent abortedIntent = new Intent("aborted_notifications");
            abortedIntent.putExtra("image_name", imageName);
            LocalBroadcastManager.getInstance(this).sendBroadcast(abortedIntent);
            if (CommonMethods.getInstance() != null) {
                CommonMethods.getInstance().setFCMcome(false);
                CommonMethods.getInstance().setFCMnotCome(false);
                CommonMethods.getInstance().setResultscreenOpen(false);
            }
        } else {
            if (CloudDatabase.getFirebase() != null) {
                if ((CloudDatabase.getFirebase().getFaceSwapTookenUrl() != null)) {
                    if (!CloudDatabase.getFirebase().getFaceSwapTookenUrl().equals("")) {
                        String fullUrl = CloudDatabase.getFirebase().getFaceSwapTookenUrl() + imageName;
                        if (CommonMethods.getInstance() != null) {
                            CommonMethods.getInstance().setIdConfirmation(fullUrl);
                        }
                        try {
                            URL url = new URL(fullUrl);
                            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                            connection.setConnectTimeout(5000);
                            int responseCode = connection.getResponseCode();
                            if (responseCode == HttpURLConnection.HTTP_OK) {
                                InputStream input = connection.getInputStream();
                                if (CommonMethods.getInstance() != null) {
                                    CommonMethods.getInstance().setResultBitmap(BitmapFactory.decodeStream(input));
                                }
                            }
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        Log.d("messageReceived", "Image Name: " + imageName);
                        if (CommonMethods.getInstance() != null) {
                            if (CommonMethods.getInstance().isFCMcome()) {
                                CommonMethods.getInstance().setFCMcome(false);
                                CommonMethods.getInstance().setFCMnotCome(false);
                                CommonMethods.getInstance().setResultscreenOpen(false);
                                if (successIds != null) {
                                    successIds.add(imageName);
                                }
                                if (CloudDatabase.getFirebase().getFcmInternalDelayToNavigateResultScreen() != -1 && CloudDatabase.getFirebase().getFcmInternalDelayToNavigateResultScreen() > 0) {
                                    int fcmDelay = CloudDatabase.getFirebase().getFcmInternalDelayToNavigateResultScreen() * 1000;
                                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                                        int currentCount = CloudDatabase.getFirebase().getSuccessfullCounts();
                                        CloudDatabase.getFirebase().setSuccessfullCounts(currentCount + 1);
                                        Intent intent = new Intent(getApplicationContext(), ResultActivity.class);
                                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                                        startActivity(intent);
                                        if (ProcessingActivity.processingInstace != null) {
                                            ProcessingActivity.processingInstace.finish();
                                        }
                                    }, fcmDelay);
                                }
                            } else if (CommonMethods.getInstance().isResultscreenOpen()) {
                                CommonMethods.getInstance().setResultscreenOpen(false);
                                Log.d("fromlateee", "yes");
                                if (successIds != null) {
                                    successIds.add(imageName);
                                }
                                if (CloudDatabase.getFirebase().getFcmInternalDelayToNavigateResultScreen() != -1 && CloudDatabase.getFirebase().getFcmInternalDelayToNavigateResultScreen() > 0) {
                                    int fcmDelay = CloudDatabase.getFirebase().getFcmInternalDelayToNavigateResultScreen() * 1000;
                                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                                        int currentCount = CloudDatabase.getFirebase().getSuccessfullCounts();
                                        CloudDatabase.getFirebase().setSuccessfullCounts(currentCount + 1);
                                        Intent intent = new Intent(getApplicationContext(), ResultActivity.class);
                                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                                        startActivity(intent);
                                        if (ProcessingActivity.processingInstace != null) {
                                            ProcessingActivity.processingInstace.finish();
                                        }
                                    }, fcmDelay);
                                }
                            } else {
                                if (successIds != null) {
                                    if (!successIds.contains(imageName)) {
                                        Intent intent = new Intent(getApplicationContext(), NotifyDialogActivity.class);
                                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                                        startActivity(intent);
                                        if (ProcessingActivity.processingInstace != null) {
                                            ProcessingActivity.processingInstace.finish();
                                        }
                                    }
                                }
                            }
                        }

                    }
                }
            }
        }
    }
}
