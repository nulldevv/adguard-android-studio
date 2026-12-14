package a5;

/** WidthStrategy.kt */
public final class k$b implements a5.k {
    public static final a5.k$b a;

    static {
        a5.k$b item = new a5.k$b();
        a = item;
    }

    public k$b() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof a5.k$b;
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
