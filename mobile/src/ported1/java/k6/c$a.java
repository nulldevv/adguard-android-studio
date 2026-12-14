package k6;

/** AesCmacKeyManager.java */
public class c$a extends j6.m {
    public c$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        o6.a item2 = (o6.a) item;
        b6.t item3 = this.c(item2);
        return item3;
    }

    public b6.t c(o6.a item) {
        com.google.crypto.tink.shaded.protobuf.h item2 = item.Z();
        byte[] array = item2.w();
        q6.q item3 = new q6.q(array);
        o6.c item4 = item.a0();
        int value = item4.Y();
        q6.s item5 = new q6.s((n6.a) item3, value);
        return item5;
    }
}
