package lowered.androidx.emoji2.text;

/** MetadataRepo.java (androidx.emoji2.text.MetadataRepo) */
public final class MetadataRepo {
    public static final int DEFAULT_ROOT_SIZE = 1024;
    public static final String S_TRACE_CREATE_REPO = "EmojiCompat.MetadataRepo.create";
    /** [C */
    public char[] mEmojiCharArray;
    /** Landroidx/emoji2/text/flatbuffer/MetadataList; */
    public Object mMetadataList;
    /** Landroidx/emoji2/text/MetadataRepo$Node; */
    public Object mRootNode;
    /** Landroid/graphics/Typeface; */
    public Object mTypeface;

    /** <init>(Landroid/graphics/Typeface;Landroidx/emoji2/text/flatbuffer/MetadataList;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.emoji2.text.MetadataRepo) self).mTypeface = arg1;
        ((api.androidx.emoji2.text.MetadataRepo) self).mMetadataList = arg2;
        arg1 = api.androidx.emoji2.text.MetadataRepo$Node.$allocate();
        i0 = 1024;
        ((api.androidx.emoji2.text.MetadataRepo$Node) arg1).$init(i0);
        ((api.androidx.emoji2.text.MetadataRepo) self).mRootNode = arg1;
        iA1 = ((api.androidx.emoji2.text.flatbuffer.MetadataList) arg2).listLength();
        iA1 = iA1 * 2;
        arg1 = new char[iA1];
        ((api.androidx.emoji2.text.MetadataRepo) self).mEmojiCharArray = arg1;
        ((api.androidx.emoji2.text.MetadataRepo) self).constructIndex(arg2);
        return;
    }

    /** constructIndex(Landroidx/emoji2/text/flatbuffer/MetadataList;)V */
    public static void constructIndex(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.emoji2.text.flatbuffer.MetadataList) arg1).listLength();
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA1) { block = 3; continue; }
                case 2:
                    o1 = api.androidx.emoji2.text.TypefaceEmojiRasterizer.$allocate();
                    ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) o1).$init(self, i0);
                    i2 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) o1).getId();
                    o3 = ((api.androidx.emoji2.text.MetadataRepo) self).mEmojiCharArray;
                    i4 = i0 * 2;
                    api.java.lang.Character.toChars(i2, o3, i4);
                    ((api.androidx.emoji2.text.MetadataRepo) self).put(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** create(Landroid/content/res/AssetManager;Ljava/lang/String;)Landroidx/emoji2/text/MetadataRepo; */
    public static Object create(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "EmojiCompat.MetadataRepo.create";
                        api.androidx.core.os.TraceCompat.beginSection(o0);
                        o0 = api.android.graphics.Typeface.createFromAsset(arg1, arg2);
                        o1 = api.androidx.emoji2.text.MetadataRepo.$allocate();
                        arg1 = api.androidx.emoji2.text.MetadataListReader.read(arg1, arg2);
                        ((api.androidx.emoji2.text.MetadataRepo) o1).$init(o0, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    api.androidx.core.os.TraceCompat.endSection();
                    return o1;
                case 2:
                    arg1 = caughtError;
                    api.androidx.core.os.TraceCompat.endSection();
                    throw (Throwable) arg1;
            }
        }
    }

    /** create(Landroid/graphics/Typeface;)Landroidx/emoji2/text/MetadataRepo; */
    public static Object create$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "EmojiCompat.MetadataRepo.create";
                        api.androidx.core.os.TraceCompat.beginSection(o0);
                        o0 = api.androidx.emoji2.text.MetadataRepo.$allocate();
                        o1 = api.androidx.emoji2.text.flatbuffer.MetadataList.$allocate();
                        ((api.androidx.emoji2.text.flatbuffer.MetadataList) o1).$init();
                        ((api.androidx.emoji2.text.MetadataRepo) o0).$init(arg1, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    api.androidx.core.os.TraceCompat.endSection();
                    return o0;
                case 2:
                    arg1 = caughtError;
                    api.androidx.core.os.TraceCompat.endSection();
                    throw (Throwable) arg1;
            }
        }
    }

    /** create(Landroid/graphics/Typeface;Ljava/io/InputStream;)Landroidx/emoji2/text/MetadataRepo; */
    public static Object create$3(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "EmojiCompat.MetadataRepo.create";
                        api.androidx.core.os.TraceCompat.beginSection(o0);
                        o0 = api.androidx.emoji2.text.MetadataRepo.$allocate();
                        arg2 = api.androidx.emoji2.text.MetadataListReader.read(arg2);
                        ((api.androidx.emoji2.text.MetadataRepo) o0).$init(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    api.androidx.core.os.TraceCompat.endSection();
                    return o0;
                case 2:
                    arg1 = caughtError;
                    api.androidx.core.os.TraceCompat.endSection();
                    throw (Throwable) arg1;
            }
        }
    }

    /** create(Landroid/graphics/Typeface;Ljava/nio/ByteBuffer;)Landroidx/emoji2/text/MetadataRepo; */
    public static Object create$4(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "EmojiCompat.MetadataRepo.create";
                        api.androidx.core.os.TraceCompat.beginSection(o0);
                        o0 = api.androidx.emoji2.text.MetadataRepo.$allocate();
                        arg2 = api.androidx.emoji2.text.MetadataListReader.read$2(arg2);
                        ((api.androidx.emoji2.text.MetadataRepo) o0).$init(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    api.androidx.core.os.TraceCompat.endSection();
                    return o0;
                case 2:
                    arg1 = caughtError;
                    api.androidx.core.os.TraceCompat.endSection();
                    throw (Throwable) arg1;
            }
        }
    }

    /** getEmojiCharArray()[C */
    public static Object getEmojiCharArray(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.MetadataRepo) self).mEmojiCharArray;
        return o0;
    }

    /** getMetadataList()Landroidx/emoji2/text/flatbuffer/MetadataList; */
    public static Object getMetadataList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.MetadataRepo) self).mMetadataList;
        return o0;
    }

    /** getMetadataVersion()I */
    public static int getMetadataVersion(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.MetadataRepo) self).mMetadataList;
        i0 = ((api.androidx.emoji2.text.flatbuffer.MetadataList) o0).version();
        return i0;
    }

    /** getRootNode()Landroidx/emoji2/text/MetadataRepo$Node; */
    public static Object getRootNode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.MetadataRepo) self).mRootNode;
        return o0;
    }

    /** getTypeface()Landroid/graphics/Typeface; */
    public static Object getTypeface(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.MetadataRepo) self).mTypeface;
        return o0;
    }

    /** put(Landroidx/emoji2/text/TypefaceEmojiRasterizer;)V */
    public static void put(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "emoji metadata cannot be null";
                    api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
                    i0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) arg1).getCodepointsLength();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    o3 = "invalid metadata codepoint length";
                    api.androidx.core.util.Preconditions.checkArgument(i0, o3);
                    o0 = ((api.androidx.emoji2.text.MetadataRepo) self).mRootNode;
                    i3 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) arg1).getCodepointsLength();
                    i3 = i3 - i2;
                    ((api.androidx.emoji2.text.MetadataRepo$Node) o0).put(arg1, i1, i3);
                    return;
            }
        }
    }
}
