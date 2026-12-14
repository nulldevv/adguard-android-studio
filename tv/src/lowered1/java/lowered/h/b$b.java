package lowered.h;

/** h.b$b */
public final class b$b {
    /** Lh/b; */
    public Object e;
    /** Landroid/content/Context; */
    public Object i;

    /** <init>(Lh/b;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.h.b$b) self).e = arg1;
        ((api.h.b$b) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.h.b$b) self).invoke();
        o0 = api.m6.E.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.h.b.d();
        o1 = "Request `exit from the AdGuard application` received";
        ((api.F2.n) o0).info(o1);
        o0 = ((api.h.b$b) self).e;
        o0 = api.h.b.f(o0);
        ((api.N0.g) o0).g1();
        o0 = ((api.h.b$b) self).e;
        o0 = api.h.b.b(o0);
        o0 = ((api.n.a) o0).m();
        ((api.p2.r) o0).c();
        o0 = ((api.h.b$b) self).e;
        o0 = api.h.b.g(o0);
        o0 = ((api.W0.d) o0).G();
        ((api.p2.r) o0).c();
        o0 = ((api.h.b$b) self).e;
        o0 = api.h.b.c(o0);
        o0 = ((api.E.l) o0).g2();
        ((api.p2.r) o0).c();
        o0 = api.com.adguard.android.service.protectionstate.ProtectionStateForegroundService.r;
        o1 = ((api.h.b$b) self).i;
        ((api.g3.a) o0).k(o1);
        o0 = api.com.adguard.android.service.StartOnBootService.m;
        o1 = ((api.h.b$b) self).i;
        ((api.com.adguard.android.service.StartOnBootService$a) o0).k(o1);
        o0 = ((api.h.b$b) self).e;
        o0 = api.h.b.e(o0);
        ((api.B0.c) o0).H();
        o0 = api.F2.r.a;
        ((api.F2.r) o0).c();
        i0 = 0;
        o0 = null;
        api.java.lang.System.exit(i0);
        o0 = api.java.lang.RuntimeException.$allocate();
        o1 = "System.exit returned normally, while it was supposed to halt JVM.";
        ((api.java.lang.RuntimeException) o0).$init(o1);
        throw (Throwable) o0;
    }
}
