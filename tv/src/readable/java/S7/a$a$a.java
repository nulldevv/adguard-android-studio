package s7;

import java.io.FilterInputStream;
import java.io.InputStream;

/** AbstractMessageLite.java */
public final class a$a$a extends FilterInputStream {
    public int e;

    public a$a$a(InputStream inputStream, int number) {
        super(inputStream);
        this.e = number;
    }

    public int available() throws java.io.IOException {
        return Math.min(super.available(), this.e);
    }

    public int read() throws java.io.IOException {
        if (this.e <= 0) {
            return -1;
        } else {
            int number = super.read();
            if (number >= 0) {
                this.e--;
            }

            return number;
        }
    }

    public int read(byte[] bytes, int number, int number2) throws java.io.IOException {
        int number3 = this.e;
        if (number3 <= 0) {
            return -1;
        } else {
            number = super.read(bytes, number, Math.min(number2, number3));
            if (number >= 0) {
                this.e -= number;
            }

            return number;
        }
    }

    public long skip(long number) throws java.io.IOException {
        number = super.skip(Math.min(number, (long)this.e));
        if (number >= 0L) {
            this.e = (int)(this.e - number);
        }

        return number;
    }
}
