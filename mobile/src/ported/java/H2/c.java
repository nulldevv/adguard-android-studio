package H2;

/** Pixels.kt */
public final class c {
    public final int a;

    public c(int value) {
        this.a = value;
    }

    public static final H2.c a(int value) {
        return new H2.c(value);
    }

    public static int b(int value) {
        return value;
    }

    public static boolean c(int value, Object object) {
        boolean flag = object instanceof H2.c;
        if (flag) {
            H2.c item = (H2.c) object;
            int value2 = item.f();
            if (value == value2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int d(int value) {
        return Integer.hashCode(value);
    }

    public static String e(int value) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Pixels(value=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public boolean equals(Object object) {
        int value = this.a;
        return H2.c.c(value, object);
    }

    public final int f() {
        return this.a;
    }

    public int hashCode() {
        int value = this.a;
        return H2.c.d(value);
    }

    public String toString() {
        int value = this.a;
        return H2.c.e(value);
    }
}
