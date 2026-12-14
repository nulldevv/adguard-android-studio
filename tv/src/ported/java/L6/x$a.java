package L6;

/** KProperty2Impl.kt */
public final class x$a extends L6.A$c implements I6.k$b, kotlin.jvm.functions.Function2 {
    public final L6.x q;

    public x$a(L6.x property) {
        super();
        kotlin.jvm.internal.p.f((Object) property, "property");
        this.q = property;
    }

    public L6.A K() {
        L6.x item = this.M();
        return item;
    }

    public L6.x M() {
        return this.q;
    }

    public Object invoke(Object object, Object object2) {
        L6.x item = this.M();
        return item.Q(object, object2);
    }

    public I6.k n() {
        L6.x item = this.M();
        return item;
    }
}
