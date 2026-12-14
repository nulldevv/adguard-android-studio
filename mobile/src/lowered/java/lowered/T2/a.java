package lowered.T2;

/** T2.a */
public final class a {
    /** Ljava/util/List; */
    public Object e;
    /** Ljava/util/List; */
    public Object i;
    /** Ljava/util/List; */
    public Object j;
    /** LT2/k; */
    public Object k;
    /** LT2/h; */
    public Object l;
    /** Lcom/adguard/filter/NativeFilterRule; */
    public Object m;

    /** <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;LT2/k;LT2/h;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "allowedModifiers";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "requiredModifiers";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "templates";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        o0 = "ruleType";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        o0 = "ruleDestination";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        ((api.java.lang.Object) self).$init();
        ((api.T2.a) self).e = arg1;
        ((api.T2.a) self).i = arg2;
        ((api.T2.a) self).j = arg3;
        ((api.T2.a) self).k = arg4;
        ((api.T2.a) self).l = arg5;
        return;
    }

    /** J0()LT2/h; */
    public static Object J0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.a) self).l;
        return o0;
    }

    /** O0()Ljava/util/List; */
    public static Object O0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.a) self).e;
        return o0;
    }

    /** U()Ljava/util/List; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.a) self).i;
        return o0;
    }

    /** Z()LT2/k; */
    public static Object Z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.a) self).k;
        return o0;
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        return;
    }

    /** getTemplates()Ljava/util/List; */
    public static Object getTemplates(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.a) self).j;
        return o0;
    }

    /** q()Lcom/adguard/filter/NativeFilterRule; */
    public static Object q(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.a) self).m;
        return o0;
    }
}
