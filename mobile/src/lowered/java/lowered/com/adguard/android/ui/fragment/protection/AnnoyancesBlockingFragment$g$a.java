package lowered.com.adguard.android.ui.fragment.protection;

/** AnnoyancesBlockingFragment.kt (com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g$a) */
public final class AnnoyancesBlockingFragment$g$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/AnnoyancesBlockingFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.AnnoyanceBlockingViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$a) o0).f();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g$a) self).i;
                    o3 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b.$allocate();
                    o4 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$f.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$f) o4).$init(o1);
                    o5 = api.C5.Holder.$allocate();
                    o1 = ((api.p1.FilterWithMeta) o1).c();
                    i1 = ((api.p1.FilterMeta) o1).a();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.C5.Holder) o5).$init(o1);
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$a) o0).h();
                    ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b) o3).$init(o2, o4, o5, o1);
                    ((api.java.util.List) arg1).add(o3);
                case 4:
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$a) o0).b();
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g$a) self).i;
                    o3 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b.$allocate();
                    o4 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$b) o4).$init(o1);
                    o5 = api.C5.Holder.$allocate();
                    o1 = ((api.p1.FilterWithMeta) o1).c();
                    i1 = ((api.p1.FilterMeta) o1).a();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.C5.Holder) o5).$init(o1);
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$a) o0).h();
                    ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b) o3).$init(o2, o4, o5, o1);
                    ((api.java.util.List) arg1).add(o3);
                case 6:
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$a) o0).e();
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g$a) self).i;
                    o3 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b.$allocate();
                    o4 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$e.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$e) o4).$init(o1);
                    o5 = api.C5.Holder.$allocate();
                    o1 = ((api.p1.FilterWithMeta) o1).c();
                    i1 = ((api.p1.FilterMeta) o1).a();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.C5.Holder) o5).$init(o1);
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$a) o0).h();
                    ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b) o3).$init(o2, o4, o5, o1);
                    ((api.java.util.List) arg1).add(o3);
                case 8:
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$a) o0).c();
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g$a) self).i;
                    o3 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b.$allocate();
                    o4 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$c) o4).$init(o1);
                    o5 = api.C5.Holder.$allocate();
                    o1 = ((api.p1.FilterWithMeta) o1).c();
                    i1 = ((api.p1.FilterMeta) o1).a();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.C5.Holder) o5).$init(o1);
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$a) o0).h();
                    ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b) o3).$init(o2, o4, o5, o1);
                    ((api.java.util.List) arg1).add(o3);
                case 10:
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$a) o0).g();
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g$a) self).i;
                    o3 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b.$allocate();
                    o4 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$a) o4).$init(o1);
                    o5 = api.C5.Holder.$allocate();
                    o1 = ((api.p1.FilterWithMeta) o1).c();
                    i1 = ((api.p1.FilterMeta) o1).a();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.C5.Holder) o5).$init(o1);
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$a) o0).h();
                    ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b) o3).$init(o2, o4, o5, o1);
                    ((api.java.util.List) arg1).add(o3);
                case 12:
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$a) o0).d();
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g$a) self).i;
                    o3 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b.$allocate();
                    o4 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$a$d) o4).$init(o1);
                    o5 = api.C5.Holder.$allocate();
                    o1 = ((api.p1.FilterWithMeta) o1).c();
                    i1 = ((api.p1.FilterMeta) o1).a();
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    ((api.C5.Holder) o5).$init(o1);
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$a) o0).h();
                    ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$b) o3).$init(o2, o4, o5, o1);
                    ((api.java.util.List) arg1).add(o3);
                case 14:
                    o1 = ((api.I2.AnnoyanceBlockingViewModel$a) o0).i();
                    if (o1 != null) { block = 16; continue; }
                case 15:
                    return;
                case 16:
                    o1 = api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$c.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$g$a) self).i;
                    o3 = ((api.I2.AnnoyanceBlockingViewModel$a) o0).i();
                    o0 = ((api.I2.AnnoyanceBlockingViewModel$a) o0).h();
                    ((api.com.adguard.android.ui.fragment.protection.AnnoyancesBlockingFragment$c) o1).$init(o2, o3, o0);
                    ((api.java.util.List) arg1).add(o1);
                    return;
            }
        }
    }
}
