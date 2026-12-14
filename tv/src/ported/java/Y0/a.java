package Y0;

/** PeriodicStatisticsMergeJobFactory.kt */
public final class a implements O2.b {
    public static final Y0.a$a b;
    public final W0.d a;

    static {
        Y0.a$a item = new Y0.a$a((kotlin.jvm.internal.h) null);
        b = item;
    }

    public a(W0.d statisticsManager) {
        kotlin.jvm.internal.p.f((Object) statisticsManager, "statisticsManager");
        this.a = statisticsManager;
    }

    public com.adguard.mobile.multikit.common.management.periodic_job.b a(O2.a item) {
        Y0.b item2 = (Y0.b) item;
        return this.b(item2);
    }

    public com.adguard.mobile.multikit.common.management.periodic_job.b b(Y0.b id) {
        kotlin.jvm.internal.p.f((Object) id, "id");
        int[] array = Y0.a$c.a;
        int value = ((Enum) id).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            W0.d item = this.a;
            Y0.a$b item2 = new Y0.a$b(item);
            return item2;
        }
        if (value2 != 2) {
            m6.l item3 = new m6.l();
            throw item3;
        }
        return null;
    }
}
