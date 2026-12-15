package lowered.b8;

/** Combine.kt (b8.i$a$a) */
public final class Combine$a$a {
    public int e;
    /** [La8/e; */
    public Object[] i;
    public int j;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object k;
    /** LZ7/d; */
    public Object l;

    /** <init>([La8/e;ILjava/util/concurrent/atomic/AtomicInteger;LZ7/d;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.b8.Combine$a$a) self).i = arg1;
        ((api.b8.Combine$a$a) self).j = arg2;
        ((api.b8.Combine$a$a) self).k = arg3;
        ((api.b8.Combine$a$a) self).l = arg4;
        iA1 = 2;
        ((api.t6.ContinuationImpl$l) self).$init(iA1, arg5);
        return;
    }

    /** create(Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0;
        arg1 = api.b8.Combine$a$a.$allocate();
        o1 = ((api.b8.Combine$a$a) self).i;
        i2 = ((api.b8.Combine$a$a) self).j;
        o3 = ((api.b8.Combine$a$a) self).k;
        o4 = ((api.b8.Combine$a$a) self).l;
        o0 = arg1;
        o5 = arg2;
        ((api.b8.Combine$a$a) o0).$init(o1, i2, o3, o4, o5);
        return arg1;
    }

    /** invoke(LX7/G;Lr6/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.b8.Combine$a$a) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.b8.Combine$a$a.class);
        arg2 = api.m6.Unit.a;
        arg1 = ((api.b8.Combine$a$a) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.X7.CoroutineScope$G.class);
        arg2 = bridge.Runtime.cast(arg2, api.r6.Continuation$d.class);
        arg1 = ((api.b8.Combine$a$a) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s6.b.d();
                    i1 = ((api.b8.Combine$a$a) self).e;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    if (i1 != i3) { block = 5; continue; }
                case 2:
                    try {
                        api.m6.Result$p.b(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 10; continue;
                case 4:
                    arg1 = caughtError;
                    block = 13; continue;
                case 5:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    api.m6.Result$p.b(arg1);
                case 7:
                    try {
                        arg1 = ((api.b8.Combine$a$a) self).i;
                        i1 = ((api.b8.Combine$a$a) self).j;
                        arg1 = ((Object[]) arg1)[i1];
                        o4 = api.b8.Combine$a$a$a.$allocate();
                        o5 = ((api.b8.Combine$a$a) self).l;
                        ((api.b8.Combine$a$a$a) o4).$init(o5, i1);
                        ((api.b8.Combine$a$a) self).e = i3;
                        arg1 = ((api.a8.Flow$e) arg1).collect(o4, self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    if (arg1 != o0) { block = 10; continue; }
                case 9:
                    return o0;
                case 10:
                    arg1 = ((api.b8.Combine$a$a) self).k;
                    iA1 = ((api.java.util.concurrent.atomic.AtomicInteger) arg1).decrementAndGet();
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.b8.Combine$a$a) self).l;
                    api.Z7.Channel$a$u$a.a(arg1, o2, i3, o2);
                case 12:
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 13:
                    o0 = ((api.b8.Combine$a$a) self).k;
                    i0 = ((api.java.util.concurrent.atomic.AtomicInteger) o0).decrementAndGet();
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    o0 = ((api.b8.Combine$a$a) self).l;
                    api.Z7.Channel$a$u$a.a(o0, o2, i3, o2);
                case 15:
                    throw (Throwable) arg1;
            }
        }
    }
}
