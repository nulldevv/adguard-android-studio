package lowered.I2;

/** UpdatesViewModel.kt (I2.d0$o) */
public final class UpdatesViewModel$o {
    /** LI2/d0; */
    public Object e;

    /** <init>(LI2/d0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.UpdatesViewModel$o) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.UpdatesViewModel$o) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.UpdatesViewModel$o) self).e;
                    o0 = ((api.I2.UpdatesViewModel) o0).getDistributionManager();
                    i0 = ((api.x.DistributionManager) o0).a();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.I2.UpdatesViewModel$o) self).e;
                    o0 = ((api.I2.UpdatesViewModel) o0).getSafebrowsingLiveData();
                    o1 = api.I2.UpdatesViewModel$g$b.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
                case 2:
                    o0 = ((api.I2.UpdatesViewModel$o) self).e;
                    o0 = ((api.I2.UpdatesViewModel) o0).getPlusManager();
                    i1 = 3;
                    i2 = 0;
                    o2 = null;
                    o0 = api.K0.PlusManager$b.a(o0, o2, o2, i1, o2);
                    i0 = api.M0.PlusStateExtensions.a(o0);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.I2.UpdatesViewModel$o) self).e;
                    o0 = ((api.I2.UpdatesViewModel) o0).getFilteringManager();
                    i0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getBrowsingSecurityEnabled();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = ((api.I2.UpdatesViewModel$o) self).e;
                    o1 = api.I2.UpdatesViewModel$i.Safebrowsing;
                    api.I2.UpdatesViewModel.k(o0, o1);
                    o0 = ((api.I2.UpdatesViewModel$o) self).e;
                    o0 = ((api.I2.UpdatesViewModel) o0).getUpdateManager();
                    o1 = api.I2.UpdatesViewModel$o$a.$allocate();
                    o2 = ((api.I2.UpdatesViewModel$o) self).e;
                    ((api.I2.UpdatesViewModel$o$a) o1).$init(o2);
                    o2 = "safebrowsing";
                    ((api.M3.UpdateManager) o0).c(o2, o1);
                    return;
                case 6:
                    o0 = ((api.I2.UpdatesViewModel$o) self).e;
                    o0 = ((api.I2.UpdatesViewModel) o0).getSafebrowsingLiveData();
                    o1 = api.I2.UpdatesViewModel$g$d.a;
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o1);
                    return;
            }
        }
    }
}
