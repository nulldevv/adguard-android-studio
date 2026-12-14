package lowered.p2;

/** p2.D */
public final class D {
    /** Ljava/util/List; */
    public Object e;

    /** <init>(Ljava/lang/Throwable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "cause";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.java.util.concurrent.ExecutionException) self).$init(arg1);
                case 1:
                    try {
                        o0 = api.m6.o.e;
                        arg1 = api.p2.F.a(arg1);
                        arg1 = api.m6.o.a(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.m6.o.e;
                    arg1 = api.m6.p.a(arg1);
                    arg1 = api.m6.o.a(arg1);
                case 4:
                    i0 = api.m6.o.c(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    ((api.p2.D) self).e = arg1;
                    return;
            }
        }
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.p2.D) self).e;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.java.lang.Throwable) self).getCause();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = api.p2.F.a(o0);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o1 = ((api.p2.D) self).e;
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    block = 8; continue;
                case 7:
                    i0 = 1;
                case 8:
                    return i0;
            }
        }
    }
}
