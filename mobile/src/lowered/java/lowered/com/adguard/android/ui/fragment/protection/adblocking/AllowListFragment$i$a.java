package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) */
public final class AllowListFragment$i$a {
    /** LC5/b; */
    public Object e;
    /** Lt7/a; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment; */
    public Object j;
    /** Lkotlin/jvm/functions/Function2; */
    public Object k;
    /** Lkotlin/jvm/functions/Function2; */
    public Object l;
    /** Lt7/a; */
    public Object m;

    /** <init>(LC5/b;Lt7/a;Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.AllowListViewModel$b.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) self).i;
                    o1 = ((api.t7.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    o8 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) self).j;
                    i4 = api.e.l.h1;
                    o5 = ((api.I2.AllowListViewModel$b) o0).b();
                    o6 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) self).k;
                    o7 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) self).l;
                    o2 = o8;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a) o2).$init(o3, i4, o5, o6, o7);
                    ((api.java.util.List) arg1).add(o8);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) self).m;
                    o2 = ((api.t7.Functions$a) o2).invoke();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Iterable.class);
                    o9 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) self).j;
                    o10 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a) self).k;
                    o11 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o2, i3);
                    ((api.java.util.ArrayList) o11).$init(i3);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o12 = api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b.$allocate();
                    i3 = ((api.java.util.List) o1).contains(o5);
                    i6 = i3 ^ 1;
                    o8 = ((api.I2.AllowListViewModel$b) o0).b();
                    o3 = o12;
                    o4 = o9;
                    o7 = o10;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b) o3).$init(o4, o5, i6, o7, o8);
                    ((api.java.util.Collection) o11).add(o12);
                    block = 3; continue;
                case 5:
                    ((api.java.util.List) arg1).addAll(o11);
                    return;
            }
        }
    }
}
