package q5;

import r5.a;

/** BinaryShiftToken.java */
public final class b extends g {
    public final int c;
    public final int d;

    public b(g value, int number, int number2) {
        super(value);
        this.c = number;
        this.d = number2;
    }

    public void c(a value, byte[] bytes) {
        int number = this.d;

        for (int index = 0; index < number; index++) {
            if (index == 0 || index == 31 && number <= 62) {
                value.c(31, 5);
                if (number > 62) {
                    value.c(number - 31, 16);
                } else if (index == 0) {
                    value.c(Math.min(number, 31), 5);
                } else {
                    value.c(number - 31, 5);
                }
            }

            value.c(bytes[this.c + index], 8);
        }
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("<");
        builder.append(this.c);
        builder.append("::");
        builder.append(this.c + this.d - 1);
        builder.append('>');
        return builder.toString();
    }
}
