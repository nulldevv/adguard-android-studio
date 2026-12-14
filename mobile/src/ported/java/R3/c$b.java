package R3;

/** LegacyHttpRequestExecutor.kt */
public final class c$b extends java.io.OutputStream {
    public final Q3.n e;

    public c$b(Q3.n sink) {
        super();
        kotlin.jvm.internal.p.g((Object) sink, "sink");
        this.e = sink;
    }

    public void write(int value) {
        byte value2 = (byte) value;
        byte[] array = new byte[1];
        array[0] = value2;
        this.write(array, 0, 1);
    }

    public void write(byte[] b, int value, int value2) {
        kotlin.jvm.internal.p.g((Object) b, "b");
        Q3.n item = this.e;
        item.a(b, value, value2);
    }
}
