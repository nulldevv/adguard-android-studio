package h6;

/** OpenHashSet.java */
public final class c {
    public final float a;
    public int b;
    public int c;
    public int d;
    public Object[] e;

    public c() {
        this(16, 0.75F);
    }

    public c(int number, float amount) {
        this.a = amount;
        number = h6.d.a(number);
        this.b = number - 1;
        this.d = (int)(amount * number);
        this.e = new Object[number];
    }

    public static int c(int number) {
        number *= -1640531527;
        return number ^ number >>> 16;
    }

    public boolean a(Object value) {
        Object[] items = this.e;
        int number = this.b;
        int number2 = c(value.hashCode()) & number;
        Object value2 = items[number2];
        int number3 = number2;
        if (value2 != null) {
            if (value2.equals(value)) {
                return false;
            }

            while (true) {
                number2 = number2 + 1 & number;
                value2 = items[number2];
                if (value2 == null) {
                    number3 = number2;
                    break;
                }

                if (value2.equals(value)) {
                    return false;
                }
            }
        }

        items[number3] = value;
        number2 = this.c + 1;
        this.c = number2;
        if (number2 >= this.d) {
            this.d();
        }

        return true;
    }

    public Object[] b() {
        return this.e;
    }

    public void d() {
        Object[] items = this.e;
        int number = items.length;
        int number2 = number << 1;
        int number3 = number2 - 1;
        Object[] items2 = new Object[number2];

        for (int index = this.c; index != 0; index--) {
            Object value;
            do {
                value = items[--number];
            } while (value == null);

            int number4 = c(value.hashCode()) & number3;
            int number5 = number4;
            if (items2[number4] != null) {
                do {
                    number5 = number4 + 1 & number3;
                    number4 = number5;
                } while (items2[number5] != null);
            }

            items2[number5] = items[number];
        }

        this.b = number3;
        this.d = (int)(number2 * this.a);
        this.e = items2;
    }

    public boolean e(Object value) {
        Object[] items = this.e;
        int number = this.b;
        int number2 = c(value.hashCode()) & number;
        Object value2 = items[number2];
        if (value2 == null) {
            return false;
        } else {
            int number3 = number2;
            if (value2.equals(value)) {
                return this.f(number2, items, number);
            } else {
                do {
                    number2 = number3 + 1 & number;
                    value2 = items[number2];
                    if (value2 == null) {
                        return false;
                    }

                    number3 = number2;
                } while (!value2.equals(value));

                return this.f(number2, items, number);
            }
        }
    }

    public boolean f(int number, Object[] items, int number2) {
        this.c--;

        while (true) {
            int number3 = number + 1;

            while (true) {
                number3 &= number2;
                Object value = items[number3];
                if (value == null) {
                    items[number] = null;
                    return true;
                }

                int number4 = c(value.hashCode()) & number2;
                if (number <= number3 ? number >= number4 || number4 > number3 : number >= number4 && number4 > number3) {
                    items[number] = value;
                    number = number3;
                    break;
                }

                number3++;
            }
        }
    }
}
