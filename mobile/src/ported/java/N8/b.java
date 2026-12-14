package N8;

/** CharJVM.kt */
public class b {
    public b() {}

    public static int a(int value) {
        z7.h item = new z7.h(2, 36);
        boolean flag = item.h(value);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("radix ");
            stringBuilder.append(value);
            stringBuilder.append(" was not in valid range ");
            z7.h item2 = new z7.h(2, 36);
            stringBuilder.append((Object) item2);
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        return value;
    }

    public static final int b(char value, int value2) {
        return Character.digit((int) value, value2);
    }

    public static boolean c(char value) {
        boolean flag = Character.isWhitespace(value);
        if (flag) {
            return true;
        }
        boolean flag2 = Character.isSpaceChar(value);
        if (!flag2) {
            return false;
        }
        return true;
    }
}
