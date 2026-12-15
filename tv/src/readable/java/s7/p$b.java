package s7;

import java.util.NoSuchElementException;

/** LiteralByteString.java */
public class p$b implements s7.d$a {
    public int e;
    public final int i;
    public final p j;

    public p$b(p value) {
        this.j = value;
        this.e = 0;
        this.i = value.size();
    }

    public p$b(p value, s7.p$a value2) {
        this(value);
    }

    public Byte a() {
        return this.nextByte();
    }

    public boolean hasNext() {
        boolean flag = this.e < this.i;

        return flag;
    }

    public Object next() {
        return this.a();
    }

    public byte nextByte() {
        int number;
        byte[] bytes;
        try {
            bytes = this.j.i;
            number = this.e++;
        } catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            throw new NoSuchElementException(arrayIndexOutOfBoundsException.getMessage());
        }

        return bytes[number];
    }

    public void remove() {
        throw new UnsupportedOperationException();
    }
}
