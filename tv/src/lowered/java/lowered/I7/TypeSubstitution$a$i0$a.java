package lowered.I7;

/** TypeSubstitution.kt (I7.i0$a) */
public final class TypeSubstitution$a$i0$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.I7.TypeSubstitution$a$i0$a) self).$init();
        return;
    }

    /** e(LI7/i0$a;Ljava/util/Map;ZILjava/lang/Object;)LI7/i0; */
    public static Object e(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    arg1 = ((api.I7.TypeSubstitution$a$i0$a) arg1).d(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** a(LI7/G;)LI7/o0; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "kotlinType";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.I7.KotlinType$G) arg1).J0();
        arg1 = ((api.I7.KotlinType$G) arg1).H0();
        arg1 = ((api.I7.TypeSubstitution$a$i0$a) self).b(o0, arg1);
        return arg1;
    }

    /** b(LI7/h0;Ljava/util/List;)LI7/o0; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "typeConstructor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.I7.TypeConstructor) arg1).getParameters();
                    o1 = "getParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o2 = api.n6.q.z0(o0);
                    o2 = bridge.Runtime.cast(o2, api.R6.TypeParameterDescriptor.class);
                    if (o2 == null) { block = 6; continue; }
                case 1:
                    i2 = ((api.R6.TypeParameterDescriptor) o2).j0();
                    i3 = 1;
                    if (i2 != i3) { block = 6; continue; }
                case 2:
                    arg1 = ((api.I7.TypeConstructor) arg1).getParameters();
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.TypeParameterDescriptor.class);
                    o1 = ((api.R6.TypeParameterDescriptor) o1).h();
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 5:
                    arg1 = api.n6.q.h1(o0, arg2);
                    arg1 = api.n6.L.s(arg1);
                    iA2 = 2;
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    arg1 = api.I7.TypeSubstitution$a$i0$a.e(self, arg1, i1, iA2, o0);
                    return arg1;
                case 6:
                    arg1 = api.I7.TypeSubstitution$E.$allocate();
                    ((api.I7.TypeSubstitution$E) arg1).$init(o0, arg2);
                    return arg1;
            }
        }
    }

    /** c(Ljava/util/Map;)LI7/i0; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = "map";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i0 = 2;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        arg1 = api.I7.TypeSubstitution$a$i0$a.e(self, arg1, i2, i0, o1);
        return arg1;
    }

    /** d(Ljava/util/Map;Z)LI7/i0; */
    public static Object d(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "map";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.I7.TypeSubstitution$a$a.$allocate();
        ((api.I7.TypeSubstitution$a$a) o0).$init(arg1, arg2);
        return o0;
    }
}
