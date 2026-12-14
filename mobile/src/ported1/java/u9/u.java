package u9;

/** DNSOutput.java */
public class u {
    public byte[] a;
    public int b;
    public int c;

    public u() {
        this(32);
    }

    public u(int value) {
        byte[] array = new byte[value];
        this.a = array;
        this.b = 0;
        this.c = -1;
    }

    public final void a(long value, int value2) {
        long value3 = (1L << value2);
        int value4 = Long.compare(value, 0L);
        if (value4 < 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(value);
            stringBuffer.append(" out of range for ");
            stringBuffer.append(value2);
            stringBuffer.append(" bit value");
            String text = stringBuffer.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        int value5 = Long.compare(value, value3);
        if (value5 > 0) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(value);
            stringBuffer2.append(" out of range for ");
            stringBuffer2.append(value2);
            stringBuffer2.append(" bit value");
            String text2 = stringBuffer2.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
            throw illegalArgumentException2;
        }
    }

    public int b() {
        return this.b;
    }

    public void c(int value) {
        int value2 = this.b;
        if (value > value2) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("cannot jump past end of data");
            throw illegalArgumentException;
        }
        this.b = value;
    }

    public final void d(int value) {
        byte[] array = this.a;
        int length = array.length;
        int value2 = this.b;
        int value3 = (length - value2);
        if (value3 < value) {
            int length2 = array.length;
            int value4 = (length2 * 2);
            int value5 = (value2 + value);
            if (value4 >= value5) {
                byte[] array2 = new byte[value4];
                System.arraycopy((Object) array, 0, (Object) array2, 0, value2);
                this.a = array2;
                return;
            }
            int value6 = (value2 + value);
            byte[] array3 = new byte[value6];
            System.arraycopy((Object) array, 0, (Object) array3, 0, value2);
            this.a = array3;
            return;
        }
    }

    public byte[] e() {
        int value = this.b;
        byte[] array = new byte[value];
        byte[] array2 = this.a;
        System.arraycopy((Object) array2, 0, (Object) array, 0, value);
        return array;
    }

    public void f(byte[] array) {
        int length = array.length;
        this.g(array, 0, length);
    }

    public void g(byte[] array, int value, int value2) {
        this.d(value2);
        byte[] array2 = this.a;
        int value3 = this.b;
        System.arraycopy((Object) array, value, (Object) array2, value3, value2);
        int value4 = this.b;
        int value5 = (value4 + value2);
        this.b = value5;
    }

    public void h(byte[] array) {
        int length = array.length;
        if (length > 255) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Invalid counted string");
            throw illegalArgumentException;
        }
        int length2 = array.length;
        int value = (length2 + 1);
        this.d(value);
        byte[] array2 = this.a;
        int value2 = this.b;
        int value3 = (value2 + 1);
        this.b = value3;
        int length3 = array.length;
        int value4 = (255 & length3);
        byte value5 = (byte) value4;
        array2[value2] = value5;
        int length4 = array.length;
        this.g(array, 0, length4);
    }

    public void i(int value) {
        long value2 = (long) value;
        this.a(value2, 16);
        this.d(2);
        byte[] array = this.a;
        int value3 = this.b;
        int value4 = (value3 + 1);
        int value5 = (value >>> 8);
        int value6 = (value5 & 255);
        byte value7 = (byte) value6;
        array[value3] = value7;
        int value8 = (value3 + 2);
        this.b = value8;
        int value9 = (value & 255);
        byte value10 = (byte) value9;
        array[value4] = value10;
    }

    public void j(int value, int value2) {
        long value3 = (long) value;
        this.a(value3, 16);
        int value4 = this.b;
        int value5 = (value4 + -2);
        if (value2 > value5) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("cannot write past end of data");
            throw illegalArgumentException;
        }
        byte[] array = this.a;
        int value6 = (value2 + 1);
        int value7 = (value >>> 8);
        int value8 = (value7 & 255);
        byte value9 = (byte) value8;
        array[value2] = value9;
        int value10 = (value & 255);
        byte value11 = (byte) value10;
        array[value6] = value11;
    }

    public void k(long value) {
        this.a(value, 32);
        this.d(4);
        byte[] array = this.a;
        int value2 = this.b;
        int value3 = (value2 + 1);
        long value4 = (value >>> 24);
        long value5 = (value4 & 255L);
        int value6 = (int) value5;
        byte value7 = (byte) value6;
        array[value2] = value7;
        int value8 = (value2 + 2);
        long value9 = (value >>> 16);
        long value10 = (value9 & 255L);
        int value11 = (int) value10;
        byte value12 = (byte) value11;
        array[value3] = value12;
        int value13 = (value2 + 3);
        long value14 = (value >>> 8);
        long value15 = (value14 & 255L);
        int value16 = (int) value15;
        byte value17 = (byte) value16;
        array[value8] = value17;
        int value18 = (value2 + 4);
        this.b = value18;
        long value19 = (value & 255L);
        int value20 = (int) value19;
        byte value21 = (byte) value20;
        array[value13] = value21;
    }

    public void l(int value) {
        long value2 = (long) value;
        this.a(value2, 8);
        this.d(1);
        byte[] array = this.a;
        int value3 = this.b;
        int value4 = (value3 + 1);
        this.b = value4;
        int value5 = (value & 255);
        byte value6 = (byte) value5;
        array[value3] = value6;
    }
}
