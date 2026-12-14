package U6;

/** ModuleDescriptorImpl.kt */
public final class x$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final U6.x e;

    public x$b(U6.x item) {
        super(1);
        this.e = item;
    }

    public final R6.Q a(q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        U6.x item = this.e;
        U6.A item2 = U6.x.I0(item);
        U6.x item3 = this.e;
        H7.n item4 = U6.x.J0(item3);
        return item2.a(item3, fqName, item4);
    }

    public Object invoke(Object object) {
        q7.c item = (q7.c) object;
        R6.Q item2 = this.a(item);
        return item2;
    }
}
