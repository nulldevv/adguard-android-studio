package lowered.E7;

/** E7.h$b */
public final class h$b {

    /** <init>(Ljava/lang/reflect/Method;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "unboxMethod";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.java.lang.reflect.Method) arg1).getDeclaringClass();
        o0 = api.f7.q.e(o0);
        i1 = 0;
        o1 = null;
        ((api.E7.h) self).$init(arg1, o0, o1);
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.E7.h) self).c(arg1);
                    i0 = 0;
                    o0 = null;
                    o1 = ((Object[]) arg1)[i0];
                    o2 = api.E7.f.e;
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = 1;
                    if (i2 > i3) { block = 2; continue; }
                case 1:
                    arg1 = new api.java.lang.Object[i0];
                    block = 3; continue;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.f7.i.l(arg1, i3, i0);
                case 3:
                    arg1 = ((api.E7.h) self).b(o1, arg1);
                    return arg1;
            }
        }
    }
}
