package u5;

/** ASCIIEncoder.java */
public final class a implements u5.g {
    public a() {}

    public static char b(char value, char value2) {
        boolean flag = u5.j.f(value);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("not digits: ");
            stringBuilder.append(value);
            stringBuilder.append(value2);
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        boolean flag2 = u5.j.f(value2);
        if (!flag2) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("not digits: ");
            stringBuilder2.append(value);
            stringBuilder2.append(value2);
            String text2 = stringBuilder2.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
            throw illegalArgumentException2;
        }
        int value3 = ((int) value + -48);
        int value4 = (value3 * 10);
        int value5 = ((int) value2 + -48);
        int value6 = (value4 + value5);
        int value7 = (value6 + 130);
        return (char) value7;
    }

    public void a(u5.h item) {
        String text = item.d();
        int value = item.f;
        int value2 = u5.j.a((CharSequence) text, value);
        if (value2 < 2) {
            char value3 = item.c();
            String text2 = item.d();
            int value4 = item.f;
            int value5 = this.c();
            int value6 = u5.j.n((CharSequence) text2, value4, value5);
            int value7 = this.c();
            if (value6 == value7) {
                boolean flag = u5.j.g(value3);
                if (!flag) {
                    int value8 = ((int) value3 + 1);
                    char value9 = (char) value8;
                    item.r(value9);
                    int value10 = item.f;
                    int value11 = (value10 + 1);
                    item.f = value11;
                    return;
                }
                item.r((char) 235);
                int value12 = ((int) value3 + -127);
                char value13 = (char) value12;
                item.r(value13);
                int value14 = item.f;
                int value15 = (value14 + 1);
                item.f = value15;
                return;
            }
            if (value6 == 1) {
                item.r((char) 230);
                item.o(1);
                return;
            }
            if (value6 == 2) {
                item.r((char) 239);
                item.o(2);
                return;
            }
            if (value6 == 3) {
                item.r((char) 238);
                item.o(3);
                return;
            }
            if (value6 == 4) {
                item.r((char) 240);
                item.o(4);
                return;
            }
            if (value6 != 5) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Illegal mode: ");
                stringBuilder.append(value6);
                String text3 = stringBuilder.toString();
                IllegalStateException illegalStateException = new IllegalStateException(text3);
                throw illegalStateException;
            }
            item.r((char) 231);
            item.o(5);
            return;
        }
        String text4 = item.d();
        int value16 = item.f;
        char value17 = text4.charAt(value16);
        String text5 = item.d();
        int value18 = item.f;
        int value19 = (value18 + 1);
        char value20 = text5.charAt(value19);
        char value21 = u5.a.b(value17, value20);
        item.r(value21);
        int value22 = item.f;
        int value23 = (value22 + 2);
        item.f = value23;
    }

    public int c() {
        return 0;
    }
}
