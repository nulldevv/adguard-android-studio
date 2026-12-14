package Y4;

/** AesEaxKeyManager.java */
public class h$a extends f5.m {
    public h$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        k5.l item2 = (k5.l) item;
        X4.a item3 = this.c(item2);
        return item3;
    }

    public X4.a c(k5.l item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Z();
        byte[] array = item2.w();
        k5.n item3 = item.a0();
        int value = item3.Y();
        m5.c item4 = new m5.c(array, value);
        return item4;
    }
}
