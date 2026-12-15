package lowered.I2;

/** LicenseOrTrialExpiredViewModel.kt (I2.M$f) */
public final class LicenseOrTrialExpiredViewModel$f {
    /** LI2/M; */
    public Object e;

    /** <init>(LI2/M;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.LicenseOrTrialExpiredViewModel$f) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.LicenseOrTrialExpiredViewModel$f) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i6 = 0;
        long l1 = 0L, l2 = 0L, l4 = 0L, l11 = 0L, l13 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.LicenseOrTrialExpiredViewModel$f) self).e;
                    o0 = api.I2.LicenseOrTrialExpiredViewModel.d(o0);
                    o1 = api.K0.PlusManager$a$b$a.a;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    o0 = api.K0.PlusManager$b.a(o0, o1, o2, i3, o2);
                    i6 = api.M0.PlusStateExtensions.c(o0);
                    o0 = api.g.PlusStateExtensions.a(o0);
                    o1 = ((api.I2.LicenseOrTrialExpiredViewModel$f) self).e;
                    o1 = api.I2.LicenseOrTrialExpiredViewModel.c(o1);
                    o2 = ((api.I2.LicenseOrTrialExpiredViewModel$f) self).e;
                    o2 = api.I2.LicenseOrTrialExpiredViewModel.g(o2);
                    o2 = ((api.a1.SettingsManager) o2).getApplicationId();
                    o3 = ((api.I2.LicenseOrTrialExpiredViewModel$f) self).e;
                    o3 = api.I2.LicenseOrTrialExpiredViewModel.g(o3);
                    i3 = ((api.a1.SettingsManager) o3).P3();
                    o10 = ((api.D1.Links) o1).F(o0, o2, i3);
                    o0 = ((api.I2.LicenseOrTrialExpiredViewModel$f) self).e;
                    o0 = api.I2.LicenseOrTrialExpiredViewModel.c(o0);
                    o7 = ((api.D1.Links) o0).C();
                    o0 = ((api.I2.LicenseOrTrialExpiredViewModel$f) self).e;
                    o0 = api.I2.LicenseOrTrialExpiredViewModel.c(o0);
                    o1 = ((api.I2.LicenseOrTrialExpiredViewModel$f) self).e;
                    o1 = api.I2.LicenseOrTrialExpiredViewModel.g(o1);
                    o1 = ((api.a1.SettingsManager) o1).getApplicationId();
                    o2 = "license";
                    o8 = ((api.D1.Links) o0).M(o1, o2);
                    o0 = ((api.I2.LicenseOrTrialExpiredViewModel$f) self).e;
                    o0 = api.I2.LicenseOrTrialExpiredViewModel.c(o0);
                    o9 = ((api.D1.Links) o0).f();
                    o0 = ((api.I2.LicenseOrTrialExpiredViewModel$f) self).e;
                    o0 = api.I2.LicenseOrTrialExpiredViewModel.i(o0);
                    o1 = api.com.adguard.android.storage.DatePeriod.AllTime;
                    o1 = api.g.DatePeriodExtensions.b(o1);
                    o0 = ((api.c1.n) o0).I(o1);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    l1 = 0L;
                    l4 = l1;
                    l2 = l4;
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.h1.SimplifiedConnectionStatistics.class);
                    l11 = ((api.h1.SimplifiedConnectionStatistics) o1).getBytesSaved();
                    l2 = l2 + l11;
                    l11 = ((api.h1.SimplifiedConnectionStatistics) o1).getBlockedAds();
                    l13 = ((api.h1.SimplifiedConnectionStatistics) o1).getBlockedTrackers();
                    l11 = l11 + l13;
                    l13 = ((api.h1.SimplifiedConnectionStatistics) o1).getBlockedThreats();
                    l11 = l11 + l13;
                    l4 = l4 + l11;
                    block = 1; continue;
                case 3:
                    o0 = api.I2.LicenseOrTrialExpiredViewModel$a$a.$allocate();
                    o1 = o0;
                    ((api.I2.LicenseOrTrialExpiredViewModel$a$a) o1).$init(l2, l4, i6, o7, o8, o9, o10);
                    o1 = ((api.I2.LicenseOrTrialExpiredViewModel$f) self).e;
                    o1 = ((api.I2.LicenseOrTrialExpiredViewModel) o1).n();
                    ((api.androidx.lifecycle.MutableLiveData) o1).postValue(o0);
                    return;
            }
        }
    }
}
