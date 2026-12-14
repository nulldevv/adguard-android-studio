package I7;

/** IntersectionTypeConstructor.kt */
public final class F$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final I7.F e;

    public F$a(I7.F item) {
        super(1);
        this.e = item;
    }

    public final I7.O a(J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        I7.F item = this.e;
        I7.F item2 = item.h(kotlinTypeRefiner);
        return item2.d();
    }

    public Object invoke(Object object) {
        J7.g item = (J7.g) object;
        I7.O item2 = this.a(item);
        return item2;
    }
}
