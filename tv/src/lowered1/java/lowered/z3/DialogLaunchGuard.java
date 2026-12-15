package lowered.z3;

/** DialogLaunchGuard.kt (z3.d) */
public final class DialogLaunchGuard {
    /** Lz3/d$a; */
    public static Object c;
    /** LF2/n; */
    public static Object d;
    /** Lp2/K; */
    public Object serial;
    /** Ljava/util/Set; */
    public Object active;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.z3.DialogLaunchGuard$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.z3.DialogLaunchGuard$a) o0).$init(o1);
        api.z3.DialogLaunchGuard.c = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.z3.DialogLaunchGuard.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.z3.DialogLaunchGuard.d = o0;
        return;
    }

    /** <init>(Lp2/K;)V */
    public static void initialize(Object self, Object serial) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.z3.DialogLaunchGuard) self).serial = serial;
        serial = api.java.util.LinkedHashSet.$allocate();
        ((api.java.util.LinkedHashSet) serial).$init();
        ((api.z3.DialogLaunchGuard) self).active = serial;
        return;
    }

    /** <init>(Lp2/M;)V */
    public static void initialize$2(Object self, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = "dialog-guard";
        threading = ((api.p2.Threading) threading).b(o0);
        ((api.z3.DialogLaunchGuard) self).$init(threading);
        return;
    }

    /** a(Lz3/d;)Ljava/util/Set; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.z3.DialogLaunchGuard) arg1).active;
        return arg1;
    }

    /** b(Ljava/lang/Integer;)V */
    public static void b(Object self, Object viewHash) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (viewHash != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.z3.DialogLaunchGuard) self).serial;
                    o1 = api.z3.DialogLaunchGuard$b.$allocate();
                    ((api.z3.DialogLaunchGuard$b) o1).$init(self, viewHash);
                    ((api.p2.WorkExecutor$O) o0).a(o1);
                    return;
            }
        }
    }

    /** c(Ljava/lang/Integer;)Z */
    public static int c(Object self, Object viewHash) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (viewHash != null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    o0 = ((api.z3.DialogLaunchGuard) self).serial;
                    o1 = api.z3.DialogLaunchGuard$c.$allocate();
                    ((api.z3.DialogLaunchGuard$c) o1).$init(self, viewHash);
                    o0 = api.p2.ReportedFailures$E.a(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o1 = api.z3.DialogLaunchGuard.d;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Dialog launch already active for view ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(viewHash);
                    viewHash = ", skipping duplicate";
                    ((api.java.lang.StringBuilder) o2).append(viewHash);
                    viewHash = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).warn(viewHash);
                case 4:
                    return i0;
            }
        }
    }
}
