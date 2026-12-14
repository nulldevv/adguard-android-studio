package y;

/** EventUserAgent.kt */
public final class e implements a3.b {
    public static final y.e$a j;
    public final y.f e;
    public final y.g i;

    static {
        y.e$a item = new y.e$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public e(y.f item, y.g os) {
        kotlin.jvm.internal.p.f((Object) os, "os");
        this.e = item;
        this.i = os;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        y.f item = this.e;
        if (item == null) {
            y.g item2 = this.i;
            view.n("os", (a3.b) item2);
            return;
        }
        view.n("device", (a3.b) item);
        y.g item3 = this.i;
        view.n("os", (a3.b) item3);
    }
}
