package lowered.I4;

/** SceneDialogViewModel.kt (I4.k) */
public final class SceneDialogViewModel$k {
    /** Lm3/e; */
    public Object bus;
    /** Lx5/u; */
    public Object threader;
    /** Lm3/P; */
    public Object setUpExecutor;
    /** Lkotlin/jvm/functions/Function1; */
    public Object runPayload;
    /** Lt7/a; */
    public Object dismiss;
    /** LA4/A; */
    public Object sceneInflater;
    /** LE4/j; */
    public Object startPayload;
    /** Ljava/util/List; */
    public Object inflaters;
    /** Ly4/m; */
    public Object navigationBackStack;
    /** Ly4/l; */
    public Object navigationBackPolicy;

    /** <init>(Lm3/e;Lx5/u;Lm3/N;)V */
    public static void initialize(Object self, Object bus, Object threader, Object threading) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.g(bus, o0);
        o0 = "threader";
        api.kotlin.jvm.internal.Intrinsics.g(threader, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = ((api.m3.Threading) threading).getBackground();
        o1 = api.I4.SceneDialogViewModel$a$k$a.$allocate();
        ((api.I4.SceneDialogViewModel$a$k$a) o1).$init(threading);
        ((api.I4.SceneDialogViewModel$k) self).$init(bus, threader, o0, o1);
        return;
    }

    /** <init>(Lm3/e;Lx5/u;Lm3/P;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object bus, Object threader, Object setUpExecutor, Object runPayload) throws Throwable {
        ((api.I4.AbstractDialogViewModel) self).$init();
        ((api.I4.SceneDialogViewModel$k) self).bus = bus;
        ((api.I4.SceneDialogViewModel$k) self).threader = threader;
        ((api.I4.SceneDialogViewModel$k) self).setUpExecutor = setUpExecutor;
        ((api.I4.SceneDialogViewModel$k) self).runPayload = runPayload;
        bus = api.A4.SceneInflater.$allocate();
        ((api.A4.SceneInflater) bus).$init();
        ((api.I4.SceneDialogViewModel$k) self).sceneInflater = bus;
        return;
    }

    /** B(Landroid/view/ViewGroup;LI4/k;Ly4/p;I)V */
    public static void B(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i8 = 0;
        long l1 = 0L;
        o0 = "$rootView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "$dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = api.h5.Animation.a;
        l1 = 200L;
        o0 = ((api.h5.Animation) o0).s(arg1, l1);
        o1 = api.I4.Animator$d.$allocate();
        o3 = o1;
        o4 = arg2;
        o5 = o0;
        o6 = arg1;
        o7 = arg3;
        i8 = arg4;
        ((api.I4.Animator$d) o3).$init(o4, o5, o6, o7, i8);
        ((api.android.animation.Animator) o0).addListener(o1);
        ((api.android.animation.Animator) o0).start();
        return;
    }

    /** l(Landroid/view/ViewGroup;LI4/k;Ly4/p;I)V */
    public static void l(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        api.I4.SceneDialogViewModel$k.B(arg1, arg2, arg3, arg4);
        return;
    }

