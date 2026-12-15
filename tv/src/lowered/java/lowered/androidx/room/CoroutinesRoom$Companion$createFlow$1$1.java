package lowered.androidx.room;

/** CoroutinesRoom.kt (androidx.room.CoroutinesRoom$Companion$createFlow$1$1) */
public final class CoroutinesRoom$Companion$createFlow$1$1 {
    /** La8/f; */
    public Object $$this$flow;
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

    /** <init>(ZLandroidx/room/RoomDatabase;La8/f;[Ljava/lang/String;Ljava/util/concurrent/Callable;Lr6/d;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$inTransaction = arg1;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$db = arg2;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$$this$flow = arg3;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$tableNames = arg4;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$callable = arg5;
        arg1 = 2;
        ((api.t6.ContinuationImpl$l) self).$init(arg1, arg6);
        return;
    }

    /** create(Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0;
        o7 = api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1.$allocate();
        i1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$inTransaction;
        o2 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$db;
        o3 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$$this$flow;
        o4 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$tableNames;
        o5 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$callable;
        o0 = o7;
        o6 = arg2;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) o0).$init(i1, o2, o3, o4, o5, o6);
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) o7).L$0 = arg1;
        return o7;
    }

    /** invoke(LX7/G;Lr6/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1.class);
        arg2 = api.m6.Unit.a;
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.X7.CoroutineScope$G.class);
        arg2 = bridge.Runtime.cast(arg2, api.r6.Continuation$d.class);
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s6.b.d();
                    i1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).label;
                    i2 = 1;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    api.m6.Result$p.b(arg1);
                    block = 11; continue;
                case 3:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    api.m6.Result$p.b(arg1);
                    arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).L$0;
                    o3 = arg1;
                    o3 = bridge.Runtime.cast(o3, api.X7.CoroutineScope$G.class);
                    iA1 = -1;
                    i1 = 6;
                    i4 = 0;
                    o4 = null;
                    o8 = api.Z7.Channel$g.b(iA1, o4, o4, i1, o4);
                    o7 = api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$observer$1.$allocate();
                    arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$tableNames;
                    ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$observer$1) o7).$init(arg1, o8);
                    arg1 = api.m6.Unit.a;
                    ((api.Z7.Channel$u) o8).l(arg1);
                    arg1 = ((api.X7.CoroutineScope$G) o3).getCoroutineContext();
                    o1 = api.androidx.room.TransactionElement.Key;
                    arg1 = ((api.r6.CoroutineContext) arg1).get(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.room.TransactionElement.class);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.room.TransactionElement) arg1).getTransactionDispatcher$room_ktx_release();
                    if (arg1 != null) { block = 9; continue; }
                case 6:
                    iA1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$inTransaction;
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$db;
                    arg1 = api.androidx.room.CoroutinesRoomKt.getTransactionDispatcher(arg1);
                    block = 9; continue;
                case 8:
                    arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$db;
                    arg1 = api.androidx.room.CoroutinesRoomKt.getQueryDispatcher(arg1);
                case 9:
                    i1 = 0;
                    o1 = null;
                    i5 = 7;
                    o1 = api.Z7.Channel$g.b(i1, o4, o4, i5, o4);
                    o12 = api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1.$allocate();
                    o6 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$db;
                    o9 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$callable;
                    i11 = 0;
                    o11 = null;
                    o5 = o12;
                    o10 = o1;
                    ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$1) o5).$init(o6, o7, o8, o9, o10, o11);
                    i7 = 2;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    o4 = arg1;
                    o6 = o12;
                    api.X7.g.b(o3, o4, o5, o6, i7, o8);
                    arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).$$this$flow;
                    ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1) self).label = i2;
                    arg1 = api.a8.g.e(arg1, o1, self);
                    if (arg1 != o0) { block = 11; continue; }
                case 10:
                    return o0;
                case 11:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }
}
