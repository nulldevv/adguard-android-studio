package androidx.room;

/** CoroutinesRoom.kt */
public final class CoroutinesRoomKt {
    private CoroutinesRoomKt() {}

    public static final P8.D getQueryDispatcher(androidx.room.RoomDatabase roomDatabase) {
        kotlin.jvm.internal.p.g((Object) roomDatabase, "<this>");
        java.util.Map map = roomDatabase.getBackingFieldMap();
        Object object = map.get((Object) "QueryDispatcher");
        if (object != null) {
            kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            return (P8.D) object;
        }
        java.util.concurrent.Executor executor = roomDatabase.getQueryExecutor();
        P8.D item = P8.f0.a(executor);
        map.put((Object) "QueryDispatcher", (Object) item);
        kotlin.jvm.internal.p.e((Object) item, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return item;
    }

    public static final P8.D getTransactionDispatcher(androidx.room.RoomDatabase roomDatabase) {
        kotlin.jvm.internal.p.g((Object) roomDatabase, "<this>");
        java.util.Map map = roomDatabase.getBackingFieldMap();
        Object object = map.get((Object) "TransactionDispatcher");
        if (object != null) {
            kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            return (P8.D) object;
        }
        java.util.concurrent.Executor executor = roomDatabase.getTransactionExecutor();
        P8.D item = P8.f0.a(executor);
        map.put((Object) "TransactionDispatcher", (Object) item);
        kotlin.jvm.internal.p.e((Object) item, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return item;
    }
}
