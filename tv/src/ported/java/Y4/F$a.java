package Y4;

/** KmsEnvelopeAeadKeyManager.java */
public class F$a extends f5.m {
    public F$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        k5.M item2 = (k5.M) item;
        X4.a item3 = this.c(item2);
        return item3;
    }

    public X4.a c(k5.M item) {
        k5.N item2 = item.Y();
        String text = item2.Y();
        X4.r item3 = X4.s.a(text);
        X4.a item4 = item3.b(text);
        k5.N item5 = item.Y();
        k5.G item6 = item5.X();
        Y4.E item7 = new Y4.E(item6, item4);
        return item7;
    }
}
