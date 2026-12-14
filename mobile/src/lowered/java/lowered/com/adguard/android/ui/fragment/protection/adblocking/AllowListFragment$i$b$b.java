package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$b$b */
public final class AllowListFragment$i$b$b {
    /** Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$i$b$b; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$b$b.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$b$b) o0).$init();
        api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$b$b.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.kotlin.jvm.internal.r) self).$init(i0);
        return;
    }

    /** a(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$filterWithNormalizedQuery";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "it";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b) arg1).k();
                    if (arg1 == null) { block = 7; continue; }
                case 5:
                    arg1 = ((api.C5.a) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    i0 = 1;
                    iA1 = api.N8.o.N(arg1, arg2, i0);
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.S.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$b$b) self).a(arg1, arg2);
        return arg1;
    }
}
