package c6;

/** ChaCha20Poly1305KeyManager.java */
public class z$a extends j6.m {
    public z$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        o6.x item2 = (o6.x) item;
        b6.a item3 = this.c(item2);
        return item3;
    }

    public b6.a c(o6.x item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Y();
        byte[] array = item2.w();
        q6.i item3 = new q6.i(array);
        return item3;
    }
}
