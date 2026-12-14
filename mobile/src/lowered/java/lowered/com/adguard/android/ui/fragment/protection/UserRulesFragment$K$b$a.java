package lowered.com.adguard.android.ui.fragment.protection;

/** com.adguard.android.ui.fragment.protection.UserRulesFragment$K$b$a */
public final class UserRulesFragment$K$b$a {
    /** Landroidx/fragment/app/FragmentActivity; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;
    public int j;

    /** <init>(Landroidx/fragment/app/FragmentActivity;Landroid/view/View;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$K$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$K$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$K$b$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Landroidx/fragment/app/FragmentActivity;Landroid/view/View;ILy4/b;LD4/j;)V */
    public static void a(Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.UserRulesFragment$K$b$a.c(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** c(Landroidx/fragment/app/FragmentActivity;Landroid/view/View;ILy4/b;LD4/j;)V */
    public static void c(Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$activity";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "$view";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.p.g(arg5, o0);
                case 1:
                    try {
                        arg5 = api.g5.k.a;
                        ((api.g5.k) arg5).z(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.a5.h.$allocate();
                    ((api.a5.h) arg1).$init(arg2);
                    arg1 = ((api.a5.b) arg1).r(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.h.class);
                    ((api.a5.b) arg1).y();
                case 4:
                    ((api.y4.d) arg4).dismiss();
                    return;
            }
        }
    }

    /** b(LD4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = "$this$positive";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.D4.e) arg1).d();
        i1 = api.e.l.VE;
        ((api.i5.d) o0).h(i1);
        o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$K$b$a) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$K$b$a) self).i;
        i2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$K$b$a) self).j;
        o3 = api.d2.K.$allocate();
        ((api.d2.K) o3).$init(o0, o1, i2);
        ((api.D4.e) arg1).e(o3);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.e.class);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$K$b$a) self).b(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
