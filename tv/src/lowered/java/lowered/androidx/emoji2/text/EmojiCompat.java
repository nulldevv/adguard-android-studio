package lowered.androidx.emoji2.text;

/** EmojiCompat.java (androidx.emoji2.text.EmojiCompat) */
public final class EmojiCompat {
    /** Ljava/lang/Object; */
    public static Object CONFIG_LOCK;
    public static final String EDITOR_INFO_METAVERSION_KEY = "android.support.text.emoji.emojiCompat_metadataVersion";
    public static final String EDITOR_INFO_REPLACE_ALL_KEY = "android.support.text.emoji.emojiCompat_replaceAll";
    public static final int EMOJI_COUNT_UNLIMITED = 2147483647;
    public static final int EMOJI_FALLBACK = 2;
    public static final int EMOJI_SUPPORTED = 1;
    public static final int EMOJI_UNSUPPORTED = 0;
    /** Ljava/lang/Object; */
    public static Object INSTANCE_LOCK;
    public static final int LOAD_STATE_DEFAULT = 3;
    public static final int LOAD_STATE_FAILED = 2;
    public static final int LOAD_STATE_LOADING = 0;
    public static final int LOAD_STATE_SUCCEEDED = 1;
    public static final int LOAD_STRATEGY_DEFAULT = 0;
    public static final int LOAD_STRATEGY_MANUAL = 1;
    public static final String NOT_INITIALIZED_ERROR_TEXT = "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.";
    public static final int REPLACE_STRATEGY_ALL = 1;
    public static final int REPLACE_STRATEGY_DEFAULT = 0;
    public static final int REPLACE_STRATEGY_NON_EXISTENT = 2;
    public static volatile boolean sHasDoneDefaultConfigLookup;
    /** Landroidx/emoji2/text/EmojiCompat; */
    public static volatile Object sInstance;
    /** [I */
    public int[] mEmojiAsDefaultStyleExceptions;
    public int mEmojiSpanIndicatorColor;
    public boolean mEmojiSpanIndicatorEnabled;
    /** Landroidx/emoji2/text/EmojiCompat$GlyphChecker; */
    public Object mGlyphChecker;
    /** Landroidx/emoji2/text/EmojiCompat$CompatInternal; */
    public Object mHelper;
    /** Ljava/util/Set; */
    public Object mInitCallbacks;
    /** Ljava/util/concurrent/locks/ReadWriteLock; */
    public Object mInitLock;
    public volatile int mLoadState;
    /** Landroid/os/Handler; */
    public Object mMainHandler;
    public int mMetadataLoadStrategy;
    /** Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoader; */
    public Object mMetadataLoader;
    public boolean mReplaceAll;
    /** Landroidx/emoji2/text/EmojiCompat$SpanFactory; */
    public Object mSpanFactory;
    public boolean mUseEmojiAsDefaultStyle;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.emoji2.text.EmojiCompat.INSTANCE_LOCK = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.emoji2.text.EmojiCompat.CONFIG_LOCK = o0;
        return;
    }

    /** <init>(Landroidx/emoji2/text/EmojiCompat$Config;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.concurrent.locks.ReentrantReadWriteLock.$allocate();
                    ((api.java.util.concurrent.locks.ReentrantReadWriteLock) o0).$init();
                    ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock = o0;
                    i0 = 3;
                    ((api.androidx.emoji2.text.EmojiCompat) self).mLoadState = i0;
                    i0 = ((api.androidx.emoji2.text.EmojiCompat$Config) arg1).mReplaceAll;
                    ((api.androidx.emoji2.text.EmojiCompat) self).mReplaceAll = i0;
                    i0 = ((api.androidx.emoji2.text.EmojiCompat$Config) arg1).mUseEmojiAsDefaultStyle;
                    ((api.androidx.emoji2.text.EmojiCompat) self).mUseEmojiAsDefaultStyle = i0;
                    o0 = ((api.androidx.emoji2.text.EmojiCompat$Config) arg1).mEmojiAsDefaultStyleExceptions;
                    ((api.androidx.emoji2.text.EmojiCompat) self).mEmojiAsDefaultStyleExceptions = o0;
                    i0 = ((api.androidx.emoji2.text.EmojiCompat$Config) arg1).mEmojiSpanIndicatorEnabled;
                    ((api.androidx.emoji2.text.EmojiCompat) self).mEmojiSpanIndicatorEnabled = i0;
                    i0 = ((api.androidx.emoji2.text.EmojiCompat$Config) arg1).mEmojiSpanIndicatorColor;
                    ((api.androidx.emoji2.text.EmojiCompat) self).mEmojiSpanIndicatorColor = i0;
                    o0 = ((api.androidx.emoji2.text.EmojiCompat$Config) arg1).mMetadataLoader;
                    ((api.androidx.emoji2.text.EmojiCompat) self).mMetadataLoader = o0;
                    i0 = ((api.androidx.emoji2.text.EmojiCompat$Config) arg1).mMetadataLoadStrategy;
                    ((api.androidx.emoji2.text.EmojiCompat) self).mMetadataLoadStrategy = i0;
                    o0 = ((api.androidx.emoji2.text.EmojiCompat$Config) arg1).mGlyphChecker;
                    ((api.androidx.emoji2.text.EmojiCompat) self).mGlyphChecker = o0;
                    o0 = api.android.os.Handler.$allocate();
                    o1 = api.android.os.Looper.getMainLooper();
                    ((api.android.os.Handler) o0).$init(o1);
                    ((api.androidx.emoji2.text.EmojiCompat) self).mMainHandler = o0;
                    o0 = api.androidx.collection.ArraySet.$allocate();
                    ((api.androidx.collection.ArraySet) o0).$init();
                    ((api.androidx.emoji2.text.EmojiCompat) self).mInitCallbacks = o0;
                    o1 = ((api.androidx.emoji2.text.EmojiCompat$Config) arg1).mSpanFactory;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = api.androidx.emoji2.text.EmojiCompat$DefaultSpanFactory.$allocate();
                    ((api.androidx.emoji2.text.EmojiCompat$DefaultSpanFactory) o1).$init();
                case 3:
                    ((api.androidx.emoji2.text.EmojiCompat) self).mSpanFactory = o1;
                    o1 = ((api.androidx.emoji2.text.EmojiCompat$Config) arg1).mInitCallbacks;
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i1 = ((api.java.util.Set) o1).isEmpty();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.emoji2.text.EmojiCompat$Config) arg1).mInitCallbacks;
                    ((api.java.util.Set) o0).addAll(arg1);
                case 6:
                    arg1 = api.androidx.emoji2.text.EmojiCompat$CompatInternal19.$allocate();
                    ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19) arg1).$init(self);
                    ((api.androidx.emoji2.text.EmojiCompat) self).mHelper = arg1;
                    ((api.androidx.emoji2.text.EmojiCompat) self).loadMetadata();
                    return;
            }
        }
    }

    /** access$000(Landroidx/emoji2/text/EmojiCompat;)Landroidx/emoji2/text/EmojiCompat$SpanFactory; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.androidx.emoji2.text.EmojiCompat) arg1).mSpanFactory;
        return arg1;
    }

    /** access$100(Landroidx/emoji2/text/EmojiCompat;)Landroidx/emoji2/text/EmojiCompat$GlyphChecker; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.androidx.emoji2.text.EmojiCompat) arg1).mGlyphChecker;
        return arg1;
    }

    /** get()Landroidx/emoji2/text/EmojiCompat; */
    public static Object get() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.EmojiCompat.INSTANCE_LOCK;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.emoji2.text.EmojiCompat.sInstance;
                        if (o1 == null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i2 = 1;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o3 = "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK\'s manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.";
                        api.androidx.core.util.Preconditions.checkState(i2, o3);
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    throw (Throwable) o1;
            }
        }
    }

    /** handleDeleteSurroundingText(Landroid/view/inputmethod/InputConnection;Landroid/text/Editable;IIZ)Z */
    public static int handleDeleteSurroundingText(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.emoji2.text.EmojiProcessor.handleDeleteSurroundingText(arg1, arg2, arg3, arg4, arg5);
        return iA0;
    }

    /** handleOnKeyDown(Landroid/text/Editable;ILandroid/view/KeyEvent;)Z */
    public static int handleOnKeyDown(Object arg1, int arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.emoji2.text.EmojiProcessor.handleOnKeyDown(arg1, arg2, arg3);
        return iA0;
    }

    /** init(Landroid/content/Context;)Landroidx/emoji2/text/EmojiCompat; */
    public static Object init(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.androidx.emoji2.text.EmojiCompat.init(arg1, o0);
        return arg1;
    }

    /** init(Landroid/content/Context;Landroidx/emoji2/text/DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory;)Landroidx/emoji2/text/EmojiCompat; */
    public static Object init$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.emoji2.text.EmojiCompat.sHasDoneDefaultConfigLookup;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.emoji2.text.EmojiCompat.sInstance;
                    return arg1;
                case 2:
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory.$allocate();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory) arg2).$init(o0);
                case 5:
                    arg1 = ((api.androidx.emoji2.text.DefaultEmojiCompatConfig$DefaultEmojiCompatConfigFactory) arg2).create(arg1);
                    arg2 = api.androidx.emoji2.text.EmojiCompat.CONFIG_LOCK;
                    bridge.Runtime.lock(arg2);
                case 6:
                    try {
                        i0 = api.androidx.emoji2.text.EmojiCompat.sHasDoneDefaultConfigLookup;
                        if (i0 != 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        if (arg1 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        api.androidx.emoji2.text.EmojiCompat.init(arg1);
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        iA0 = 1;
                        api.androidx.emoji2.text.EmojiCompat.sHasDoneDefaultConfigLookup = iA0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    try {
                        arg1 = api.androidx.emoji2.text.EmojiCompat.sInstance;
                        bridge.Runtime.unlock(arg2);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 12:
                    try {
                        bridge.Runtime.unlock(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 13:
                    throw (Throwable) arg1;
            }
        }
    }

    /** init(Landroidx/emoji2/text/EmojiCompat$Config;)Landroidx/emoji2/text/EmojiCompat; */
    public static Object init$3(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.EmojiCompat.sInstance;
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o1 = api.androidx.emoji2.text.EmojiCompat.INSTANCE_LOCK;
                    bridge.Runtime.lock(o1);
                case 2:
                    try {
                        o0 = api.androidx.emoji2.text.EmojiCompat.sInstance;
                        if (o0 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = api.androidx.emoji2.text.EmojiCompat.$allocate();
                        ((api.androidx.emoji2.text.EmojiCompat) o0).$init(arg1);
                        api.androidx.emoji2.text.EmojiCompat.sInstance = o0;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o1);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) arg1;
                case 8:
                    return o0;
            }
        }
    }

    /** isConfigured()Z */
    public static int isConfigured() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.EmojiCompat.sInstance;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isInitialized()Z */
    public static int isInitialized(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.EmojiCompat) self).getLoadState();
                    i1 = 1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** loadMetadata()V */
    public static void loadMetadata(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o0 = ((api.java.util.concurrent.locks.ReadWriteLock) o0).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        i0 = ((api.androidx.emoji2.text.EmojiCompat) self).mMetadataLoadStrategy;
                        if (i0 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        i0 = 0;
                        o0 = null;
                        ((api.androidx.emoji2.text.EmojiCompat) self).mLoadState = i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    block = 8; continue;
                case 5:
                    o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o0 = ((api.java.util.concurrent.locks.ReadWriteLock) o0).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    i0 = ((api.androidx.emoji2.text.EmojiCompat) self).getLoadState();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mHelper;
                    ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) o0).loadMetadata();
                case 7:
                    return;
                case 8:
                    o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o1 = ((api.java.util.concurrent.locks.ReadWriteLock) o1).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o1).unlock();
                    throw (Throwable) o0;
            }
        }
    }

    /** reset(Landroidx/emoji2/text/EmojiCompat$Config;)Landroidx/emoji2/text/EmojiCompat; */
    public static Object reset(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.EmojiCompat.INSTANCE_LOCK;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.emoji2.text.EmojiCompat.$allocate();
                        ((api.androidx.emoji2.text.EmojiCompat) o1).$init(arg1);
                        api.androidx.emoji2.text.EmojiCompat.sInstance = o1;
                        bridge.Runtime.unlock(o0);
                        return o1;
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

    /** reset(Landroidx/emoji2/text/EmojiCompat;)Landroidx/emoji2/text/EmojiCompat; */
    public static Object reset$2(Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.EmojiCompat.INSTANCE_LOCK;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        api.androidx.emoji2.text.EmojiCompat.sInstance = arg1;
                        arg1 = api.androidx.emoji2.text.EmojiCompat.sInstance;
                        bridge.Runtime.unlock(o0);
                        return arg1;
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

    /** skipDefaultConfigurationLookup(Z)V */
    public static void skipDefaultConfigurationLookup(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.EmojiCompat.CONFIG_LOCK;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        api.androidx.emoji2.text.EmojiCompat.sHasDoneDefaultConfigLookup = arg1;
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        oA0 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    throw (Throwable) oA0;
            }
        }
    }

    /** getAssetSignature()Ljava/lang/String; */
    public static Object getAssetSignature(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.EmojiCompat) self).isInitialized();
        o1 = "Not initialized yet";
        api.androidx.core.util.Preconditions.checkState(i0, o1);
        o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mHelper;
        o0 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) o0).getAssetSignature();
        return o0;
    }

    /** getEmojiEnd(Ljava/lang/CharSequence;I)I */
    public static int getEmojiEnd(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mHelper;
        iA1 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) o0).getEmojiEnd(arg1, arg2);
        return iA1;
    }

    /** getEmojiMatch(Ljava/lang/CharSequence;I)I */
    public static int getEmojiMatch(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.emoji2.text.EmojiCompat) self).isInitialized();
        o1 = "Not initialized yet";
        api.androidx.core.util.Preconditions.checkState(i0, o1);
        o0 = "sequence cannot be null";
        api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
        o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mHelper;
        iA1 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) o0).getEmojiMatch(arg1, arg2);
        return iA1;
    }

    /** getEmojiSpanIndicatorColor()I */
    public static int getEmojiSpanIndicatorColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.EmojiCompat) self).mEmojiSpanIndicatorColor;
        return i0;
    }

    /** getEmojiStart(Ljava/lang/CharSequence;I)I */
    public static int getEmojiStart(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mHelper;
        iA1 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) o0).getEmojiStart(arg1, arg2);
        return iA1;
    }

    /** getLoadState()I */
    public static int getLoadState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o0 = ((api.java.util.concurrent.locks.ReadWriteLock) o0).readLock();
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        i0 = ((api.androidx.emoji2.text.EmojiCompat) self).mLoadState;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o1 = ((api.java.util.concurrent.locks.ReadWriteLock) o1).readLock();
                    ((api.java.util.concurrent.locks.Lock) o1).unlock();
                    return i0;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o1 = ((api.java.util.concurrent.locks.ReadWriteLock) o1).readLock();
                    ((api.java.util.concurrent.locks.Lock) o1).unlock();
                    throw (Throwable) o0;
            }
        }
    }

    /** hasEmojiGlyph(Ljava/lang/CharSequence;)Z */
    public static int hasEmojiGlyph(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.emoji2.text.EmojiCompat) self).isInitialized();
        o1 = "Not initialized yet";
        api.androidx.core.util.Preconditions.checkState(i0, o1);
        o0 = "sequence cannot be null";
        api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
        o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mHelper;
        iA1 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) o0).hasEmojiGlyph(arg1);
        return iA1;
    }

    /** hasEmojiGlyph(Ljava/lang/CharSequence;I)Z */
    public static int hasEmojiGlyph$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.emoji2.text.EmojiCompat) self).isInitialized();
        o1 = "Not initialized yet";
        api.androidx.core.util.Preconditions.checkState(i0, o1);
        o0 = "sequence cannot be null";
        api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
        o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mHelper;
        iA1 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) o0).hasEmojiGlyph(arg1, arg2);
        return iA1;
    }

    /** isEmojiSpanIndicatorEnabled()Z */
    public static int isEmojiSpanIndicatorEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.EmojiCompat) self).mEmojiSpanIndicatorEnabled;
        return i0;
    }

    /** load()V */
    public static void load(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.EmojiCompat) self).mMetadataLoadStrategy;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i2 = i1;
                case 3:
                    o0 = "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading";
                    api.androidx.core.util.Preconditions.checkState(i2, o0);
                    i0 = ((api.androidx.emoji2.text.EmojiCompat) self).isInitialized();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o0 = ((api.java.util.concurrent.locks.ReadWriteLock) o0).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 6:
                    try {
                        i0 = ((api.androidx.emoji2.text.EmojiCompat) self).mLoadState;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o0 = ((api.java.util.concurrent.locks.ReadWriteLock) o0).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    return;
                case 9:
                    try {
                        ((api.androidx.emoji2.text.EmojiCompat) self).mLoadState = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o0 = ((api.java.util.concurrent.locks.ReadWriteLock) o0).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mHelper;
                    ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) o0).loadMetadata();
                    return;
                case 11:
                    o0 = caughtError;
                    o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o1 = ((api.java.util.concurrent.locks.ReadWriteLock) o1).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o1).unlock();
                    throw (Throwable) o0;
            }
        }
    }

    /** onMetadataLoadFailed(Ljava/lang/Throwable;)V */
    public static void onMetadataLoadFailed(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o1 = ((api.java.util.concurrent.locks.ReadWriteLock) o1).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o1).lock();
                    i1 = 2;
                case 1:
                    try {
                        ((api.androidx.emoji2.text.EmojiCompat) self).mLoadState = i1;
                        o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitCallbacks;
                        ((api.java.util.Collection) o0).addAll(o1);
                        o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitCallbacks;
                        ((api.java.util.Set) o1).clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o1 = ((api.java.util.concurrent.locks.ReadWriteLock) o1).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o1).unlock();
                    o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mMainHandler;
                    o2 = api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher.$allocate();
                    i3 = ((api.androidx.emoji2.text.EmojiCompat) self).mLoadState;
                    ((api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher) o2).$init(o0, i3, arg1);
                    ((api.android.os.Handler) o1).post(o2);
                    return;
                case 3:
                    arg1 = caughtError;
                    o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o0 = ((api.java.util.concurrent.locks.ReadWriteLock) o0).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) arg1;
            }
        }
    }

    /** onMetadataLoadSuccess()V */
    public static void onMetadataLoadSuccess(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o1 = ((api.java.util.concurrent.locks.ReadWriteLock) o1).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o1).lock();
                    i1 = 1;
                case 1:
                    try {
                        ((api.androidx.emoji2.text.EmojiCompat) self).mLoadState = i1;
                        o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitCallbacks;
                        ((api.java.util.Collection) o0).addAll(o1);
                        o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitCallbacks;
                        ((api.java.util.Set) o1).clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o1 = ((api.java.util.concurrent.locks.ReadWriteLock) o1).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o1).unlock();
                    o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mMainHandler;
                    o2 = api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher.$allocate();
                    i3 = ((api.androidx.emoji2.text.EmojiCompat) self).mLoadState;
                    ((api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher) o2).$init(o0, i3);
                    ((api.android.os.Handler) o1).post(o2);
                    return;
                case 3:
                    o0 = caughtError;
                    o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o1 = ((api.java.util.concurrent.locks.ReadWriteLock) o1).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o1).unlock();
                    throw (Throwable) o0;
            }
        }
    }

    /** process(Ljava/lang/CharSequence;)Ljava/lang/CharSequence; */
    public static Object process(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i1 = i0;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                case 3:
                    arg1 = ((api.androidx.emoji2.text.EmojiCompat) self).process(arg1, i0, i1);
                    return arg1;
            }
        }
    }

    /** process(Ljava/lang/CharSequence;II)Ljava/lang/CharSequence; */
    public static Object process$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        i0 = 0x7fffffff;
        arg1 = ((api.androidx.emoji2.text.EmojiCompat) self).process(arg1, arg2, arg3, i0);
        return arg1;
    }

    /** process(Ljava/lang/CharSequence;III)Ljava/lang/CharSequence; */
    public static Object process$3(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        arg1 = ((api.androidx.emoji2.text.EmojiCompat) o0).process(o1, i2, i3, i4, i5);
        return arg1;
    }

    /** process(Ljava/lang/CharSequence;IIII)Ljava/lang/CharSequence; */
    public static Object process$4(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.EmojiCompat) self).isInitialized();
                    o1 = "Not initialized yet";
                    api.androidx.core.util.Preconditions.checkState(i0, o1);
                    o0 = "start cannot be negative";
                    api.androidx.core.util.Preconditions.checkArgumentNonnegative(arg2, o0);
                    o0 = "end cannot be negative";
                    api.androidx.core.util.Preconditions.checkArgumentNonnegative(arg3, o0);
                    o0 = "maxEmojiCount cannot be negative";
                    api.androidx.core.util.Preconditions.checkArgumentNonnegative(arg4, o0);
                    i0 = 0;
                    o0 = null;
                    i1 = 1;
                    if (arg2 > arg3) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = i0;
                case 3:
                    o3 = "start should be <= than end";
                    api.androidx.core.util.Preconditions.checkArgument(i2, o3);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 5:
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 > i2) { block = 7; continue; }
                case 6:
                    i2 = i1;
                    block = 8; continue;
                case 7:
                    i2 = i0;
                case 8:
                    o3 = "start should be < than charSequence length";
                    api.androidx.core.util.Preconditions.checkArgument(i2, o3);
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg3 > i2) { block = 10; continue; }
                case 9:
                    i2 = i1;
                    block = 11; continue;
                case 10:
                    i2 = i0;
                case 11:
                    o3 = "end should be < than charSequence length";
                    api.androidx.core.util.Preconditions.checkArgument(i2, o3);
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    if (i2 == 0) { block = 20; continue; }
                case 12:
                    if (arg2 != arg3) { block = 14; continue; }
                case 13:
                    block = 20; continue;
                case 14:
                    if (arg5 == i1) { block = 18; continue; }
                case 15:
                    i1 = 2;
                    if (arg5 == i1) { block = 17; continue; }
                case 16:
                    i0 = ((api.androidx.emoji2.text.EmojiCompat) self).mReplaceAll;
                case 17:
                    i6 = i0;
                    block = 19; continue;
                case 18:
                    i6 = i1;
                case 19:
                    o1 = ((api.androidx.emoji2.text.EmojiCompat) self).mHelper;
                    o2 = arg1;
                    i3 = arg2;
                    i4 = arg3;
                    i5 = arg4;
                    arg1 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) o1).process(o2, i3, i4, i5, i6);
                case 20:
                    return arg1;
            }
        }
    }

    /** registerInitCallback(Landroidx/emoji2/text/EmojiCompat$InitCallback;)V */
    public static void registerInitCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "initCallback cannot be null";
                    api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
                    o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o0 = ((api.java.util.concurrent.locks.ReadWriteLock) o0).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        i0 = ((api.androidx.emoji2.text.EmojiCompat) self).mLoadState;
                        i1 = 1;
                        if (i0 == i1) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i0 = ((api.androidx.emoji2.text.EmojiCompat) self).mLoadState;
                        i1 = 2;
                        if (i0 != i1) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitCallbacks;
                        ((api.java.util.Set) o0).add(arg1);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mMainHandler;
                        o1 = api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher.$allocate();
                        i2 = ((api.androidx.emoji2.text.EmojiCompat) self).mLoadState;
                        ((api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher) o1).$init$2(arg1, i2);
                        ((api.android.os.Handler) o0).post(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    arg1 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    arg1 = ((api.java.util.concurrent.locks.ReadWriteLock) arg1).writeLock();
                    ((api.java.util.concurrent.locks.Lock) arg1).unlock();
                    return;
                case 8:
                    o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o0 = ((api.java.util.concurrent.locks.ReadWriteLock) o0).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) arg1;
            }
        }
    }

    /** unregisterInitCallback(Landroidx/emoji2/text/EmojiCompat$InitCallback;)V */
    public static void unregisterInitCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "initCallback cannot be null";
                    api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
                    o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o0 = ((api.java.util.concurrent.locks.ReadWriteLock) o0).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o0).lock();
                case 1:
                    try {
                        o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitCallbacks;
                        ((api.java.util.Set) o0).remove(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    arg1 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    arg1 = ((api.java.util.concurrent.locks.ReadWriteLock) arg1).writeLock();
                    ((api.java.util.concurrent.locks.Lock) arg1).unlock();
                    return;
                case 3:
                    arg1 = caughtError;
                    o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mInitLock;
                    o0 = ((api.java.util.concurrent.locks.ReadWriteLock) o0).writeLock();
                    ((api.java.util.concurrent.locks.Lock) o0).unlock();
                    throw (Throwable) arg1;
            }
        }
    }

    /** updateEditorInfo(Landroid/view/inputmethod/EditorInfo;)V */
    public static void updateEditorInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.EmojiCompat) self).isInitialized();
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.android.view.inputmethod.EditorInfo) arg1).extras;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    ((api.android.view.inputmethod.EditorInfo) arg1).extras = o0;
                case 5:
                    o0 = ((api.androidx.emoji2.text.EmojiCompat) self).mHelper;
                    ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) o0).updateEditorInfoAttrs(arg1);
                case 6:
                    return;
            }
        }
    }
}
