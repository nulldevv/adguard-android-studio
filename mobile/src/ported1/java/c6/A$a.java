package c6;

/** ChaCha20Poly1305Parameters.java */
public final class A$a {
    public static final c6.A$a b;
    public static final c6.A$a c;
    public static final c6.A$a d;
    public final String a;

    static {
        c6.A$a item = new c6.A$a("TINK");
        b = item;
        c6.A$a item2 = new c6.A$a("CRUNCHY");
        c = item2;
        c6.A$a item3 = new c6.A$a("NO_PREFIX");
        d = item3;
    }

    public A$a(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
