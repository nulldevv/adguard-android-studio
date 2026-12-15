package lowered.j7;

/** AbstractBinaryClassAnnotationAndConstantLoader.kt (j7.a$b$a) */
public final class AbstractBinaryClassAnnotationAndConstantLoader$b$a {
    /** Lj7/a$b; */
    public Object d;

    /** <init>(Lj7/a$b;Lj7/w;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "signature";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.j7.AbstractBinaryClassAnnotationAndConstantLoader$b$a) self).d = arg1;
        ((api.j7.AbstractBinaryClassAnnotationAndConstantLoader$b$b) self).$init(arg1, arg2);
        return;
    }

    /** b(ILq7/b;LR6/b0;)Lj7/t$a; */
    public static Object b(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "classId";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = api.j7.MemberSignature.b;
                    o1 = ((api.j7.AbstractBinaryClassAnnotationAndConstantLoader$b$b) self).d();
                    oA1 = ((api.j7.MemberSignature$a) o0).e(o1, arg1);
                    o0 = ((api.j7.AbstractBinaryClassAnnotationAndConstantLoader$b$a) self).d;
                    o0 = ((api.j7.AbstractBinaryClassAnnotationAndConstantLoader$b) o0).b;
                    o0 = ((api.java.util.HashMap) o0).get(oA1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.j7.AbstractBinaryClassAnnotationAndConstantLoader$b$a) self).d;
                    o1 = ((api.j7.AbstractBinaryClassAnnotationAndConstantLoader$b) o1).b;
                    ((api.java.util.Map) o1).put(oA1, o0);
                case 2:
                    oA1 = ((api.j7.AbstractBinaryClassAnnotationAndConstantLoader$b$a) self).d;
                    oA1 = ((api.j7.AbstractBinaryClassAnnotationAndConstantLoader$b) oA1).a;
                    oA1 = ((api.j7.b) oA1).y(arg2, arg3, o0);
                    return oA1;
            }
        }
    }
}
