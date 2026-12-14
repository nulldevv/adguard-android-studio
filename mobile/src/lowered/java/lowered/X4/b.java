package lowered.X4;

/** X4.b */
public final class b {

    /** a(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.android.graphics.drawable.Drawable) arg1).getConstantState();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.graphics.drawable.Drawable$ConstantState) o0).newDrawable();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o1 = api.android.graphics.ColorMatrix.$allocate();
                    ((api.android.graphics.ColorMatrix) o1).$init();
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.ColorMatrix) o1).setSaturation(Float.intBitsToFloat(i2));
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o2 = api.android.graphics.ColorMatrixColorFilter.$allocate();
                    ((api.android.graphics.ColorMatrixColorFilter) o2).$init(o1);
                    ((api.android.graphics.drawable.Drawable) o0).setColorFilter(o2);
                case 6:
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = o0;
                case 9:
                    return arg1;
            }
        }
    }

    /** b()Landroid/graphics/ColorMatrixColorFilter; */
    public static Object b() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.android.graphics.ColorMatrix.$allocate();
        ((api.android.graphics.ColorMatrix) o0).$init();
        i1 = 0;
        o1 = null;
        ((api.android.graphics.ColorMatrix) o0).setSaturation(Float.intBitsToFloat(i1));
        o1 = api.android.graphics.ColorMatrixColorFilter.$allocate();
        ((api.android.graphics.ColorMatrixColorFilter) o1).$init(o0);
        return o1;
    }

    /** c(Lx5/n;Ljava/lang/String;LX4/a;)Landroid/graphics/drawable/Drawable; */
    public static Object c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "packageName";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg1 = ((api.x5.n) arg1).i(arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.E5.b.class);
                    arg2 = api.X4.a.Normal;
                    i0 = 0;
                    o0 = null;
                    if (arg3 != arg2) { block = 9; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.E5.b) arg1).a();
                    block = 4; continue;
                case 3:
                    arg2 = o0;
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    ((api.android.graphics.drawable.Drawable) arg2).setColorFilter(o0);
                case 7:
                    if (arg1 == null) { block = 12; continue; }
                case 8:
                    o0 = ((api.E5.b) arg1).a();
                    block = 12; continue;
                case 9:
                    if (arg1 == null) { block = 12; continue; }
                case 10:
                    arg1 = ((api.E5.b) arg1).a();
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    o0 = api.X4.b.a(arg1);
                case 12:
                    return o0;
            }
        }
    }

    /** d(Landroid/widget/Button;LX4/a;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.X4.a.GrayedOut;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.view.View) arg1).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = api.i3.b.R;
                    iA1 = api.y3.c.a(arg2, i0);
                    arg2 = api.android.content.res.ColorStateList.valueOf(iA1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg2 = null;
                case 3:
                    ((api.android.view.View) arg1).setBackgroundTintList(arg2);
                    return;
            }
        }
    }

    /** e(Lp5/b;LX4/a;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "colorStrategy";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.X4.b$a.a;
                    iA1 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg2 = api.X4.b.b();
                    ((api.p5.b) arg1).setCompoundButtonDrawableColorFilter(arg2);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg2 = null;
                    ((api.p5.b) arg1).setCompoundButtonDrawableColorFilter(arg2);
                case 5:
                    return;
            }
        }
    }

    /** f(Landroid/graphics/drawable/Drawable;LX4/a;)Landroid/graphics/drawable/Drawable; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "colorStrategy";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.X4.a.Normal;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                    ((api.android.graphics.drawable.Drawable) arg1).setColorFilter(arg2);
                    block = 3; continue;
                case 2:
                    arg1 = api.X4.b.a(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** g(Landroid/widget/ImageView;LX4/a;)V */
    public static void g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.X4.a.GrayedOut;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.view.View) arg1).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = api.i3.b.R;
                    iA1 = api.y3.c.a(arg2, i0);
                    arg2 = api.android.content.res.ColorStateList.valueOf(iA1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg2 = null;
                case 3:
                    ((api.android.widget.ImageView) arg1).setImageTintList(arg2);
                    return;
            }
        }
    }

    /** h(Lp5/m;LX4/a;)V */
    public static void h(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "colorStrategy";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.X4.b$a.a;
                    iA1 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    iA1 = api.i3.b.e0;
                    ((api.p5.m) arg1).setTrackTintListColorByAttribute(iA1);
                    iA1 = api.i3.b.d0;
                    ((api.p5.m) arg1).setThumbTintListColorByAttribute(iA1);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg2 = null;
                    ((api.p5.m) arg1).setTrackTintListColorByAttribute(iA1);
                    ((api.p5.m) arg1).setThumbTintListColorByAttribute(iA1);
                case 5:
                    return;
            }
        }
    }

    /** i(Lp5/a;LX4/a;II)V */
    public static void i(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "colorStrategy";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.X4.b$a.a;
                    iA1 = ((api.java.lang.Enum) arg2).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    arg3 = 2;
                    if (iA1 == arg3) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    ((api.p5.a) arg1).setActiveStartIcon(arg4);
                    ((api.p5.a) arg1).setNonActiveStartIcon(arg4);
                    block = 5; continue;
                case 4:
                    ((api.p5.a) arg1).setActiveStartIcon(arg3);
                    ((api.p5.a) arg1).setNonActiveStartIcon(arg4);
                case 5:
                    return;
            }
        }
    }

    /** j(Z)LX4/a; */
    public static Object j(int arg1) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA0 = api.X4.a.Normal;
                    block = 3; continue;
                case 2:
                    oA0 = api.X4.a.GrayedOut;
                case 3:
                    return oA0;
            }
        }
    }
}
