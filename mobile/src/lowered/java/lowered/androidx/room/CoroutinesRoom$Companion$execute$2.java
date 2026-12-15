package lowered.androidx.room;

/** CoroutinesRoom.kt (androidx.room.CoroutinesRoom$Companion$execute$2) */
public final class CoroutinesRoom$Companion$execute$2 {
    /** Ljava/util/concurrent/Callable; */
    public Object $callable;
    public int label;

    /** <init>(Ljava/util/concurrent/Callable;Lj7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.androidx.room.CoroutinesRoom$Companion$execute$2) self).$callable = arg1;
        iA1 = 2;
        ((api.l7.ContinuationImpl$l) self).$init(iA1, arg2);
        return;
    }

    /** create(Ljava/lang/Object;Lj7/d;)Lj7/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        arg1 = api.androidx.room.CoroutinesRoom$Companion$execute$2.$allocate();
        o0 = ((api.androidx.room.CoroutinesRoom$Companion$execute$2) self).$callable;
        ((api.androidx.room.CoroutinesRoom$Companion$execute$2) arg1).$init(o0, arg2);
        return arg1;
    }

    /** invoke(LP8/G;Lj7/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$execute$2) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.room.CoroutinesRoom$Companion$execute$2.class);
        arg2 = api.e7.Unit.a;
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$execute$2) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.P8.CoroutineScope$G.class);
        arg2 = bridge.Runtime.cast(arg2, api.j7.Continuation$d.class);
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$execute$2) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.k7.b.d();
                    i0 = ((api.androidx.room.CoroutinesRoom$Companion$execute$2) self).label;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    api.e7.Result$p.b(arg1);
                    arg1 = ((api.androidx.room.CoroutinesRoom$Companion$execute$2) self).$callable;
                    arg1 = ((api.java.util.concurrent.Callable) arg1).call();
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
