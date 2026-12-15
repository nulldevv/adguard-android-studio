package lowered.D4;

/** Buttons.kt (D4.g) */
public final class Buttons$g {
    /** LD4/g$a; */
    public static Object m;
    public static int n;
    public static int o;
    public static int p;
    public static int q;
    public static int r;
    public static int s;
    public static int t;
    public static int u;
    /** Landroid/content/Context; */
    public Object context;
    public boolean userOrder;
    public boolean buttonsAbove;
    public boolean enableDividers;
    public int customButtonOrder;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.D4.Buttons$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.D4.Buttons$a) o0).$init(o1);
        api.D4.Buttons$g.m = o0;
        i0 = api.i3.i.g;
        api.D4.Buttons$g.n = i0;
        i0 = api.i3.i.f;
        api.D4.Buttons$g.o = i0;
        i0 = api.i3.i.e;
        api.D4.Buttons$g.p = i0;
        i0 = api.i3.h.b;
        api.D4.Buttons$g.q = i0;
        i0 = api.i3.h.a;
        api.D4.Buttons$g.r = i0;
        i0 = api.i3.b.t0;
        api.D4.Buttons$g.s = i0;
        i0 = api.i3.b.s0;
        api.D4.Buttons$g.t = i0;
        i0 = api.i3.b.r0;
        api.D4.Buttons$g.u = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.java.util.ArrayList) self).$init();
        i0 = api.i3.b.P;
        o0 = api.y3.StyleExtensions.c(context, i0);
        i1 = api.i3.b.Q;
        context = api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.e(o0, context, i1);
        ((api.D4.Buttons$g) self).context = context;
        iA1 = 3;
        ((api.D4.Buttons$g) self).customButtonOrder = iA1;
        return;
    }

    /** a(Ly4/b;LD4/j;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.D4.Buttons$g.r(arg1, arg2);
        return;
    }

    /** b()I */
    public static int b() throws Throwable {
        int i0 = 0;
        i0 = api.D4.Buttons$g.r;
        return i0;
    }

    /** r(Ly4/b;LD4/j;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.y4.DialogInterface) arg1).dismiss();
        return;
    }

    /** c(Lt7/a;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.D4.Buttons$b.$allocate();
        ((api.D4.Buttons$b) o0).$init(arg1);
        ((api.D4.Buttons$g) self).o(o0);
        return;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.D4.Buttons$c ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.D4.Buttons$c.class);
                    iA1 = ((api.D4.Buttons$g) self).d(arg1);
                    return iA1;
            }
        }
    }

    /** d(LD4/c;)Z */
    public static int d(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$contains(arg1);
        return iA1;
    }

    /** e()Z */
    public static int getButtonsAbove(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.D4.Buttons$g) self).buttonsAbove;
        return i0;
    }

    /** g()Z */
    public static int getEnableDividers(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.D4.Buttons$g) self).enableDividers;
        return i0;
    }

    /** h()I */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.java.util.ArrayList) self).$parent$size();
        return i0;
    }

    /** indexOf(Ljava/lang/Object;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.D4.Buttons$c ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.D4.Buttons$c.class);
                    iA1 = ((api.D4.Buttons$g) self).k(arg1);
                    return iA1;
            }
        }
    }

    /** j()Z */
    public static int getUserOrder(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.D4.Buttons$g) self).userOrder;
        return i0;
    }

    /** k(LD4/c;)I */
    public static int k(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$indexOf(arg1);
        return iA1;
    }

    /** l(LD4/c;)I */
    public static int l(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$lastIndexOf(arg1);
        return iA1;
    }

    /** lastIndexOf(Ljava/lang/Object;)I */
    public static int lastIndexOf(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.D4.Buttons$c ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.D4.Buttons$c.class);
                    iA1 = ((api.D4.Buttons$g) self).l(arg1);
                    return iA1;
            }
        }
    }

    /** m(Lkotlin/jvm/functions/Function1;)Z */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.D4.Buttons$e.$allocate();
        o1 = ((api.D4.Buttons$g) self).context;
        i2 = api.D4.Buttons$g.p;
        i3 = api.D4.Buttons$g.u;
        i3 = api.y3.ColorExtensions.a(o1, i3);
        i4 = 2;
        ((api.D4.Buttons$e) o0).$init(o1, i2, i3, i4);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        arg1 = ((api.D4.Buttons$e) o0).b();
        iA1 = ((api.java.util.AbstractCollection) self).add(arg1);
        return iA1;
    }

    /** o(Lkotlin/jvm/functions/Function1;)Z */
    public static int o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.D4.Buttons$e.$allocate();
        o1 = ((api.D4.Buttons$g) self).context;
        i2 = api.D4.Buttons$g.o;
        i3 = api.D4.Buttons$g.t;
        i3 = api.y3.ColorExtensions.a(o1, i3);
        i4 = 1;
        ((api.D4.Buttons$e) o0).$init(o1, i2, i3, i4);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        arg1 = ((api.D4.Buttons$e) o0).b();
        iA1 = ((api.java.util.AbstractCollection) self).add(arg1);
        return iA1;
    }

    /** q(Lkotlin/jvm/functions/Function1;)Z */
    public static int q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.D4.Buttons$e.$allocate();
        o1 = ((api.D4.Buttons$g) self).context;
        i2 = api.D4.Buttons$g.n;
        i3 = api.D4.Buttons$g.s;
        i3 = api.y3.ColorExtensions.a(o1, i3);
        i4 = 0;
        o4 = null;
        ((api.D4.Buttons$e) o0).$init(o1, i2, i3, i4);
        o1 = api.D4.f.$allocate();
        ((api.D4.f) o1).$init();
        ((api.D4.Buttons$e) o0).e(o1);
        o1 = ((api.D4.Buttons$e) o0).d();
        i2 = api.D4.Buttons$g.q;
        ((api.i5.TextLambdaHolder) o1).h(i2);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        arg1 = ((api.D4.Buttons$e) o0).b();
        iA1 = ((api.java.util.AbstractCollection) self).add(arg1);
        return iA1;
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.D4.Buttons$c ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.D4.Buttons$c.class);
                    iA1 = ((api.D4.Buttons$g) self).t(arg1);
                    return iA1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.D4.Buttons$g) self).h();
        return i0;
    }

    /** t(LD4/c;)Z */
    public static int t(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$remove(arg1);
        return iA1;
    }

    /** u(Z)V */
    public static void setButtonsAbove(Object self, int arg1) throws Throwable {
        ((api.D4.Buttons$g) self).buttonsAbove = arg1;
        return;
    }

    /** w(Z)V */
    public static void setUserOrder(Object self, int arg1) throws Throwable {
        ((api.D4.Buttons$g) self).userOrder = arg1;
        return;
    }
}
