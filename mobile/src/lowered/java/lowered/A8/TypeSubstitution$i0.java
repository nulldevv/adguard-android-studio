package lowered.A8;

/** TypeSubstitution.kt (A8.i0) */
public abstract class TypeSubstitution$i0 {
    /** LA8/i0$a; */
    public static Object c;

    /** k(LA8/h0;)LA8/l0; */
    public abstract Object k(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.A8.TypeSubstitution$a$i0$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.A8.TypeSubstitution$a$i0$a) o0).$init(o1);
        api.A8.TypeSubstitution$i0.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.A8.TypeSubstitution$o0) self).$init();
        return;
    }

    /** i(LA8/h0;Ljava/util/List;)LA8/o0; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.A8.TypeSubstitution$i0.c;
        arg1 = ((api.A8.TypeSubstitution$a$i0$a) o0).b(arg1, arg2);
        return arg1;
    }

    /** j(Ljava/util/Map;)LA8/i0; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.A8.TypeSubstitution$i0.c;
        arg1 = ((api.A8.TypeSubstitution$a$i0$a) o0).c(arg1);
        return arg1;
    }

    /** e(LA8/G;)LA8/l0; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.A8.KotlinType$G) arg1).J0();
        arg1 = ((api.A8.TypeSubstitution$i0) self).k(arg1);
        return arg1;
    }
}
