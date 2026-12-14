package g4;

/** PreferencesAdapterBootstrapDecorator.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final m3.N e;

    public a$a(m3.N item) {
        super(1);
        this.e = item;
    }

    public final void a(t7.a it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        m3.N item = this.e;
        m3.P item2 = item.getBackground();
        item2.d(it);
    }

    public Object invoke(Object object) {
        t7.a item = (t7.a) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
