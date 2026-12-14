package H0;

/** PlusState.kt */
public final class i$d implements H0.i {
    public static final H0.i$d e;

    static {
        H0.i$d item = new H0.i$d();
        e = item;
    }

    public i$d() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.i$d;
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

    public void serialize(f3.b item) {
        H0.i$h.a((H0.i) this, item);
    }

    public String toString() {
        return "CachedFree";
    }
}
