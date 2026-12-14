package Y4;

/** AesCtrKeyManager.java */
public class f$a extends f5.m {
    public f$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        k5.i item2 = (k5.i) item;
        m5.o item3 = this.c(item2);
        return item3;
    }

    public m5.o c(k5.i item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.a0();
        byte[] array = item2.w();
        k5.k item3 = item.b0();
        int value = item3.Y();
        m5.b item4 = new m5.b(array, value);
        return item4;
    }
}
