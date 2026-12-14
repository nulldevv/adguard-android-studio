package lowered.h;

/** h.h */
public final class h {
    /** Lh/k; */
    public Object a;
    /** La1/a; */
    public Object b;

    /** <init>(Lh/k;La1/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "loggerConfigurator";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "settingsManager";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h.h) self).a = arg1;
        ((api.h.h) self).b = arg2;
        return;
    }

    /** a(Lcom/adguard/android/storage/LogLevel;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "logLevel";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.h.h) self).a;
        ((api.h.k) o0).f(arg1);
        o0 = ((api.h.h) self).b;
        ((api.a1.a) o0).C3(arg1);
        return;
    }
}
