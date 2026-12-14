package lowered.M6;

/** M6.i */
public final class i {
    /** LM6/i; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.M6.i.$allocate();
        ((api.M6.i) o0).$init();
        api.M6.i.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Ljava/util/List; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.n6.q.m();
        return o0;
    }

    /** b()Ljava/lang/Void; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "args";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "call/callBy are not supported for this declaration.";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** getMember()Ljava/lang/reflect/Member; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.i) self).b();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Member.class);
        return o0;
    }

    /** getReturnType()Ljava/lang/reflect/Type; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.Void.TYPE;
        o1 = "TYPE";
        api.kotlin.jvm.internal.p.e(o0, o1);
        return o0;
    }
}
