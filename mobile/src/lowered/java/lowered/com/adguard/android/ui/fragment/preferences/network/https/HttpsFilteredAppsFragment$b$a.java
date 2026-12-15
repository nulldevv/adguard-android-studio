package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsFilteredAppsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) */
public final class HttpsFilteredAppsFragment$b$a {
    public String e;
    public String i;
    public boolean j;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment; */
    public Object k;
    public boolean l;
    /** Ljava/util/List; */
    public Object m;
    /** LC5/a; */
    public Object n;
    /** LC5/a; */
    public Object o;
    /** LX4/a; */
    public Object p;
    public int q;

    /** <init>(Ljava/lang/String;Ljava/lang/String;ZLcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;ZLjava/util/List;LC5/a;LC5/a;LX4/a;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, int arg5, Object arg6, Object arg7, Object arg8, Object arg9, int arg10) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) self).o = arg8;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) self).p = arg9;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) self).q = arg10;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/a;Lkotlin/jvm/functions/Function1;LN4/P$b;LN4/e0$a;Ljava/util/List;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a.c(arg1, arg2, arg3, arg4, arg5, arg6);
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
                    arg6 = "$setMiddleIcon";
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

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDS;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null, o16 = null, o18 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i14 = 0, i16 = 0, i17 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o7 = arg2;
                    o1 = "$this$null";
                    o12 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.g(o12, o1);
                    o1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o7, o1);
                    o1 = "assistant";
                    o11 = arg3;
                    api.kotlin.jvm.internal.Intrinsics.g(o11, o1);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).e;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).i;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) o7).t(o1, o2);
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).j;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    o13 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).k;
                    i14 = api.e.l.Y3;
                    o15 = new api.java.lang.Object[i3];
                    i17 = 4;
                    i18 = 0;
                    o18 = null;
                    i16 = 0;
                    o16 = null;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o13, i14, o15, o16, i17, o18);
                    block = 5; continue;
                case 2:
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).l;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    o13 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).k;
                    i14 = api.e.l.Vf;
                    o15 = new api.java.lang.Object[i3];
                    i17 = 4;
                    i18 = 0;
                    o18 = null;
                    i16 = 0;
                    o16 = null;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o13, i14, o15, o16, i17, o18);
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) o7).setMiddleNote(o1);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).m;
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.f7.q.x(o1, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 6:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$c.class);
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$c) o5).l();
                    ((api.java.util.Collection) o4).add(o5);
                    block = 6; continue;
                case 8:
                    o1 = api.f7.q.Q0(o4);
                    o1 = api.f7.q.n0(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 == null) { block = 14; continue; }
                case 9:
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).k;
                    o5 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).p;
                    o4 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment.F(o4);
                    o1 = ((api.x5.MemCache) o4).i(o1);
                    o1 = bridge.Runtime.cast(o1, api.E5.Icon.class);
                    if (o1 == null) { block = 12; continue; }
                case 10:
                    o1 = ((api.E5.Icon) o1).a();
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    o1 = api.X4.ViewColorStrategyExtensions.f(o1, o5);
                    block = 13; continue;
                case 12:
                    o1 = o2;
                case 13:
                    i4 = 2;
                    api.p5.StartImage$a.b(o7, o1, i3, i4, o2);
                case 14:
                    o10 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a$b) o10).$init(o7);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).n;
                    o1 = ((api.C5.Holder) o1).a();
                    ((api.kotlin.jvm.functions.Function1) o10).invoke(o1);
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).j;
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).o;
                    o1 = ((api.C5.Holder) o1).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i3 = ((api.java.lang.Boolean) o1).booleanValue();
                case 16:
                    i8 = i3;
                    o9 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a$a.$allocate();
                    i2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).j;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).o;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).k;
                    i5 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).q;
                    o1 = o9;
                    o6 = arg2;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a$a) o1).$init(i2, o3, o4, i5, o6);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) o7).u(i8, o9);
                    i1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).j;
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS) arg2).s();
                case 18:
                    o9 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).n;
                    o13 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).m;
                    o1 = api.Z1.m.$allocate();
                    o8 = o1;
                    o11 = arg3;
                    o12 = arg1;
                    ((api.Z1.m) o8).$init(o9, o10, o11, o12, o13);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o7).setOnClickListener(o1);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) o0).p;
                    api.X4.ViewColorStrategyExtensions.h(o7, o1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDS.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
