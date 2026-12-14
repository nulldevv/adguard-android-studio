package H0;

/** PlusState.kt */
public final class i$l$a implements H0.i$l {
    public static final H0.i$l$a e;

    static {
        H0.i$l$a item = new H0.i$l$a();
        e = item;
    }

    public i$l$a() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.i$l$a;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x38c6aa19;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        H0.i$l$a$a item = H0.i$l$a$a.e;
        view.a("lifetime", (kotlin.jvm.functions.Function1) item);
    }

    public String toString() {
        return "Lifetime";
    }
}
