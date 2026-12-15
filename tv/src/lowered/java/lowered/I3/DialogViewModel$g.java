package lowered.I3;

/** DialogViewModel.kt (I3.g) */
public final class DialogViewModel$g {
    /** Lp2/e; */
    public Object bus;
    /** Lp2/O; */
    public Object setUpExecutor;
    /** LB3/n; */
    public Object inflater;
    /** LB6/a; */
    public Object processDismiss;

    /** <init>(Lp2/e;Lp2/M;)V */
    public static void initialize(Object self, Object bus, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "bus";
        api.kotlin.jvm.internal.Intrinsics.f(bus, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        threading = ((api.p2.Threading) threading).getBackground();
        ((api.I3.DialogViewModel$g) self).$init(bus, threading);
        return;
    }

    /** <init>(Lp2/e;Lp2/O;)V */
    public static void initialize$2(Object self, Object bus, Object setUpExecutor) throws Throwable {
        ((api.I3.AbstractDialogViewModel) self).$init();
        ((api.I3.DialogViewModel$g) self).bus = bus;
        ((api.I3.DialogViewModel$g) self).setUpExecutor = setUpExecutor;
        return;
    }

    /** l(LI3/g;)Lp2/e; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.I3.DialogViewModel$g) arg1).bus;
        return arg1;
    }

    /** c()Z */
    public static int getHideNotificationPanel(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I3.DialogViewModel$g) self).getInflater();
        i0 = ((api.B3.DialogInflater) o0).getHideNotificationPanel();
        return i0;
    }

    /** d()Lz3/c$a; */
    public static Object getOnActivityResultListener(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I3.DialogViewModel$g) self).getInflater();
        ((api.B3.DialogInflater) o0).getOnActivityResultListener();
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** e()Lz3/c$c; */
    public static Object getOnPauseListener(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I3.DialogViewModel$g) self).getInflater();
        ((api.B3.DialogInflater) o0).getOnPauseListener();
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** f()Lz3/c$d; */
    public static Object getOnPermissionRequestResultListener(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I3.DialogViewModel$g) self).getInflater();
        ((api.B3.DialogInflater) o0).getOnPermissionRequestResultListener();
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** g()Lz3/c$e; */
    public static Object getOnShowListener(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I3.DialogViewModel$g) self).getInflater();
        ((api.B3.DialogInflater) o0).getOnShowListener();
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I3.DialogViewModel$g) self).inflater;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.I3.DialogViewModel$g) self).getInflater();
                    i0 = ((api.B3.DialogInflater) o0).isConfigured2();
                    if (i0 == 0) { block = 3; continue; }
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

    /** i()Z */
    public static int i(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I3.DialogViewModel$g) self).inflater;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** m(JLz3/e;Landroid/content/Context;)LI3/f; */
    public static Object m(Object self, long confirmationCode, Object dialogType, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I3.DialogViewModel$a$g$a.a;
                    iA3 = ((api.java.lang.Enum) dialogType).ordinal();
                    iA3 = ((int[]) o0)[iA3];
                    i0 = 1;
                    if (iA3 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA3 != i0) { block = 3; continue; }
                case 2:
                    dialogType = api.B3.SingleChoiceDialogInflater.$allocate();
                    ((api.B3.SingleChoiceDialogInflater) dialogType).$init(context);
                    ((api.I3.DialogViewModel$g) self).setInflater(dialogType);
                    dialogType = api.I3.DialogViewModel$f.$allocate();
                    context = api.I3.DialogViewModel$m.class;
                    context = api.kotlin.jvm.internal.Reflection.b(context);
                    o0 = api.I3.DialogViewModel$n.$allocate();
                    o1 = ((api.I3.DialogViewModel$g) self).getInflater();
                    o2 = "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.dsl.dialog.inflater.SingleChoiceDialogInflater";
                    api.kotlin.jvm.internal.Intrinsics.d(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.B3.SingleChoiceDialogInflater.class);
                    o2 = ((api.I3.DialogViewModel$g) self).processDismiss;
                    ((api.I3.DialogViewModel$n) o0).$init(confirmationCode, o1, o2);
                    oA1 = api.I3.DialogViewModel$n.class;
                    oA1 = api.kotlin.jvm.internal.Reflection.b(oA1);
                    ((api.I3.DialogViewModel$f) dialogType).$init(context, o0, oA1);
                    block = 5; continue;
                case 3:
                    oA1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) oA1).$init();
                    throw (Throwable) oA1;
                case 4:
                    dialogType = api.B3.DefaultDialogInflater.$allocate();
                    ((api.B3.DefaultDialogInflater) dialogType).$init(context);
                    ((api.I3.DialogViewModel$g) self).setInflater(dialogType);
                    dialogType = api.I3.DialogViewModel$f.$allocate();
                    context = api.I3.b.class;
                    context = api.kotlin.jvm.internal.Reflection.b(context);
                    o0 = api.I3.DialogViewModel$c.$allocate();
                    o1 = ((api.I3.DialogViewModel$g) self).getInflater();
                    o2 = "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.dsl.dialog.inflater.DefaultDialogInflater";
                    api.kotlin.jvm.internal.Intrinsics.d(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.B3.DefaultDialogInflater.class);
                    o2 = ((api.I3.DialogViewModel$g) self).processDismiss;
                    ((api.I3.DialogViewModel$c) o0).$init(confirmationCode, o1, o2);
                    oA1 = api.I3.DialogViewModel$c.class;
                    oA1 = api.kotlin.jvm.internal.Reflection.b(oA1);
                    ((api.I3.DialogViewModel$f) dialogType).$init(context, o0, oA1);
                case 5:
                    return dialogType;
            }
        }
    }

    /** n()LB3/n; */
    public static Object getInflater(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I3.DialogViewModel$g) self).inflater;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = "inflater";
                    api.kotlin.jvm.internal.Intrinsics.w(o0);
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** o()Lz3/c$b; */
    public static Object getOnDismissListener(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.I3.DialogViewModel$g) self).getInflater();
        ((api.B3.DialogInflater) o0).getOnDismissListener();
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** p(LB3/n;)V */
    public static void setInflater(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.I3.DialogViewModel$g) self).inflater = arg1;
        return;
    }

    /** q(JLz3/e;Landroid/content/Context;)V */
    public static void q(Object self, long confirmationCode, Object dialogType, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null;
        int i7 = 0, i8 = 0, i9 = 0, i12 = 0, i13 = 0;
        long l3 = 0L;
        o0 = self;
        o1 = "dialogType";
        o2 = dialogType;
        api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
        o1 = "context";
        o3 = context;
        api.kotlin.jvm.internal.Intrinsics.f(o3, o1);
        o1 = ((api.I3.DialogViewModel$g) self).m(confirmationCode, dialogType, context);
        o2 = ((api.I3.DialogViewModel$g) o0).bus;
        o3 = ((api.I3.DialogViewModel$f) o1).a();
        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
        o3 = ((api.I3.AbstractDialogViewModel) self).a();
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o6 = "Start the \'";
        ((api.java.lang.StringBuilder) o4).append(o6);
        ((api.java.lang.StringBuilder) o4).append(o3);
        o3 = "\' dialog set up";
        ((api.java.lang.StringBuilder) o4).append(o3);
        o6 = ((api.java.lang.StringBuilder) o4).$toString();
        o11 = ((api.I3.DialogViewModel$g) o0).setUpExecutor;
        o10 = api.I3.DialogViewModel$b.$allocate();
        ((api.I3.DialogViewModel$b) o10).$init(self, o1);
        i12 = 112;
        i13 = 0;
        o13 = null;
        l3 = 100L;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        i9 = 0;
        o9 = null;
        api.p2.ChannelExtensions.d(o2, l3, o5, o6, i7, i8, o9, o10, o11, i12, o13);
        return;
    }

    /** r(LB6/a;)V */
    public static void r(Object self, Object processDismiss) throws Throwable {
        Object o0 = null;
        o0 = "processDismiss";
        api.kotlin.jvm.internal.Intrinsics.f(processDismiss, o0);
        ((api.I3.DialogViewModel$g) self).processDismiss = processDismiss;
        return;
    }
}
