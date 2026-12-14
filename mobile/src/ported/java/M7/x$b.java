package M7;

/** ModuleDescriptorImpl.kt */
public final class x$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final M7.x e;

    public x$b(M7.x item) {
        super(1);
        this.e = item;
    }

    public final J7.Q a(i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        M7.x item = this.e;
        M7.A item2 = M7.x.I0(item);
        M7.x item3 = this.e;
        z8.n item4 = M7.x.J0(item3);
        return item2.a(item3, fqName, item4);
    }

    public Object invoke(Object object) {
        i8.c item = (i8.c) object;
        J7.Q item2 = this.a(item);
        return item2;
    }
}
