package s7;

/** RopeByteString.java */
public class u$d implements s7.d$a {
    public final s7.u$c e;
    public s7.d$a i;
    public int j;
    public final s7.u k;

    public u$d(s7.u item) {
        this.k = item;
        s7.u$c item2 = new s7.u$c((s7.d) item, (s7.u$a) null);
        this.e = item2;
        s7.p item3 = item2.c();
        s7.d$a item4 = item3.p();
        this.i = item4;
        int value = item.size();
        this.j = value;
    }

    public u$d(s7.u item, s7.u$a item2) {
        this(item);
    }

    public Byte a() {
        byte value = this.nextByte();
        return Byte.valueOf(value);
    }

    public boolean hasNext() {
        int value = this.j;
        if (value <= 0) {
            return false;
        }
        return true;
    }

    public Object next() {
        Byte item = this.a();
        return item;
    }

    public byte nextByte() {
        s7.d$a item = this.i;
        boolean flag = ((java.util.Iterator) item).hasNext();
        if (flag) {
            int value = this.j;
            int value2 = (value + -1);
            this.j = value2;
            s7.d$a item2 = this.i;
            return item2.nextByte();
        }
        s7.u$c item3 = this.e;
        s7.p item4 = item3.c();
        s7.d$a item5 = item4.p();
        this.i = item5;
        int value3 = this.j;
        int value4 = (value3 + -1);
        this.j = value4;
        s7.d$a item6 = this.i;
        return item6.nextByte();
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }
}
