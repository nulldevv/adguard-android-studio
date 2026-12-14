package D7;

/** KProperty0Impl.kt */
public final class p$a extends D7.A$d implements A7.h$a {
    public final D7.p q;

    public p$a(D7.p property) {
        super();
        kotlin.jvm.internal.p.g((Object) property, "property");
        this.q = property;
    }

    public D7.A K() {
        D7.p item = this.M();
        return item;
    }

    public D7.p M() {
        return this.q;
    }

    public void N(Object object) {
        D7.p item = this.M();
        item.set(object);
    }

    public A7.k b() {
        D7.p item = this.M();
        return item;
    }

    public Object invoke(Object object) {
        this.N(object);
        e7.E item = e7.E.a;
        return item;
    }
}
