package p1;

/** FilteringLogStorageImpl.kt */
public final class d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final p1.d e;

    public d$b(p1.d item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.Set appSet) {
        kotlin.jvm.internal.p.f((Object) appSet, "appSet");
        p1.d item = this.e;
        a3.c item2 = p1.d.m(item);
        p1.d$b$a item3 = new p1.d$b$a(appSet);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.Set set = (java.util.Set) object;
        String text = this.a(set);
        return text;
    }
}
