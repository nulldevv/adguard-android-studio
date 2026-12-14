package k6;

/** AesCmacParameters.java */
public final class d$c {
    public static final k6.d$c b;
    public static final k6.d$c c;
    public static final k6.d$c d;
    public static final k6.d$c e;
    public final String a;

    static {
        k6.d$c item = new k6.d$c("TINK");
        b = item;
        k6.d$c item2 = new k6.d$c("CRUNCHY");
        c = item2;
        k6.d$c item3 = new k6.d$c("LEGACY");
        d = item3;
        k6.d$c item4 = new k6.d$c("NO_PREFIX");
        e = item4;
    }

    public d$c(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
