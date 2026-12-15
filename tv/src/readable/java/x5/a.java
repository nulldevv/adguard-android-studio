package x5;

/** BarcodeMatrix.java */
public final class a {
    public final b[] a;
    public int b;
    public final int c;
    public final int d;

    public a(int number, int number2) {
        b[] values = new b[number];
        this.a = values;
        int number3 = values.length;

        for (int index = 0; index < number3; index++) {
            this.a[index] = new b((number2 + 4) * 17 + 1);
        }

        this.d = number2 * 17;
        this.c = number;
        this.b = -1;
    }

    public b a() {
        return this.a[this.b];
    }

    public byte[][] b(int number, int number2) {
        int number3 = this.c;
        int number4 = this.d;
        int number5 = 0;
        byte[][] values = new byte[number3 * number2][number4 * number];

        for (int index = this.c * number2; number5 < index; number5++) {
            values[index - number5 - 1] = this.a[number5 / number2].b(number);
        }

        return values;
    }

    public void c() {
        this.b++;
    }
}
