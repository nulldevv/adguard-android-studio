package Y4;

/** AesGcmKeyManager.java */
public class p$a extends f5.m {
    public p$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        k5.r item2 = (k5.r) item;
        X4.a item3 = this.c(item2);
        return item3;
    }

    public X4.a c(k5.r item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Y();
        byte[] array = item2.w();
        m5.e item3 = new m5.e(array);
        return item3;
    }
}