    /** m(LI4/k;LD4/a;Landroid/content/Context;)LB4/a; */
    public static Object m(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.I4.SceneDialogViewModel$k) arg1).y(arg2, arg3);
        return arg1;
    }

    /** n(LI4/k;)Lm3/e; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.I4.SceneDialogViewModel$k) arg1).bus;
        return arg1;
    }

    /** o(LI4/k;)Lt7/a; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.I4.SceneDialogViewModel$k) arg1).dismiss;
        return arg1;
    }

    /** p(LI4/k;)Ljava/util/List; */
    public static Object p(Object arg1) throws Throwable {
        arg1 = ((api.I4.SceneDialogViewModel$k) arg1).inflaters;
        return arg1;
    }

    /** q(LI4/k;)LA4/A; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.I4.SceneDialogViewModel$k) arg1).sceneInflater;
        return arg1;
    }

    /** r(LI4/k;)Lx5/u; */
    public static Object r(Object arg1) throws Throwable {
        arg1 = ((api.I4.SceneDialogViewModel$k) arg1).threader;
        return arg1;
    }

    /** s(LI4/k;LB4/a;Landroid/view/ViewGroup;Ly4/p;)V */
    public static void s(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.I4.SceneDialogViewModel$k) arg1).D(arg2, arg3, arg4);
        return;
    }

    /** t(LI4/k;Ljava/util/List;)V */
    public static void t(Object arg1, Object arg2) throws Throwable {
        ((api.I4.SceneDialogViewModel$k) arg1).inflaters = arg2;
        return;
    }

    /** u(LI4/k;Ly4/l;)V */
    public static void u(Object arg1, Object arg2) throws Throwable {
        ((api.I4.SceneDialogViewModel$k) arg1).navigationBackPolicy = arg2;
        return;
    }

    /** v(LI4/k;Ly4/m;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        ((api.I4.SceneDialogViewModel$k) arg1).navigationBackStack = arg2;
        return;
    }

    /** w(LI4/k;LE4/j;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        ((api.I4.SceneDialogViewModel$k) arg1).startPayload = arg2;
        return;
    }

    /** A(Landroid/view/ViewGroup;Ly4/p;I)V */
    public static void A(Object self, Object rootView, Object dialog, int id) throws Throwable {
        Object o0 = null;
        o0 = "rootView";
        api.kotlin.jvm.internal.Intrinsics.g(rootView, o0);
        o0 = "dialog";
        api.kotlin.jvm.internal.Intrinsics.g(dialog, o0);
        o0 = api.I4.j.$allocate();
        ((api.I4.j) o0).$init(rootView, self, dialog, id);
        ((api.android.view.View) rootView).post(o0);
        return;
    }

    /** C(Landroid/view/ViewGroup;Ly4/p;Lt7/a;)V */
    public static void C(Object self, Object rootView, Object dialog, Object dismissImmediately) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rootView";
                    api.kotlin.jvm.internal.Intrinsics.g(rootView, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(dialog, o0);
                    o0 = "dismissImmediately";
                    api.kotlin.jvm.internal.Intrinsics.g(dismissImmediately, o0);
                    o0 = ((api.I4.SceneDialogViewModel$k) self).sceneInflater;
                    ((api.A4.SceneInflater) o0).h(rootView, dismissImmediately);
                    dismissImmediately = ((api.I4.SceneDialogViewModel$k) self).startPayload;
                    i0 = 0;
                    o0 = null;
                    ((api.I4.SceneDialogViewModel$k) self).startPayload = o0;
                    if (dismissImmediately == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.android.view.View) rootView).getContext();
                    o0 = api.android.view.LayoutInflater.from(o0);
                    i1 = api.i3.g.G;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.android.view.LayoutInflater) o0).inflate(i1, rootView, i2);
                    i1 = ((api.E4.SceneStartPayload) dismissImmediately).b();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = api.i3.f.O;
                    o1 = ((api.android.view.View) o0).findViewById(i1);
                    i2 = 4;
                    ((api.android.view.View) o1).setVisibility(i2);
                case 3:
                    ((api.android.view.ViewGroup) rootView).addView(o0);
                    o0 = ((api.I4.SceneDialogViewModel$k) self).runPayload;
                    o1 = api.I4.SceneDialogViewModel$e.$allocate();
                    ((api.I4.SceneDialogViewModel$e) o1).$init(dismissImmediately, rootView, self, dialog);
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
                    block = 19; continue;
                case 4:
                    dismissImmediately = ((api.I4.SceneDialogViewModel$k) self).navigationBackStack;
                    if (dismissImmediately != null) { block = 6; continue; }
                case 5:
                    dismissImmediately = "navigationBackStack";
                    api.kotlin.jvm.internal.Intrinsics.x(dismissImmediately);
                    dismissImmediately = o0;
                case 6:
                    ((api.y4.NavigationBackStack$m) dismissImmediately).b();
                    dismissImmediately = ((api.I4.SceneDialogViewModel$k) self).inflaters;
                    if (dismissImmediately != null) { block = 8; continue; }
                case 7:
                    dismissImmediately = "inflaters";
                    api.kotlin.jvm.internal.Intrinsics.x(dismissImmediately);
                    dismissImmediately = o0;
                case 8:
                    dismissImmediately = ((api.java.lang.Iterable) dismissImmediately).iterator();
                    i1 = ((api.java.util.Iterator) dismissImmediately).hasNext();
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    block = 16; continue;
                case 10:
                    o0 = ((api.java.util.Iterator) dismissImmediately).next();
                    i1 = ((api.java.util.Iterator) dismissImmediately).hasNext();
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    block = 16; continue;
                case 12:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.B4.ActInflater.class);
                    i1 = ((api.B4.ActInflater) o1).b();
                case 13:
                    o2 = ((api.java.util.Iterator) dismissImmediately).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.B4.ActInflater.class);
                    i3 = ((api.B4.ActInflater) o3).b();
                    if (i1 <= i3) { block = 15; continue; }
                case 14:
                    o0 = o2;
                    i1 = i3;
                case 15:
                    i2 = ((api.java.util.Iterator) dismissImmediately).hasNext();
                    if (i2 != 0) { block = 13; continue; }
                case 16:
                    o0 = bridge.Runtime.cast(o0, api.B4.ActInflater.class);
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    ((api.I4.SceneDialogViewModel$k) self).D(o0, rootView, dialog);
                    block = 19; continue;
                case 18:
                    ((api.y4.DialogInterface) dialog).dismiss();
                case 19:
                    return;
            }
        }
    }

    /** D(LB4/a;Landroid/view/ViewGroup;Ly4/p;)V */
    public static void D(Object self, Object inflater, Object rootView, Object dialog) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I4.SceneDialogViewModel$k) self).navigationBackStack;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "navigationBackStack";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    i1 = ((api.B4.ActInflater) inflater).b();
                    ((api.y4.NavigationBackStack$m) o0).c(i1);
                    o0 = ((api.I4.SceneDialogViewModel$k) self).sceneInflater;
                    i0 = ((api.A4.SceneInflater) o0).b(rootView);
                    ((api.B4.ActInflater) inflater).e(rootView, dialog, i0);
                    inflater = ((api.I4.SceneDialogViewModel$k) self).sceneInflater;
                    ((api.A4.SceneInflater) inflater).l(rootView);
                    return;
            }
        }
    }

    /** E(JLD4/b;Landroid/content/Context;)V */
    public static void E(Object self, long confirmationCode, Object acts, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o18 = null;
        int i12 = 0, i13 = 0, i14 = 0, i17 = 0, i18 = 0;
        long l4 = 0L, l8 = 0L;
        o6 = self;
        o0 = "acts";
        o1 = acts;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "context";
        o3 = context;
        api.kotlin.jvm.internal.Intrinsics.g(o3, o0);
        o7 = ((api.I4.SceneDialogViewModel$k) o6).bus;
        o0 = api.I4.SceneDialogViewModel$h.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        o10 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
        o0 = ((api.I4.AbstractDialogViewModel) self).a();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o4 = "Start the \'";
        ((api.java.lang.StringBuilder) o2).append(o4);
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = "\' scene dialog set up";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o11 = ((api.java.lang.StringBuilder) o2).$toString();
        o15 = ((api.I4.SceneDialogViewModel$k) o6).setUpExecutor;
        o16 = api.I4.SceneDialogViewModel$f.$allocate();
        o0 = o16;
        o2 = self;
        l4 = confirmationCode;
        ((api.I4.SceneDialogViewModel$f) o0).$init(o1, o2, o3, l4);
        i17 = 112;
        i18 = 0;
        o18 = null;
        l8 = 100L;
        i12 = 0;
        o12 = null;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        o0 = o15;
        o15 = o16;
        o16 = o0;
        api.m3.ChannelExtensions.d(o7, l8, o10, o11, i12, i13, o14, o15, o16, i17, o18);
        return;
    }

    /** F(Lt7/a;)V */
    public static void F(Object self, Object dismiss) throws Throwable {
        Object o0 = null;
        o0 = "dismiss";
        api.kotlin.jvm.internal.Intrinsics.g(dismiss, o0);
        ((api.I4.SceneDialogViewModel$k) self).dismiss = dismiss;
        o0 = ((api.I4.SceneDialogViewModel$k) self).sceneInflater;
        ((api.A4.SceneInflater) o0).k(dismiss);
        return;
    }

    /** c()Z */
    public static int getHideNotificationPanel(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I4.SceneDialogViewModel$k) self).sceneInflater;
        i0 = ((api.A4.SceneInflater) o0).a();
        return i0;
    }

    /** d()Ly4/d$a; */
    public static Object getOnActivityResultListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I4.SceneDialogViewModel$k) self).sceneInflater;
        o0 = ((api.A4.SceneInflater) o0).c();
        return o0;
    }

    /** e()Ly4/d$d; */
    public static Object getOnPauseListener(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I4.SceneDialogViewModel$k) self).sceneInflater;
        ((api.A4.SceneInflater) o0).e();
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** f()Ly4/d$e; */
    public static Object getOnPermissionRequestResultListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I4.SceneDialogViewModel$k) self).sceneInflater;
        o0 = ((api.A4.SceneInflater) o0).f();
        return o0;
    }

    /** g()Ly4/d$f; */
    public static Object getOnShowListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I4.SceneDialogViewModel$k) self).sceneInflater;
        o0 = ((api.A4.SceneInflater) o0).g();
        return o0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I4.SceneDialogViewModel$k) self).sceneInflater;
        i0 = ((api.A4.SceneInflater) o0).i();
        return i0;
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I4.SceneDialogViewModel$k) self).inflaters;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.I4.SceneDialogViewModel$k) self).navigationBackStack;
                    if (o0 == null) { block = 3; continue; }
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

    /** x(Landroid/view/ViewGroup;Ly4/p;)V */
    public static void x(Object self, Object rootView, Object dialog) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rootView";
                    api.kotlin.jvm.internal.Intrinsics.g(rootView, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(dialog, o0);
                    o0 = ((api.I4.SceneDialogViewModel$k) self).navigationBackPolicy;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "navigationBackPolicy";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    o2 = api.I4.SceneDialogViewModel$b.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o2)[i0];
                    i2 = 2;
                    if (i0 == i2) { block = 10; continue; }
                case 3:
                    i2 = 3;
                    if (i0 == i2) { block = 5; continue; }
                case 4:
                    block = 12; continue;
                case 5:
                    o0 = ((api.I4.SceneDialogViewModel$k) self).navigationBackStack;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = "navigationBackStack";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    block = 8; continue;
                case 7:
                    o1 = o0;
                case 8:
                    o0 = ((api.y4.NavigationBackStack$m) o1).a();
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    ((api.I4.SceneDialogViewModel$k) self).A(rootView, dialog, i0);
                    block = 12; continue;
                case 10:
                    rootView = ((api.I4.SceneDialogViewModel$k) self).dismiss;
                    if (rootView == null) { block = 12; continue; }
                case 11:
                    ((api.t7.Functions$a) rootView).invoke();
                case 12:
                    return;
            }
        }
    }

    /** y(LD4/a;Landroid/content/Context;)LB4/a; */
    public static Object y(Object self, Object meta, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D4.Acts$a) meta).b();
                    o1 = api.I4.SceneDialogViewModel$b.b;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    iA2 = 2;
                    if (i0 != iA2) { block = 3; continue; }
                case 2:
                    context = api.B4.CustomActInflater.$allocate();
                    iA1 = ((api.D4.Acts$a) meta).a();
                    ((api.B4.CustomActInflater) context).$init(iA1);
                    block = 5; continue;
                case 3:
                    meta = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) meta).$init();
                    throw (Throwable) meta;
                case 4:
                    o0 = api.B4.DefaultActInflater.$allocate();
                    iA1 = ((api.D4.Acts$a) meta).a();
                    ((api.B4.DefaultActInflater) o0).$init(iA1, context);
                    context = o0;
                case 5:
                    return context;
            }
        }
    }

    /** z()Ly4/d$c; */
    public static Object getOnDismissListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I4.SceneDialogViewModel$k) self).sceneInflater;
        o0 = ((api.A4.SceneInflater) o0).d();
        return o0;
    }
}
