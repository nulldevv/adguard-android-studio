package lowered.androidx.browser.browseractions;

/** BrowserServiceFileProvider.java (androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) */
public final class BrowserServiceFileProvider$FileSaveTask {
    /** Landroid/content/Context; */
    public Object mAppContext;
    /** Landroid/graphics/Bitmap; */
    public Object mBitmap;
    /** Landroid/net/Uri; */
    public Object mFileUri;
    public String mFilename;
    /** Landroidx/concurrent/futures/ResolvableFuture; */
    public Object mResultFuture;

    /** <init>(Landroid/content/Context;Ljava/lang/String;Landroid/graphics/Bitmap;Landroid/net/Uri;Landroidx/concurrent/futures/ResolvableFuture;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.android.os.AsyncTask) self).$init();
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).mAppContext = arg1;
        ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).mFilename = arg2;
        ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).mBitmap = arg3;
        ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).mFileUri = arg4;
        ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).mResultFuture = arg5;
        return;
    }

    /** saveFileBlocking(Ljava/io/File;)V */
    public static void saveFileBlocking(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.util.AtomicFile.$allocate();
                    ((api.androidx.core.util.AtomicFile) o0).$init(arg1);
                case 1:
                    try {
                        arg1 = ((api.androidx.core.util.AtomicFile) o0).startWrite();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).mBitmap;
                        o2 = api.android.graphics.Bitmap$CompressFormat.PNG;
                        i3 = 100;
                        ((api.android.graphics.Bitmap) o1).compress(o2, i3, arg1);
                        ((api.java.io.FileOutputStream) arg1).close();
                        ((api.androidx.core.util.AtomicFile) o0).finishWrite(arg1);
                        o1 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).mResultFuture;
                        o2 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).mFileUri;
                        ((api.androidx.concurrent.futures.ResolvableFuture) o1).set(o2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 7; continue;
                case 4:
                    o1 = caughtError;
                    block = 6; continue;
                case 5:
                    o1 = caughtError;
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    ((api.androidx.core.util.AtomicFile) o0).failWrite(arg1);
                    arg1 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).mResultFuture;
                    ((api.androidx.concurrent.futures.ResolvableFuture) arg1).setException(o1);
                case 7:
                    return;
            }
        }
    }

    /** saveFileIfNeededBlocking()V */
    public static void saveFileIfNeededBlocking(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        long l3 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    o1 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).mAppContext;
                    o1 = ((api.android.content.Context) o1).getFilesDir();
                    o2 = "image_provider";
                    ((api.java.io.File) o0).$init(o1, o2);
                    o1 = api.androidx.browser.browseractions.BrowserServiceFileProvider.sFileCleanupLock;
                    bridge.Runtime.lock(o1);
                case 1:
                    try {
                        i2 = ((api.java.io.File) o0).exists();
                        if (i2 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i2 = ((api.java.io.File) o0).mkdir();
                        if (i2 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).mResultFuture;
                        o2 = api.java.io.IOException.$allocate();
                        o3 = "Could not create file directory.";
                        ((api.java.io.IOException) o2).$init(o3);
                        ((api.androidx.concurrent.futures.ResolvableFuture) o0).setException(o2);
                        bridge.Runtime.unlock(o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o2 = api.java.io.File.$allocate();
                        o3 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o3).$init();
                        o4 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).mFilename;
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o4 = ".png";
                        ((api.java.lang.StringBuilder) o3).append(o4);
                        o3 = ((api.java.lang.StringBuilder) o3).$toString();
                        ((api.java.io.File) o2).$init(o0, o3);
                        i0 = ((api.java.io.File) o2).exists();
                        if (i0 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).mResultFuture;
                        o3 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).mFileUri;
                        ((api.androidx.concurrent.futures.ResolvableFuture) o0).set(o3);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).saveFileBlocking(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        l3 = api.java.lang.System.currentTimeMillis();
                        ((api.java.io.File) o2).setLastModified(l3);
                        bridge.Runtime.unlock(o1);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    throw (Throwable) o0;
            }
        }
    }

    /** doInBackground([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object doInBackground(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String[].class);
        arg1 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).doInBackground(arg1);
        return arg1;
    }

    /** doInBackground([Ljava/lang/String;)Ljava/lang/Void; */
    public static Object doInBackground$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).saveFileIfNeededBlocking();
        iA1 = 0;
        arg1 = null;
        return arg1;
    }

    /** onPostExecute(Ljava/lang/Object;)V */
    public static void onPostExecute(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Void.class);
        ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).onPostExecute(arg1);
        return;
    }

    /** onPostExecute(Ljava/lang/Void;)V */
    public static void onPostExecute$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        arg1 = api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask.$allocate();
        o0 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) self).mAppContext;
        ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileCleanupTask) arg1).$init(o0);
        o0 = api.android.os.AsyncTask.SERIAL_EXECUTOR;
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.Void[i1];
        ((api.android.os.AsyncTask) arg1).executeOnExecutor(o0, o1);
        return;
    }
}
