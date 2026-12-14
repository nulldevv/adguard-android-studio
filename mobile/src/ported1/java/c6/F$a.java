package c6;

/** KmsEnvelopeAeadKeyManager.java */
public class F$a extends j6.m {
    public F$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        o6.M item2 = (o6.M) item;
        b6.a item3 = this.c(item2);
        return item3;
    }

    public b6.a c(o6.M item) {
        o6.N item2 = item.Y();
        String text = item2.Y();
        b6.r item3 = b6.s.a(text);
        b6.a item4 = item3.b(text);
        o6.N item5 = item.Y();
        o6.G item6 = item5.X();
        c6.E item7 = new c6.E(item6, item4);
        return item7;
    }
}
