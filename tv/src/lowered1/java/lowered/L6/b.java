package lowered.L6;

/** L6.b */
public final class b {

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.m6.o.e;
                        o0 = "java.lang.ClassValue";
                        o0 = api.java.lang.Class.forName(o0);
                        o0 = api.m6.o.a(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.m6.o.e;
                    o0 = api.m6.p.a(o0);
                    o0 = api.m6.o.a(o0);
                case 3:
                    i1 = api.m6.o.d(o0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    o0 = api.java.lang.Boolean.TRUE;
                case 5:
                    o0 = api.m6.o.a(o0);
                    o1 = api.java.lang.Boolean.FALSE;
                    i2 = api.m6.o.c(o0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o0 = o1;
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    ((api.java.lang.Boolean) o0).booleanValue();
                    return;
            }
        }
    }

    /** a(Lkotlin/jvm/functions/Function1;)LL6/a; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "compute";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.L6.d.$allocate();
        ((api.L6.d) o0).$init(arg1);
        return o0;
    }
}
