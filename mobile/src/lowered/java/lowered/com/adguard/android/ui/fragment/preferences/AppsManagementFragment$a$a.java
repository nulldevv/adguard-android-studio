package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a */
public final class AppsManagementFragment$a$a {
    public String e;
    /** Ljava/lang/Integer; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment; */
    public Object j;
    public String k;
    /** LX4/a; */
    public Object l;
    /** LC5/a; */
    public Object m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;

    /** <init>(Ljava/lang/String;Ljava/lang/Integer;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ljava/lang/String;LX4/a;LC5/a;IZZZZ)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, int arg8, int arg9, int arg10, int arg11) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).o = arg8;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).p = arg9;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).q = arg10;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).r = arg11;
        iA1 = 3;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;ILandroid/view/View;)V */
    public static void a(Object arg1, int arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;ILandroid/view/View;)V */
    public static void c(Object arg1, int arg2, Object arg3) throws Throwable {
        arg3 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.p.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.p.g(arg3, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII) arg2).setMiddleTitle(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).i;
                    iA3 = 0;
                    arg3 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII) arg2).setMiddleSummary(iA1);
                    iA1 = api.e.b.E;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII) arg2).setMiddleSummaryColorByAttr(iA1);
                    block = 3; continue;
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII) arg2).setMiddleSummary(arg3);
                case 3:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).j;
                    arg1 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.L(arg1);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).k;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).l;
                    arg1 = api.X4.b.c(arg1, o0, o1);
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    api.p5.l$a.b(arg2, arg1, i0, i1, arg3);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).j;
                    o4 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).m;
                    i5 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).n;
                    i6 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).o;
                    i7 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).p;
                    i8 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).q;
                    i9 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).r;
                    o3 = arg2;
                    api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.D(o2, o3, o4, i5, i6, i7, i8, i9);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).j;
                    iA3 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).n;
                    o0 = api.W1.D.$allocate();
                    ((api.W1.D) o0).$init(arg1, iA3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.e0$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDSIIIII.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.P$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
