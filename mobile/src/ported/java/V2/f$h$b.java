package V2;

/** CompanyStatisticsViewModel.kt */
public final class f$h$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final V2.f$a e;

    public f$h$b(V2.f$a item) {
        super(2);
        this.e = item;
    }

    public final void a(String domain, c1.g stats) {
        kotlin.jvm.internal.p.g((Object) domain, "domain");
        kotlin.jvm.internal.p.g((Object) stats, "stats");
        V2.f$a item = this.e;
        java.util.HashMap hashMap = item.m();
        ((java.util.Map) hashMap).put((Object) domain, (Object) stats);
    }

    public Object invoke(Object object, Object object2) {
        String text = (String) object;
        c1.g item = (c1.g) object2;
        this.a(text, item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
