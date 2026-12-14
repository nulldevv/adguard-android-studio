package j8;

/** HeadingParser.java */
public class j$a extends o8.b {
    public j$a() {
        super();
    }

    public o8.f a(o8.h item, o8.g item2) {
        int value = item.b();
        int value2 = l8.d.a;
        if (value < value2) {
            CharSequence charSequence = item.c();
            int value3 = item.d();
            j8.j item3 = j8.j.i(charSequence, value3);
            if (item3 == null) {
                int value4 = j8.j.j(charSequence, value3);
                if (value4 <= 0) {
                    return o8.f.c();
                }
                CharSequence charSequence2 = item2.b();
                if (charSequence2 == null) {
                    return o8.f.c();
                }
                String text = charSequence2.toString();
                j8.j item4 = new j8.j(value4, text);
                o8.d[] array = new o8.d[1];
                array[0] = item4;
                o8.f item5 = o8.f.d(array);
                int value5 = charSequence.length();
                o8.f item6 = item5.b(value5);
                return item6.e();
            }
            o8.d[] array2 = new o8.d[1];
            array2[0] = item3;
            o8.f item7 = o8.f.d(array2);
            int value6 = charSequence.length();
            return item7.b(value6);
        }
        return o8.f.c();
    }
}
