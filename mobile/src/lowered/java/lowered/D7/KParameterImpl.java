package lowered.D7;

/** KParameterImpl.kt (D7.u) */
public final class KParameterImpl {
    /** [LA7/k; */
    public static Object[] m;
    /** LD7/j; */
    public Object callable;
    public int index;
    /** LA7/j$a; */
    public Object kind;
    /** LD7/H$a; */
    public Object descriptor;
    /** LD7/H$a; */
    public Object annotations;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.D7.KParameterImpl.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "descriptor";
        o4 = "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        o2 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "annotations";
        o4 = "getAnnotations()Ljava/util/List;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o2).$init(o1, o3, o4);
        o1 = api.kotlin.jvm.internal.Reflection.h(o2);
        i2 = 2;
        o2 = new api.A7.KProperty$k[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o0;
        i0 = 1;
        ((Object[]) o2)[i0] = o1;
        api.D7.KParameterImpl.m = o2;
        return;
    }

    /** <init>(LD7/j;ILA7/j$a;Lt7/a;)V */
    public static void initialize(Object self, Object callable, int index, Object kind, Object computeDescriptor) throws Throwable {
        Object o0 = null;
        o0 = "callable";
        api.kotlin.jvm.internal.Intrinsics.g(callable, o0);
        o0 = "kind";
        api.kotlin.jvm.internal.Intrinsics.g(kind, o0);
        o0 = "computeDescriptor";
        api.kotlin.jvm.internal.Intrinsics.g(computeDescriptor, o0);
        ((api.java.lang.Object) self).$init();
        ((api.D7.KParameterImpl) self).callable = callable;
        ((api.D7.KParameterImpl) self).index = index;
        ((api.D7.KParameterImpl) self).kind = kind;
        callable = api.D7.ReflectProperties.c(computeDescriptor);
        ((api.D7.KParameterImpl) self).descriptor = callable;
        callable = api.D7.KParameterImpl$b.$allocate();
        ((api.D7.KParameterImpl$b) callable).$init(self);
        callable = api.D7.ReflectProperties.c(callable);
        ((api.D7.KParameterImpl) self).annotations = callable;
        return;
    }

    /** b(LD7/u;[Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.D7.KParameterImpl) arg1).n(arg2);
        return arg1;
    }

    /** k(LD7/u;)LJ7/S; */
    public static Object k(Object arg1) throws Throwable {
        arg1 = ((api.D7.KParameterImpl) arg1).u();
        return arg1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.D7.KParameterImpl ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.D7.KParameterImpl) self).callable;
                    other = bridge.Runtime.cast(other, api.D7.KParameterImpl.class);
                    o1 = ((api.D7.KParameterImpl) other).callable;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.D7.KParameterImpl) self).getIndex();
                    iA1 = ((api.D7.KParameterImpl) other).getIndex();
                    if (i0 != iA1) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    other = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** f()I */
    public static int getIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.D7.KParameterImpl) self).index;
        return i0;
    }

    /** getAnnotations()Ljava/util/List; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.D7.KParameterImpl) self).annotations;
        o1 = api.D7.KParameterImpl.m;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.KParameterImpl) self).u();
                    i1 = (o0 instanceof api.J7.ValueParameterDescriptor ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.J7.ValueParameterDescriptor.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return o2;
                case 5:
                    o1 = ((api.J7.ValueParameterDescriptor) o0).b();
                    i1 = ((api.J7.CallableDescriptor) o1).E();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    return o2;
                case 7:
                    o0 = ((api.J7.Named) o0).getName();
                    o1 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = ((api.i8.Name) o0).k();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o2 = ((api.i8.Name) o0).d();
                case 10:
                    return o2;
            }
        }
    }

    /** getType()LA7/n; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.D7.KTypeImpl.$allocate();
        o1 = ((api.D7.KParameterImpl) self).u();
        o1 = ((api.J7.ValueDescriptor) o1).getType();
        o2 = "getType(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.D7.KParameterImpl$c.$allocate();
        ((api.D7.KParameterImpl$c) o2).$init(self);
        ((api.D7.KTypeImpl) o0).$init(o1, o2);
        return o0;
    }

    /** h()Z */
    public static int isVararg(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.KParameterImpl) self).u();
                    i1 = (o0 instanceof api.J7.ValueParameterDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.J7.ValueParameterDescriptor.class);
                    o0 = ((api.J7.ValueParameterDescriptor) o0).d0();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.D7.KParameterImpl) self).callable;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        i1 = ((api.D7.KParameterImpl) self).getIndex();
        i1 = api.java.lang.Integer.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** j()LA7/j$a; */
    public static Object getKind(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KParameterImpl) self).kind;
        return o0;
    }

    /** n([Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type; */
    public static Object n(Object self, Object types) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(types);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i1 = 1;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    o0 = api.D7.KParameterImpl$a.$allocate();
                    ((api.D7.KParameterImpl$a) o0).$init(types);
                    block = 4; continue;
                case 3:
                    types = api.f7.i.k0(types);
                    o0 = types;
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Type.class);
                case 4:
                    return o0;
                case 5:
                    types = api.s7.KotlinReflectionNotSupportedError.$allocate();
                    o0 = "Expected at least 1 type for compound type";
                    ((api.s7.KotlinReflectionNotSupportedError) types).$init(o0);
                    throw (Throwable) types;
            }
        }
    }

    /** s()LD7/j; */
    public static Object getCallable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KParameterImpl) self).callable;
        return o0;
    }

    /** t()Z */
    public static int isOptional(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.KParameterImpl) self).u();
                    i1 = (o0 instanceof api.J7.ValueParameterDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.J7.ValueParameterDescriptor.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i0 = api.q8.DescriptorUtils.c(o0);
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.D7.ReflectionObjectRenderer.a;
        o0 = ((api.D7.ReflectionObjectRenderer) o0).f(self);
        return o0;
    }

    /** u()LJ7/S; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.D7.KParameterImpl) self).descriptor;
        o1 = api.D7.KParameterImpl.m;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.J7.ParameterDescriptor.class);
        return o0;
    }
}
