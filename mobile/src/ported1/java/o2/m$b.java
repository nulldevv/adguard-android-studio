package o2;

/** CatalogSupply.kt */
public final class m$b extends kotlin.jvm.internal.r implements t7.a {
    public final o2.m e;

    public m$b(o2.m item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        o2.m item = this.e;
        m3.e item2 = o2.m.b(item);
        o2.m item3 = this.e;
        java.util.ArrayList arrayList = o2.m.e(item3);
        m3.e$a.c(item2, (java.util.List) arrayList, false, 2, (Object) null);
        o2.m item4 = this.e;
        m3.H item5 = o2.m.c(item4);
        if (item5 == null) {
            return;
        }
        item5.cancel();
    }
}
