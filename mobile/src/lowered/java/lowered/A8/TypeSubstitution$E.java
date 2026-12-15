package lowered.A8;

/** TypeSubstitution.kt (A8.E) */
public final class TypeSubstitution$E {
    /** [LJ7/g0; */
    public Object[] c;
    /** [LA8/l0; */
    public Object[] d;
    public boolean e;

    /** <init>(Ljava/util/List;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = "parameters";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "argumentsList";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        i0 = 0;
        o0 = null;
        o1 = new api.J7.TypeParameterDescriptor[i0];
        arg1 = ((api.java.util.Collection) arg1).toArray(o1);
        o2 = arg1;
        o2 = bridge.Runtime.cast(o2, api.J7.TypeParameterDescriptor[].class);
        arg1 = new api.A8.TypeProjection[i0];
        arg1 = ((api.java.util.Collection) arg2).toArray(arg1);
        o3 = arg1;
        o3 = bridge.Runtime.cast(o3, api.A8.TypeProjection[].class);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        ((api.A8.TypeSubstitution$E) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>([LJ7/g0;[LA8/l0;Z)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "parameters";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "arguments";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.A8.TypeSubstitution$o0) self).$init();
        ((api.A8.TypeSubstitution$E) self).c = arg1;
        ((api.A8.TypeSubstitution$E) self).d = arg2;
        ((api.A8.TypeSubstitution$E) self).e = arg3;
        iA1 = java.lang.reflect.Array.getLength(arg1);
        iA1 = java.lang.reflect.Array.getLength(arg2);
        return;
    }

    /** <init>([LJ7/g0;[LA8/l0;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA3 = null;
                case 2:
                    ((api.A8.TypeSubstitution$E) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A8.TypeSubstitution$E) self).e;
        return i0;
    }

    /** e(LA8/G;)LA8/l0; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    i0 = (arg1 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.TypeParameterDescriptor.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    i0 = ((api.J7.TypeParameterDescriptor) arg1).f();
                    o2 = ((api.A8.TypeSubstitution$E) self).c;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i0 >= i3) { block = 8; continue; }
                case 6:
                    o2 = ((Object[]) o2)[i0];
                    o2 = ((api.J7.TypeParameterDescriptor) o2).h();
                    arg1 = ((api.J7.TypeParameterDescriptor) arg1).h();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o2, arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.A8.TypeSubstitution$E) self).d;
                    arg1 = ((Object[]) arg1)[i0];
                    return arg1;
                case 8:
                    return o1;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.TypeSubstitution$E) self).d;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** i()[LA8/l0; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.TypeSubstitution$E) self).d;
        return o0;
    }

    /** j()[LJ7/g0; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.TypeSubstitution$E) self).c;
        return o0;
    }
}
