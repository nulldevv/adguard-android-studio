package x8;

/** Flags.java */
public final class z {
    public static x8.Y a;

    private z() {}

    static {
        x8.Y item = new x8.Y("DNS Header Flag", 3);
        a = item;
        item.g(15);
        x8.Y item2 = x8.z.a;
        item2.i("FLAG");
        x8.Y item3 = x8.z.a;
        item3.h(true);
        x8.Y item4 = x8.z.a;
        item4.a(0, "qr");
        x8.Y item5 = x8.z.a;
        item5.a(5, "aa");
        x8.Y item6 = x8.z.a;
        item6.a(6, "tc");
        x8.Y item7 = x8.z.a;
        item7.a(7, "rd");
        x8.Y item8 = x8.z.a;
        item8.a(8, "ra");
        x8.Y item9 = x8.z.a;
        item9.a(10, "ad");
        x8.Y item10 = x8.z.a;
        item10.a(11, "cd");
    }

    public static boolean a(int value) {
        x8.Y item = x8.z.a;
        item.d(value);
        if (value < 1) {
            if (value < 12) {
                return true;
            }
            return false;
        }
        if (value <= 4) {
            return false;
        }
        if (value < 12) {
            return true;
        }
        return false;
    }

    public static String b(int value) {
        x8.Y item = x8.z.a;
        return item.e(value);
    }
}
