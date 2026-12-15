package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) */
public final class HttpsExclusionsFragment$c$a {
    /** LC5/b; */
    public Object e;
    /** LC5/b; */
    public Object i;
    /** LC5/a; */
    public Object j;
    /** LC5/a; */
    public Object k;
    /** LC5/a; */
    public Object l;
    public String m;
    /** LS2/a$a; */
    public Object n;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment; */
    public Object o;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e; */
    public Object p;

    /** <init>(LC5/b;LC5/b;LC5/a;LC5/a;LC5/a;Ljava/lang/String;LS2/a$a;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) self).o = arg8;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) self).p = arg9;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/a;Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;LN4/P$b;LN4/e0$a;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LS2/a$a;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
        return;
    }

    /** c(LC5/a;Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;LN4/P$b;LN4/e0$a;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LS2/a$a;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0, iA5 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg9 = "$openedHolder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg9);
                    arg9 = "$setEndIcon";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg9);
                    arg9 = "$view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg9);
                    arg9 = "$assistant";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, arg9);
                    arg9 = "$this_null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, arg9);
                    arg9 = "$subentity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, arg9);
                    arg9 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, arg9);
                    arg9 = "$configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg8, arg9);
                    arg9 = ((api.C5.Holder) arg1).a();
                    arg9 = bridge.Runtime.cast(arg9, api.java.lang.Boolean.class);
                    iA8 = ((api.java.lang.Boolean) arg9).booleanValue();
                    o0 = ((api.C5.Holder) arg1).a();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    i1 = 1;
                    i0 = i0 ^ i1;
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    ((api.C5.Holder) arg1).b(o0);
                    arg1 = ((api.C5.Holder) arg1).a();
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    iA0 = 0;
                    arg1 = null;
                    iA1 = 2;
                    i0 = 0;
                    o0 = null;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    iA5 = api.e.e.h0;
                    api.p5.EndImage$a.a(arg3, iA5, i0, iA1, arg1);
                    ((api.N4.RecyclerAdapter$b) arg4).m(arg5, i1);
                    block = 3; continue;
                case 2:
                    iA8 = api.e.e.k0;
                    api.p5.EndImage$a.a(arg3, iA8, i0, iA1, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) arg6).getEnabled();
                    arg2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(arg7);
                    arg3 = ((api.S2.HttpsExclusionsViewModel$a) arg8).getExclusionsMode();
                    arg7 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e) arg6).getRule();
                    iA1 = ((api.S2.HttpsExclusionsViewModel) arg2).j(arg3, arg7);
                    iA1 = iA1 ^ i1;
                    arg2 = api.java.lang.Boolean.valueOf(iA1);
                    ((api.C5.Holder) arg1).b(arg2);
                    arg1 = api.e7.Unit.a;
                    ((api.N4.RecyclerAdapter$b) arg4).c(arg5, arg6);
                case 3:
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o6 = arg1;
                    o10 = arg2;
                    o5 = arg3;
                    o1 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(o6, o1);
                    o1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(o10, o1);
                    o1 = "assistant";
                    api.kotlin.jvm.internal.Intrinsics.g(o5, o1);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).e;
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a$a) o2).$init(o5, o6);
                    ((api.C5.OptionalHolder) o1).e(o2);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).i;
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a$b.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).j;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a$b) o2).$init(o10, o3);
                    ((api.C5.OptionalHolder) o1).e(o2);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).j;
                    o1 = ((api.C5.Holder) o1).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).k;
                    o1 = ((api.C5.Holder) o1).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Checked;
                    block = 6; continue;
                case 3:
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).j;
                    o1 = ((api.C5.Holder) o1).a();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Indeterminate;
                    block = 6; continue;
                case 5:
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.ConstructHybridCheckBox$c.Unchecked;
                case 6:
                    o2 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a$c.$allocate();
                    o12 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).j;
                    o13 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).o;
                    o14 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).n;
                    o15 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).m;
                    o3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).k;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).p;
                    o11 = o2;
                    o16 = o3;
                    o17 = o4;
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a$c) o11).$init(o12, o13, o14, o15, o16, o17);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI) o10).t(o1, o2);
                    o3 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a$d) o3).$init(o10);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).l;
                    o1 = ((api.C5.Holder) o1).a();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o1);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).m;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI) o10).setMiddleTitle(o1);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).m;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI) o10).setCompoundButtonTalkback(o1);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).l;
                    o7 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).p;
                    o8 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).o;
                    o9 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).n;
                    o11 = api.Z1.c.$allocate();
                    o1 = o11;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg1;
                    ((api.Z1.c) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) o10).setOnClickListener(o11);
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) o0).n;
                    o1 = ((api.S2.HttpsExclusionsViewModel$a) o1).getColorStrategy();
                    api.X4.ViewColorStrategyExtensions.e(o10, o1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructHTI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
