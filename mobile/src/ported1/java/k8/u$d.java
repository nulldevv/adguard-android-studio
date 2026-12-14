package k8;

/** RopeByteString.java */
public class u$d implements k8.d$a {
    public final k8.u$c e;
    public k8.d$a i;
    public int j;
    public final k8.u k;

    public u$d(k8.u item) {
        this.k = item;
        k8.u$c item2 = new k8.u$c((k8.d) item, (k8.u$a) null);
        this.e = item2;
        k8.p item3 = item2.c();
        k8.d$a item4 = item3.o();
        this.i = item4;
        int value = item.size();
        this.j = value;
    }

    public u$d(k8.u item, k8.u$a item2) {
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
        k8.d$a item = this.i;
        boolean flag = ((java.util.Iterator) item).hasNext();
        if (flag) {
            int value = this.j;
            int value2 = (value + -1);
            this.j = value2;
            k8.d$a item2 = this.i;
            return item2.nextByte();
        }
        k8.u$c item3 = this.e;
        k8.p item4 = item3.c();
        k8.d$a item5 = item4.o();
        this.i = item5;
        int value3 = this.j;
        int value4 = (value3 + -1);
        this.j = value4;
        k8.d$a item6 = this.i;
        return item6.nextByte();
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }
}
