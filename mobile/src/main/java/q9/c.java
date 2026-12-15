package q9;

/** FormattingTuple.java */
public class c {
    public static c d = new c(null);
    public String a;
    public Throwable b;
    public Object[] c;

    public c(String text) {
        this(text, null, null);
    }

    public c(String text, Object[] items, Throwable error) {
        this.a = text;
        this.b = error;
        this.c = items;
    }

    public String a() {
        return this.a;
    }

    public Throwable b() {
        return this.b;
    }
}
