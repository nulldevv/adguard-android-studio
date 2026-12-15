package lowered.I2;

/** ProtectionViewModel.kt (I2.U$e) */
public final class ProtectionViewModel$e {
    /** LI2/U; */
    public Object e;
    /** Lz/e; */
    public Object i;

    /** <init>(LI2/U;Lz/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.ProtectionViewModel$e) self).e = arg1;
        ((api.I2.ProtectionViewModel$e) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.ProtectionViewModel$e) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null, o10 = null, o11 = null, o16 = null, o17 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.I2.ProtectionViewModel$e) o0).e;
                    o1 = api.I2.ProtectionViewModel.d(o1);
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getAnnoyanceFilterIdsWithConsentReceived();
                    o2 = ((api.I2.ProtectionViewModel$e) o0).e;
                    o2 = api.I2.ProtectionViewModel.d(o2);
                    o3 = api.com.adguard.android.model.filter.FilterGroup.Annoyances;
                    o2 = ((api.com.adguard.android.management.filtering.FilteringManager) o2).X5(o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 4; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    o5 = ((api.p1.FilterWithMeta) o5).c();
                    i5 = ((api.p1.FilterMeta) o5).a();
                    if (i5 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 1; continue;
                case 4:
                    o11 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o11).$init();
                    o2 = ((api.java.lang.Iterable) o3).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    i4 = 1;
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.p1.FilterWithMeta.class);
                    i5 = ((api.p1.FilterWithMeta) o5).b();
                    o5 = api.java.lang.Integer.valueOf(i5);
                    i5 = ((api.java.util.Set) o1).contains(o5);
                    i4 = i4 ^ i5;
                    if (i4 == 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o11).add(o3);
                    block = 5; continue;
                case 8:
                    o1 = ((api.I2.ProtectionViewModel$e) o0).e;
                    o1 = api.I2.ProtectionViewModel.h(o1);
                    i15 = ((api.Q0.ProcessManager) o1).b();
                    o1 = ((api.I2.ProtectionViewModel$e) o0).e;
                    o1 = ((api.I2.ProtectionViewModel) o1).getConfigurationLiveData();
                    o1 = ((api.androidx.lifecycle.LiveData) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.I2.ProtectionViewModel$b.class);
                    if (o1 == null) { block = 12; continue; }
                case 9:
                    i1 = ((api.I2.ProtectionViewModel$b) o1).getUsageAccessGiven();
                    if (i1 != 0) { block = 12; continue; }
                case 10:
                    if (i15 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.I2.ProtectionViewModel$e) o0).e;
                    o2 = api.z.EventName.FirewallActivated;
                    o3 = ((api.I2.ProtectionViewModel$e) o0).i;
                    ((api.M5.TelemetryViewModel) o1).a(o2, o3);
                case 12:
                    o1 = ((api.I2.ProtectionViewModel$e) o0).e;
                    o1 = api.I2.ProtectionViewModel.g(o1);
                    i2 = 3;
                    i3 = 0;
                    o3 = null;
                    o1 = api.K0.PlusManager$b.a(o1, o3, o3, i2, o3);
                    i7 = api.M0.PlusStateExtensions.a(o1);
                    if (i7 != 0) { block = 15; continue; }
                case 13:
                    o1 = ((api.I2.ProtectionViewModel$e) o0).e;
                    i1 = api.I2.ProtectionViewModel.j(o1);
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    i8 = i4;
                    block = 16; continue;
                case 15:
                    i1 = 0;
                    o1 = null;
                    i8 = i1;
                case 16:
                    o1 = ((api.I2.ProtectionViewModel$e) o0).e;
                    o1 = ((api.I2.ProtectionViewModel) o1).getConfigurationLiveData();
                    o2 = api.I2.ProtectionViewModel$b.$allocate();
                    o3 = ((api.I2.ProtectionViewModel$e) o0).e;
                    o3 = api.I2.ProtectionViewModel.e(o3);
                    o9 = ((api.n0.IntegrationManager) o3).d5();
                    o3 = ((api.I2.ProtectionViewModel$e) o0).e;
                    o3 = api.I2.ProtectionViewModel.i(o3);
                    o10 = ((api.a1.SettingsManager) o3).getUpdateChannel();
                    o3 = ((api.I2.ProtectionViewModel$e) o0).e;
                    o3 = api.I2.ProtectionViewModel.i(o3);
                    i12 = ((api.a1.SettingsManager) o3).kb();
                    o3 = ((api.I2.ProtectionViewModel$e) o0).e;
                    o3 = api.I2.ProtectionViewModel.c(o3);
                    i13 = ((api.x.DistributionManager) o3).e();
                    o3 = ((api.I2.ProtectionViewModel$e) o0).e;
                    o3 = api.I2.ProtectionViewModel.c(o3);
                    i3 = ((api.x.DistributionManager) o3).a();
                    i14 = i3 ^ 1;
                    o3 = ((api.I2.ProtectionViewModel$e) o0).e;
                    o3 = api.I2.ProtectionViewModel.f(o3);
                    o4 = "protection_view_model";
                    o16 = ((api.D1.Links) o3).m(o4);
                    o3 = ((api.I2.ProtectionViewModel$e) o0).e;
                    o3 = api.I2.ProtectionViewModel.f(o3);
                    o17 = ((api.D1.Links) o3).i();
                    o6 = o2;
                    ((api.I2.ProtectionViewModel$b) o6).$init(i7, i8, o9, o10, o11, i12, i13, i14, i15, o16, o17);
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o2);
                    return;
            }
        }
    }
}
