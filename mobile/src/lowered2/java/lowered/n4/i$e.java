package lowered.n4;

/** n4.i$e */
public final class i$e {
    /** Ln4/i; */
    public Object e;

    /** <init>(Ln4/i;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.n4.i$e) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a()Ln4/k$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n4.i.d();
                    o1 = "Request \'migrate if required\' received";
                    ((api.C3.n) o0).info(o1);
                    o0 = ((api.n4.i$e) self).e;
                    o0 = api.n4.i.f(o0);
                    i1 = (o0 instanceof api.n4.k$a ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.n4.k$a.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = api.n4.i.d();
                    o2 = ((api.n4.k) o0).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Request \'migrate if required\' has already been processed, the result explanation: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.n) o1).info(o2);
                    return o0;
                case 5:
                    o0 = ((api.n4.i$e) self).e;
                    o1 = api.n4.k$b$b.b;
                    api.n4.i.i(o0, o1);
                    o0 = ((api.n4.i$e) self).e;
                    o0 = api.n4.i.e(o0);
                    o0 = ((api.n4.j) o0).a();
                    o1 = "migration.lock";
                    o0 = ((api.l4.e) o0).b(o1);
                    o1 = ((api.n4.i$e) self).e;
                    o1 = api.n4.i.c(o1);
                    o0 = ((api.m4.a) o1).a(o0);
                case 6:
                    try {
                        o1 = ((api.n4.i$e) self).e;
                        o1 = api.n4.i.h(o1);
                        o2 = ((api.n4.i$e) self).e;
                        api.n4.i.i(o2, o1);
                        o2 = api.n4.i.d();
                        o3 = ((api.n4.k) o1).a();
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Request \'migrate if required\' is processed, result explanation: ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o3);
                        o3 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.n) o2).info(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 7:
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    o2 = ((api.n4.i$e) self).e;
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o2 = api.n4.i.c(o2);
                    ((api.m4.a) o2).b(i0);
                case 9:
                    return o1;
                case 10:
                    o1 = caughtError;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o2 = ((api.n4.i$e) self).e;
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o2 = api.n4.i.c(o2);
                    ((api.m4.a) o2).b(i0);
                case 12:
                    throw (Throwable) o1;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n4.i$e) self).a();
        return o0;
    }
}
