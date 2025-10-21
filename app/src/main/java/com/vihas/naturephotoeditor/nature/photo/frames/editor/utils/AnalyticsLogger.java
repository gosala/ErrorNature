package com.vihas.naturephotoeditor.nature.photo.frames.editor.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;

import com.google.firebase.analytics.FirebaseAnalytics;

import java.util.Collections;
import java.util.Map;

public class AnalyticsLogger {

    public static void logEvent(Context context, String eventName, Bundle params) {
        try {
            FirebaseAnalytics analytics = FirebaseAnalytics.getInstance(context);
            analytics.logEvent(eventName, params);
        } catch (Exception e) {
            Log.e("AnalyticsHelper", "Failed to log event: " + eventName, e);
        }
    }
}
