package m8;

/** OverridingStrategy.kt */
public abstract class j extends m8.k {
    public j() {
        super();
    }

    public void b(J7.b first, J7.b second) {
        kotlin.jvm.internal.p.g((Object) first, "first");
        kotlin.jvm.internal.p.g((Object) second, "second");
        this.e(first, second);
    }

    public void c(J7.b fromSuper, J7.b fromCurrent) {
        kotlin.jvm.internal.p.g((Object) fromSuper, "fromSuper");
        kotlin.jvm.internal.p.g((Object) fromCurrent, "fromCurrent");
        this.e(fromSuper, fromCurrent);
    }

    public abstract void e(J7.b item, J7.b item2);
}
