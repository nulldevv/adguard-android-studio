package lowered.l7;

/** l7.d */
public final class d {
    /** Lj7/g; */
    public Object _context;
    /** Lj7/d; */
    public transient Object intercepted;

    /** <init>(Lj7/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.j7.d) arg1).getContext();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.l7.d) self).$init(arg1, o0);
                    return;
            }
        }
    }

    /** <init>(Lj7/d;Lj7/g;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.l7.a) self).$init(arg1);
        ((api.l7.d) self)._context = arg2;
        return;
    }

    /** getContext()Lj7/g; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l7.d) self)._context;
        api.kotlin.jvm.internal.p.d(o0);
        return o0;
    }

    /** intercepted()Lj7/d; */
    public static Object intercepted(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l7.d) self).intercepted;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.l7.d) self).getContext();
                    o1 = api.j7.e.h;
                    o0 = ((api.j7.g) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.j7.e.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.j7.e) o0).interceptContinuation(self);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = self;
                case 4:
                    ((api.l7.d) self).intercepted = o0;
                case 5:
                    return o0;
            }
        }
    }

    /** releaseIntercepted()V */
    public static void releaseIntercepted(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l7.d) self).intercepted;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (o0 == self) { block = 3; continue; }
                case 2:
                    o1 = ((api.l7.d) self).getContext();
                    o2 = api.j7.e.h;
                    o1 = ((api.j7.g) o1).get(o2);
                    api.kotlin.jvm.internal.p.d(o1);
                    o1 = bridge.Runtime.cast(o1, api.j7.e.class);
                    ((api.j7.e) o1).releaseInterceptedContinuation(o0);
                case 3:
                    o0 = api.l7.c.e;
                    ((api.l7.d) self).intercepted = o0;
                    return;
            }
        }
    }
}
