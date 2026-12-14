package b9;

/** ThematicBreakParser.java */
public class t$a extends g9.b {
    public t$a() {
        super();
    }

    public g9.f a(g9.h item, g9.g item2) {
        int value = item.b();
        if (value < 4) {
            int value2 = item.d();
            CharSequence charSequence = item.c();
            boolean flag = b9.t.i(charSequence, value2);
            if (!flag) {
                return g9.f.c();
            }
            b9.t item3 = new b9.t();
            g9.d[] array = new g9.d[1];
            array[0] = item3;
            g9.f item4 = g9.f.d(array);
            int value3 = charSequence.length();
            return item4.b(value3);
        }
        return g9.f.c();
    }
}
