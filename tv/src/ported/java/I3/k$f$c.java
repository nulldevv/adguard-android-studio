package I3;

/** SceneDialogViewModel.kt */
public final class k$f$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I3.k e;

    public k$f$c(I3.k item) {
        super(1);
        this.e = item;
    }

    public final void a(z3.j policy) {
        kotlin.jvm.internal.p.f((Object) policy, "policy");
        I3.k item = this.e;
        I3.k.u(item, policy);
    }

    public Object invoke(Object object) {
        z3.j item = (z3.j) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
