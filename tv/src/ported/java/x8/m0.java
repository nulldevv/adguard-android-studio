package x8;

/** Opcode.java */
public final class m0 {
    public static x8.Y a;

    private m0() {}

    static {
        x8.Y item = new x8.Y("DNS Opcode", 2);
        a = item;
        item.g(15);
        x8.Y item2 = x8.m0.a;
        item2.i("RESERVED");
        x8.Y item3 = x8.m0.a;
        item3.h(true);
        x8.Y item4 = x8.m0.a;
        item4.a(0, "QUERY");
        x8.Y item5 = x8.m0.a;
        item5.a(1, "IQUERY");
        x8.Y item6 = x8.m0.a;
        item6.a(2, "STATUS");
        x8.Y item7 = x8.m0.a;
        item7.a(4, "NOTIFY");
        x8.Y item8 = x8.m0.a;
        item8.a(5, "UPDATE");
    }

    public static String a(int value) {
        x8.Y item = x8.m0.a;
        return item.e(value);
    }
}
