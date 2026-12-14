package x3;

/** PendingIntentExtensions.kt */
public final class t {
    private t() {}

    public static final int a(int value) {
        boolean flag = x3.t.b(value);
        if (flag) {
            return value;
        }
        return (value | 0x4000000);
    }

    public static final boolean b(int value) {
        k3.a item = k3.a.a;
        boolean flag = item.h();
        if (!flag) {
            return x3.t.c(value, 0x4000000);
        }
        boolean flag2 = x3.t.c(value, 0x4000000);
        if (flag2) {
            return true;
        }
        boolean flag3 = x3.t.c(value, 0x2000000);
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
