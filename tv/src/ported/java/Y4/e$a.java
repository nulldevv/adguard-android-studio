package Y4;

/** AesCtrHmacAeadKeyManager.java */
public class e$a extends f5.m {
    public e$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        k5.d item2 = (k5.d) item;
        X4.a item3 = this.c(item2);
        return item3;
    }

    public X4.a c(k5.d item) {
        Y4.f item2 = new Y4.f();
        k5.i item3 = item.Z();
        Class type = m5.o.class;
        Object object = ((f5.d) item2).e((com.google.crypto.tink.shaded.protobuf.S) item3, type);
        m5.o item4 = (m5.o) object;
        g5.k item5 = new g5.k();
        k5.B item6 = item.a0();
        Class type2 = X4.t.class;
        Object object2 = ((f5.d) item5).e((com.google.crypto.tink.shaded.protobuf.S) item6, type2);
        X4.t item7 = (X4.t) object2;
        k5.B item8 = item.a0();
        k5.D item9 = item8.b0();
        int value = item9.a0();
        m5.j item10 = new m5.j(item4, item7, value);
        return item10;
    }
}
