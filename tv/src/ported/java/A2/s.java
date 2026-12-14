package A2;

/** PendingIntentExtensions.kt */
public final class s {
    private s() {}

    public static final int a(int value) {
        boolean flag = A2.s.b(value);
        if (flag) {
            return value;
        }
        return (value | 0x4000000);
    }

    public static final boolean b(int value) {
        n2.a item = n2.a.a;
        boolean flag = item.h();
        if (!flag) {
            return A2.s.c(value, 0x4000000);
        }
        boolean flag2 = A2.s.c(value, 0x4000000);
        if (flag2) {
            return true;
        }
        boolean flag3 = A2.s.c(value, 0x2000000);
        if (!flag3) {
            return false;
        }
        return true;
    }

    public static final boolean c(int value, int value2) {
        int value3 = (value & value2);
        if (value3 != value2) {
            return false;
        }
        return true;
    }
}
