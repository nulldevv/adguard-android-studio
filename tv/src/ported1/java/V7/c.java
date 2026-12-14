package V7;

/** Char.kt */
public class c extends V7.b {
    public c() {
        super();
    }

    public static final boolean d(char value, char value2, boolean flag) {
        if ((int) value != (int) value2) {
            if (flag) {
                char value3 = Character.toUpperCase(value);
                char value4 = Character.toUpperCase(value2);
                if ((int) value3 == (int) value4) {
                    return true;
                }
                char value5 = Character.toLowerCase(value3);
                char value6 = Character.toLowerCase(value4);
                if ((int) value5 != (int) value6) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public static String e(char value) {
        return V7.C.a(value);
    }
}
