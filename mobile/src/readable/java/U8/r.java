package U8;

import U8.s;
import androidx.concurrent.futures.a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/** LockFreeTaskQueue.kt */
@kotlin.Metadata(
    d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000\u00a2\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u000f8F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R!\u0010\u0016\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u00000\u0014j\b\u0012\u0004\u0012\u00028\u0000`\u00150\u00138\u0002X\u0082\u0004\u00a8\u0006\u0017"},
    d2 = {"LU8/r;", "", "E", "", "singleConsumer", "<init>", "(Z)V", "Le7/E;", "b", "()V", "element", "a", "(Ljava/lang/Object;)Z", "d", "()Ljava/lang/Object;", "", "c", "()I", "size", "Lkotlinx/atomicfu/AtomicRef;", "LU8/s;", "Lkotlinx/coroutines/internal/Core;", "_cur", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public class r {
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(r.class, Object.class, "_cur");
    private volatile Object _cur;

    public r(boolean bl) {
        this._cur = new s(8, bl);
    }

    public final boolean a(Object object) {
        s s2;
        int n2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        while ((n2 = (s2 = (s)atomicReferenceFieldUpdater.get(this)).a(object)) != 0) {
            if (n2 != 1) {
                if (n2 != 2) continue;
                return false;
            }
            androidx.concurrent.futures.a.a(a, this, s2, s2.i());
        }
        return true;
    }

    public final void b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        s s2;
        while (!(s2 = (s)atomicReferenceFieldUpdater.get(this)).d()) {
            androidx.concurrent.futures.a.a(a, this, s2, s2.i());
        }
        return;
    }

    public final int c() {
        return ((s)a.get(this)).f();
    }

    public final Object d() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        s s2;
        Object object;
        while ((object = (s2 = (s)atomicReferenceFieldUpdater.get(this)).j()) == s.h) {
            androidx.concurrent.futures.a.a(a, this, s2, s2.i());
        }
        return object;
    }
}
