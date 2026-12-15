package lowered.E4;

/** ActButtons.kt (E4.b) */
public final class b {
    /** LE4/b$a; */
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
        o0 = api.E4.ActButtons$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E4.ActButtons$a) o0).$init(o1);
        api.E4.b.m = o0;
        i0 = api.i3.i.g;
        api.E4.b.n = i0;
        i0 = api.i3.i.f;
        api.E4.b.o = i0;
        i0 = api.i3.i.e;
        api.E4.b.p = i0;
        i0 = api.i3.h.b;
        api.E4.b.q = i0;
        i0 = api.i3.h.a;
        api.E4.b.r = i0;
        i0 = api.i3.b.t0;
        api.E4.b.s = i0;
        i0 = api.i3.b.s0;
        api.E4.b.t = i0;
        i0 = api.i3.b.r0;
        api.E4.b.u = i0;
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
        ((api.E4.b) self).context = context;
        iA1 = 3;
        ((api.E4.b) self).customButtonOrder = iA1;
        return;
    }

    /** a(Ly4/p;LD4/j;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.E4.b.r(arg1, arg2);
        return;
    }

    /** b()I */
    public static int b() throws Throwable {
        int i0 = 0;
        i0 = api.E4.b.r;
        return i0;
    }

    /** r(Ly4/p;LD4/j;)V */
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
        o0 = api.E4.ActButtons$b.$allocate();
        ((api.E4.ActButtons$b) o0).$init(arg1);
        ((api.E4.b) self).o(o0);
        return;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.E4.ActButtons$g ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.E4.ActButtons$g.class);
                    iA1 = ((api.E4.b) self).d(arg1);
                    return iA1;
            }
        }
    }

    /** d(LE4/g;)Z */
    public static int d(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$contains(arg1);
        return iA1;
    }

    /** e()Z */
    public static int getButtonsAbove(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.E4.b) self).buttonsAbove;
        return i0;
    }

    /** g()Z */
    public static int getEnableDividers(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.E4.b) self).enableDividers;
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
                    i0 = (arg1 instanceof api.E4.ActButtons$g ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.E4.ActButtons$g.class);
                    iA1 = ((api.E4.b) self).k(arg1);
                    return iA1;
            }
        }
    }

    /** j()Z */
    public static int getUserOrder(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.E4.b) self).userOrder;
        return i0;
    }

    /** k(LE4/g;)I */
    public static int k(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$indexOf(arg1);
        return iA1;
    }

    /** l(LE4/g;)I */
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
                    i0 = (arg1 instanceof api.E4.ActButtons$g ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = -1;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.E4.ActButtons$g.class);
                    iA1 = ((api.E4.b) self).l(arg1);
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
        o0 = api.E4.ActButtons$i.$allocate();
        o1 = ((api.E4.b) self).context;
        i2 = api.E4.b.p;
        i3 = api.E4.b.u;
        i3 = api.y3.ColorExtensions.a(o1, i3);
        i4 = 2;
        ((api.E4.ActButtons$i) o0).$init(o1, i2, i3, i4);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        arg1 = ((api.E4.ActButtons$i) o0).b();
        iA1 = ((api.java.util.AbstractCollection) self).add(arg1);
        return iA1;
    }

    /** o(Lkotlin/jvm/functions/Function1;)Z */
    public static int o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.E4.ActButtons$i.$allocate();
        o1 = ((api.E4.b) self).context;
        i2 = api.E4.b.o;
        i3 = api.E4.b.t;
        i3 = api.y3.ColorExtensions.a(o1, i3);
        i4 = 1;
        ((api.E4.ActButtons$i) o0).$init(o1, i2, i3, i4);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        arg1 = ((api.E4.ActButtons$i) o0).b();
        iA1 = ((api.java.util.AbstractCollection) self).add(arg1);
        return iA1;
    }

    /** q(Lkotlin/jvm/functions/Function1;)Z */
    public static int q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.E4.ActButtons$i.$allocate();
        o1 = ((api.E4.b) self).context;
        i2 = api.E4.b.n;
        i3 = api.E4.b.s;
        i3 = api.y3.ColorExtensions.a(o1, i3);
        i4 = 0;
        o4 = null;
        ((api.E4.ActButtons$i) o0).$init(o1, i2, i3, i4);
        o1 = api.E4.a.$allocate();
        ((api.E4.a) o1).$init();
        ((api.E4.ActButtons$i) o0).d(o1);
        o1 = ((api.E4.ActButtons$i) o0).c();
        i2 = api.E4.b.q;
        ((api.i5.TextLambdaHolder) o1).h(i2);
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        arg1 = ((api.E4.ActButtons$i) o0).b();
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
                    i0 = (arg1 instanceof api.E4.ActButtons$g ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.E4.ActButtons$g.class);
                    iA1 = ((api.E4.b) self).t(arg1);
                    return iA1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.E4.b) self).h();
        return i0;
    }

    /** t(LE4/g;)Z */
    public static int t(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.ArrayList) self).$parent$remove(arg1);
        return iA1;
    }

    /** u(Z)V */
    public static void setButtonsAbove(Object self, int arg1) throws Throwable {
        ((api.E4.b) self).buttonsAbove = arg1;
        return;
    }

    /** w(Z)V */
    public static void setUserOrder(Object self, int arg1) throws Throwable {
        ((api.E4.b) self).userOrder = arg1;
        return;
    }
}
