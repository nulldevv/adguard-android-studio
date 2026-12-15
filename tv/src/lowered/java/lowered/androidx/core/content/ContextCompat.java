package lowered.androidx.core.content;

/** ContextCompat.java (androidx.core.content.ContextCompat) */
public final class ContextCompat {
    public static final String DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION_SUFFIX = ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
    public static final int RECEIVER_EXPORTED = 2;
    public static final int RECEIVER_NOT_EXPORTED = 4;
    public static final int RECEIVER_VISIBLE_TO_INSTANT_APPS = 1;
    public static final String TAG = "ContextCompat";
    /** Ljava/lang/Object; */
    public static Object sSync;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.core.content.ContextCompat.sSync = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I */
    public static int checkSelfPermission(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "permission must be non-null";
                    api.androidx.core.util.ObjectsCompat.requireNonNull(arg2, o0);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 >= i1) { block = 6; continue; }
                case 1:
                    o0 = "android.permission.POST_NOTIFICATIONS";
                    i0 = api.android.text.TextUtils.$equals(o0, arg2);
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    arg1 = api.androidx.core.app.NotificationManagerCompat.from(arg1);
                    iA0 = ((api.androidx.core.app.NotificationManagerCompat) arg1).areNotificationsEnabled();
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = -1;
                case 5:
                    return iA0;
                case 6:
                    i0 = api.android.os.Process.myPid();
                    i1 = api.android.os.Process.myUid();
                    iA0 = ((api.android.content.Context) arg1).checkPermission(arg2, i0, i1);
                    return iA0;
            }
        }
    }

    /** createAttributionContext(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Context; */
    public static Object createAttributionContext(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.content.ContextCompat$Api30Impl.createAttributionContext(arg1, arg2);
                case 2:
                    return arg1;
            }
        }
    }

    /** createDeviceProtectedStorageContext(Landroid/content/Context;)Landroid/content/Context; */
    public static Object createDeviceProtectedStorageContext(Object arg1) throws Throwable {
        arg1 = api.androidx.core.content.ContextCompat$Api24Impl.createDeviceProtectedStorageContext(arg1);
        return arg1;
    }

    /** createFilesDir(Ljava/io/File;)Ljava/io/File; */
    public static Object createFilesDir(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.content.ContextCompat.sSync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.java.io.File) arg1).exists();
                        if (i1 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i1 = ((api.java.io.File) arg1).mkdirs();
                        if (i1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o1 = "ContextCompat";
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Unable to create files subdir ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o3 = ((api.java.io.File) arg1).getPath();
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.f(o1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    throw (Throwable) arg1;
            }
        }
    }

    /** getAttributionTag(Landroid/content/Context;)Ljava/lang/String; */
    public static Object getAttributionTag(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.content.ContextCompat$Api30Impl.getAttributionTag(arg1);
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getCodeCacheDir(Landroid/content/Context;)Ljava/io/File; */
    public static Object getCodeCacheDir(Object arg1) throws Throwable {
        arg1 = api.androidx.core.content.ContextCompat$Api21Impl.getCodeCacheDir(arg1);
        return arg1;
    }

    /** getColor(Landroid/content/Context;I)I */
    public static int getColor(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.content.ContextCompat$Api23Impl.getColor(arg1, arg2);
        return iA0;
    }

    /** getColorStateList(Landroid/content/Context;I)Landroid/content/res/ColorStateList; */
    public static Object getColorStateList(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.content.Context) arg1).getResources();
        arg1 = ((api.android.content.Context) arg1).getTheme();
        arg1 = api.androidx.core.content.res.ResourcesCompat.getColorStateList(o0, arg2, arg1);
        return arg1;
    }

    /** getContextForLanguage(Landroid/content/Context;)Landroid/content/Context; */
    public static Object getContextForLanguage(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.LocaleManagerCompat.getApplicationLocales(arg1);
                    i1 = api.android.os.Build$VERSION.SDK_INT;
                    i2 = 32;
                    if (i1 > i2) { block = 3; continue; }
                case 1:
                    i1 = ((api.androidx.core.os.LocaleListCompat) o0).isEmpty();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    o1 = api.android.content.res.Configuration.$allocate();
                    o2 = ((api.android.content.Context) arg1).getResources();
                    o2 = ((api.android.content.res.Resources) o2).getConfiguration();
                    ((api.android.content.res.Configuration) o1).$init(o2);
                    api.androidx.core.os.ConfigurationCompat.setLocales(o1, o0);
                    arg1 = ((api.android.content.Context) arg1).createConfigurationContext(o1);
                case 3:
                    return arg1;
            }
        }
    }

    /** getDataDir(Landroid/content/Context;)Ljava/io/File; */
    public static Object getDataDir(Object arg1) throws Throwable {
        arg1 = api.androidx.core.content.ContextCompat$Api24Impl.getDataDir(arg1);
        return arg1;
    }

    /** getDisplayOrDefault(Landroid/content/Context;)Landroid/view/Display; */
    public static Object getDisplayOrDefault(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.content.ContextCompat$Api30Impl.getDisplayOrDefault(arg1);
                    return arg1;
                case 2:
                    o0 = "window";
                    arg1 = ((api.android.content.Context) arg1).getSystemService(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.WindowManager.class);
                    arg1 = ((api.android.view.WindowManager) arg1).getDefaultDisplay();
                    return arg1;
            }
        }
    }

    /** getDrawable(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable; */
    public static Object getDrawable(Object arg1, int arg2) throws Throwable {
        arg1 = api.androidx.core.content.ContextCompat$Api21Impl.getDrawable(arg1, arg2);
        return arg1;
    }

    /** getExternalCacheDirs(Landroid/content/Context;)[Ljava/io/File; */
    public static Object getExternalCacheDirs(Object arg1) throws Throwable {
        arg1 = ((api.android.content.Context) arg1).getExternalCacheDirs();
        return arg1;
    }

    /** getExternalFilesDirs(Landroid/content/Context;Ljava/lang/String;)[Ljava/io/File; */
    public static Object getExternalFilesDirs(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.android.content.Context) arg1).getExternalFilesDirs(arg2);
        return arg1;
    }

    /** getMainExecutor(Landroid/content/Context;)Ljava/util/concurrent/Executor; */
    public static Object getMainExecutor(Object arg1) throws Throwable {
        arg1 = api.androidx.core.content.ContextCompat$Api28Impl.getMainExecutor(arg1);
        return arg1;
    }

    /** getNoBackupFilesDir(Landroid/content/Context;)Ljava/io/File; */
    public static Object getNoBackupFilesDir(Object arg1) throws Throwable {
        arg1 = api.androidx.core.content.ContextCompat$Api21Impl.getNoBackupFilesDir(arg1);
        return arg1;
    }

    /** getObbDirs(Landroid/content/Context;)[Ljava/io/File; */
    public static Object getObbDirs(Object arg1) throws Throwable {
        arg1 = ((api.android.content.Context) arg1).getObbDirs();
        return arg1;
    }

    /** getString(Landroid/content/Context;I)Ljava/lang/String; */
    public static Object getString(Object arg1, int arg2) throws Throwable {
        arg1 = api.androidx.core.content.ContextCompat.getContextForLanguage(arg1);
        arg1 = ((api.android.content.Context) arg1).getString(arg2);
        return arg1;
    }

    /** getSystemService(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object; */
    public static Object getSystemService(Object arg1, Object arg2) throws Throwable {
        arg1 = api.androidx.core.content.ContextCompat$Api23Impl.getSystemService(arg1, arg2);
        return arg1;
    }

    /** getSystemServiceName(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/String; */
    public static Object getSystemServiceName(Object arg1, Object arg2) throws Throwable {
        arg1 = api.androidx.core.content.ContextCompat$Api23Impl.getSystemServiceName(arg1, arg2);
        return arg1;
    }

    /** isDeviceProtectedStorage(Landroid/content/Context;)Z */
    public static int isDeviceProtectedStorage(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.content.ContextCompat$Api24Impl.isDeviceProtectedStorage(arg1);
        return iA0;
    }

    /** obtainAndCheckReceiverPermission(Landroid/content/Context;)Ljava/lang/String; */
    public static Object obtainAndCheckReceiverPermission(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.android.content.Context) arg1).getPackageName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    iA0 = api.androidx.core.content.PermissionChecker.checkSelfPermission(arg1, o0);
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Permission ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " is required by your application to receive broadcasts, please add it to your manifest";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent; */
    public static Object registerReceiver(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = arg1;
        o1 = arg2;
        o2 = arg3;
        i5 = arg4;
        arg1 = api.androidx.core.content.ContextCompat.registerReceiver(o0, o1, o2, o3, o4, i5);
        return arg1;
    }

    /** registerReceiver(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;I)Landroid/content/Intent; */
    public static Object registerReceiver$2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg6 & 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = arg6 & 4;
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Cannot specify both RECEIVER_VISIBLE_TO_INSTANT_APPS and RECEIVER_NOT_EXPORTED";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 4:
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg6 = arg6 | 2;
                case 6:
                    i5 = arg6;
                    arg6 = i5 & 2;
                    if (arg6 != 0) { block = 10; continue; }
                case 7:
                    i0 = i5 & 4;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    if (arg6 == 0) { block = 14; continue; }
                case 11:
                    arg6 = i5 & 4;
                    if (arg6 != 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 14:
                    arg6 = api.android.os.Build$VERSION.SDK_INT;
                    i0 = 33;
                    if (arg6 < i0) { block = 16; continue; }
                case 15:
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o4 = arg5;
                    arg1 = api.androidx.core.content.ContextCompat$Api33Impl.registerReceiver(o0, o1, o2, o3, o4, i5);
                    return arg1;
                case 16:
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o4 = arg5;
                    arg1 = api.androidx.core.content.ContextCompat$Api26Impl.registerReceiver(o0, o1, o2, o3, o4, i5);
                    return arg1;
            }
        }
    }

    /** startActivities(Landroid/content/Context;[Landroid/content/Intent;)Z */
    public static int startActivities(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        i0 = 0;
        o0 = null;
        iA0 = api.androidx.core.content.ContextCompat.startActivities(arg1, arg2, o0);
        return iA0;
    }

    /** startActivities(Landroid/content/Context;[Landroid/content/Intent;Landroid/os/Bundle;)Z */
    public static int startActivities$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        ((api.android.content.Context) arg1).startActivities(arg2, arg3);
        iA0 = 1;
        return iA0;
    }

    /** startActivity(Landroid/content/Context;Landroid/content/Intent;Landroid/os/Bundle;)V */
    public static void startActivity(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.android.content.Context) arg1).startActivity(arg2, arg3);
        return;
    }

    /** startForegroundService(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void startForegroundService(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.content.ContextCompat$Api26Impl.startForegroundService(arg1, arg2);
        return;
    }
}
