package lowered.D7;

/** KTypeParameterImpl.kt (D7.D) */
public final class KTypeParameterImpl {
    /** [LA7/k; */
    public static Object[] k;
    /** LJ7/g0; */
    public Object descriptor;
    /** LD7/H$a; */
    public Object upperBounds;
    /** LD7/E; */
    public Object container;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.D7.KTypeParameterImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = "upperBounds";
        o3 = "getUpperBounds()Ljava/util/List;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o1, o2, o3);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        i1 = 1;
        o1 = new api.A7.KProperty$k[i1];
        i2 = 0;
        o2 = null;
        ((Object[]) o1)[i2] = o0;
        api.D7.KTypeParameterImpl.k = o1;
        return;
    }

    /** <init>(LD7/E;LJ7/g0;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "descriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.D7.KTypeParameterImpl) self).descriptor = arg2;
                    arg2 = api.D7.KTypeParameterImpl$b.$allocate();
                    ((api.D7.KTypeParameterImpl$b) arg2).$init(self);
                    arg2 = api.D7.ReflectProperties.c(arg2);
                    ((api.D7.KTypeParameterImpl) self).upperBounds = arg2;
                    if (arg1 != null) { block = 15; continue; }
                case 1:
                    arg1 = ((api.D7.KTypeParameterImpl) self).f();
                    arg1 = ((api.J7.DeclarationDescriptorNonRoot) arg1).b();
                    arg2 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    i0 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
                    arg1 = ((api.D7.KTypeParameterImpl) self).h(arg1);
                    block = 12; continue;
                case 3:
                    i0 = (arg1 instanceof api.J7.CallableMemberDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.J7.CallableMemberDescriptor.class);
                    o0 = ((api.J7.DeclarationDescriptorNonRoot) o0).b();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, arg2);
                    iA2 = (o0 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
                    arg2 = ((api.D7.KTypeParameterImpl) self).h(o0);
                    block = 11; continue;
                case 6:
                    iA2 = (arg1 instanceof api.y8.DeserializedMemberDescriptor$g ? 1 : 0);
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg2 = arg1;
                    arg2 = bridge.Runtime.cast(arg2, api.y8.DeserializedMemberDescriptor$g.class);
                    block = 9; continue;
                case 8:
                    iA2 = 0;
                    arg2 = null;
                case 9:
                    if (arg2 == null) { block = 13; continue; }
                case 10:
                    arg2 = ((api.D7.KTypeParameterImpl) self).e(arg2);
                    arg2 = api.s7.JvmClassMapping.e(arg2);
                    o0 = "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.D7.KClassImpl.class);
                case 11:
                    o0 = api.D7.e.$allocate();
                    ((api.D7.e) o0).$init(arg2);
                    arg2 = api.e7.Unit.a;
                    arg1 = ((api.J7.DeclarationDescriptor) arg1).p0(o0, arg2);
                case 12:
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.D7.KTypeParameterOwnerImpl.class);
                    block = 15; continue;
                case 13:
                    arg2 = api.D7.KotlinReflectionInternalError.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Non-class callable descriptor must be deserialized: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.D7.KotlinReflectionInternalError) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 14:
                    arg2 = api.D7.KotlinReflectionInternalError.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unknown type parameter container: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.D7.KotlinReflectionInternalError) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 15:
                    ((api.D7.KTypeParameterImpl) self).container = arg1;
                    return;
            }
        }
    }

    /** b()LJ7/h; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KTypeParameterImpl) self).f();
        return o0;
    }

    /** e(Ly8/g;)Ljava/lang/Class; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.y8.DeserializedMemberDescriptor$g) arg1).X();
                    i1 = (o0 instanceof api.b8.JvmPackagePartSource ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.b8.JvmPackagePartSource.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.b8.JvmPackagePartSource) o0).g();
                    block = 6; continue;
                case 5:
                    o0 = o2;
                case 6:
                    i1 = (o0 instanceof api.O7.ReflectKotlinClass$f ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.O7.ReflectKotlinClass$f.class);
                case 8:
                    if (o2 == null) { block = 11; continue; }
                case 9:
                    o0 = ((api.O7.ReflectKotlinClass$f) o2).d();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    return o0;
                case 11:
                    o0 = api.D7.KotlinReflectionInternalError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Container of deserialized member is not resolved: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.D7.KotlinReflectionInternalError) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.D7.KTypeParameterImpl ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.D7.KTypeParameterImpl) self).container;
                    other = bridge.Runtime.cast(other, api.D7.KTypeParameterImpl.class);
                    o1 = ((api.D7.KTypeParameterImpl) other).container;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.D7.KTypeParameterImpl) self).getName();
                    other = ((api.D7.KTypeParameterImpl) other).getName();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, other);
                    if (iA1 == 0) { block = 4; continue; }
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

    /** f()LJ7/g0; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KTypeParameterImpl) self).descriptor;
        return o0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.D7.KTypeParameterImpl) self).f();
        o0 = ((api.J7.Named) o0).getName();
        o0 = ((api.i8.Name) o0).d();
        o1 = "asString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }

    /** getUpperBounds()Ljava/util/List; */
    public static Object getUpperBounds(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.D7.KTypeParameterImpl) self).upperBounds;
        o1 = api.D7.KTypeParameterImpl.k;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.D7.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** h(LJ7/e;)LD7/k; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.D7.N.s(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.s7.JvmClassMapping.e(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.D7.KClassImpl.class);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    o0 = api.D7.KotlinReflectionInternalError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Type parameter container is not resolved: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.J7.ClassDescriptor) arg1).b();
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.D7.KotlinReflectionInternalError) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.D7.KTypeParameterImpl) self).container;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.D7.KTypeParameterImpl) self).getName();
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** n()LA7/q; */
    public static Object getVariance(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.KTypeParameterImpl) self).f();
                    o0 = ((api.J7.TypeParameterDescriptor) o0).n();
                    o1 = api.D7.KTypeParameterImpl$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 3;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = api.A7.KVariance.OUT;
                    block = 7; continue;
                case 4:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 5:
                    o0 = api.A7.KVariance.IN;
                    block = 7; continue;
                case 6:
                    o0 = api.A7.KVariance.INVARIANT;
                case 7:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlin.jvm.internal.TypeParameterReference.e;
        o0 = ((api.kotlin.jvm.internal.TypeParameterReference$a) o0).a(self);
        return o0;
    }
}
