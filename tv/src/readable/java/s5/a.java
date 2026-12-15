package s5;

/** GenericGF.java */
public final class a {
    public static final a h = new a(4201, 4096, 1);
    public static final a i = new a(1033, 1024, 1);
    public static final a j;
    public static final a k = new a(19, 16, 1);
    public static final a l = new a(285, 256, 0);
    public static final a m;
    public static final a n;
    public static final a o;
    public final int[] a;
    public final int[] b;
    public final b c;
    public final b d;
    public final int e;
    public final int f;
    public final int g;

    static {
        a value = new a(67, 64, 1);
        j = value;
        a value2 = new a(301, 256, 1);
        m = value2;
        n = value2;
        o = value;
    }

    public a(int number, int number2, int number3) {
        this.f = number;
        this.e = number2;
        this.g = number3;
        this.a = new int[number2];
        this.b = new int[number2];
        number3 = 1;

        for (int index = 0; index < number2; index++) {
            this.a[index] = number3;
            int number4 = number3 * 2;
            number3 = number4;
            if (number4 >= number2) {
                number3 = (number4 ^ number) & number2 - 1;
            }
        }

        number = 0;

        while (number < number2 - 1) {
            this.b[this.a[number]] = number++;
        }

        this.c = new b(this, new int[]{0});
        this.d = new b(this, new int[]{1});
    }

    public static int a(int number, int number2) {
        return number ^ number2;
    }

    public b b(int number, int number2) {
        if (number >= 0) {
            if (number2 == 0) {
                return this.c;
            } else {
                int[] indices = new int[number + 1];
                indices[0] = number2;
                return new b(this, indices);
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    public int c(int number) {
        return this.a[number];
    }

    public int d() {
        return this.g;
    }

    public b e() {
        return this.c;
    }

    public int f(int number) {
        if (number != 0) {
            return this.a[this.e - this.b[number] - 1];
        } else {
            throw new ArithmeticException();
        }
    }

    public int g(int number) {
        if (number != 0) {
            return this.b[number];
        } else {
            throw new IllegalArgumentException();
        }
    }

    public int h(int number, int number2) {
        if (number != 0 && number2 != 0) {
            int[] indices = this.a;
            int[] indices2 = this.b;
            return indices[(indices2[number] + indices2[number2]) % (this.e - 1)];
        } else {
            return 0;
        }
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("GF(0x");
        builder.append(Integer.toHexString(this.f));
        builder.append(',');
        builder.append(this.e);
        builder.append(')');
        return builder.toString();
    }
}
