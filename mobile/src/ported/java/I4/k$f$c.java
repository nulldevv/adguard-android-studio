package I4;

/** SceneDialogViewModel.kt */
public final class k$f$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I4.k e;

    public k$f$c(I4.k item) {
        super(1);
        this.e = item;
    }

    public final void a(y4.l policy) {
        kotlin.jvm.internal.p.g((Object) policy, "policy");
        I4.k item = this.e;
        I4.k.u(item, policy);
    }

    public Object invoke(Object object) {
        y4.l item = (y4.l) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
