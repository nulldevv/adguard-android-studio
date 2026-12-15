package lowered.com.adguard.android.ui.fragment;

/** UpdatesFragment.kt (com.adguard.android.ui.fragment.UpdatesFragment$g) */
public final class UpdatesFragment$g {
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$g) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI2/d0$a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.I2.UpdatesViewModel$a$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment$a.Latest;
                    block = 8; continue;
                case 2:
                    o0 = api.I2.UpdatesViewModel$a$c.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment$a.Checking;
                    block = 8; continue;
                case 4:
                    o0 = api.I2.UpdatesViewModel$a$b.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment$a.Error;
                    block = 8; continue;
                case 6:
                    iA1 = (arg1 instanceof api.I2.UpdatesViewModel$a$d ? 1 : 0);
                    if (iA1 == 0) { block = 15; continue; }
                case 7:
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment$a.UpdateAvailable;
                case 8:
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$g) self).e;
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment.E(o0);
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.J5.StateBox) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.UpdatesFragment$a.class);
                    block = 11; continue;
                case 10:
                    i0 = 0;
                    o0 = null;
                case 11:
                    if (o0 == arg1) { block = 14; continue; }
                case 12:
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$g) self).e;
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment.E(o0);
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    ((api.J5.StateBox) o0).a(arg1);
                case 14:
                    return;
                case 15:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I2.UpdatesViewModel$a.class);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$g) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
