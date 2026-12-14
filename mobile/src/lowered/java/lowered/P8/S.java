package lowered.P8;

/** P8.S */
public final class S {
    /** LP8/D; */
    public Object e;

    /** execute(Ljava/lang/Runnable;)V */
    public static void execute(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.S) self).e;
                    o1 = api.j7.h.e;
                    i0 = ((api.P8.D) o0).isDispatchNeeded(o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.P8.S) self).e;
                    ((api.P8.D) o0).dispatch(o1, arg1);
                    block = 3; continue;
                case 2:
                    ((api.java.lang.Runnable) arg1).run();
                case 3:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P8.S) self).e;
        o0 = ((api.P8.D) o0).$toString();
        return o0;
    }
}
