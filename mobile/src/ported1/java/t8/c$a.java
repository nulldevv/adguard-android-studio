package t8;

/** MemberScope.kt */
public final class c$a extends t8.c {
    public static final t8.c$a a;
    public static final int b;

    static {
        t8.c$a item = new t8.c$a();
        a = item;
        t8.d$a item2 = t8.d.c;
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
        return t8.c$a.b;
    }
}
