package p159P8;

import androidx.core.location.LocationRequestCompat;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p209U8.LimitedDispatcher2;
import p334f7.ArrayDeque;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.X */
/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0019\u0010\u000e\u001a\u00020\r2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010$\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0006R\u0011\u0010(\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b'\u0010\tR\u0011\u0010*\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b)\u0010\t¨\u0006+"}, m34209d2 = {"LP8/X;", "LP8/D;", "<init>", "()V", "", "V0", "()J", "", "W0", "()Z", "X0", "LP8/P;", "task", "Le7/E;", "P0", "(LP8/P;)V", "unconfined", "R0", "(Z)V", "N", "", "parallelism", "limitedParallelism", "(I)LP8/D;", "shutdown", "I0", "(Z)J", "e", "J", "useCount", IntegerTokenConverter.CONVERTER_KEY, "Z", "shared", "Lf7/h;", "j", "Lf7/h;", "unconfinedQueue", "Q0", "nextTime", "T0", "isUnconfinedLoopActive", "U0", "isUnconfinedQueueEmpty", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class AbstractC1733X extends CoroutineDispatcher {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long useCount;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean shared;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public ArrayDeque<DispatchedTask<?>> unconfinedQueue;

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m9892E0(AbstractC1733X abstractC1733X, boolean z9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z9 = false;
        }
        abstractC1733X.m9895N(z9);
    }

    /* JADX INFO: renamed from: S0 */
    public static /* synthetic */ void m9893S0(AbstractC1733X abstractC1733X, boolean z9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z9 = false;
        }
        abstractC1733X.m9898R0(z9);
    }

    /* JADX INFO: renamed from: I0 */
    public final long m9894I0(boolean unconfined) {
        return unconfined ? 4294967296L : 1L;
    }

    /* JADX INFO: renamed from: N */
    public final void m9895N(boolean unconfined) {
        long jM9894I0 = this.useCount - m9894I0(unconfined);
        this.useCount = jM9894I0;
        if (jM9894I0 <= 0 && this.shared) {
            shutdown();
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final void m9896P0(DispatchedTask<?> task) {
        ArrayDeque<DispatchedTask<?>> arrayDeque = this.unconfinedQueue;
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque<>();
            this.unconfinedQueue = arrayDeque;
        }
        arrayDeque.addLast(task);
    }

    /* JADX INFO: renamed from: Q0 */
    public long mo9897Q0() {
        ArrayDeque<DispatchedTask<?>> arrayDeque = this.unconfinedQueue;
        if (arrayDeque == null || arrayDeque.isEmpty()) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: R0 */
    public final void m9898R0(boolean unconfined) {
        this.useCount += m9894I0(unconfined);
        if (unconfined) {
            return;
        }
        this.shared = true;
    }

    /* JADX INFO: renamed from: T0 */
    public final boolean m9899T0() {
        return this.useCount >= m9894I0(true);
    }

    /* JADX INFO: renamed from: U0 */
    public final boolean m9900U0() {
        ArrayDeque<DispatchedTask<?>> arrayDeque = this.unconfinedQueue;
        if (arrayDeque != null) {
            return arrayDeque.isEmpty();
        }
        return true;
    }

    /* JADX INFO: renamed from: V0 */
    public long mo9901V0() {
        if (m9902W0()) {
            return 0L;
        }
        return LocationRequestCompat.PASSIVE_INTERVAL;
    }

    /* JADX INFO: renamed from: W0 */
    public final boolean m9902W0() {
        DispatchedTask<?> dispatchedTaskM28361r;
        ArrayDeque<DispatchedTask<?>> arrayDeque = this.unconfinedQueue;
        if (arrayDeque == null || (dispatchedTaskM28361r = arrayDeque.m28361r()) == null) {
            return false;
        }
        dispatchedTaskM28361r.run();
        return true;
    }

    /* JADX INFO: renamed from: X0 */
    public boolean m9903X0() {
        return false;
    }

    @Override // p159P8.CoroutineDispatcher
    public final CoroutineDispatcher limitedParallelism(int parallelism) {
        LimitedDispatcher2.m11974a(parallelism);
        return this;
    }

    public void shutdown() {
    }
}
