package W5;

/** IntegerParser.java */
public class r implements W5.N {
    public static final W5.r a;

    static {
        W5.r item = new W5.r();
        a = item;
    }

    public r() {}

    public Object a(X5.c item, float value) {
        Integer integer = this.b(item, value);
        return integer;
    }

    public Integer b(X5.c item, float value) {
        float value2 = W5.s.g(item);
        float value3 = (value2 * value);
        int value4 = Math.round(value3);
        return Integer.valueOf(value4);
    }
}
