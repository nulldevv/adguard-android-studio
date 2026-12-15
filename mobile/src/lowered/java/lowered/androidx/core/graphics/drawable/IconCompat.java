package lowered.androidx.core.graphics.drawable;

/** IconCompat.java (androidx.core.graphics.drawable.IconCompat) */
public final class IconCompat {
    public static final float ADAPTIVE_ICON_INSET_FACTOR = 0x1.0000000000000p-2f;
    public static final int AMBIENT_SHADOW_ALPHA = 30;
    public static final float BLUR_FACTOR = 0x1.5555560000000p-7f;
    /** Landroid/graphics/PorterDuff$Mode; */
    public static Object DEFAULT_TINT_MODE;
    public static final float DEFAULT_VIEW_PORT_SCALE = 0x1.5555560000000p-1f;
    public static final String EXTRA_INT1 = "int1";
    public static final String EXTRA_INT2 = "int2";
    public static final String EXTRA_OBJ = "obj";
    public static final String EXTRA_STRING1 = "string1";
    public static final String EXTRA_TINT_LIST = "tint_list";
    public static final String EXTRA_TINT_MODE = "tint_mode";
    public static final String EXTRA_TYPE = "type";
    public static final float ICON_DIAMETER_FACTOR = 0x1.d555560000000p-1f;
    public static final int KEY_SHADOW_ALPHA = 61;
    public static final float KEY_SHADOW_OFFSET_FACTOR = 0x1.5555560000000p-6f;
    public static final String TAG = "IconCompat";
    public static final int TYPE_ADAPTIVE_BITMAP = 5;
    public static final int TYPE_BITMAP = 1;
    public static final int TYPE_DATA = 3;
    public static final int TYPE_RESOURCE = 2;
    public static final int TYPE_UNKNOWN = -1;
    public static final int TYPE_URI = 4;
    public static final int TYPE_URI_ADAPTIVE_BITMAP = 6;
    /** [B */
    public byte[] mData;
    public int mInt1;
    public int mInt2;
    /** Ljava/lang/Object; */
    public Object mObj1;
    /** Landroid/os/Parcelable; */
    public Object mParcelable;
    public String mString1;
    /** Landroid/content/res/ColorStateList; */
    public Object mTintList;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object mTintMode;
    public String mTintModeStr;
    public int mType;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.PorterDuff$Mode.SRC_IN;
        api.androidx.core.graphics.drawable.IconCompat.DEFAULT_TINT_MODE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.versionedparcelable.CustomVersionedParcelable) self).$init();
        i0 = -1;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mType = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mData = o0;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mParcelable = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mInt1 = i1;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mInt2 = i1;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mTintList = o0;
        o1 = api.androidx.core.graphics.drawable.IconCompat.DEFAULT_TINT_MODE;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mTintMode = o1;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mTintModeStr = o0;
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.versionedparcelable.CustomVersionedParcelable) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mData = o0;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mParcelable = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mInt1 = i1;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mInt2 = i1;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mTintList = o0;
        o1 = api.androidx.core.graphics.drawable.IconCompat.DEFAULT_TINT_MODE;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mTintMode = o1;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mTintModeStr = o0;
        ((api.androidx.core.graphics.drawable.IconCompat) self).mType = arg1;
        return;
    }

    /** createFromBundle(Landroid/os/Bundle;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object createFromBundle(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    i0 = ((api.android.os.BaseBundle) arg1).getInt(o0);
                    o1 = api.androidx.core.graphics.drawable.IconCompat.$allocate();
                    ((api.androidx.core.graphics.drawable.IconCompat) o1).$init(i0);
                    o2 = "int1";
                    i2 = ((api.android.os.BaseBundle) arg1).getInt(o2);
                    ((api.androidx.core.graphics.drawable.IconCompat) o1).mInt1 = i2;
                    o2 = "int2";
                    i2 = ((api.android.os.BaseBundle) arg1).getInt(o2);
                    ((api.androidx.core.graphics.drawable.IconCompat) o1).mInt2 = i2;
                    o2 = "string1";
                    o2 = ((api.android.os.BaseBundle) arg1).getString(o2);
                    ((api.androidx.core.graphics.drawable.IconCompat) o1).mString1 = o2;
                    o2 = "tint_list";
                    i3 = ((api.android.os.BaseBundle) arg1).containsKey(o2);
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.android.os.Bundle) arg1).getParcelable(o2);
                    o2 = bridge.Runtime.cast(o2, api.android.content.res.ColorStateList.class);
                    ((api.androidx.core.graphics.drawable.IconCompat) o1).mTintList = o2;
                case 2:
                    o2 = "tint_mode";
                    i3 = ((api.android.os.BaseBundle) arg1).containsKey(o2);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.android.os.BaseBundle) arg1).getString(o2);
                    o2 = api.android.graphics.PorterDuff$Mode.valueOf(o2);
                    ((api.androidx.core.graphics.drawable.IconCompat) o1).mTintMode = o2;
                case 4:
                    o2 = "obj";
                    switch (i0) {
                        case -1: block = 8; continue;
                        case 0: block = 5; continue;
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 7; continue;
                        case 5: block = 8; continue;
                        case 6: block = 7; continue;
                    }
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "Unknown type ";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append(i0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    o0 = "IconCompat";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, arg1);
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 6:
                    arg1 = ((api.android.os.Bundle) arg1).getByteArray(o2);
                    ((api.androidx.core.graphics.drawable.IconCompat) o1).mObj1 = arg1;
                    block = 9; continue;
                case 7:
                    arg1 = ((api.android.os.BaseBundle) arg1).getString(o2);
                    ((api.androidx.core.graphics.drawable.IconCompat) o1).mObj1 = arg1;
                    block = 9; continue;
                case 8:
                    arg1 = ((api.android.os.Bundle) arg1).getParcelable(o2);
                    ((api.androidx.core.graphics.drawable.IconCompat) o1).mObj1 = arg1;
                case 9:
                    return o1;
            }
        }
    }

    /** createFromIcon(Landroid/content/Context;Landroid/graphics/drawable/Icon;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object createFromIcon(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.util.Preconditions.checkNotNull(arg2);
        arg1 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.createFromIcon(arg1, arg2);
        return arg1;
    }

    /** createFromIcon(Landroid/graphics/drawable/Icon;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object createFromIcon$2(Object arg1) throws Throwable {
        arg1 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.createFromIconInner(arg1);
        return arg1;
    }

    /** createFromIconOrNullIfZeroResId(Landroid/graphics/drawable/Icon;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object createFromIconOrNullIfZeroResId(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getType(arg1);
                    i1 = 2;
                    if (i0 != i1) { block = 3; continue; }
                case 1:
                    i0 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getResId(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 3:
                    arg1 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.createFromIconInner(arg1);
                    return arg1;
            }
        }
    }

    /** createLegacyIconFromAdaptiveIcon(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap; */
    public static Object createLegacyIconFromAdaptiveIcon(Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, oA1 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Bitmap) arg1).getWidth();
                    i1 = ((api.android.graphics.Bitmap) arg1).getHeight();
                    i0 = api.java.lang.Math.min(i0, i1);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = 0x3f2aaaab;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    o1 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o1 = api.android.graphics.Bitmap.createBitmap(i0, i0, o1);
                    o2 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o2).$init(o1);
                    o3 = api.android.graphics.Paint.$allocate();
                    i4 = 3;
                    ((api.android.graphics.Paint) o3).$init(i4);
                    i4 = Float.floatToRawIntBits((float) i0);
                    i5 = 0x3f000000;
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i4));
                    i6 = 0x3f6aaaab;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i5));
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0x3c2aaaab;
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(i4));
                    i7 = 0;
                    o7 = null;
                    ((api.android.graphics.Paint) o3).setColor(i7);
                    i7 = 0x3caaaaab;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i7));
                    i7 = 0x3d000000;
                    i8 = 0;
                    o8 = null;
                    ((api.android.graphics.Paint) o3).setShadowLayer(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i8), Float.intBitsToFloat(i4), i7);
                    ((api.android.graphics.Canvas) o2).drawCircle(Float.intBitsToFloat(i5), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o3);
                    i4 = 0x1e000000;
                    ((api.android.graphics.Paint) o3).setShadowLayer(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i8), Float.intBitsToFloat(i8), i4);
                    ((api.android.graphics.Canvas) o2).drawCircle(Float.intBitsToFloat(i5), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o3);
                    ((api.android.graphics.Paint) o3).clearShadowLayer();
                case 2:
                    arg2 = -16777216;
                    ((api.android.graphics.Paint) o3).setColor(arg2);
                    oA1 = api.android.graphics.BitmapShader.$allocate();
                    o4 = api.android.graphics.Shader$TileMode.CLAMP;
                    ((api.android.graphics.BitmapShader) oA1).$init(arg1, o4, o4);
                    o4 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o4).$init();
                    i7 = ((api.android.graphics.Bitmap) arg1).getWidth();
                    i7 = i7 - i0;
                    i7 = -i7;
                    i7 = Float.floatToRawIntBits((float) i7);
                    i8 = 0x40000000;
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i8));
                    iA0 = ((api.android.graphics.Bitmap) arg1).getHeight();
                    iA0 = iA0 - i0;
                    iA0 = -iA0;
                    iA0 = Float.floatToRawIntBits((float) iA0);
                    iA0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA0) / Float.intBitsToFloat(i8));
                    ((api.android.graphics.Matrix) o4).setTranslate(Float.intBitsToFloat(i7), Float.intBitsToFloat(iA0));
                    ((api.android.graphics.Shader) oA1).setLocalMatrix(o4);
                    ((api.android.graphics.Paint) o3).setShader(oA1);
                    ((api.android.graphics.Canvas) o2).drawCircle(Float.intBitsToFloat(i5), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o3);
                    iA0 = 0;
                    arg1 = null;
                    ((api.android.graphics.Canvas) o2).setBitmap(arg1);
                    return o1;
            }
        }
    }

    /** createWithAdaptiveBitmap(Landroid/graphics/Bitmap;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object createWithAdaptiveBitmap(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        api.androidx.core.util.ObjectsCompat.requireNonNull(arg1);
        o0 = api.androidx.core.graphics.drawable.IconCompat.$allocate();
        i1 = 5;
        ((api.androidx.core.graphics.drawable.IconCompat) o0).$init(i1);
        ((api.androidx.core.graphics.drawable.IconCompat) o0).mObj1 = arg1;
        return o0;
    }

    /** createWithAdaptiveBitmapContentUri(Landroid/net/Uri;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object createWithAdaptiveBitmapContentUri(Object arg1) throws Throwable {
        api.androidx.core.util.ObjectsCompat.requireNonNull(arg1);
        arg1 = ((api.android.net.Uri) arg1).$toString();
        arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithAdaptiveBitmapContentUri(arg1);
        return arg1;
    }

    /** createWithAdaptiveBitmapContentUri(Ljava/lang/String;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object createWithAdaptiveBitmapContentUri$2(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        api.androidx.core.util.ObjectsCompat.requireNonNull(arg1);
        o0 = api.androidx.core.graphics.drawable.IconCompat.$allocate();
        i1 = 6;
        ((api.androidx.core.graphics.drawable.IconCompat) o0).$init(i1);
        ((api.androidx.core.graphics.drawable.IconCompat) o0).mObj1 = arg1;
        return o0;
    }

    /** createWithBitmap(Landroid/graphics/Bitmap;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object createWithBitmap(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        api.androidx.core.util.ObjectsCompat.requireNonNull(arg1);
        o0 = api.androidx.core.graphics.drawable.IconCompat.$allocate();
        i1 = 1;
        ((api.androidx.core.graphics.drawable.IconCompat) o0).$init(i1);
        ((api.androidx.core.graphics.drawable.IconCompat) o0).mObj1 = arg1;
        return o0;
    }

    /** createWithContentUri(Landroid/net/Uri;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object createWithContentUri(Object arg1) throws Throwable {
        api.androidx.core.util.ObjectsCompat.requireNonNull(arg1);
        arg1 = ((api.android.net.Uri) arg1).$toString();
        arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithContentUri(arg1);
        return arg1;
    }

    /** createWithContentUri(Ljava/lang/String;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object createWithContentUri$2(Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        api.androidx.core.util.ObjectsCompat.requireNonNull(arg1);
        o0 = api.androidx.core.graphics.drawable.IconCompat.$allocate();
        i1 = 4;
        ((api.androidx.core.graphics.drawable.IconCompat) o0).$init(i1);
        ((api.androidx.core.graphics.drawable.IconCompat) o0).mObj1 = arg1;
        return o0;
    }

    /** createWithData([BII)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object createWithData(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        api.androidx.core.util.ObjectsCompat.requireNonNull(arg1);
        o0 = api.androidx.core.graphics.drawable.IconCompat.$allocate();
        i1 = 3;
        ((api.androidx.core.graphics.drawable.IconCompat) o0).$init(i1);
        ((api.androidx.core.graphics.drawable.IconCompat) o0).mObj1 = arg1;
        ((api.androidx.core.graphics.drawable.IconCompat) o0).mInt1 = arg2;
        ((api.androidx.core.graphics.drawable.IconCompat) o0).mInt2 = arg3;
        return o0;
    }

    /** createWithResource(Landroid/content/Context;I)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object createWithResource(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        api.androidx.core.util.ObjectsCompat.requireNonNull(arg1);
        o0 = ((api.android.content.Context) arg1).getResources();
        arg1 = ((api.android.content.Context) arg1).getPackageName();
        arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithResource(o0, arg1, arg2);
        return arg1;
    }

    /** createWithResource(Landroid/content/res/Resources;Ljava/lang/String;I)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object createWithResource$2(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.core.util.ObjectsCompat.requireNonNull(arg2);
                    if (arg3 == 0) { block = 7; continue; }
                case 1:
                    o0 = api.androidx.core.graphics.drawable.IconCompat.$allocate();
                    i1 = 2;
                    ((api.androidx.core.graphics.drawable.IconCompat) o0).$init(i1);
                    ((api.androidx.core.graphics.drawable.IconCompat) o0).mInt1 = arg3;
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    try {
                        arg1 = ((api.android.content.res.Resources) arg1).getResourceName(arg3);
                        ((api.androidx.core.graphics.drawable.IconCompat) o0).mObj1 = arg1;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Icon resource cannot be found";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    ((api.androidx.core.graphics.drawable.IconCompat) o0).mObj1 = arg2;
                case 6:
                    ((api.androidx.core.graphics.drawable.IconCompat) o0).mString1 = arg2;
                    return o0;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Drawable resource ID must not be 0";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getResources(Landroid/content/Context;Ljava/lang/String;)Landroid/content/res/Resources; */
    public static Object getResources(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "android";
                    i0 = ((api.java.lang.String) o0).$equals(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.android.content.res.Resources.getSystem();
                    return arg1;
                case 2:
                    arg1 = ((api.android.content.Context) arg1).getPackageManager();
                    i0 = 8192;
                    i1 = 0;
                    o1 = null;
                case 3:
                    try {
                        o0 = ((api.android.content.pm.PackageManager) arg1).getApplicationInfo(arg2, i0);
                        if (o0 == null) { block = 7; continue; }
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.android.content.pm.PackageManager) arg1).getResourcesForApplication$2(o0);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    block = 8; continue;
                case 7:
                    return o1;
                case 8:
                    o0 = "Unable to find pkg=%s for icon";
                    arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                    arg2 = api.java.lang.String.format(o0, arg2);
                    o0 = "IconCompat";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o0, arg2, arg1);
                    return o1;
            }
        }
    }

    /** loadDrawableInner(Landroid/content/Context;)Landroid/graphics/drawable/Drawable; */
    public static Object loadDrawableInner(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case 1: block = 15; continue;
                        case 2: block = 8; continue;
                        case 3: block = 7; continue;
                        case 4: block = 5; continue;
                        case 5: block = 4; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    block = 14; continue;
                case 2:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).getUriInputStream(arg1);
                    if (o0 == null) { block = 14; continue; }
                case 3:
                    o2 = api.android.graphics.drawable.BitmapDrawable.$allocate();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    o0 = api.android.graphics.BitmapFactory.decodeStream(o0);
                    ((api.android.graphics.drawable.BitmapDrawable) o2).$init(arg1, o0);
                    arg1 = api.androidx.core.graphics.drawable.IconCompat$Api26Impl.createAdaptiveIconDrawable(o1, o2);
                    return arg1;
                case 4:
                    o0 = api.android.graphics.drawable.BitmapDrawable.$allocate();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.Bitmap.class);
                    i2 = 0;
                    o2 = null;
                    o1 = api.androidx.core.graphics.drawable.IconCompat.createLegacyIconFromAdaptiveIcon(o1, i2);
                    ((api.android.graphics.drawable.BitmapDrawable) o0).$init(arg1, o1);
                    return o0;
                case 5:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).getUriInputStream(arg1);
                    if (o0 == null) { block = 14; continue; }
                case 6:
                    o1 = api.android.graphics.drawable.BitmapDrawable.$allocate();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    o0 = api.android.graphics.BitmapFactory.decodeStream(o0);
                    ((api.android.graphics.drawable.BitmapDrawable) o1).$init(arg1, o0);
                    return o1;
                case 7:
                    o0 = api.android.graphics.drawable.BitmapDrawable.$allocate();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o1 = bridge.Runtime.cast(o1, byte[].class);
                    i2 = ((api.androidx.core.graphics.drawable.IconCompat) self).mInt1;
                    i3 = ((api.androidx.core.graphics.drawable.IconCompat) self).mInt2;
                    o1 = api.android.graphics.BitmapFactory.decodeByteArray(o1, i2, i3);
                    ((api.android.graphics.drawable.BitmapDrawable) o0).$init(arg1, o1);
                    return o0;
                case 8:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).getResPackage();
                    i2 = api.android.text.TextUtils.isEmpty(o0);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.android.content.Context) arg1).getPackageName();
                case 10:
                    o0 = api.androidx.core.graphics.drawable.IconCompat.getResources(arg1, o0);
                case 11:
                    try {
                        i2 = ((api.androidx.core.graphics.drawable.IconCompat) self).mInt1;
                        arg1 = ((api.android.content.Context) arg1).getTheme();
                        arg1 = api.androidx.core.content.res.ResourcesCompat.getDrawable(o0, i2, arg1);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 12:
                    return arg1;
                case 13:
                    arg1 = caughtError;
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mInt1;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o2 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o2};
                    o2 = "Unable to load resource 0x%08x from pkg=%s";
                    o0 = api.java.lang.String.format(o2, o0);
                    o2 = "IconCompat";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o0, arg1);
                case 14:
                    return o1;
                case 15:
                    o0 = api.android.graphics.drawable.BitmapDrawable.$allocate();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.Bitmap.class);
                    ((api.android.graphics.drawable.BitmapDrawable) o0).$init(arg1, o1);
                    return o0;
            }
        }
    }

    /** typeToString(I)Ljava/lang/String; */
    public static Object typeToString(int arg1) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    oA0 = "UNKNOWN";
                    return oA0;
                case 2:
                    oA0 = "URI_MASKABLE";
                    return oA0;
                case 3:
                    oA0 = "BITMAP_MASKABLE";
                    return oA0;
                case 4:
                    oA0 = "URI";
                    return oA0;
                case 5:
                    oA0 = "DATA";
                    return oA0;
                case 6:
                    oA0 = "RESOURCE";
                    return oA0;
                case 7:
                    oA0 = "BITMAP";
                    return oA0;
            }
        }
    }

    /** addToShortcutIntent(Landroid/content/Intent;Landroid/graphics/drawable/Drawable;Landroid/content/Context;)V */
    public static void addToShortcutIntent(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.graphics.drawable.IconCompat) self).checkResource(arg3);
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    i1 = 1;
                    if (i0 == i1) { block = 16; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 5; continue; }
                case 2:
                    iA3 = 5;
                    if (i0 != iA3) { block = 4; continue; }
                case 3:
                    arg3 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    arg3 = bridge.Runtime.cast(arg3, api.android.graphics.Bitmap.class);
                    arg3 = api.androidx.core.graphics.drawable.IconCompat.createLegacyIconFromAdaptiveIcon(arg3, i1);
                    block = 18; continue;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Icon type not supported for intent shortcuts";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    try {
                        o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).getResPackage();
                        i1 = 0;
                        o1 = null;
                        arg3 = ((api.android.content.Context) arg3).createPackageContext(o0, i1);
                        if (arg2 != null) { block = 8; continue; }
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        arg2 = "android.intent.extra.shortcut.ICON_RESOURCE";
                        i0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mInt1;
                        arg3 = api.android.content.Intent$ShortcutIconResource.fromContext(arg3, i0);
                        ((api.android.content.Intent) arg1).putExtra$6(arg2, arg3);
                        return;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 15; continue;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        i0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mInt1;
                        o0 = api.androidx.core.content.ContextCompat.getDrawable(arg3, i0);
                        i2 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                        if (i2 <= 0) { block = 12; continue; }
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        i2 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicHeight();
                        if (i2 > 0) { block = 11; continue; }
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        block = 12; continue;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        iA3 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                        i2 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicHeight();
                        o3 = api.android.graphics.Bitmap$Config.ARGB_8888;
                        arg3 = api.android.graphics.Bitmap.createBitmap(iA3, i2, o3);
                        block = 13; continue;
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        o2 = "activity";
                        arg3 = ((api.android.content.Context) arg3).getSystemService(o2);
                        arg3 = bridge.Runtime.cast(arg3, api.android.app.ActivityManager.class);
                        iA3 = ((api.android.app.ActivityManager) arg3).getLauncherLargeIconSize();
                        o2 = api.android.graphics.Bitmap$Config.ARGB_8888;
                        arg3 = api.android.graphics.Bitmap.createBitmap(iA3, iA3, o2);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        i2 = ((api.android.graphics.Bitmap) arg3).getWidth();
                        i3 = ((api.android.graphics.Bitmap) arg3).getHeight();
                        ((api.android.graphics.drawable.Drawable) o0).setBounds(i1, i1, i2, i3);
                        o1 = api.android.graphics.Canvas.$allocate();
                        ((api.android.graphics.Canvas) o1).$init(arg3);
                        ((api.android.graphics.drawable.Drawable) o0).draw(o1);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    block = 18; continue;
                case 15:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Can\'t find package ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    ((api.java.lang.StringBuilder) arg3).append$2(o0);
                    arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg3, arg1);
                    throw (Throwable) arg2;
                case 16:
                    arg3 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    arg3 = bridge.Runtime.cast(arg3, api.android.graphics.Bitmap.class);
                    if (arg2 == null) { block = 18; continue; }
                case 17:
                    o0 = ((api.android.graphics.Bitmap) arg3).getConfig();
                    arg3 = ((api.android.graphics.Bitmap) arg3).copy(o0, i1);
                case 18:
                    if (arg2 == null) { block = 20; continue; }
                case 19:
                    i0 = ((api.android.graphics.Bitmap) arg3).getWidth();
                    i1 = ((api.android.graphics.Bitmap) arg3).getHeight();
                    i2 = i0 / 2;
                    i3 = i1 / 2;
                    ((api.android.graphics.drawable.Drawable) arg2).setBounds(i2, i3, i0, i1);
                    o0 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o0).$init(arg3);
                    ((api.android.graphics.drawable.Drawable) arg2).draw(o0);
                case 20:
                    arg2 = "android.intent.extra.shortcut.ICON";
                    ((api.android.content.Intent) arg1).putExtra$6(arg2, arg3);
                    return;
            }
        }
    }

    /** checkResource(Landroid/content/Context;)V */
    public static void checkResource(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    i1 = 2;
                    if (i0 != i1) { block = 8; continue; }
                case 1:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    if (o0 == null) { block = 8; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = ":";
                    i2 = ((api.java.lang.String) o0).contains(o1);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i2 = -1;
                    o3 = ((api.java.lang.String) o0).split(o1, i2);
                    i4 = 1;
                    o3 = ((Object[]) o3)[i4];
                    o5 = "/";
                    o6 = ((api.java.lang.String) o3).split(o5, i2);
                    i7 = 0;
                    o7 = null;
                    o6 = ((Object[]) o6)[i7];
                    o3 = ((api.java.lang.String) o3).split(o5, i2);
                    o3 = ((Object[]) o3)[i4];
                    o1 = ((api.java.lang.String) o0).split(o1, i2);
                    o1 = ((Object[]) o1)[i7];
                    o2 = "0_resource_name_obfuscated";
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    o4 = "IconCompat";
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = "Found obfuscated resource, not trying to update resource id for it";
                    api.android.util.Log.i(o4, arg1);
                    return;
                case 6:
                    o2 = ((api.androidx.core.graphics.drawable.IconCompat) self).getResPackage();
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.getResources(arg1, o2);
                    iA1 = ((api.android.content.res.Resources) arg1).getIdentifier(o3, o6, o1);
                    i1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mInt1;
                    if (i1 == iA1) { block = 8; continue; }
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Id has changed for ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = " ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.i(o4, o0);
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mInt1 = iA1;
                case 8:
                    return;
            }
        }
    }

    /** getBitmap()Landroid/graphics/Bitmap; */
    public static Object getBitmap(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    i1 = -1;
                    if (i0 != i1) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    i1 = (o0 instanceof api.android.graphics.Bitmap ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.Bitmap.class);
                    return o0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 4:
                    i1 = 1;
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.Bitmap.class);
                    return o0;
                case 6:
                    i2 = 5;
                    if (i0 != i2) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.Bitmap.class);
                    o0 = api.androidx.core.graphics.drawable.IconCompat.createLegacyIconFromAdaptiveIcon(o0, i1);
                    return o0;
                case 8:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "called getBitmap() on ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getResId()I */
    public static int getResId(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    i0 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getResId(o0);
                    return i0;
                case 2:
                    i1 = 2;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mInt1;
                    return i0;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "called getResId() on ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getResPackage()Ljava/lang/String; */
    public static Object getResPackage(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o0 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getResPackage(o0);
                    return o0;
                case 2:
                    i2 = 2;
                    if (i0 != i2) { block = 8; continue; }
                case 3:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mString1;
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mString1;
                    return o0;
                case 7:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o2 = ":";
                    o0 = ((api.java.lang.String) o0).split(o2, i1);
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    return o0;
                case 8:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "called getResPackage() on ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getType()I */
    public static int getType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    i0 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getType(o0);
                case 2:
                    return i0;
            }
        }
    }

    /** getUri()Landroid/net/Uri; */
    public static Object getUri(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o0 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getUri(o0);
                    return o0;
                case 2:
                    i1 = 4;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 6;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "called getUri() on ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o0 = api.android.net.Uri.parse(o0);
                    return o0;
            }
        }
    }

    /** getUriInputStream(Landroid/content/Context;)Ljava/io/InputStream; */
    public static Object getUriInputStream(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).getUri();
                    o1 = ((api.android.net.Uri) o0).getScheme();
                    o2 = "content";
                    i2 = ((api.java.lang.String) o2).$equals(o1);
                    o3 = "IconCompat";
                    if (i2 != 0) { block = 6; continue; }
                case 1:
                    o2 = "file";
                    i1 = ((api.java.lang.String) o2).$equals(o1);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    try {
                        arg1 = api.java.io.FileInputStream.$allocate();
                        o1 = api.java.io.File.$allocate();
                        o2 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                        o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                        ((api.java.io.File) o1).$init(o2);
                        ((api.java.io.FileInputStream) arg1).$init(o1);
                        arg1 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.a(arg1, o1);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    arg1 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unable to load image from path: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o3, o0, arg1);
                    block = 9; continue;
                case 6:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getContentResolver();
                        arg1 = ((api.android.content.ContentResolver) arg1).openInputStream(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    return arg1;
                case 8:
                    arg1 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unable to load image from URI: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o3, o0, arg1);
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** loadDrawable(Landroid/content/Context;)Landroid/graphics/drawable/Drawable; */
    public static Object loadDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.core.graphics.drawable.IconCompat) self).checkResource(arg1);
        o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).toIcon(arg1);
        arg1 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.loadDrawable(o0, arg1);
        return arg1;
    }

    /** onPostParceling()V */
    public static void onPostParceling(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mTintModeStr;
                    o0 = api.android.graphics.PorterDuff$Mode.valueOf(o0);
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mTintMode = o0;
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case -1: block = 9; continue;
                        case 0: block = 1; continue;
                        case 1: block = 6; continue;
                        case 2: block = 3; continue;
                        case 3: block = 2; continue;
                        case 4: block = 3; continue;
                        case 5: block = 6; continue;
                        case 6: block = 3; continue;
                    }
                case 1:
                    block = 11; continue;
                case 2:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mData;
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1 = o0;
                    block = 11; continue;
                case 3:
                    o0 = api.java.lang.String.$allocate();
                    o2 = ((api.androidx.core.graphics.drawable.IconCompat) self).mData;
                    o3 = "UTF-16";
                    o3 = api.java.nio.charset.Charset.forName(o3);
                    ((api.java.lang.String) o0).$init(o2, o3);
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1 = o0;
                    i2 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    i3 = 2;
                    if (i2 != i3) { block = 11; continue; }
                case 4:
                    o2 = ((api.androidx.core.graphics.drawable.IconCompat) self).mString1;
                    if (o2 != null) { block = 11; continue; }
                case 5:
                    o2 = ":";
                    i3 = -1;
                    o0 = ((api.java.lang.String) o0).split(o2, i3);
                    o0 = ((Object[]) o0)[i1];
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mString1 = o0;
                    block = 11; continue;
                case 6:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mParcelable;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1 = o0;
                    block = 11; continue;
                case 8:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mData;
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1 = o0;
                    i2 = 3;
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mType = i2;
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mInt1 = i1;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mInt2 = i0;
                    block = 11; continue;
                case 9:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mParcelable;
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1 = o0;
                case 11:
                    return;
                case 12:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Invalid icon";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** onPreParceling(Z)V */
    public static void onPreParceling(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mTintMode;
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mTintModeStr = o0;
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    o1 = "UTF-16";
                    switch (i0) {
                        case -1: block = 8; continue;
                        case 0: block = 1; continue;
                        case 1: block = 5; continue;
                        case 2: block = 4; continue;
                        case 3: block = 3; continue;
                        case 4: block = 2; continue;
                        case 5: block = 5; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    block = 10; continue;
                case 2:
                    oA1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    oA1 = ((api.java.lang.Object) oA1).$toString();
                    o0 = api.java.nio.charset.Charset.forName(o1);
                    oA1 = ((api.java.lang.String) oA1).getBytes(o0);
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mData = oA1;
                    block = 10; continue;
                case 3:
                    oA1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    oA1 = bridge.Runtime.cast(oA1, byte[].class);
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mData = oA1;
                    block = 10; continue;
                case 4:
                    oA1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.String.class);
                    o0 = api.java.nio.charset.Charset.forName(o1);
                    oA1 = ((api.java.lang.String) oA1).getBytes(o0);
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mData = oA1;
                    block = 10; continue;
                case 5:
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    oA1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    oA1 = bridge.Runtime.cast(oA1, api.android.graphics.Bitmap.class);
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init();
                    o1 = api.android.graphics.Bitmap$CompressFormat.PNG;
                    i2 = 90;
                    ((api.android.graphics.Bitmap) oA1).compress(o1, i2, o0);
                    oA1 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mData = oA1;
                    block = 10; continue;
                case 7:
                    oA1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    oA1 = bridge.Runtime.cast(oA1, api.android.os.Parcelable.class);
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mParcelable = oA1;
                    block = 10; continue;
                case 8:
                    if (arg1 != 0) { block = 11; continue; }
                case 9:
                    oA1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    oA1 = bridge.Runtime.cast(oA1, api.android.os.Parcelable.class);
                    ((api.androidx.core.graphics.drawable.IconCompat) self).mParcelable = oA1;
                case 10:
                    return;
                case 11:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Can\'t serialize Icon created with IconCompat#createFromIcon";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** setTint(I)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object setTint(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        oA1 = ((api.androidx.core.graphics.drawable.IconCompat) self).setTintList(oA1);
        return oA1;
    }

    /** setTintList(Landroid/content/res/ColorStateList;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object setTintList(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.graphics.drawable.IconCompat) self).mTintList = arg1;
        return self;
    }

    /** setTintMode(Landroid/graphics/PorterDuff$Mode;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object setTintMode(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.graphics.drawable.IconCompat) self).mTintMode = arg1;
        return self;
    }

    /** toBundle()Landroid/os/Bundle; */
    public static Object toBundle(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    i1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    o2 = "obj";
                    switch (i1) {
                        case -1: block = 5; continue;
                        case 0: block = 1; continue;
                        case 1: block = 4; continue;
                        case 2: block = 3; continue;
                        case 3: block = 2; continue;
                        case 4: block = 3; continue;
                        case 5: block = 4; continue;
                        case 6: block = 3; continue;
                    }
                case 1:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Invalid icon";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 2:
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o1 = bridge.Runtime.cast(o1, byte[].class);
                    ((api.android.os.Bundle) o0).putByteArray(o2, o1);
                    block = 6; continue;
                case 3:
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    ((api.android.os.BaseBundle) o0).putString(o2, o1);
                    block = 6; continue;
                case 4:
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.Bitmap.class);
                    ((api.android.os.Bundle) o0).putParcelable(o2, o1);
                    block = 6; continue;
                case 5:
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o1 = bridge.Runtime.cast(o1, api.android.os.Parcelable.class);
                    ((api.android.os.Bundle) o0).putParcelable(o2, o1);
                case 6:
                    o1 = "type";
                    i2 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    ((api.android.os.BaseBundle) o0).putInt(o1, i2);
                    o1 = "int1";
                    i2 = ((api.androidx.core.graphics.drawable.IconCompat) self).mInt1;
                    ((api.android.os.BaseBundle) o0).putInt(o1, i2);
                    o1 = "int2";
                    i2 = ((api.androidx.core.graphics.drawable.IconCompat) self).mInt2;
                    ((api.android.os.BaseBundle) o0).putInt(o1, i2);
                    o1 = "string1";
                    o2 = ((api.androidx.core.graphics.drawable.IconCompat) self).mString1;
                    ((api.android.os.BaseBundle) o0).putString(o1, o2);
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mTintList;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o2 = "tint_list";
                    ((api.android.os.Bundle) o0).putParcelable(o2, o1);
                case 8:
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mTintMode;
                    o2 = api.androidx.core.graphics.drawable.IconCompat.DEFAULT_TINT_MODE;
                    if (o1 == o2) { block = 10; continue; }
                case 9:
                    o2 = "tint_mode";
                    o1 = ((api.java.lang.Enum) o1).name();
                    ((api.android.os.BaseBundle) o0).putString(o2, o1);
                case 10:
                    return o0;
            }
        }
    }

    /** toIcon()Landroid/graphics/drawable/Icon; */
    public static Object toIcon(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).toIcon(o0);
        return o0;
    }

    /** toIcon(Landroid/content/Context;)Landroid/graphics/drawable/Icon; */
    public static Object toIcon$2(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.toIcon(self, arg1);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o0 = api.java.lang.String.valueOf(o0);
                    return o0;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    o1 = "Icon(typ=";
                    ((api.java.lang.StringBuilder) o0).$init$2(o1);
                    i1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    o1 = api.androidx.core.graphics.drawable.IconCompat.typeToString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mType;
                    switch (i1) {
                        case 1: block = 8; continue;
                        case 2: block = 7; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 8; continue;
                        case 6: block = 4; continue;
                    }
                case 3:
                    block = 9; continue;
                case 4:
                    o1 = " uri=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    block = 9; continue;
                case 5:
                    o1 = " len=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mInt1;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    i1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mInt2;
                    if (i1 == 0) { block = 9; continue; }
                case 6:
                    o1 = " off=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mInt2;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    block = 9; continue;
                case 7:
                    o1 = " pkg=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mString1;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " id=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.graphics.drawable.IconCompat) self).getResId();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    o2 = "0x%08x";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 9; continue;
                case 8:
                    o1 = " size=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.Bitmap.class);
                    i1 = ((api.android.graphics.Bitmap) o1).getWidth();
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = "x";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mObj1;
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.Bitmap.class);
                    i1 = ((api.android.graphics.Bitmap) o1).getHeight();
                    ((api.java.lang.StringBuilder) o0).append(i1);
                case 9:
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mTintList;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    o1 = " tint=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mTintList;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                case 11:
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mTintMode;
                    o2 = api.androidx.core.graphics.drawable.IconCompat.DEFAULT_TINT_MODE;
                    if (o1 == o2) { block = 13; continue; }
                case 12:
                    o1 = " mode=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.graphics.drawable.IconCompat) self).mTintMode;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                case 13:
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
