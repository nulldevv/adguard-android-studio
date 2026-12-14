package Y4;

/** KmsAeadKeyManager.java */
public class D$a extends f5.m {
    public D$a(Class type) {
        super(type);
    }

    public Object a(com.google.crypto.tink.shaded.protobuf.S item) {
        k5.K item2 = (k5.K) item;
        X4.a item3 = this.c(item2);
        return item3;
    }

    public X4.a c(k5.K item) {
        k5.L item2 = item.Y();
        String text = item2.X();
        X4.r item3 = X4.s.a(text);
        return item3.b(text);
    }
}
