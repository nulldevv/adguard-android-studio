package H0;

/** PlusState.kt */
public final class i$a implements H0.i {
    public static final H0.i$a e;

    static {
        H0.i$a item = new H0.i$a();
        e = item;
    }

    public i$a() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.i$a;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x5075ae2c;
    }

    public void serialize(f3.b item) {
        H0.i$h.a((H0.i) this, item);
    }

    public String toString() {
        return "BlockedApp";
    }
}
