package lowered.com.adguard.android.ui.fragment.tv;

/** TvUpdatesFragment.kt (com.adguard.android.ui.fragment.tv.TvUpdatesFragment$d) */
public final class TvUpdatesFragment$d {
    /** Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/TvUpdatesFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$d) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Ly4/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.y4.OptionalHolder) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.b2.TvDialogUpdatesViewModel$e.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$d) self).e;
                    o0 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.v(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$d) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment.x(o1, arg1);
                    ((api.F4.StateBox) o0).a(arg1);
                case 4:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.y4.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.tv.TvUpdatesFragment$d) self).a(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
