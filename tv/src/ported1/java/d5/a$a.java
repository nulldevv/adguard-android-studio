package d5;

/** AesSivKeyManager.java */
public class a$a extends f5.m {
    public a$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        k5.v item2 = (k5.v) item;
        X4.e item3 = this.c(item2);
        return item3;
    }

    public X4.e c(k5.v item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Y();
        byte[] array = item2.w();
        m5.f item3 = new m5.f(array);
        return item3;
    }
}
