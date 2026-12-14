package u9;

/** EDNSOption.java */
public class w$a {
    public static u9.Y a;

    private w$a() {}

    static {
        u9.Y item = new u9.Y("EDNS Option Codes", 2);
        a = item;
        item.g(65535);
        u9.Y item2 = u9.w$a.a;
        item2.i("CODE");
        u9.Y item3 = u9.w$a.a;
        item3.h(true);
        u9.Y item4 = u9.w$a.a;
        item4.a(3, "NSID");
        u9.Y item5 = u9.w$a.a;
        item5.a(8, "CLIENT_SUBNET");
    }

    public static String a(int value) {
        u9.Y item = u9.w$a.a;
        return item.e(value);
    }
}
