package lowered.U6;

/** ModuleAwareClassDescriptor.kt (U6.t) */
public abstract class ModuleAwareClassDescriptor$t {
    /** LU6/t$a; */
    public static Object e;

    /** E(LI7/o0;LJ7/g;)LB7/h; */
    public abstract Object E(Object arg1, Object arg2);

    /** n0(LJ7/g;)LB7/h; */
    public abstract Object n0(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.U6.ModuleAwareClassDescriptor$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.U6.ModuleAwareClassDescriptor$a) o0).$init(o1);
        api.U6.ModuleAwareClassDescriptor$t.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()LR6/h; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.ClassDescriptor) self).a();
        return o0;
    }

    /** a()LR6/m; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.R6.ClassDescriptor) self).a();
        return o0;
    }
}
