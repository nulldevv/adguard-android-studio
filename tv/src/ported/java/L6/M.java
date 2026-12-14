package L6;

/** Util.java */
public class M {
    private M() {}

    public static Object a(Class type, String text) {
        Enum item = Enum.valueOf(type, text);
        return item;
    }
}
