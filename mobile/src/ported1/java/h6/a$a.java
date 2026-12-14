package h6;

/** AesSivKeyManager.java */
public class a$a extends j6.m {
    public a$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        o6.v item2 = (o6.v) item;
        b6.e item3 = this.c(item2);
        return item3;
    }

    public b6.e c(o6.v item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Y();
        byte[] array = item2.w();
        q6.f item3 = new q6.f(array);
        return item3;
    }
}
