package lowered.androidx.core.graphics;

/** TypefaceCompatApi21Impl.java (androidx.core.graphics.TypefaceCompatApi21Impl) */
public final class TypefaceCompatApi21Impl {
    public static final String ADD_FONT_WEIGHT_STYLE_METHOD = "addFontWeightStyle";
    public static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
    public static final String FONT_FAMILY_CLASS = "android.graphics.FontFamily";
    public static final String TAG = "TypefaceCompatApi21Impl";
    /** Ljava/lang/reflect/Method; */
    public static Object sAddFontWeightStyle;
    /** Ljava/lang/reflect/Method; */
    public static Object sCreateFromFamiliesWithDefault;
    /** Ljava/lang/Class; */
    public static Object sFontFamily;
    /** Ljava/lang/reflect/Constructor; */
    public static Object sFontFamilyCtor;
    public static boolean sHasInitBeenCalled;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).$init();
        return;
    }

    /** addFontWeightStyle(Ljava/lang/Object;Ljava/lang/String;IZ)Z */
    public static int addFontWeightStyle(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.core.graphics.TypefaceCompatApi21Impl.init();
                case 1:
                    try {
                        o0 = api.androidx.core.graphics.TypefaceCompatApi21Impl.sAddFontWeightStyle;
                        oA2 = api.java.lang.Integer.valueOf(arg3);
                        oA3 = api.java.lang.Boolean.valueOf(arg4);
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) oA2, (api.java.lang.Object) oA3};
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                        iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return iA0;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                case 5:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** createFromFamiliesWithDefault(Ljava/lang/Object;)Landroid/graphics/Typeface; */
    public static Object createFromFamiliesWithDefault(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.core.graphics.TypefaceCompatApi21Impl.init();
                case 1:
                    try {
                        o0 = api.androidx.core.graphics.TypefaceCompatApi21Impl.sFontFamily;
                        i1 = 1;
                        o0 = api.java.lang.reflect.Array.newInstance(o0, i1);
                        i1 = 0;
                        o1 = null;
                        api.java.lang.reflect.Array.set(o0, i1, arg1);
                        arg1 = api.androidx.core.graphics.TypefaceCompatApi21Impl.sCreateFromFamiliesWithDefault;
                        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                        i1 = 0;
                        o1 = null;
                        arg1 = ((api.java.lang.reflect.Method) arg1).invoke(o1, o0);
                        arg1 = bridge.Runtime.cast(arg1, api.android.graphics.Typeface.class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                case 5:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getFile(Landroid/os/ParcelFileDescriptor;)Ljava/io/File; */
    public static Object getFile(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "/proc/self/fd/";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        iA1 = ((api.android.os.ParcelFileDescriptor) arg1).getFd();
                        ((api.java.lang.StringBuilder) o1).append(iA1);
                        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                        arg1 = api.android.system.Os.readlink(arg1);
                        o1 = api.android.system.Os.stat(arg1);
                        i1 = ((api.android.system.StructStat) o1).st_mode;
                        i1 = api.android.system.OsConstants.S_ISREG(i1);
                        if (i1 == 0) { block = 4; continue; }
                    } catch (caught.api.android.system.ErrnoException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o1 = api.java.io.File.$allocate();
                        ((api.java.io.File) o1).$init(arg1);
                    } catch (caught.api.android.system.ErrnoException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o1;
                case 4:
                    return o0;
            }
        }
    }

    /** init()V */
    public static void init() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.graphics.TypefaceCompatApi21Impl.sHasInitBeenCalled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    api.androidx.core.graphics.TypefaceCompatApi21Impl.sHasInitBeenCalled = i0;
                    i1 = 0;
                    o1 = null;
                case 3:
                    try {
                        o2 = "android.graphics.FontFamily";
                        o2 = api.java.lang.Class.forName(o2);
                        o3 = ((api.java.lang.Class) o2).getConstructor(o1);
                        o4 = "addFontWeightStyle";
                        o5 = api.java.lang.String.class;
                        o6 = api.java.lang.Integer.TYPE;
                        o7 = api.java.lang.Boolean.TYPE;
                        o5 = new api.java.lang.Class[] {(api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o7};
                        o4 = ((api.java.lang.Class) o2).getMethod(o4, o5);
                        o0 = api.java.lang.reflect.Array.newInstance(o2, i0);
                        o5 = api.android.graphics.Typeface.class;
                        o6 = "createFromFamiliesWithDefault";
                        o0 = ((api.java.lang.Object) o0).$getClass();
                        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0};
                        o1 = ((api.java.lang.Class) o5).getMethod(o6, o0);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o0 = o1;
                    o1 = o3;
                    block = 8; continue;
                case 5:
                    o0 = caughtError;
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                case 7:
                    o2 = ((api.java.lang.Object) o0).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    o3 = "TypefaceCompatApi21Impl";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o3, o2, o0);
                    o0 = o1;
                    o2 = o0;
                    o4 = o2;
                case 8:
                    api.androidx.core.graphics.TypefaceCompatApi21Impl.sFontFamilyCtor = o1;
                    api.androidx.core.graphics.TypefaceCompatApi21Impl.sFontFamily = o2;
                    api.androidx.core.graphics.TypefaceCompatApi21Impl.sAddFontWeightStyle = o4;
                    api.androidx.core.graphics.TypefaceCompatApi21Impl.sCreateFromFamiliesWithDefault = o0;
                    return;
            }
        }
    }

    /** newFamily()Ljava/lang/Object; */
    public static Object newFamily() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.core.graphics.TypefaceCompatApi21Impl.init();
                case 1:
                    try {
                        o0 = api.androidx.core.graphics.TypefaceCompatApi21Impl.sFontFamilyCtor;
                        i1 = 0;
                        o1 = null;
                        o0 = ((api.java.lang.reflect.Constructor) o0).newInstance(o1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o0;
                case 3:
                    o0 = caughtError;
                    block = 6; continue;
                case 4:
                    o0 = caughtError;
                    block = 6; continue;
                case 5:
                    o0 = caughtError;
                case 6:
                    o1 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o1).$init$2(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** createFromFontFamilyFilesResourceEntry(Landroid/content/Context;Landroidx/core/content/res/FontResourcesParserCompat$FontFamilyFilesResourceEntry;Landroid/content/res/Resources;I)Landroid/graphics/Typeface; */
    public static Object createFromFontFamilyFilesResourceEntry(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA4 = api.androidx.core.graphics.TypefaceCompatApi21Impl.newFamily();
                    arg2 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry) arg2).getEntries();
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 13; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i1];
                    o3 = api.androidx.core.graphics.TypefaceCompatUtil.getTempFile(arg1);
                    i4 = 0;
                    o4 = null;
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    return o4;
                case 4:
                    try {
                        i5 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o2).getResourceId();
                        i5 = api.androidx.core.graphics.TypefaceCompatUtil.copyToFile(o3, arg3, i5);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    if (i5 != 0) { block = 7; continue; }
                case 6:
                    ((api.java.io.File) o3).delete();
                    return o4;
                case 7:
                    try {
                        o5 = ((api.java.io.File) o3).getPath();
                        i6 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o2).getWeight();
                        i2 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o2).isItalic();
                        i2 = api.androidx.core.graphics.TypefaceCompatApi21Impl.addFontWeightStyle(oA4, o5, i6, i2);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    ((api.java.io.File) o3).delete();
                    return o4;
                case 10:
                    ((api.java.io.File) o3).delete();
                    i1 = i1 + 1;
                    block = 1; continue;
                case 11:
                    arg1 = caughtError;
                    ((api.java.io.File) o3).delete();
                    throw (Throwable) arg1;
                case 12:
                    ((api.java.io.File) o3).delete();
                    return o4;
                case 13:
                    arg1 = api.androidx.core.graphics.TypefaceCompatApi21Impl.createFromFamiliesWithDefault(oA4);
                    return arg1;
            }
        }
    }

    /** createFromFontInfo(Landroid/content/Context;Landroid/os/CancellationSignal;[Landroidx/core/provider/FontsContractCompat$FontInfo;I)Landroid/graphics/Typeface; */
    public static Object createFromFontInfo(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    arg3 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).findBestInfo(arg3, arg4);
                    oA4 = ((api.android.content.Context) arg1).getContentResolver();
                case 3:
                    try {
                        arg3 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) arg3).getUri();
                        o0 = "r";
                        arg2 = ((api.android.content.ContentResolver) oA4).openFileDescriptor(arg3, o0, arg2);
                        if (arg2 != null) { block = 7; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 4:
                    try {
                        if (arg2 == null) { block = 6; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 5:
                    try {
                        ((api.android.os.ParcelFileDescriptor) arg2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 6:
                    return o2;
                case 7:
                    try {
                        arg3 = ((api.androidx.core.graphics.TypefaceCompatApi21Impl) self).getFile(arg2);
                        if (arg3 == null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 8:
                    try {
                        arg4 = ((api.java.io.File) arg3).canRead();
                        if (arg4 != 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 9:
                    try {
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 10:
                    try {
                        arg1 = api.android.graphics.Typeface.createFromFile(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 11:
                    try {
                        ((api.android.os.ParcelFileDescriptor) arg2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 12:
                    return arg1;
                case 13:
                    arg1 = caughtError;
                    block = 25; continue;
                case 14:
                    try {
                        arg3 = api.java.io.FileInputStream.$allocate();
                        oA4 = ((api.android.os.ParcelFileDescriptor) arg2).getFileDescriptor();
                        ((api.java.io.FileInputStream) arg3).$init$3(oA4);
                        arg3 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.b(arg3, oA4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 15:
                    try {
                        arg1 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).$parent$createFromInputStream(arg1, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 16:
                    try {
                        ((api.java.io.FileInputStream) arg3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 17:
                    try {
                        ((api.android.os.ParcelFileDescriptor) arg2).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 18:
                    return arg1;
                case 19:
                    arg1 = caughtError;
                case 20:
                    try {
                        ((api.java.io.FileInputStream) arg3).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 22; continue;
                    }
                case 21:
                    block = 24; continue;
                case 22:
                    arg3 = caughtError;
                case 23:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 24:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 25:
                    try {
                        ((api.android.os.ParcelFileDescriptor) arg2).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 27; continue;
                    }
                case 26:
                    block = 29; continue;
                case 27:
                    arg2 = caughtError;
                case 28:
                    try {
                        ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    try {
                        throw (Throwable) arg1;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 30:
                    return o2;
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
