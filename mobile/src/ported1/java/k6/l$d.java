package k6;

/** HmacParameters.java */
public final class l$d {
    public static final k6.l$d b;
    public static final k6.l$d c;
    public static final k6.l$d d;
    public static final k6.l$d e;
    public final String a;

    static {
        k6.l$d item = new k6.l$d("TINK");
        b = item;
        k6.l$d item2 = new k6.l$d("CRUNCHY");
        c = item2;
        k6.l$d item3 = new k6.l$d("LEGACY");
        d = item3;
        k6.l$d item4 = new k6.l$d("NO_PREFIX");
        e = item4;
    }

    public l$d(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
