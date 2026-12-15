package lowered.com.adguard.android.ui.fragment.preferences.filters;

/** FiltersGroupFragment.kt (com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$e) */
public final class FiltersGroupFragment$i$e {
    /** Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/filters/FiltersGroupFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$e) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$e) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = api.g5.Navigation.a;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$e) self).e;
        o1 = ((api.androidx.fragment.app.Fragment) o1).getContext();
        i7 = 60;
        i8 = 0;
        o8 = null;
        o2 = api.com.adguard.android.ui.activity.PromoActivity.class;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        api.g5.Navigation.x(o0, o1, o2, o3, o4, o5, i6, i7, o8);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment$i$e) self).e;
        o0 = api.com.adguard.android.ui.fragment.preferences.filters.FiltersGroupFragment.E(o0);
        o1 = api.z.EventName.PurchaseClick;
        o2 = api.z.EventRefererPage.FullVersionRequiredToastNotification;
        ((api.M5.TelemetryViewModel) o0).a(o1, o2);
        return;
    }
}
