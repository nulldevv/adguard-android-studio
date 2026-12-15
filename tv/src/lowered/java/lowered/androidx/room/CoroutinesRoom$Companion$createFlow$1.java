package lowered.androidx.room;

/** CoroutinesRoom.kt (androidx.room.CoroutinesRoom$Companion$createFlow$1) */
public final class CoroutinesRoom$Companion$createFlow$1 {
    /** Ljava/util/concurrent/Callable; */
    public Object $callable;
    /** Landroidx/room/RoomDatabase; */
    public Object $db;
    public boolean $inTransaction;
    /** [Ljava/lang/String; */
    public String[] $tableNames;
    /** Ljava/lang/Object; */
    public Object L$0;
    public int label;

    /** <init>(ZLandroidx/room/RoomDatabase;[Ljava/lang/String;Ljava/util/concurrent/Callable;Lr6/d;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).$inTransaction = arg1;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).$db = arg2;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).$tableNames = arg3;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).$callable = arg4;
        arg1 = 2;
        ((api.t6.ContinuationImpl$l) self).$init(arg1, arg5);
        return;
    }

    /** create(Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0;
        o6 = api.androidx.room.CoroutinesRoom$Companion$createFlow$1.$allocate();
        i1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).$inTransaction;
        o2 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).$db;
        o3 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).$tableNames;
        o4 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).$callable;
        o0 = o6;
        o5 = arg2;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) o0).$init(i1, o2, o3, o4, o5);
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) o6).L$0 = arg1;
        return o6;
    }

    /** invoke(La8/f;Lr6/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.room.CoroutinesRoom$Companion$createFlow$1.class);
        arg2 = api.m6.Unit.a;
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.a8.FlowCollector.class);
        arg2 = bridge.Runtime.cast(arg2, api.r6.Continuation$d.class);
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i4 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s6.b.d();
                    i1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).label;
                    i2 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    api.m6.Result$p.b(arg1);
                    block = 6; continue;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    api.m6.Result$p.b(arg1);
                    arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).L$0;
                    o6 = arg1;
                    o6 = bridge.Runtime.cast(o6, api.a8.FlowCollector.class);
                    arg1 = api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1.$allocate();
                    i4 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).$inTransaction;
                    o5 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).$db;
                    o7 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).$tableNames;
                    o8 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).$callable;
                    i9 = 0;
                    o9 = null;
                    o3 = arg1;
                    ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) o3).$init(i4, o5, o6, o7, o8, o9);
                    ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) self).label = i2;
                    arg1 = api.X7.CoroutineScope$H.b(arg1, self);
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }
}
