package N0;

/** PlusState.kt */
public final class k$l$b implements N0.k$l {
    public static final N0.k$l$b e;

    static {
        N0.k$l$b item = new N0.k$l$b();
        e = item;
    }

    public k$l$b() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof N0.k$l$b;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x208e1bfa;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        N0.k$l$b$a item = N0.k$l$b$a.e;
        view.b("unknown", (kotlin.jvm.functions.Function1) item);
    }

    public String toString() {
        return "Unknown";
    }
}
