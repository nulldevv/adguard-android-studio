package z5;

/** Version.java */
public final class c$b {
    public final int a;
    public final z5.c$a[] b;

    public c$b(int number, z5.c$a... value) {
        this.a = number;
        this.b = value;
    }

    public z5.c$a[] a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        z5.c$a[] values = this.b;
        int number = values.length;
        int number2 = 0;

        int number3;
        for (number3 = 0; number2 < number; number2++) {
            number3 += values[number2].a();
        }

        return number3;
    }

    public int d() {
        return this.a * this.c();
    }
}
