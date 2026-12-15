package lowered.I2;

/** AppsManagementViewModel.kt (I2.k$q) */
public final class AppsManagementViewModel$q {
    public boolean e;
    /** LI2/k; */
    public Object i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;

    /** <init>(ZLI2/k;ZZZZ)V */
    public static void initialize(Object self, int arg1, Object arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        Object oA1 = null;
        ((api.I2.AppsManagementViewModel$q) self).e = arg1;
        ((api.I2.AppsManagementViewModel$q) self).i = arg2;
        ((api.I2.AppsManagementViewModel$q) self).j = arg3;
        ((api.I2.AppsManagementViewModel$q) self).k = arg4;
        ((api.I2.AppsManagementViewModel$q) self).l = arg5;
        ((api.I2.AppsManagementViewModel$q) self).m = arg6;
        arg1 = 0;
        oA1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.AppsManagementViewModel$q) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I2.AppsManagementViewModel$q) self).e;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.I2.AppsManagementViewModel$q) self).i;
                    o0 = api.I2.AppsManagementViewModel.f(o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).X4();
                    ((api.m3.Future) o0).c();
                case 2:
                    i0 = ((api.I2.AppsManagementViewModel$q) self).j;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.I2.AppsManagementViewModel$q) self).i;
                    o0 = api.I2.AppsManagementViewModel.f(o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).s9();
                    ((api.m3.Future) o0).c();
                case 4:
                    i0 = ((api.I2.AppsManagementViewModel$q) self).k;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.I2.AppsManagementViewModel$q) self).i;
                    o0 = api.I2.AppsManagementViewModel.h(o0);
                    o0 = ((api.J.HttpsFilteringManager) o0).i7();
                    ((api.m3.Future) o0).c();
                case 6:
                    i0 = ((api.I2.AppsManagementViewModel$q) self).l;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.I2.AppsManagementViewModel$q) self).i;
                    o0 = api.I2.AppsManagementViewModel.i(o0);
                    o0 = ((api.I0.OutboundProxyManager) o0).f6();
                    ((api.m3.Future) o0).c();
                case 8:
                    i0 = ((api.I2.AppsManagementViewModel$q) self).m;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.I2.AppsManagementViewModel$q) self).i;
                    o0 = api.I2.AppsManagementViewModel.g(o0);
                    ((api.H.FirewallManager) o0).V9();
                case 10:
                    o0 = ((api.I2.AppsManagementViewModel$q) self).i;
                    api.I2.AppsManagementViewModel.o(o0);
                    return;
            }
        }
    }
}
