package lowered.I2;

/** FilterDetailsViewModel.kt (I2.x$g) */
public final class FilterDetailsViewModel$g {
    /** LI2/x; */
    public Object e;
    /** Lp1/d; */
    public Object i;

    /** <init>(LI2/x;Lp1/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.FilterDetailsViewModel$g) self).e = arg1;
        ((api.I2.FilterDetailsViewModel$g) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.FilterDetailsViewModel$g) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.FilterDetailsViewModel$g) self).e;
                    o0 = api.I2.FilterDetailsViewModel.a(o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getAnnoyanceFilterIdsWithConsentReceived();
                    o1 = ((api.I2.FilterDetailsViewModel$g) self).e;
                    o1 = api.I2.FilterDetailsViewModel.a(o1);
                    o2 = api.com.adguard.android.model.filter.FilterGroup.Annoyances;
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager) o1).X5(o2);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.p1.FilterWithMeta.class);
                    o4 = ((api.p1.FilterWithMeta) o4).c();
                    i4 = ((api.p1.FilterMeta) o4).a();
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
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
                    i5 = ((api.java.util.Set) o0).contains(o5);
                    i4 = i4 ^ i5;
                    if (i4 == 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 5; continue;
                case 8:
                    i0 = ((api.java.util.Collection) o1).isEmpty();
                    i0 = i0 ^ i4;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.I2.FilterDetailsViewModel$g) self).e;
                    o0 = ((api.I2.FilterDetailsViewModel) o0).getConsentDialogConfigurationLiveData();
                    o2 = api.I2.FilterDetailsViewModel$b$a.$allocate();
                    o3 = ((api.I2.FilterDetailsViewModel$g) self).i;
                    ((api.I2.FilterDetailsViewModel$b$a) o2).$init(o1, o3);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o2);
                    return;
                case 10:
                    o0 = ((api.I2.FilterDetailsViewModel$g) self).e;
                    o0 = api.I2.FilterDetailsViewModel.a(o0);
                    ((api.com.adguard.android.management.filtering.FilteringManager) o0).setAnnoyancesBlockingEnabled(i4);
                    o0 = ((api.I2.FilterDetailsViewModel$g) self).e;
                    o1 = ((api.I2.FilterDetailsViewModel$g) self).i;
                    i1 = ((api.p1.FilterWithMeta) o1).b();
                    api.I2.FilterDetailsViewModel.b(o0, i1);
                    return;
            }
        }
    }
}
