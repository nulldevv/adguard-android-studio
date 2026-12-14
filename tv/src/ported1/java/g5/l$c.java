package g5;

/** HmacParameters.java */
public final class l$c {
    public static final g5.l$c b;
    public static final g5.l$c c;
    public static final g5.l$c d;
    public static final g5.l$c e;
    public static final g5.l$c f;
    public final String a;

    static {
        g5.l$c item = new g5.l$c("SHA1");
        b = item;
        g5.l$c item2 = new g5.l$c("SHA224");
        c = item2;
        g5.l$c item3 = new g5.l$c("SHA256");
        d = item3;
        g5.l$c item4 = new g5.l$c("SHA384");
        e = item4;
        g5.l$c item5 = new g5.l$c("SHA512");
        f = item5;
    }

    public l$c(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
