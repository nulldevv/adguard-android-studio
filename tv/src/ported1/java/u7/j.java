package u7;

/** OverridingStrategy.kt */
public abstract class j extends u7.k {
    public j() {
        super();
    }

    public void b(R6.b first, R6.b second) {
        kotlin.jvm.internal.p.f((Object) first, "first");
        kotlin.jvm.internal.p.f((Object) second, "second");
        this.e(first, second);
    }

    public void c(R6.b fromSuper, R6.b fromCurrent) {
        kotlin.jvm.internal.p.f((Object) fromSuper, "fromSuper");
        kotlin.jvm.internal.p.f((Object) fromCurrent, "fromCurrent");
        this.e(fromSuper, fromCurrent);
    }

    public abstract void e(R6.b item, R6.b item2);
}
