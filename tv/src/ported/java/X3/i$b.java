package X3;

/** WidthStrategy.kt */
public final class i$b implements X3.i {
    public static final X3.i$b a;

    static {
        X3.i$b item = new X3.i$b();
        a = item;
    }

    public i$b() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof X3.i$b;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x3f17df37;
    }

    public String toString() {
        return "Default";
    }
}
