package lowered.androidx.room;

/** CoroutinesRoom.kt (androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) */
public final class CoroutinesRoom$Companion$createFlow$1$1$1 {
    /** Ljava/util/concurrent/Callable; */
    public Object $callable;
    /** Landroidx/room/RoomDatabase; */
    public Object $db;
    /** Landroidx/room/CoroutinesRoom$Companion$createFlow$1$1$observer$1; */
    public Object $observer;
    /** LR8/d; */
    public Object $observerChannel;
    /** LR8/d; */
    public Object $resultChannel;
    /** Ljava/lang/Object; */
    public Object L$0;
    public int label;

    /** <init>(Landroidx/room/RoomDatabase;Landroidx/room/CoroutinesRoom$Companion$createFlow$1$1$observer$1;LR8/d;Ljava/util/concurrent/Callable;LR8/d;Lj7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$db = arg1;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$observer = arg2;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$observerChannel = arg3;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$callable = arg4;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$resultChannel = arg5;
        iA1 = 2;
        ((api.l7.ContinuationImpl$l) self).$init(iA1, arg6);
        return;
    }

    /** create(Ljava/lang/Object;Lj7/d;)Lj7/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        arg1 = api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1.$allocate();
        o1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$db;
        o2 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$observer;
        o3 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$observerChannel;
        o4 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$callable;
        o5 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$resultChannel;
        o0 = arg1;
        o6 = arg2;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) o0).$init(o1, o2, o3, o4, o5, o6);
        return arg1;
    }

    /** invoke(LP8/G;Lj7/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1.class);
        arg2 = api.e7.Unit.a;
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.P8.CoroutineScope$G.class);
        arg2 = bridge.Runtime.cast(arg2, api.j7.Continuation$d.class);
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k7.b.d();
                    i1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).label;
                    i2 = 2;
                    i3 = 1;
                    if (i1 == 0) { block = 11; continue; }
                case 1:
                    if (i1 == i3) { block = 8; continue; }
                case 2:
                    if (i1 != i2) { block = 7; continue; }
                case 3:
                    o1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).L$0;
                    o1 = bridge.Runtime.cast(o1, api.R8.Channel$f.class);
                case 4:
                    try {
                        api.e7.Result$p.b(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    arg1 = o1;
                    block = 13; continue;
                case 6:
                    arg1 = caughtError;
                    block = 21; continue;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 8:
                    o1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).L$0;
                    o1 = bridge.Runtime.cast(o1, api.R8.Channel$f.class);
                case 9:
                    try {
                        api.e7.Result$p.b(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    block = 16; continue;
                case 11:
                    api.e7.Result$p.b(arg1);
                    arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$db;
                    arg1 = ((api.androidx.room.RoomDatabase) arg1).getInvalidationTracker();
                    o1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$observer;
                    ((api.androidx.room.InvalidationTracker) arg1).addObserver(o1);
                case 12:
                    try {
                        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$observerChannel;
                        arg1 = ((api.R8.Channel$t) arg1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).L$0 = arg1;
                        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).label = i3;
                        o1 = ((api.R8.Channel$f) arg1).a(self);
                        if (o1 != o0) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    try {
                        o5 = o1;
                        o1 = arg1;
                        arg1 = o5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 16:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                        if (iA1 == 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 17:
                    try {
                        ((api.R8.Channel$f) o1).next();
                        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$callable;
                        arg1 = ((api.java.util.concurrent.Callable) arg1).call();
                        o4 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$resultChannel;
                        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).L$0 = o1;
                        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).label = i2;
                        arg1 = ((api.R8.Channel$u) o4).a(arg1, self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 18:
                    if (arg1 != o0) { block = 5; continue; }
                case 19:
                    return o0;
                case 20:
                    arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$db;
                    arg1 = ((api.androidx.room.RoomDatabase) arg1).getInvalidationTracker();
                    o0 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$observer;
                    ((api.androidx.room.InvalidationTracker) arg1).removeObserver(o0);
                    arg1 = api.e7.Unit.a;
                    return arg1;
                case 21:
                    o0 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$db;
                    o0 = ((api.androidx.room.RoomDatabase) o0).getInvalidationTracker();
                    o1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) self).$observer;
                    ((api.androidx.room.InvalidationTracker) o0).removeObserver(o1);
                    throw (Throwable) arg1;
            }
        }
    }
}
