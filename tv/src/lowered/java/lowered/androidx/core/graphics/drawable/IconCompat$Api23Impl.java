package lowered.androidx.core.graphics.drawable;

/** androidx.core.graphics.drawable.IconCompat$Api23Impl */
public final class IconCompat$Api23Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createFromIcon(Landroid/content/Context;Landroid/graphics/drawable/Icon;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object createFromIcon(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getType(arg2);
                    i1 = 2;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    iA0 = 4;
                    if (i0 == iA0) { block = 5; continue; }
                case 2:
                    iA0 = 6;
                    if (i0 == iA0) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.$allocate();
                    i0 = -1;
                    ((api.androidx.core.graphics.drawable.IconCompat) arg1).$init(i0);
                    ((api.androidx.core.graphics.drawable.IconCompat) arg1).mObj1 = arg2;
                    return arg1;
                case 4:
                    arg1 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getUri(arg2);
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithAdaptiveBitmapContentUri$2(arg1);
                    return arg1;
                case 5:
                    arg1 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getUri(arg2);
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithContentUri$2(arg1);
                    return arg1;
                case 6:
                    o0 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getResPackage(arg2);
                case 7:
                    try {
                        arg1 = api.androidx.core.graphics.drawable.IconCompat.getResources(arg1, o0);
                        iA1 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getResId(arg2);
                        arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithResource(arg1, o0, iA1);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    return arg1;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Icon resource cannot be found";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** createFromIconInner(Ljava/lang/Object;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object createFromIconInner(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.androidx.core.util.Preconditions.checkNotNull(arg1);
                    i0 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getType(arg1);
                    i1 = 2;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 4;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 6;
                    if (i0 == i1) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.core.graphics.drawable.IconCompat.$allocate();
                    i1 = -1;
                    ((api.androidx.core.graphics.drawable.IconCompat) o0).$init(i1);
                    ((api.androidx.core.graphics.drawable.IconCompat) o0).mObj1 = arg1;
                    return o0;
                case 4:
                    arg1 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getUri(arg1);
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithAdaptiveBitmapContentUri$2(arg1);
                    return arg1;
                case 5:
                    arg1 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getUri(arg1);
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithContentUri$2(arg1);
                    return arg1;
                case 6:
                    o0 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getResPackage(arg1);
                    iA0 = api.androidx.core.graphics.drawable.IconCompat$Api23Impl.getResId(arg1);
                    i1 = 0;
                    o1 = null;
                    arg1 = api.androidx.core.graphics.drawable.IconCompat.createWithResource(o1, o0, iA0);
                    return arg1;
            }
        }
    }

    /** getResId(Ljava/lang/Object;)I */
    public static int getResId(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.graphics.drawable.IconCompat$Api28Impl.getResId(arg1);
        return iA0;
    }

    /** getResPackage(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object getResPackage(Object arg1) throws Throwable {
        arg1 = api.androidx.core.graphics.drawable.IconCompat$Api28Impl.getResPackage(arg1);
        return arg1;
    }

    /** getType(Ljava/lang/Object;)I */
    public static int getType(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.graphics.drawable.IconCompat$Api28Impl.getType(arg1);
        return iA0;
    }

    /** getUri(Ljava/lang/Object;)Landroid/net/Uri; */
    public static Object getUri(Object arg1) throws Throwable {
        arg1 = api.androidx.core.graphics.drawable.IconCompat$Api28Impl.getUri(arg1);
        return arg1;
    }

    /** loadDrawable(Landroid/graphics/drawable/Icon;Landroid/content/Context;)Landroid/graphics/drawable/Drawable; */
    public static Object loadDrawable(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.android.graphics.drawable.Icon) arg1).loadDrawable(arg2);
        return arg1;
    }

    /** toIcon(Landroidx/core/graphics/drawable/IconCompat;Landroid/content/Context;)Landroid/graphics/drawable/Icon; */
    public static Object toIcon(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mType;
                    switch (i0) {
                        case -1: block = 19; continue;
                        case 0: block = 1; continue;
                        case 1: block = 13; continue;
                        case 2: block = 12; continue;
                        case 3: block = 11; continue;
                        case 4: block = 10; continue;
                        case 5: block = 9; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Unknown type";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 2:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    arg2 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).getUri();
                    arg2 = api.androidx.core.graphics.drawable.IconCompat$Api30Impl.createWithAdaptiveBitmapContentUri(arg2);
                    block = 14; continue;
                case 4:
                    if (arg2 == null) { block = 8; continue; }
                case 5:
                    arg2 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).getUriInputStream(arg2);
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    arg2 = api.android.graphics.BitmapFactory.decodeStream(arg2);
                    arg2 = api.androidx.core.graphics.drawable.IconCompat$Api26Impl.createWithAdaptiveBitmap(arg2);
                    block = 14; continue;
                case 7:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot load adaptive icon from uri: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).getUri();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 8:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Context is required to resolve the file uri of the icon: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).getUri();
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 9:
                    arg2 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mObj1;
                    arg2 = bridge.Runtime.cast(arg2, api.android.graphics.Bitmap.class);
                    arg2 = api.androidx.core.graphics.drawable.IconCompat$Api26Impl.createWithAdaptiveBitmap(arg2);
                    block = 14; continue;
                case 10:
                    arg2 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mObj1;
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    arg2 = api.android.graphics.drawable.Icon.createWithContentUri(arg2);
                    block = 14; continue;
                case 11:
                    arg2 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mObj1;
                    arg2 = bridge.Runtime.cast(arg2, byte[].class);
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mInt1;
                    i1 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mInt2;
                    arg2 = api.android.graphics.drawable.Icon.createWithData(arg2, i0, i1);
                    block = 14; continue;
                case 12:
                    arg2 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).getResPackage();
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mInt1;
                    arg2 = api.android.graphics.drawable.Icon.createWithResource(arg2, i0);
                    block = 14; continue;
                case 13:
                    arg2 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mObj1;
                    arg2 = bridge.Runtime.cast(arg2, api.android.graphics.Bitmap.class);
                    arg2 = api.android.graphics.drawable.Icon.createWithBitmap(arg2);
                case 14:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mTintList;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    ((api.android.graphics.drawable.Icon) arg2).setTintList(o0);
                case 16:
                    arg1 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mTintMode;
                    o0 = api.androidx.core.graphics.drawable.IconCompat.DEFAULT_TINT_MODE;
                    if (arg1 == o0) { block = 18; continue; }
                case 17:
                    ((api.android.graphics.drawable.Icon) arg2).setTintMode(arg1);
                case 18:
                    return arg2;
                case 19:
                    arg1 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mObj1;
                    arg1 = bridge.Runtime.cast(arg1, api.android.graphics.drawable.Icon.class);
                    return arg1;
            }
        }
    }
}
