package lowered.t8;

/** TypeIntersectionScope.kt (t8.n$a) */
public final class TypeIntersectionScope$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.t8.TypeIntersectionScope$a) self).$init();
        return;
    }

    /** a(Ljava/lang/String;Ljava/util/Collection;)Lt8/h; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "message";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "types";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.A8.KotlinType$G.class);
                    o1 = ((api.A8.KotlinType$G) o1).p();
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    arg2 = api.J8.a.b(o0);
                    o0 = api.t8.ChainedMemberScope.d;
                    o0 = ((api.t8.ChainedMemberScope$a) o0).b(arg1, arg2);
                    iA2 = ((api.K8.SmartList) arg2).size();
                    i1 = 1;
                    if (iA2 > i1) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    arg2 = api.t8.TypeIntersectionScope.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.t8.TypeIntersectionScope) arg2).$init(arg1, o0, o1);
                    return arg2;
            }
        }
    }
}
