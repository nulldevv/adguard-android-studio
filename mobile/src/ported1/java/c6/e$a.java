package c6;

/** AesCtrHmacAeadKeyManager.java */
public class e$a extends j6.m {
    public e$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        o6.d item2 = (o6.d) item;
        b6.a item3 = this.c(item2);
        return item3;
    }

    public b6.a c(o6.d item) {
        c6.f item2 = new c6.f();
        o6.i item3 = item.Z();
        Class type = q6.o.class;
        Object object = ((j6.d) item2).e((com.google.crypto.tink.shaded.protobuf.S) item3, type);
        q6.o item4 = (q6.o) object;
        k6.k item5 = new k6.k();
        o6.B item6 = item.a0();
        Class type2 = b6.t.class;
        Object object2 = ((j6.d) item5).e((com.google.crypto.tink.shaded.protobuf.S) item6, type2);
        b6.t item7 = (b6.t) object2;
        o6.B item8 = item.a0();
        o6.D item9 = item8.b0();
        int value = item9.a0();
        q6.j item10 = new q6.j(item4, item7, value);
        return item10;
    }
}
