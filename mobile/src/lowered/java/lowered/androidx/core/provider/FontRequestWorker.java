package lowered.androidx.core.provider;

/** FontRequestWorker.java (androidx.core.provider.FontRequestWorker) */
public final class FontRequestWorker {
    /** Ljava/util/concurrent/ExecutorService; */
    public static Object DEFAULT_EXECUTOR_SERVICE;
    /** Ljava/lang/Object; */
    public static Object LOCK;
    /** Landroidx/collection/SimpleArrayMap; */
    public static Object PENDING_REPLIES;
    /** Landroidx/collection/LruCache; */
    public static Object sTypefaceCache;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = api.androidx.collection.LruCache.$allocate();
        i1 = 16;
        ((api.androidx.collection.LruCache) o0).$init(i1);
        api.androidx.core.provider.FontRequestWorker.sTypefaceCache = o0;
        i0 = 10;
        i1 = 10000;
        o2 = "fonts-androidx";
        o0 = api.androidx.core.provider.RequestExecutor.createDefaultExecutor(o2, i0, i1);
        api.androidx.core.provider.FontRequestWorker.DEFAULT_EXECUTOR_SERVICE = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.core.provider.FontRequestWorker.LOCK = o0;
        o0 = api.androidx.collection.SimpleArrayMap.$allocate();
        ((api.androidx.collection.SimpleArrayMap) o0).$init();
        api.androidx.core.provider.FontRequestWorker.PENDING_REPLIES = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createCacheId(Landroidx/core/provider/FontRequest;I)Ljava/lang/String; */
    public static Object createCacheId(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        arg1 = ((api.androidx.core.provider.FontRequest) arg1).getId();
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "-";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** getFontFamilyResultStatus(Landroidx/core/provider/FontsContractCompat$FontFamilyResult;)I */
    public static int getFontFamilyResultStatus(Object arg1) throws Throwable {
        Object o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.provider.FontsContractCompat$FontFamilyResult) arg1).getStatusCode();
                    i1 = -3;
                    i2 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    iA0 = ((api.androidx.core.provider.FontsContractCompat$FontFamilyResult) arg1).getStatusCode();
                    if (iA0 == i2) { block = 3; continue; }
                case 2:
                    return i1;
                case 3:
                    iA0 = -2;
                    return iA0;
                case 4:
                    arg1 = ((api.androidx.core.provider.FontsContractCompat$FontFamilyResult) arg1).getFonts();
                    if (arg1 == null) { block = 15; continue; }
                case 5:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    block = 15; continue;
                case 7:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 8:
                    if (i3 >= i0) { block = 15; continue; }
                case 9:
                    o4 = ((Object[]) arg1)[i3];
                    i4 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o4).getResultCode();
                    if (i4 == 0) { block = 14; continue; }
                case 10:
                    if (i4 >= 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i1 = i4;
                case 13:
                    return i1;
                case 14:
                    i3 = i3 + 1;
                    block = 8; continue;
                case 15:
                    return i2;
            }
        }
    }

    /** getFontSync(Ljava/lang/String;Landroid/content/Context;Landroidx/core/provider/FontRequest;I)Landroidx/core/provider/FontRequestWorker$TypefaceResult; */
    public static Object getFontSync(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.provider.FontRequestWorker.sTypefaceCache;
                    o1 = ((api.androidx.collection.LruCache) o0).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.Typeface.class);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.provider.FontRequestWorker$TypefaceResult.$allocate();
                    ((api.androidx.core.provider.FontRequestWorker$TypefaceResult) arg1).$init(o1);
                    return arg1;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    try {
                        arg3 = api.androidx.core.provider.FontProvider.getFontFamilyResult(arg2, arg3, o1);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    i2 = api.androidx.core.provider.FontRequestWorker.getFontFamilyResultStatus(arg3);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.androidx.core.provider.FontRequestWorker$TypefaceResult.$allocate();
                    ((api.androidx.core.provider.FontRequestWorker$TypefaceResult) arg1).$init(i2);
                    return arg1;
                case 6:
                    arg3 = ((api.androidx.core.provider.FontsContractCompat$FontFamilyResult) arg3).getFonts();
                    arg2 = api.androidx.core.graphics.TypefaceCompat.createFromFontInfo(arg2, o1, arg3, arg4);
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    ((api.androidx.collection.LruCache) o0).put(arg1, arg2);
                    arg1 = api.androidx.core.provider.FontRequestWorker$TypefaceResult.$allocate();
                    ((api.androidx.core.provider.FontRequestWorker$TypefaceResult) arg1).$init(arg2);
                    return arg1;
                case 8:
                    arg1 = api.androidx.core.provider.FontRequestWorker$TypefaceResult.$allocate();
                    iA1 = -3;
                    ((api.androidx.core.provider.FontRequestWorker$TypefaceResult) arg1).$init(iA1);
                    return arg1;
                case 9:
                    arg1 = api.androidx.core.provider.FontRequestWorker$TypefaceResult.$allocate();
                    iA1 = -1;
                    ((api.androidx.core.provider.FontRequestWorker$TypefaceResult) arg1).$init(iA1);
                    return arg1;
            }
        }
    }

    /** requestFontAsync(Landroid/content/Context;Landroidx/core/provider/FontRequest;ILjava/util/concurrent/Executor;Landroidx/core/provider/CallbackWithHandler;)Landroid/graphics/Typeface; */
    public static Object requestFontAsync(Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.provider.FontRequestWorker.createCacheId(arg2, arg3);
                    o1 = api.androidx.core.provider.FontRequestWorker.sTypefaceCache;
                    o1 = ((api.androidx.collection.LruCache) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.Typeface.class);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.provider.FontRequestWorker$TypefaceResult.$allocate();
                    ((api.androidx.core.provider.FontRequestWorker$TypefaceResult) arg1).$init(o1);
                    ((api.androidx.core.provider.CallbackWithHandler) arg5).onTypefaceResult(arg1);
                    return o1;
                case 2:
                    o1 = api.androidx.core.provider.FontRequestWorker$2.$allocate();
                    ((api.androidx.core.provider.FontRequestWorker$2) o1).$init(arg5);
                    arg5 = api.androidx.core.provider.FontRequestWorker.LOCK;
                    bridge.Runtime.lock(arg5);
                case 3:
                    try {
                        o2 = api.androidx.core.provider.FontRequestWorker.PENDING_REPLIES;
                        o3 = ((api.androidx.collection.SimpleArrayMap) o2).get(o0);
                        o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                        i4 = 0;
                        o4 = null;
                        if (o3 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        ((api.java.util.ArrayList) o3).add(o1);
                        bridge.Runtime.unlock(arg5);
                        return o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o3 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o3).$init();
                        ((api.java.util.ArrayList) o3).add(o1);
                        ((api.androidx.collection.SimpleArrayMap) o2).put(o0, o3);
                        bridge.Runtime.unlock(arg5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    arg5 = api.androidx.core.provider.FontRequestWorker$3.$allocate();
                    ((api.androidx.core.provider.FontRequestWorker$3) arg5).$init(o0, arg1, arg2, arg3);
                    if (arg4 != null) { block = 9; continue; }
                case 8:
                    arg4 = api.androidx.core.provider.FontRequestWorker.DEFAULT_EXECUTOR_SERVICE;
                case 9:
                    arg1 = api.androidx.core.provider.FontRequestWorker$4.$allocate();
                    ((api.androidx.core.provider.FontRequestWorker$4) arg1).$init(o0);
                    api.androidx.core.provider.RequestExecutor.execute(arg4, arg5, arg1);
                    return o4;
                case 10:
                    try {
                        bridge.Runtime.unlock(arg5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    throw (Throwable) arg1;
            }
        }
    }

    /** requestFontSync(Landroid/content/Context;Landroidx/core/provider/FontRequest;Landroidx/core/provider/CallbackWithHandler;II)Landroid/graphics/Typeface; */
    public static Object requestFontSync(Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.provider.FontRequestWorker.createCacheId(arg2, arg4);
                    o1 = api.androidx.core.provider.FontRequestWorker.sTypefaceCache;
                    o1 = ((api.androidx.collection.LruCache) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.Typeface.class);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.core.provider.FontRequestWorker$TypefaceResult.$allocate();
                    ((api.androidx.core.provider.FontRequestWorker$TypefaceResult) arg1).$init(o1);
                    ((api.androidx.core.provider.CallbackWithHandler) arg3).onTypefaceResult(arg1);
                    return o1;
                case 2:
                    i1 = -1;
                    if (arg5 != i1) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.core.provider.FontRequestWorker.getFontSync(o0, arg1, arg2, arg4);
                    ((api.androidx.core.provider.CallbackWithHandler) arg3).onTypefaceResult(arg1);
                    arg1 = ((api.androidx.core.provider.FontRequestWorker$TypefaceResult) arg1).mTypeface;
                    return arg1;
                case 4:
                    o1 = api.androidx.core.provider.FontRequestWorker$1.$allocate();
                    ((api.androidx.core.provider.FontRequestWorker$1) o1).$init(o0, arg1, arg2, arg4);
                case 5:
                    try {
                        arg1 = api.androidx.core.provider.FontRequestWorker.DEFAULT_EXECUTOR_SERVICE;
                        arg1 = api.androidx.core.provider.RequestExecutor.submit(arg1, o1, arg5);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.core.provider.FontRequestWorker$TypefaceResult.class);
                        ((api.androidx.core.provider.CallbackWithHandler) arg3).onTypefaceResult(arg1);
                        arg1 = ((api.androidx.core.provider.FontRequestWorker$TypefaceResult) arg1).mTypeface;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.androidx.core.provider.FontRequestWorker$TypefaceResult.$allocate();
                    iA1 = -3;
                    ((api.androidx.core.provider.FontRequestWorker$TypefaceResult) arg1).$init(iA1);
                    ((api.androidx.core.provider.CallbackWithHandler) arg3).onTypefaceResult(arg1);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** resetTypefaceCache()V */
    public static void resetTypefaceCache() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.provider.FontRequestWorker.sTypefaceCache;
        ((api.androidx.collection.LruCache) o0).evictAll();
        return;
    }
}
