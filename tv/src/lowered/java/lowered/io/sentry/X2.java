package lowered.io.sentry;

/** io.sentry.X2 */
public final class X2 {
    /** Ljava/lang/Boolean; */
    public Object a;
    /** Ljava/lang/Double; */
    public Object b;
    /** Ljava/lang/Boolean; */
    public Object c;
    /** Ljava/lang/Double; */
    public Object d;

    /** <init>(Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.X2) self).$init(arg1, o0);
        return;
    }

    /** <init>(Ljava/lang/Boolean;Ljava/lang/Double;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.Boolean.FALSE;
        i1 = 0;
        o1 = null;
        ((api.io.sentry.X2) self).$init(arg1, arg2, o0, o1);
        return;
    }

    /** <init>(Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Double;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.io.sentry.X2) self).a = arg1;
                    ((api.io.sentry.X2) self).b = arg2;
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) arg3).booleanValue();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    ((api.io.sentry.X2) self).c = arg1;
                    ((api.io.sentry.X2) self).d = arg4;
                    return;
            }
        }
    }

    /** a()Ljava/lang/Double; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.X2) self).d;
        return o0;
    }

    /** b()Ljava/lang/Boolean; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.X2) self).c;
        return o0;
    }

    /** c()Ljava/lang/Double; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.X2) self).b;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.X2) self).a;
        return o0;
    }
}
