package c6;

/** AesCtrKeyManager.java */
public class f$a extends j6.m {
    public f$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        o6.i item2 = (o6.i) item;
        q6.o item3 = this.c(item2);
        return item3;
    }

    public q6.o c(o6.i item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.a0();
        byte[] array = item2.w();
        o6.k item3 = item.b0();
        int value = item3.Y();
        q6.b item4 = new q6.b(array, value);
        return item4;
    }
}
