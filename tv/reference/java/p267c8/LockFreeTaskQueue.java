package p267c8;

import androidx.concurrent.futures.C2335a;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: c8.r, reason: use source file name */
/* JADX INFO: compiled from: LockFreeTaskQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R!\u0010\u0016\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00000\u0014j\b\u0012\u0004\u0012\u00028\u0000`\u00150\u00138\u0002X\u0082\u0004¨\u0006\u0017"}, m19802d2 = {"Lc8/r;", "", "E", "", "singleConsumer", "<init>", "(Z)V", "Lm6/E;", "b", "()V", "element", "a", "(Ljava/lang/Object;)Z", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Object;", "", "c", "()I", "size", "Lkotlinx/atomicfu/AtomicRef;", "Lc8/s;", "Lkotlinx/coroutines/internal/Core;", "_cur", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public class LockFreeTaskQueue<E> {

    /* JADX INFO: renamed from: a */
    public static final AtomicReferenceFieldUpdater f8612a = AtomicReferenceFieldUpdater.newUpdater(LockFreeTaskQueue.class, Object.class, "_cur");
    private volatile Object _cur;

    public LockFreeTaskQueue(boolean z9) {
        this._cur = new LockFreeTaskQueue2(8, z9);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10414a(E element) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8612a;
        while (true) {
            LockFreeTaskQueue2 lockFreeTaskQueue2 = (LockFreeTaskQueue2) atomicReferenceFieldUpdater.get(this);
            int iM10418a = lockFreeTaskQueue2.m10418a(element);
            if (iM10418a == 0) {
                return true;
            }
            if (iM10418a == 1) {
                C2335a.m9216a(f8612a, this, lockFreeTaskQueue2, lockFreeTaskQueue2.m10426i());
            } else if (iM10418a == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10415b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8612a;
        while (true) {
            LockFreeTaskQueue2 lockFreeTaskQueue2 = (LockFreeTaskQueue2) atomicReferenceFieldUpdater.get(this);
            if (lockFreeTaskQueue2.m10421d()) {
                return;
            } else {
                C2335a.m9216a(f8612a, this, lockFreeTaskQueue2, lockFreeTaskQueue2.m10426i());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m10416c() {
        return ((LockFreeTaskQueue2) f8612a.get(this)).m10423f();
    }

    /* JADX INFO: renamed from: d */
    public final E m10417d() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8612a;
        while (true) {
            LockFreeTaskQueue2 lockFreeTaskQueue2 = (LockFreeTaskQueue2) atomicReferenceFieldUpdater.get(this);
            E e9 = (E) lockFreeTaskQueue2.m10427j();
            if (e9 != LockFreeTaskQueue2.f8616h) {
                return e9;
            }
            C2335a.m9216a(f8612a, this, lockFreeTaskQueue2, lockFreeTaskQueue2.m10426i());
        }
    }
}
