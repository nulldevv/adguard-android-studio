package androidx.room;

/** CoroutinesRoom.kt */
public final class CoroutinesRoomKt {
    private CoroutinesRoomKt() {}

    public static final X7.D getQueryDispatcher(androidx.room.RoomDatabase roomDatabase) {
        kotlin.jvm.internal.p.f((Object) roomDatabase, "<this>");
        java.util.Map map = roomDatabase.getBackingFieldMap();
        Object object = map.get((Object) "QueryDispatcher");
        if (object != null) {
            kotlin.jvm.internal.p.d(object, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            return (X7.D) object;
        }
        java.util.concurrent.Executor executor = roomDatabase.getQueryExecutor();
        X7.D item = X7.f0.a(executor);
        map.put((Object) "QueryDispatcher", (Object) item);
        kotlin.jvm.internal.p.d((Object) item, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return item;
    }

    public static final X7.D getTransactionDispatcher(androidx.room.RoomDatabase roomDatabase) {
        kotlin.jvm.internal.p.f((Object) roomDatabase, "<this>");
        java.util.Map map = roomDatabase.getBackingFieldMap();
        Object object = map.get((Object) "TransactionDispatcher");
        if (object != null) {
            kotlin.jvm.internal.p.d(object, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            return (X7.D) object;
        }
        java.util.concurrent.Executor executor = roomDatabase.getTransactionExecutor();
        X7.D item = X7.f0.a(executor);
        map.put((Object) "TransactionDispatcher", (Object) item);
        kotlin.jvm.internal.p.d((Object) item, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return item;
    }
}
