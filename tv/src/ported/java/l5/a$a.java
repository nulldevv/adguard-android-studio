package l5;

/** AesCtrHmacStreamingKeyManager.java */
public class a$a extends f5.m {
    public a$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        k5.f item2 = (k5.f) item;
        X4.z item3 = this.c(item2);
        return item3;
    }

    public X4.z c(k5.f item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Z();
        byte[] array = item2.w();
        k5.h item3 = item.a0();
        k5.A item4 = item3.d0();
        String text = l5.f.a(item4);
        k5.h item5 = item.a0();
        int value = item5.c0();
        k5.h item6 = item.a0();
        k5.D item7 = item6.e0();
        k5.A item8 = item7.Z();
        String text2 = l5.f.a(item8);
        k5.h item9 = item.a0();
        k5.D item10 = item9.e0();
        int value2 = item10.a0();
        k5.h item11 = item.a0();
        int value3 = item11.a0();
        m5.a item12 = new m5.a(array, text, value, text2, value2, value3, 0);
        return item12;
    }
}
