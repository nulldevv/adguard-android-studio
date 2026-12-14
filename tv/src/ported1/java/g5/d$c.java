package g5;

/** AesCmacParameters.java */
public final class d$c {
    public static final g5.d$c b;
    public static final g5.d$c c;
    public static final g5.d$c d;
    public static final g5.d$c e;
    public final String a;

    static {
        g5.d$c item = new g5.d$c("TINK");
        b = item;
        g5.d$c item2 = new g5.d$c("CRUNCHY");
        c = item2;
        g5.d$c item3 = new g5.d$c("LEGACY");
        d = item3;
        g5.d$c item4 = new g5.d$c("NO_PREFIX");
        e = item4;
    }

    public d$c(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
