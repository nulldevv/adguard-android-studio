package lowered.androidx.browser.browseractions;

/** BrowserServiceFileProvider.java (androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask) */
public final class BrowserServiceFileProvider$FileCleanupTask {
    public static long CLEANUP_REQUIRED_TIME_SPAN;
    public static long DELETION_FAILED_REATTEMPT_DURATION;
    public static long IMAGE_RETENTION_DURATION;
    /** Landroid/content/Context; */
    public Object mAppContext;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        long l0 = 0L, l1 = 0L, l3 = 0L;
        o0 = api.java.util.concurrent.TimeUnit.DAYS;
        l1 = 7L;
        l3 = ((api.java.util.concurrent.TimeUnit) o0).toMillis(l1);
        api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask.IMAGE_RETENTION_DURATION = l3;
        l1 = ((api.java.util.concurrent.TimeUnit) o0).toMillis(l1);
        api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask.CLEANUP_REQUIRED_TIME_SPAN = l1;
        l1 = 1L;
        l0 = ((api.java.util.concurrent.TimeUnit) o0).toMillis(l1);
        api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask.DELETION_FAILED_REATTEMPT_DURATION = l0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.android.os.AsyncTask) self).$init();
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask) self).mAppContext = arg1;
        return;
    }

    /** isImageFile(Ljava/io/File;)Z */
    public static int isImageFile(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        arg1 = ((api.java.io.File) arg1).getName();
        o0 = "..png";
        iA0 = ((api.java.lang.String) arg1).endsWith(o0);
        return iA0;
    }

    /** shouldCleanUp(Landroid/content/SharedPreferences;)Z */
    public static int shouldCleanUp(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "last_cleanup_time";
                    l1 = api.java.lang.System.currentTimeMillis();
                    l0 = ((api.android.content.SharedPreferences) arg1).getLong(o0, l1);
                    l2 = api.java.lang.System.currentTimeMillis();
                    l4 = api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask.CLEANUP_REQUIRED_TIME_SPAN;
                    l0 = l0 + l4;
                    iA0 = Long.compare(l2, l0);
                    if (iA0 <= 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** doInBackground([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object doInBackground(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Void[].class);
        arg1 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask) self).doInBackground(arg1);
        return arg1;
    }

    /** doInBackground([Ljava/lang/Void;)Ljava/lang/Void; */
    public static Object doInBackground$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0;
        long l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l10 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask) self).mAppContext;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask) self).mAppContext;
                    o1 = ((api.android.content.Context) o1).getPackageName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ".image_provider";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.android.content.Context) arg1).getSharedPreferences(o0, i1);
                    i0 = api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask.shouldCleanUp(arg1);
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    o0 = api.androidx.browser.browseractions.BrowserServiceFileProvider.sFileCleanupLock;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o3 = api.java.io.File.$allocate();
                        o4 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask) self).mAppContext;
                        o4 = ((api.android.content.Context) o4).getFilesDir();
                        o5 = "image_provider";
                        ((api.java.io.File) o3).$init(o4, o5);
                        i4 = ((api.java.io.File) o3).exists();
                        if (i4 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o3 = ((api.java.io.File) o3).listFiles();
                        l4 = api.java.lang.System.currentTimeMillis();
                        l6 = api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask.IMAGE_RETENTION_DURATION;
                        l4 = l4 - l6;
                        i6 = java.lang.reflect.Array.getLength(o3);
                        i7 = 1;
                        i8 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        if (i8 >= i6) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o9 = ((Object[]) o3)[i8];
                        i10 = api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask.isImageFile(o9);
                        if (i10 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        l10 = ((api.java.io.File) o9).lastModified();
                        i10 = Long.compare(l10, l4);
                        if (i10 >= 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        i10 = ((api.java.io.File) o9).delete();
                        if (i10 != 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        o7 = "BrowserServiceFP";
                        o10 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o10).$init();
                        o11 = "Fail to delete image: ";
                        ((api.java.lang.StringBuilder) o10).append(o11);
                        o9 = ((api.java.io.File) o9).getAbsoluteFile();
                        ((api.java.lang.StringBuilder) o10).append$2(o9);
                        o9 = ((api.java.lang.StringBuilder) o10).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.d(o7, o9);
                        i7 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        i8 = i8 + 1;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        if (i7 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        l3 = api.java.lang.System.currentTimeMillis();
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    try {
                        l3 = api.java.lang.System.currentTimeMillis();
                        l5 = api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask.CLEANUP_REQUIRED_TIME_SPAN;
                        l3 = l3 - l5;
                        l5 = api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask.DELETION_FAILED_REATTEMPT_DURATION;
                        l3 = l3 + l5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        arg1 = ((api.android.content.SharedPreferences) arg1).edit();
                        o1 = "last_cleanup_time";
                        ((api.android.content.SharedPreferences$Editor) arg1).putLong(o1, l3);
                        ((api.android.content.SharedPreferences$Editor) arg1).apply();
                        bridge.Runtime.unlock(o0);
                        return o2;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    throw (Throwable) arg1;
            }
        }
    }
}
