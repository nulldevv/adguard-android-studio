package c6;

/** AesEaxKeyManager.java */
public class h$a extends j6.m {
    public h$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        o6.l item2 = (o6.l) item;
        b6.a item3 = this.c(item2);
        return item3;
    }

    public b6.a c(o6.l item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Z();
        byte[] array = item2.w();
        o6.n item3 = item.a0();
        int value = item3.Y();
        q6.c item4 = new q6.c(array, value);
        return item4;
    }
}
