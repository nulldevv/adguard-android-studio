package lowered.androidx.room;

/** RoomDatabaseExt.kt (androidx.room.RoomDatabaseKt) */
public final class RoomDatabaseKt {

    /** access$acquireTransactionThread(Ljava/util/concurrent/Executor;LP8/n0;Lj7/d;)Ljava/lang/Object; */
    public static Object access$acquireTransactionThread(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.androidx.room.RoomDatabaseKt.acquireTransactionThread(arg1, arg2, arg3);
        return arg1;
    }

    /** access$createTransactionContext(Landroidx/room/RoomDatabase;Lj7/d;)Ljava/lang/Object; */
    public static Object access$createTransactionContext(Object arg1, Object arg2) throws Throwable {
        arg1 = api.androidx.room.RoomDatabaseKt.createTransactionContext(arg1, arg2);
        return arg1;
    }

    /** acquireTransactionThread(Ljava/util/concurrent/Executor;LP8/n0;Lj7/d;)Ljava/lang/Object; */
    public static Object acquireTransactionThread(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.P8.CancellableContinuationImpl$m.$allocate();
                    o1 = api.k7.b.c(arg3);
                    i2 = 1;
                    ((api.P8.CancellableContinuationImpl$m) o0).$init(o1, i2);
                    ((api.P8.CancellableContinuationImpl$m) o0).z();
                    o1 = api.androidx.room.RoomDatabaseKt$acquireTransactionThread$2$1.$allocate();
                    ((api.androidx.room.RoomDatabaseKt$acquireTransactionThread$2$1) o1).$init(arg2);
                    ((api.P8.CancellableContinuation$l) o0).d(o1);
                case 1:
                    try {
                        o1 = api.androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2.$allocate();
                        ((api.androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2) o1).$init(o0, arg2);
                        ((api.java.util.concurrent.Executor) arg1).execute(o1);
                    } catch (caught.api.java.util.concurrent.RejectedExecutionException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Unable to acquire a thread to perform the database transaction.";
                    ((api.java.lang.IllegalStateException) arg2).$init(o1, arg1);
                    ((api.P8.CancellableContinuation$l) o0).j(arg2);
                case 4:
                    arg1 = ((api.P8.CancellableContinuationImpl$m) o0).w();
                    arg2 = api.k7.b.d();
                    if (arg1 != arg2) { block = 6; continue; }
                case 5:
                    api.l7.DebugProbes.c(arg3);
                case 6:
                    return arg1;
            }
        }
    }

    /** createTransactionContext(Landroidx/room/RoomDatabase;Lj7/d;)Ljava/lang/Object; */
    public static Object createTransactionContext(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.androidx.room.RoomDatabaseKt$createTransactionContext$1 ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.androidx.room.RoomDatabaseKt$createTransactionContext$1.class);
                    i1 = ((api.androidx.room.RoomDatabaseKt$createTransactionContext$1) o0).label;
                    i2 = -2147483648;
                    i3 = i1 & i2;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i1 = i1 - i2;
                    ((api.androidx.room.RoomDatabaseKt$createTransactionContext$1) o0).label = i1;
                    block = 4; continue;
                case 3:
                    o0 = api.androidx.room.RoomDatabaseKt$createTransactionContext$1.$allocate();
                    ((api.androidx.room.RoomDatabaseKt$createTransactionContext$1) o0).$init(arg2);
                case 4:
                    arg2 = ((api.androidx.room.RoomDatabaseKt$createTransactionContext$1) o0).result;
                    o1 = api.k7.b.d();
                    i2 = ((api.androidx.room.RoomDatabaseKt$createTransactionContext$1) o0).label;
                    i3 = 1;
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    arg1 = ((api.androidx.room.RoomDatabaseKt$createTransactionContext$1) o0).L$1;
                    arg1 = bridge.Runtime.cast(arg1, api.P8.CompletableJob.class);
                    o0 = ((api.androidx.room.RoomDatabaseKt$createTransactionContext$1) o0).L$0;
                    o0 = bridge.Runtime.cast(o0, api.androidx.room.RoomDatabase.class);
                    api.e7.Result$p.b(arg2);
                    block = 13; continue;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 8:
                    api.e7.Result$p.b(arg2);
                    iA1 = 0;
                    arg2 = null;
                    arg2 = api.P8.r0.b(arg2, i3, arg2);
                    o2 = ((api.j7.Continuation$d) o0).getContext();
                    o4 = api.P8.Job$n0.d;
                    o2 = ((api.j7.CoroutineContext) o2).get(o4);
                    o2 = bridge.Runtime.cast(o2, api.P8.Job$n0.class);
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o4 = api.androidx.room.RoomDatabaseKt$createTransactionContext$2.$allocate();
                    ((api.androidx.room.RoomDatabaseKt$createTransactionContext$2) o4).$init(arg2);
                    ((api.P8.Job$n0) o2).X(o4);
                case 10:
                    o2 = ((api.androidx.room.RoomDatabase) arg1).getTransactionExecutor();
                    ((api.androidx.room.RoomDatabaseKt$createTransactionContext$1) o0).L$0 = arg1;
                    ((api.androidx.room.RoomDatabaseKt$createTransactionContext$1) o0).L$1 = arg2;
                    ((api.androidx.room.RoomDatabaseKt$createTransactionContext$1) o0).label = i3;
                    o0 = api.androidx.room.RoomDatabaseKt.acquireTransactionThread(o2, arg2, o0);
                    if (o0 != o1) { block = 12; continue; }
                case 11:
                    return o1;
                case 12:
                    o5 = o0;
                    o0 = arg1;
                    arg1 = arg2;
                    arg2 = o5;
                case 13:
                    arg2 = bridge.Runtime.cast(arg2, api.j7.ContinuationInterceptor.class);
                    o1 = api.androidx.room.TransactionElement.$allocate();
                    ((api.androidx.room.TransactionElement) o1).$init(arg1, arg2);
                    o0 = ((api.androidx.room.RoomDatabase) o0).getSuspendingTransactionId();
                    iA0 = api.java.lang.System.identityHashCode(arg1);
                    arg1 = api.l7.b.b(iA0);
                    arg1 = api.P8.ThreadContextElement$H0.a(o0, arg1);
                    arg2 = ((api.j7.CoroutineContext) arg2).plus(o1);
                    arg1 = ((api.j7.CoroutineContext) arg2).plus(arg1);
                    return arg1;
            }
        }
    }

    /** withTransaction(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lj7/d;)Ljava/lang/Object; */
    public static Object withTransaction(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg3 instanceof api.androidx.room.RoomDatabaseKt$withTransaction$1 ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg3;
                    o0 = bridge.Runtime.cast(o0, api.androidx.room.RoomDatabaseKt$withTransaction$1.class);
                    i1 = ((api.androidx.room.RoomDatabaseKt$withTransaction$1) o0).label;
                    i2 = -2147483648;
                    i3 = i1 & i2;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i1 = i1 - i2;
                    ((api.androidx.room.RoomDatabaseKt$withTransaction$1) o0).label = i1;
                    block = 4; continue;
                case 3:
                    o0 = api.androidx.room.RoomDatabaseKt$withTransaction$1.$allocate();
                    ((api.androidx.room.RoomDatabaseKt$withTransaction$1) o0).$init(arg3);
                case 4:
                    arg3 = ((api.androidx.room.RoomDatabaseKt$withTransaction$1) o0).result;
                    o1 = api.k7.b.d();
                    i2 = ((api.androidx.room.RoomDatabaseKt$withTransaction$1) o0).label;
                    i3 = 2;
                    i4 = 1;
                    if (i2 == 0) { block = 10; continue; }
                case 5:
                    if (i2 == i4) { block = 9; continue; }
                case 6:
                    if (i2 != i3) { block = 8; continue; }
                case 7:
                    api.e7.Result$p.b(arg3);
                    block = 18; continue;
                case 8:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = ((api.androidx.room.RoomDatabaseKt$withTransaction$1) o0).L$1;
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.kotlin.jvm.functions.Function1.class);
                    arg1 = ((api.androidx.room.RoomDatabaseKt$withTransaction$1) o0).L$0;
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.room.RoomDatabase.class);
                    api.e7.Result$p.b(arg3);
                    block = 15; continue;
                case 10:
                    api.e7.Result$p.b(arg3);
                    arg3 = ((api.j7.Continuation$d) o0).getContext();
                    o2 = api.androidx.room.TransactionElement.Key;
                    arg3 = ((api.j7.CoroutineContext) arg3).get(o2);
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.room.TransactionElement.class);
                    if (arg3 == null) { block = 13; continue; }
                case 11:
                    arg3 = ((api.androidx.room.TransactionElement) arg3).getTransactionDispatcher$room_ktx_release();
                    if (arg3 == null) { block = 13; continue; }
                case 12:
                    block = 16; continue;
                case 13:
                    ((api.androidx.room.RoomDatabaseKt$withTransaction$1) o0).L$0 = arg1;
                    ((api.androidx.room.RoomDatabaseKt$withTransaction$1) o0).L$1 = arg2;
                    ((api.androidx.room.RoomDatabaseKt$withTransaction$1) o0).label = i4;
                    arg3 = api.androidx.room.RoomDatabaseKt.createTransactionContext(arg1, o0);
                    if (arg3 != o1) { block = 15; continue; }
                case 14:
                    return o1;
                case 15:
                    arg3 = bridge.Runtime.cast(arg3, api.j7.CoroutineContext.class);
                case 16:
                    o2 = api.androidx.room.RoomDatabaseKt$withTransaction$2.$allocate();
                    i4 = 0;
                    o4 = null;
                    ((api.androidx.room.RoomDatabaseKt$withTransaction$2) o2).$init(arg1, arg2, o4);
                    ((api.androidx.room.RoomDatabaseKt$withTransaction$1) o0).L$0 = o4;
                    ((api.androidx.room.RoomDatabaseKt$withTransaction$1) o0).L$1 = o4;
                    ((api.androidx.room.RoomDatabaseKt$withTransaction$1) o0).label = i3;
                    arg3 = api.P8.g.e(arg3, o2, o0);
                    if (arg3 != o1) { block = 18; continue; }
                case 17:
                    return o1;
                case 18:
                    return arg3;
            }
        }
    }
}
