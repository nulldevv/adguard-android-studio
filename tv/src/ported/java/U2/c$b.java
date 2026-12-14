package U2;

/** LegacyHttpRequestExecutor.kt */
public final class c$b extends java.io.OutputStream {
    public final T2.n e;

    public c$b(T2.n sink) {
        super();
        kotlin.jvm.internal.p.f((Object) sink, "sink");
        this.e = sink;
    }

    public void write(int value) {
        byte value2 = (byte) value;
        byte[] array = new byte[1];
        array[0] = value2;
        this.write(array, 0, 1);
    }

    public void write(byte[] b, int value, int value2) {
        kotlin.jvm.internal.p.f((Object) b, "b");
        T2.n item = this.e;
        item.a(b, value, value2);
    }
}
