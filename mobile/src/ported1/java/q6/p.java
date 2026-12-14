package q6;

/** NonceBasedStreamingAead.java */
public abstract class p implements b6.z {
    public p() {}

    public java.io.OutputStream a(java.io.OutputStream outputStream, byte[] array) {
        q6.x item = new q6.x(this, outputStream, array);
        return item;
    }

    public java.io.InputStream b(java.io.InputStream inputStream, byte[] array) {
        q6.w item = new q6.w(this, inputStream, array);
        return item;
    }

    public abstract int c();

    public abstract int d();

    public abstract int e();

    public abstract int f();

    public abstract q6.u g();

    public abstract q6.v h(byte[] array);
}
