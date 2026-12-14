package B7;

/** MemberScope.kt */
public final class c$a extends B7.c {
    public static final B7.c$a a;
    public static final int b;

    static {
        B7.c$a item = new B7.c$a();
        a = item;
        B7.d$a item2 = B7.d.c;
        int value = item2.b();
        int value2 = item2.d();
        int value3 = item2.i();
        int value4 = (value3 | value2);
        int value5 = ~value4;
        int value6 = (value5 & value);
        b = value6;
    }

    public c$a() {
        super();
    }

    public int a() {
        return B7.c$a.b;
    }
}
