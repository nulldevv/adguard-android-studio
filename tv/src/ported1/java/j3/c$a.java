package j3;

/** UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
public final class c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final p2.M e;

    public c$a(p2.M item) {
        super(1);
        this.e = item;
    }

    public final void a(B6.a it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        p2.M item = this.e;
        p2.O item2 = item.getBackground();
        item2.a(it);
    }

    public Object invoke(Object object) {
        B6.a item = (B6.a) object;
        this.a(item);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
