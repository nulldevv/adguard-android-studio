package androidx.room;

import androidx.annotation.RestrictTo;
import java.util.Map;
import p215X7.CoroutineDispatcher;
import p215X7.Executors4;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.room.CoroutinesRoomKt, reason: use source file name */
/* JADX INFO: compiled from: CoroutinesRoom.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003¨\u0006\u0006"}, m19802d2 = {"Landroidx/room/RoomDatabase;", "LX7/D;", "getQueryDispatcher", "(Landroidx/room/RoomDatabase;)LX7/D;", "getTransactionDispatcher", "transactionDispatcher", "room-ktx_release"}, m19803k = 2, m19804mv = {1, 7, 1})
public final class CoroutinesRoom7 {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final CoroutineDispatcher getQueryDispatcher(RoomDatabase roomDatabase) {
        Intrinsics.m19859f(roomDatabase, "<this>");
        Map<String, Object> backingFieldMap = roomDatabase.getBackingFieldMap();
        Object objM7939a = backingFieldMap.get("QueryDispatcher");
        if (objM7939a == null) {
            objM7939a = Executors4.m7939a(roomDatabase.getQueryExecutor());
            backingFieldMap.put("QueryDispatcher", objM7939a);
        }
        Intrinsics.m19857d(objM7939a, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return (CoroutineDispatcher) objM7939a;
    }

    public static final CoroutineDispatcher getTransactionDispatcher(RoomDatabase roomDatabase) {
        Intrinsics.m19859f(roomDatabase, "<this>");
        Map<String, Object> backingFieldMap = roomDatabase.getBackingFieldMap();
        Object objM7939a = backingFieldMap.get("TransactionDispatcher");
        if (objM7939a == null) {
            objM7939a = Executors4.m7939a(roomDatabase.getTransactionExecutor());
            backingFieldMap.put("TransactionDispatcher", objM7939a);
        }
        Intrinsics.m19857d(objM7939a, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return (CoroutineDispatcher) objM7939a;
    }
}
