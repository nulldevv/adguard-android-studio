package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$c */
public final class AllowListFragment$i$c$a$c {
    /** Lt7/o; */
    public Object e;
    /** Lkotlin/jvm/internal/G; */
    public Object i;

    /** <init>(Lt7/o;Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$c) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$c) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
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
                    o0 = "$this$undo";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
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
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$c) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$c) self).i;
                    o1 = ((api.kotlin.jvm.internal.G) o1).e;
                    o1 = bridge.Runtime.cast(o1, api.t7.a.class);
                    o1 = ((api.t7.a) o1).invoke();
                    o2 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b) arg1).k();
                    o2 = ((api.C5.a) o2).a();
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b) arg1).j();
                    arg1 = ((api.C5.a) arg1).a();
                    ((api.t7.o) o0).invoke(o1, o2, arg1);
                case 5:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.S.class);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$c) self).a(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
