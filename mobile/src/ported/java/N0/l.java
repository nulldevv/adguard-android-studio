package N0;

/** PlusStateChanged.kt */
public final class l {
    public final N0.k a;
    public final N0.k b;

    public l(N0.k old, N0.k item) {
        kotlin.jvm.internal.p.g((Object) old, "old");
        kotlin.jvm.internal.p.g((Object) item, "new");
        this.a = old;
        this.b = item;
    }

    public final N0.k a() {
        return this.b;
    }

    public final N0.k b() {
        return this.a;
    }
}
