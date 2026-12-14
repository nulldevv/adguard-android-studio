package u9;

/** Flags.java */
public final class z {
    public static u9.Y a;

    private z() {}

    static {
        u9.Y item = new u9.Y("DNS Header Flag", 3);
        a = item;
        item.g(15);
        u9.Y item2 = u9.z.a;
        item2.i("FLAG");
        u9.Y item3 = u9.z.a;
        item3.h(true);
        u9.Y item4 = u9.z.a;
        item4.a(0, "qr");
        u9.Y item5 = u9.z.a;
        item5.a(5, "aa");
        u9.Y item6 = u9.z.a;
        item6.a(6, "tc");
        u9.Y item7 = u9.z.a;
        item7.a(7, "rd");
        u9.Y item8 = u9.z.a;
        item8.a(8, "ra");
        u9.Y item9 = u9.z.a;
        item9.a(10, "ad");
        u9.Y item10 = u9.z.a;
        item10.a(11, "cd");
    }

    public static boolean a(int value) {
        u9.Y item = u9.z.a;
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
        u9.Y item = u9.z.a;
        return item.e(value);
    }
}
