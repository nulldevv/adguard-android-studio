package lowered.io.sentry;

/** io.sentry.Y2 */
public final class Y2 {
    /** Lio/sentry/protocol/A; */
    public static Object x;
    public String r;
    /** Lio/sentry/protocol/A; */
    public Object s;
    /** Lio/sentry/X2; */
    public Object t;
    /** Lio/sentry/d; */
    public Object u;
    /** Lio/sentry/e0; */
    public Object v;
    public boolean w;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.protocol.A.CUSTOM;
        api.io.sentry.Y2.x = o0;
        return;
    }

    /** <init>(Lio/sentry/protocol/r;Lio/sentry/N2;Lio/sentry/N2;Lio/sentry/X2;Lio/sentry/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i5 = 0, iA1 = 0;
        o3 = "default";
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o4 = arg3;
        ((api.io.sentry.L2) o0).$init(o1, o2, o3, o4, o5);
        arg1 = api.io.sentry.e0.SENTRY;
        ((api.io.sentry.Y2) self).v = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.io.sentry.Y2) self).w = iA1;
        arg1 = "<unlabeled transaction>";
        ((api.io.sentry.Y2) self).r = arg1;
        ((api.io.sentry.Y2) self).t = arg4;
        arg1 = api.io.sentry.Y2.x;
        ((api.io.sentry.Y2) self).s = arg1;
        ((api.io.sentry.Y2) self).u = arg5;
        return;
    }

    /** <init>(Ljava/lang/String;Lio/sentry/protocol/A;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.Y2) self).$init(arg1, arg2, arg3, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Lio/sentry/protocol/A;Ljava/lang/String;Lio/sentry/X2;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA3 = 0;
        ((api.io.sentry.L2) self).$init(arg3);
        arg3 = api.io.sentry.e0.SENTRY;
        ((api.io.sentry.Y2) self).v = arg3;
        iA3 = 0;
        arg3 = null;
        ((api.io.sentry.Y2) self).w = iA3;
        arg3 = "name is required";
        arg1 = api.io.sentry.util.p.c(arg1, arg3);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        ((api.io.sentry.Y2) self).r = arg1;
        ((api.io.sentry.Y2) self).s = arg2;
        ((api.io.sentry.L2) self).n(arg4);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.Y2) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Lio/sentry/X2;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.io.sentry.protocol.A.CUSTOM;
        ((api.io.sentry.Y2) self).$init(arg1, o0, arg2, arg3);
        return;
    }

    /** q(Lio/sentry/X0;)Lio/sentry/Y2; */
    public static Object q(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.X0) arg1).f();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    o1 = api.io.sentry.X2.$allocate();
                    ((api.io.sentry.X2) o1).$init(o0);
                case 3:
                    o7 = ((api.io.sentry.X0) arg1).b();
                    if (o7 == null) { block = 10; continue; }
                case 4:
                    ((api.io.sentry.d) o7).a();
                    o1 = ((api.io.sentry.d) o7).i();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o2 = api.io.sentry.X2.$allocate();
                    ((api.io.sentry.X2) o2).$init(o0, o1);
                    o6 = o2;
                    block = 11; continue;
                case 9:
                    o1 = api.io.sentry.X2.$allocate();
                    ((api.io.sentry.X2) o1).$init(o0);
                case 10:
                    o6 = o1;
                case 11:
                    o0 = api.io.sentry.Y2.$allocate();
                    o3 = ((api.io.sentry.X0) arg1).e();
                    o4 = ((api.io.sentry.X0) arg1).d();
                    o5 = ((api.io.sentry.X0) arg1).c();
                    o2 = o0;
                    ((api.io.sentry.Y2) o2).$init(o3, o4, o5, o6, o7);
                    return o0;
            }
        }
    }

    /** r()Lio/sentry/d; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Y2) self).u;
        return o0;
    }

    /** s()Lio/sentry/e0; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Y2) self).v;
        return o0;
    }

    /** t()Ljava/lang/String; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Y2) self).r;
        return o0;
    }

    /** u()Lio/sentry/X2; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Y2) self).t;
        return o0;
    }

    /** v()Lio/sentry/protocol/A; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.Y2) self).s;
        return o0;
    }

    /** w(Z)V */
    public static void w(Object self, int arg1) throws Throwable {
        ((api.io.sentry.Y2) self).w = arg1;
        return;
    }
}
