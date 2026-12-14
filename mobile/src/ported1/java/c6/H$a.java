package c6;

/** XChaCha20Poly1305KeyManager.java */
public class H$a extends j6.m {
    public H$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        o6.Q item2 = (o6.Q) item;
        b6.a item3 = this.c(item2);
        return item3;
    }

    public b6.a c(o6.Q item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Y();
        byte[] array = item2.w();
        q6.A item3 = new q6.A(array);
        return item3;
    }
}
