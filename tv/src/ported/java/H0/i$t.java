package H0;

/** PlusState.kt */
public final class i$t implements H0.i {
    public static final H0.i$t e;

    static {
        H0.i$t item = new H0.i$t();
        e = item;
    }

    public i$t() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.i$t;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return -1328773613;
    }

    public void serialize(f3.b item) {
        H0.i$h.a((H0.i) this, item);
    }

    public String toString() {
        return "Unknown";
    }
}
