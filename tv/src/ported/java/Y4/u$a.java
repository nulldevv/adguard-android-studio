package Y4;

/** AesGcmSivKeyManager.java */
public class u$a extends f5.m {
    public u$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        k5.t item2 = (k5.t) item;
        X4.a item3 = this.c(item2);
        return item3;
    }

    public X4.a c(k5.t item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Y();
        byte[] array = item2.w();
        a5.a item3 = new a5.a(array);
        return item3;
    }
}
