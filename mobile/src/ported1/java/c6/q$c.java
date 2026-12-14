package c6;

/** AesGcmParameters.java */
public final class q$c {
    public static final c6.q$c b;
    public static final c6.q$c c;
    public static final c6.q$c d;
    public final String a;

    static {
        c6.q$c item = new c6.q$c("TINK");
        b = item;
        c6.q$c item2 = new c6.q$c("CRUNCHY");
        c = item2;
        c6.q$c item3 = new c6.q$c("NO_PREFIX");
        d = item3;
    }

    public q$c(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
