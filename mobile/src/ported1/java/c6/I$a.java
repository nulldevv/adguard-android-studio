package c6;

/** XChaCha20Poly1305Parameters.java */
public final class I$a {
    public static final c6.I$a b;
    public static final c6.I$a c;
    public static final c6.I$a d;
    public final String a;

    static {
        c6.I$a item = new c6.I$a("TINK");
        b = item;
        c6.I$a item2 = new c6.I$a("CRUNCHY");
        c = item2;
        c6.I$a item3 = new c6.I$a("NO_PREFIX");
        d = item3;
    }

    public I$a(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
