package lowered.androidx.window.core;

/** Bounds.kt (androidx.window.core.Bounds) */
public final class Bounds {
    public int bottom;
    public int left;
    public int right;
    public int top;

    /** <init>(IIII)V */
    public static void initialize(Object self, int left, int top, int right, int bottom) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.window.core.Bounds) self).left = left;
        ((api.androidx.window.core.Bounds) self).top = top;
        ((api.androidx.window.core.Bounds) self).right = right;
        ((api.androidx.window.core.Bounds) self).bottom = bottom;
        return;
    }

    /** <init>(Landroid/graphics/Rect;)V */
    public static void initialize$2(Object self, Object rect) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        o0 = "rect";
        api.kotlin.jvm.internal.Intrinsics.f(rect, o0);
        i0 = ((api.android.graphics.Rect) rect).left;
        i1 = ((api.android.graphics.Rect) rect).top;
        i2 = ((api.android.graphics.Rect) rect).right;
        iA1 = ((api.android.graphics.Rect) rect).bottom;
        ((api.androidx.window.core.Bounds) self).$init(i0, i1, i2, iA1);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    if (other != null) { block = 4; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 4:
                    o1 = ((api.java.lang.Object) other).$getClass();
                case 5:
                    o2 = api.androidx.window.core.Bounds.class;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o2, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    if (other == null) { block = 17; continue; }
                case 8:
                    other = bridge.Runtime.cast(other, api.androidx.window.core.Bounds.class);
                    i1 = ((api.androidx.window.core.Bounds) self).left;
                    i3 = ((api.androidx.window.core.Bounds) other).left;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.androidx.window.core.Bounds) self).top;
                    i3 = ((api.androidx.window.core.Bounds) other).top;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.androidx.window.core.Bounds) self).right;
                    i3 = ((api.androidx.window.core.Bounds) other).right;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.androidx.window.core.Bounds) self).bottom;
                    iA1 = ((api.androidx.window.core.Bounds) other).bottom;
                    if (i1 == iA1) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
                case 17:
                    other = api.java.lang.NullPointerException.$allocate();
                    o0 = "null cannot be cast to non-null type androidx.window.core.Bounds";
                    ((api.java.lang.NullPointerException) other).$init(o0);
                    throw (Throwable) other;
            }
        }
    }

    /** getBottom()I */
    public static int getBottom(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.window.core.Bounds) self).bottom;
        return i0;
    }

    /** getHeight()I */
    public static int getHeight(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.window.core.Bounds) self).bottom;
        i1 = ((api.androidx.window.core.Bounds) self).top;
        i0 = i0 - i1;
        return i0;
    }

    /** getLeft()I */
    public static int getLeft(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.window.core.Bounds) self).left;
        return i0;
    }

    /** getRight()I */
    public static int getRight(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.window.core.Bounds) self).right;
        return i0;
    }

    /** getTop()I */
    public static int getTop(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.window.core.Bounds) self).top;
        return i0;
    }

    /** getWidth()I */
    public static int getWidth(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.window.core.Bounds) self).right;
        i1 = ((api.androidx.window.core.Bounds) self).left;
        i0 = i0 - i1;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.window.core.Bounds) self).left;
        i0 = i0 * 31;
        i1 = ((api.androidx.window.core.Bounds) self).top;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.androidx.window.core.Bounds) self).right;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.androidx.window.core.Bounds) self).bottom;
        i0 = i0 + i1;
        return i0;
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.window.core.Bounds) self).getHeight();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.window.core.Bounds) self).getWidth();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** isZero()Z */
    public static int isZero(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.window.core.Bounds) self).getHeight();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.window.core.Bounds) self).getWidth();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** toRect()Landroid/graphics/Rect; */
    public static Object toRect(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        o0 = api.android.graphics.Rect.$allocate();
        i1 = ((api.androidx.window.core.Bounds) self).left;
        i2 = ((api.androidx.window.core.Bounds) self).top;
        i3 = ((api.androidx.window.core.Bounds) self).right;
        i4 = ((api.androidx.window.core.Bounds) self).bottom;
        ((api.android.graphics.Rect) o0).$init(i1, i2, i3, i4);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = api.androidx.window.core.Bounds.class;
        o1 = ((api.java.lang.Class) o1).getSimpleName();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = " { [";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.window.core.Bounds) self).left;
        ((api.java.lang.StringBuilder) o0).append(i1);
        i1 = 44;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        i2 = ((api.androidx.window.core.Bounds) self).top;
        ((api.java.lang.StringBuilder) o0).append(i2);
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        i2 = ((api.androidx.window.core.Bounds) self).right;
        ((api.java.lang.StringBuilder) o0).append(i2);
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        i1 = ((api.androidx.window.core.Bounds) self).bottom;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = "] }";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
