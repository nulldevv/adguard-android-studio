package S1;

/** ResolvedAppTheme.kt */
public final class b {
    public final int a;
    public final Integer b;

    public b(int value, Integer integer) {
        this.a = value;
        this.b = integer;
    }

    public b(int value, Integer integer, int value2, kotlin.jvm.internal.h item) {
        this(value, ((value2 & 2) != 0 ? null : integer));
    }

    public final Integer a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof S1.b;
            if (flag) {
                S1.b item = (S1.b) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    Integer integer = this.b;
                    Integer integer2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.a((Object) integer, (Object) integer2);
                    if (flag2) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        Integer integer = this.b;
        if (integer != null) {
            int value4 = integer.hashCode();
            return (value3 + value4);
        }
        return (value3 + 0);
    }

    public String toString() {
        int value = this.a;
        Integer integer = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ResolvedAppTheme(themeId=");
        stringBuilder.append(value);
        stringBuilder.append(", dynamicColorOverlayId=");
        stringBuilder.append((Object) integer);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
