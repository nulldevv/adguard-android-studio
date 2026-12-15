package lowered.com.adguard.android.ui.fragment.preferences;

/** AppLanguageFragment.kt (com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) */
public final class AppLanguageFragment$b$a {
    public String e;
    /** LJ2/a$a; */
    public Object i;
    /** Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment; */
    public Object j;
    public int k;
    public boolean l;

    /** <init>(Ljava/lang/String;LJ2/a$a;Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;IZ)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).l = arg5;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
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
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).e;
                    arg3 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).i;
                    arg3 = ((api.J2.AppLanguageViewModel$a) arg3).a();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, arg3);
                    if (iA1 == 0) { block = 6; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).j;
                    arg1 = api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment.H(arg1);
                    arg1 = ((api.J2.AppLanguageViewModel) arg1).n();
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).j;
                    i1 = ((api.java.lang.Number) arg1).intValue();
                    iA1 = 0;
                    arg1 = null;
                    o2 = new api.java.lang.Object[iA1];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).j;
                    arg1 = api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment.F(arg1);
                    arg1 = ((api.F5.Localization) arg1).b();
                    arg1 = ((api.F5.LocaleInfo) arg1).b();
                    arg1 = ((api.F5.Locale) arg1).a();
                    arg1 = ((api.java.util.Locale) arg1).getDisplayLanguage(arg1);
                    arg3 = "let(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg3);
                    arg1 = api.g.StringExtenstions.d(arg1);
                case 5:
                    arg3 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).j;
                    i6 = api.e.l.nb;
                    i1 = api.e.l.V1;
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = arg3;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    i1 = i6;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setMiddleTitle2(arg1);
                    block = 7; continue;
                case 6:
                    iA1 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).k;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setMiddleTitle(iA1);
                case 7:
                    iA1 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).k;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setCompoundButtonTalkback(iA1);
                    iA1 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).l;
                    arg3 = api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a$a.$allocate();
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).j;
                    ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a$a) arg3).$init(o0, o1, o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).v(iA1, arg3);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.preferences.AppLanguageFragment$b$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
