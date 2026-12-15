package lowered.androidx.core.graphics;

/** TypefaceCompatApi24Impl.java (androidx.core.graphics.TypefaceCompatApi24Impl) */
public final class TypefaceCompatApi24Impl {
    public static final String ADD_FONT_WEIGHT_STYLE_METHOD = "addFontWeightStyle";
    public static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
    public static final String FONT_FAMILY_CLASS = "android.graphics.FontFamily";
    public static final String TAG = "TypefaceCompatApi24Impl";
    /** Ljava/lang/reflect/Method; */
    public static Object sAddFontWeightStyle;
    /** Ljava/lang/reflect/Method; */
    public static Object sCreateFromFamiliesWithDefault;
    /** Ljava/lang/Class; */
    public static Object sFontFamily;
    /** Ljava/lang/reflect/Constructor; */
    public static Object sFontFamilyCtor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = "android.graphics.FontFamily";
                        o1 = api.java.lang.Class.forName(o1);
                        o2 = ((api.java.lang.Class) o1).getConstructor(o0);
                        o3 = "addFontWeightStyle";
                        o4 = api.java.nio.ByteBuffer.class;
                        o5 = api.java.lang.Integer.TYPE;
                        o6 = api.java.util.List.class;
                        o7 = api.java.lang.Boolean.TYPE;
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o4, (api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o5, (api.java.lang.Class) o7};
                        o3 = ((api.java.lang.Class) o1).getMethod(o3, o4);
                        i4 = 1;
                        o4 = api.java.lang.reflect.Array.newInstance(o1, i4);
                        o5 = api.android.graphics.Typeface.class;
                        o6 = "createFromFamiliesWithDefault";
                        o4 = ((api.java.lang.Object) o4).$getClass();
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o4};
                        o0 = ((api.java.lang.Class) o5).getMethod(o6, o4);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o8 = o2;
                    o2 = o0;
                    o0 = o8;
                    block = 6; continue;
                case 3:
                    o1 = caughtError;
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                case 5:
                    o2 = ((api.java.lang.Object) o1).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    o3 = "TypefaceCompatApi24Impl";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o2, o1);
                    o1 = o0;
                    o2 = o1;
                    o3 = o2;
                case 6:
                    api.androidx.core.graphics.TypefaceCompatApi24Impl.sFontFamilyCtor = o0;
                    api.androidx.core.graphics.TypefaceCompatApi24Impl.sFontFamily = o1;
                    api.androidx.core.graphics.TypefaceCompatApi24Impl.sAddFontWeightStyle = o3;
                    api.androidx.core.graphics.TypefaceCompatApi24Impl.sCreateFromFamiliesWithDefault = o2;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).$init();
        return;
    }

    /** addFontWeightStyle(Ljava/lang/Object;Ljava/nio/ByteBuffer;IIZ)Z */
    public static int addFontWeightStyle(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null, oA3 = null, oA4 = null;
        int i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.core.graphics.TypefaceCompatApi24Impl.sAddFontWeightStyle;
                        oA2 = api.java.lang.Integer.valueOf(arg3);
                        oA3 = api.java.lang.Integer.valueOf(arg4);
                        oA4 = api.java.lang.Boolean.valueOf(arg5);
                        i1 = 0;
                        o1 = null;
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) oA2, (api.java.lang.Object) o1, (api.java.lang.Object) oA3, (api.java.lang.Object) oA4};
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                        iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return iA0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** createFromFamiliesWithDefault(Ljava/lang/Object;)Landroid/graphics/Typeface; */
    public static Object createFromFamiliesWithDefault(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.androidx.core.graphics.TypefaceCompatApi24Impl.sFontFamily;
                        i2 = 1;
                        o1 = api.java.lang.reflect.Array.newInstance(o1, i2);
                        i2 = 0;
                        o2 = null;
                        api.java.lang.reflect.Array.set(o1, i2, arg1);
                        arg1 = api.androidx.core.graphics.TypefaceCompatApi24Impl.sCreateFromFamiliesWithDefault;
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                        arg1 = ((api.java.lang.reflect.Method) arg1).invoke(o0, o1);
                        arg1 = bridge.Runtime.cast(arg1, api.android.graphics.Typeface.class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    return o0;
            }
        }
    }

    /** isUsable()Z */
    public static int isUsable() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.graphics.TypefaceCompatApi24Impl.sAddFontWeightStyle;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o1 = "TypefaceCompatApi24Impl";
                    o2 = "Unable to collect necessary private methods.Fallback to legacy implementation.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o1, o2);
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** newFamily()Ljava/lang/Object; */
    public static Object newFamily() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.androidx.core.graphics.TypefaceCompatApi24Impl.sFontFamilyCtor;
                        o0 = ((api.java.lang.reflect.Constructor) o1).newInstance(o0);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return o0;
            }
        }
    }

    /** createFromFontFamilyFilesResourceEntry(Landroid/content/Context;Landroidx/core/content/res/FontResourcesParserCompat$FontFamilyFilesResourceEntry;Landroid/content/res/Resources;I)Landroid/graphics/Typeface; */
    public static Object createFromFontFamilyFilesResourceEntry(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA4 = api.androidx.core.graphics.TypefaceCompatApi24Impl.newFamily();
                    i0 = 0;
                    o0 = null;
                    if (oA4 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg2 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry) arg2).getEntries();
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 9; continue; }
                case 4:
                    o3 = ((Object[]) arg2)[i2];
                    i4 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o3).getResourceId();
                    o4 = api.androidx.core.graphics.TypefaceCompatUtil.copyToDirectBuffer(arg1, arg3, i4);
                    if (o4 != null) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    i5 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o3).getTtcIndex();
                    i6 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o3).getWeight();
                    i3 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o3).isItalic();
                    i3 = api.androidx.core.graphics.TypefaceCompatApi24Impl.addFontWeightStyle(oA4, o4, i5, i6, i3);
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    return o0;
                case 8:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 9:
                    arg1 = api.androidx.core.graphics.TypefaceCompatApi24Impl.createFromFamiliesWithDefault(oA4);
                    return arg1;
            }
        }
    }

    /** createFromFontInfo(Landroid/content/Context;Landroid/os/CancellationSignal;[Landroidx/core/provider/FontsContractCompat$FontInfo;I)Landroid/graphics/Typeface; */
    public static Object createFromFontInfo(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.graphics.TypefaceCompatApi24Impl.newFamily();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = api.androidx.collection.SimpleArrayMap.$allocate();
                    ((api.androidx.collection.SimpleArrayMap) o2).$init();
                    i3 = java.lang.reflect.Array.getLength(arg3);
                    i4 = 0;
                    o4 = null;
                case 3:
                    if (i4 >= i3) { block = 11; continue; }
                case 4:
                    o5 = ((Object[]) arg3)[i4];
                    o6 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o5).getUri();
                    o7 = ((api.androidx.collection.SimpleArrayMap) o2).get(o6);
                    o7 = bridge.Runtime.cast(o7, api.java.nio.ByteBuffer.class);
                    if (o7 != null) { block = 6; continue; }
                case 5:
                    o7 = api.androidx.core.graphics.TypefaceCompatUtil.mmap(arg1, arg2, o6);
                    ((api.androidx.collection.SimpleArrayMap) o2).put(o6, o7);
                case 6:
                    if (o7 != null) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    i6 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o5).getTtcIndex();
                    i8 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o5).getWeight();
                    i5 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o5).isItalic();
                    i5 = api.androidx.core.graphics.TypefaceCompatApi24Impl.addFontWeightStyle(o0, o7, i6, i8, i5);
                    if (i5 != 0) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    i4 = i4 + 1;
                    block = 3; continue;
                case 11:
                    arg1 = api.androidx.core.graphics.TypefaceCompatApi24Impl.createFromFamiliesWithDefault(o0);
                    if (arg1 != null) { block = 13; continue; }
                case 12:
                    return o1;
                case 13:
                    arg1 = api.android.graphics.Typeface.create(arg1, arg4);
                    return arg1;
            }
        }
    }

    /** createWeightStyle(Landroid/content/Context;Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface; */
    public static Object createWeightStyle(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.core.graphics.WeightTypefaceApi21.createWeightStyle(arg2, arg3, arg4);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).$parent$createWeightStyle(arg1, arg2, arg3, arg4);
                case 5:
                    return o0;
            }
        }
    }
}
