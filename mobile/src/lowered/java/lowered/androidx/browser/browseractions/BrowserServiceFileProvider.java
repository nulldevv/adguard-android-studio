package lowered.androidx.browser.browseractions;

/** BrowserServiceFileProvider.java (androidx.browser.browseractions.BrowserServiceFileProvider) */
public final class BrowserServiceFileProvider {
    public static final String AUTHORITY_SUFFIX = ".image_provider";
    public static final String CLIP_DATA_LABEL = "image_provider_uris";
    public static final String CONTENT_SCHEME = "content";
    public static final String FILE_EXTENSION = ".png";
    public static final String FILE_SUB_DIR = "image_provider";
    public static final String FILE_SUB_DIR_NAME = "image_provider_images/";
    public static final String LAST_CLEANUP_TIME_KEY = "last_cleanup_time";
    public static final String TAG = "BrowserServiceFP";
    /** Ljava/lang/Object; */
    public static Object sFileCleanupLock;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.browser.browseractions.BrowserServiceFileProvider.sFileCleanupLock = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.core.content.FileProvider) self).$init();
        return;
    }

    /** generateUri(Landroid/content/Context;Ljava/lang/String;)Landroid/net/Uri; */
    public static Object generateUri(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "image_provider_images/";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg2 = ".png";
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg2 = ((api.java.lang.StringBuilder) o0).$toString();
        o0 = api.android.net.Uri$Builder.$allocate();
        ((api.android.net.Uri$Builder) o0).$init();
        o1 = "content";
        o0 = ((api.android.net.Uri$Builder) o0).scheme(o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        arg1 = ((api.android.content.Context) arg1).getPackageName();
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ".image_provider";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        arg1 = ((api.android.net.Uri$Builder) o0).authority(arg1);
        arg1 = ((api.android.net.Uri$Builder) arg1).path(arg2);
        arg1 = ((api.android.net.Uri$Builder) arg1).build();
        return arg1;
    }

    /** grantReadPermission(Landroid/content/Intent;Ljava/util/List;Landroid/content/Context;)V */
    public static void grantReadPermission(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).size();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg3 = ((api.android.content.Context) arg3).getContentResolver();
                    i0 = 1;
                    ((api.android.content.Intent) arg1).addFlags(i0);
                    i1 = 0;
                    o1 = null;
                    o1 = ((api.java.util.List) arg2).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.android.net.Uri.class);
                    o2 = "image_provider_uris";
                    arg3 = api.android.content.ClipData.newUri(arg3, o2, o1);
                case 4:
                    i1 = ((api.java.util.List) arg2).size();
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    o1 = api.android.content.ClipData$Item.$allocate();
                    o2 = ((api.java.util.List) arg2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.android.net.Uri.class);
                    ((api.android.content.ClipData$Item) o1).$init(o2);
                    ((api.android.content.ClipData) arg3).addItem(o1);
                    i0 = i0 + 1;
                    block = 4; continue;
                case 6:
                    ((api.android.content.Intent) arg1).setClipData(arg3);
                case 7:
                    return;
            }
        }
    }

    /** loadBitmap(Landroid/content/ContentResolver;Landroid/net/Uri;)La6/a; */
    public static Object loadBitmap(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.androidx.concurrent.futures.ResolvableFuture.create();
        o1 = api.android.os.AsyncTask.THREAD_POOL_EXECUTOR;
        o2 = api.androidx.browser.browseractions.BrowserServiceFileProvider$1.$allocate();
        ((api.androidx.browser.browseractions.BrowserServiceFileProvider$1) o2).$init(arg1, arg2, o0);
        ((api.java.util.concurrent.Executor) o1).execute(o2);
        return o0;
    }

    /** saveBitmap(Landroid/content/Context;Landroid/graphics/Bitmap;Ljava/lang/String;I)Landroidx/concurrent/futures/ResolvableFuture; */
    public static Object saveBitmap(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA3 = null;
        int iA1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg3 = "_";
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg3 = api.java.lang.Integer.$toString(arg4);
        ((api.java.lang.StringBuilder) o0).append(arg3);
        o3 = ((api.java.lang.StringBuilder) o0).$toString();
        o5 = api.androidx.browser.browseractions.BrowserServiceFileProvider.generateUri(arg1, o3);
        arg3 = api.androidx.concurrent.futures.ResolvableFuture.create();
        oA3 = api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask.$allocate();
        o1 = oA3;
        o2 = arg1;
        o4 = arg2;
        o6 = arg3;
        ((api.androidx.browser.browseractions.BrowserServiceFileProvider$FileSaveTask) o1).$init(o2, o3, o4, o5, o6);
        arg1 = api.android.os.AsyncTask.THREAD_POOL_EXECUTOR;
        iA1 = 0;
        arg2 = null;
        arg2 = new api.java.lang.String[iA1];
        ((api.android.os.AsyncTask) oA3).executeOnExecutor(arg1, arg2);
        return arg3;
    }
}
