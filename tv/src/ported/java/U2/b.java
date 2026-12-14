package U2;

/** LegacyHttpDataUsageMonitor.kt */
public final class b implements T2.d {
    public final java.util.concurrent.CopyOnWriteArrayList a;

    public b() {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = new java.util.concurrent.CopyOnWriteArrayList();
        this.a = copyOnWriteArrayList;
        S2.l$a item = S2.l.a;
        U2.b$a item2 = new U2.b$a(this);
        item.a((S2.l$b) item2);
    }

    public static final java.util.concurrent.CopyOnWriteArrayList b(U2.b item) {
        return item.a;
    }

    public void a(T2.c listener) {
        kotlin.jvm.internal.p.f((Object) listener, "listener");
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.a;
        copyOnWriteArrayList.addIfAbsent((Object) listener);
    }
}
