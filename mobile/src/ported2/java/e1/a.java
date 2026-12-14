package e1;

/** PeriodicStatisticsMergeJobFactory.kt */
public final class a implements L3.b {
    public static final e1.a$a b;
    public final c1.n a;

    static {
        e1.a$a item = new e1.a$a((kotlin.jvm.internal.h) null);
        b = item;
    }

    public a(c1.n statisticsManager) {
        kotlin.jvm.internal.p.g((Object) statisticsManager, "statisticsManager");
        this.a = statisticsManager;
    }

    public com.adguard.mobile.multikit.common.management.periodic_job.b a(L3.a item) {
        e1.b item2 = (e1.b) item;
        return this.b(item2);
    }

    public com.adguard.mobile.multikit.common.management.periodic_job.b b(e1.b id) {
        kotlin.jvm.internal.p.g((Object) id, "id");
        int[] array = e1.a$c.a;
        int value = ((Enum) id).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            c1.n item = this.a;
            e1.a$b item2 = new e1.a$b(item);
            return item2;
        }
        if (value2 != 2) {
            e7.l item3 = new e7.l();
            throw item3;
        }
        return null;
    }
}
