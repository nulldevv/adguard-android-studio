package lowered.com.adguard.android.ui.fragment.protection;

/** AnnoyancesBlockingFragment.kt (com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e$a) */
public final class AnnoyancesBlockingFragment$e$a {
    /** Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment; */
    public Object e;
    /** LI2/h$b; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;LI2/h$b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e$a) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment.E(o0);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e$a) self).i;
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$b) o1).a();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    i3 = ((api.p1.FilterWithMeta) o3).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    ((api.I2.AnnoyanceBlockingViewModel) o0).j(o2);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment.E(o0);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e$a) self).i;
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$b) o1).a();
                    ((api.I2.AnnoyanceBlockingViewModel) o0).n(o1);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e$a) self).i;
                    i1 = (o0 instanceof api.I2.AnnoyanceBlockingViewModel$b$a ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$e$a) self).e;
                    o0 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment.E(o0);
                    i1 = 1;
                    ((api.I2.AnnoyanceBlockingViewModel) o0).k(i1);
                    block = 6; continue;
                case 5:
                    i0 = (o0 instanceof api.I2.AnnoyanceBlockingViewModel$b$b ? 1 : 0);
                case 6:
                    return;
            }
        }
    }
}
