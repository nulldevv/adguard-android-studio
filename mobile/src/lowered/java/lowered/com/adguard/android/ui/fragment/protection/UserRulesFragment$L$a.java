package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesFragment$L$a) */
public final class UserRulesFragment$L$a {
    public String e;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/view/View;Ly4/b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$a.c(arg1, arg2);
        return;
    }

    /** c(Landroid/view/View;Ly4/b;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    iA1 = (arg1 instanceof api.android.widget.TextView ? 1 : 0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = api.android.text.method.LinkMovementMethod.getInstance();
                    ((api.android.widget.TextView) arg1).setMovementMethod(arg2);
                case 6:
                    return;
            }
        }
    }

    /** b(LC4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "$this$invoke";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.C4.MessageViewPackager$e) arg1).d();
        o1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$a$a.$allocate();
        o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$a) self).e;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$a$a) o1).$init(o2);
        ((api.i5.TextLambdaHolder) o0).j(o1);
        o0 = api.d2.M.$allocate();
        ((api.d2.M) o0).$init();
        ((api.C4.MessageViewPackager$e) arg1).f(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.MessageViewPackager$e.class);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
