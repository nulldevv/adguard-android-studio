package V2;
import h.d$d;
import e7.E;
import c1.c;
import W2.a;
import V2.f$a;

/** CompanyStatisticsViewModel.kt */
public final class f$h$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final java.util.Map e;
    public final f$a i;

    public f$h$a(java.util.Map map, f$a item) {
        super(2);
        this.e = map;
        this.i = item;
    }

    public final void a(String appName, c stats) {
        kotlin.jvm.internal.p.g((Object) appName, "appName");
        kotlin.jvm.internal.p.g((Object) stats, "stats");
        java.util.Map map = this.e;
        Object object = map.get((Object) appName);
        d$d item = (d$d) object;
        if (item != null) {
            f$a item2 = this.i;
            java.util.HashMap hashMap = item2.c();
            long value = stats.a();
            long value2 = stats.c();
            long value3 = stats.b();
            a item3 = new a(item, value, value2, value3);
            ((java.util.Map) hashMap).put((Object) appName, (Object) item3);
            return;
        }
    }

    public Object invoke(Object object, Object object2) {
        String text = (String) object;
        c item = (c) object2;
        this.a(text, item);
        E item2 = E.a;
        return item2;
    }
}
