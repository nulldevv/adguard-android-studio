package lowered.B4;

/** B4.d */
public final class d {
    /** Landroid/content/Context; */
    public Object d;
    public String e;
    public boolean f;
    public boolean g;
    /** LA4/g; */
    public Object h;
    /** LA4/e; */
    public Object i;
    /** LA4/f; */
    public Object j;
    /** LA4/c; */
    public Object k;
    /** LB4/d$a; */
    public Object l;
    public boolean m;
    public String n;
    /** Ljava/util/ArrayList; */
    public Object o;
    /** LA4/w; */
    public Object p;
    public int q;

    /** <init>(ILandroid/content/Context;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.B4.a) self).$init(arg1);
        ((api.B4.d) self).d = arg2;
        arg1 = api.i3.b.v0;
        i0 = 0;
        o0 = null;
        i1 = 2;
        i2 = 0;
        o2 = null;
        arg1 = api.y3.b.b(arg2, arg1, i0, i1, o2);
        ((api.B4.d) self).f = arg1;
        arg1 = api.i3.b.u0;
        arg1 = api.y3.b.b(arg2, arg1, i0, i1, o2);
        ((api.B4.d) self).g = arg1;
        oA1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) oA1).$init();
        ((api.B4.d) self).o = oA1;
        oA1 = api.A4.w.$allocate();
        ((api.A4.w) oA1).$init();
        ((api.B4.d) self).p = oA1;
        arg1 = ((api.B4.d) self).p();
        ((api.B4.d) self).q = arg1;
        return;
    }

    /** f(LE4/g;Ly4/p;LD4/m;Landroid/view/View;)V */
    public static void f(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.B4.d.i(arg1, arg2, arg3, arg4);
        return;
    }

    /** g(LB4/d;)LA4/w; */
    public static Object g(Object arg1) throws Throwable {
        arg1 = ((api.B4.d) arg1).p;
        return arg1;
    }

