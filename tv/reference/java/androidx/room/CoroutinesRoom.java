package androidx.room;

import android.os.CancellationSignal;
import androidx.annotation.RestrictTo;
import java.util.concurrent.Callable;
import p007A6.JvmPlatformAnnotations;
import p215X7.C1823g;
import p215X7.C1827i;
import p215X7.CancellableContinuationImpl5;
import p215X7.CoroutineScope3;
import p243a8.C2057g;
import p243a8.Flow3;
import p426r6.Continuation;
import p426r6.ContinuationInterceptor;
import p436s6.Intrinsics3;
import p436s6.IntrinsicsJvm;
import p446t6.DebugProbes2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoroutinesRoom.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, m19802d2 = {"Landroidx/room/CoroutinesRoom;", "", "()V", "Companion", "room-ktx_release"}, m19803k = 1, m19804mv = {1, 7, 1}, m19806xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class CoroutinesRoom {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CoroutinesRoom.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0087@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0087@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u000fJG\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m19802d2 = {"Landroidx/room/CoroutinesRoom$Companion;", "", "<init>", "()V", "R", "Landroidx/room/RoomDatabase;", "db", "", "inTransaction", "Ljava/util/concurrent/Callable;", "callable", "execute", "(Landroidx/room/RoomDatabase;ZLjava/util/concurrent/Callable;Lr6/d;)Ljava/lang/Object;", "Landroid/os/CancellationSignal;", "cancellationSignal", "(Landroidx/room/RoomDatabase;ZLandroid/os/CancellationSignal;Ljava/util/concurrent/Callable;Lr6/d;)Ljava/lang/Object;", "", "", "tableNames", "La8/e;", "createFlow", "(Landroidx/room/RoomDatabase;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)La8/e;", "room-ktx_release"}, m19803k = 1, m19804mv = {1, 7, 1})
    public static final class Companion {
        private Companion() {
        }

        @JvmPlatformAnnotations
        public final <R> Flow3<R> createFlow(RoomDatabase db, boolean inTransaction, String[] tableNames, Callable<R> callable) {
            Intrinsics.m19859f(db, "db");
            Intrinsics.m19859f(tableNames, "tableNames");
            Intrinsics.m19859f(callable, "callable");
            return C2057g.m8913g(new CoroutinesRoom2(inTransaction, db, tableNames, callable, null));
        }

        @JvmPlatformAnnotations
        public final <R> Object execute(RoomDatabase roomDatabase, boolean z9, Callable<R> callable, Continuation<? super R> continuation) {
            ContinuationInterceptor transactionDispatcher;
            if (roomDatabase.isOpen() && roomDatabase.inTransaction()) {
                return callable.call();
            }
            RoomDatabaseExt4 roomDatabaseExt4 = (RoomDatabaseExt4) continuation.getContext().get(RoomDatabaseExt4.INSTANCE);
            if (roomDatabaseExt4 == null || (transactionDispatcher = roomDatabaseExt4.getTransactionDispatcher()) == null) {
                transactionDispatcher = z9 ? CoroutinesRoom7.getTransactionDispatcher(roomDatabase) : CoroutinesRoom7.getQueryDispatcher(roomDatabase);
            }
            return C1823g.m7944e(transactionDispatcher, new CoroutinesRoom4(callable, null), continuation);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmPlatformAnnotations
        public final <R> Object execute(RoomDatabase roomDatabase, boolean z9, CancellationSignal cancellationSignal, Callable<R> callable, Continuation<? super R> continuation) {
            ContinuationInterceptor transactionDispatcher;
            if (roomDatabase.isOpen() && roomDatabase.inTransaction()) {
                return callable.call();
            }
            RoomDatabaseExt4 roomDatabaseExt4 = (RoomDatabaseExt4) continuation.getContext().get(RoomDatabaseExt4.INSTANCE);
            if (roomDatabaseExt4 == null || (transactionDispatcher = roomDatabaseExt4.getTransactionDispatcher()) == null) {
                transactionDispatcher = z9 ? CoroutinesRoom7.getTransactionDispatcher(roomDatabase) : CoroutinesRoom7.getQueryDispatcher(roomDatabase);
            }
            ContinuationInterceptor continuationInterceptor = transactionDispatcher;
            CancellableContinuationImpl5 cancellableContinuationImpl5 = new CancellableContinuationImpl5(IntrinsicsJvm.m23915c(continuation), 1);
            cancellableContinuationImpl5.m7984z();
            cancellableContinuationImpl5.mo7950b(new CoroutinesRoom5(cancellationSignal, C1827i.m7948b(CoroutineScope3.f6456e, continuationInterceptor, null, new CoroutinesRoom6(callable, cancellableContinuationImpl5, null), 2, null)));
            Object objM7981w = cancellableContinuationImpl5.m7981w();
            if (objM7981w == Intrinsics3.m23916d()) {
                DebugProbes2.m24795c(continuation);
            }
            return objM7981w;
        }
    }

    private CoroutinesRoom() {
    }

    @JvmPlatformAnnotations
    public static final <R> Flow3<R> createFlow(RoomDatabase roomDatabase, boolean z9, String[] strArr, Callable<R> callable) {
        return INSTANCE.createFlow(roomDatabase, z9, strArr, callable);
    }

    @JvmPlatformAnnotations
    public static final <R> Object execute(RoomDatabase roomDatabase, boolean z9, CancellationSignal cancellationSignal, Callable<R> callable, Continuation<? super R> continuation) {
        return INSTANCE.execute(roomDatabase, z9, cancellationSignal, callable, continuation);
    }

    @JvmPlatformAnnotations
    public static final <R> Object execute(RoomDatabase roomDatabase, boolean z9, Callable<R> callable, Continuation<? super R> continuation) {
        return INSTANCE.execute(roomDatabase, z9, callable, continuation);
    }
}
