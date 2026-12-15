package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$b$a) */
public final class AllowListFragment$i$c$b$a {
    /** Lt7/o; */
    public Object e;

    /** <init>(Lt7/o;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$b$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/S;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$action";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$b$a) self).e;
                    o1 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$b$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$b$a$a) o1).$init(arg1);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b) arg1).k();
                    o2 = ((api.C5.Holder) o2).a();
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b) arg1).j();
                    arg1 = ((api.C5.Holder) arg1).a();
                    ((api.t7.Functions$o) o0).invoke(o2, arg1, o1);
                case 5:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.RecyclerEntities$S.class);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$b$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
