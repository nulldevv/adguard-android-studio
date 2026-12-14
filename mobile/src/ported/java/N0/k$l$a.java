package N0;

/** PlusState.kt */
public final class k$l$a implements N0.k$l {
    public static final N0.k$l$a e;

    static {
        N0.k$l$a item = new N0.k$l$a();
        e = item;
    }

    public k$l$a() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof N0.k$l$a;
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

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        N0.k$l$a$a item = N0.k$l$a$a.e;
        view.b("lifetime", (kotlin.jvm.functions.Function1) item);
    }

    public String toString() {
        return "Lifetime";
    }
}
