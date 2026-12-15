package lowered.com.adguard.android.ui.viewmodel.onboarding;

/** OnboardingViewModel.kt (com.adguard.android.ui.viewmodel.onboarding.a$e) */
public final class OnboardingViewModel$e {
    /** Lcom/adguard/android/ui/viewmodel/onboarding/a; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/viewmodel/onboarding/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$e) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$e) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$e) self).e;
                    o0 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel.c(o0);
                    o0 = ((api.com.adguard.android.management.filtering.FilteringManager) o0).getAnnoyanceFilterIdsWithConsentReceived();
                    o1 = api.com.adguard.android.management.filtering.FilteringManager.b;
                    o1 = ((api.com.adguard.android.management.filtering.FilteringManager$b) o1).d();
                    o2 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$e) self).e;
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 4; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o5 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel.c(o2);
                    o4 = ((api.com.adguard.android.management.filtering.FilteringManager) o5).L3(i4);
                    if (o4 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o3).add(o4);
                    block = 1; continue;
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.lang.Iterable) o3).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.p1.FilterWithMeta.class);
                    i4 = ((api.p1.FilterWithMeta) o4).b();
                    o4 = api.java.lang.Integer.valueOf(i4);
                    i4 = ((api.java.util.Set) o0).contains(o4);
                    i4 = i4 ^ 1;
                    if (i4 == 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 5; continue;
                case 8:
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$e) self).e;
                    o0 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel) o0).getAnnoyancesLiveData();
                    o2 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$a.$allocate();
                    o3 = ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$e) self).e;
                    o3 = api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel.e(o3);
                    o3 = ((api.D1.Links) o3).i();
                    ((api.com.adguard.android.ui.viewmodel.onboarding.OnboardingViewModel$a) o2).$init(o1, o3);
                    ((api.androidx.lifecycle.MutableLiveData) o0).postValue(o2);
                    return;
            }
        }
    }
}
