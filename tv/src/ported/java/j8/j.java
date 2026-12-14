package j8;

/** HeadingParser.java */
public class j extends o8.a {
    public final m8.i a;
    public final String b;

    public j(int value, String text) {
        super();
        m8.i item = new m8.i();
        this.a = item;
        item.o(value);
        this.b = text;
    }

    public static j8.j i(CharSequence charSequence, int value) {
        return j8.j.k(charSequence, value);
    }

    public static int j(CharSequence charSequence, int value) {
        return j8.j.l(charSequence, value);
    }

    public static j8.j k(CharSequence charSequence, int value) {
        int value2 = charSequence.length();
        int value3 = l8.d.k((char) 35, charSequence, value, value2);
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
                    int value10 = l8.d.n(charSequence, value9, value5);
                    int value11 = l8.d.l((char) 35, charSequence, value10, value5);
                    int value12 = l8.d.n(charSequence, value11, value5);
                    if (value12 == value11) {
                        int value13 = (value10 + 1);
                        CharSequence charSequence2 = charSequence.subSequence(value5, value13);
                        String text = charSequence2.toString();
                        return new j8.j(value4, text);
                    }
                    int value14 = (value12 + 1);
                    CharSequence charSequence3 = charSequence.subSequence(value5, value14);
                    String text2 = charSequence3.toString();
                    return new j8.j(value4, text2);
                }
                if ((int) value7 == 9) {
                    int value15 = charSequence.length();
                    int value16 = (value15 + -1);
                    int value17 = l8.d.n(charSequence, value16, value5);
                    int value18 = l8.d.l((char) 35, charSequence, value17, value5);
                    int value19 = l8.d.n(charSequence, value18, value5);
                    if (value19 == value18) {
                        int value20 = (value17 + 1);
                        CharSequence charSequence4 = charSequence.subSequence(value5, value20);
                        String text3 = charSequence4.toString();
                        return new j8.j(value4, text3);
                    }
                    int value21 = (value19 + 1);
                    CharSequence charSequence5 = charSequence.subSequence(value5, value21);
                    String text4 = charSequence5.toString();
                    return new j8.j(value4, text4);
                }
                return null;
            }
            return new j8.j(value4, "");
        }
        return null;
    }

    public static int l(CharSequence charSequence, int value) {
        char value2 = charSequence.charAt(value);
        if ((int) value2 == 45) {
            int value3 = (value + 1);
            boolean flag = j8.j.m(charSequence, value3, (char) 45);
            if (!flag) {
                return 0;
            }
            return 2;
        }
        if ((int) value2 == 61) {
            int value4 = (value + 1);
            boolean flag2 = j8.j.m(charSequence, value4, (char) 61);
            if (!flag2) {
                int value5 = (value + 1);
                boolean flag3 = j8.j.m(charSequence, value5, (char) 45);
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
        int value4 = l8.d.k(value2, charSequence, value, value3);
        int value5 = charSequence.length();
        int value6 = l8.d.m(charSequence, value4, value5);
        int value7 = charSequence.length();
        if (value6 < value7) {
            return false;
        }
        return true;
    }

    public void c(n8.a item) {
        String text = this.b;
        m8.i item2 = this.a;
        item.a(text, (m8.r) item2);
    }

    public o8.c d(o8.h item) {
        return o8.c.d();
    }

    public m8.a g() {
        m8.i item = this.a;
        return item;
    }
}
