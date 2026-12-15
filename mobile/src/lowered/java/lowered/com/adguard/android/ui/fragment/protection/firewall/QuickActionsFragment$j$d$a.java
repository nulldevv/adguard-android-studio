package lowered.com.adguard.android.ui.fragment.protection.firewall;

/** QuickActionsFragment.kt (com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$d$a) */
public final class QuickActionsFragment$j$d$a {
    /** Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$j$d$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$d$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$d$a) o0).$init();
        api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$d$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$filterWithNormalizedQuery";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "query";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e.class);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e) arg1).getInfo();
                    o0 = ((api.I2.QuickActionsViewModel$f) arg1).getAppNames();
                    i2 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i3 = 1;
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    i2 = ((api.java.util.Collection) o0).isEmpty();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i2 = api.N8.o.N(o2, arg2, i3);
                    if (i2 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = ((api.I2.QuickActionsViewModel$f) arg1).getPackageName();
                    iA1 = api.N8.o.N(arg1, arg2, i3);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    i1 = i3;
                case 10:
                    arg1 = api.java.lang.Boolean.valueOf(i1);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.RecyclerEntities$S.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$d$a) self).a(arg1, arg2);
        return arg1;
    }
}
