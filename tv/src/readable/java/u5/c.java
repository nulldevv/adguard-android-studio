package u5;

/** C40Encoder.java */
public class c implements g {
    public static String e(CharSequence charSequence) {
        int number = charSequence.charAt(0) * 1600 + charSequence.charAt(1) * '(' + charSequence.charAt(2) + 1;
        return new String(new char[]{(char)(number / 256), (char)(number % 256)});
    }

    public static void h(h value, StringBuilder builder) {
        value.s(e(builder));
        builder.delete(0, 3);
    }

    public void a(h value) {
        StringBuilder builder = new StringBuilder();

        while (value.i()) {
            char character = value.c();
            value.f++;
            int number = this.c(character, builder);
            int number2 = builder.length() / 3;
            number2 = value.a() + number2 * 2;
            value.q(number2);
            int number3 = value.g().a() - number2;
            if (!value.i()) {
                StringBuilder builder2 = new StringBuilder();
                number2 = number;
                if (builder.length() % 3 == 2) {
                    number2 = number;
                    if (number3 != 2) {
                        number2 = this.b(value, builder, builder2, number);
                    }
                }

                while (builder.length() % 3 == 1 && (number2 > 3 || number3 != 1)) {
                    number2 = this.b(value, builder, builder2, number2);
                }
                break;
            }

            if (builder.length() % 3 == 0 && j.n(value.d(), value.f, this.f()) != this.f()) {
                value.o(0);
                break;
            }
        }

        this.g(value, builder);
    }

    public final int b(h value, StringBuilder builder, StringBuilder builder2, int number) {
        int number2 = builder.length();
        builder.delete(number2 - number, number2);
        value.f--;
        number = this.c(value.c(), builder2);
        value.k();
        return number;
    }

    public int c(char character, StringBuilder builder) {
        if (character == ' ') {
            builder.append('\u0003');
            return 1;
        } else if (character >= '0' && character <= '9') {
            builder.append((char)(character - ','));
            return 1;
        } else if (character >= 'A' && character <= 'Z') {
            builder.append((char)(character - '3'));
            return 1;
        } else if (character < ' ') {
            builder.append('\u0000');
            builder.append(character);
            return 2;
        } else if (character <= '/') {
            builder.append('\u0001');
            builder.append((char)(character - '!'));
            return 2;
        } else if (character <= '@') {
            builder.append('\u0001');
            builder.append((char)(character - '+'));
            return 2;
        } else if (character <= '_') {
            builder.append('\u0001');
            builder.append((char)(character - 'E'));
            return 2;
        } else if (character <= 127) {
            builder.append('\u0002');
            builder.append((char)(character - '`'));
            return 2;
        } else {
            builder.append("\u0001\u001e");
            return this.c((char)(character - 128), builder) + 2;
        }
    }

    public void d(h value) {
        StringBuilder builder = new StringBuilder();
        int number = value.f;
        int number2 = 0;
        int number3 = 0;

        while (value.i()) {
            char character = value.c();
            value.f++;
            int number4 = this.c(character, builder);
            number3 = number4;
            if (builder.length() % 3 == 0) {
                number = value.f;
                number2 = builder.length();
                number3 = number4;
            }
        }

        if (number2 != builder.length()) {
            int number5 = builder.length() / 3;
            number5 = value.a() + number5 * 2 + 1;
            value.q(number5);
            int number6 = value.g().a() - number5;
            number5 = builder.length() % 3;
            if (number5 == 2 && number6 != 2 || number5 == 1 && (number3 > 3 || number6 != 1)) {
                builder.setLength(number2);
                value.f = number;
            }
        }

        if (builder.length() > 0) {
            value.r('æ');
        }

        this.g(value, builder);
    }

    public int f() {
        return 1;
    }

    public void g(h value, StringBuilder builder) {
        int number = builder.length() / 3;
        int number2 = builder.length() % 3;
        number = value.a() + number * 2;
        value.q(number);
        number = value.g().a() - number;
        if (number2 == 2) {
            builder.append('\u0000');

            while (builder.length() >= 3) {
                h(value, builder);
            }

            if (value.i()) {
                value.r('þ');
            }
        } else if (number == 1 && number2 == 1) {
            while (builder.length() >= 3) {
                h(value, builder);
            }

            if (value.i()) {
                value.r('þ');
            }

            value.f--;
        } else {
            if (number2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }

            while (builder.length() >= 3) {
                h(value, builder);
            }

            if (number > 0 || value.i()) {
                value.r('þ');
            }
        }

        value.o(0);
    }
}
