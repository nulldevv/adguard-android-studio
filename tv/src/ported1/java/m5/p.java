package m5;

/** NonceBasedStreamingAead.java */
public abstract class p implements X4.z {
    public p() {}

    public java.io.OutputStream a(java.io.OutputStream outputStream, byte[] array) {
        m5.x item = new m5.x(this, outputStream, array);
        return item;
    }

    public java.io.InputStream b(java.io.InputStream inputStream, byte[] array) {
        m5.w item = new m5.w(this, inputStream, array);
        return item;
    }

    public abstract int c();

    public abstract int d();

    public abstract int e();

    public abstract int f();

    public abstract m5.u g();

    public abstract m5.v h(byte[] array);
}
