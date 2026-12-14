package j8;

/** ThematicBreakParser.java */
public class t$a extends o8.b {
    public t$a() {
        super();
    }

    public o8.f a(o8.h item, o8.g item2) {
        int value = item.b();
        if (value < 4) {
            int value2 = item.d();
            CharSequence charSequence = item.c();
            boolean flag = j8.t.i(charSequence, value2);
            if (!flag) {
                return o8.f.c();
            }
            j8.t item3 = new j8.t();
            o8.d[] array = new o8.d[1];
            array[0] = item3;
            o8.f item4 = o8.f.d(array);
            int value3 = charSequence.length();
            return item4.b(value3);
        }
        return o8.f.c();
    }
}
