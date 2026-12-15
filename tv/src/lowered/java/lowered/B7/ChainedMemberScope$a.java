package lowered.B7;

/** ChainedMemberScope.kt (B7.b$a) */
public final class ChainedMemberScope$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.B7.ChainedMemberScope$a) self).$init();
        return;
    }

    /** a(Ljava/lang/String;Ljava/lang/Iterable;)LB7/h; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "debugName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "scopes";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.S7.SmartList.$allocate();
                    ((api.S7.SmartList) o0).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.B7.MemberScope$h.class);
                    o2 = api.B7.MemberScope$b$h$b.b;
                    if (o1 == o2) { block = 1; continue; }
                case 3:
                    i2 = (o1 instanceof api.B7.ChainedMemberScope ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.B7.ChainedMemberScope.class);
                    o1 = api.B7.ChainedMemberScope.h(o1);
                    api.n6.q.D(o0, o1);
                    block = 1; continue;
                case 5:
                    ((api.S7.SmartList) o0).add(o1);
                    block = 1; continue;
                case 6:
                    arg1 = ((api.B7.ChainedMemberScope$a) self).b(arg1, o0);
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/String;Ljava/util/List;)LB7/h; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "debugName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "scopes";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.java.util.List) arg2).size();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    o0 = api.B7.ChainedMemberScope.$allocate();
                    o1 = new api.B7.MemberScope$h[i2];
                    arg2 = ((api.java.util.Collection) arg2).toArray(o1);
                    arg2 = bridge.Runtime.cast(arg2, api.B7.MemberScope$h[].class);
                    i1 = 0;
                    o1 = null;
                    ((api.B7.ChainedMemberScope) o0).$init(arg1, arg2, o1);
                    block = 5; continue;
                case 3:
                    arg1 = ((api.java.util.List) arg2).get(i2);
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.B7.MemberScope$h.class);
                    block = 5; continue;
                case 4:
                    o0 = api.B7.MemberScope$b$h$b.b;
                case 5:
                    return o0;
            }
        }
    }
}
