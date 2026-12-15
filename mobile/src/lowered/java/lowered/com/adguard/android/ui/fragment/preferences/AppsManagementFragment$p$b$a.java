package lowered.com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt (com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$b$a) */
public final class AppsManagementFragment$p$b$a {
    /** Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$p$b$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$b$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$b$a) o0).$init();
        api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$b$a.e = o0;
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
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$filterWithNormalizedQuery";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "query";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a.class);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a) arg1).n();
                    i0 = api.N8.o.N(o0, arg2, i2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a) arg1).o();
                    iA1 = api.N8.o.N(arg1, arg2, i2);
                    if (iA1 == 0) { block = 13; continue; }
                case 3:
                    i1 = i2;
                    block = 13; continue;
                case 4:
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b.class);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b) arg1).n();
                    i0 = api.N8.o.N(o0, arg2, i2);
                    if (i0 != 0) { block = 3; continue; }
                case 6:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b) arg1).o();
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 10:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    i0 = api.N8.o.N(o0, arg2, i2);
                    if (i0 == 0) { block = 10; continue; }
                case 12:
                    block = 3; continue;
                case 13:
                    arg1 = api.java.lang.Boolean.valueOf(i1);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.RecyclerEntities$S.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$b$a) self).a(arg1, arg2);
        return arg1;
    }
}
