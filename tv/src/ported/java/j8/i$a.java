package j8;

/** FencedCodeBlockParser.java */
public class i$a extends o8.b {
    public i$a() {
        super();
    }

    public o8.f a(o8.h item, o8.g item2) {
        int value = item.b();
        int value2 = l8.d.a;
        if (value < value2) {
            int value3 = item.d();
            CharSequence charSequence = item.c();
            j8.i item3 = j8.i.i(charSequence, value3, value);
            if (item3 == null) {
                return o8.f.c();
            }
            o8.d[] array = new o8.d[1];
            array[0] = item3;
            o8.f item4 = o8.f.d(array);
            m8.g item5 = j8.i.j(item3);
            int value4 = item5.p();
            int value5 = (value3 + value4);
            return item4.b(value5);
        }
        return o8.f.c();
    }
}
