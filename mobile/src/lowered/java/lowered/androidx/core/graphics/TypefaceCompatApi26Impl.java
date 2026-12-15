package lowered.androidx.core.graphics;

/** TypefaceCompatApi26Impl.java (androidx.core.graphics.TypefaceCompatApi26Impl) */
public final class TypefaceCompatApi26Impl {
    public static final String ABORT_CREATION_METHOD = "abortCreation";
    public static final String ADD_FONT_FROM_ASSET_MANAGER_METHOD = "addFontFromAssetManager";
    public static final String ADD_FONT_FROM_BUFFER_METHOD = "addFontFromBuffer";
    public static final String CREATE_FROM_FAMILIES_WITH_DEFAULT_METHOD = "createFromFamiliesWithDefault";
    public static final String FONT_FAMILY_CLASS = "android.graphics.FontFamily";
    public static final String FREEZE_METHOD = "freeze";
    public static final int RESOLVE_BY_FONT_TABLE = -1;
    public static final String TAG = "TypefaceCompatApi26Impl";
    /** Ljava/lang/reflect/Method; */
    public Object mAbortCreation;
    /** Ljava/lang/reflect/Method; */
    public Object mAddFontFromAssetManager;
    /** Ljava/lang/reflect/Method; */
    public Object mAddFontFromBuffer;
    /** Ljava/lang/reflect/Method; */
    public Object mCreateFromFamiliesWithDefault;
    /** Ljava/lang/Class; */
    public Object mFontFamily;
    /** Ljava/lang/reflect/Constructor; */
    public Object mFontFamilyCtor;
    /** Ljava/lang/reflect/Method; */
    public Object mFreeze;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.graphics.TypefaceCompatApi21Impl) self).$init();
                case 1:
                    try {
                        o0 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).obtainFontFamily();
                        o1 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).obtainFontFamilyCtor(o0);
                        o2 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).obtainAddFontFromAssetManagerMethod(o0);
                        o3 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).obtainAddFontFromBufferMethod(o0);
                        o4 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).obtainFreezeMethod(o0);
                        o5 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).obtainAbortCreationMethod(o0);
                        o6 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).obtainCreateFromFamiliesWithDefaultMethod(o0);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = caughtError;
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unable to collect necessary methods for class ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.java.lang.Object) o0).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = "TypefaceCompatApi26Impl";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o1, o0);
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                    o2 = o1;
                    o3 = o2;
                    o4 = o3;
                    o5 = o4;
                    o6 = o5;
                case 6:
                    ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mFontFamily = o0;
                    ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mFontFamilyCtor = o1;
                    ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mAddFontFromAssetManager = o2;
                    ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mAddFontFromBuffer = o3;
                    ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mFreeze = o4;
                    ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mAbortCreation = o5;
                    ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mCreateFromFamiliesWithDefault = o6;
                    return;
            }
        }
    }

    /** abortCreation(Ljava/lang/Object;)V */
    public static void abortCreation(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mAbortCreation;
                        i1 = 0;
                        o1 = null;
                        ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 1; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    return;
            }
        }
    }

    /** addFontFromAssetManager(Landroid/content/Context;Ljava/lang/Object;Ljava/lang/String;III[Landroid/graphics/fonts/FontVariationAxis;)Z */
    public static int addFontFromAssetManager(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = self;
                case 1:
                    try {
                        o2 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) o1).mAddFontFromAssetManager;
                        o3 = ((api.android.content.Context) arg1).getAssets();
                        o5 = api.java.lang.Integer.valueOf(i0);
                        o6 = api.java.lang.Boolean.FALSE;
                        o7 = api.java.lang.Integer.valueOf(arg4);
                        o8 = api.java.lang.Integer.valueOf(arg5);
                        o9 = api.java.lang.Integer.valueOf(arg6);
                        o4 = arg3;
                        o10 = arg7;
                        o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3, (api.java.lang.Object) o4, (api.java.lang.Object) o5, (api.java.lang.Object) o6, (api.java.lang.Object) o7, (api.java.lang.Object) o8, (api.java.lang.Object) o9, (api.java.lang.Object) o10};
                        o4 = arg2;
                        o2 = ((api.java.lang.reflect.Method) o2).invoke(arg2, o3);
                        o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                        i0 = ((api.java.lang.Boolean) o2).booleanValue();
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return i0;
            }
        }
    }

    /** addFontFromBuffer(Ljava/lang/Object;Ljava/nio/ByteBuffer;III)Z */
    public static int addFontFromBuffer(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null, oA4 = null, oA5 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mAddFontFromBuffer;
                        oA3 = api.java.lang.Integer.valueOf(arg3);
                        oA4 = api.java.lang.Integer.valueOf(arg4);
                        oA5 = api.java.lang.Integer.valueOf(arg5);
                        i1 = 0;
                        o1 = null;
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) oA3, (api.java.lang.Object) o1, (api.java.lang.Object) oA4, (api.java.lang.Object) oA5};
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** freeze(Ljava/lang/Object;)Z */
    public static int freeze(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mFreeze;
                        i1 = 0;
                        o1 = null;
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 2; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** isFontFamilyPrivateAPIAvailable()Z */
    public static int isFontFamilyPrivateAPIAvailable(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mAddFontFromAssetManager;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "TypefaceCompatApi26Impl";
                    o1 = "Unable to collect necessary private methods. Fallback to legacy implementation.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                case 2:
                    o0 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mAddFontFromAssetManager;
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
    public static Object newFamily(Object self) throws Throwable {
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
                        o1 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mFontFamilyCtor;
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

    /** createFromFamiliesWithDefault(Ljava/lang/Object;)Landroid/graphics/Typeface; */
    public static Object createFromFamiliesWithDefault(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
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
                        o1 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mFontFamily;
                        i2 = 1;
                        o1 = api.java.lang.reflect.Array.newInstance(o1, i2);
                        i2 = 0;
                        o2 = null;
                        api.java.lang.reflect.Array.set(o1, i2, arg1);
                        arg1 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).mCreateFromFamiliesWithDefault;
                        i2 = -1;
                        o3 = api.java.lang.Integer.valueOf(i2);
                        o2 = api.java.lang.Integer.valueOf(i2);
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o3, (api.java.lang.Object) o2};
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

    /** createFromFontFamilyFilesResourceEntry(Landroid/content/Context;Landroidx/core/content/res/FontResourcesParserCompat$FontFamilyFilesResourceEntry;Landroid/content/res/Resources;I)Landroid/graphics/Typeface; */
    public static Object createFromFontFamilyFilesResourceEntry(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, oA4 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).isFontFamilyPrivateAPIAvailable();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.core.graphics.TypefaceCompatApi21Impl) self).$parent$createFromFontFamilyFilesResourceEntry(arg1, arg2, arg3, arg4);
                    return arg1;
                case 2:
                    arg3 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).newFamily();
                    arg4 = 0;
                    oA4 = null;
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    return oA4;
                case 4:
                    arg2 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFamilyFilesResourceEntry) arg2).getEntries();
                    i8 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 0;
                    o0 = null;
                    i9 = i0;
                case 5:
                    if (i9 >= i8) { block = 9; continue; }
                case 6:
                    o0 = ((Object[]) arg2)[i9];
                    o3 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o0).getFileName();
                    i4 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o0).getTtcIndex();
                    i5 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o0).getWeight();
                    i6 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o0).isItalic();
                    o0 = ((api.androidx.core.content.res.FontResourcesParserCompat$FontFileResourceEntry) o0).getVariationSettings();
                    o7 = api.android.graphics.fonts.FontVariationAxis.fromFontVariationSettings(o0);
                    o0 = self;
                    o1 = arg1;
                    o2 = arg3;
                    i0 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) o0).addFontFromAssetManager(o1, o2, o3, i4, i5, i6, o7);
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).abortCreation(arg3);
                    return oA4;
                case 8:
                    i9 = i9 + 1;
                    block = 5; continue;
                case 9:
                    iA1 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).freeze(arg3);
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    return oA4;
                case 11:
                    arg1 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).createFromFamiliesWithDefault(arg3);
                    return arg1;
            }
        }
    }

    /** createFromFontInfo(Landroid/content/Context;Landroid/os/CancellationSignal;[Landroidx/core/provider/FontsContractCompat$FontInfo;I)Landroid/graphics/Typeface; */
    public static Object createFromFontInfo(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 >= i2) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).isFontFamilyPrivateAPIAvailable();
                    if (i0 != 0) { block = 18; continue; }
                case 3:
                    arg3 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).findBestInfo(arg3, arg4);
                    arg1 = ((api.android.content.Context) arg1).getContentResolver();
                case 4:
                    try {
                        oA4 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) arg3).getUri();
                        o0 = "r";
                        arg1 = ((api.android.content.ContentResolver) arg1).openFileDescriptor(oA4, o0, arg2);
                        if (arg1 != null) { block = 8; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 5:
                    try {
                        if (arg1 == null) { block = 7; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 6:
                    try {
                        ((api.android.os.ParcelFileDescriptor) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 7:
                    return o1;
                case 8:
                    try {
                        arg2 = api.android.graphics.Typeface$Builder.$allocate();
                        oA4 = ((api.android.os.ParcelFileDescriptor) arg1).getFileDescriptor();
                        ((api.android.graphics.Typeface$Builder) arg2).$init(oA4);
                        arg4 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) arg3).getWeight();
                        arg2 = ((api.android.graphics.Typeface$Builder) arg2).setWeight(arg4);
                        iA3 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) arg3).isItalic();
                        arg2 = ((api.android.graphics.Typeface$Builder) arg2).setItalic(iA3);
                        arg2 = ((api.android.graphics.Typeface$Builder) arg2).build();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        ((api.android.os.ParcelFileDescriptor) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 10:
                    return arg2;
                case 11:
                    arg2 = caughtError;
                case 12:
                    try {
                        ((api.android.os.ParcelFileDescriptor) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 14; continue;
                    }
                case 13:
                    block = 16; continue;
                case 14:
                    arg1 = caughtError;
                case 15:
                    try {
                        ((api.java.lang.Throwable) arg2).addSuppressed(arg1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 16:
                    try {
                        throw (Throwable) arg2;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 17:
                    return o1;
                case 18:
                    arg1 = api.androidx.core.graphics.TypefaceCompatUtil.readFontInfoIntoByteBuffer(arg1, arg3, arg2);
                    arg2 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).newFamily();
                    if (arg2 != null) { block = 20; continue; }
                case 19:
                    return o1;
                case 20:
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    i3 = 0;
                    o3 = null;
                    i9 = i3;
                case 21:
                    if (i9 >= i0) { block = 28; continue; }
                case 22:
                    o4 = ((Object[]) arg3)[i9];
                    o5 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o4).getUri();
                    o5 = ((api.java.util.Map) arg1).get(o5);
                    o5 = bridge.Runtime.cast(o5, api.java.nio.ByteBuffer.class);
                    if (o5 != null) { block = 24; continue; }
                case 23:
                    block = 27; continue;
                case 24:
                    i6 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o4).getTtcIndex();
                    i7 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o4).getWeight();
                    i8 = ((api.androidx.core.provider.FontsContractCompat$FontInfo) o4).isItalic();
                    o3 = self;
                    o4 = arg2;
                    i3 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) o3).addFontFromBuffer(o4, o5, i6, i7, i8);
                    if (i3 != 0) { block = 26; continue; }
                case 25:
                    ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).abortCreation(arg2);
                    return o1;
                case 26:
                    i3 = i2;
                case 27:
                    i9 = i9 + 1;
                    block = 21; continue;
                case 28:
                    if (i3 != 0) { block = 30; continue; }
                case 29:
                    ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).abortCreation(arg2);
                    return o1;
                case 30:
                    iA1 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).freeze(arg2);
                    if (iA1 != 0) { block = 32; continue; }
                case 31:
                    return o1;
                case 32:
                    arg1 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).createFromFamiliesWithDefault(arg2);
                    if (arg1 != null) { block = 34; continue; }
                case 33:
                    return o1;
                case 34:
                    arg1 = api.android.graphics.Typeface.create(arg1, arg4);
                    return arg1;
            }
        }
    }

    /** createFromResourcesFontFile(Landroid/content/Context;Landroid/content/res/Resources;ILjava/lang/String;I)Landroid/graphics/Typeface; */
    public static Object createFromResourcesFontFile(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, oA3 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).isFontFamilyPrivateAPIAvailable();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.core.graphics.TypefaceCompatBaseImpl) self).$parent$createFromResourcesFontFile(arg1, arg2, arg3, arg4, arg5);
                    return arg1;
                case 2:
                    arg2 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).newFamily();
                    arg3 = 0;
                    oA3 = null;
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return oA3;
                case 4:
                    i6 = -1;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = -1;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg4;
                    iA1 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) o0).addFontFromAssetManager(o1, o2, o3, i4, i5, i6, o7);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).abortCreation(arg2);
                    return oA3;
                case 6:
                    iA1 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).freeze(arg2);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    return oA3;
                case 8:
                    arg1 = ((api.androidx.core.graphics.TypefaceCompatApi26Impl) self).createFromFamiliesWithDefault(arg2);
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
                        o0 = api.androidx.core.graphics.WeightTypefaceApi26.createWeightStyle(arg2, arg3, arg4);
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
                    o0 = ((api.androidx.core.graphics.TypefaceCompatApi21Impl) self).$parent$createWeightStyle(arg1, arg2, arg3, arg4);
                case 5:
                    return o0;
            }
        }
    }

    /** obtainAbortCreationMethod(Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object obtainAbortCreationMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "abortCreation";
        i1 = 0;
        o1 = null;
        arg1 = ((api.java.lang.Class) arg1).getMethod(o0, o1);
        return arg1;
    }

    /** obtainAddFontFromAssetManagerMethod(Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object obtainAddFontFromAssetManagerMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o6 = api.java.lang.Integer.TYPE;
        o3 = api.java.lang.Boolean.TYPE;
        o7 = api.android.graphics.fonts.FontVariationAxis[].class;
        o0 = api.android.content.res.AssetManager.class;
        o1 = api.java.lang.String.class;
        o2 = o6;
        o4 = o6;
        o5 = o6;
        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0, (api.java.lang.Class) o1, (api.java.lang.Class) o2, (api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o7};
        o1 = "addFontFromAssetManager";
        arg1 = ((api.java.lang.Class) arg1).getMethod(o1, o0);
        return arg1;
    }

    /** obtainAddFontFromBufferMethod(Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object obtainAddFontFromBufferMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.java.lang.Integer.TYPE;
        o1 = api.android.graphics.fonts.FontVariationAxis[].class;
        o2 = api.java.nio.ByteBuffer.class;
        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o2, (api.java.lang.Class) o0, (api.java.lang.Class) o1, (api.java.lang.Class) o0, (api.java.lang.Class) o0};
        o1 = "addFontFromBuffer";
        arg1 = ((api.java.lang.Class) arg1).getMethod(o1, o0);
        return arg1;
    }

    /** obtainCreateFromFamiliesWithDefaultMethod(Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object obtainCreateFromFamiliesWithDefaultMethod(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0;
        i0 = 1;
        arg1 = api.java.lang.reflect.Array.newInstance(arg1, i0);
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        o1 = api.java.lang.Integer.TYPE;
        arg1 = new api.java.lang.Class[] {(api.java.lang.Class) arg1, (api.java.lang.Class) o1, (api.java.lang.Class) o1};
        o1 = api.android.graphics.Typeface.class;
        o2 = "createFromFamiliesWithDefault";
        arg1 = ((api.java.lang.Class) o1).getDeclaredMethod(o2, arg1);
        ((api.java.lang.reflect.AccessibleObject) arg1).setAccessible(i0);
        return arg1;
    }

    /** obtainFontFamily()Ljava/lang/Class; */
    public static Object obtainFontFamily(Object self) throws Throwable {
        Object o0 = null;
        o0 = "android.graphics.FontFamily";
        o0 = api.java.lang.Class.forName(o0);
        return o0;
    }

    /** obtainFontFamilyCtor(Ljava/lang/Class;)Ljava/lang/reflect/Constructor; */
    public static Object obtainFontFamilyCtor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.java.lang.Class) arg1).getConstructor(o0);
        return arg1;
    }

    /** obtainFreezeMethod(Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object obtainFreezeMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "freeze";
        i1 = 0;
        o1 = null;
        arg1 = ((api.java.lang.Class) arg1).getMethod(o0, o1);
        return arg1;
    }
}
