package I3;

/** SceneDialogViewModel.kt */
public final class k$f$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I3.k e;

    public k$f$b(I3.k item) {
        super(1);
        this.e = item;
    }

    public final void a(z3.l policy) {
        kotlin.jvm.internal.p.f((Object) policy, "policy");
        I3.k item = this.e;
        I3.k$f$b$a item2 = new I3.k$f$b$a(item);
        z3.k item3 = new z3.k(policy, (B6.a) item2);
        I3.k.v(item, item3);
    }

    public Object invoke(Object object) {
        z3.l item = (z3.l) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
