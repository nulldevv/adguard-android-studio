package lowered.androidx.core.graphics;

/** androidx.core.graphics.TypefaceCompat */
public final class TypefaceCompat {
    /** Landroidx/collection/LruCache; */
    public static Object sTypefaceCache;
    /** Landroidx/core/graphics/TypefaceCompatBaseImpl; */
    public static Object sTypefaceCompatImpl;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.graphics.TypefaceCompatApi29Impl.$allocate();
                    ((api.androidx.core.graphics.TypefaceCompatApi29Impl) o0).$init();
                    api.androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl = o0;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.core.graphics.TypefaceCompatApi28Impl.$allocate();
                    ((api.androidx.core.graphics.TypefaceCompatApi28Impl) o0).$init();
                    api.androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl = o0;
                case 3:
                    o0 = api.androidx.collection.LruCache.$allocate();
                    i1 = 16;
                    ((api.androidx.collection.LruCache) o0).$init(i1);
                    api.androidx.core.graphics.TypefaceCompat.sTypefaceCache = o0;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** clearCache()V */
    public static void clearCache() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.graphics.TypefaceCompat.sTypefaceCache;
        ((api.androidx.collection.LruCache) o0).evictAll();
        return;
    }

    /** create(Landroid/content/Context;Landroid/graphics/Typeface;I)Landroid/graphics/Typeface; */
    public static Object create(Object arg1, Object arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.android.graphics.Typeface.create(arg2, arg3);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Context cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** create(Landroid/content/Context;Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface; */
    public static Object create$2(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = 1000;
                    o1 = "weight";
                    i2 = 1;
                    api.androidx.core.util.Preconditions.checkArgumentInRange(arg3, i2, i0, o1);
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg2 = api.android.graphics.Typeface.DEFAULT;
                case 3:
                    o0 = api.androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl;
                    arg1 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) o0).createWeightStyle(arg1, arg2, arg3, arg4);
                    return arg1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Context cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** createFromFontInfo(Landroid/content/Context;Landroid/os/CancellationSignal;[Landroidx/core/provider/FontsContractCompat$FontInfo;I)Landroid/graphics/Typeface; */
    public static Object createFromFontInfo(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl;
        arg1 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) o0).createFromFontInfo(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** createFromResourcesFamilyXml(Landroid/content/Context;Landroidx/core/content/res/FontResourcesParserCompat$FamilyResourceEntry;Landroid/content/res/Resources;IILandroidx/core/content/res/ResourcesCompat$FontCallback;Landroid/os/Handler;Z)Landroid/graphics/Typeface; */
    public static Object createFromResourcesFamilyXml(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6, Object arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = arg1;
        o1 = arg2;
        o2 = arg3;
        i3 = arg4;
        i6 = arg5;
        o7 = arg6;
        o8 = arg7;
        i9 = arg8;
        o0 = api.androidx.core.graphics.TypefaceCompat.createFromResourcesFamilyXml(o0, o1, o2, i3, o4, i5, i6, o7, o8, i9);
        return o0;
    }

    /** createFromResourcesFamilyXml(Landroid/content/Context;Landroidx/core/content/res/FontResourcesParserCompat$FamilyResourceEntry;Landroid/content/res/Resources;ILjava/lang/String;IILandroidx/core/content/res/ResourcesCompat$FontCallback;Landroid/os/Handler;Z)Landroid/graphics/Typeface; */
    public static Object createFromResourcesFamilyXml$2(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, int arg6, int arg7, Object arg8, Object arg9, int arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o11 = null, o12 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o1 = arg8;
                    o2 = arg9;
                    i3 = (o0 instanceof api.androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry ? 1 : 0);
                    if (i3 == 0) { block = 16; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry.class);
                    o3 = ((api.androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry) o0).getSystemFontFamilyName();
                    o3 = api.androidx.core.graphics.TypefaceCompat.getSystemFontFamily(o3);
                    if (o3 == null) { block = 5; continue; }
                case 2:
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.core.content.res.ResourcesCompat$FontCallback) o1).callbackSuccessAsync(o3, o2);
                case 4:
                    return o3;
                case 5:
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (arg10 == 0) { block = 9; continue; }
                case 6:
                    i5 = ((api.androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry) o0).getFetchStrategy();
                    if (i5 != 0) { block = 8; continue; }
                case 7:
                    i9 = i4;
                    block = 11; continue;
                case 8:
                    i9 = i3;
                    block = 11; continue;
                case 9:
                    if (o1 != null) { block = 8; continue; }
                case 10:
                    block = 7; continue;
                case 11:
                    if (arg10 == 0) { block = 14; continue; }
                case 12:
                    i3 = ((api.androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry) o0).getTimeout();
                case 13:
                    i10 = i3;
                    block = 15; continue;
                case 14:
                    i3 = -1;
                    block = 13; continue;
                case 15:
                    o11 = api.androidx.core.content.res.ResourcesCompat$FontCallback.getHandler(arg9);
                    o12 = api.androidx.core.graphics.TypefaceCompat$ResourcesCallbackAdapter.$allocate();
                    ((api.androidx.core.graphics.TypefaceCompat$ResourcesCallbackAdapter) o12).$init(o1);
                    o7 = ((api.androidx.core.content.res.FontResourcesParserCompat$ProviderResourceEntry) o0).getRequest();
                    o6 = arg1;
                    i8 = arg7;
                    o0 = api.androidx.core.provider.FontsContractCompat.requestFont(o6, o7, i8, i9, i10, o11, o12);
                    o5 = arg3;
                    i6 = arg7;
                    block = 20; continue;
                case 16:
                    o3 = api.androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl;
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry.class);
                    o4 = arg1;
                    o5 = arg3;
                    i6 = arg7;
                    o0 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) o3).createFromFontFamilyFilesResourceEntry(arg1, o0, arg3, i6);
                    if (o1 == null) { block = 20; continue; }
                case 17:
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    ((api.androidx.core.content.res.ResourcesCompat$FontCallback) o1).callbackSuccessAsync(o0, o2);
                    block = 20; continue;
                case 19:
                    i3 = -3;
                    ((api.androidx.core.content.res.ResourcesCompat$FontCallback) o1).callbackFailAsync(i3, o2);
                case 20:
                    if (o0 == null) { block = 22; continue; }
                case 21:
                    o1 = api.androidx.core.graphics.TypefaceCompat.sTypefaceCache;
                    o2 = api.androidx.core.graphics.TypefaceCompat.createResourceUid(arg3, arg4, arg5, arg6, arg7);
                    ((api.androidx.collection.LruCache) o1).put(o2, o0);
                case 22:
                    return o0;
            }
        }
    }

    /** createFromResourcesFontFile(Landroid/content/Context;Landroid/content/res/Resources;ILjava/lang/String;I)Landroid/graphics/Typeface; */
    public static Object createFromResourcesFontFile(Object arg1, Object arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        i4 = 0;
        o4 = null;
        o0 = arg1;
        o1 = arg2;
        i2 = arg3;
        o3 = arg4;
        i5 = arg5;
        arg1 = api.androidx.core.graphics.TypefaceCompat.createFromResourcesFontFile(o0, o1, i2, o3, i4, i5);
        return arg1;
    }

    /** createFromResourcesFontFile(Landroid/content/Context;Landroid/content/res/Resources;ILjava/lang/String;II)Landroid/graphics/Typeface; */
    public static Object createFromResourcesFontFile$2(Object arg1, Object arg2, int arg3, Object arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA2 = null;
        int i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl;
                    o1 = arg1;
                    o2 = arg2;
                    i3 = arg3;
                    o4 = arg4;
                    i5 = arg6;
                    arg1 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) o0).createFromResourcesFontFile(o1, o2, i3, o4, i5);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.core.graphics.TypefaceCompat.createResourceUid(arg2, arg3, arg4, arg5, arg6);
                    oA2 = api.androidx.core.graphics.TypefaceCompat.sTypefaceCache;
                    ((api.androidx.collection.LruCache) oA2).put(arg2, arg1);
                case 2:
                    return arg1;
            }
        }
    }

    /** createResourceUid(Landroid/content/res/Resources;ILjava/lang/String;II)Ljava/lang/String; */
    public static Object createResourceUid(Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        arg1 = ((api.android.content.res.Resources) arg1).getResourcePackageName(arg2);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        iA0 = 45;
        ((api.java.lang.StringBuilder) o0).append$3(iA0);
        ((api.java.lang.StringBuilder) o0).append(arg3);
        ((api.java.lang.StringBuilder) o0).append$3(iA0);
        ((api.java.lang.StringBuilder) o0).append(arg4);
        ((api.java.lang.StringBuilder) o0).append$3(iA0);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        ((api.java.lang.StringBuilder) o0).append$3(iA0);
        ((api.java.lang.StringBuilder) o0).append(arg5);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** findFromCache(Landroid/content/res/Resources;II)Landroid/graphics/Typeface; */
    public static Object findFromCache(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        arg1 = api.androidx.core.graphics.TypefaceCompat.findFromCache(arg1, arg2, o0, i1, arg3);
        return arg1;
    }

    /** findFromCache(Landroid/content/res/Resources;ILjava/lang/String;II)Landroid/graphics/Typeface; */
    public static Object findFromCache$2(Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.graphics.TypefaceCompat.sTypefaceCache;
        arg1 = api.androidx.core.graphics.TypefaceCompat.createResourceUid(arg1, arg2, arg3, arg4, arg5);
        arg1 = ((api.androidx.collection.LruCache) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.android.graphics.Typeface.class);
        return arg1;
    }

    /** getBestFontFromFamily(Landroid/content/Context;Landroid/graphics/Typeface;I)Landroid/graphics/Typeface; */
    public static Object getBestFontFromFamily(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl;
                    arg2 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) o0).getFontFamily(arg2);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) o0).createFromFontFamilyFilesResourceEntry(arg1, arg2, o1, arg3);
                    return arg1;
            }
        }
    }

    /** getSystemFontFamily(Ljava/lang/String;)Landroid/graphics/Typeface; */
    public static Object getSystemFontFamily(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    i1 = ((api.java.lang.String) arg1).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                    arg1 = api.android.graphics.Typeface.create$2(arg1, i1);
                    o2 = api.android.graphics.Typeface.DEFAULT;
                    o1 = api.android.graphics.Typeface.create(o2, i1);
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    i1 = ((api.android.graphics.Typeface) arg1).$equals(o1);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    o0 = arg1;
                case 6:
                    return o0;
            }
        }
    }
}
