package I4;

/** SceneDialogViewModel.kt */
public final class k$f$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I4.k e;

    public k$f$b(I4.k item) {
        super(1);
        this.e = item;
    }

    public final void a(y4.n policy) {
        kotlin.jvm.internal.p.g((Object) policy, "policy");
        I4.k item = this.e;
        I4.k$f$b$a item2 = new I4.k$f$b$a(item);
        y4.m item3 = new y4.m(policy, (t7.a) item2);
        I4.k.v(item, item3);
    }

    public Object invoke(Object object) {
        y4.n item = (y4.n) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
