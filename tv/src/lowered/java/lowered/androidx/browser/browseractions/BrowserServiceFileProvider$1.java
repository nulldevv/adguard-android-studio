package lowered.androidx.browser.browseractions;

/** BrowserServiceFileProvider.java (androidx.browser.browseractions.BrowserServiceFileProvider$1) */
public final class BrowserServiceFileProvider$1 {
    /** Landroid/content/ContentResolver; */
    public Object val$resolver;
    /** Landroidx/concurrent/futures/ResolvableFuture; */
    public Object val$result;
    /** Landroid/net/Uri; */
    public Object val$uri;

    /** <init>(Landroid/content/ContentResolver;Landroid/net/Uri;Landroidx/concurrent/futures/ResolvableFuture;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.browser.browseractions.BrowserServiceFileProvider$1) self).val$resolver = arg1;
        ((api.androidx.browser.browseractions.BrowserServiceFileProvider$1) self).val$uri = arg2;
        ((api.androidx.browser.browseractions.BrowserServiceFileProvider$1) self).val$result = arg3;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$1) self).val$resolver;
                        o1 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$1) self).val$uri;
                        o2 = "r";
                        o0 = ((api.android.content.ContentResolver) o0).openFileDescriptor(o1, o2);
                        if (o0 != null) { block = 3; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$1) self).val$result;
                        o1 = api.java.io.FileNotFoundException.$allocate();
                        ((api.java.io.FileNotFoundException) o1).$init();
                        ((api.androidx.concurrent.futures.ResolvableFuture) o0).setException(o1);
                        return;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.android.os.ParcelFileDescriptor) o0).getFileDescriptor();
                        o1 = api.android.graphics.BitmapFactory.decodeFileDescriptor(o1);
                        ((api.android.os.ParcelFileDescriptor) o0).close();
                        if (o1 != null) { block = 5; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$1) self).val$result;
                        o1 = api.java.io.IOException.$allocate();
                        o2 = "File could not be decoded.";
                        ((api.java.io.IOException) o1).$init(o2);
                        ((api.androidx.concurrent.futures.ResolvableFuture) o0).setException(o1);
                        return;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$1) self).val$result;
                        ((api.androidx.concurrent.futures.ResolvableFuture) o0).set(o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o1 = ((api.androidx.browser.browseractions.BrowserServiceFileProvider$1) self).val$result;
                    ((api.androidx.concurrent.futures.ResolvableFuture) o1).setException(o0);
                case 8:
                    return;
            }
        }
    }
}
