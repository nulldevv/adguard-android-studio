package lowered.com.adguard.android.ui.fragment.tv;

/** TvAppsManagementFragment.kt (com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$c) */
public final class TvAppsManagementFragment$b$c {
    /** Ly4/a; */
    public Object e;
    /** Lb2/e$b; */
    public Object i;

    /** <init>(Ly4/a;Lb2/e$b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$c) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$c) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;)Ljava/lang/Boolean; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$c) self).e;
                    o0 = ((api.y4.Holder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o1 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b.h(arg1);
                    o1 = ((api.y4.Holder) o1).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i0 != i1) { block = 9; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$c) self).i;
                    o0 = ((api.b2.TvAppsManagementViewModel$b) o0).a();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i3 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.h.AppsProvider$d.class);
                    o3 = ((api.h.AppsProvider$d) o3).a();
                    ((api.java.util.Collection) o1).add(o3);
                    block = 2; continue;
                case 4:
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b.g(arg1);
                    arg1 = ((api.b2.TvAppsManagementViewModel$b) arg1).a();
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = api.n6.q.x(arg1, i2);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.h.AppsProvider$d.class);
                    o2 = ((api.h.AppsProvider$d) o2).a();
                    ((api.java.util.Collection) o0).add(o2);
                    block = 5; continue;
                case 7:
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o0);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    iA1 = 1;
                    block = 10; continue;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                case 10:
                    arg1 = api.java.lang.Boolean.valueOf(iA1);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b.class);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$c) self).a(arg1);
        return arg1;
    }
}
