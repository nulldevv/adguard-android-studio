package u9;

/** Opcode.java */
public final class m0 {
    public static u9.Y a;

    private m0() {}

    static {
        u9.Y item = new u9.Y("DNS Opcode", 2);
        a = item;
        item.g(15);
        u9.Y item2 = u9.m0.a;
        item2.i("RESERVED");
        u9.Y item3 = u9.m0.a;
        item3.h(true);
        u9.Y item4 = u9.m0.a;
        item4.a(0, "QUERY");
        u9.Y item5 = u9.m0.a;
        item5.a(1, "IQUERY");
        u9.Y item6 = u9.m0.a;
        item6.a(2, "STATUS");
        u9.Y item7 = u9.m0.a;
        item7.a(4, "NOTIFY");
        u9.Y item8 = u9.m0.a;
        item8.a(5, "UPDATE");
    }

    public static String a(int value) {
        u9.Y item = u9.m0.a;
        return item.e(value);
    }
}
