package lowered.com.adguard.android.ui.fragment;

/** UpdatesFragment.kt (com.adguard.android.ui.fragment.UpdatesFragment$h) */
public final class UpdatesFragment$h {
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/UpdatesFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$h) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI2/d0$d;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.I2.UpdatesViewModel$d$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.NotAvailable;
                    block = 10; continue;
                case 2:
                    o0 = api.I2.UpdatesViewModel$d$c.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.InProgress;
                    block = 10; continue;
                case 4:
                    i0 = (arg1 instanceof api.I2.UpdatesViewModel$d$b ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.Error;
                    block = 10; continue;
                case 6:
                    i0 = (arg1 instanceof api.I2.UpdatesViewModel$d$d ? 1 : 0);
                    if (i0 == 0) { block = 17; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.I2.UpdatesViewModel$d$d.class);
                    arg1 = ((api.I2.UpdatesViewModel$d$d) arg1).a();
                    iA1 = ((api.java.util.List) arg1).isEmpty();
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.Latest;
                    block = 10; continue;
                case 9:
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment$d.Updated;
                case 10:
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$h) self).e;
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment.G(o0);
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = ((api.J5.StateBox) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.UpdatesFragment$d.class);
                    block = 13; continue;
                case 12:
                    i0 = 0;
                    o0 = null;
                case 13:
                    if (o0 == arg1) { block = 16; continue; }
                case 14:
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$h) self).e;
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment.G(o0);
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    ((api.J5.StateBox) o0).a(arg1);
                case 16:
                    return;
                case 17:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I2.UpdatesViewModel$d.class);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$h) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
