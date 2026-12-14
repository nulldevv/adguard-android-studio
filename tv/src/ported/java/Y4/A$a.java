package Y4;

/** ChaCha20Poly1305Parameters.java */
public final class A$a {
    public static final Y4.A$a b;
    public static final Y4.A$a c;
    public static final Y4.A$a d;
    public final String a;

    static {
        Y4.A$a item = new Y4.A$a("TINK");
        b = item;
        Y4.A$a item2 = new Y4.A$a("CRUNCHY");
        c = item2;
        Y4.A$a item3 = new Y4.A$a("NO_PREFIX");
        d = item3;
    }

    public A$a(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
