package A8;

/** IntersectionTypeConstructor.kt */
public final class F$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final A8.F e;

    public F$a(A8.F item) {
        super(1);
        this.e = item;
    }

    public final A8.O a(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        A8.F item = this.e;
        A8.F item2 = item.h(kotlinTypeRefiner);
        return item2.d();
    }

    public Object invoke(Object object) {
        B8.g item = (B8.g) object;
        A8.O item2 = this.a(item);
        return item2;
    }
}
