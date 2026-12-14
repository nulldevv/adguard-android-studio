package l5;

/** AesGcmHkdfStreamingKeyManager.java */
public class b$a extends f5.m {
    public b$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        k5.o item2 = (k5.o) item;
        X4.z item3 = this.c(item2);
        return item3;
    }

    public X4.z c(k5.o item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Z();
        byte[] array = item2.w();
        k5.q item3 = item.a0();
        k5.A item4 = item3.c0();
        String text = l5.f.a(item4);
        k5.q item5 = item.a0();
        int value = item5.b0();
        k5.q item6 = item.a0();
        int value2 = item6.Z();
        m5.d item7 = new m5.d(array, text, value, value2, 0);
        return item7;
    }
}
