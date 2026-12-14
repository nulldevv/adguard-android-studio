package L2;

/** AutomaticDnsViewModel.kt */
public final class a$e$b implements L2.a$e {
    public static final L2.a$e$b a;

    static {
        L2.a$e$b item = new L2.a$e$b();
        a = item;
    }

    public a$e$b() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L2.a$e$b;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x64b3af53;
    }

    public String toString() {
        return "SystemResolver";
    }
}
