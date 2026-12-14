package s7;

/** BoundedByteString.java */
public class c$b implements s7.d$a {
    public int e;
    public final int i;
    public final s7.c j;

    public c$b(s7.c item) {
        this.j = item;
        int value = item.E();
        this.e = value;
        int value2 = item.size();
        int value3 = (value + value2);
        this.i = value3;
    }

    public c$b(s7.c item, s7.c$a item2) {
        this(item);
    }

    public Byte a() {
        byte value = this.nextByte();
        return Byte.valueOf(value);
    }

    public boolean hasNext() {
        int value = this.e;
        int value2 = this.i;
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public Object next() {
        Byte item = this.a();
        return item;
    }

    public byte nextByte() {
        int value = this.e;
        int value2 = this.i;
        if (value >= value2) {
            java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException();
            throw noSuchElementException;
        }
        s7.c item = this.j;
        byte[] array = ((s7.p) item).i;
        int value3 = (value + 1);
        this.e = value3;
        return array[value];
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }
}
