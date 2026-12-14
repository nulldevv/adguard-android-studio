package lowered.i4;

/** i4.b */
public final class b {
    public String a;
    /** Li4/c; */
    public Object b;
    /** Ljava/util/List; */
    public Object c;

    /** <init>(Ljava/lang/String;Li4/c;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "columnType";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.f7.q.m();
        ((api.i4.b) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Li4/c;Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "name";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "columnType";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "constraints";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.i4.b) self).a = arg1;
        ((api.i4.b) self).b = arg2;
        ((api.i4.b) self).c = arg3;
        return;
    }

    /** a()Li4/c; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i4.b) self).b;
        return o0;
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i4.b) self).c;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i4.b) self).a;
        return o0;
    }
}
