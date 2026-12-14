package b9;

/** BlockQuoteParser.java */
public class c$a extends g9.b {
    public c$a() {
        super();
    }

    public g9.f a(g9.h item, g9.g item2) {
        int value = item.d();
        boolean flag = b9.c.i(item, value);
        if (!flag) {
            return g9.f.c();
        }
        int value2 = item.g();
        int value3 = item.b();
        int value4 = (value2 + value3);
        int value5 = (value4 + 1);
        CharSequence charSequence = item.c();
        int value6 = (value + 1);
        boolean flag2 = d9.d.i(charSequence, value6);
        if (!flag2) {
            b9.c item3 = new b9.c();
            g9.d[] array = new g9.d[1];
            array[0] = item3;
            g9.f item4 = g9.f.d(array);
            return item4.a(value5);
        }
        int value7 = (value4 + 2);
        b9.c item5 = new b9.c();
        g9.d[] array2 = new g9.d[1];
        array2[0] = item5;
        g9.f item6 = g9.f.d(array2);
        return item6.a(value7);
    }
}
