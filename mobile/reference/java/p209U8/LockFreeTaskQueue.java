package p209U8;

import androidx.concurrent.futures.C3056a;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: U8.r, reason: use source file name */
/* JADX INFO: compiled from: LockFreeTaskQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R!\u0010\u0016\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00000\u0014j\b\u0012\u0004\u0012\u00028\u0000`\u00150\u00138\u0002X\u0082\u0004¨\u0006\u0017"}, m34209d2 = {"LU8/r;", "", "E", "", "singleConsumer", "<init>", "(Z)V", "Le7/E;", "b", "()V", "element", "a", "(Ljava/lang/Object;)Z", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Object;", "", "c", "()I", "size", "Lkotlinx/atomicfu/AtomicRef;", "LU8/s;", "Lkotlinx/coroutines/internal/Core;", "_cur", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public class LockFreeTaskQueue<E> {

    /* JADX INFO: renamed from: a */
    public static final AtomicReferenceFieldUpdater f10535a = AtomicReferenceFieldUpdater.newUpdater(LockFreeTaskQueue.class, Object.class, "_cur");
    private volatile Object _cur;

    public LockFreeTaskQueue(boolean z9) {
        this._cur = new LockFreeTaskQueue2(8, z9);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11992a(E element) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10535a;
        while (true) {
            LockFreeTaskQueue2 lockFreeTaskQueue2 = (LockFreeTaskQueue2) atomicReferenceFieldUpdater.get(this);
            int iM11996a = lockFreeTaskQueue2.m11996a(element);
            if (iM11996a == 0) {
                return true;
            }
            if (iM11996a == 1) {
                C3056a.m14866a(f10535a, this, lockFreeTaskQueue2, lockFreeTaskQueue2.m12004i());
            } else if (iM11996a == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11993b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10535a;
        while (true) {
            LockFreeTaskQueue2 lockFreeTaskQueue2 = (LockFreeTaskQueue2) atomicReferenceFieldUpdater.get(this);
            if (lockFreeTaskQueue2.m11999d()) {
                return;
            } else {
                C3056a.m14866a(f10535a, this, lockFreeTaskQueue2, lockFreeTaskQueue2.m12004i());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m11994c() {
        return ((LockFreeTaskQueue2) f10535a.get(this)).m12001f();
    }

    /* JADX INFO: renamed from: d */
    public final E m11995d() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10535a;
        while (true) {
            LockFreeTaskQueue2 lockFreeTaskQueue2 = (LockFreeTaskQueue2) atomicReferenceFieldUpdater.get(this);
            E e10 = (E) lockFreeTaskQueue2.m12005j();
            if (e10 != LockFreeTaskQueue2.f10539h) {
                return e10;
            }
            C3056a.m14866a(f10535a, this, lockFreeTaskQueue2, lockFreeTaskQueue2.m12004i());
        }
    }
}
