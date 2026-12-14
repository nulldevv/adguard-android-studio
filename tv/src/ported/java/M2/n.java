package M2;

/** EventUserAgent.kt */
public final class n implements a3.b {
    public static final M2.n$a j;
    public final M2.o e;
    public final M2.p i;

    static {
        M2.n$a item = new M2.n$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public n(M2.o item, M2.p os) {
        kotlin.jvm.internal.p.f((Object) os, "os");
        this.e = item;
        this.i = os;
    }

    public final M2.o a() {
        return this.e;
    }

    public final M2.p b() {
        return this.i;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        M2.o item = this.e;
        if (item == null) {
            M2.p item2 = this.i;
            view.n("os", (a3.b) item2);
            return;
        }
        view.n("device", (a3.b) item);
        M2.p item3 = this.i;
        view.n("os", (a3.b) item3);
    }
}
