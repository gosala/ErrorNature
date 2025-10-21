# Keep Fragment classes and their members
-keep class androidx.fragment.app.Fragment { *; }

# Keep Fragment state classes and their members
-keep class androidx.fragment.app.FragmentState { *; }
-keep class androidx.fragment.app.FragmentManagerState { *; }
# Remove this line as androidx.fragment.app.FragmentStatePager doesn't exist
# -keep class androidx.fragment.app.FragmentStatePager { *; }
-keep class androidx.fragment.app.FragmentManagerImpl { *; }

# Keep Parcelable implementations used by Fragments
-keep class * implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator *;
}

# Keep Fragment tags used in FragmentTransactions
-keepclassmembers class * {
    @androidx.fragment.app.FragmentTransaction$* <fields>;
}


-assumenosideeffects class java.io.PrintStream {
    public void println(%);
    public void print(%);
}

# Keep methods related to Fragment lifecycle
-keepclassmembers class * {
    @androidx.fragment.app.* <methods>;
}

# Keep SavedState classes for Fragments
-keep class androidx.fragment.app.Fragment$SavedState { *; }

# Optimization options
-optimizationpasses 5
-dontusemixedcaseclassnames
-dontskipnonpubliclibraryclasses
-dontpreverify
-verbose

# Obfuscation options
-keepattributes *Annotation*

# Renaming options
-useuniqueclassmembernames
-flattenpackagehierarchy ''
-repackageclasses ''

# Remove all logs from the project
-assumenosideeffects class android.util.Log {
    public static *** d(...);
    public static *** e(...);
    public static *** i(...);
    public static *** v(...);
    public static *** w(...);
    public static *** wtf(...);
}

# Keep AndroidX classes and their members
-keep class androidx.** {
    *;
}
#-keep class pl.droidsonroids.gif.** { *; }


# Keep support library classes and their members
-keep class android.support.** {
    *;
}

# Keep no classes and members
-keep class * {}

-dontwarn android.support.design.**
-dontwarn com.androidquery.auth.**
-keep class android.support.design.** { *; }
-keep interface android.support.design.** { *; }
-keep public class android.support.design.R$* { *; }
-dontwarn com.google.android.gms.**
-keep class com.google.android.gms.**
-dontwarn okio.**
-keep class com.google.ads.**




# Remove commented lines
-optimizations !code/removelocomments

-keep class com.vihas.naturephotoeditor.nature.photo.frames.editor.SampleBootReceiver {
    <init>();
    <methods>;
}


# Keep FCM classes
-keep class com.google.firebase.messaging.** { *; }
-keep class com.google.firebase.iid.** { *; }






-keep class org.conscrypt.ConscryptHostnameVerifier.**


# Keep FCM service
-keepclassmembers class com.vihas.naturephotoeditor.nature.photo.frames.editor.MyFirebaseMessagingService {
  public void onMessageReceived(com.google.firebase.messaging.RemoteMessage);
}

# Keep any custom service extending FirebaseMessagingService
-keepclassmembers class com.vihas.naturephotoeditor.nature.photo.frames.editor.MyFirebaseMessagingService {
  public void onMessageReceived(com.google.firebase.messaging.RemoteMessage);
}

# Keep FCM analytics classes
-keep class com.google.android.gms.measurement.AppMeasurementReceiver { *; }
-keep class com.google.android.gms.measurement.AppMeasurementService { *; }



# Keep all classes and methods in the android.app package related to SharedPreferences
-keep class android.app.**SharedPreferencesImpl {
    *;
}

# Keep all classes and methods related to onSharedPreferenceChanged method in the specified package
-keepclassmembers class com.google.android.* {
    *;
}

# Keep all classes and methods related to MobileAds initialization
-keep class com.google.android.gms.ads.MobileAds {
    *;
}

# Keep all classes and methods related to your SplashActivity
-keep class com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity {
    *;
}

-keepclassmembers class com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity {
    *;
}


# Keep all classes related to SharedPreferences
-keep class android.content.SharedPreferences* {
    *;
}

# Keep all classes related to SharedPreferences.Editor
-keep class android.content.SharedPreferences$Editor {
    *;
}

# Keep all methods related to SharedPreferences
-keepclassmembers class android.content.SharedPreferences* {
    *;
}

# Keep all methods related to SharedPreferences.Editor
-keepclassmembers class android.content.SharedPreferences$Editor {
    *;
}


-keepclassmembers class **.R$* {
    public static <fields>;
}
-keep class **.R$*

