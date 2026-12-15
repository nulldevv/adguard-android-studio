package lowered.I7;

/** AbstractTypeChecker.kt (I7.f$b) */
public final class AbstractTypeChecker$b$f$b {
    /** Ljava/util/List; */
    public Object e;
    /** LI7/g0; */
    public Object i;
    /** LM7/o; */
    public Object j;
    /** LM7/j; */
    public Object k;

    /** <init>(Ljava/util/List;LI7/g0;LM7/o;LM7/j;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.I7.AbstractTypeChecker$b$f$b) self).e = arg1;
        ((api.I7.AbstractTypeChecker$b$f$b) self).i = arg2;
        ((api.I7.AbstractTypeChecker$b$f$b) self).j = arg3;
        ((api.I7.AbstractTypeChecker$b$f$b) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI7/g0$a;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$runForkingPoint";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.I7.AbstractTypeChecker$b$f$b) self).e;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.M7.TypeSystemContext$j.class);
                    o2 = api.I7.AbstractTypeChecker$b$a.$allocate();
                    o3 = ((api.I7.AbstractTypeChecker$b$f$b) self).i;
                    o4 = ((api.I7.AbstractTypeChecker$b$f$b) self).j;
                    o5 = ((api.I7.AbstractTypeChecker$b$f$b) self).k;
                    ((api.I7.AbstractTypeChecker$b$a) o2).$init(o3, o4, o1, o5);
                    ((api.I7.AbstractTypeChecker$a$g0$a) arg1).a(o2);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I7.AbstractTypeChecker$a$g0$a.class);
        ((api.I7.AbstractTypeChecker$b$f$b) self).a(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
