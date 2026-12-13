package p267c8;

import androidx.concurrent.futures.C2335a;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p267c8.ConcurrentLinkedList4;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c8.e, reason: use source file name */
/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fR\u0013\u0010\u0012\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\u0003\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u0004\u0018\u00018\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001e\u001a\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011R\u0013\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001f8\u0002X\u0082\u0004R\u0013\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001f8\u0002X\u0082\u0004¨\u0006\""}, m19802d2 = {"Lc8/e;", "N", "", "prev", "<init>", "(Lc8/e;)V", "value", "", "l", "(Lc8/e;)Z", "Lm6/E;", "b", "()V", "j", "()Z", "k", "e", "()Lc8/e;", "next", IntegerTokenConverter.CONVERTER_KEY, "isTail", "g", "h", "isRemoved", "f", "()Ljava/lang/Object;", "nextOrClosed", "c", "aliveSegmentLeft", DateTokenConverter.CONVERTER_KEY, "aliveSegmentRight", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public abstract class ConcurrentLinkedList4<N extends ConcurrentLinkedList4<N>> {

    /* JADX INFO: renamed from: e */
    public static final AtomicReferenceFieldUpdater f8586e = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedList4.class, Object.class, "_next");

    /* JADX INFO: renamed from: i */
    public static final AtomicReferenceFieldUpdater f8587i = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedList4.class, Object.class, "_prev");
    private volatile Object _next;
    private volatile Object _prev;

    public ConcurrentLinkedList4(N n9) {
        this._prev = n9;
    }

    /* JADX INFO: renamed from: b */
    public final void m10364b() {
        f8587i.lazySet(this, null);
    }

    /* JADX INFO: renamed from: c */
    public final N m10365c() {
        N n9 = (N) m10369g();
        while (n9 != null && n9.mo10310h()) {
            n9 = (N) f8587i.get(n9);
        }
        return n9;
    }

    /* JADX INFO: renamed from: d */
    public final N m10366d() {
        ConcurrentLinkedList4 concurrentLinkedList4M10367e;
        N n9 = (N) m10367e();
        Intrinsics.m19856c(n9);
        while (n9.mo10310h() && (concurrentLinkedList4M10367e = n9.m10367e()) != null) {
            n9 = (N) concurrentLinkedList4M10367e;
        }
        return n9;
    }

    /* JADX INFO: renamed from: e */
    public final N m10367e() {
        Object objM10368f = m10368f();
        if (objM10368f == ConcurrentLinkedList3.f8585a) {
            return null;
        }
        return (N) objM10368f;
    }

    /* JADX INFO: renamed from: f */
    public final Object m10368f() {
        return f8586e.get(this);
    }

    /* JADX INFO: renamed from: g */
    public final N m10369g() {
        return (N) f8587i.get(this);
    }

    /* JADX INFO: renamed from: h */
    public abstract boolean mo10310h();

    /* JADX INFO: renamed from: i */
    public final boolean m10370i() {
        return m10367e() == null;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m10371j() {
        return C2335a.m9216a(f8586e, this, null, ConcurrentLinkedList3.f8585a);
    }

    /* JADX INFO: renamed from: k */
    public final void m10372k() {
        Object obj;
        if (m10370i()) {
            return;
        }
        while (true) {
            ConcurrentLinkedList4 concurrentLinkedList4M10365c = m10365c();
            ConcurrentLinkedList4 concurrentLinkedList4M10366d = m10366d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8587i;
            do {
                obj = atomicReferenceFieldUpdater.get(concurrentLinkedList4M10366d);
            } while (!C2335a.m9216a(atomicReferenceFieldUpdater, concurrentLinkedList4M10366d, obj, ((ConcurrentLinkedList4) obj) == null ? null : concurrentLinkedList4M10365c));
            if (concurrentLinkedList4M10365c != null) {
                f8586e.set(concurrentLinkedList4M10365c, concurrentLinkedList4M10366d);
            }
            if (!concurrentLinkedList4M10366d.mo10310h() || concurrentLinkedList4M10366d.m10370i()) {
                if (concurrentLinkedList4M10365c == null || !concurrentLinkedList4M10365c.mo10310h()) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m10373l(N value) {
        return C2335a.m9216a(f8586e, this, null, value);
    }
}
