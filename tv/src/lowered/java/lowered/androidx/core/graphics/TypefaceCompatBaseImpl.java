package lowered.androidx.core.graphics;

/** TypefaceCompatBaseImpl.java (androidx.core.graphics.TypefaceCompatBaseImpl) */
public final class TypefaceCompatBaseImpl {
    public static final int INVALID_KEY = 0;
    public static final String TAG = "TypefaceCompatBaseImpl";
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object mFontFamilies;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).mFontFamilies = o0;
        return;
    }

    /** addFontFamily(Landroid/graphics/Typeface;Landroidx/core/content/res/FontResourcesParserCompat$FontFamilyFilesResourceEntry;)V */
    public static void addFontFamily(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.androidx.core.graphics.TypefaceCompatBaseImpl.getUniqueKey(arg1);
                    l2 = 0L;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).mFontFamilies;
                    o0 = api.java.lang.Long.valueOf(l0);
                    ((api.java.util.concurrent.ConcurrentHashMap) arg1).put(o0, arg2);
                case 2:
                    return;
            }
        }
    }

    /** findBestEntry(Landroidx/core/content/res/FontResourcesParserCompat$FontFamilyFilesResourceEntry;I)Landroidx/core/content/res/FontResourcesParserCompat$FontFileResourceEntry; */
    public static Object findBestEntry(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        arg1 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry) arg1).getEntries();
        o0 = api.androidx.core.graphics.TypefaceCompatBaseImpl$2.$allocate();
        ((api.androidx.core.graphics.TypefaceCompatBaseImpl$2) o0).$init(self);
        arg1 = api.androidx.core.graphics.TypefaceCompatBaseImpl.findBestFont(arg1, arg2, o0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.class);
        return arg1;
    }

    /** findBestEntry(Landroidx/core/content/res/FontResourcesParserCompat$FontFamilyFilesResourceEntry;IZ)Landroidx/core/content/res/FontResourcesParserCompat$FontFileResourceEntry; */
    public static Object findBestEntry$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        arg1 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry) arg1).getEntries();
        o0 = api.androidx.core.graphics.TypefaceCompatBaseImpl$3.$allocate();
        ((api.androidx.core.graphics.TypefaceCompatBaseImpl$3) o0).$init(self);
        arg1 = api.androidx.core.graphics.TypefaceCompatBaseImpl.findBestFont(arg1, arg2, arg3, o0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry.class);
        return arg1;
    }

    /** findBestFont([Ljava/lang/Object;ILandroidx/core/graphics/TypefaceCompatBaseImpl$StyleExtractor;)Ljava/lang/Object; */
    public static Object findBestFont(Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg2 & 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 400;
                    block = 3; continue;
                case 2:
                    i0 = 700;
                case 3:
                    arg2 = arg2 & 2;
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = 1;
                    block = 6; continue;
                case 5:
                    arg2 = 0;
                    oA1 = null;
                case 6:
                    arg1 = api.androidx.core.graphics.TypefaceCompatBaseImpl.findBestFont(arg1, i0, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** findBestFont([Ljava/lang/Object;IZLandroidx/core/graphics/TypefaceCompatBaseImpl$StyleExtractor;)Ljava/lang/Object; */
    public static Object findBestFont$2(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = 0x7fffffff;
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i4 >= i0) { block = 9; continue; }
                case 2:
                    o5 = ((Object[]) arg1)[i4];
                    i6 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor) arg4).getWeight(o5);
                    i6 = i6 - arg2;
                    i6 = api.java.lang.Math.abs(i6);
                    i6 = i6 * 2;
                    i7 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor) arg4).isItalic(o5);
                    if (i7 != arg3) { block = 4; continue; }
                case 3:
                    i7 = i3;
                    block = 5; continue;
                case 4:
                    i7 = 1;
                case 5:
                    i6 = i6 + i7;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    if (i2 <= i6) { block = 8; continue; }
                case 7:
                    o1 = o5;
                    i2 = i6;
                case 8:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 9:
                    return o1;
            }
        }
    }

    /** getUniqueKey(Landroid/graphics/Typeface;)J */
    public static long getUniqueKey(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i5 = 0;
        long l0 = 0L, l2 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Could not retrieve font from family.";
                    o1 = "TypefaceCompatBaseImpl";
                    l2 = 0L;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return l2;
                case 2:
                    try {
                        o4 = api.android.graphics.Typeface.class;
                        o5 = "native_instance";
                        o4 = ((api.java.lang.Class) o4).getDeclaredField(o5);
                        i5 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o4).setAccessible(i5);
                        arg1 = ((api.java.lang.reflect.Field) o4).get(arg1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                        l0 = ((api.java.lang.Number) arg1).longValue();
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return l0;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    block = 7; continue;
                case 6:
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o0, arg1);
                    return l2;
                case 7:
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o0, arg1);
                    return l2;
            }
        }
    }

    /** createFromFontFamilyFilesResourceEntry(Landroid/content/Context;Landroidx/core/content/res/FontResourcesParserCompat$FontFamilyFilesResourceEntry;Landroid/content/res/Resources;I)Landroid/graphics/Typeface; */
    public static Object createFromFontFamilyFilesResourceEntry(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).findBestEntry(arg2, arg4);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i2 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o0).getResourceId();
                    o3 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o0).getFileName();
                    i4 = 0;
                    o4 = null;
                    o0 = arg1;
                    o1 = arg3;
                    i5 = arg4;
                    arg1 = api.androidx.core.graphics.TypefaceCompat.createFromResourcesFontFile(o0, o1, i2, o3, i4, i5);
                    ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).addFontFamily(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** createFromFontFamilyFilesResourceEntry(Landroid/content/Context;Landroidx/core/content/res/FontResourcesParserCompat$FontFamilyFilesResourceEntry;Landroid/content/res/Resources;IZ)Landroid/graphics/Typeface; */
    public static Object createFromFontFamilyFilesResourceEntry$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, oA4 = null;
        int i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA4 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).findBestEntry(arg2, arg4, arg5);
                    if (oA4 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i2 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) oA4).getResourceId();
                    o3 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) oA4).getFileName();
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = arg1;
                    o1 = arg3;
                    arg1 = api.androidx.core.graphics.TypefaceCompat.createFromResourcesFontFile(o0, o1, i2, o3, i4, i5);
                    ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).addFontFamily(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** createFromFontInfo(Landroid/content/Context;Landroid/os/CancellationSignal;[Landroidx/core/provider/FontsContractCompat$FontInfo;I)Landroid/graphics/Typeface; */
    public static Object createFromFontInfo(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = java.lang.reflect.Array.getLength(arg3);
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    if (iA2 >= i0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    arg2 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).findBestInfo(arg3, arg4);
                case 3:
                    try {
                        arg3 = ((api.android.content.Context) arg1).getContentResolver();
                        arg2 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) arg2).getUri();
                        arg2 = ((api.android.content.ContentResolver) arg3).openInputStream(arg2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).createFromInputStream(arg1, arg2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    api.androidx.core.graphics.TypefaceCompatUtil.closeQuietly(arg2);
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    o1 = arg2;
                    block = 9; continue;
                case 7:
                    arg1 = caughtError;
                    block = 9; continue;
                case 8:
                    arg2 = o1;
                    block = 10; continue;
                case 9:
                    api.androidx.core.graphics.TypefaceCompatUtil.closeQuietly(o1);
                    throw (Throwable) arg1;
                case 10:
                    api.androidx.core.graphics.TypefaceCompatUtil.closeQuietly(arg2);
                    return o1;
            }
        }
    }

    /** createFromInputStream(Landroid/content/Context;Ljava/io/InputStream;)Landroid/graphics/Typeface; */
    public static Object createFromInputStream(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.graphics.TypefaceCompatUtil.getTempFile(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    try {
                        iA2 = api.androidx.core.graphics.TypefaceCompatUtil.copyToFile(arg1, arg2);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    if (iA2 != 0) { block = 5; continue; }
                case 4:
                    ((api.java.io.File) arg1).delete();
                    return o0;
                case 5:
                    try {
                        arg2 = ((api.java.io.File) arg1).getPath();
                        arg2 = api.android.graphics.Typeface.createFromFile$2(arg2);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    ((api.java.io.File) arg1).delete();
                    return arg2;
                case 7:
                    arg2 = caughtError;
                    ((api.java.io.File) arg1).delete();
                    throw (Throwable) arg2;
                case 8:
                    ((api.java.io.File) arg1).delete();
                    return o0;
            }
        }
    }

    /** createFromResourcesFontFile(Landroid/content/Context;Landroid/content/res/Resources;ILjava/lang/String;I)Landroid/graphics/Typeface; */
    public static Object createFromResourcesFontFile(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5) throws Throwable {
        int iA2 = 0, iA4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.core.graphics.TypefaceCompatUtil.getTempFile(arg1);
                    iA4 = 0;
                    arg4 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg4;
                case 2:
                    try {
                        iA2 = api.androidx.core.graphics.TypefaceCompatUtil.copyToFile(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    if (iA2 != 0) { block = 5; continue; }
                case 4:
                    ((api.java.io.File) arg1).delete();
                    return arg4;
                case 5:
                    try {
                        arg2 = ((api.java.io.File) arg1).getPath();
                        arg2 = api.android.graphics.Typeface.createFromFile$2(arg2);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    ((api.java.io.File) arg1).delete();
                    return arg2;
                case 7:
                    arg2 = caughtError;
                    ((api.java.io.File) arg1).delete();
                    throw (Throwable) arg2;
                case 8:
                    ((api.java.io.File) arg1).delete();
                    return arg4;
            }
        }
    }

    /** createWeightStyle(Landroid/content/Context;Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface; */
    public static Object createWeightStyle(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.androidx.core.graphics.WeightTypefaceApi14.createWeightStyle(self, arg1, arg2, arg3, arg4);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = arg1;
                case 6:
                    return arg2;
            }
        }
    }

    /** findBestInfo([Landroidx/core/provider/FontsContractCompat$FontInfo;I)Landroidx/core/provider/FontsContractCompat$FontInfo; */
    public static Object findBestInfo(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.graphics.TypefaceCompatBaseImpl$1.$allocate();
        ((api.androidx.core.graphics.TypefaceCompatBaseImpl$1) o0).$init(self);
        arg1 = api.androidx.core.graphics.TypefaceCompatBaseImpl.findBestFont(arg1, arg2, o0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.core.provider.FontsContractCompat$FontInfo.class);
        return arg1;
    }

    /** getFontFamily(Landroid/graphics/Typeface;)Landroidx/core/content/res/FontResourcesParserCompat$FontFamilyFilesResourceEntry; */
    public static Object getFontFamily(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.androidx.core.graphics.TypefaceCompatBaseImpl.getUniqueKey(arg1);
                    l2 = 0L;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).mFontFamilies;
                    o0 = api.java.lang.Long.valueOf(l0);
                    arg1 = ((api.java.util.concurrent.ConcurrentHashMap) arg1).get(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry.class);
                    return arg1;
            }
        }
    }
}
