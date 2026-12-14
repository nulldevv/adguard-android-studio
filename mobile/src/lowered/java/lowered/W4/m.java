package lowered.W4;

/** W4.m */
public final class m {
    /** Landroid/view/View; */
    public Object a;
    /** Landroid/view/View; */
    public Object b;
    public boolean c;
    /** Landroid/graphics/drawable/GradientDrawable; */
    public Object d;
    public int e;
    public int f;
    /** [I */
    public int[] g;
    /** [I */
    public int[] h;
    public boolean i;

    /** <init>(Landroid/view/View;Landroid/view/View;IIZ)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long lA1 = 0L, lA3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "scrollSource";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "host";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.android.graphics.drawable.Drawable) self).$init();
                    ((api.W4.m) self).a = arg1;
                    ((api.W4.m) self).b = arg2;
                    ((api.W4.m) self).c = arg5;
                    arg1 = api.android.graphics.drawable.GradientDrawable.$allocate();
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.android.graphics.drawable.GradientDrawable$Orientation.TOP_BOTTOM;
                    block = 3; continue;
                case 2:
                    arg2 = api.android.graphics.drawable.GradientDrawable$Orientation.BOTTOM_TOP;
                case 3:
                    i0 = 0xffffff;
                    i0 = i0 & arg3;
                    i1 = 0x10000000;
                    i0 = i0 | i1;
                    i1 = 0;
                    o1 = null;
                    oA3 = new int[] {arg3, i0, i1};
                    ((api.android.graphics.drawable.GradientDrawable) arg1).$init(arg2, oA3);
                    ((api.W4.m) self).d = arg1;
                    lA1 = Double.doubleToRawLongBits((double) arg4);
                    lA3 = 4609434218613702656L;
                    lA1 = Double.doubleToRawLongBits(Double.longBitsToDouble(lA1) * Double.longBitsToDouble(lA3));
                    iA1 = (int) Double.longBitsToDouble(lA1);
                    ((api.W4.m) self).e = iA1;
                    if (arg5 == 0) { block = 5; continue; }
                case 4:
                    iA1 = -1;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    ((api.W4.m) self).f = iA1;
                    iA1 = 2;
                    arg2 = new int[iA1];
                    ((api.W4.m) self).g = arg2;
                    arg1 = new int[iA1];
                    ((api.W4.m) self).h = arg1;
                    return;
            }
        }
    }

    /** a()I */
    public static int a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W4.m) self).a;
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.android.view.ViewGroup.class);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 8; continue; }
                case 4:
                    i1 = ((api.W4.m) self).c;
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i2 = ((api.android.view.View) o0).getHeight();
                case 7:
                    return i2;
                case 8:
                    i0 = ((api.android.view.ViewGroup) o1).getChildCount();
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i0 = ((api.W4.m) self).c;
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    i0 = 0x7fffffff;
                    block = 13; continue;
                case 12:
                    i0 = -2147483648;
                case 13:
                    i3 = ((api.android.view.ViewGroup) o1).getChildCount();
                case 14:
                    if (i2 >= i3) { block = 19; continue; }
                case 15:
                    o4 = ((api.android.view.ViewGroup) o1).getChildAt(i2);
                    i5 = ((api.W4.m) self).c;
                    if (i5 == 0) { block = 17; continue; }
                case 16:
                    i4 = ((api.android.view.View) o4).getTop();
                    i0 = api.java.lang.Math.min(i0, i4);
                    block = 18; continue;
                case 17:
                    i4 = ((api.android.view.View) o4).getBottom();
                    i0 = api.java.lang.Math.max(i0, i4);
                case 18:
                    i2 = i2 + 1;
                    block = 14; continue;
                case 19:
                    i1 = ((api.android.view.View) o1).getScrollY();
                    i0 = i0 - i1;
                    return i0;
            }
        }
    }

    /** b(Landroid/graphics/Rect;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W4.m) self).a;
                    i1 = ((api.W4.m) self).f;
                    i0 = ((api.android.view.View) o0).canScrollVertically(i1);
                    i1 = ((api.W4.m) self).c;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                    block = 3; continue;
                case 2:
                    i2 = ((api.W4.m) self).a();
                    i3 = ((api.W4.m) self).c();
                    i2 = i2 + i3;
                case 3:
                    i3 = ((api.android.graphics.Rect) arg1).top;
                    iA1 = ((api.android.graphics.Rect) arg1).bottom;
                    iA1 = api.W4.o.l(i1, i0, i2, i3, iA1);
                    return iA1;
            }
        }
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.W4.m) self).a;
                    o1 = ((api.W4.m) self).b;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    o1 = ((api.W4.m) self).g;
                    ((api.android.view.View) o0).getLocationInWindow(o1);
                    o0 = ((api.W4.m) self).b;
                    o1 = ((api.W4.m) self).h;
                    ((api.android.view.View) o0).getLocationInWindow(o1);
                    o0 = ((api.W4.m) self).g;
                    i1 = 1;
                    i0 = ((int[]) o0)[i1];
                    o2 = ((api.W4.m) self).h;
                    i1 = ((int[]) o2)[i1];
                    i0 = i0 - i1;
                    return i0;
            }
        }
    }

    /** d(Landroid/graphics/Rect;)Z */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "seenPartOfHost";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.W4.m) self).i;
                    i1 = ((api.android.graphics.Rect) arg1).isEmpty();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 != 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.W4.m) self).b(arg1);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = i3;
                    block = 4; continue;
                case 3:
                    i1 = i2;
                case 4:
                    ((api.W4.m) self).i = i1;
                    if (i1 != i0) { block = 6; continue; }
                case 5:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    i2 = i3;
                case 7:
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    ((api.android.graphics.drawable.Drawable) self).setBounds(arg1);
                case 9:
                    return i2;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.W4.m) self).i;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i0 = ((api.android.graphics.Rect) o0).left;
                    o1 = ((api.W4.m) self).b;
                    i1 = ((api.android.view.View) o1).getScrollX();
                    i0 = i0 + i1;
                    i1 = ((api.W4.m) self).c;
                    o2 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i2 = ((api.android.graphics.Rect) o2).top;
                    o3 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i3 = ((api.android.graphics.Rect) o3).bottom;
                    i4 = ((api.W4.m) self).e;
                    o5 = ((api.W4.m) self).b;
                    i5 = ((api.android.view.View) o5).getScrollY();
                    i1 = api.W4.o.m(i1, i2, i3, i4, i5);
                    o2 = ((api.W4.m) self).d;
                    o3 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i3 = ((api.android.graphics.Rect) o3).width();
                    i3 = i3 + i0;
                    i4 = ((api.W4.m) self).e;
                    i4 = i4 + i1;
                    ((api.android.graphics.drawable.Drawable) o2).setBounds(i0, i1, i3, i4);
                    o0 = ((api.W4.m) self).d;
                    ((api.android.graphics.drawable.GradientDrawable) o0).draw(arg1);
                    return;
            }
        }
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        int i0 = 0;
        i0 = -3;
        return i0;
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.W4.m) self).d;
        ((api.android.graphics.drawable.GradientDrawable) o0).setAlpha(arg1);
        return;
    }

    /** setColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setColorFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.W4.m) self).d;
        ((api.android.graphics.drawable.GradientDrawable) o0).setColorFilter(arg1);
        return;
    }
}
