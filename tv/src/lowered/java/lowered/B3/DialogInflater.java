package lowered.B3;

/** DialogInflater.kt (B3.n) */
public abstract class DialogInflater {
    /** LB3/n$a; */
    public static Object h;
    /** LF2/a; */
    public static Object i;
    /** Lz3/e; */
    public Object type;
    /** Landroid/content/Context; */
    public Object context;
    public boolean hideNotificationPanel;
    /** Ljava/util/ArrayList; */
    public Object containers;
    public boolean rounded;
    public boolean cancelableOnTouchOutside;
    public volatile boolean g;

    /** f()I */
    public abstract int getLayoutId();

    /** o(Landroid/view/ViewGroup;Lz3/b;LB6/a;LB6/a;)V */
    public abstract void o(Object rootView, Object dialogInterface, Object dismissWithAnimation, Object dismissImmediately);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.B3.DialogInflater$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.B3.DialogInflater$a) o0).$init(o1);
        api.B3.DialogInflater.h = o0;
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.B3.DialogInflater.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.B3.DialogInflater.i = o0;
        return;
    }

    /** <init>(Lz3/e;Landroid/content/Context;)V */
    public static void initialize(Object self, Object type, Object context) throws Throwable {
        Object o0 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.f(type, o0);
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.java.lang.Object) self).$init();
        ((api.B3.DialogInflater) self).type = type;
        ((api.B3.DialogInflater) self).context = context;
        type = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) type).$init();
        ((api.B3.DialogInflater) self).containers = type;
        return;
    }

    /** a()LF2/a; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.B3.DialogInflater.i;
        return o0;
    }

    /** e()LF2/a; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.B3.DialogInflater.h;
        o0 = ((api.B3.DialogInflater$a) o0).a();
        return o0;
    }

    /** b()Z */
    public static int getCancelableOnTouchOutside(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B3.DialogInflater) self).cancelableOnTouchOutside;
        return i0;
    }

    /** c()Ljava/util/ArrayList; */
    public static Object getContainers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.B3.DialogInflater) self).containers;
        return o0;
    }

    /** d()Z */
    public static int getHideNotificationPanel(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B3.DialogInflater) self).hideNotificationPanel;
        return i0;
    }

    /** g()Lz3/c$a; */
    public static Object getOnActivityResultListener(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** h()Lz3/c$b; */
    public static Object getOnDismissListener(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** i()Lz3/c$c; */
    public static Object getOnPauseListener(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** j()Lz3/c$d; */
    public static Object getOnPermissionRequestResultListener(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** k()Lz3/c$e; */
    public static Object getOnShowListener(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** l()Z */
    public static int getRounded(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B3.DialogInflater) self).rounded;
        return i0;
    }

    /** m(LB3/q;Landroid/view/ViewGroup;ILz3/b;)V */
    public static void m(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object oA3 = null;
        int iA1 = 0;
        oA3 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, oA3);
        oA3 = "rootView";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, oA3);
        arg2 = "dialogInterface";
        api.kotlin.jvm.internal.Intrinsics.f(arg4, arg2);
        ((api.B3.ViewInfos$q) arg1).getStyleId();
        ((api.B3.ViewInfos$q) arg1).getViewPackager();
        iA1 = 0;
        arg1 = null;
        throw (Throwable) arg1;
    }

    /** n(LB3/v;Landroid/view/ViewGroup;I)V */
    public static void n(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o7 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "rootView";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i3 = ((api.B3.ViewInfos$v) arg1).getStyleId();
                    o0 = ((api.B3.ViewInfos$v) arg1).getTextLambda();
                    o4 = ((api.e4.TextLambdaHolder) o0).f();
                    i6 = 16;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = arg2;
                    i2 = arg3;
                    arg2 = api.z3.DialogViewExtensions$h.e(o1, i2, i3, o4, i5, i6, o7);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.B3.ViewInfos$x) arg1).a();
                    api.z3.DialogViewExtensions$h.g(arg2, arg3);
                    iA1 = ((api.B3.ViewInfos$v) arg1).getStyleId();
                    api.T3.ApplyConfigExtensions.c(arg2, iA1);
                case 2:
                    return;
            }
        }
    }

    /** p()Z */
    public static int isConfigured(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.B3.DialogInflater) self).isConfigured;
        return i0;
    }
}
