package Y4;

/** XChaCha20Poly1305KeyManager.java */
public class H$a extends f5.m {
    public H$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        k5.Q item2 = (k5.Q) item;
        X4.a item3 = this.c(item2);
        return item3;
    }

    public X4.a c(k5.Q item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Y();
        byte[] array = item2.w();
        m5.A item3 = new m5.A(array);
        return item3;
    }
}
