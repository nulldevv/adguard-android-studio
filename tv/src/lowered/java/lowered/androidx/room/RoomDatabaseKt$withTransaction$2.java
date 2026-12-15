package lowered.androidx.room;

/** RoomDatabaseExt.kt (androidx.room.RoomDatabaseKt$withTransaction$2) */
public final class RoomDatabaseKt$withTransaction$2 {
    /** Lkotlin/jvm/functions/Function1; */
    public Object $block;
    /** Landroidx/room/RoomDatabase; */
    public Object $this_withTransaction;
    /** Ljava/lang/Object; */
    public Object L$0;
    public int label;

    /** <init>(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lr6/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).$this_withTransaction = arg1;
        ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).$block = arg2;
        iA1 = 2;
        ((api.t6.ContinuationImpl$l) self).$init(iA1, arg3);
        return;
    }

    /** create(Ljava/lang/Object;Lr6/d;)Lr6/d; */
    public static Object create(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.androidx.room.RoomDatabaseKt$withTransaction$2.$allocate();
        o1 = ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).$this_withTransaction;
        o2 = ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).$block;
        ((api.androidx.room.RoomDatabaseKt$withTransaction$2) o0).$init(o1, o2, arg2);
        ((api.androidx.room.RoomDatabaseKt$withTransaction$2) o0).L$0 = arg1;
        return o0;
    }

    /** invoke(LX7/G;Lr6/d;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).create(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.room.RoomDatabaseKt$withTransaction$2.class);
        arg2 = api.m6.Unit.a;
        arg1 = ((api.androidx.room.RoomDatabaseKt$withTransaction$2) arg1).invokeSuspend(arg2);
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.X7.CoroutineScope$G.class);
        arg2 = bridge.Runtime.cast(arg2, api.r6.Continuation$d.class);
        arg1 = ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).invoke(arg1, arg2);
        return arg1;
    }

    /** invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeSuspend(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s6.b.d();
                    i1 = ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).label;
                    i2 = 1;
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    if (i1 != i2) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).L$0;
                    o0 = bridge.Runtime.cast(o0, api.androidx.room.TransactionElement.class);
                case 3:
                    try {
                        api.m6.Result$p.b(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 13; continue;
                case 5:
                    arg1 = caughtError;
                    block = 18; continue;
                case 6:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    api.m6.Result$p.b(arg1);
                    arg1 = ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).L$0;
                    arg1 = bridge.Runtime.cast(arg1, api.X7.CoroutineScope$G.class);
                    arg1 = ((api.X7.CoroutineScope$G) arg1).getCoroutineContext();
                    o1 = api.androidx.room.TransactionElement.Key;
                    arg1 = ((api.r6.CoroutineContext) arg1).get(o1);
                    api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.room.TransactionElement.class);
                    ((api.androidx.room.TransactionElement) arg1).acquire();
                case 8:
                    try {
                        o1 = ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).$this_withTransaction;
                        ((api.androidx.room.RoomDatabase) o1).beginTransaction();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 9:
                    try {
                        o1 = ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).$block;
                        ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).L$0 = arg1;
                        ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).label = i2;
                        o1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 10:
                    if (o1 != o0) { block = 12; continue; }
                case 11:
                    return o0;
                case 12:
                    o0 = arg1;
                    arg1 = o1;
                case 13:
                    try {
                        o1 = ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).$this_withTransaction;
                        ((api.androidx.room.RoomDatabase) o1).setTransactionSuccessful();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        o1 = ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).$this_withTransaction;
                        ((api.androidx.room.RoomDatabase) o1).endTransaction();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 15:
                    ((api.androidx.room.TransactionElement) o0).release();
                    return arg1;
                case 16:
                    arg1 = caughtError;
                    block = 20; continue;
                case 17:
                    o0 = caughtError;
                    o3 = o0;
                    o0 = arg1;
                    arg1 = o3;
                case 18:
                    try {
                        o1 = ((api.androidx.room.RoomDatabaseKt$withTransaction$2) self).$this_withTransaction;
                        ((api.androidx.room.RoomDatabase) o1).endTransaction();
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 19:
                    o0 = caughtError;
                    o3 = o0;
                    o0 = arg1;
                    arg1 = o3;
                case 20:
                    ((api.androidx.room.TransactionElement) o0).release();
                    throw (Throwable) arg1;
            }
        }
    }
}
