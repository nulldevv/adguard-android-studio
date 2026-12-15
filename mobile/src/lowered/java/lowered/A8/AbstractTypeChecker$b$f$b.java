package lowered.A8;

/** AbstractTypeChecker.kt (A8.f$b) */
public final class AbstractTypeChecker$b$f$b {
    /** Ljava/util/List; */
    public Object e;
    /** LA8/g0; */
    public Object i;
    /** LE8/o; */
    public Object j;
    /** LE8/j; */
    public Object k;

    /** <init>(Ljava/util/List;LA8/g0;LE8/o;LE8/j;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.A8.AbstractTypeChecker$b$f$b) self).e = arg1;
        ((api.A8.AbstractTypeChecker$b$f$b) self).i = arg2;
        ((api.A8.AbstractTypeChecker$b$f$b) self).j = arg3;
        ((api.A8.AbstractTypeChecker$b$f$b) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LA8/g0$a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$runForkingPoint";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.A8.AbstractTypeChecker$b$f$b) self).e;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.E8.TypeSystemContext$j.class);
                    o2 = api.A8.AbstractTypeChecker$b$a.$allocate();
                    o3 = ((api.A8.AbstractTypeChecker$b$f$b) self).i;
                    o4 = ((api.A8.AbstractTypeChecker$b$f$b) self).j;
                    o5 = ((api.A8.AbstractTypeChecker$b$f$b) self).k;
                    ((api.A8.AbstractTypeChecker$b$a) o2).$init(o3, o4, o1, o5);
                    ((api.A8.AbstractTypeChecker$a$g0$a) arg1).a(o2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.A8.AbstractTypeChecker$a$g0$a.class);
        ((api.A8.AbstractTypeChecker$b$f$b) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
