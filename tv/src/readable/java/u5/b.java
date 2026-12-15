package u5;

/** Base256Encoder.java */
public final class b implements g {
    public static char c(char character, int number) {
        character += number * 149 % 255 + 1;
        return character <= 255 ? (char)character : (char)(character - 256);
    }

    public void a(h value) {
        StringBuilder builder = new StringBuilder();
        byte octet = 0;
        builder.append('\u0000');

        while (value.i()) {
            builder.append(value.c());
            value.f++;
            if (j.n(value.d(), value.f, this.b()) != this.b()) {
                value.o(0);
                break;
            }
        }

        int number = builder.length() - 1;
        int number2 = value.a() + number + 1;
        value.q(number2);
        boolean flag = value.g().a() - number2 > 0;

        if (value.i() || flag) {
            if (number <= 249) {
                builder.setCharAt(0, (char)number);
            } else {
                if (number > 1555) {
                    StringBuilder builder2 = new StringBuilder();
                    builder2.append("Message length not in valid ranges: ");
                    builder2.append(number);
                    throw new IllegalStateException(builder2.toString());
                }

                builder.setCharAt(0, (char)(number / 250 + 249));
                builder.insert(1, (char)(number % 250));
            }
        }

        number = builder.length();

        for (int index = octet; index < number; index++) {
            value.r(c(builder.charAt(index), value.a() + 1));
        }
    }

    public int b() {
        return 5;
    }
}
