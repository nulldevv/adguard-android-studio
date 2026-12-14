package org.jsoup.parser;

/** ParseSettings.java */
public class f {
    public static final org.jsoup.parser.f c;
    public static final org.jsoup.parser.f d;
    public final boolean a;
    public final boolean b;

    static {
        org.jsoup.parser.f item = new org.jsoup.parser.f(false, false);
        c = item;
        org.jsoup.parser.f item2 = new org.jsoup.parser.f(true, true);
        d = item2;
    }

    public f(boolean flag, boolean flag2) {
        this.a = flag;
        this.b = flag2;
    }

    public String a(String text) {
        String text2 = text.trim();
        boolean flag = this.b;
        if (flag) {
            return text2;
        }
        return k9.b.a(text2);
    }

    public l9.b b(l9.b item) {
        if (item == null) {
            return item;
        }
        boolean flag = this.b;
        if (flag) {
            return item;
        }
        item.A();
        return item;
    }

    public String c(String text) {
        String text2 = text.trim();
        boolean flag = this.a;
        if (flag) {
            return text2;
        }
        return k9.b.a(text2);
    }

    public boolean d() {
        return this.b;
    }

    public boolean e() {
        return this.a;
    }
}
