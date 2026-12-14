package c6;

/** AesGcmKeyManager.java */
public class p$a extends j6.m {
    public p$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        o6.r item2 = (o6.r) item;
        b6.a item3 = this.c(item2);
        return item3;
    }

    public b6.a c(o6.r item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Y();
        byte[] array = item2.w();
        q6.e item3 = new q6.e(array);
        return item3;
    }
}
