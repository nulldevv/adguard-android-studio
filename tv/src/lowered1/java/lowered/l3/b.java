package lowered.l3;

/** l3.b */
public final class b {
    public String a;
    /** Ll3/c; */
    public Object b;
    /** Ljava/util/List; */
    public Object c;

    /** <init>(Ljava/lang/String;Ll3/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "columnType";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.n6.q.m();
        ((api.l3.b) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Ll3/c;Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "columnType";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = "constraints";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.l3.b) self).a = arg1;
        ((api.l3.b) self).b = arg2;
        ((api.l3.b) self).c = arg3;
        return;
    }

    /** a()Ll3/c; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l3.b) self).b;
        return o0;
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l3.b) self).c;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l3.b) self).a;
        return o0;
    }
}
