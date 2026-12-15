package lowered.com.adguard.android.ui.fragment.preferences.network;

/** RoutingModeFragment.kt (com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$e$a) */
public final class RoutingModeFragment$e$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$e$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$e$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$e$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$e$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.S2.RoutingModeViewModel$b.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$e$a) self).i;
                    ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$a) o1).$init(o2);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$e$a) self).i;
                    i3 = ((api.S2.RoutingModeViewModel$b) o0).d();
                    i4 = ((api.S2.RoutingModeViewModel$b) o0).b();
                    ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b) o1).$init(o2, i3, i4);
                    o2 = ((api.S2.RoutingModeViewModel$b) o0).c();
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$e$a) self).i;
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 8; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.S2.RoutingModeViewModel$c.class);
                    o6 = api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c.$allocate();
                    i7 = ((api.S2.RoutingModeViewModel$b) o0).a();
                    i8 = ((api.S2.RoutingModeViewModel$b) o0).e();
                    ((api.com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c) o6).$init(o3, o5, i7, i8);
                    o5 = ((api.S2.RoutingModeViewModel$c) o5).b();
                    o7 = api.com.adguard.android.storage.RoutingMode.ManualProxy;
                    if (o5 != o7) { block = 6; continue; }
                case 5:
                    o5 = o1;
                    block = 7; continue;
                case 6:
                    i5 = 0;
                    o5 = null;
                case 7:
                    i7 = 2;
                    o7 = new api.N4.RecyclerEntities$S[i7];
                    i8 = 0;
                    o8 = null;
                    ((Object[]) o7)[i8] = o6;
                    i6 = 1;
                    ((Object[]) o7)[i6] = o5;
                    o5 = api.f7.q.r(o7);
                    api.f7.q.C(o4, o5);
                    block = 3; continue;
                case 8:
                    ((api.java.util.List) arg1).addAll(o4);
                    return;
            }
        }
    }
}
