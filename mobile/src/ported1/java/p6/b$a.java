package p6;

/** AesGcmHkdfStreamingKeyManager.java */
public class b$a extends j6.m {
    public b$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        o6.o item2 = (o6.o) item;
        b6.z item3 = this.c(item2);
        return item3;
    }

    public b6.z c(o6.o item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Z();
        byte[] array = item2.w();
        o6.q item3 = item.a0();
        o6.A item4 = item3.c0();
        String text = p6.f.a(item4);
        o6.q item5 = item.a0();
        int value = item5.b0();
        o6.q item6 = item.a0();
        int value2 = item6.Z();
        q6.d item7 = new q6.d(array, text, value, value2, 0);
        return item7;
    }
}
