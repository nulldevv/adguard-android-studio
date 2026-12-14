package b9;

/** HeadingParser.java */
public class j extends g9.a {
    public final e9.i a;
    public final String b;

    public j(int value, String text) {
        super();
        e9.i item = new e9.i();
        this.a = item;
        item.o(value);
        this.b = text;
    }

    public static b9.j i(CharSequence charSequence, int value) {
        return b9.j.k(charSequence, value);
    }

    public static int j(CharSequence charSequence, int value) {
        return b9.j.l(charSequence, value);
    }

    public static b9.j k(CharSequence charSequence, int value) {
        int value2 = charSequence.length();
        int value3 = d9.d.k((char) 35, charSequence, value, value2);
        int value4 = (value3 - value);
        if (value4 == 0) {
            return null;
        }
        if (value4 <= 6) {
            int value5 = (value + value4);
            int value6 = charSequence.length();
            if (value5 < value6) {
                char value7 = charSequence.charAt(value5);
                if ((int) value7 == 32) {
                    int value8 = charSequence.length();
                    int value9 = (value8 + -1);
                    int value10 = d9.d.n(charSequence, value9, value5);
                    int value11 = d9.d.l((char) 35, charSequence, value10, value5);
                    int value12 = d9.d.n(charSequence, value11, value5);
                    if (value12 == value11) {
                        int value13 = (value10 + 1);
                        CharSequence charSequence2 = charSequence.subSequence(value5, value13);
                        String text = charSequence2.toString();
                        return new b9.j(value4, text);
                    }
                    int value14 = (value12 + 1);
                    CharSequence charSequence3 = charSequence.subSequence(value5, value14);
                    String text2 = charSequence3.toString();
                    return new b9.j(value4, text2);
                }
                if ((int) value7 == 9) {
                    int value15 = charSequence.length();
                    int value16 = (value15 + -1);
                    int value17 = d9.d.n(charSequence, value16, value5);
                    int value18 = d9.d.l((char) 35, charSequence, value17, value5);
                    int value19 = d9.d.n(charSequence, value18, value5);
                    if (value19 == value18) {
                        int value20 = (value17 + 1);
                        CharSequence charSequence4 = charSequence.subSequence(value5, value20);
                        String text3 = charSequence4.toString();
                        return new b9.j(value4, text3);
                    }
                    int value21 = (value19 + 1);
                    CharSequence charSequence5 = charSequence.subSequence(value5, value21);
                    String text4 = charSequence5.toString();
                    return new b9.j(value4, text4);
                }
                return null;
            }
            return new b9.j(value4, "");
        }
        return null;
    }

    public static int l(CharSequence charSequence, int value) {
        char value2 = charSequence.charAt(value);
        if ((int) value2 == 45) {
            int value3 = (value + 1);
            boolean flag = b9.j.m(charSequence, value3, (char) 45);
            if (!flag) {
                return 0;
            }
            return 2;
        }
        if ((int) value2 == 61) {
            int value4 = (value + 1);
            boolean flag2 = b9.j.m(charSequence, value4, (char) 61);
            if (!flag2) {
                int value5 = (value + 1);
                boolean flag3 = b9.j.m(charSequence, value5, (char) 45);
                if (!flag3) {
                    return 0;
                }
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public static boolean m(CharSequence charSequence, int value, char value2) {
        int value3 = charSequence.length();
        int value4 = d9.d.k(value2, charSequence, value, value3);
        int value5 = charSequence.length();
        int value6 = d9.d.m(charSequence, value4, value5);
        int value7 = charSequence.length();
        if (value6 < value7) {
            return false;
        }
        return true;
    }

    public void a(f9.a item) {
        String text = this.b;
        e9.i item2 = this.a;
        item.a(text, (e9.r) item2);
    }

    public g9.c e(g9.h item) {
        return g9.c.d();
    }

    public e9.a g() {
        e9.i item = this.a;
        return item;
    }
}
