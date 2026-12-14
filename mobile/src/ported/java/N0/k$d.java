package N0;

/** PlusState.kt */
public final class k$d implements N0.k {
    public static final N0.k$d e;

    static {
        N0.k$d item = new N0.k$d();
        e = item;
    }

    public k$d() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof N0.k$d;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x5675045;
    }

    public void serialize(c4.b item) {
        N0.k$h.a((N0.k) this, item);
    }

    public String toString() {
        return "CachedFree";
    }
}
