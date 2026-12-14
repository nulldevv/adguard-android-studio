package Y4;

/** AesGcmParameters.java */
public final class q$c {
    public static final Y4.q$c b;
    public static final Y4.q$c c;
    public static final Y4.q$c d;
    public final String a;

    static {
        Y4.q$c item = new Y4.q$c("TINK");
        b = item;
        Y4.q$c item2 = new Y4.q$c("CRUNCHY");
        c = item2;
        Y4.q$c item3 = new Y4.q$c("NO_PREFIX");
        d = item3;
    }

    public q$c(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
