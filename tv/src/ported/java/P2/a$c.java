package P2;

/** BaseUpdatableModule.kt */
public final class a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final B6.a e;

    public a$c(B6.a item) {
        super(1);
        this.e = item;
    }

    public final void a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        B6.a item = this.e;
        item.invoke();
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
