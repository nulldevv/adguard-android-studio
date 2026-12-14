package x8;

/** Rcode.java */
public final class u0 {
    public static x8.Y a;
    public static x8.Y b;

    private u0() {}

    static {
        x8.Y item = new x8.Y("DNS Rcode", 2);
        a = item;
        x8.Y item2 = new x8.Y("TSIG rcode", 2);
        b = item2;
        x8.Y item3 = x8.u0.a;
        item3.g(4095);
        x8.Y item4 = x8.u0.a;
        item4.i("RESERVED");
        x8.Y item5 = x8.u0.a;
        item5.h(true);
        x8.Y item6 = x8.u0.a;
        item6.a(0, "NOERROR");
        x8.Y item7 = x8.u0.a;
        item7.a(1, "FORMERR");
        x8.Y item8 = x8.u0.a;
        item8.a(2, "SERVFAIL");
        x8.Y item9 = x8.u0.a;
        item9.a(3, "NXDOMAIN");
        x8.Y item10 = x8.u0.a;
        item10.a(4, "NOTIMP");
        x8.Y item11 = x8.u0.a;
        item11.b(4, "NOTIMPL");
        x8.Y item12 = x8.u0.a;
        item12.a(5, "REFUSED");
        x8.Y item13 = x8.u0.a;
        item13.a(6, "YXDOMAIN");
        x8.Y item14 = x8.u0.a;
        item14.a(7, "YXRRSET");
        x8.Y item15 = x8.u0.a;
        item15.a(8, "NXRRSET");
        x8.Y item16 = x8.u0.a;
        item16.a(9, "NOTAUTH");
        x8.Y item17 = x8.u0.a;
        item17.a(10, "NOTZONE");
        x8.Y item18 = x8.u0.a;
        item18.a(16, "BADVERS");
        x8.Y item19 = x8.u0.b;
        item19.g(65535);
        x8.Y item20 = x8.u0.b;
        item20.i("RESERVED");
        x8.Y item21 = x8.u0.b;
        item21.h(true);
        x8.Y item22 = x8.u0.b;
        x8.Y item23 = x8.u0.a;
        item22.c(item23);
        x8.Y item24 = x8.u0.b;
        item24.a(16, "BADSIG");
        x8.Y item25 = x8.u0.b;
        item25.a(17, "BADKEY");
        x8.Y item26 = x8.u0.b;
        item26.a(18, "BADTIME");
        x8.Y item27 = x8.u0.b;
        item27.a(19, "BADMODE");
    }

    public static String a(int value) {
        x8.Y item = x8.u0.b;
        return item.e(value);
    }

    public static String b(int value) {
        x8.Y item = x8.u0.a;
        return item.e(value);
    }
}
