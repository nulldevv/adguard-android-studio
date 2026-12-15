package lowered.androidx.core.graphics;

/** TypefaceCompatApi29Impl.java (androidx.core.graphics.TypefaceCompatApi29Impl) */
public final class TypefaceCompatApi29Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).$init();
        return;
    }

    /** findBaseFont(Landroid/graphics/fonts/FontFamily;I)Landroid/graphics/fonts/Font; */
    public static Object findBaseFont(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.fonts.FontStyle.$allocate();
                    i1 = arg2 & 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 700;
                    block = 3; continue;
                case 2:
                    i1 = 400;
                case 3:
                    arg2 = arg2 & 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (arg2 == 0) { block = 5; continue; }
                case 4:
                    arg2 = i3;
                    block = 6; continue;
                case 5:
                    arg2 = i2;
                case 6:
                    ((api.android.graphics.fonts.FontStyle) o0).$init(i1, arg2);
                    oA2 = ((api.android.graphics.fonts.FontFamily) arg1).getFont(i2);
                    o1 = ((api.android.graphics.fonts.Font) oA2).getStyle();
                    i1 = api.androidx.core.graphics.TypefaceCompatApi29Impl.getMatchScore(o0, o1);
                case 7:
                    i2 = ((api.android.graphics.fonts.FontFamily) arg1).getSize();
                    if (i3 >= i2) { block = 11; continue; }
                case 8:
                    o2 = ((api.android.graphics.fonts.FontFamily) arg1).getFont(i3);
                    o4 = ((api.android.graphics.fonts.Font) o2).getStyle();
                    i4 = api.androidx.core.graphics.TypefaceCompatApi29Impl.getMatchScore(o0, o4);
                    if (i4 >= i1) { block = 10; continue; }
                case 9:
                    oA2 = o2;
                    i1 = i4;
                case 10:
                    i3 = i3 + 1;
                    block = 7; continue;
                case 11:
                    return oA2;
            }
        }
    }

    /** getMatchScore(Landroid/graphics/fonts/FontStyle;Landroid/graphics/fonts/FontStyle;)I */
    public static int getMatchScore(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.fonts.FontStyle) arg1).getWeight();
                    i1 = ((api.android.graphics.fonts.FontStyle) arg2).getWeight();
                    i0 = i0 - i1;
                    i0 = api.java.lang.Math.abs(i0);
                    i0 = i0 / 100;
                    iA0 = ((api.android.graphics.fonts.FontStyle) arg1).getSlant();
                    iA1 = ((api.android.graphics.fonts.FontStyle) arg2).getSlant();
                    if (iA0 != iA1) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    iA0 = 2;
                case 3:
                    i0 = i0 + iA0;
                    return i0;
            }
        }
    }

    /** createFromFontFamilyFilesResourceEntry(Landroid/content/Context;Landroidx/core/content/res/FontResourcesParserCompat$FontFamilyFilesResourceEntry;Landroid/content/res/Resources;I)Landroid/graphics/Typeface; */
    public static Object createFromFontFamilyFilesResourceEntry(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i5 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 0;
                    arg1 = null;
                case 1:
                    try {
                        arg2 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry) arg2).getEntries();
                        i0 = java.lang.reflect.Array.getLength(arg2);
                        i1 = 0;
                        o1 = null;
                        o2 = arg1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 2:
                    try {
                        if (i1 >= i0) { block = 8; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    try {
                        o3 = ((Object[]) arg2)[i1];
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        o4 = api.android.graphics.fonts.Font$Builder.$allocate();
                        i5 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o3).getResourceId();
                        ((api.android.graphics.fonts.Font$Builder) o4).$init(arg3, i5);
                        i5 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o3).getWeight();
                        o4 = ((api.android.graphics.fonts.Font$Builder) o4).setWeight(i5);
                        i5 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o3).isItalic();
                        o4 = ((api.android.graphics.fonts.Font$Builder) o4).setSlant(i5);
                        i5 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o3).getTtcIndex();
                        o4 = ((api.android.graphics.fonts.Font$Builder) o4).setTtcIndex(i5);
                        o3 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o3).getVariationSettings();
                        o3 = ((api.android.graphics.fonts.Font$Builder) o4).setFontVariationSettings(o3);
                        o3 = ((api.android.graphics.fonts.Font$Builder) o3).build();
                        if (o2 != null) { block = 6; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        o4 = api.android.graphics.fonts.FontFamily$Builder.$allocate();
                        ((api.android.graphics.fonts.FontFamily$Builder) o4).$init(o3);
                        o2 = o4;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        ((api.android.graphics.fonts.FontFamily$Builder) o2).addFont(o3);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 8:
                    if (o2 != null) { block = 10; continue; }
                case 9:
                    return arg1;
                case 10:
                    try {
                        arg2 = ((api.android.graphics.fonts.FontFamily$Builder) o2).build();
                        arg3 = api.android.graphics.Typeface$CustomFallbackBuilder.$allocate();
                        ((api.android.graphics.Typeface$CustomFallbackBuilder) arg3).$init(arg2);
                        arg2 = ((api.androidx.core.graphics.TypefaceCompatApi29Impl) self).findBaseFont(arg2, arg4);
                        arg2 = ((api.android.graphics.fonts.Font) arg2).getStyle();
                        arg2 = ((api.android.graphics.Typeface$CustomFallbackBuilder) arg3).setStyle(arg2);
                        arg1 = ((api.android.graphics.Typeface$CustomFallbackBuilder) arg2).build();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    return arg1;
            }
        }
    }

    /** createFromFontInfo(Landroid/content/Context;Landroid/os/CancellationSignal;[Landroidx/core/provider/FontsContractCompat$FontInfo;I)Landroid/graphics/Typeface; */
    public static Object createFromFontInfo(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).getContentResolver();
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        i1 = java.lang.reflect.Array.getLength(arg3);
                        i2 = 0;
                        o2 = null;
                        o3 = o0;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 2:
                    try {
                        if (i2 >= i1) { block = 19; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 3:
                    try {
                        o4 = ((Object[]) arg3)[i2];
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 4:
                    try {
                        o5 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o4).getUri();
                        o6 = "r";
                        o5 = ((api.android.content.ContentResolver) arg1).openFileDescriptor(o5, o6, arg2);
                        if (o5 != null) { block = 8; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 5:
                    try {
                        if (o5 == null) { block = 18; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 6:
                    try {
                        ((api.android.os.ParcelFileDescriptor) o5).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 7:
                    block = 18; continue;
                case 8:
                    try {
                        o6 = api.android.graphics.fonts.Font$Builder.$allocate();
                        ((api.android.graphics.fonts.Font$Builder) o6).$init(o5);
                        i7 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o4).getWeight();
                        o6 = ((api.android.graphics.fonts.Font$Builder) o6).setWeight(i7);
                        i7 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o4).isItalic();
                        o6 = ((api.android.graphics.fonts.Font$Builder) o6).setSlant(i7);
                        i4 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o4).getTtcIndex();
                        o4 = ((api.android.graphics.fonts.Font$Builder) o6).setTtcIndex(i4);
                        o4 = ((api.android.graphics.fonts.Font$Builder) o4).build();
                        if (o3 != null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    try {
                        o6 = api.android.graphics.fonts.FontFamily$Builder.$allocate();
                        ((api.android.graphics.fonts.FontFamily$Builder) o6).$init(o4);
                        o3 = o6;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 10:
                    try {
                        o4 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 11:
                    try {
                        ((api.android.graphics.fonts.FontFamily$Builder) o3).addFont(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 12:
                    block = 6; continue;
                case 13:
                    try {
                        ((api.android.os.ParcelFileDescriptor) o5).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 17; continue;
                case 15:
                    o5 = caughtError;
                case 16:
                    try {
                        ((api.java.lang.Throwable) o4).addSuppressed(o5);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 17:
                    try {
                        throw (Throwable) o4;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 18; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 18:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 19:
                    if (o3 != null) { block = 21; continue; }
                case 20:
                    return o0;
                case 21:
                    try {
                        arg1 = ((api.android.graphics.fonts.FontFamily$Builder) o3).build();
                        arg2 = api.android.graphics.Typeface$CustomFallbackBuilder.$allocate();
                        ((api.android.graphics.Typeface$CustomFallbackBuilder) arg2).$init(arg1);
                        arg1 = ((api.androidx.core.graphics.TypefaceCompatApi29Impl) self).findBaseFont(arg1, arg4);
                        arg1 = ((api.android.graphics.fonts.Font) arg1).getStyle();
                        arg1 = ((api.android.graphics.Typeface$CustomFallbackBuilder) arg2).setStyle(arg1);
                        arg1 = ((api.android.graphics.Typeface$CustomFallbackBuilder) arg1).build();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 23; continue;
                    }
                case 22:
                    return arg1;
                case 23:
                    return o0;
            }
        }
    }

    /** createFromInputStream(Landroid/content/Context;Ljava/io/InputStream;)Landroid/graphics/Typeface; */
    public static Object createFromInputStream(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.java.lang.RuntimeException.$allocate();
        arg2 = "Do not use this function in API 29 or later.";
        ((api.java.lang.RuntimeException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }

    /** createFromResourcesFontFile(Landroid/content/Context;Landroid/content/res/Resources;ILjava/lang/String;I)Landroid/graphics/Typeface; */
    public static Object createFromResourcesFontFile(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object oA3 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.android.graphics.fonts.Font$Builder.$allocate();
                        ((api.android.graphics.fonts.Font$Builder) arg1).$init(arg2, arg3);
                        arg1 = ((api.android.graphics.fonts.Font$Builder) arg1).build();
                        arg2 = api.android.graphics.fonts.FontFamily$Builder.$allocate();
                        ((api.android.graphics.fonts.FontFamily$Builder) arg2).$init(arg1);
                        arg2 = ((api.android.graphics.fonts.FontFamily$Builder) arg2).build();
                        oA3 = api.android.graphics.Typeface$CustomFallbackBuilder.$allocate();
                        ((api.android.graphics.Typeface$CustomFallbackBuilder) oA3).$init(arg2);
                        arg1 = ((api.android.graphics.fonts.Font) arg1).getStyle();
                        arg1 = ((api.android.graphics.Typeface$CustomFallbackBuilder) oA3).setStyle(arg1);
                        arg1 = ((api.android.graphics.Typeface$CustomFallbackBuilder) arg1).build();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** createWeightStyle(Landroid/content/Context;Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface; */
    public static Object createWeightStyle(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        arg1 = api.android.graphics.Typeface.create(arg2, arg3, arg4);
        return arg1;
    }

    /** findBestInfo([Landroidx/core/provider/FontsContractCompat$FontInfo;I)Landroidx/core/provider/FontsContractCompat$FontInfo; */
    public static Object findBestInfo(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        arg1 = api.java.lang.RuntimeException.$allocate();
        oA2 = "Do not use this function in API 29 or later.";
        ((api.java.lang.RuntimeException) arg1).$init(oA2);
        throw (Throwable) arg1;
    }
}
