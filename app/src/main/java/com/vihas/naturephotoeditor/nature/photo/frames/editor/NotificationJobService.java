package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.TaskStackBuilder;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Build;
import android.os.PersistableBundle;

import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

@RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
public class NotificationJobService extends JobService {

    private static final int JOB_ID = 0;

    @Override
    public boolean onStartJob(JobParameters jobParameters) {

        Intent intent = new Intent(getApplicationContext(), SplashActivity.class);
        String firstTime = jobParameters.getExtras().getString("first");
        int notify_time = 1000*60*60*24;

        //Schedule notifications for every 24 hours.

            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {

                Date today = new Date();
                SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss a");
                String dateToStr = format.format(today);
                System.out.println(dateToStr);

                SharedPreferences prefs = getSharedPreferences("Notifications_Frame", MODE_PRIVATE);
                String startServ = prefs.getString("LAST_OPENED", "");

               /* DateFormat df = DateFormat.getInstance();
                Date date1 = null;
                Date date2 = null;
                try {
                    if (startServ != null) {
                        date2 = format.parse(startServ);
                    }
                    date1 = format.parse(dateToStr);
                } catch (ParseException e) {
                    e.printStackTrace();
                }
                long difference = 0;
                if (date1 != null && date2 != null) {
                        difference = date1.getTime() - date2.getTime();
                }
                int days = (int) (difference / (1000*60*60*24));
                int hours = (int) ((difference - (1000*60*60*24*days)) / (1000*60*60));
                int min = (int) (difference - (1000*60*60*24*days) - (1000*60*60*hours)) / (1000*60);

                String diffHours = df.format(hours);
                System.out.println( diffHours+"DIFFH");

                if(hours<=24){
                    notify_time = 1000*60*60*24;
                }else if(hours<=48){
                    notify_time = 1000*60*60*48;
                }else if(hours<=96){
                    notify_time = 1000*60*60*96;
                }else {
                    notify_time = 1000*60*60*168;
                }*/


                Calendar c = Calendar.getInstance();
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String reg_date = df.format(c.getTime());
                long old = c.getTimeInMillis();
                c.add(Calendar.DATE, 0);  // number of days to add
                c.set(Calendar.HOUR_OF_DAY, 0);
                c.set(Calendar.MINUTE, 5);
                c.set(Calendar.SECOND, 0);
                String end_date = df.format(c.getTime());
                long newT = c.getTimeInMillis();

                JobScheduler mScheduler = (JobScheduler) getSystemService(JOB_SCHEDULER_SERVICE);
                ComponentName serviceName = new ComponentName(getPackageName(),
                        NotificationJobService.class.getName());
                JobInfo.Builder builder = new JobInfo.Builder(JOB_ID, serviceName);
                PersistableBundle bundle = new PersistableBundle();
                bundle.putString("first", "false");
                JobInfo myJobInfo = builder
//                        .setMinimumLatency(3600000)
                        .setMinimumLatency(newT-old)
                        .setRequiredNetworkType(JobInfo.NETWORK_TYPE_ANY)
                        .setExtras(bundle)
                        .build();
                mScheduler.schedule(myJobInfo);

                //Send Notification
                NotificationManager notificationManager = (NotificationManager) getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);
                Random random = new Random();
                int randomID = random.nextInt(9999 - 1000) + 1000;
                int notificationId = randomID;
                String channelId = "channel-205";
                String GROUP_KEY_WORK_EMAIL = "com.vihas.naturephotoeditor.nature.photo.frames.editor";
                String channelName = "Channel Name";
                int importance = NotificationManager.IMPORTANCE_HIGH;


                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    NotificationChannel mChannel = new NotificationChannel(
                            channelId, channelName, importance);
                    notificationManager.createNotificationChannel(mChannel);
                }

                NotificationCompat.Builder mBuilder =  new NotificationCompat.Builder(getApplicationContext(), channelId)
                            .setSmallIcon(R.mipmap.ic_launcher)
                            .setContentTitle("Photo Frames")
                            .setGroup(GROUP_KEY_WORK_EMAIL)
                            .setContentText("Hey, you want to make awesome photo frames try this!");
                    TaskStackBuilder stackBuilder = TaskStackBuilder.create(getApplicationContext());
                    stackBuilder.addNextIntent(intent);
                    PendingIntent resultPendingIntent = stackBuilder.getPendingIntent(
                            0,
                            PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT
                    );
                    mBuilder.setContentIntent(resultPendingIntent);
                    notificationManager.notify(random.nextInt(9999 - 1000) + 1000, mBuilder.build());
            }

        return false;
    }


    @Override
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}
