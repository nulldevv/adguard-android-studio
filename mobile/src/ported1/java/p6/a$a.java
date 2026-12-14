package p6;

/** AesCtrHmacStreamingKeyManager.java */
public class a$a extends j6.m {
    public a$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        o6.f item2 = (o6.f) item;
        b6.z item3 = this.c(item2);
        return item3;
    }

    public b6.z c(o6.f item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Z();
        byte[] array = item2.w();
        o6.h item3 = item.a0();
        o6.A item4 = item3.d0();
        String text = p6.f.a(item4);
        o6.h item5 = item.a0();
        int value = item5.c0();
        o6.h item6 = item.a0();
        o6.D item7 = item6.e0();
        o6.A item8 = item7.Z();
        String text2 = p6.f.a(item8);
        o6.h item9 = item.a0();
        o6.D item10 = item9.e0();
        int value2 = item10.a0();
        o6.h item11 = item.a0();
        int value3 = item11.a0();
        q6.a item12 = new q6.a(array, text, value, text2, value2, value3, 0);
        return item12;
    }
}
