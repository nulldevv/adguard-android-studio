package j8;

/** BlockQuoteParser.java */
public class c extends o8.a {
    public final m8.b a;

    public c() {
        super();
        m8.b item = new m8.b();
        this.a = item;
    }

    public static boolean i(o8.h item, int value) {
        return j8.c.k(item, value);
    }

    public static boolean k(o8.h item, int value) {
        CharSequence charSequence = item.c();
        int value2 = item.b();
        int value3 = l8.d.a;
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

    public boolean a() {
        return true;
    }

    public o8.c d(o8.h item) {
        int value = item.d();
        boolean flag = j8.c.k(item, value);
        if (!flag) {
            return o8.c.d();
        }
        int value2 = item.g();
        int value3 = item.b();
        int value4 = (value2 + value3);
        int value5 = (value4 + 1);
        CharSequence charSequence = item.c();
        int value6 = (value + 1);
        boolean flag2 = l8.d.i(charSequence, value6);
        if (!flag2) {
            return o8.c.a(value5);
        }
        int value7 = (value4 + 2);
        return o8.c.a(value7);
    }

    public boolean f(m8.a item) {
        return true;
    }

    public m8.a g() {
        m8.b item = this.j();
        return item;
    }

    public m8.b j() {
        return this.a;
    }
}
