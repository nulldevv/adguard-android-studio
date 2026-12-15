package lowered.I2;

/** AppDetailsViewModel.kt (I2.i$l) */
public final class AppDetailsViewModel$l {
    /** LI2/i; */
    public Object e;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;

    /** <init>(LI2/i;ZZZZZ)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        int iA1 = 0;
        ((api.I2.AppDetailsViewModel$l) self).e = arg1;
        ((api.I2.AppDetailsViewModel$l) self).i = arg2;
        ((api.I2.AppDetailsViewModel$l) self).j = arg3;
        ((api.I2.AppDetailsViewModel$l) self).k = arg4;
        ((api.I2.AppDetailsViewModel$l) self).l = arg5;
        ((api.I2.AppDetailsViewModel$l) self).m = arg6;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.AppDetailsViewModel$l) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AppDetailsViewModel$l) self).e;
                    o0 = api.I2.AppDetailsViewModel.h(o0);
                    if (o0 == null) { block = 13; continue; }
                case 1:
                    i1 = ((api.I2.AppDetailsViewModel$l) self).i;
                    o2 = ((api.I2.AppDetailsViewModel$l) self).e;
                    i3 = ((api.I2.AppDetailsViewModel$l) self).j;
                    i4 = ((api.I2.AppDetailsViewModel$l) self).k;
                    i5 = ((api.I2.AppDetailsViewModel$l) self).l;
                    i6 = ((api.I2.AppDetailsViewModel$l) self).m;
                    i0 = ((api.java.lang.Number) o0).intValue();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.I2.AppDetailsViewModel.d(o2);
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).d7(i0);
                    ((api.m3.Future) o1).c();
                case 3:
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.I2.AppDetailsViewModel.d(o2);
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).Q6(i0);
                    ((api.m3.Future) o1).c();
                case 5:
                    if (i4 == 0) { block = 8; continue; }
                case 6:
                    o1 = api.I2.AppDetailsViewModel.f(o2);
                    o1 = ((api.J.HttpsFilteringManager) o1).p8(i0);
                    ((api.m3.Future) o1).c();
                    o1 = api.I2.AppDetailsViewModel.c(o2);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o3 = api.I2.AppDetailsViewModel.f(o2);
                    o3 = ((api.J.HttpsFilteringManager) o3).C1();
                    ((api.J.HttpsFilteringChecker) o1).e(o3);
                case 8:
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    o1 = api.I2.AppDetailsViewModel.g(o2);
                    o1 = ((api.I0.OutboundProxyManager) o1).V8(i0);
                    ((api.m3.Future) o1).c();
                case 10:
                    if (i6 == 0) { block = 12; continue; }
                case 11:
                    o1 = api.I2.AppDetailsViewModel.e(o2);
                    i3 = 0;
                    o3 = null;
                    o1 = ((api.H.FirewallManager) o1).U6(i0, o3);
                    ((api.m3.Future) o1).c();
                    o1 = api.I2.AppDetailsViewModel.e(o2);
                    o1 = ((api.H.FirewallManager) o1).T7(i0, o3);
                    ((api.m3.Future) o1).c();
                    o1 = api.I2.AppDetailsViewModel.e(o2);
                    o1 = ((api.H.FirewallManager) o1).e5(i0, o3);
                    ((api.m3.Future) o1).c();
                    o1 = api.I2.AppDetailsViewModel.e(o2);
                    o1 = ((api.H.FirewallManager) o1).k7(i0, o3);
                    ((api.m3.Future) o1).c();
                    o1 = api.I2.AppDetailsViewModel.e(o2);
                    o1 = ((api.H.FirewallManager) o1).Z5(i0, o3);
                    ((api.m3.Future) o1).c();
                case 12:
                    api.I2.AppDetailsViewModel.j(o2, i0);
                case 13:
                    return;
            }
        }
    }
}
