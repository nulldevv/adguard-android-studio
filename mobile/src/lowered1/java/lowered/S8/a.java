package lowered.S8;

/** Flow.kt (S8.a) */
public abstract class a {

    /** c(LS8/f;Lj7/d;)Ljava/lang/Object; */
    public abstract Object c(Object arg1, Object arg2);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** collect(LS8/f;Lj7/d;)Ljava/lang/Object; */
    public static Object collect(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.S8.Flow$a ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.S8.Flow$a.class);
                    i1 = ((api.S8.Flow$a) o0).k;
                    i2 = -2147483648;
                    i3 = i1 & i2;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i1 = i1 - i2;
                    ((api.S8.Flow$a) o0).k = i1;
                    block = 4; continue;
                case 3:
                    o0 = api.S8.Flow$a.$allocate();
                    ((api.S8.Flow$a) o0).$init(self, arg2);
                case 4:
                    arg2 = ((api.S8.Flow$a) o0).i;
                    o1 = api.k7.b.d();
                    i2 = ((api.S8.Flow$a) o0).k;
                    i3 = 1;
                    if (i2 == 0) { block = 11; continue; }
                case 5:
                    if (i2 != i3) { block = 10; continue; }
                case 6:
                    arg1 = ((api.S8.Flow$a) o0).e;
                    arg1 = bridge.Runtime.cast(arg1, api.T8.SafeCollector$p.class);
                case 7:
                    try {
                        api.e7.Result$p.b(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 16; continue;
                case 9:
                    arg2 = caughtError;
                    block = 18; continue;
                case 10:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 11:
                    api.e7.Result$p.b(arg2);
                    arg2 = api.T8.SafeCollector$p.$allocate();
                    o2 = ((api.j7.Continuation$d) o0).getContext();
                    ((api.T8.SafeCollector$p) arg2).$init(arg1, o2);
                case 12:
                    try {
                        ((api.S8.Flow$a) o0).e = arg2;
                        ((api.S8.Flow$a) o0).k = i3;
                        arg1 = ((api.S8.a) self).c(arg2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 13:
                    if (arg1 != o1) { block = 15; continue; }
                case 14:
                    return o1;
                case 15:
                    arg1 = arg2;
                case 16:
                    ((api.T8.SafeCollector$p) arg1).releaseIntercepted();
                    arg1 = api.e7.Unit.a;
                    return arg1;
                case 17:
                    arg1 = caughtError;
                    o4 = arg2;
                    arg2 = arg1;
                    arg1 = o4;
                case 18:
                    ((api.T8.SafeCollector$p) arg1).releaseIntercepted();
                    throw (Throwable) arg2;
            }
        }
    }
}
