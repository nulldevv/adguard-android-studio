package lowered.com.adguard.android.ui.fragment.preferences;

/** DevOnlyFragment.kt (com.adguard.android.ui.fragment.preferences.DevOnlyFragment$h$a$a) */
public final class DevOnlyFragment$h$a$a {
    /** Lcom/adguard/android/ui/fragment/preferences/DevOnlyFragment$h$a$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$h$a$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$h$a$a) o0).$init();
        api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$h$a$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Ly4/b;LD4/j;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$h$a$a.c(arg1, arg2);
        return;
    }

    /** c(Ly4/b;LD4/j;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<anonymous parameter 0>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$a) arg1).$init();
        throw (Throwable) arg1;
    }

    /** b(LD4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = "$this$negative";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.D4.Buttons$e) arg1).d();
        i1 = api.e.l.Xy;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = api.W1.i0.$allocate();
        ((api.W1.i0) o0).$init();
        ((api.D4.Buttons$e) arg1).e(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.Buttons$e.class);
        ((api.com.adguard.android.ui.fragment.preferences.DevOnlyFragment$h$a$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
