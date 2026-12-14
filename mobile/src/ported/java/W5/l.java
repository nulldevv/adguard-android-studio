package W5;

/** FloatParser.java */
public class l implements W5.N {
    public static final W5.l a;

    static {
        W5.l item = new W5.l();
        a = item;
    }

    public l() {}

    public Object a(X5.c item, float value) {
        Float item2 = this.b(item, value);
        return item2;
    }

    public Float b(X5.c item, float value) {
        float value2 = W5.s.g(item);
        float value3 = (value2 * value);
        return Float.valueOf(value3);
    }
}
