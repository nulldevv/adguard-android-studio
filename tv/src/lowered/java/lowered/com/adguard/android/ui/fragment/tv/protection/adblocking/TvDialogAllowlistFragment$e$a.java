package lowered.com.adguard.android.ui.fragment.tv.protection.adblocking;

/** TvDialogAllowlistFragment.kt (com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$e$a) */
public final class TvDialogAllowlistFragment$e$a {
    /** Ly4/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment; */
    public Object i;

    /** <init>(Ly4/b;Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$e$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$e$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$e$a) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$e$a) self).e;
                    o0 = ((api.y4.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.b2.TvDialogAllowlistViewModel$b.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.b2.TvDialogAllowlistViewModel$b) o0).b();
                    o0 = ((api.b2.TvDialogAllowlistViewModel$b) o0).a();
                    o2 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$e$a) self).i;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o0, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$b.$allocate();
                    i6 = ((api.java.util.List) o1).contains(o4);
                    i6 = i6 ^ 1;
                    ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$b) o5).$init(o2, o4, i6);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 3; continue;
                case 5:
                    o0 = api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$a.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$e$a) self).i;
                    i2 = api.e.j.X2;
                    ((api.com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$a) o0).$init(o1, i2);
                    ((api.java.util.List) arg1).add(o0);
                    ((api.java.util.List) arg1).addAll(o3);
                    return;
            }
        }
    }
}
