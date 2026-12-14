package lowered.androidx.emoji2.text;

/** androidx.emoji2.text.EmojiCompat$Config */
public final class EmojiCompat$Config {
    /** [I */
    public int[] mEmojiAsDefaultStyleExceptions;
    public int mEmojiSpanIndicatorColor;
    public boolean mEmojiSpanIndicatorEnabled;
    /** Landroidx/emoji2/text/EmojiCompat$GlyphChecker; */
    public Object mGlyphChecker;
    /** Ljava/util/Set; */
    public Object mInitCallbacks;
    public int mMetadataLoadStrategy;
    /** Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoader; */
    public Object mMetadataLoader;
    public boolean mReplaceAll;
    /** Landroidx/emoji2/text/EmojiCompat$SpanFactory; */
    public Object mSpanFactory;
    public boolean mUseEmojiAsDefaultStyle;

    /** <init>(Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoader;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -16711936;
        ((api.androidx.emoji2.text.EmojiCompat$Config) self).mEmojiSpanIndicatorColor = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.emoji2.text.EmojiCompat$Config) self).mMetadataLoadStrategy = i0;
        o0 = api.androidx.emoji2.text.DefaultGlyphChecker.$allocate();
        ((api.androidx.emoji2.text.DefaultGlyphChecker) o0).$init();
        ((api.androidx.emoji2.text.EmojiCompat$Config) self).mGlyphChecker = o0;
        o0 = "metadataLoader cannot be null.";
        api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
        ((api.androidx.emoji2.text.EmojiCompat$Config) self).mMetadataLoader = arg1;
        return;
    }

    /** getMetadataRepoLoader()Landroidx/emoji2/text/EmojiCompat$MetadataRepoLoader; */
    public static Object getMetadataRepoLoader(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.EmojiCompat$Config) self).mMetadataLoader;
        return o0;
    }

    /** registerInitCallback(Landroidx/emoji2/text/EmojiCompat$InitCallback;)Landroidx/emoji2/text/EmojiCompat$Config; */
    public static Object registerInitCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "initCallback cannot be null";
                    api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
                    o0 = ((api.androidx.emoji2.text.EmojiCompat$Config) self).mInitCallbacks;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.collection.ArraySet.$allocate();
                    ((api.androidx.collection.ArraySet) o0).$init();
                    ((api.androidx.emoji2.text.EmojiCompat$Config) self).mInitCallbacks = o0;
                case 2:
                    o0 = ((api.androidx.emoji2.text.EmojiCompat$Config) self).mInitCallbacks;
                    ((api.java.util.Set) o0).add(arg1);
                    return self;
            }
        }
    }

    /** setEmojiSpanIndicatorColor(I)Landroidx/emoji2/text/EmojiCompat$Config; */
    public static Object setEmojiSpanIndicatorColor(Object self, int arg1) throws Throwable {
        ((api.androidx.emoji2.text.EmojiCompat$Config) self).mEmojiSpanIndicatorColor = arg1;
        return self;
    }

    /** setEmojiSpanIndicatorEnabled(Z)Landroidx/emoji2/text/EmojiCompat$Config; */
    public static Object setEmojiSpanIndicatorEnabled(Object self, int arg1) throws Throwable {
        ((api.androidx.emoji2.text.EmojiCompat$Config) self).mEmojiSpanIndicatorEnabled = arg1;
        return self;
    }

    /** setGlyphChecker(Landroidx/emoji2/text/EmojiCompat$GlyphChecker;)Landroidx/emoji2/text/EmojiCompat$Config; */
    public static Object setGlyphChecker(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "GlyphChecker cannot be null";
        api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
        ((api.androidx.emoji2.text.EmojiCompat$Config) self).mGlyphChecker = arg1;
        return self;
    }

    /** setMetadataLoadStrategy(I)Landroidx/emoji2/text/EmojiCompat$Config; */
    public static Object setMetadataLoadStrategy(Object self, int arg1) throws Throwable {
        ((api.androidx.emoji2.text.EmojiCompat$Config) self).mMetadataLoadStrategy = arg1;
        return self;
    }

    /** setReplaceAll(Z)Landroidx/emoji2/text/EmojiCompat$Config; */
    public static Object setReplaceAll(Object self, int arg1) throws Throwable {
        ((api.androidx.emoji2.text.EmojiCompat$Config) self).mReplaceAll = arg1;
        return self;
    }

    /** setSpanFactory(Landroidx/emoji2/text/EmojiCompat$SpanFactory;)Landroidx/emoji2/text/EmojiCompat$Config; */
    public static Object setSpanFactory(Object self, Object arg1) throws Throwable {
        ((api.androidx.emoji2.text.EmojiCompat$Config) self).mSpanFactory = arg1;
        return self;
    }

    /** setUseEmojiAsDefaultStyle(Z)Landroidx/emoji2/text/EmojiCompat$Config; */
    public static Object setUseEmojiAsDefaultStyle(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.androidx.emoji2.text.EmojiCompat$Config) self).setUseEmojiAsDefaultStyle(arg1, o0);
        return oA1;
    }

    /** setUseEmojiAsDefaultStyle(ZLjava/util/List;)Landroidx/emoji2/text/EmojiCompat$Config; */
    public static Object setUseEmojiAsDefaultStyle$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.emoji2.text.EmojiCompat$Config) self).mUseEmojiAsDefaultStyle = arg1;
                    if (arg1 == 0) { block = 6; continue; }
                case 1:
                    if (arg2 == null) { block = 6; continue; }
                case 2:
                    arg1 = ((api.java.util.List) arg2).size();
                    oA1 = new int[arg1];
                    ((api.androidx.emoji2.text.EmojiCompat$Config) self).mEmojiAsDefaultStyleExceptions = oA1;
                    oA1 = ((api.java.util.List) arg2).iterator();
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    i0 = ((api.java.util.Iterator) oA1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) oA1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    o1 = ((api.androidx.emoji2.text.EmojiCompat$Config) self).mEmojiAsDefaultStyleExceptions;
                    i2 = iA2 + 1;
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    ((int[]) o1)[iA2] = i0;
                    iA2 = i2;
                    block = 3; continue;
                case 5:
                    oA1 = ((api.androidx.emoji2.text.EmojiCompat$Config) self).mEmojiAsDefaultStyleExceptions;
                    api.java.util.Arrays.sort(oA1);
                    block = 7; continue;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.emoji2.text.EmojiCompat$Config) self).mEmojiAsDefaultStyleExceptions = oA1;
                case 7:
                    return self;
            }
        }
    }

    /** unregisterInitCallback(Landroidx/emoji2/text/EmojiCompat$InitCallback;)Landroidx/emoji2/text/EmojiCompat$Config; */
    public static Object unregisterInitCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "initCallback cannot be null";
                    api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
                    o0 = ((api.androidx.emoji2.text.EmojiCompat$Config) self).mInitCallbacks;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.Set) o0).remove(arg1);
                case 2:
                    return self;
            }
        }
    }
}
