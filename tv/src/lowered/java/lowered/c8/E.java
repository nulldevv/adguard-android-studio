package lowered.c8;

/** c8.E */
public final class E {
    /** Ljava/lang/StackTraceElement; */
    public static Object a;
    public static String b;
    public static String c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.a.a.$allocate();
                    ((api.a.a) o0).$init();
                    o0 = ((api.a.a) o0).a();
                    api.c8.E.a = o0;
                case 1:
                    try {
                        o0 = api.m6.o.e;
                        o0 = api.t6.a.class;
                        o0 = ((api.java.lang.Class) o0).getCanonicalName();
                        o0 = api.m6.o.a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    o1 = api.m6.o.e;
                    o0 = api.m6.p.a(o0);
                    o0 = api.m6.o.a(o0);
                case 4:
                    o1 = api.m6.o.b(o0);
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    api.c8.E.b = o0;
                case 8:
                    try {
                        o0 = api.c8.E.class;
                        o0 = ((api.java.lang.Class) o0).getCanonicalName();
                        o0 = api.m6.o.a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 11; continue;
                case 10:
                    o0 = caughtError;
                    o1 = api.m6.o.e;
                    o0 = api.m6.p.a(o0);
                    o0 = api.m6.o.a(o0);
                case 11:
                    o1 = api.m6.o.b(o0);
                    if (o1 != null) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    o0 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
                case 14:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    api.c8.E.c = o0;
                    return;
            }
        }
    }

    /** a(Ljava/lang/Throwable;)Ljava/lang/Throwable; */
    public static Object a(Object arg1) throws Throwable {
        return arg1;
    }
}
