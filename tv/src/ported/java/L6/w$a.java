package L6;

/** KProperty1Impl.kt */
public final class w$a extends L6.A$c implements I6.m$a {
    public final L6.w q;

    public w$a(L6.w property) {
        super();
        kotlin.jvm.internal.p.f((Object) property, "property");
        this.q = property;
    }

    public L6.A K() {
        L6.w item = this.M();
        return item;
    }

    public L6.w M() {
        return this.q;
    }

    public Object invoke(Object object) {
        L6.w item = this.M();
        return item.get(object);
    }

    public I6.k n() {
        L6.w item = this.M();
        return item;
    }
}
