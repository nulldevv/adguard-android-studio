package u9;

/** Rcode.java */
public final class u0 {
    public static u9.Y a;
    public static u9.Y b;

    private u0() {}

    static {
        u9.Y item = new u9.Y("DNS Rcode", 2);
        a = item;
        u9.Y item2 = new u9.Y("TSIG rcode", 2);
        b = item2;
        u9.Y item3 = u9.u0.a;
        item3.g(4095);
        u9.Y item4 = u9.u0.a;
        item4.i("RESERVED");
        u9.Y item5 = u9.u0.a;
        item5.h(true);
        u9.Y item6 = u9.u0.a;
        item6.a(0, "NOERROR");
        u9.Y item7 = u9.u0.a;
        item7.a(1, "FORMERR");
        u9.Y item8 = u9.u0.a;
        item8.a(2, "SERVFAIL");
        u9.Y item9 = u9.u0.a;
        item9.a(3, "NXDOMAIN");
        u9.Y item10 = u9.u0.a;
        item10.a(4, "NOTIMP");
        u9.Y item11 = u9.u0.a;
        item11.b(4, "NOTIMPL");
        u9.Y item12 = u9.u0.a;
        item12.a(5, "REFUSED");
        u9.Y item13 = u9.u0.a;
        item13.a(6, "YXDOMAIN");
        u9.Y item14 = u9.u0.a;
        item14.a(7, "YXRRSET");
        u9.Y item15 = u9.u0.a;
        item15.a(8, "NXRRSET");
        u9.Y item16 = u9.u0.a;
        item16.a(9, "NOTAUTH");
        u9.Y item17 = u9.u0.a;
        item17.a(10, "NOTZONE");
        u9.Y item18 = u9.u0.a;
        item18.a(16, "BADVERS");
        u9.Y item19 = u9.u0.b;
        item19.g(65535);
        u9.Y item20 = u9.u0.b;
        item20.i("RESERVED");
        u9.Y item21 = u9.u0.b;
        item21.h(true);
        u9.Y item22 = u9.u0.b;
        u9.Y item23 = u9.u0.a;
        item22.c(item23);
        u9.Y item24 = u9.u0.b;
        item24.a(16, "BADSIG");
        u9.Y item25 = u9.u0.b;
        item25.a(17, "BADKEY");
        u9.Y item26 = u9.u0.b;
        item26.a(18, "BADTIME");
        u9.Y item27 = u9.u0.b;
        item27.a(19, "BADMODE");
    }

    public static String a(int value) {
        u9.Y item = u9.u0.b;
        return item.e(value);
    }

    public static String b(int value) {
        u9.Y item = u9.u0.a;
        return item.e(value);
    }
}
