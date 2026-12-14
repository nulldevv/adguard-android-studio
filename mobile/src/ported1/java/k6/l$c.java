package k6;

/** HmacParameters.java */
public final class l$c {
    public static final k6.l$c b;
    public static final k6.l$c c;
    public static final k6.l$c d;
    public static final k6.l$c e;
    public static final k6.l$c f;
    public final String a;

    static {
        k6.l$c item = new k6.l$c("SHA1");
        b = item;
        k6.l$c item2 = new k6.l$c("SHA224");
        c = item2;
        k6.l$c item3 = new k6.l$c("SHA256");
        d = item3;
        k6.l$c item4 = new k6.l$c("SHA384");
        e = item4;
        k6.l$c item5 = new k6.l$c("SHA512");
        f = item5;
    }

    public l$c(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
