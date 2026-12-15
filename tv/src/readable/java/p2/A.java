package p2;

import m6.E;

/** OptionalAtomicHolder.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\b\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\t\u0010\u0007R(\u0010\u0003\u001a\u0004\u0018\u00018\u00002\b\u0010\u0003\u001a\u0004\u0018\u00018\u00008F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0006\u0010\u000b\"\u0004\b\t\u0010\u0005\u00a8\u0006\f"},
    d2 = {"Lp2/A;", "T", "", "value", "<init>", "(Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "_value", "b", "sync", "()Ljava/lang/Object;", "concurrency_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class A {
    public Object a;
    public final Object b;

    public A(Object value) {
        this.a = value;
        this.b = new Object();
    }

    public final Object a() {
        Object value = this.b;
        Object value2;
        synchronized (value) {
            value2 = this.a;
        }

        return value2;
    }

    public final void b(Object value) {
        Object value2 = this.b;
        synchronized (value2) {
            this.a = value;
            value = E.a;
        }
    }
}
