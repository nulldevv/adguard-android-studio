package lowered.com.adguard.android.ui.fragment.preferences;

/** AppsManagementFragment.kt (com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) */
public final class AppsManagementFragment$b$a {
    public String e;
    public String i;
    /** Ljava/lang/Integer; */
    public Object j;
    /** Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment; */
    public Object k;
    public String l;
    /** LX4/a; */
    public Object m;
    /** LC5/a; */
    public Object n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ljava/lang/String;LX4/a;LC5/a;IZZZZ)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, int arg9, int arg10, int arg11, int arg12) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).o = arg8;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).p = arg9;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).q = arg10;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).r = arg11;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).s = arg12;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;ILandroid/view/View;)V */
    public static void a(Object arg1, int arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;ILandroid/view/View;)V */
    public static void c(Object arg1, int arg2, Object arg3) throws Throwable {
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.T(arg1, arg2);
        api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.U(arg1);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII) arg2).setMiddleTitle(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).i;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII) arg2).setMiddleSummary(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).j;
                    iA3 = 0;
                    arg3 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII) arg2).setMiddleNote(iA1);
                    iA1 = api.e.b.E;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII) arg2).setMiddleNoteColorByAttr(iA1);
                    block = 3; continue;
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII) arg2).setMiddleNote(arg3);
                case 3:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).k;
                    arg1 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.L(arg1);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).l;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).m;
                    arg1 = api.X4.ViewColorStrategyExtensions.c(arg1, o0, o1);
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    api.p5.StartImage$a.b(arg2, arg1, i0, i1, arg3);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).k;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).n;
                    i5 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).o;
                    i6 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).p;
                    i7 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).q;
                    i8 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).r;
                    i9 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).s;
                    o3 = arg2;
                    api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.D(o2, o3, o4, i5, i6, i7, i8, i9);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).k;
                    iA3 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).o;
                    o0 = api.W1.E.$allocate();
                    ((api.W1.E) o0).$init(arg1, iA3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
