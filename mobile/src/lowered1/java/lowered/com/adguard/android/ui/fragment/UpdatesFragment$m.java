package lowered.com.adguard.android.ui.fragment;

/** UpdatesFragment.kt (com.adguard.android.ui.fragment.UpdatesFragment$m) */
public final class UpdatesFragment$m {
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$m) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "holder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.C5.Holder) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.I2.UpdatesViewModel$b.class);
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$m) self).e;
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment.F(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "checkUpdatesButton";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    o0 = o1;
                case 2:
                    i2 = ((api.I2.UpdatesViewModel$b) arg1).b();
                    ((api.android.view.View) o0).setEnabled(i2);
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$m) self).e;
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment.O(o0);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = "updateAppButton";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    block = 5; continue;
                case 4:
                    o1 = o0;
                case 5:
                    iA1 = ((api.I2.UpdatesViewModel$b) arg1).c();
                    ((api.android.view.View) o1).setEnabled(iA1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.Holder.class);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$m) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
