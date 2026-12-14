package U0;

/** SettingsManagerImpl.kt */
public final class b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final U0.b e;

    public b$c(U0.b item) {
        super(1);
        this.e = item;
    }

    public final void a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        U0.b item = this.e;
        t1.x item2 = U0.b.S1(item);
        item2.s(it);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        m6.E item = m6.E.a;
        return item;
    }
}
