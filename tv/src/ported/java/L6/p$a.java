package L6;

/** KProperty0Impl.kt */
public final class p$a extends L6.A$d implements I6.h$a {
    public final L6.p q;

    public p$a(L6.p property) {
        super();
        kotlin.jvm.internal.p.f((Object) property, "property");
        this.q = property;
    }

    public L6.A K() {
        L6.p item = this.M();
        return item;
    }

    public L6.p M() {
        return this.q;
    }

    public void N(Object object) {
        L6.p item = this.M();
        item.set(object);
    }

    public Object invoke(Object object) {
        this.N(object);
        m6.E item = m6.E.a;
        return item;
    }

    public I6.k n() {
        L6.p item = this.M();
        return item;
    }
}
