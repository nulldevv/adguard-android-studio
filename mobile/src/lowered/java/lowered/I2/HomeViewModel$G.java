package lowered.I2;

/** HomeViewModel.kt (I2.G$G) */
public final class HomeViewModel$G {
    /** LI2/G; */
    public Object e;
    /** Lz/e; */
    public Object i;

    /** <init>(LI2/G;Lz/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.HomeViewModel$G) self).e = arg1;
        ((api.I2.HomeViewModel$G) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.HomeViewModel$G) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.I2.HomeViewModel$G) o0).e;
                    o1 = api.I2.HomeViewModel.g(o1);
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).getAnnoyanceFilterIdsWithConsentReceived();
                    o2 = ((api.I2.HomeViewModel$G) o0).e;
                    o2 = api.I2.HomeViewModel.r(o2);
                    i11 = ((api.Q0.ProcessManager) o2).b();
                    o2 = ((api.I2.HomeViewModel$G) o0).e;
                    o2 = api.I2.HomeViewModel.g(o2);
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
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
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
                    ((api.java.util.Collection) o8).add(o3);
                    block = 5; continue;
                case 8:
                    o1 = ((api.I2.HomeViewModel$G) o0).e;
                    o1 = ((api.I2.HomeViewModel) o1).getProtectionIconsConfigurationLiveData();
                    o1 = ((api.androidx.lifecycle.LiveData) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.I2.HomeViewModel$n.class);
                    if (o1 == null) { block = 12; continue; }
                case 9:
                    i1 = ((api.I2.HomeViewModel$n) o1).p();
                    if (i1 != 0) { block = 12; continue; }
                case 10:
                    if (i11 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.I2.HomeViewModel$G) o0).e;
                    o2 = api.z.EventName.FirewallActivated;
                    o3 = ((api.I2.HomeViewModel$G) o0).i;
                    ((api.M5.TelemetryViewModel) o1).a(o2, o3);
                case 12:
                    o1 = ((api.I2.HomeViewModel$G) o0).e;
                    o1 = api.I2.HomeViewModel.e(o1);
                    i1 = ((api.x.DistributionManager) o1).b();
                    i14 = i1 ^ 1;
                    i15 = i1 ^ 1;
                    i16 = i1 ^ 1;
                    i18 = i1 ^ 1;
                    o1 = ((api.I2.HomeViewModel$G) o0).e;
                    o1 = api.I2.HomeViewModel.q(o1);
                    i2 = 3;
                    i3 = 0;
                    o3 = null;
                    o1 = api.K0.PlusManager$b.a(o1, o3, o3, i2, o3);
                    o1 = api.M0.PlusStateExtensions.b(o1);
                    o2 = ((api.I2.HomeViewModel$G) o0).e;
                    o2 = ((api.I2.HomeViewModel) o2).getProtectionIconsConfigurationLiveData();
                    o13 = api.I2.HomeViewModel$n.$allocate();
                    o3 = ((api.I2.HomeViewModel$G) o0).e;
                    o3 = api.I2.HomeViewModel.g(o3);
                    i5 = ((api.com.adguard.android.management.filtering.FilteringManager) o3).getAdBlockingEnabled();
                    o3 = ((api.I2.HomeViewModel$G) o0).e;
                    o3 = api.I2.HomeViewModel.g(o3);
                    i6 = ((api.com.adguard.android.management.filtering.FilteringManager) o3).getStealthModeEnabled();
                    o3 = ((api.I2.HomeViewModel$G) o0).e;
                    o3 = api.I2.HomeViewModel.g(o3);
                    i7 = ((api.com.adguard.android.management.filtering.FilteringManager) o3).getAnnoyancesBlockingEnabled();
                    o3 = ((api.I2.HomeViewModel$G) o0).e;
                    o3 = api.I2.HomeViewModel.f(o3);
                    i9 = ((api.y.DnsFilteringManager) o3).d2();
                    o3 = ((api.I2.HomeViewModel$G) o0).e;
                    o3 = api.I2.HomeViewModel.h(o3);
                    i10 = ((api.H.FirewallManager) o3).G2();
                    o3 = ((api.I2.HomeViewModel$G) o0).e;
                    o3 = api.I2.HomeViewModel.n(o3);
                    o12 = "home_view_model";
                    o12 = ((api.D1.Links) o3).m(o12);
                    o3 = ((api.I2.HomeViewModel$G) o0).e;
                    i19 = ((api.I2.HomeViewModel) o3).getDeveloperToolsEnabled();
                    o3 = ((api.I2.HomeViewModel$G) o0).e;
                    i3 = api.I2.HomeViewModel.F(o3);
                    if (i3 == 0) { block = 17; continue; }
                case 13:
                    if (o1 == null) { block = 16; continue; }
                case 14:
                    i3 = ((api.L0.FullFunctionalityStrategy) o1).a();
                    if (i3 != i4) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i20 = i4;
                    block = 18; continue;
                case 17:
                    i3 = 0;
                    o3 = null;
                    i20 = i3;
                case 18:
                    i17 = 1;
                    o3 = o13;
                    o4 = o1;
                    o1 = o13;
                    i13 = i19;
                    i19 = i20;
                    ((api.I2.HomeViewModel$n) o3).$init(o4, i5, i6, i7, o8, i9, i10, i11, o12, i13, i14, i15, i16, i17, i18, i19);
                    ((api.androidx.lifecycle.MutableLiveData) o2).postValue(o1);
                    return;
            }
        }
    }
}
