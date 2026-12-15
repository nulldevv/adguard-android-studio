package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** RegionalListsFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$b) */
public final class RegionalListsFragment$i$b {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/protection/adblocking/RegionalListsFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$b) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$b) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$b) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.RegionalListsViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$b) self).i;
                    o1 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment.F(o1);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.A2.TransitiveWarningHandler) o1).c();
                case 4:
                    o1 = ((api.I2.RegionalListsViewModel$a) o0).d();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$b) self).i;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.I2.RegionalListsViewModel$b.class);
                    o11 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b.$allocate();
                    o6 = ((api.I2.RegionalListsViewModel$b) o4).getTitle();
                    o7 = ((api.I2.RegionalListsViewModel$a) o0).b();
                    o8 = ((api.I2.RegionalListsViewModel$b) o4).getFilters();
                    o9 = ((api.I2.RegionalListsViewModel$b) o4).getEnabled();
                    o10 = api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$b$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$b$a) o10).$init(o2, o4);
                    o5 = o11;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) o5).$init(o6, o7, o8, o9, o10);
                    ((api.java.util.Collection) o3).add(o11);
                    block = 5; continue;
                case 7:
                    ((api.java.util.List) arg1).addAll(o3);
                    return;
            }
        }
    }
}
