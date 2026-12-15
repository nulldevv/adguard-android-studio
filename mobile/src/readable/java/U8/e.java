package U8;

import androidx.concurrent.futures.a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.p;

/** ConcurrentLinkedList.kt */
@kotlin.Metadata(
    d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000\u00a2\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007\u00a2\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n\u00a2\u0006\u0004\b\u000f\u0010\fR\u0013\u0010\u0012\u001a\u0004\u0018\u00018\u00008F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\u0003\u001a\u0004\u0018\u00018\u00008F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00078&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u0004\u0018\u00018\u00008BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001e\u001a\u00028\u00008BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011R\u0013\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001f8\u0002X\u0082\u0004R\u0013\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001f8\u0002X\u0082\u0004\u00a8\u0006\""},
    d2 = {"LU8/e;", "N", "", "prev", "<init>", "(LU8/e;)V", "value", "", "l", "(LU8/e;)Z", "Le7/E;", "b", "()V", "j", "()Z", "k", "e", "()LU8/e;", "next", "i", "isTail", "g", "h", "isRemoved", "f", "()Ljava/lang/Object;", "nextOrClosed", "c", "aliveSegmentLeft", "d", "aliveSegmentRight", "Lkotlinx/atomicfu/AtomicRef;", "_next", "_prev", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public abstract class e {
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_next");
    public static final AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_prev");
    private volatile Object _next;
    private volatile Object _prev;

    public e(e prev) {
        this._prev = prev;
    }

    public static final Object a(e value) {
        return value.f();
    }

    public final void b() {
        i.lazySet(this, null);
    }

    public final e c() {
        e value = this.g();

        while (value != null && value.h()) {
            value = (e)i.get(value);
        }

        return value;
    }

    public final e d() {
        e value = this.e();
        p.d(value);

        while (value.h()) {
            e value2 = value.e();
            if (value2 == null) {
                return value;
            }

            value = value2;
        }

        return value;
    }

    public final e e() {
        Object value = a(this);
        return value == d.a() ? null : (e)value;
    }

    public final Object f() {
        return e.get(this);
    }

    public final e g() {
        return (e)i.get(this);
    }

    public abstract boolean h();

    public final boolean i() {
        boolean flag = this.e() == null;

        return flag;
    }

    public final boolean j() {
        return a.a(e, this, null, d.a());
    }

    public final void k() {
        if (!this.i()) {
            e value;
            e value2;
            do {
                value = this.c();
                value2 = this.d();
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;

                e value3;
                Object value4;
                do {
                    value4 = atomicReferenceFieldUpdater.get(value2);
                    if ((e)value4 == null) {
                        value3 = null;
                    } else {
                        value3 = value;
                    }
                } while (!a.a(atomicReferenceFieldUpdater, value2, value4, value3));

                if (value != null) {
                    e.set(value, value2);
                }
            } while (value2.h() && !value2.i() || value != null && value.h());
        }
    }

    public final boolean l(e value) {
        return a.a(e, this, null, value);
    }
}
