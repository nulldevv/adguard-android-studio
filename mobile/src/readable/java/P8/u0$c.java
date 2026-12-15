package P8;

import U8.p;
import U8.q;
import U8.q$a;

/** LockFreeLinkedList.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"},
    d2 = {"P8/u0$c", "LU8/q$a;", "LU8/q;", "Lkotlinx/coroutines/internal/Node;", "affected", "", "f", "(LU8/q;)Ljava/lang/Object;", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public final class u0$c extends q$a {
    public final u0 d;
    public final Object e;

    public u0$c(q value, u0 value2, Object value3) {
        super(value);
        this.d = value2;
        this.e = value3;
    }

    public Object d(Object value) {
        return this.f((q)value);
    }

    public Object f(q affected) {
        Object value;
        if (this.d.S() == this.e) {
            value = null;
        } else {
            value = p.a();
        }

        return value;
    }
}
