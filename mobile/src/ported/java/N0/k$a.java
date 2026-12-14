package N0;

/** PlusState.kt */
public final class k$a implements N0.k {
    public static final N0.k$a e;

    static {
        N0.k$a item = new N0.k$a();
        e = item;
    }

    public k$a() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof N0.k$a;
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

    public void serialize(c4.b item) {
        N0.k$h.a((N0.k) this, item);
    }

    public String toString() {
        return "BlockedApp";
    }
}
