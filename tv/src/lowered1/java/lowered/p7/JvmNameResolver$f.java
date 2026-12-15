package lowered.p7;

/** JvmNameResolver.kt (p7.f) */
public final class JvmNameResolver$f {
    /** Lo7/a$e; */
    public Object h;

    /** <init>(Lo7/a$e;[Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "types";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "strings";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.o7.JvmProtoBuf$e) arg1).x();
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.n6.V.d();
                    block = 3; continue;
                case 2:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o0 = api.n6.q.d1(o0);
                case 3:
                    o1 = ((api.o7.JvmProtoBuf$e) arg1).y();
                    o2 = "getRecordList(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = api.p7.JvmNameResolver$h.a(o1);
                    ((api.p7.JvmNameResolverBase) self).$init(arg2, o0, o1);
                    ((api.p7.JvmNameResolver$f) self).h = arg1;
                    return;
            }
        }
    }
}
