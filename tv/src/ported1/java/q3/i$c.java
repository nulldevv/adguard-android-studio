package q3;

/** MigrationManagerImpl.kt */
public final class i$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.F e;

    public i$c(kotlin.jvm.internal.F item) {
        super(1);
        this.e = item;
    }

    public final void a(String it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        kotlin.jvm.internal.F item = this.e;
        item.e = it;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        m6.E item = m6.E.a;
        return item;
    }
}
