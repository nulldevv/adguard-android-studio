package c6;

/** AesGcmSivParameters.java */
public final class v$c {
    public static final c6.v$c b;
    public static final c6.v$c c;
    public static final c6.v$c d;
    public final String a;

    static {
        c6.v$c item = new c6.v$c("TINK");
        b = item;
        c6.v$c item2 = new c6.v$c("CRUNCHY");
        c = item2;
        c6.v$c item3 = new c6.v$c("NO_PREFIX");
        d = item3;
    }

    public v$c(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
