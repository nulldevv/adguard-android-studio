package androidx.room;

import androidx.annotation.RestrictTo;
import ch.qos.logback.core.joran.action.Action;
import com.adguard.dnslibs.BuildConfig;
import java.util.concurrent.atomic.AtomicInteger;
import p159P8.Job3;
import p378j7.ContinuationInterceptor;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.room.TransactionElement, reason: use source file name */
/* JADX INFO: compiled from: RoomDatabaseExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00000\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m34209d2 = {"Landroidx/room/TransactionElement;", "Lj7/g$b;", "LP8/n0;", "transactionThreadControlJob", "Lj7/e;", "transactionDispatcher", "<init>", "(LP8/n0;Lj7/e;)V", "Le7/E;", "acquire", "()V", BuildConfig.BUILD_TYPE, "LP8/n0;", "Lj7/e;", "getTransactionDispatcher$room_ktx_release", "()Lj7/e;", "Ljava/util/concurrent/atomic/AtomicInteger;", "referenceCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "Lj7/g$c;", "getKey", "()Lj7/g$c;", Action.KEY_ATTRIBUTE, "Key", "room-ktx_release"}, m34210k = 1, m34211mv = {1, 7, 1})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class RoomDatabaseExt4 implements CoroutineContext4.b {

    /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AtomicInteger referenceCount;
    private final ContinuationInterceptor transactionDispatcher;
    private final Job3 transactionThreadControlJob;

    /* JADX INFO: renamed from: androidx.room.TransactionElement$Key, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RoomDatabaseExt.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/room/TransactionElement$Key;", "Lj7/g$c;", "Landroidx/room/TransactionElement;", "<init>", "()V", "room-ktx_release"}, m34210k = 1, m34211mv = {1, 7, 1})
    public static final class Companion implements CoroutineContext4.c<RoomDatabaseExt4> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public RoomDatabaseExt4(Job3 transactionThreadControlJob, ContinuationInterceptor transactionDispatcher) {
        Intrinsics3.m34267g(transactionThreadControlJob, "transactionThreadControlJob");
        Intrinsics3.m34267g(transactionDispatcher, "transactionDispatcher");
        this.transactionThreadControlJob = transactionThreadControlJob;
        this.transactionDispatcher = transactionDispatcher;
        this.referenceCount = new AtomicInteger(0);
    }

    public final void acquire() {
        this.referenceCount.incrementAndGet();
    }

    @Override // p378j7.CoroutineContext4
    public <R> R fold(R r10, Function2<? super R, ? super CoroutineContext4.b, ? extends R> function2) {
        return (R) CoroutineContext4.b.a.m33166a(this, r10, function2);
    }

    @Override // p378j7.CoroutineContext4.b, p378j7.CoroutineContext4
    public <E extends CoroutineContext4.b> E get(CoroutineContext4.c<E> cVar) {
        return (E) CoroutineContext4.b.a.m33167b(this, cVar);
    }

    @Override // p378j7.CoroutineContext4.b
    public CoroutineContext4.c<RoomDatabaseExt4> getKey() {
        return INSTANCE;
    }

    /* JADX INFO: renamed from: getTransactionDispatcher$room_ktx_release, reason: from getter */
    public final ContinuationInterceptor getTransactionDispatcher() {
        return this.transactionDispatcher;
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 minusKey(CoroutineContext4.c<?> cVar) {
        return CoroutineContext4.b.a.m33168c(this, cVar);
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 plus(CoroutineContext4 coroutineContext4) {
        return CoroutineContext4.b.a.m33169d(this, coroutineContext4);
    }

    public final void release() {
        int iDecrementAndGet = this.referenceCount.decrementAndGet();
        if (iDecrementAndGet < 0) {
            throw new IllegalStateException("Transaction was never started or was already released.");
        }
        if (iDecrementAndGet == 0) {
            Job3.a.m10002a(this.transactionThreadControlJob, null, 1, null);
        }
    }
}
