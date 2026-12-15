package lowered.com.adguard.android.ui.fragment.tv;

/** TvAppsManagementFragment.kt (com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$f$a) */
public final class TvAppsManagementFragment$f$a {
    /** Ly4/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment; */
    public Object i;

    /** <init>(Ly4/b;Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$f$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$f$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$f$a) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$f$a) self).e;
                    o0 = ((api.y4.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.b2.TvAppsManagementViewModel$d.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$c.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$f$a) self).i;
                    ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$c) o1).$init(o2);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = ((api.b2.TvAppsManagementViewModel$d) o0).a();
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$f$a) self).i;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i5 = api.n6.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i5);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.b2.TvAppsManagementViewModel$b.class);
                    o6 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b.$allocate();
                    o7 = api.y4.Holder.$allocate();
                    i8 = ((api.b2.TvAppsManagementViewModel$b) o5).b();
                    o8 = api.java.lang.Boolean.valueOf(i8);
                    ((api.y4.Holder) o7).$init(o8);
                    ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b) o6).$init(o2, o5, o7);
                    ((api.java.util.Collection) o3).add(o6);
                    block = 3; continue;
                case 5:
                    ((api.java.util.List) arg1).addAll(o3);
                    o0 = ((api.b2.TvAppsManagementViewModel$d) o0).b();
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$f$a) self).i;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = api.n6.q.x(o0, i4);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.b2.TvAppsManagementViewModel$c.class);
                    o4 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a.$allocate();
                    o5 = api.y4.Holder.$allocate();
                    i6 = ((api.b2.TvAppsManagementViewModel$c) o3).b();
                    o6 = api.java.lang.Boolean.valueOf(i6);
                    ((api.y4.Holder) o5).$init(o6);
                    ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a) o4).$init(o1, o3, o5);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 6; continue;
                case 8:
                    ((api.java.util.List) arg1).addAll(o2);
                    return;
            }
        }
    }
}
