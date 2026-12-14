package lowered.H2;

/** H2.e */
public final class e {
    /** Landroid/content/Context; */
    public Object a;
    public int b;
    public int c;
    public int d;
    /** Landroid/view/ViewGroup; */
    public Object e;
    /** Landroid/view/View; */
    public Object f;
    /** Landroid/view/View; */
    public Object g;
    /** Landroid/view/View; */
    public Object h;
    /** Ljava/util/List; */
    public Object i;

    /** <init>(Landroid/content/Context;IIIIIIILkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "findViewById";
                    api.kotlin.jvm.internal.p.g(arg9, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.H2.e) self).a = arg1;
                    ((api.H2.e) self).b = arg2;
                    oA2 = ((api.android.content.Context) arg1).getResources();
                    arg2 = ((api.android.content.res.Resources) oA2).getDimensionPixelSize(arg3);
                    ((api.H2.e) self).c = arg2;
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(arg4);
                    ((api.H2.e) self).d = iA1;
                    arg1 = api.f7.q.m();
                    ((api.H2.e) self).i = arg1;
                    ((api.H2.e) self).d(arg9, arg6);
                    ((api.H2.e) self).c(arg9, arg8);
                    iA1 = api.e.f.X2;
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg9).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    ((api.H2.e) self).h = arg1;
                    iA1 = api.e.f.q1;
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg9).invoke(arg1);
                    arg2 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    arg3 = 0;
                    oA3 = null;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    block = 3; continue;
                case 2:
                    arg1 = oA3;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    oA2 = api.H2.d.$allocate();
                    ((api.H2.d) oA2).$init(self);
                    ((api.android.view.View) arg1).addOnLayoutChangeListener(oA2);
                    oA3 = arg1;
                case 5:
                    ((api.H2.e) self).e = oA3;
                    ((api.H2.e) self).g(arg5, arg7);
                    return;
            }
        }
    }

    /** a(LH2/e;Landroid/view/View;IIIIIIII)V */
    public static void a(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        api.H2.e.e(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10);
        return;
    }

    /** e(LH2/e;Landroid/view/View;IIIIIIII)V */
    public static void e(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        ((api.H2.e) arg1).b();
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H2.e) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.H2.e) self).f;
                    o2 = ((api.H2.e) self).g;
                    o1 = new api.android.view.View[] {(api.android.view.View) o1, (api.android.view.View) o2};
                    o1 = api.f7.q.r(o1);
                    i2 = ((api.java.util.List) o1).size();
                    o3 = ((api.H2.e) self).i;
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 == i3) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o2 = ((api.H2.e) self).h;
                    if (o2 == null) { block = 7; continue; }
                case 5:
                    o2 = ((api.android.view.View) o2).getLayoutParams();
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    i2 = ((api.android.view.ViewGroup$LayoutParams) o2).width;
                    block = 8; continue;
                case 7:
                    i2 = 0;
                    o2 = null;
                case 8:
                    i3 = ((api.android.view.View) o0).getWidth();
                    i4 = ((api.android.view.View) o0).getPaddingLeft();
                    i3 = i3 - i4;
                    i0 = ((api.android.view.View) o0).getPaddingRight();
                    i3 = i3 - i0;
                    i3 = i3 - i2;
                    if (i3 > 0) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    o0 = api.H2.h.a;
                    o2 = ((api.H2.e) self).i;
                    i3 = api.H2.c.b(i3);
                    i4 = ((api.H2.e) self).c;
                    i4 = api.H2.c.b(i4);
                    i5 = ((api.H2.e) self).d;
                    i5 = api.H2.c.b(i5);
                    o0 = ((api.H2.h) o0).a(o2, i3, i4, i5);
                    o0 = api.f7.q.h1(o1, o0);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 11:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.e7.n.class);
                    o2 = ((api.e7.n) o1).a();
                    o2 = bridge.Runtime.cast(o2, api.android.view.View.class);
                    o1 = ((api.e7.n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.H2.c.class);
                    i1 = ((api.H2.c) o1).f();
                    ((api.H2.e) self).f(o2, i1);
                    block = 11; continue;
                case 13:
                    return;
            }
        }
    }

    /** c(Lkotlin/jvm/functions/Function1;I)V */
    public static void c(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.s3;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    o0 = ((api.H2.e) self).a;
                    i1 = api.e.e.a;
                    o0 = api.androidx.core.content.ContextCompat.getDrawable(o0, i1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (arg2 == 0) { block = 4; continue; }
                case 2:
                    o1 = api.android.graphics.PorterDuffColorFilter.$allocate();
                    o2 = api.android.graphics.PorterDuff$Mode.SRC_ATOP;
                    ((api.android.graphics.PorterDuffColorFilter) o1).$init(arg2, o2);
                    ((api.android.graphics.drawable.Drawable) o0).setColorFilter(o1);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    ((api.android.view.View) arg1).setBackground(o0);
                    i2 = ((api.H2.e) self).b;
                    i9 = 253;
                    i10 = 0;
                    o10 = null;
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = arg1;
                    api.W4.a.e(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, o10);
                    ((api.H2.e) self).g = arg1;
                    return;
            }
        }
    }

    /** d(Lkotlin/jvm/functions/Function1;I)V */
    public static void d(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.f.U8;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    o0 = ((api.H2.e) self).a;
                    i1 = api.e.e.c;
                    o0 = api.androidx.core.content.ContextCompat.getDrawable(o0, i1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (arg2 == 0) { block = 4; continue; }
                case 2:
                    o1 = api.android.graphics.PorterDuffColorFilter.$allocate();
                    o2 = api.android.graphics.PorterDuff$Mode.SRC_ATOP;
                    ((api.android.graphics.PorterDuffColorFilter) o1).$init(arg2, o2);
                    ((api.android.graphics.drawable.Drawable) o0).setColorFilter(o1);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    ((api.android.view.View) arg1).setBackground(o0);
                    i2 = ((api.H2.e) self).b;
                    i9 = 253;
                    i10 = 0;
                    o10 = null;
                    i1 = 0;
                    o1 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = arg1;
                    api.W4.a.e(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, o10);
                    ((api.H2.e) self).f = arg1;
                    return;
            }
        }
    }

    /** f(Landroid/view/View;I)V */
    public static void f(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getLayoutParams();
                    i1 = (o0 instanceof api.android.widget.LinearLayout$LayoutParams ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.widget.LinearLayout$LayoutParams.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.android.widget.LinearLayout$LayoutParams) o0).width = arg2;
                    arg2 = 0;
                    oA2 = null;
                    ((api.android.widget.LinearLayout$LayoutParams) o0).weight = Float.intBitsToFloat(arg2);
                    ((api.android.view.View) arg1).setLayoutParams(o0);
                case 5:
                    return;
            }
        }
    }

    /** g(II)V */
    public static void g(Object self, int arg1, int arg2) throws Throwable {
        long l0 = 0L, lA1 = 0L;
        l0 = (long) arg1;
        lA1 = (long) arg2;
        ((api.H2.e) self).h(l0, lA1);
        return;
    }

    /** h(JJ)V */
    public static void h(Object self, long arg1, long arg2) throws Throwable {
        Object oA1 = null, oA2 = null;
        oA1 = api.java.lang.Long.valueOf(arg1);
        oA2 = api.java.lang.Long.valueOf(arg2);
        oA1 = new api.java.lang.Long[] {(api.java.lang.Long) oA1, (api.java.lang.Long) oA2};
        oA1 = api.f7.q.p(oA1);
        ((api.H2.e) self).i = oA1;
        ((api.H2.e) self).b();
        return;
    }
}
