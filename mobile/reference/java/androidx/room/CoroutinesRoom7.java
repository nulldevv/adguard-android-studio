package androidx.room;

import androidx.annotation.RestrictTo;
import java.util.Map;
import p159P8.CoroutineDispatcher;
import p159P8.Executors4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.room.CoroutinesRoomKt, reason: use source file name */
/* JADX INFO: compiled from: CoroutinesRoom.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0003¨\u0006\u0006"}, m34209d2 = {"Landroidx/room/RoomDatabase;", "LP8/D;", "getQueryDispatcher", "(Landroidx/room/RoomDatabase;)LP8/D;", "getTransactionDispatcher", "transactionDispatcher", "room-ktx_release"}, m34210k = 2, m34211mv = {1, 7, 1})
public final class CoroutinesRoom7 {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final CoroutineDispatcher getQueryDispatcher(RoomDatabase roomDatabase) {
        Intrinsics3.m34267g(roomDatabase, "<this>");
        Map<String, Object> backingFieldMap = roomDatabase.getBackingFieldMap();
        Object objM9950a = backingFieldMap.get("QueryDispatcher");
        if (objM9950a == null) {
            objM9950a = Executors4.m9950a(roomDatabase.getQueryExecutor());
            backingFieldMap.put("QueryDispatcher", objM9950a);
        }
        Intrinsics3.m34265e(objM9950a, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return (CoroutineDispatcher) objM9950a;
    }

    public static final CoroutineDispatcher getTransactionDispatcher(RoomDatabase roomDatabase) {
        Intrinsics3.m34267g(roomDatabase, "<this>");
        Map<String, Object> backingFieldMap = roomDatabase.getBackingFieldMap();
        Object objM9950a = backingFieldMap.get("TransactionDispatcher");
        if (objM9950a == null) {
            objM9950a = Executors4.m9950a(roomDatabase.getTransactionExecutor());
            backingFieldMap.put("TransactionDispatcher", objM9950a);
        }
        Intrinsics3.m34265e(objM9950a, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
        return (CoroutineDispatcher) objM9950a;
    }
}
