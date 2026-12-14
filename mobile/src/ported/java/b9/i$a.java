package b9;

/** FencedCodeBlockParser.java */
public class i$a extends g9.b {
    public i$a() {
        super();
    }

    public g9.f a(g9.h item, g9.g item2) {
        int value = item.b();
        int value2 = d9.d.a;
        if (value < value2) {
            int value3 = item.d();
            CharSequence charSequence = item.c();
            b9.i item3 = b9.i.i(charSequence, value3, value);
            if (item3 == null) {
                return g9.f.c();
            }
            g9.d[] array = new g9.d[1];
            array[0] = item3;
            g9.f item4 = g9.f.d(array);
            e9.g item5 = b9.i.j(item3);
            int value4 = item5.p();
            int value5 = (value3 + value4);
            return item4.b(value5);
        }
        return g9.f.c();
    }
}
