package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogRemoveCustomServersFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$d$a) */
public final class TvDialogRemoveCustomServersFragment$d$a {
    /** Ly4/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogRemoveCustomServersFragment; */
    public Object i;

    /** <init>(Ly4/b;Lcom/adguard/android/ui/fragment/tv/TvDialogRemoveCustomServersFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$d$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$d$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$d$a) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$d$a) self).e;
                    o0 = ((api.y4.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.b2.TvDialogRemoveCustomServersViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.b2.TvDialogRemoveCustomServersViewModel$a) o0).a();
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$d$a) self).i;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o0, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.L2.DnsServer.class);
                    o4 = api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$a.$allocate();
                    i5 = ((api.L2.DnsServer) o3).getId();
                    o3 = ((api.L2.DnsServer) o3).getName();
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogRemoveCustomServersFragment$a) o4).$init(o1, i5, o3);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 3; continue;
                case 5:
                    ((api.java.util.List) arg1).addAll(o2);
                    return;
            }
        }
    }
}
