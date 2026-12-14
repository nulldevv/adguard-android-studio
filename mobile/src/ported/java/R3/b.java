package R3;

/** LegacyHttpDataUsageMonitor.kt */
public final class b implements Q3.d {
    public final java.util.concurrent.CopyOnWriteArrayList a;

    public b() {
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = new java.util.concurrent.CopyOnWriteArrayList();
        this.a = copyOnWriteArrayList;
        P3.l$a item = P3.l.a;
        R3.b$a item2 = new R3.b$a(this);
        item.a((P3.l$b) item2);
    }

    public static final java.util.concurrent.CopyOnWriteArrayList b(R3.b item) {
        return item.a;
    }

    public void a(Q3.c listener) {
        kotlin.jvm.internal.p.g((Object) listener, "listener");
        java.util.concurrent.CopyOnWriteArrayList copyOnWriteArrayList = this.a;
        copyOnWriteArrayList.addIfAbsent((Object) listener);
    }
}
