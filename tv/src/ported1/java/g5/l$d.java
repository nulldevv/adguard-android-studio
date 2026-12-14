package g5;

/** HmacParameters.java */
public final class l$d {
    public static final g5.l$d b;
    public static final g5.l$d c;
    public static final g5.l$d d;
    public static final g5.l$d e;
    public final String a;

    static {
        g5.l$d item = new g5.l$d("TINK");
        b = item;
        g5.l$d item2 = new g5.l$d("CRUNCHY");
        c = item2;
        g5.l$d item3 = new g5.l$d("LEGACY");
        d = item3;
        g5.l$d item4 = new g5.l$d("NO_PREFIX");
        e = item4;
    }

    public l$d(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
