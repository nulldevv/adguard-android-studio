package Y4;

/** ChaCha20Poly1305KeyManager.java */
public class z$a extends f5.m {
    public z$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        k5.x item2 = (k5.x) item;
        X4.a item3 = this.c(item2);
        return item3;
    }

    public X4.a c(k5.x item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Y();
        byte[] array = item2.w();
        m5.i item3 = new m5.i(array);
        return item3;
    }
}
