package lowered.com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt (com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b) */
public final class ExtensionsFragment$w$b {
    /** Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment; */
    public Object e;
    /** Lkotlin/jvm/internal/G; */
    public Object i;
    public String j;
    /** Lkotlin/jvm/internal/G; */
    public Object k;
    public int l;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/internal/G;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LF4/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i4 = 0;
        o0 = "$this$defaultAct";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.F4.DefaultActPackager) arg1).j();
        i1 = api.e.l.Zh;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.F4.DefaultActPackager) arg1).h();
        o1 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$a.$allocate();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b) self).e;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$a) o1).$init(o2);
        ((api.C4.MessageViewPackager$f) o0).i(o1);
        o0 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o0).$init();
        i1 = api.e.g.o;
        o2 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$b.$allocate();
        o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b) self).i;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b) self).j;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$b) o2).$init(o0, o3, o4);
        ((api.F4.DefaultActPackager) arg1).e(i1, o2);
        o1 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c.$allocate();
        o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b) self).e;
        o3 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b) self).k;
        i4 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b) self).l;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c) o1).$init(o0, o2, o3, i4);
        ((api.F4.DefaultActPackager) arg1).d(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.F4.DefaultActPackager.class);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
