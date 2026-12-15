package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesFragment$J$d$a) */
public final class UserRulesFragment$J$d$a {
    /** Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$J$d$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$d$a.$allocate();
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$d$a) o0).$init();
        api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$d$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Landroid/view/View;Ly4/p;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$d$a.c(arg1, arg2);
        return;
    }

    /** c(Landroid/view/View;Ly4/p;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    iA1 = api.e.f.V5;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = api.e.e.V0;
                    ((api.android.widget.ImageView) arg1).setImageResource(iA1);
                case 2:
                    return;
            }
        }
    }

    /** b(LE4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "$this$preview";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.d2.I.$allocate();
        ((api.d2.I) o0).$init();
        ((api.E4.ActViewConfiguration$e) arg1).a(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActViewConfiguration$e.class);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$d$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
