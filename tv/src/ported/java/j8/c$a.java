package j8;

/** BlockQuoteParser.java */
public class c$a extends o8.b {
    public c$a() {
        super();
    }

    public o8.f a(o8.h item, o8.g item2) {
        int value = item.d();
        boolean flag = j8.c.i(item, value);
        if (!flag) {
            return o8.f.c();
        }
        int value2 = item.g();
        int value3 = item.b();
        int value4 = (value2 + value3);
        int value5 = (value4 + 1);
        CharSequence charSequence = item.c();
        int value6 = (value + 1);
        boolean flag2 = l8.d.i(charSequence, value6);
        if (!flag2) {
            j8.c item3 = new j8.c();
            o8.d[] array = new o8.d[1];
            array[0] = item3;
            o8.f item4 = o8.f.d(array);
            return item4.a(value5);
        }
        int value7 = (value4 + 2);
        j8.c item5 = new j8.c();
        o8.d[] array2 = new o8.d[1];
        array2[0] = item5;
        o8.f item6 = o8.f.d(array2);
        return item6.a(value7);
    }
}
