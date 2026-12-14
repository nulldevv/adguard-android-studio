package c6;

/** AesGcmSivKeyManager.java */
public class u$a extends j6.m {
    public u$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        o6.t item2 = (o6.t) item;
        b6.a item3 = this.c(item2);
        return item3;
    }

    public b6.a c(o6.t item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Y();
        byte[] array = item2.w();
        e6.a item3 = new e6.a(array);
        return item3;
    }
}
