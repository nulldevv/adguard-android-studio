package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a) */
public final class HttpsExclusionsFragment$e$a {
    /** LC5/b; */
    public Object e;
    /** LX4/a; */
    public Object i;
    /** LC5/a; */
    public Object j;
    /** LC5/b; */
    public Object k;

    /** <init>(LC5/b;LX4/a;LC5/a;LC5/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a) self).k = arg4;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    iA3 = api.e.f.h9;
                    arg3 = ((api.N4.UniversalViewHolder$a) arg1).b(iA3);
                    arg3 = bridge.Runtime.cast(arg3, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI.class);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a) self).e;
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a$a) o1).$init(arg3);
                    ((api.C5.OptionalHolder) o0).e(o1);
                    arg3 = ((api.android.view.View) arg2).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i1 = api.e.b.g;
                    iA3 = api.y3.ColorExtensions.a(arg3, i1);
                    ((api.android.view.View) arg2).setBackgroundColor(iA3);
                    iA3 = api.e.f.h9;
                    arg1 = ((api.N4.UniversalViewHolder$a) arg1).b(iA3);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a) self).i;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a) self).j;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a) self).k;
                    arg2 = ((api.android.view.View) arg2).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = api.e.b.g;
                    iA2 = api.y3.ColorExtensions.a(arg2, i0);
                    ((api.android.view.View) arg1).setBackgroundColor(iA2);
                    api.X4.ViewColorStrategyExtensions.e(arg1, arg3);
                    arg2 = ((api.C5.Holder) o1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    arg3 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a$b) arg3).$init(o1, o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg1).t(iA2, arg3);
                case 2:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
