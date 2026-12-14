package c6;

/** AesEaxParameters.java */
public final class i$c {
    public static final c6.i$c b;
    public static final c6.i$c c;
    public static final c6.i$c d;
    public final String a;

    static {
        c6.i$c item = new c6.i$c("TINK");
        b = item;
        c6.i$c item2 = new c6.i$c("CRUNCHY");
        c = item2;
        c6.i$c item3 = new c6.i$c("NO_PREFIX");
        d = item3;
    }

    public i$c(String text) {
        this.a = text;
    }

    public String toString() {
        return this.a;
    }
}
