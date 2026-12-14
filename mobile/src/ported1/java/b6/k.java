package b6;

/** KeyStatus.java */
public final class k {
    public static final b6.k b;
    public static final b6.k c;
    public static final b6.k d;
    public final String a;

    static {
        b6.k item = new b6.k("ENABLED");
        b = item;
        b6.k item2 = new b6.k("DISABLED");
        c = item2;
        b6.k item3 = new b6.k("DESTROYED");
        d = item3;
    }

    public k(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
