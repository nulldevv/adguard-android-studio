package lowered.androidx.emoji2.text;

/** androidx.emoji2.text.TypefaceEmojiRasterizer */
public final class TypefaceEmojiRasterizer {
    public static final int HAS_GLYPH_ABSENT = 1;
    public static final int HAS_GLYPH_EXISTS = 2;
    public static int HAS_GLYPH_UNKNOWN;
    /** Ljava/lang/ThreadLocal; */
    public static Object sMetadataItem;
    public volatile int mCache;
    public int mIndex;
    /** Landroidx/emoji2/text/MetadataRepo; */
    public Object mMetadataRepo;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        api.androidx.emoji2.text.TypefaceEmojiRasterizer.sMetadataItem = o0;
        return;
    }

    /** <init>(Landroidx/emoji2/text/MetadataRepo;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mCache = i0;
        ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mMetadataRepo = arg1;
        ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mIndex = arg2;
        return;
    }

    /** getMetadataItem()Landroidx/emoji2/text/flatbuffer/MetadataItem; */
    public static Object getMetadataItem(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.TypefaceEmojiRasterizer.sMetadataItem;
                    o1 = ((api.java.lang.ThreadLocal) o0).get();
                    o1 = bridge.Runtime.cast(o1, api.androidx.emoji2.text.flatbuffer.MetadataItem.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.emoji2.text.flatbuffer.MetadataItem.$allocate();
                    ((api.androidx.emoji2.text.flatbuffer.MetadataItem) o1).$init();
                    ((api.java.lang.ThreadLocal) o0).set(o1);
                case 2:
                    o0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mMetadataRepo;
                    o0 = ((api.androidx.emoji2.text.MetadataRepo) o0).getMetadataList();
                    i2 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mIndex;
                    ((api.androidx.emoji2.text.flatbuffer.MetadataList) o0).list(o1, i2);
                    return o1;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;FFLandroid/graphics/Paint;)V */
    public static void draw(Object self, Object arg1, float arg2, float arg3, Object arg4) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o8 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mMetadataRepo;
        o0 = ((api.androidx.emoji2.text.MetadataRepo) o0).getTypeface();
        o1 = ((api.android.graphics.Paint) arg4).getTypeface();
        ((api.android.graphics.Paint) arg4).setTypeface(o0);
        i0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mIndex;
        i4 = i0 * 2;
        o0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mMetadataRepo;
        o3 = ((api.androidx.emoji2.text.MetadataRepo) o0).getEmojiCharArray();
        i5 = 2;
        o2 = arg1;
        i6 = bits2;
        i7 = bits3;
        o8 = arg4;
        ((api.android.graphics.Canvas) o2).drawText$2(o3, i4, i5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), o8);
        ((api.android.graphics.Paint) arg4).setTypeface(o1);
        return;
    }

    /** getCodepointAt(I)I */
    public static int getCodepointAt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).getMetadataItem();
        arg1 = ((api.androidx.emoji2.text.flatbuffer.MetadataItem) o0).codepoints(arg1);
        return arg1;
    }

    /** getCodepointsLength()I */
    public static int getCodepointsLength(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).getMetadataItem();
        i0 = ((api.androidx.emoji2.text.flatbuffer.MetadataItem) o0).codepointsLength();
        return i0;
    }

    /** getCompatAdded()S */
    public static int getCompatAdded(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).getMetadataItem();
        i0 = ((api.androidx.emoji2.text.flatbuffer.MetadataItem) o0).compatAdded();
        return i0;
    }

    /** getHasGlyph()I */
    public static int getHasGlyph(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mCache;
        i0 = i0 & 3;
        return i0;
    }

    /** getHeight()I */
    public static int getHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).getMetadataItem();
        i0 = ((api.androidx.emoji2.text.flatbuffer.MetadataItem) o0).height();
        return i0;
    }

    /** getId()I */
    public static int getId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).getMetadataItem();
        i0 = ((api.androidx.emoji2.text.flatbuffer.MetadataItem) o0).id();
        return i0;
    }

    /** getSdkAdded()S */
    public static int getSdkAdded(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).getMetadataItem();
        i0 = ((api.androidx.emoji2.text.flatbuffer.MetadataItem) o0).sdkAdded();
        return i0;
    }

    /** getTypeface()Landroid/graphics/Typeface; */
    public static Object getTypeface(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mMetadataRepo;
        o0 = ((api.androidx.emoji2.text.MetadataRepo) o0).getTypeface();
        return o0;
    }

    /** getWidth()I */
    public static int getWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).getMetadataItem();
        i0 = ((api.androidx.emoji2.text.flatbuffer.MetadataItem) o0).width();
        return i0;
    }

    /** isDefaultEmoji()Z */
    public static int isDefaultEmoji(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).getMetadataItem();
        i0 = ((api.androidx.emoji2.text.flatbuffer.MetadataItem) o0).emojiStyle();
        return i0;
    }

    /** isPreferredSystemRender()Z */
    public static int isPreferredSystemRender(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mCache;
                    i0 = i0 & 4;
                    if (i0 <= 0) { block = 2; continue; }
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

    /** resetHasGlyphCache()V */
    public static void resetHasGlyphCache(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).isPreferredSystemRender();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mCache = i0;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mCache = i0;
                case 3:
                    return;
            }
        }
    }

    /** setExclusion(Z)V */
    public static void setExclusion(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).getHasGlyph();
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0 | 4;
                    ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mCache = arg1;
                    block = 3; continue;
                case 2:
                    ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mCache = i0;
                case 3:
                    return;
            }
        }
    }

    /** setHasGlyph(Z)V */
    public static void setHasGlyph(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mCache;
                    i0 = i0 & 4;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = i0 | 2;
                    block = 3; continue;
                case 2:
                    arg1 = i0 | 1;
                case 3:
                    ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).mCache = arg1;
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.java.lang.Object) self).$parent$$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ", id:";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).getId();
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ", codepoints:";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).getCodepointsLength();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    i3 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) self).getCodepointAt(i2);
                    o3 = api.java.lang.Integer.toHexString(i3);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o3 = " ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
