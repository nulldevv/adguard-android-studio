package lowered.X7;

/** X7.K0 */
public final class K0 {
    /** Ljava/lang/ThreadLocal; */
    public Object l;
    public volatile boolean threadLocalIsSet;

    /** <init>(Lr6/g;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X7.L0.e;
                    o1 = ((api.r6.g) arg1).get(o0);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.r6.g) arg1).plus(o0);
                    block = 3; continue;
                case 2:
                    o0 = arg1;
                case 3:
                    ((api.c8.B) self).$init(o0, arg2);
                    o0 = api.java.lang.ThreadLocal.$allocate();
                    ((api.java.lang.ThreadLocal) o0).$init();
                    ((api.X7.K0) self).l = o0;
                    arg2 = ((api.r6.d) arg2).getContext();
                    o0 = api.r6.e.h;
                    arg2 = ((api.r6.g) arg2).get(o0);
                    iA2 = (arg2 instanceof api.X7.D ? 1 : 0);
                    if (iA2 != 0) { block = 5; continue; }
                case 4:
                    iA2 = 0;
                    arg2 = null;
                    arg2 = api.c8.J.c(arg1, arg2);
                    api.c8.J.a(arg1, arg2);
                    ((api.X7.K0) self).K0(arg1, arg2);
                case 5:
                    return;
            }
        }
    }

    /** F0(Ljava/lang/Object;)V */
    public static void F0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X7.K0) self).threadLocalIsSet;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.X7.K0) self).l;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.m6.n.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = ((api.m6.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.r6.g.class);
                    o0 = ((api.m6.n) o0).b();
                    api.c8.J.a(o1, o0);
                case 3:
                    o0 = ((api.X7.K0) self).l;
                    ((api.java.lang.ThreadLocal) o0).remove();
                case 4:
                    o0 = ((api.c8.B) self).k;
                    arg1 = api.X7.A.a(arg1, o0);
                    o0 = ((api.c8.B) self).k;
                    o1 = ((api.r6.d) o0).getContext();
                    i2 = 0;
                    o2 = null;
                    o3 = api.c8.J.c(o1, o2);
                    o4 = api.c8.J.a;
                    if (o3 == o4) { block = 6; continue; }
                case 5:
                    o2 = api.X7.C.g(o0, o1, o3);
                case 6:
                    try {
                        o0 = ((api.c8.B) self).k;
                        ((api.r6.d) o0).resumeWith(arg1);
                        arg1 = api.m6.E.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    iA1 = ((api.X7.K0) o2).J0();
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    api.c8.J.a(o1, o3);
                case 10:
                    return;
                case 11:
                    arg1 = caughtError;
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    i0 = ((api.X7.K0) o2).J0();
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    api.c8.J.a(o1, o3);
                case 14:
                    throw (Throwable) arg1;
            }
        }
    }

    /** J0()Z */
    public static int J0(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X7.K0) self).threadLocalIsSet;
                    i1 = 1;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.X7.K0) self).l;
                    o0 = ((api.java.lang.ThreadLocal) o0).get();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = i1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o2 = ((api.X7.K0) self).l;
                    ((api.java.lang.ThreadLocal) o2).remove();
                    i0 = i0 ^ i1;
                    return i0;
            }
        }
    }

    /** K0(Lr6/g;Ljava/lang/Object;)V */
    public static void K0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        ((api.X7.K0) self).threadLocalIsSet = i0;
        o0 = ((api.X7.K0) self).l;
        arg1 = api.m6.t.a(arg1, arg2);
        ((api.java.lang.ThreadLocal) o0).set(arg1);
        return;
    }
}
