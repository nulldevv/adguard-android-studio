package u5;

import o5.b;

/** SymbolInfo.java */
public class l {
    public static final l[] i;
    public static l[] j;
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;

    static {
        l value = new l(false, 3, 5, 8, 8, 1);
        l value2 = new l(false, 5, 7, 10, 10, 1);
        l value3 = new l(true, 5, 7, 16, 6, 1);
        l value4 = new l(false, 8, 10, 12, 12, 1);
        l value5 = new l(true, 10, 11, 14, 6, 2);
        l value6 = new l(false, 12, 12, 14, 14, 1);
        l value7 = new l(true, 16, 14, 24, 10, 1);
        l value8 = new l(false, 18, 14, 16, 16, 1);
        l value9 = new l(false, 22, 18, 18, 18, 1);
        l value10 = new l(true, 22, 18, 16, 10, 2);
        l value11 = new l(false, 30, 20, 20, 20, 1);
        l value12 = new l(true, 32, 24, 16, 14, 2);
        l value13 = new l(false, 36, 24, 22, 22, 1);
        l value14 = new l(false, 44, 28, 24, 24, 1);
        l value15 = new l(true, 49, 28, 22, 14, 2);
        l value16 = new l(false, 62, 36, 14, 14, 4);
        l value17 = new l(false, 86, 42, 16, 16, 4);
        l value18 = new l(false, 114, 48, 18, 18, 4);
        l value19 = new l(false, 144, 56, 20, 20, 4);
        l value20 = new l(false, 174, 68, 22, 22, 4);
        l value21 = new l(false, 204, 84, 24, 24, 4, 102, 42);
        l value22 = new l(false, 280, 112, 14, 14, 16, 140, 56);
        l value23 = new l(false, 368, 144, 16, 16, 16, 92, 36);
        l value24 = new l(false, 456, 192, 18, 18, 16, 114, 48);
        l value25 = new l(false, 576, 224, 20, 20, 16, 144, 56);
        l value26 = new l(false, 696, 272, 22, 22, 16, 174, 68);
        l value27 = new l(false, 816, 336, 24, 24, 16, 136, 56);
        l value28 = new l(false, 1050, 408, 18, 18, 36, 175, 68);
        l value29 = new l(false, 1304, 496, 20, 20, 36, 163, 62);
        d value30 = new d();
        l[] values = new l[]{
            value,
            value2,
            value3,
            value4,
            value5,
            value6,
            value7,
            value8,
            value9,
            value10,
            value11,
            value12,
            value13,
            value14,
            value15,
            value16,
            value17,
            value18,
            value19,
            value20,
            value21,
            value22,
            value23,
            value24,
            value25,
            value26,
            value27,
            value28,
            value29,
            value30
        };
        i = values;
        j = values;
    }

    public l(boolean flag, int number, int number2, int number3, int number4, int number5) {
        this(flag, number, number2, number3, number4, number5, number, number2);
    }

    public l(boolean flag, int number, int number2, int number3, int number4, int number5, int number6, int number7) {
        this.a = flag;
        this.b = number;
        this.c = number2;
        this.d = number3;
        this.e = number4;
        this.f = number5;
        this.g = number6;
        this.h = number7;
    }

    public static l l(int number, m value, b value2, b value3, boolean flag) {
        for (Object elementOfvar7 : j) {
            l value4 = (l) elementOfvar7;
            if ((value != m.FORCE_SQUARE || !value4.a)
                && (value != m.FORCE_RECTANGLE || value4.a)
                && (value2 == null || value4.j() >= value2.b() && value4.i() >= value2.a())
                && (value3 == null || value4.j() <= value3.b() && value4.i() <= value3.a())
                && number <= value4.b) {
                return value4;
            }
        }

        if (!flag) {
            return null;
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("Can't find a symbol arrangement that matches the message. Data codewords: ");
            builder.append(number);
            throw new IllegalArgumentException(builder.toString());
        }
    }

    public final int a() {
        return this.b;
    }

    public int b(int number) {
        return this.g;
    }

    public final int c() {
        return this.c;
    }

    public final int d(int number) {
        return this.h;
    }

    public final int e() {
        int number = this.f;
        byte octet = 1;
        if (number != 1) {
            byte octet2 = 2;
            octet = octet2;
            if (number != 2) {
                octet = octet2;
                if (number != 4) {
                    if (number != 16) {
                        if (number == 36) {
                            return 6;
                        }

                        throw new IllegalStateException("Cannot handle this number of data regions");
                    }

                    return 4;
                }
            }
        }

        return octet;
    }

    public int f() {
        return this.b / this.g;
    }

    public final int g() {
        return this.k() * this.e;
    }

    public final int h() {
        return this.e() * this.d;
    }

    public final int i() {
        return this.g() + this.k() * 2;
    }

    public final int j() {
        return this.h() + this.e() * 2;
    }

    public final int k() {
        int number = this.f;
        if (number == 1 || number == 2) {
            return 1;
        } else if (number == 4) {
            return 2;
        } else if (number == 16) {
            return 4;
        } else if (number == 36) {
            return 6;
        } else {
            throw new IllegalStateException("Cannot handle this number of data regions");
        }
    }

    public final String toString() {
        StringBuilder builder = new StringBuilder();
        String text;
        if (this.a) {
            text = "Rectangular Symbol:";
        } else {
            text = "Square Symbol:";
        }

        builder.append(text);
        builder.append(" data region ");
        builder.append(this.d);
        builder.append('x');
        builder.append(this.e);
        builder.append(", symbol size ");
        builder.append(this.j());
        builder.append('x');
        builder.append(this.i());
        builder.append(", symbol data size ");
        builder.append(this.h());
        builder.append('x');
        builder.append(this.g());
        builder.append(", codewords ");
        builder.append(this.b);
        builder.append('+');
        builder.append(this.c);
        return builder.toString();
    }
}
