package L3;

/** RecyclerAdapter.kt */
public final class n$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final L3.n e;

    public n$h(L3.n item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(L3.v it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        L3.n item = this.e;
        L3.b item2 = L3.n.b(item);
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        y4.c item3 = it.b();
        Object object = item3.a();
        L3.n item4 = this.e;
        L3.b item5 = L3.n.b(item4);
        if (object != item5) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        L3.v item = (L3.v) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
