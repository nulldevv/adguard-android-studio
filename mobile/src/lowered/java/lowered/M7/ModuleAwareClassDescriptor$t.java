package lowered.M7;

/** ModuleAwareClassDescriptor.kt (M7.t) */
public abstract class ModuleAwareClassDescriptor$t {
    /** LM7/t$a; */
    public static Object e;

    /** G(LA8/o0;LB8/g;)Lt8/h; */
    public abstract Object G(Object arg1, Object arg2);

    /** u0(LB8/g;)Lt8/h; */
    public abstract Object u0(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.M7.ModuleAwareClassDescriptor$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.M7.ModuleAwareClassDescriptor$a) o0).$init(o1);
        api.M7.ModuleAwareClassDescriptor$t.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()LJ7/h; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.ClassDescriptor) self).a();
        return o0;
    }

    /** a()LJ7/m; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.J7.ClassDescriptor) self).a();
        return o0;
    }
}
