package l9;

import java.util.Iterator;

/** Attributes.java */
public class b$a implements Iterator {
    public int e;
    public final b i;

    public b$a(b value) {
        this.i = value;
        this.e = 0;
    }

    public a a() {
        b value = this.i;
        String[] strings = value.i;
        int number = this.e;
        a value2 = new a(strings[number], value.j[number], value);
        this.e++;
        return value2;
    }

    public boolean hasNext() {
        while (true) {
            int number = this.e;
            int number2 = b.a(this.i);
            boolean flag = true;
            if (number < number2) {
                b value = this.i;
                if (b.b(value, value.i[this.e])) {
                    this.e++;
                    continue;
                }
            }

            if (this.e >= b.a(this.i)) {
                flag = false;
            }

            return flag;
        }
    }

    public Object next() {
        return this.a();
    }

    public void remove() {
        b value = this.i;
        int number = this.e - 1;
        this.e = number;
        b.c(value, number);
    }
}
