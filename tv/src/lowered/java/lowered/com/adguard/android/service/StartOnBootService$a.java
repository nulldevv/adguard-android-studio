package lowered.com.adguard.android.service;

/** com.adguard.android.service.StartOnBootService$a */
public final class StartOnBootService$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.service.StartOnBootService.class;
        o0 = api.kotlin.jvm.internal.G.b(o0);
        ((api.g3.a) self).$init(o0);
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.service.StartOnBootService$a) self).$init();
        return;
    }

    /** l(Lcom/adguard/android/service/StartOnBootService$a;)Ljava/lang/String; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.g3.a) arg1).a();
        return arg1;
    }

    /** m(Lcom/adguard/android/service/StartOnBootService$a;)Ljava/lang/String; */
    public static Object m(Object arg1) throws Throwable {
        arg1 = ((api.g3.a) arg1).b();
        return arg1;
    }

    /** n(Lcom/adguard/android/service/StartOnBootService$a;)LF2/a; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.g3.a) arg1).d();
        return arg1;
    }

    /** k(Landroid/content/Context;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.g3.a) self).b();
        ((api.g3.a) self).g(arg1, o0);
        return;
    }
}
