package k8;

/** BoundedByteString.java */
public class c extends k8.p {
    public final int k;
    public final int l;

    public c(byte[] array, int value, int value2) {
        super(array);
        if (value < 0) {
            StringBuilder stringBuilder = new StringBuilder(29);
            stringBuilder.append("Offset too small: ");
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        if (value2 < 0) {
            StringBuilder stringBuilder2 = new StringBuilder(29);
            stringBuilder2.append("Length too small: ");
            stringBuilder2.append(value);
            String text2 = stringBuilder2.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
            throw illegalArgumentException2;
        }
        long value3 = (long) value;
        long value4 = (long) value2;
        long value5 = (value3 + value4);
        int length = array.length;
        long value6 = (long) length;
        int value7 = Long.compare(value5, value6);
        if (value7 > 0) {
            StringBuilder stringBuilder3 = new StringBuilder(48);
            stringBuilder3.append("Offset+Length too large: ");
            stringBuilder3.append(value);
            stringBuilder3.append("+");
            stringBuilder3.append(value2);
            String text3 = stringBuilder3.toString();
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text3);
            throw illegalArgumentException3;
        }
        this.k = value;
        this.l = value2;
    }

    public byte B(int value) {
        if (value < 0) {
            StringBuilder stringBuilder = new StringBuilder(28);
            stringBuilder.append("Index too small: ");
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException = new ArrayIndexOutOfBoundsException(text);
            throw arrayIndexOutOfBoundsException;
        }
        int value2 = this.size();
        if (value >= value2) {
            int value3 = this.size();
            StringBuilder stringBuilder2 = new StringBuilder(41);
            stringBuilder2.append("Index too large: ");
            stringBuilder2.append(value);
            stringBuilder2.append(", ");
            stringBuilder2.append(value3);
            String text2 = stringBuilder2.toString();
            ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException2 = new ArrayIndexOutOfBoundsException(text2);
            throw arrayIndexOutOfBoundsException2;
        }
        byte[] array = this.i;
        int value4 = this.k;
        int value5 = (value4 + value);
        return array[value5];
    }

    public int E() {
        return this.k;
    }

    public java.util.Iterator iterator() {
        k8.d$a item = this.o();
        return item;
    }

    public void j(byte[] array, int value, int value2, int value3) {
        byte[] array2 = this.i;
        int value4 = this.E();
        int value5 = (value4 + value);
        System.arraycopy((Object) array2, value5, (Object) array, value2, value3);
    }

    public k8.d$a o() {
        k8.c$b item = new k8.c$b(this, (k8.c$a) null);
        return item;
    }

    public int size() {
        return this.l;
    }
}
