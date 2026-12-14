package X4;

/** KeyStatus.java */
public final class k {
    public static final X4.k b;
    public static final X4.k c;
    public static final X4.k d;
    public final String a;

    static {
        X4.k item = new X4.k("ENABLED");
        b = item;
        X4.k item2 = new X4.k("DISABLED");
        c = item2;
        X4.k item3 = new X4.k("DESTROYED");
        d = item3;
    }

    public k(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
