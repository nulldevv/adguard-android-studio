package lowered.io.sentry;

/** io.sentry.N2 */
public final class N2 {
    /** Lio/sentry/N2; */
    public static Object i;
    public String e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        long l2 = 0L;
        o0 = api.io.sentry.N2.$allocate();
        o1 = api.java.util.UUID.$allocate();
        l2 = 0L;
        ((api.java.util.UUID) o1).$init(l2, l2);
        ((api.io.sentry.N2) o0).$init(o1);
        api.io.sentry.N2.i = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.UUID.randomUUID();
        ((api.io.sentry.N2) self).$init(o0);
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "value is required";
        arg1 = api.io.sentry.util.p.c(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        ((api.io.sentry.N2) self).e = arg1;
        return;
    }

    /** <init>(Ljava/util/UUID;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        arg1 = ((api.java.util.UUID) arg1).$toString();
        arg1 = api.io.sentry.util.v.f(arg1);
        o0 = "-";
        o1 = "";
        arg1 = ((api.java.lang.String) arg1).replace(o0, o1);
        i0 = 0;
        o0 = null;
        i1 = 16;
        arg1 = ((api.java.lang.String) arg1).substring(i0, i1);
        ((api.io.sentry.N2) self).$init$2(arg1);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = api.io.sentry.N2.class;
                    if (o1 == o0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.N2.class);
                    o0 = ((api.io.sentry.N2) self).e;
                    arg1 = ((api.io.sentry.N2) arg1).e;
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    return iA1;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.N2) self).e;
        i0 = ((api.java.lang.String) o0).$hashCode();
        return i0;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.io.sentry.N2) self).e;
        ((api.io.sentry.N0) arg1).c(arg2);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.N2) self).e;
        return o0;
    }
}
