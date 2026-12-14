package J3;

/** EventUserAgent.kt */
public final class o implements X3.b {
    public static final J3.o$a j;
    public final J3.p e;
    public final J3.q i;

    static {
        J3.o$a item = new J3.o$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public o(J3.p item, J3.q os) {
        kotlin.jvm.internal.p.g((Object) os, "os");
        this.e = item;
        this.i = os;
    }

    public final J3.p a() {
        return this.e;
    }

    public final J3.q b() {
        return this.i;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        J3.p item = this.e;
        if (item == null) {
            J3.q item2 = this.i;
            view.c("os", (X3.b) item2);
            return;
        }
        view.c("device", (X3.b) item);
        J3.q item3 = this.i;
        view.c("os", (X3.b) item3);
    }
}
