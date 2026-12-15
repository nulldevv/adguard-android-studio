package lowered.androidx.room;

/** CoroutinesRoom.kt (androidx.room.CoroutinesRoom$Companion$execute$4$job$1) */
public final class CoroutinesRoom$Companion$execute$4$job$1 {
    /** Ljava/util/concurrent/Callable; */
    public Object $callable;
    /** LX7/l; */
    public Object $continuation;
    public int label;

    /** <init>(Ljava/util/concurrent/Callable;LX7/l;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1) self).$callable = arg1;
        ((api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1) self).$continuation = arg2;
        iA1 = 2;
        ((api.t6.ContinuationImpl$l) self).$init(iA1, arg3);
        return;
    }

    /** create(Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg1 = api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1.$allocate();
        o0 = ((api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1) self).$callable;
        o1 = ((api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1) self).$continuation;
        ((api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1) arg1).$init(o0, o1, arg2);
        return arg1;
    }

    /** invoke(LX7/G;Lr6/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1.class);
        arg2 = api.m6.Unit.a;
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.X7.CoroutineScope$G.class);
        arg2 = bridge.Runtime.cast(arg2, api.r6.Continuation$d.class);
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.s6.b.d();
                    i0 = ((api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1) self).label;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    api.m6.Result$p.b(arg1);
                case 2:
                    try {
                        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1) self).$callable;
                        arg1 = ((api.java.util.concurrent.Callable) arg1).call();
                        o0 = ((api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1) self).$continuation;
                        arg1 = api.m6.Result$o.a(arg1);
                        ((api.r6.Continuation$d) o0).resumeWith(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    o0 = ((api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1) self).$continuation;
                    o1 = api.m6.Result$o.e;
                    arg1 = api.m6.Result$p.a(arg1);
                    arg1 = api.m6.Result$o.a(arg1);
                    ((api.r6.Continuation$d) o0).resumeWith(arg1);
                case 5:
                    arg1 = api.m6.Unit.a;
                    return arg1;
                case 6:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
