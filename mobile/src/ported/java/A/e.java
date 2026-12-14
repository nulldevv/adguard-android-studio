package A;

/** EventUserAgent.kt */
public final class e implements X3.b {
    public static final A.e$a j;
    public final A.f e;
    public final A.g i;

    static {
        A.e$a item = new A.e$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public e(A.f item, A.g os) {
        kotlin.jvm.internal.p.g((Object) os, "os");
        this.e = item;
        this.i = os;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        A.f item = this.e;
        if (item == null) {
            A.g item2 = this.i;
            view.c("os", (X3.b) item2);
            return;
        }
        view.c("device", (X3.b) item);
        A.g item3 = this.i;
        view.c("os", (X3.b) item3);
    }
}
