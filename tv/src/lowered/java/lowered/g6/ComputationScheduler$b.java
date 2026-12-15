package lowered.g6;

/** ComputationScheduler.java (g6.b$b) */
public final class ComputationScheduler$b {
    public int a;
    /** [Lg6/b$c; */
    public Object[] b;
    public long c;

    /** <init>(ILjava/util/concurrent/ThreadFactory;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.g6.ComputationScheduler$b) self).a = arg1;
                    o0 = new api.g6.ComputationScheduler$c[arg1];
                    ((api.g6.ComputationScheduler$b) self).b = o0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= arg1) { block = 3; continue; }
                case 2:
                    o1 = ((api.g6.ComputationScheduler$b) self).b;
                    o2 = api.g6.ComputationScheduler$c.$allocate();
                    ((api.g6.ComputationScheduler$c) o2).$init(arg2);
                    ((Object[]) o1)[i0] = o2;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** a()Lg6/b$c; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.g6.ComputationScheduler$b) self).a;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.g6.ComputationScheduler.h;
                    return o0;
                case 2:
                    o1 = ((api.g6.ComputationScheduler$b) self).b;
                    l2 = ((api.g6.ComputationScheduler$b) self).c;
                    l4 = 1L;
                    l4 = l4 + l2;
                    ((api.g6.ComputationScheduler$b) self).c = l4;
                    l4 = (long) i0;
                    l2 = l2 % l4;
                    i0 = (int) l2;
                    o0 = ((Object[]) o1)[i0];
                    return o0;
            }
        }
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g6.ComputationScheduler$b) self).b;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    ((api.g6.NewThreadWorker) o3).dispose();
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
