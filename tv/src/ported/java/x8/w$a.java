package x8;

/** EDNSOption.java */
public class w$a {
    public static x8.Y a;

    private w$a() {}

    static {
        x8.Y item = new x8.Y("EDNS Option Codes", 2);
        a = item;
        item.g(65535);
        x8.Y item2 = x8.w$a.a;
        item2.i("CODE");
        x8.Y item3 = x8.w$a.a;
        item3.h(true);
        x8.Y item4 = x8.w$a.a;
        item4.a(3, "NSID");
        x8.Y item5 = x8.w$a.a;
        item5.a(8, "CLIENT_SUBNET");
    }

    public static String a(int value) {
        x8.Y item = x8.w$a.a;
        return item.e(value);
    }
}
