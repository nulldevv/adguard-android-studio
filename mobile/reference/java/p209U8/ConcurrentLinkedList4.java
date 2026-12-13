package p209U8;

import androidx.concurrent.futures.C3056a;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p209U8.ConcurrentLinkedList4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: U8.e, reason: use source file name */
/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fR\u0013\u0010\u0012\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\u0003\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u0004\u0018\u00018\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001e\u001a\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011R\u0013\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001f8\u0002X\u0082\u0004R\u0013\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001f8\u0002X\u0082\u0004¨\u0006\""}, m34209d2 = {"LU8/e;", "N", "", "prev", "<init>", "(LU8/e;)V", "value", "", "l", "(LU8/e;)Z", "Le7/E;", "b", "()V", "j", "()Z", "k", "e", "()LU8/e;", "next", IntegerTokenConverter.CONVERTER_KEY, "isTail", "g", "h", "isRemoved", "f", "()Ljava/lang/Object;", "nextOrClosed", "c", "aliveSegmentLeft", DateTokenConverter.CONVERTER_KEY, "aliveSegmentRight", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class ConcurrentLinkedList4<N extends ConcurrentLinkedList4<N>> {

    /* JADX INFO: renamed from: e */
    public static final AtomicReferenceFieldUpdater f10509e = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedList4.class, Object.class, "_next");

    /* JADX INFO: renamed from: i */
    public static final AtomicReferenceFieldUpdater f10510i = AtomicReferenceFieldUpdater.newUpdater(ConcurrentLinkedList4.class, Object.class, "_prev");
    private volatile Object _next;
    private volatile Object _prev;

    public ConcurrentLinkedList4(N n10) {
        this._prev = n10;
    }

    /* JADX INFO: renamed from: b */
    public final void m11942b() {
        f10510i.lazySet(this, null);
    }

    /* JADX INFO: renamed from: c */
    public final N m11943c() {
        N n10 = (N) m11947g();
        while (n10 != null && n10.mo11888h()) {
            n10 = (N) f10510i.get(n10);
        }
        return n10;
    }

    /* JADX INFO: renamed from: d */
    public final N m11944d() {
        ConcurrentLinkedList4 concurrentLinkedList4M11945e;
        N n10 = (N) m11945e();
        Intrinsics3.m34264d(n10);
        while (n10.mo11888h() && (concurrentLinkedList4M11945e = n10.m11945e()) != null) {
            n10 = (N) concurrentLinkedList4M11945e;
        }
        return n10;
    }

    /* JADX INFO: renamed from: e */
    public final N m11945e() {
        Object objM11946f = m11946f();
        if (objM11946f == ConcurrentLinkedList3.f10508a) {
            return null;
        }
        return (N) objM11946f;
    }

    /* JADX INFO: renamed from: f */
    public final Object m11946f() {
        return f10509e.get(this);
    }

    /* JADX INFO: renamed from: g */
    public final N m11947g() {
        return (N) f10510i.get(this);
    }

    /* JADX INFO: renamed from: h */
    public abstract boolean mo11888h();

    /* JADX INFO: renamed from: i */
    public final boolean m11948i() {
        return m11945e() == null;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m11949j() {
        return C3056a.m14866a(f10509e, this, null, ConcurrentLinkedList3.f10508a);
    }

    /* JADX INFO: renamed from: k */
    public final void m11950k() {
        Object obj;
        if (m11948i()) {
            return;
        }
        while (true) {
            ConcurrentLinkedList4 concurrentLinkedList4M11943c = m11943c();
            ConcurrentLinkedList4 concurrentLinkedList4M11944d = m11944d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f10510i;
            do {
                obj = atomicReferenceFieldUpdater.get(concurrentLinkedList4M11944d);
            } while (!C3056a.m14866a(atomicReferenceFieldUpdater, concurrentLinkedList4M11944d, obj, ((ConcurrentLinkedList4) obj) == null ? null : concurrentLinkedList4M11943c));
            if (concurrentLinkedList4M11943c != null) {
                f10509e.set(concurrentLinkedList4M11943c, concurrentLinkedList4M11944d);
            }
            if (!concurrentLinkedList4M11944d.mo11888h() || concurrentLinkedList4M11944d.m11948i()) {
                if (concurrentLinkedList4M11943c == null || !concurrentLinkedList4M11943c.mo11888h()) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m11951l(N value) {
        return C3056a.m14866a(f10509e, this, null, value);
    }
}
