package Y4;

/** AesEaxParameters.java */
public final class i$c {
    public static final Y4.i$c b;
    public static final Y4.i$c c;
    public static final Y4.i$c d;
    public final String a;

    static {
        Y4.i$c item = new Y4.i$c("TINK");
        b = item;
        Y4.i$c item2 = new Y4.i$c("CRUNCHY");
        c = item2;
        Y4.i$c item3 = new Y4.i$c("NO_PREFIX");
        d = item3;
    }

    public i$c(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
