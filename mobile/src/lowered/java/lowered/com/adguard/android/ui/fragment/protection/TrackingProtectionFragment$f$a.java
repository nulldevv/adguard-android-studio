package lowered.com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt (com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$a) */
public final class TrackingProtectionFragment$f$a {
    public int e;
    /** Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment; */
    public Object i;
    public int j;
    /** Ljava/util/List; */
    public Object k;

    /** <init>(ILcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;ILjava/util/List;)V */
    public static void initialize(Object self, int arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$a) self).k = arg4;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ljava/util/List;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ljava/util/List;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = "$enabledFilters";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    iA2 = api.e.f.f5;
                    arg3 = new int[] {iA2};
                    i0 = api.e.f.I4;
                    o1 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o1).$init();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(arg2, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) arg2).next();
                    o3 = bridge.Runtime.cast(o3, api.p1.FilterWithMeta.class);
                    i3 = ((api.p1.FilterWithMeta) o3).b();
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 1; continue;
                case 3:
                    arg2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) arg2).$init(o2);
                    o2 = "filter_ids";
                    ((api.android.os.Bundle) o1).putIntegerArrayList(o2, arg2);
                    arg2 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment) arg1).Z();
                    api.x3.BundleExtensions.i(o1, arg2);
                    arg2 = api.e7.Unit.a;
                    api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.N(arg1, arg3, i0, o1);
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        iA1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$a) self).e;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(iA1);
        o0 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$a) self).i;
        i1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$a) self).j;
        arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$a) self).k;
        iA1 = ((api.java.util.List) arg1).size();
        arg1 = api.java.lang.Integer.valueOf(iA1);
        o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummary(arg1);
        iA1 = api.e.e.j0;
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.EndImage$a.a(arg2, iA1, i1, iA3, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$a) self).i;
        arg3 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$a) self).k;
        o0 = api.d2.h.$allocate();
        ((api.d2.h) o0).$init(arg1, arg3);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
