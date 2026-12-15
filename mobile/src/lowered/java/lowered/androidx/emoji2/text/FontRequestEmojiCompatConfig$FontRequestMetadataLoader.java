package lowered.androidx.emoji2.text;

/** FontRequestEmojiCompatConfig.java (androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) */
public final class FontRequestEmojiCompatConfig$FontRequestMetadataLoader {
    public static final String S_TRACE_BUILD_TYPEFACE = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface";
    /** Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoaderCallback; */
    public Object mCallback;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Ljava/util/concurrent/Executor; */
    public Object mExecutor;
    /** Landroidx/emoji2/text/FontRequestEmojiCompatConfig$FontProviderHelper; */
    public Object mFontProviderHelper;
    /** Ljava/lang/Object; */
    public Object mLock;
    /** Landroid/os/Handler; */
    public Object mMainHandler;
    /** Ljava/lang/Runnable; */
    public Object mMainHandlerLoadCallback;
    /** Ljava/util/concurrent/ThreadPoolExecutor; */
    public Object mMyThreadPoolExecutor;
    /** Landroid/database/ContentObserver; */
    public Object mObserver;
    /** Landroidx/core/provider/FontRequest; */
    public Object mRequest;
    /** Landroidx/emoji2/text/FontRequestEmojiCompatConfig$RetryPolicy; */
    public Object mRetryPolicy;

