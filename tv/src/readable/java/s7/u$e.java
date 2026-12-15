package s7;

import java.io.InputStream;
import s7.u$c;

/** RopeByteString.java */
public class u$e extends InputStream {
    public u$c e;
    public p i;
    public int j;
    public int k;
    public int l;
    public int m;
    public final u n;

    public u$e(u value) {
        this.n = value;
        this.i();
    }

    public int available() {
        int number = this.l;
        int number2 = this.k;
        return this.n.size() - (number + number2);
    }

    public final void f() {
        if (this.i != null) {
            int number = this.k;
            int number2 = this.j;
            if (number == number2) {
                this.l += number2;
                this.k = 0;
                if (this.e.hasNext()) {
                    p value = this.e.c();
                    this.i = value;
                    this.j = value.size();
                } else {
                    this.i = null;
                    this.j = 0;
                }
            }
        }
    }

    public final void i() {
        u$c value = new u$c(this.n, null);
        this.e = value;
        p value2 = value.c();
        this.i = value2;
        this.j = value2.size();
        this.k = 0;
        this.l = 0;
    }

    public final int m(byte[] bytes, int number, int number2) {
        int number3 = number;
        number = number2;

        while (number > 0) {
            this.f();
            if (this.i == null) {
                if (number == number2) {
                    return -1;
                }
                break;
            }

            int number4 = Math.min(this.j - this.k, number);
            int number5 = number3;
            if (bytes != null) {
                this.i.h(bytes, this.k, number3, number4);
                number5 = number3 + number4;
            }

            this.k += number4;
            number -= number4;
            number3 = number5;
        }

        return number2 - number;
    }

    public void mark(int number) {
        this.m = this.l + this.k;
    }

    public boolean markSupported() {
        return true;
    }

    public int read() {
        this.f();
        p value = this.i;
        if (value == null) {
            return -1;
        } else {
            int number = this.k++;
            return value.C(number) & 0xFF;
        }
    }

    public int read(byte[] bytes, int number, int number2) {
        bytes.getClass();
        if (number >= 0 && number2 >= 0 && number2 <= bytes.length - number) {
            return this.m(bytes, number, number2);
        } else {
            throw new IndexOutOfBoundsException();
        }
    }

    public void reset() {
        synchronized (this) {
            this.i();
            this.m(null, 0, this.m);
        }
    }

    public long skip(long number) {
        if (number >= 0L) {
            long number2 = number;
            if (number > 2147483647L) {
                number2 = 2147483647L;
            }

            return this.m(null, 0, (int)number2);
        } else {
            throw new IndexOutOfBoundsException();
        }
    }
}
