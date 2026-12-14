package H0;

/** PlusState.kt */
public final class i$l$b implements H0.i$l {
    public static final H0.i$l$b e;

    static {
        H0.i$l$b item = new H0.i$l$b();
        e = item;
    }

    public i$l$b() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.i$l$b;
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

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        H0.i$l$b$a item = H0.i$l$b$a.e;
        view.a("unknown", (kotlin.jvm.functions.Function1) item);
    }

    public String toString() {
        return "Unknown";
    }
}
