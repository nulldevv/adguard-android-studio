package Y4;

/** XChaCha20Poly1305Parameters.java */
public final class I$a {
    public static final Y4.I$a b;
    public static final Y4.I$a c;
    public static final Y4.I$a d;
    public final String a;

    static {
        Y4.I$a item = new Y4.I$a("TINK");
        b = item;
        Y4.I$a item2 = new Y4.I$a("CRUNCHY");
        c = item2;
        Y4.I$a item3 = new Y4.I$a("NO_PREFIX");
        d = item3;
    }

    public I$a(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