# Keep BillingClient classes and methods
-keep class com.android.billingclient.** { *; }
# Keep InAppBillingService classes and methods
-keep class com.android.vending.billing.** { *; }
# Keep specific classes in your app package
-keep class com.vihas.naturephotoeditor.nature.photo.frames.editor.iap.** { *; }
-keep class com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity { *; }
# Keep Android core classes
-keep class android.** { *; }
# Keep other necessary classes and methods
-keep class * extends android.app.Activity { *; }
-keep class * extends android.app.Application { *; }
-keep class * extends android.app.Service { *; }
-keep class * extends android.content.BroadcastReceiver { *; }
-keep class * extends android.content.ContentProvider { *; }
# Keep native methods
-keepclasseswithmembernames class * {
    native <methods>;
}
# Keep classes that implement Parcelable
-keep class * implements android.os.Parcelable {
  public static final android.os.Parcelable$Creator *;
}

-keep class com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.** { *; }
-keep class com.vihas.naturephotoeditor.nature.photo.frames.editor.** extends android.content.BroadcastReceiver {
    *;
}


# Keep all classes and methods related to SharedPreferences
-keep class android.app.** { *; }
-keep class android.content.SharedPreferences* { *; }

# Keep all classes and methods related to MobileAds initialization
-keep class com.google.android.gms.ads.MobileAds {
    *;
}
# Keep all classes and methods related to FCM analytics
-keep class com.google.android.gms.measurement.AppMeasurementReceiver { *; }
-keep class com.google.android.gms.measurement.AppMeasurementService { *; }
# Keep classes for In-App Billing
-keep class com.android.billingclient.** { *; }
-keep class com.android.vending.billing.** { *; }
# Keep classes for face detection
-keep class com.google.android.gms.vision.** { *; }
-keep class com.google.firebase.ml.vision.** { *; }
# Keep classes for Glide
-keep class com.bumptech.glide.** { *; }
-keepclassmembers class * implements com.bumptech.glide.module.GlideModule {
  public void applyOptions(android.content.Context, com.bumptech.glide.GlideBuilder);
}
-keep public class * implements com.bumptech.glide.module.GlideModule {
  public void applyOptions(android.content.Context, com.bumptech.glide.GlideBuilder);
  public void registerComponents(android.content.Context, com.bumptech.glide.Glide, com.bumptech.glide.Registry);
}
# Keep classes for Firebase App Check
-keep class com.google.firebase.appcheck.** { *; }
# Keep classes for User Messaging Platform (UMP)
-keep class com.google.android.ump.** { *; }
# Keep AndroidX Navigation classes
-keep class androidx.navigation.** { *; }
-keep class androidx.navigation.fragment.** { *; }
-keep class androidx.navigation.ui.** { *; }



-keep class android.content.SharedPreferences {
    public *;
}

# Optimization and Obfuscation
-optimizations !code/simplification/arithmetic,!code/simplification/cast,!field/*,!class/merging/*
-allowaccessmodification
-keepattributes *Annotation*

# Preserve specific third-party libraries (add more as needed)
-keep class com.google.android.gms.** { *; }

# Ignore warnings about missing resources
-dontwarn android.**
-dontwarn androidx.**

# Keep Firebase Crashlytics classes
-keep class com.google.firebase.crashlytics.** { *; }

# Keep Firebase Core classes
-keep class com.google.firebase.** { *; }

# Keep Firebase Analytics classes
-keep class com.google.android.gms.measurement.** { *; }

# Keep Firebase Config classes
-keep class com.google.firebase.remoteconfig.** { *; }

# Keep Firebase Auth classes
-keep class com.google.firebase.auth.** { *; }

# Keep OkHttp classes
-keep class okhttp3.** { *; }

# Keep Android Image Cropper classes
-keep class com.theartofdev.edmodo.cropper.** { *; }


-keep class com.bytedance.sdk.** { *; }
# Please add these rules to your existing keep rules in order to suppress warnings.
# This is generated automatically by the Android Gradle plugin.
-dontwarn afu.org.checkerframework.checker.formatter.qual.ConversionCategory
-dontwarn afu.org.checkerframework.checker.formatter.qual.ReturnsFormat
-dontwarn afu.org.checkerframework.checker.nullness.qual.EnsuresNonNull
-dontwarn afu.org.checkerframework.checker.regex.qual.Regex
-dontwarn afu.org.checkerframework.dataflow.qual.Pure
-dontwarn afu.org.checkerframework.dataflow.qual.SideEffectFree
-dontwarn afu.org.checkerframework.framework.qual.EnsuresQualifierIf
-dontwarn afu.org.checkerframework.framework.qual.EnsuresQualifiersIf
-dontwarn java.beans.ConstructorProperties
-dontwarn java.beans.Transient
-dontwarn org.bouncycastle.jsse.BCSSLParameters
-dontwarn org.bouncycastle.jsse.BCSSLSocket
-dontwarn org.bouncycastle.jsse.provider.BouncyCastleJsseProvider
-dontwarn org.conscrypt.Conscrypt$Version
-dontwarn org.conscrypt.Conscrypt
-dontwarn org.conscrypt.ConscryptHostnameVerifier
-dontwarn org.openjsse.javax.net.ssl.SSLParameters
-dontwarn org.openjsse.javax.net.ssl.SSLSocket
-dontwarn org.openjsse.net.ssl.OpenJSSE