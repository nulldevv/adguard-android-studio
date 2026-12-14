package Y4;

/** AesGcmSivParameters.java */
public final class v$c {
    public static final Y4.v$c b;
    public static final Y4.v$c c;
    public static final Y4.v$c d;
    public final String a;

    static {
        Y4.v$c item = new Y4.v$c("TINK");
        b = item;
        Y4.v$c item2 = new Y4.v$c("CRUNCHY");
        c = item2;
        Y4.v$c item3 = new Y4.v$c("NO_PREFIX");
        d = item3;
    }

    public v$c(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
