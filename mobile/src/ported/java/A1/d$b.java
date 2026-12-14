package A1;

/** FilteringLogStorageImpl.kt */
public final class d$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final A1.d e;

    public d$b(A1.d item) {
        super(1);
        this.e = item;
    }

    public final String a(java.util.Set appSet) {
        kotlin.jvm.internal.p.g((Object) appSet, "appSet");
        A1.d item = this.e;
        X3.c item2 = A1.d.a(item);
        A1.d$b$a item3 = new A1.d$b$a(appSet);
        return item2.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        java.util.Set set = (java.util.Set) object;
        String text = this.a(set);
        return text;
    }
}
