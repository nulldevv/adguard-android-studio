package n4;

/** MigrationManagerImpl.kt */
public final class i$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;

    public i$c(kotlin.jvm.internal.G item) {
        super(1);
        this.e = item;
    }

    public final void a(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        kotlin.jvm.internal.G item = this.e;
        item.e = it;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        this.a(text);
        e7.E item = e7.E.a;
        return item;
    }
}
