package c6;

/** KmsAeadKeyManager.java */
public class D$a extends j6.m {
    public D$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        o6.K item2 = (o6.K) item;
        b6.a item3 = this.c(item2);
        return item3;
    }

    public b6.a c(o6.K item) {
        o6.L item2 = item.Y();
        String text = item2.X();
        b6.r item3 = b6.s.a(text);
        return item3.b(text);
    }
}
