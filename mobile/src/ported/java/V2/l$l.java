package V2;

/** RecentActivityViewModel.kt */
public final class l$l extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final java.util.Set e;

    public l$l(java.util.Set set) {
        super(1);
        this.e = set;
    }

    public final Boolean invoke(e7.n item) {
        kotlin.jvm.internal.p.g((Object) item, "<name for destructuring parameter 0>");
        Object object = item.b();
        G.h item2 = (G.h) object;
        java.util.Set set = this.e;
        String text = G.j.a(item2);
        boolean flag = set.add((Object) text);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        e7.n item = (e7.n) object;
        Boolean item2 = this.invoke(item);
        return item2;
    }
}
