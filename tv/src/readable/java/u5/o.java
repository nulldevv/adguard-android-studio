package u5;

/** X12Encoder.java */
public final class o extends c {
    public void a(h value) {
        StringBuilder builder = new StringBuilder();

        while (value.i()) {
            char character = value.c();
            value.f++;
            this.c(character, builder);
            if (builder.length() % 3 == 0) {
                c.h(value, builder);
                if (j.n(value.d(), value.f, this.f()) != this.f()) {
                    value.o(0);
                    break;
                }
            }
        }

        this.g(value, builder);
    }

    public int c(char character, StringBuilder builder) {
        if (character != '\r') {
            if (character != ' ') {
                if (character != '*') {
                    if (character != '>') {
                        if (character >= '0' && character <= '9') {
                            builder.append((char)(character - ','));
                        } else if (character >= 'A' && character <= 'Z') {
                            builder.append((char)(character - '3'));
                        } else {
                            j.e(character);
                        }
                    } else {
                        builder.append('\u0002');
                    }
                } else {
                    builder.append('\u0001');
                }
            } else {
                builder.append('\u0003');
            }
        } else {
            builder.append('\u0000');
        }

        return 1;
    }

    public int f() {
        return 3;
    }

    public void g(h value, StringBuilder builder) {
        value.p();
        int number = value.g().a() - value.a();
        int number2 = builder.length();
        value.f -= number2;
        if (value.f() > 1 || number > 1 || value.f() != number) {
            value.r('þ');
        }

        if (value.e() < 0) {
            value.o(0);
        }
    }
}
