package lowered.com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt (com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) */
public final class AppsManagementFragment$f$a {
    public String e;
    public String i;
    /** Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment; */
    public Object j;
    /** Ljava/util/List; */
    public Object k;
    /** LC5/a; */
    public Object l;

    /** <init>(Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ljava/util/List;LC5/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) self).l = arg5;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/a;Lkotlin/jvm/functions/Function1;LN4/P$b;LN4/e0$a;Ljava/util/List;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a.c(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** c(LC5/a;Lkotlin/jvm/functions/Function1;LN4/P$b;LN4/e0$a;Ljava/util/List;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg6 = "$openedHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg6);
                    arg6 = "$setEndIcon";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg6);
                    arg6 = "$assistant";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg6);
                    arg6 = "$this_null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, arg6);
                    arg6 = "$inGroupApps";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, arg6);
                    arg6 = ((api.C5.Holder) arg1).a();
                    arg6 = bridge.Runtime.cast(arg6, api.java.lang.Boolean.class);
                    iA5 = ((api.java.lang.Boolean) arg6).booleanValue();
                    o0 = ((api.C5.Holder) arg1).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i0 = i0 ^ 1;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    ((api.C5.Holder) arg1).b(o0);
                    arg1 = ((api.C5.Holder) arg1).a();
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.util.List) arg5).size();
                    ((api.N4.RecyclerAdapter$b) arg3).m(arg4, iA0);
                    block = 3; continue;
                case 2:
                    ((api.N4.RecyclerAdapter$b) arg3).d(arg4, arg5);
                case 3:
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "assistant";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) self).i;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).s(o0, o1);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) self).j;
                    i3 = api.e.l.cj;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) self).e;
                    o4 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o2, i3, o4, o5, i6, o7);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setEndImageTalkback(o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) self).k;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$d.class);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$d) o2).i();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = api.f7.q.Q0(o1);
                    o0 = api.f7.q.n0(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) self).j;
                    o1 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.L(o1);
                    o0 = ((api.x5.MemCache) o1).i(o0);
                    o0 = bridge.Runtime.cast(o0, api.E5.Icon.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.E5.Icon) o0).a();
                    block = 7; continue;
                case 6:
                    o0 = o1;
                case 7:
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    api.p5.StartImage$a.b(arg2, o0, i2, i3, o1);
                case 8:
                    o6 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a$a) o6).$init(arg2);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) self).l;
                    o0 = ((api.C5.Holder) o0).a();
                    ((api.kotlin.jvm.functions.Function1) o6).invoke(o0);
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) self).l;
                    o9 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) self).k;
                    o0 = api.W1.F.$allocate();
                    o4 = o0;
                    o7 = arg3;
                    o8 = arg1;
                    ((api.W1.F) o4).$init(o5, o6, o7, o8, o9);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