    /** <init>(Landroid/content/Context;Landroidx/core/provider/FontRequest;Landroidx/emoji2/text/FontRequestEmojiCompatConfig$FontProviderHelper;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mLock = o0;
        o0 = "Context cannot be null";
        api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
        o0 = "FontRequest cannot be null";
        api.androidx.core.util.Preconditions.checkNotNull(arg2, o0);
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mContext = arg1;
        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mRequest = arg2;
        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mFontProviderHelper = arg3;
        return;
    }

    /** cleanUp()V */
    public static void cleanUp(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mLock;
                    bridge.Runtime.lock(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mCallback = o1;
                        o2 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mObserver;
                        if (o2 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o3 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mFontProviderHelper;
                        o4 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mContext;
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper) o3).unregisterObserver(o4, o2);
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mObserver = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mMainHandler;
                        if (o2 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o3 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mMainHandlerLoadCallback;
                        ((api.android.os.Handler) o2).removeCallbacks(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mMainHandler = o1;
                        o2 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mMyThreadPoolExecutor;
                        if (o2 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        ((api.java.util.concurrent.ThreadPoolExecutor) o2).shutdown();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mExecutor = o1;
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mMyThreadPoolExecutor = o1;
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    throw (Throwable) o1;
            }
        }
    }

    /** retrieveFontInfo()Landroidx/core/provider/FontsContractCompat$FontInfo; */
    public static Object retrieveFontInfo(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mFontProviderHelper;
                        o1 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mContext;
                        o2 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mRequest;
                        o0 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper) o0).fetchFonts(o1, o2);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 1:
                    i1 = ((api.androidx.core.provider.FontsContractCompat$FontFamilyResult) o0).getStatusCode();
                    if (i1 != 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.core.provider.FontsContractCompat$FontFamilyResult) o0).getFonts();
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    return o0;
                case 5:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "fetchFonts failed (empty result)";
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "fetchFonts failed (";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    i0 = ((api.androidx.core.provider.FontsContractCompat$FontFamilyResult) o0).getStatusCode();
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    o0 = ")";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.RuntimeException) o1).$init(o0);
                    throw (Throwable) o1;
                case 7:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    o2 = "provider not found";
                    ((api.java.lang.RuntimeException) o1).$init(o2, o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** scheduleRetry(Landroid/net/Uri;J)V */
    public static void scheduleRetry(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mMainHandler;
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = api.androidx.emoji2.text.ConcurrencyHelpers.mainHandlerAsync();
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mMainHandler = o1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mObserver;
                        if (o2 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o2 = api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$1.$allocate();
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader$1) o2).$init(self, o1);
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mObserver = o2;
                        o3 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mFontProviderHelper;
                        o4 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mContext;
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper) o3).registerObserver(o4, arg1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        arg1 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mMainHandlerLoadCallback;
                        if (arg1 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        arg1 = api.androidx.emoji2.text.e.$allocate();
                        ((api.androidx.emoji2.text.e) arg1).$init(self);
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mMainHandlerLoadCallback = arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mMainHandlerLoadCallback;
                        ((api.android.os.Handler) o1).postDelayed(arg1, arg2);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
            }
        }
    }

    /** createMetadata()V */
    public static void createMetadata(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        long l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mCallback;
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 41; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o0 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).retrieveFontInfo();
                        i1 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o0).getResultCode();
                        i2 = 2;
                        if (i1 != i2) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mLock;
                        bridge.Runtime.lock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 7:
                    try {
                        o3 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mRetryPolicy;
                        if (o3 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        l3 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$RetryPolicy) o3).getRetryDelay();
                        l5 = 0L;
                        i5 = Long.compare(l3, l5);
                        if (i5 < 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o0).getUri();
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).scheduleRetry(o0, l3);
                        bridge.Runtime.unlock(o2);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o0 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        bridge.Runtime.unlock(o2);
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    try {
                        bridge.Runtime.unlock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 13:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 14:
                    o0 = caughtError;
                    block = 32; continue;
                case 15:
                    if (i1 != 0) { block = 31; continue; }
                case 16:
                    try {
                        o1 = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface";
                        api.androidx.core.os.TraceCompat.beginSection(o1);
                        o1 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mFontProviderHelper;
                        o2 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mContext;
                        o1 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontProviderHelper) o1).buildTypeface(o2, o0);
                        o2 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mContext;
                        o0 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o0).getUri();
                        i3 = 0;
                        o3 = null;
                        o0 = api.androidx.core.graphics.TypefaceCompatUtil.mmap(o2, o3, o0);
                        if (o0 == null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 17:
                    try {
                        if (o1 == null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 18:
                    try {
                        o0 = api.androidx.emoji2.text.MetadataRepo.create(o1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 19:
                    try {
                        api.androidx.core.os.TraceCompat.endSection();
                        o1 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mLock;
                        bridge.Runtime.lock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 20:
                    try {
                        o2 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mCallback;
                        if (o2 == null) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    try {
                        ((api.androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback) o2).onLoaded(o0);
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 22:
                    try {
                        o0 = caughtError;
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 23:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 24:
                    try {
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).cleanUp();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 25:
                    block = 38; continue;
                case 26:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 27:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 28:
                    o0 = caughtError;
                    block = 30; continue;
                case 29:
                    try {
                        o0 = api.java.lang.RuntimeException.$allocate();
                        o1 = "Unable to open file.";
                        ((api.java.lang.RuntimeException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 28; continue;
                    }
                case 30:
                    try {
                        api.androidx.core.os.TraceCompat.endSection();
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 31:
                    try {
                        o0 = api.java.lang.RuntimeException.$allocate();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "fetchFonts result is not OK. (";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(i1);
                        o1 = ")";
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.java.lang.RuntimeException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 32:
                    o1 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mLock;
                    bridge.Runtime.lock(o1);
                case 33:
                    try {
                        o2 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mCallback;
                        if (o2 == null) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 34:
                    try {
                        ((api.androidx.emoji2.text.EmojiCompat$MetadataRepoLoaderCallback) o2).onFailed(o0);
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 35:
                    try {
                        o0 = caughtError;
                        block = 39; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 36:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 37:
                    ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).cleanUp();
                case 38:
                    return;
                case 39:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 35; continue;
                    }
                case 40:
                    throw (Throwable) o0;
                case 41:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 42:
                    throw (Throwable) o1;
            }
        }
    }

    /** load(Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoaderCallback;)V */
    public static void load(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "LoaderCallback cannot be null";
                    api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
                    o0 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mCallback = arg1;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).loadInternal();
                    return;
                case 3:
                    arg1 = caughtError;
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    throw (Throwable) arg1;
            }
        }
    }

    /** loadInternal()V */
    public static void loadInternal(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mCallback;
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mExecutor;
                        if (o1 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = "emojiCompat";
                        o1 = api.androidx.emoji2.text.ConcurrencyHelpers.createBackgroundPriorityExecutor(o1);
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mMyThreadPoolExecutor = o1;
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mExecutor = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mExecutor;
                        o2 = api.androidx.emoji2.text.d.$allocate();
                        ((api.androidx.emoji2.text.d) o2).$init(self);
                        ((api.java.util.concurrent.Executor) o1).execute(o2);
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    throw (Throwable) o1;
            }
        }
    }

    /** setExecutor(Ljava/util/concurrent/Executor;)V */
    public static void setExecutor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mExecutor = arg1;
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }

    /** setRetryPolicy(Landroidx/emoji2/text/FontRequestEmojiCompatConfig$RetryPolicy;)V */
    public static void setRetryPolicy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.androidx.emoji2.text.FontRequestEmojiCompatConfig$FontRequestMetadataLoader) self).mRetryPolicy = arg1;
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) arg1;
            }
        }
    }
}
