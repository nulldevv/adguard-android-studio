package Z8;

/** Buffer.kt */
public final class b$a implements java.io.Closeable {
    public Z8.b e;
    public boolean i;
    public Z8.o j;
    public long k;
    public byte[] l;
    public int m;
    public int n;

    public b$a() {
        this.k = -1L;
        this.m = -1;
        this.n = -1;
    }

    public void close() {
        Z8.b item = this.e;
        if (item == null) {
            String text = "not attached to a buffer".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text);
            throw illegalStateException;
        }
        this.e = null;
        this.i((Z8.o) null);
        this.k = -1L;
        this.l = null;
        this.m = -1;
        this.n = -1;
    }

    public final long f(int value) {
        if (value <= 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("minByteCount <= 0: ");
            stringBuilder.append(value);
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        if (value > 8192) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("minByteCount > Segment.SIZE: ");
            stringBuilder2.append(value);
            String text3 = stringBuilder2.toString();
            String text4 = text3.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text4);
            throw illegalArgumentException2;
        }
        Z8.b item = this.e;
        if (item == null) {
            String text5 = "not attached to a buffer".toString();
            IllegalStateException illegalStateException = new IllegalStateException(text5);
            throw illegalStateException;
        }
        boolean flag = this.i;
        if (!flag) {
            String text6 = "expandBuffer() only permitted for read/write buffers".toString();
            IllegalStateException illegalStateException2 = new IllegalStateException(text6);
            throw illegalStateException2;
        }
        long value2 = item.V0();
        Z8.o item2 = item.Y0(value);
        int value3 = item2.c;
        int value4 = (8192 - value3);
        item2.c = 8192;
        long value5 = (long) value4;
        long value6 = (value2 + value5);
        item.U0(value6);
        this.i(item2);
        this.k = value2;
        byte[] array = item2.a;
        this.l = array;
        int value7 = (8192 - value4);
        this.m = value7;
        this.n = 8192;
        return value5;
    }

    public final void i(Z8.o item) {
        this.j = item;
    }
}
