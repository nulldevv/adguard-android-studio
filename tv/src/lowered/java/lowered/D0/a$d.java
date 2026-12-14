package lowered.D0;

/** D0.a$d */
public final class a$d {

    /** <init>(Le1/d;J)V */
    public static void initialize(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i9 = 0, i10 = 0, i11 = 0, i13 = 0, i15 = 0, i16 = 0;
        long l5 = 0L, l7 = 0L;
        o0 = arg1;
        o1 = "updateManager";
        api.kotlin.jvm.internal.p.f(o0, o1);
        o3 = api.D0.b.CrLiteDbUpdate;
        o12 = api.D0.a$d$a.$allocate();
        ((api.D0.a$d$a) o12).$init(o0);
        o14 = api.D0.a$d$b.$allocate();
        ((api.D0.a$d$b) o14).$init(o0);
        i15 = 368;
        i16 = 0;
        o16 = null;
        o4 = api.com.adguard.android.management.periodic_update.PeriodicUpdateWorker.class;
        l7 = 1800000L;
        i9 = 0;
        o9 = null;
        i10 = 0;
        o10 = null;
        i11 = 0;
        o11 = null;
        i13 = 0;
        o13 = null;
        o2 = self;
        l5 = arg2;
        ((api.com.adguard.mobile.multikit.common.management.periodic_job.b) o2).$init(o3, o4, l5, l7, o9, o10, o11, o12, o13, o14, i15, o16);
        return;
    }
}
