package V2;

/** RecentActivityViewModel.kt */
public final class l$n$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V2.l e;
    public final boolean i;

    public l$n$b(V2.l item, boolean flag) {
        super(1);
        this.e = item;
        this.i = flag;
    }

    public final V2.l$i a(e7.n item) {
        kotlin.jvm.internal.p.g((Object) item, "<name for destructuring parameter 0>");
        Object object = item.a();
        Number number = (Number) object;
        long value = number.longValue();
        Object object2 = item.b();
        G.h item2 = (G.h) object2;
        V2.l item3 = this.e;
        boolean flag = this.i;
        return V2.l.L(item3, item2, value, flag);
    }

    public Object invoke(Object object) {
        e7.n item = (e7.n) object;
        V2.l$i item2 = this.a(item);
        return item2;
    }
}
