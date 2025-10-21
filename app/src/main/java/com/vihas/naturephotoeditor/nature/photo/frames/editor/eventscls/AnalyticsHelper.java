package com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.FirebaseCrashlytics;

public class AnalyticsHelper {

    private static FirebaseAnalytics firebaseAnalytics;

    public static void init(Context context) {
        firebaseAnalytics = FirebaseAnalytics.getInstance(context);
    }

    // Screen navigation
    public static void trackScreen(String screenName) {
        Bundle bundle = new Bundle();
        bundle.putString("screen_name", screenName);
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, bundle);
    }

    // Button clicks
    public static void trackClick(String elementId, String screenName) {
        Bundle bundle = new Bundle();
        bundle.putString("element_id", elementId);
        bundle.putString("screen_name", screenName);
        firebaseAnalytics.logEvent("click_event", bundle);
    }

    // Item selections (frames, filters, etc.)
    public static void trackSelection(String itemType, String itemId, String screenName) {
        Bundle bundle = new Bundle();
        bundle.putString("item_type", itemType);
        bundle.putString("item_id", itemId);
        bundle.putString("screen_name", screenName);
        firebaseAnalytics.logEvent("selection_event", bundle);
    }

    // App background/termination
    public static void trackAppBackgrounded(String lastScreen) {
        Bundle bundle = new Bundle();
        bundle.putString("last_screen", lastScreen);
        firebaseAnalytics.logEvent("app_backgrounded", bundle);
    }

    public static void trackAppTerminated(String lastScreen) {
        Bundle bundle = new Bundle();
        bundle.putString("last_screen", lastScreen);
        firebaseAnalytics.logEvent("app_terminated", bundle);
    }

    // Crash reporting
    public static void trackCrash(String lastScreen, Throwable exception) {
        Bundle bundle = new Bundle();
        bundle.putString("last_screen", lastScreen);
        bundle.putString("crash_reason", exception.getClass().getSimpleName());
        firebaseAnalytics.logEvent("app_crash", bundle);

        FirebaseCrashlytics.getInstance().recordException(exception);
    }
}
