package b9;

/** BlockQuoteParser.java */
public class c extends g9.a {
    public final e9.b a;

    public c() {
        super();
        e9.b item = new e9.b();
        this.a = item;
    }

    public static boolean i(g9.h item, int value) {
        return b9.c.k(item, value);
    }

    public static boolean k(g9.h item, int value) {
        CharSequence charSequence = item.c();
        int value2 = item.b();
        int value3 = d9.d.a;
        if (value2 >= value3) {
            return false;
        }
        int value4 = charSequence.length();
        if (value >= value4) {
            return false;
        }
        char value5 = charSequence.charAt(value);
        if ((int) value5 != 62) {
            return false;
        }
        return true;
    }

    public boolean b(e9.a item) {
        return true;
    }

    public boolean c() {
        return true;
    }

    public g9.c e(g9.h item) {
        int value = item.d();
        boolean flag = b9.c.k(item, value);
        if (!flag) {
            return g9.c.d();
        }
        int value2 = item.g();
        int value3 = item.b();
        int value4 = (value2 + value3);
        int value5 = (value4 + 1);
        CharSequence charSequence = item.c();
        int value6 = (value + 1);
        boolean flag2 = d9.d.i(charSequence, value6);
        if (!flag2) {
            return g9.c.a(value5);
        }
        int value7 = (value4 + 2);
        return g9.c.a(value7);
    }

    public e9.a g() {
        e9.b item = this.j();
        return item;
    }

    public e9.b j() {
        return this.a;
    }
}
