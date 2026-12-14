package lowered.u9;

/** u9.x0 */
public final class x0 {
    /** Lu9/X; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object i;
    /** Lu9/A0; */
    public Object j;
    /** Lu9/y0; */
    public Object k;

    /** <init>(Lu9/y0;Lu9/X;Ljava/lang/Object;Lu9/A0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.java.lang.Thread) self).$init();
        ((api.u9.x0) self).k = arg1;
        ((api.u9.x0) self).e = arg2;
        ((api.u9.x0) self).i = arg3;
        ((api.u9.x0) self).j = arg4;
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.u9.x0) self).k;
                        o1 = ((api.u9.x0) self).e;
                        o0 = ((api.u9.y0) o0).d(o1);
                        o1 = ((api.u9.x0) self).j;
                        o2 = ((api.u9.x0) self).i;
                        ((api.u9.A0) o1).a(o2, o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.u9.x0) self).j;
                    o2 = ((api.u9.x0) self).i;
                    ((api.u9.A0) o1).b(o2, o0);
                case 3:
                    return;
            }
        }
    }
}