    /** i(LE4/g;Ly4/p;LD4/m;Landroid/view/View;)V */
    public static void i(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg4 = "$config";
        api.kotlin.jvm.internal.p.g(arg1, arg4);
        arg4 = "$dialog";
        api.kotlin.jvm.internal.p.g(arg2, arg4);
        arg4 = "$progress";
        api.kotlin.jvm.internal.p.g(arg3, arg4);
        arg1 = ((api.E4.g) arg1).b();
        ((api.y4.d$b) arg1).a(arg2, arg3);
        return;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B4.d) self).q;
        return i0;
    }

    /** e(Landroid/view/ViewGroup;Ly4/p;I)V */
    public static void e(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = "rootView";
                    api.kotlin.jvm.internal.p.g(arg1, oA3);
                    oA3 = "dialog";
                    api.kotlin.jvm.internal.p.g(arg2, oA3);
                    oA3 = api.B4.a.c();
                    o0 = ((api.B4.d) self).o();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Starting default ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = " act inflating";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.a) oA3).debug(o0);
                    oA3 = ((api.android.view.View) arg1).getContext();
                    oA3 = api.android.view.LayoutInflater.from(oA3);
                    i0 = ((api.B4.d) self).p();
                    i1 = 0;
                    o1 = null;
                    oA3 = ((api.android.view.LayoutInflater) oA3).inflate(i0, arg1, i1);
                    ((api.android.view.ViewGroup) arg1).addView(oA3);
                    oA3 = ((api.android.view.View) arg1).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(oA3, o0);
                    arg3 = api.com.adguard.mobile.multikit.common.ui.extension.e.a(oA3);
                    if (arg3 == 0) { block = 4; continue; }
                case 1:
                    arg3 = ((api.B4.d) self).g;
                    if (arg3 == 0) { block = 4; continue; }
                case 2:
                    oA3 = ((api.B4.d) self).j;
                    if (oA3 == null) { block = 4; continue; }
                case 3:
                    oA3 = api.y4.j.l(arg1);
                    block = 5; continue;
                case 4:
                    arg3 = 0;
                    oA3 = null;
                case 5:
                    o0 = ((api.B4.d) self).o;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 34; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.A4.h.class);
                    o2 = ((api.A4.E) o1).b();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.A4.F.class);
                    i4 = (o3 instanceof api.A4.f ? 1 : 0);
                    if (i4 == 0) { block = 14; continue; }
                case 10:
                    o3 = bridge.Runtime.cast(o3, api.A4.f.class);
                    if (oA3 == null) { block = 12; continue; }
                case 11:
                    i4 = ((api.y4.k) oA3).b();
                    block = 13; continue;
                case 12:
                    i4 = ((api.A4.E) o1).a();
                case 13:
                    ((api.B4.d) self).u(o3, arg1, i4, arg2);
                    block = 8; continue;
                case 14:
                    i4 = (o3 instanceof api.A4.g ? 1 : 0);
                    if (i4 == 0) { block = 19; continue; }
                case 15:
                    o3 = bridge.Runtime.cast(o3, api.A4.g.class);
                    if (oA3 == null) { block = 17; continue; }
                case 16:
                    i4 = ((api.y4.k) oA3).a();
                    block = 18; continue;
                case 17:
                    i4 = ((api.A4.E) o1).a();
                case 18:
                    ((api.B4.d) self).v(o3, arg1, i4);
                    block = 8; continue;
                case 19:
                    i4 = (o3 instanceof api.A4.e ? 1 : 0);
                    if (i4 == 0) { block = 24; continue; }
                case 20:
                    o3 = bridge.Runtime.cast(o3, api.A4.e.class);
                    if (oA3 == null) { block = 22; continue; }
                case 21:
                    i4 = ((api.y4.k) oA3).a();
                    block = 23; continue;
                case 22:
                    i4 = ((api.A4.E) o1).a();
                case 23:
                    ((api.B4.d) self).t(o3, arg1, i4, arg2);
                    block = 8; continue;
                case 24:
                    i4 = (o3 instanceof api.A4.c ? 1 : 0);
                    if (i4 == 0) { block = 29; continue; }
                case 25:
                    o3 = bridge.Runtime.cast(o3, api.A4.c.class);
                    if (oA3 == null) { block = 27; continue; }
                case 26:
                    i4 = ((api.y4.k) oA3).a();
                    block = 28; continue;
                case 27:
                    i4 = ((api.A4.E) o1).a();
                case 28:
                    ((api.B4.d) self).r(o3, arg1, i4, arg2);
                    block = 8; continue;
                case 29:
                    i4 = (o3 instanceof api.A4.b ? 1 : 0);
                    if (i4 == 0) { block = 31; continue; }
                case 30:
                    o3 = bridge.Runtime.cast(o3, api.A4.b.class);
                    i4 = ((api.A4.E) o1).a();
                    ((api.B4.d) self).q(o3, arg1, i4, arg2);
                    block = 8; continue;
                case 31:
                    i4 = (o3 instanceof api.A4.d ? 1 : 0);
                    if (i4 == 0) { block = 33; continue; }
                case 32:
                    o3 = bridge.Runtime.cast(o3, api.A4.d.class);
                    i4 = ((api.A4.E) o1).a();
                    ((api.B4.d) self).s(o3, arg1, i4);
                    block = 8; continue;
                case 33:
                    o4 = api.B4.a.c();
                    o3 = ((api.A4.F) o3).b();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Unknown element type ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.a) o4).warn(o3);
                    block = 8; continue;
                case 34:
                    iA2 = ((api.B4.d) self).m;
                    if (iA2 == 0) { block = 36; continue; }
                case 35:
                    arg2 = ((api.B4.d) self).o;
                    arg2 = api.f7.q.l0(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.A4.h.class);
                    iA2 = ((api.A4.E) arg2).a();
                    ((api.B4.d) self).w(arg1, iA2);
                case 36:
                    arg1 = api.B4.a.c();
                    arg2 = ((api.B4.d) self).o();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Default ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg2);
                    arg2 = " act has been inflated successfully";
                    ((api.java.lang.StringBuilder) oA3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.C3.a) arg1).debug(arg2);
                    return;
            }
        }
    }

    /** h(Landroid/view/ViewGroup;ILE4/g;Ly4/p;)Landroid/widget/Button; */
    public static Object h(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i9 = 0, i11 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E4.g) arg3).h();
                    o0 = ((api.i5.d) o0).k();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    i2 = ((api.java.lang.CharSequence) o0).length();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    block = 13; continue;
                case 3:
                    i2 = ((api.E4.g) arg3).g();
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 13; continue;
                case 5:
                    o2 = ((api.E4.g) arg3).f();
                    o6 = ((api.i5.d) o2).k();
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.random());
                    i4 = 0x7fffffff;
                    l4 = Double.doubleToRawLongBits((double) i4);
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) * Double.longBitsToDouble(l4));
                    i9 = (int) Double.longBitsToDouble(l2);
                    o10 = api.android.widget.Button.$allocate();
                    o2 = ((api.android.view.View) arg1).getContext();
                    i3 = ((api.E4.g) arg3).g();
                    i11 = 0;
                    o11 = null;
                    ((api.android.widget.Button) o10).$init(o2, o1, i11, i3);
                    ((api.android.view.View) o10).setId(i9);
                    o12 = api.D4.m.$allocate();
                    o3 = ((api.E4.g) arg3).d();
                    i7 = ((api.E4.g) arg3).e();
                    o8 = ((api.E4.g) arg3).a();
                    o1 = o12;
                    o2 = arg1;
                    o4 = o10;
                    o5 = o0;
                    ((api.D4.m) o1).$init(o2, o3, o4, o5, o6, i7, o8);
                    o1 = api.androidx.constraintlayout.widget.ConstraintLayout.$allocate();
                    o2 = ((api.android.view.View) arg1).getContext();
                    ((api.androidx.constraintlayout.widget.ConstraintLayout) o1).$init(o2);
                    o2 = api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.$allocate();
                    i3 = -1;
                    i4 = -2;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o2).$init(i3, i4);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o2).topToTop = i11;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o2).bottomToBottom = i11;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o2).startToStart = i11;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o2).endToEnd = i11;
                    o3 = api.e7.E.a;
                    ((api.android.view.ViewGroup) o1).addView(o10, o2);
                    o2 = ((api.android.view.View) arg1).getContext();
                    o3 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    i4 = api.i3.b.q0;
                    i2 = api.y3.f.d(o2, i4);
                    o4 = ((api.android.view.View) arg1).getContext();
                    api.kotlin.jvm.internal.p.f(o4, o3);
                    i3 = api.i3.b.p0;
                    i3 = api.y3.f.d(o4, i3);
                    o4 = ((api.D4.m) o12).e();
                    o5 = api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).$init(i2, i2);
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).bottomToBottom = i9;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).topToTop = i9;
                    o2 = ((api.E4.g) arg3).d();
                    o6 = api.B4.d$b.a;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i2 = ((int[]) o6)[i2];
                    i6 = 1;
                    if (i2 == i6) { block = 11; continue; }
                case 6:
                    i6 = 2;
                    if (i2 == i6) { block = 10; continue; }
                case 7:
                    i6 = 3;
                    if (i2 == i6) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).startToStart = i9;
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).endToEnd = i9;
                    block = 12; continue;
                case 10:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).endToEnd = i9;
                    block = 12; continue;
                case 11:
                    ((api.androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) o5).startToStart = i9;
                case 12:
                    ((api.android.view.ViewGroup$MarginLayoutParams) o5).setMargins(i3, i11, i3, i11);
                    ((api.android.view.ViewGroup) o1).addView(o4, o5);
                    o2 = ((api.D4.m) o12).e();
                    ((api.android.view.View) o2).requestLayout();
                    o2 = api.B4.d$c.$allocate();
                    ((api.B4.d$c) o2).$init(o1);
                    o1 = arg1;
                    i3 = arg2;
                    api.y4.j.f(arg1, arg2, o2);
                    ((api.android.widget.TextView) o10).setText(o0);
                    i0 = ((api.E4.g) arg3).g();
                    api.W4.a.f(o10, i0);
                    o0 = api.B4.c.$allocate();
                    o1 = arg3;
                    o2 = arg4;
                    ((api.B4.c) o0).$init(o1, o2, o12);
                    ((api.android.view.View) o10).setOnClickListener(o0);
                    return o10;
                case 13:
                    return o1;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.B4.d) self).j;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.B4.d) self).h;
                    o1 = ((api.B4.d) self).d;
                    i2 = api.i3.b.C0;
                    ((api.B4.d) self).x(o0, o1, i2);
                    o0 = ((api.B4.d) self).i;
                    o1 = ((api.B4.d) self).d;
                    i2 = api.i3.b.B0;
                    ((api.B4.d) self).x(o0, o1, i2);
                    o0 = ((api.B4.d) self).k;
                    o1 = ((api.B4.d) self).d;
                    i2 = api.i3.b.z0;
                    ((api.B4.d) self).x(o0, o1, i2);
                    o0 = ((api.B4.d) self).l;
                    if (o0 == null) { block = 14; continue; }
                case 2:
                    o1 = ((api.B4.d) self).d;
                    i2 = api.i3.b.A0;
                    i3 = api.i3.b.y0;
                    ((api.B4.d$a) o0).g(o1, i2, i3);
                    block = 14; continue;
                case 3:
                    o0 = ((api.B4.d) self).h;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.B4.d) self).i;
                    o1 = ((api.B4.d) self).d;
                    i2 = api.i3.b.B0;
                    ((api.B4.d) self).x(o0, o1, i2);
                    o0 = ((api.B4.d) self).k;
                    o1 = ((api.B4.d) self).d;
                    i2 = api.i3.b.z0;
                    ((api.B4.d) self).x(o0, o1, i2);
                    o0 = ((api.B4.d) self).l;
                    if (o0 == null) { block = 14; continue; }
                case 5:
                    o1 = ((api.B4.d) self).d;
                    i2 = api.i3.b.A0;
                    i3 = api.i3.b.y0;
                    ((api.B4.d$a) o0).g(o1, i2, i3);
                    block = 14; continue;
                case 6:
                    o0 = ((api.B4.d) self).i;
                    if (o0 == null) { block = 9; continue; }
                case 7:
                    o0 = ((api.B4.d) self).k;
                    o1 = ((api.B4.d) self).d;
                    i2 = api.i3.b.z0;
                    ((api.B4.d) self).x(o0, o1, i2);
                    o0 = ((api.B4.d) self).l;
                    if (o0 == null) { block = 14; continue; }
                case 8:
                    o1 = ((api.B4.d) self).d;
                    i2 = api.i3.b.A0;
                    i3 = api.i3.b.y0;
                    ((api.B4.d$a) o0).g(o1, i2, i3);
                    block = 14; continue;
                case 9:
                    o0 = ((api.B4.d) self).k;
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    o0 = ((api.B4.d) self).l;
                    if (o0 == null) { block = 14; continue; }
                case 11:
                    o1 = ((api.B4.d) self).d;
                    i2 = api.i3.b.A0;
                    i3 = api.i3.b.y0;
                    ((api.B4.d$a) o0).g(o1, i2, i3);
                    block = 14; continue;
                case 12:
                    o0 = ((api.B4.d) self).l;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o1 = ((api.B4.d) self).d;
                    i2 = 0;
                    o2 = null;
                    i3 = api.i3.b.y0;
                    ((api.B4.d$a) o0).g(o1, i2, i3);
                case 14:
                    return;
            }
        }
    }

    /** k(LE4/b;)LB4/d$a; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.E4.b) arg1).j();
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 1;
                    if (i0 <= i1) { block = 3; continue; }
                case 2:
                    o0 = api.B4.d$d.$allocate();
                    ((api.B4.d$d) o0).$init();
                    api.f7.q.B(arg1, o0);
                case 3:
                    o0 = api.B4.d$a.$allocate();
                    ((api.B4.d$a) o0).$init();
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                    i2 = 0;
                    o2 = null;
                case 4:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o1).next();
                    i4 = i2 + 1;
                    if (i2 >= 0) { block = 7; continue; }
                case 6:
                    api.f7.q.w();
                case 7:
                    o3 = bridge.Runtime.cast(o3, api.E4.g.class);
                    o5 = api.A4.b.$allocate();
                    ((api.A4.b) o5).$init(o3);
                    ((api.java.util.AbstractCollection) o0).add(o5);
                    i3 = api.f7.q.o(arg1);
                    if (i2 == i3) { block = 10; continue; }
                case 8:
                    i2 = ((api.E4.b) arg1).g();
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = api.A4.d.$allocate();
                    ((api.A4.d) o2).$init();
                    ((api.java.util.AbstractCollection) o0).add(o2);
                case 10:
                    i2 = i4;
                    block = 4; continue;
                case 11:
                    return o0;
            }
        }
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.B4.d) self).m;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.B4.d) self).j;
                    o3 = ((api.B4.d) self).h;
                    o4 = ((api.B4.d) self).i;
                    o5 = ((api.B4.d) self).k;
                    o6 = ((api.B4.d) self).l;
                    o1 = self;
                    ((api.B4.d) o1).n(o2, o3, o4, o5, o6);
                    block = 3; continue;
                case 2:
                    o8 = ((api.B4.d) self).j;
                    o9 = ((api.B4.d) self).h;
                    o10 = ((api.B4.d) self).i;
                    o11 = ((api.B4.d) self).k;
                    o12 = ((api.B4.d) self).l;
                    o7 = self;
                    ((api.B4.d) o7).m(o8, o9, o10, o11, o12);
                case 3:
                    return;
            }
        }
    }

    /** m(LA4/f;LA4/g;LA4/e;LA4/c;Ljava/util/List;)V */
    public static void m(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.B4.d) self).o;
                    o1 = api.A4.m.$allocate();
                    o2 = api.kotlin.jvm.internal.K.$allocate();
                    i3 = 5;
                    ((api.kotlin.jvm.internal.K) o2).$init(i3);
                    ((api.kotlin.jvm.internal.K) o2).a(arg1);
                    ((api.kotlin.jvm.internal.K) o2).a(arg2);
                    ((api.kotlin.jvm.internal.K) o2).a(arg3);
                    ((api.kotlin.jvm.internal.K) o2).a(arg4);
                    iA1 = 0;
                    arg1 = null;
                    if (arg5 == null) { block = 2; continue; }
                case 1:
                    arg2 = new api.A4.i[iA1];
                    arg2 = ((api.java.util.Collection) arg5).toArray(arg2);
                    arg2 = bridge.Runtime.cast(arg2, api.A4.i[].class);
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    arg2 = new api.A4.i[iA1];
                case 3:
                    ((api.kotlin.jvm.internal.K) o2).b(arg2);
                    iA1 = ((api.kotlin.jvm.internal.K) o2).c();
                    arg1 = new api.A4.i[iA1];
                    arg1 = ((api.kotlin.jvm.internal.K) o2).d(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.A4.i[].class);
                    ((api.A4.m) o1).$init(arg1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
            }
        }
    }

    /** n(LA4/f;LA4/g;LA4/e;LA4/c;Ljava/util/List;)V */
    public static void n(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.B4.d) self).o;
                    o1 = api.A4.o.$allocate();
                    i2 = 4;
                    o2 = new api.A4.i[i2];
                    i3 = 0;
                    o3 = null;
                    ((Object[]) o2)[i3] = arg1;
                    iA1 = 1;
                    ((Object[]) o2)[iA1] = arg2;
                    iA1 = 2;
                    ((Object[]) o2)[iA1] = arg3;
                    iA1 = 3;
                    ((Object[]) o2)[iA1] = arg4;
                    ((api.A4.o) o1).$init(o2);
                    ((api.java.util.ArrayList) o0).add(o1);
                    if (arg5 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.B4.d) self).o;
                    arg2 = api.A4.n.$allocate();
                    arg3 = new api.A4.i[i3];
                    arg3 = ((api.java.util.Collection) arg5).toArray(arg3);
                    arg3 = bridge.Runtime.cast(arg3, api.A4.i[].class);
                    iA4 = java.lang.reflect.Array.getLength(arg3);
                    arg3 = api.java.util.Arrays.copyOf(arg3, iA4);
                    arg3 = bridge.Runtime.cast(arg3, api.A4.i[].class);
                    ((api.A4.n) arg2).$init(arg3);
                    ((api.java.util.ArrayList) arg1).add(arg2);
                case 2:
                    return;
            }
        }
    }

    /** o()Ljava/lang/String; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B4.d) self).e;
        return o0;
    }

    /** p()I */
    public static int p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.B4.d) self).k;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.A4.c) o0).d();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i0 = ((api.E4.d) o0).c();
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    i0 = api.i3.g.F;
                    block = 7; continue;
                case 4:
                    i0 = ((api.B4.d) self).m;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = api.i3.g.D;
                    block = 7; continue;
                case 6:
                    i0 = api.i3.g.E;
                case 7:
                    return i0;
            }
        }
    }

    /** q(LA4/b;Landroid/view/ViewGroup;ILy4/p;)V */
    public static void q(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A4.b) arg1).d();
                    arg2 = ((api.B4.d) self).h(arg2, arg3, o0, arg4);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.A4.F) arg1).a();
                    api.y4.j.g(arg2, iA1);
                case 2:
                    return;
            }
        }
    }

    /** r(LA4/c;Landroid/view/ViewGroup;ILy4/p;)V */
    public static void r(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.B4.d$f.$allocate();
                    ((api.B4.d$f) o0).$init(self, arg2, arg1);
                    arg2 = api.y4.j.f(arg2, arg3, o0);
                    arg3 = ((api.A4.F) arg1).a();
                    api.y4.j.g(arg2, arg3);
                    arg1 = ((api.A4.c) arg1).d();
                    arg1 = ((api.E4.d) arg1).a();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.E4.f) arg1).a(arg2, arg4);
                case 2:
                    return;
            }
        }
    }

    /** s(LA4/d;Landroid/view/ViewGroup;I)V */
    public static void s(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        o0 = api.android.view.View.$allocate();
        o1 = ((api.android.view.View) arg2).getContext();
        i2 = api.i3.i.d;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        ((api.android.view.View) o0).$init(o1, o3, i4, i2);
        oA3 = ((api.android.view.View) arg2).findViewById(arg3);
        oA3 = bridge.Runtime.cast(oA3, api.android.widget.LinearLayout.class);
        arg2 = ((api.android.view.View) arg2).getContext();
        i1 = api.i3.i.d;
        i2 = 0x10100f5;
        o2 = new int[] {i2};
        arg2 = ((api.android.content.Context) arg2).obtainStyledAttributes(i1, o2);
        i1 = -2;
        i1 = ((api.android.content.res.TypedArray) arg2).getDimensionPixelSize(i4, i1);
        ((api.android.content.res.TypedArray) arg2).recycle();
        arg2 = api.android.view.ViewGroup$LayoutParams.$allocate();
        i2 = -1;
        ((api.android.view.ViewGroup$LayoutParams) arg2).$init(i2, i1);
        ((api.android.view.ViewGroup) oA3).addView(o0, arg2);
        iA2 = api.i3.i.d;
        api.W4.a.f(o0, iA2);
        iA1 = ((api.A4.F) arg1).a();
        api.y4.j.g(o0, iA1);
        return;
    }

    /** t(LA4/e;Landroid/view/ViewGroup;ILy4/p;)V */
    public static void t(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.A4.e) arg1).d();
                    o1 = ((api.A4.e) arg1).e();
                    o1 = ((api.C4.e) o1).d();
                    o1 = ((api.i5.d) o1).k();
                    o2 = ((api.A4.e) arg1).e();
                    i2 = ((api.C4.e) o2).c();
                    arg2 = api.y4.j.d(arg2, arg3, i0, o1, i2);
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    oA3 = ((api.A4.e) arg1).e();
                    oA3 = ((api.C4.e) oA3).b();
                    if (oA3 == null) { block = 3; continue; }
                case 2:
                    ((api.D4.i) oA3).a(arg2, arg4);
                case 3:
                    arg3 = ((api.A4.F) arg1).a();
                    api.y4.j.g(arg2, arg3);
                    arg3 = ((api.A4.e) arg1).d();
                    api.W4.a.c(arg2, arg3);
                    arg1 = ((api.A4.e) arg1).e();
                    iA1 = ((api.C4.e) arg1).a();
                    ((api.android.view.View) arg2).setTextAlignment(iA1);
                case 4:
                    return;
            }
        }
    }

    /** u(LA4/f;Landroid/view/ViewGroup;ILy4/p;)V */
    public static void u(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.B4.d$e.$allocate();
                    ((api.B4.d$e) o0).$init(self, arg2, arg1);
                    arg2 = api.y4.j.f(arg2, arg3, o0);
                    arg3 = ((api.A4.F) arg1).a();
                    api.y4.j.g(arg2, arg3);
                    arg1 = ((api.A4.f) arg1).d();
                    arg1 = ((api.E4.d) arg1).a();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.E4.f) arg1).a(arg2, arg4);
                case 2:
                    return;
            }
        }
    }

    /** v(LA4/g;Landroid/view/ViewGroup;I)V */
    public static void v(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i2 = ((api.A4.g) arg1).d();
                    o0 = ((api.A4.g) arg1).e();
                    o3 = ((api.i5.d) o0).k();
                    i5 = 16;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o0 = arg2;
                    i1 = arg3;
                    arg2 = api.y4.j.e(o0, i1, i2, o3, i4, i5, o6);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.A4.F) arg1).a();
                    api.y4.j.g(arg2, arg3);
                    iA1 = ((api.A4.g) arg1).d();
                    api.W4.a.c(arg2, iA1);
                case 2:
                    return;
            }
        }
    }

    /** w(Landroid/view/ViewGroup;I)V */
    public static void w(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.view.View) arg1).findViewById(arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA2 = null;
                    oA2 = new api.android.view.View[arg2];
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    api.W4.o.f(arg1, oA2, o1, i0, o1);
                case 2:
                    return;
            }
        }
    }

    /** x(LA4/F;Landroid/content/Context;I)V */
    public static void x(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.A4.F) arg1).a();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA2 = api.y3.f.d(arg2, arg3);
                    ((api.A4.F) arg1).c(iA2);
                case 4:
                    return;
            }
        }
    }

    /** y(Ljava/lang/String;Li5/d;LC4/f;LE4/d;LE4/d;LE4/b;)V */
    public static void y(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "title";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "message";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "buttons";
                    api.kotlin.jvm.internal.p.g(arg6, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    o1 = api.A4.f.$allocate();
                    ((api.A4.f) o1).$init(arg4);
                    block = 3; continue;
                case 2:
                    o1 = o0;
                case 3:
                    ((api.B4.d) self).j = o1;
                    iA4 = ((api.C5.b) arg2).c();
                    if (iA4 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = o0;
                case 6:
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    arg4 = api.A4.g.$allocate();
                    i1 = api.i3.i.j;
                    ((api.A4.g) arg4).$init(arg2, i1);
                    block = 9; continue;
                case 8:
                    arg4 = o0;
                case 9:
                    ((api.B4.d) self).h = arg4;
                    arg2 = ((api.C5.b) arg3).a();
                    arg2 = bridge.Runtime.cast(arg2, api.C4.e.class);
                    if (arg2 == null) { block = 14; continue; }
                case 10:
                    arg3 = api.A4.e.$allocate();
                    iA4 = ((api.C4.e) arg2).e();
                    if (iA4 == 0) { block = 12; continue; }
                case 11:
                    iA4 = api.i3.i.i;
                    block = 13; continue;
                case 12:
                    iA4 = api.i3.i.h;
                case 13:
                    ((api.A4.e) arg3).$init(arg2, iA4);
                    block = 15; continue;
                case 14:
                    arg3 = o0;
                case 15:
                    ((api.B4.d) self).i = arg3;
                    if (arg5 == null) { block = 17; continue; }
                case 16:
                    o0 = api.A4.c.$allocate();
                    ((api.A4.c) o0).$init(arg5);
                case 17:
                    ((api.B4.d) self).k = o0;
                    arg2 = ((api.B4.d) self).k(arg6);
                    ((api.B4.d) self).l = arg2;
                    if (arg5 == null) { block = 20; continue; }
                case 18:
                    iA2 = ((api.E4.d) arg5).c();
                    iA3 = 1;
                    if (iA2 != iA3) { block = 20; continue; }
                case 19:
                    block = 24; continue;
                case 20:
                    iA2 = ((api.B4.d) self).f;
                    if (iA2 == 0) { block = 23; continue; }
                case 21:
                    arg2 = ((api.B4.d) self).d;
                    iA2 = api.com.adguard.mobile.multikit.common.ui.extension.e.a(arg2);
                    if (iA2 == 0) { block = 23; continue; }
                case 22:
                    iA3 = 0;
                    arg3 = null;
                    block = 24; continue;
                case 23:
                    iA3 = ((api.E4.b) arg6).e();
                case 24:
                    ((api.B4.d) self).m = iA3;
                    ((api.B4.d) self).n = arg1;
                    ((api.B4.d) self).j();
                    ((api.B4.d) self).l();
                    return;
            }
        }
    }
}
