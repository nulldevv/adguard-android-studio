package lowered.I7;

/** TypeSubstitution.kt (I7.i0) */
public abstract class TypeSubstitution$i0 {
    /** LI7/i0$a; */
    public static Object c;

    /** k(LI7/h0;)LI7/l0; */
    public abstract Object k(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I7.TypeSubstitution$a$i0$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I7.TypeSubstitution$a$i0$a) o0).$init(o1);
        api.I7.TypeSubstitution$i0.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.I7.TypeSubstitution$o0) self).$init();
        return;
    }

    /** i(LI7/h0;Ljava/util/List;)LI7/o0; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.I7.TypeSubstitution$i0.c;
        arg1 = ((api.I7.TypeSubstitution$a$i0$a) o0).b(arg1, arg2);
        return arg1;
    }

    /** j(Ljava/util/Map;)LI7/i0; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.I7.TypeSubstitution$i0.c;
        arg1 = ((api.I7.TypeSubstitution$a$i0$a) o0).c(arg1);
        return arg1;
    }

    /** e(LI7/G;)LI7/l0; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.I7.KotlinType$G) arg1).J0();
        arg1 = ((api.I7.TypeSubstitution$i0) self).k(arg1);
        return arg1;
    }
}
