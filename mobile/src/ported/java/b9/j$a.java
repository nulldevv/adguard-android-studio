package b9;

/** HeadingParser.java */
public class j$a extends g9.b {
    public j$a() {
        super();
    }

    public g9.f a(g9.h item, g9.g item2) {
        int value = item.b();
        int value2 = d9.d.a;
        if (value < value2) {
            CharSequence charSequence = item.c();
            int value3 = item.d();
            b9.j item3 = b9.j.i(charSequence, value3);
            if (item3 == null) {
                int value4 = b9.j.j(charSequence, value3);
                if (value4 <= 0) {
                    return g9.f.c();
                }
                CharSequence charSequence2 = item2.b();
                if (charSequence2 == null) {
                    return g9.f.c();
                }
                String text = charSequence2.toString();
                b9.j item4 = new b9.j(value4, text);
                g9.d[] array = new g9.d[1];
                array[0] = item4;
                g9.f item5 = g9.f.d(array);
                int value5 = charSequence.length();
                g9.f item6 = item5.b(value5);
                return item6.e();
            }
            g9.d[] array2 = new g9.d[1];
            array2[0] = item3;
            g9.f item7 = g9.f.d(array2);
            int value6 = charSequence.length();
            return item7.b(value6);
        }
        return g9.f.c();
    }
}
