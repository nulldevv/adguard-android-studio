package lowered.E7;

/** InternalUnderlyingValOfInlineClass.kt (E7.h$b) */
public final class InternalUnderlyingValOfInlineClass$b {

    /** <init>(Ljava/lang/reflect/Method;)V */
    public static void initialize(Object self, Object unboxMethod) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "unboxMethod";
        api.kotlin.jvm.internal.Intrinsics.g(unboxMethod, o0);
        o0 = ((api.java.lang.reflect.Method) unboxMethod).getDeclaringClass();
        o0 = api.f7.q.e(o0);
        i1 = 0;
        o1 = null;
        ((api.E7.InternalUnderlyingValOfInlineClass) self).$init(unboxMethod, o0, o1);
        return;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.Intrinsics.g(args, o0);
                    ((api.E7.InternalUnderlyingValOfInlineClass) self).c(args);
                    i0 = 0;
                    o0 = null;
                    o1 = ((Object[]) args)[i0];
                    o2 = api.E7.CallerImpl.e;
                    i2 = java.lang.reflect.Array.getLength(args);
                    i3 = 1;
                    if (i2 > i3) { block = 2; continue; }
                case 1:
                    args = new api.java.lang.Object[i0];
                    block = 3; continue;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(args);
                    args = api.f7.i.l(args, i3, i0);
                case 3:
                    args = ((api.E7.InternalUnderlyingValOfInlineClass) self).b(o1, args);
                    return args;
            }
        }
    }
}
