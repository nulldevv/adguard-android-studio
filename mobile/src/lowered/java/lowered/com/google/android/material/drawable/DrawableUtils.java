package lowered.com.google.android.material.drawable;

/** DrawableUtils.java (com.google.android.material.drawable.DrawableUtils) */
public final class DrawableUtils {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** compositeTwoLayeredDrawable(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable; */
    public static Object compositeTwoLayeredDrawable(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = api.android.graphics.drawable.LayerDrawable.$allocate();
                    o1 = new api.android.graphics.drawable.Drawable[] {(api.android.graphics.drawable.Drawable) arg1, (api.android.graphics.drawable.Drawable) arg2};
                    ((api.android.graphics.drawable.LayerDrawable) o0).$init(o1);
                    i1 = ((api.android.graphics.drawable.Drawable) arg2).getIntrinsicWidth();
                    i2 = -1;
                    if (i1 == i2) { block = 13; continue; }
                case 5:
                    i1 = ((api.android.graphics.drawable.Drawable) arg2).getIntrinsicHeight();
                    if (i1 != i2) { block = 7; continue; }
                case 6:
                    block = 13; continue;
                case 7:
                    i1 = ((api.android.graphics.drawable.Drawable) arg2).getIntrinsicWidth();
                    i2 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicWidth();
                    if (i1 > i2) { block = 10; continue; }
                case 8:
                    i1 = ((api.android.graphics.drawable.Drawable) arg2).getIntrinsicHeight();
                    i2 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicHeight();
                    if (i1 > i2) { block = 10; continue; }
                case 9:
                    iA0 = ((api.android.graphics.drawable.Drawable) arg2).getIntrinsicWidth();
                    iA1 = ((api.android.graphics.drawable.Drawable) arg2).getIntrinsicHeight();
                    block = 14; continue;
                case 10:
                    i1 = ((api.android.graphics.drawable.Drawable) arg2).getIntrinsicWidth();
                    i1 = Float.floatToRawIntBits((float) i1);
                    iA1 = ((api.android.graphics.drawable.Drawable) arg2).getIntrinsicHeight();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(iA1));
                    iA1 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicWidth();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i2 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicHeight();
                    i2 = Float.floatToRawIntBits((float) i2);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i2));
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1));
                    if (iA1 < 0) { block = 12; continue; }
                case 11:
                    iA0 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicWidth();
                    iA1 = Float.floatToRawIntBits((float) iA0);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i1));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    block = 14; continue;
                case 12:
                    iA1 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicHeight();
                    iA0 = Float.floatToRawIntBits((float) iA1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(iA0));
                    iA0 = (int) Float.intBitsToFloat(i1);
                    block = 14; continue;
                case 13:
                    iA1 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicWidth();
                    iA0 = ((api.android.graphics.drawable.Drawable) arg1).getIntrinsicHeight();
                    i3 = iA1;
                    iA1 = iA0;
                    iA0 = i3;
                case 14:
                    i1 = 1;
                    ((api.android.graphics.drawable.LayerDrawable) o0).setLayerSize(i1, iA0, iA1);
                    iA0 = 17;
                    ((api.android.graphics.drawable.LayerDrawable) o0).setLayerGravity(i1, iA0);
                    return o0;
            }
        }
    }

    /** createTintableDrawableIfNeeded(Landroid/graphics/drawable/Drawable;Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;)Landroid/graphics/drawable/Drawable; */
    public static Object createTintableDrawableIfNeeded(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.google.android.material.drawable.DrawableUtils.createTintableMutatedDrawableIfNeeded(arg1, arg2, arg3, i0);
        return arg1;
    }

    /** createTintableMutatedDrawableIfNeeded(Landroid/graphics/drawable/Drawable;Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;)Landroid/graphics/drawable/Drawable; */
    public static Object createTintableMutatedDrawableIfNeeded(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = api.com.google.android.material.drawable.DrawableUtils.createTintableMutatedDrawableIfNeeded(arg1, arg2, arg3, i0);
        return arg1;
    }

    /** createTintableMutatedDrawableIfNeeded(Landroid/graphics/drawable/Drawable;Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;Z)Landroid/graphics/drawable/Drawable; */
    public static Object createTintableMutatedDrawableIfNeeded$2(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    if (arg2 == null) { block = 5; continue; }
                case 3:
                    arg1 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(arg1);
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    if (arg3 == null) { block = 7; continue; }
                case 4:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(arg1, arg3);
                    block = 7; continue;
                case 5:
                    if (arg4 == 0) { block = 7; continue; }
                case 6:
                    ((api.android.graphics.drawable.Drawable) arg1).mutate();
                case 7:
                    return arg1;
            }
        }
    }

    /** getCheckedState([I)[I */
    public static Object getCheckedState(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0x10100a0;
                    if (i0 >= i1) { block = 7; continue; }
                case 2:
                    i1 = ((int[]) arg1)[i0];
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.arrays.int$1) arg1).$clone();
                    arg1 = bridge.Runtime.cast(arg1, int[].class);
                    ((int[]) arg1)[i0] = i2;
                    return arg1;
                case 6:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 7:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + 1;
                    o0 = api.java.util.Arrays.copyOf$3(arg1, i0);
                    iA0 = java.lang.reflect.Array.getLength(arg1);
                    ((int[]) o0)[iA0] = i2;
                    return o0;
            }
        }
    }

    /** getUncheckedState([I)[I */
    public static Object getUncheckedState(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o0 = new int[i0];
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    i4 = ((int[]) arg1)[i2];
                    i5 = 0x10100a0;
                    if (i4 == i5) { block = 4; continue; }
                case 3:
                    i5 = i3 + 1;
                    ((int[]) o0)[i3] = i4;
                    i3 = i5;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** parseDrawableXml(Landroid/content/Context;ILjava/lang/CharSequence;)Landroid/util/AttributeSet; */
    public static Object parseDrawableXml(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getResources();
                        arg1 = ((api.android.content.res.Resources) arg1).getXml(arg2);
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 1:
                    try {
                        i0 = ((api.org.xmlpull.v1.XmlPullParser) arg1).next();
                        i1 = 2;
                        if (i0 == i1) { block = 3; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        i2 = 1;
                        if (i0 != i2) { block = 1; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        if (i0 != i1) { block = 9; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.org.xmlpull.v1.XmlPullParser) arg1).getName();
                        i0 = api.android.text.TextUtils.$equals(o0, arg3);
                        if (i0 == 0) { block = 8; continue; }
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        arg1 = api.android.util.Xml.asAttributeSet(arg1);
                        return arg1;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "Must have a <";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        ((api.java.lang.StringBuilder) o0).append$2(arg3);
                        arg3 = "> start tag";
                        ((api.java.lang.StringBuilder) o0).append(arg3);
                        arg3 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(arg3);
                        throw (Throwable) arg1;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        arg1 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                        arg3 = "No start tag found";
                        ((api.org.xmlpull.v1.XmlPullParserException) arg1).$init(arg3);
                        throw (Throwable) arg1;
                    } catch (caught.api.org.xmlpull.v1.XmlPullParserException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    arg3 = api.android.content.res.Resources$NotFoundException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Can\'t load badge resource ID #0x";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    oA1 = api.java.lang.Integer.toHexString(arg2);
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.android.content.res.Resources$NotFoundException) arg3).$init(oA1);
                    ((api.java.lang.Throwable) arg3).initCause(arg1);
                    throw (Throwable) arg3;
            }
        }
    }

    /** setOutlineToPath(Landroid/graphics/Outline;Landroid/graphics/Path;)V */
    public static void setOutlineToPath(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    api.com.google.android.material.carousel.c.a(arg1, arg2);
                    block = 7; continue;
                case 2:
                    i1 = 29;
                    if (i0 < i1) { block = 5; continue; }
                case 3:
                    try {
                        ((api.android.graphics.Outline) arg1).setConvexPath(arg2);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    block = 7; continue;
                case 5:
                    i0 = ((api.android.graphics.Path) arg2).isConvex();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    ((api.android.graphics.Outline) arg1).setConvexPath(arg2);
                case 7:
                    return;
            }
        }
    }

    /** setRippleDrawableRadius(Landroid/graphics/drawable/RippleDrawable;I)V */
    public static void setRippleDrawableRadius(Object arg1, int arg2) throws Throwable {
        ((api.android.graphics.drawable.RippleDrawable) arg1).setRadius(arg2);
        return;
    }

    /** setTint(Landroid/graphics/drawable/Drawable;I)V */
    public static void setTint(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    api.androidx.core.graphics.drawable.DrawableCompat.setTint(arg1, arg2);
                    block = 6; continue;
                case 5:
                    arg2 = 0;
                    oA1 = null;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(arg1, oA1);
                case 6:
                    return;
            }
        }
    }

    /** updateTintFilter(Landroid/graphics/drawable/Drawable;Landroid/content/res/ColorStateList;Landroid/graphics/PorterDuff$Mode;)Landroid/graphics/PorterDuffColorFilter; */
    public static Object updateTintFilter(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    if (arg3 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).getState();
                    i0 = 0;
                    o0 = null;
                    iA0 = ((api.android.content.res.ColorStateList) arg2).getColorForState(arg1, i0);
                    arg2 = api.android.graphics.PorterDuffColorFilter.$allocate();
                    ((api.android.graphics.PorterDuffColorFilter) arg2).$init(iA0, arg3);
                    return arg2;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
