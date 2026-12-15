package lowered.androidx.room;

/** CoroutinesRoom.kt (androidx.room.CoroutinesRoom$Companion) */
public final class CoroutinesRoom$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.room.CoroutinesRoom$Companion) self).$init();
        return;
    }

    /** createFlow(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)La8/e; */
    public static Object createFlow(Object self, Object db, int inTransaction, Object tableNames, Object callable) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i6 = 0;
        o0 = "db";
        api.kotlin.jvm.internal.Intrinsics.f(db, o0);
        o0 = "tableNames";
        api.kotlin.jvm.internal.Intrinsics.f(tableNames, o0);
        o0 = "callable";
        api.kotlin.jvm.internal.Intrinsics.f(callable, o0);
        o0 = api.androidx.room.CoroutinesRoom$Companion$createFlow$1.$allocate();
        i6 = 0;
        o6 = null;
        o1 = o0;
        i2 = inTransaction;
        o3 = db;
        o4 = tableNames;
        o5 = callable;
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1) o1).$init(i2, o3, o4, o5, o6);
        db = api.a8.g.g(o0);
        return db;
    }

    /** execute(Landroidx/room/RoomDatabase;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lr6/d;)Ljava/lang/Object; */
    public static Object execute(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA2 = null;
        int i0 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.room.RoomDatabase) arg1).isOpen();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.room.RoomDatabase) arg1).inTransaction();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.util.concurrent.Callable) arg4).call();
                    return arg1;
                case 3:
                    o0 = ((api.r6.Continuation$d) arg5).getContext();
                    o1 = api.androidx.room.TransactionElement.Key;
                    o0 = ((api.r6.CoroutineContext) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.room.TransactionElement.class);
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o0 = ((api.androidx.room.TransactionElement) o0).getTransactionDispatcher$room_ktx_release();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o2 = o0;
                    block = 11; continue;
                case 7:
                    if (arg2 == 0) { block = 10; continue; }
                case 8:
                    arg1 = api.androidx.room.CoroutinesRoomKt.getTransactionDispatcher(arg1);
                case 9:
                    o0 = arg1;
                    block = 6; continue;
                case 10:
                    arg1 = api.androidx.room.CoroutinesRoomKt.getQueryDispatcher(arg1);
                    block = 9; continue;
                case 11:
                    arg1 = api.X7.CancellableContinuationImpl$m.$allocate();
                    oA2 = api.s6.b.c(arg5);
                    i0 = 1;
                    ((api.X7.CancellableContinuationImpl$m) arg1).$init(oA2, i0);
                    ((api.X7.CancellableContinuationImpl$m) arg1).z();
                    o1 = api.X7.CoroutineScope$g0.e;
                    o4 = api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1.$allocate();
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.room.CoroutinesRoom$Companion$execute$4$job$1) o4).$init(arg4, arg1, oA2);
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    oA2 = api.X7.g.b(o1, o2, o3, o4, i5, o6);
                    arg4 = api.androidx.room.CoroutinesRoom$Companion$execute$4$1.$allocate();
                    ((api.androidx.room.CoroutinesRoom$Companion$execute$4$1) arg4).$init(arg3, oA2);
                    ((api.X7.CancellableContinuation$l) arg1).b(arg4);
                    arg1 = ((api.X7.CancellableContinuationImpl$m) arg1).w();
                    oA2 = api.s6.b.d();
                    if (arg1 != oA2) { block = 13; continue; }
                case 12:
                    api.t6.DebugProbes.c(arg5);
                case 13:
                    return arg1;
            }
        }
    }

    /** execute(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lr6/d;)Ljava/lang/Object; */
    public static Object execute2(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.room.RoomDatabase) arg1).isOpen();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.room.RoomDatabase) arg1).inTransaction();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.util.concurrent.Callable) arg3).call();
                    return arg1;
                case 3:
                    o0 = ((api.r6.Continuation$d) arg4).getContext();
                    o1 = api.androidx.room.TransactionElement.Key;
                    o0 = ((api.r6.CoroutineContext) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.room.TransactionElement.class);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.room.TransactionElement) o0).getTransactionDispatcher$room_ktx_release();
                    if (o0 != null) { block = 9; continue; }
                case 5:
                    if (arg2 == 0) { block = 8; continue; }
                case 6:
                    arg1 = api.androidx.room.CoroutinesRoomKt.getTransactionDispatcher(arg1);
                case 7:
                    o0 = arg1;
                    block = 9; continue;
                case 8:
                    arg1 = api.androidx.room.CoroutinesRoomKt.getQueryDispatcher(arg1);
                    block = 7; continue;
                case 9:
                    arg1 = api.androidx.room.CoroutinesRoom$Companion$execute$2.$allocate();
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.room.CoroutinesRoom$Companion$execute$2) arg1).$init(arg3, oA2);
                    arg1 = api.X7.g.e(o0, arg1, arg4);
                    return arg1;
            }
        }
    }
}
