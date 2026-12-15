package lowered.M6;

/** ValueClassAwareCaller.kt (M6.j$b) */
public final class ValueClassAwareCaller$b {
    /** Ljava/lang/reflect/Method; */
    public Object constructorImpl;
    /** Ljava/lang/reflect/Method; */
    public Object boxMethod;
    /** Ljava/util/List; */
    public Object parameterUnboxMethods;
    /** Ljava/util/List; */
    public Object originalParametersGroups;
    /** Ljava/util/List; */
    public Object parameterTypes;

    /** <init>(LR6/y;LL6/n;Ljava/lang/String;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "container";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "constructorDesc";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "originalParameters";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    ((api.java.lang.Object) self).$init();
                    o0 = "constructor-impl";
                    o0 = ((api.L6.KDeclarationContainerImpl) arg2).A(o0, arg3);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    ((api.M6.ValueClassAwareCaller$b) self).constructorImpl = o0;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "V";
                    arg3 = api.V7.o.u0(arg3, o1);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = ((api.kotlin.jvm.internal.ClassBasedDeclarationContainer) arg2).i();
                    arg3 = api.X6.d.b(arg3);
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    arg3 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "box-impl";
                    arg2 = ((api.L6.KDeclarationContainerImpl) arg2).A(o0, arg3);
                    api.kotlin.jvm.internal.Intrinsics.c(arg2);
                    ((api.M6.ValueClassAwareCaller$b) self).boxMethod = arg2;
                    arg2 = api.java.util.ArrayList.$allocate();
                    iA3 = 10;
                    i0 = api.n6.q.x(arg4, iA3);
                    ((api.java.util.ArrayList) arg2).$init(i0);
                    o0 = ((api.java.lang.Iterable) arg4).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.R6.ParameterDescriptor.class);
                    o1 = ((api.R6.ValueDescriptor) o1).getType();
                    o2 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = api.I7.TypeSubstitution$p0.a(o1);
                    o1 = api.M6.ValueClassAwareCaller$k.c(o1, arg1);
                    ((api.java.util.Collection) arg2).add(o1);
                    block = 1; continue;
                case 3:
                    ((api.M6.ValueClassAwareCaller$b) self).parameterUnboxMethods = arg2;
                    arg1 = api.java.util.ArrayList.$allocate();
                    iA2 = api.n6.q.x(arg4, iA3);
                    ((api.java.util.ArrayList) arg1).$init(iA2);
                    arg2 = ((api.java.lang.Iterable) arg4).iterator();
                    iA4 = 0;
                    arg4 = null;
                case 4:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 13; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    i1 = iA4 + 1;
                    if (iA4 >= 0) { block = 7; continue; }
                case 6:
                    api.n6.q.w();
                case 7:
                    o0 = bridge.Runtime.cast(o0, api.R6.ParameterDescriptor.class);
                    o0 = ((api.R6.ValueDescriptor) o0).getType();
                    o0 = ((api.I7.KotlinType$G) o0).J0();
                    o0 = ((api.I7.TypeConstructor) o0).q();
                    o2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o2);
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    o2 = ((api.M6.ValueClassAwareCaller$b) self).parameterUnboxMethods;
                    arg4 = ((api.java.util.List) o2).get(iA4);
                    arg4 = bridge.Runtime.cast(arg4, api.java.util.List.class);
                    if (arg4 == null) { block = 11; continue; }
                case 8:
                    o0 = api.java.util.ArrayList.$allocate();
                    i2 = api.n6.q.x(arg4, iA3);
                    ((api.java.util.ArrayList) o0).$init(i2);
                    arg4 = ((api.java.lang.Iterable) arg4).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) arg4).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) arg4).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.reflect.Method.class);
                    o2 = ((api.java.lang.reflect.Method) o2).getReturnType();
                    ((api.java.util.Collection) o0).add(o2);
                    block = 9; continue;
                case 11:
                    arg4 = api.L6.N.s(o0);
                    api.kotlin.jvm.internal.Intrinsics.c(arg4);
                    o0 = api.n6.q.e(arg4);
                case 12:
                    ((api.java.util.Collection) arg1).add(o0);
                    iA4 = i1;
                    block = 4; continue;
                case 13:
                    ((api.M6.ValueClassAwareCaller$b) self).originalParametersGroups = arg1;
                    arg1 = api.n6.q.z(arg1);
                    ((api.M6.ValueClassAwareCaller$b) self).parameterTypes = arg1;
                    return;
            }
        }
    }

    /** a()Ljava/util/List; */
    public static Object getParameterTypes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.ValueClassAwareCaller$b) self).parameterTypes;
        return o0;
    }

    /** b()Ljava/lang/Void; */
    public static Object getMember2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** c()Ljava/util/List; */
    public static Object getOriginalParametersGroups(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.ValueClassAwareCaller$b) self).originalParametersGroups;
        return o0;
    }

    /** call([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object call(Object self, Object args) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "args";
                    api.kotlin.jvm.internal.Intrinsics.f(args, o0);
                    o0 = ((api.M6.ValueClassAwareCaller$b) self).parameterUnboxMethods;
                    args = api.n6.i.I0(args, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    args = ((api.java.lang.Iterable) args).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) args).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) args).next();
                    o1 = bridge.Runtime.cast(o1, api.m6.Tuples$n.class);
                    o3 = ((api.m6.Tuples$n) o1).a();
                    o1 = ((api.m6.Tuples$n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i5 = api.n6.q.x(o1, i5);
                    ((api.java.util.ArrayList) o4).$init(i5);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 7; continue; }
                case 5:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.reflect.Method.class);
                    o5 = ((api.java.lang.reflect.Method) o5).invoke(o3, o2);
                    ((api.java.util.Collection) o4).add(o5);
                    block = 4; continue;
                case 6:
                    o4 = api.n6.q.e(o3);
                case 7:
                    api.n6.q.C(o0, o4);
                    block = 1; continue;
                case 8:
                    iA1 = 0;
                    args = null;
                    args = new api.java.lang.Object[iA1];
                    args = ((api.java.util.Collection) o0).toArray(args);
                    o0 = ((api.M6.ValueClassAwareCaller$b) self).constructorImpl;
                    i1 = java.lang.reflect.Array.getLength(args);
                    o1 = api.java.util.Arrays.copyOf$2(args, i1);
                    ((api.java.lang.reflect.Method) o0).invoke(o2, o1);
                    o0 = ((api.M6.ValueClassAwareCaller$b) self).boxMethod;
                    i1 = java.lang.reflect.Array.getLength(args);
                    args = api.java.util.Arrays.copyOf$2(args, i1);
                    args = ((api.java.lang.reflect.Method) o0).invoke(o2, args);
                    return args;
            }
        }
    }

    /** getMember()Ljava/lang/reflect/Member; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M6.ValueClassAwareCaller$b) self).getMember();
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Member.class);
        return o0;
    }

    /** getReturnType()Ljava/lang/reflect/Type; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M6.ValueClassAwareCaller$b) self).boxMethod;
        o0 = ((api.java.lang.reflect.Method) o0).getReturnType();
        o1 = "getReturnType(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }
}
