package g5;

/** AesCmacKeyManager.java */
public class c$a extends f5.m {
    public c$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        k5.a item2 = (k5.a) item;
        X4.t item3 = this.c(item2);
        return item3;
    }

    public X4.t c(k5.a item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Z();
        byte[] array = item2.w();
        m5.q item3 = new m5.q(array);
        k5.c item4 = item.a0();
        int value = item4.Y();
        m5.s item5 = new m5.s((j5.a) item3, value);
        return item5;
    }
}
