package lowered.L6;

/** KTypeImpl.kt (L6.C) */
public final class KTypeImpl {
    /** [LI6/k; */
    public static Object[] l;
    /** LI7/G; */
    public Object type;
    /** LL6/H$a; */
    public Object computeJavaType;
    /** LL6/H$a; */
    public Object classifier;
    /** LL6/H$a; */
    public Object arguments;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        o0 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.L6.KTypeImpl.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "classifier";
        o4 = "getClassifier()Lkotlin/reflect/KClassifier;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o0).$init(o2, o3, o4);
        o0 = api.kotlin.jvm.internal.Reflection.h(o0);
        o2 = api.kotlin.jvm.internal.PropertyReference1Impl.$allocate();
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o3 = "arguments";
        o4 = "getArguments()Ljava/util/List;";
        ((api.kotlin.jvm.internal.PropertyReference1Impl) o2).$init(o1, o3, o4);
        o1 = api.kotlin.jvm.internal.Reflection.h(o2);
        i2 = 2;
        o2 = new api.I6.KProperty$k[i2];
        i3 = 0;
        o3 = null;
        ((Object[]) o2)[i3] = o0;
        i0 = 1;
        ((Object[]) o2)[i0] = o1;
        api.L6.KTypeImpl.l = o2;
        return;
    }

    /** <init>(LI7/G;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.L6.KTypeImpl) self).type = arg1;
                    iA1 = (arg2 instanceof api.L6.ReflectProperties$a ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = arg2;
                    arg1 = bridge.Runtime.cast(arg1, api.L6.ReflectProperties$a.class);
                    block = 3; continue;
                case 2:
                    arg1 = o0;
                case 3:
                    if (arg1 != null) { block = 6; continue; }
                case 4:
                    if (arg2 == null) { block = 7; continue; }
                case 5:
                    o0 = api.L6.ReflectProperties.b(arg2);
                    block = 7; continue;
                case 6:
                    o0 = arg1;
                case 7:
                    ((api.L6.KTypeImpl) self).computeJavaType = o0;
                    arg1 = api.L6.KTypeImpl$b.$allocate();
                    ((api.L6.KTypeImpl$b) arg1).$init(self);
                    arg1 = api.L6.ReflectProperties.b(arg1);
                    ((api.L6.KTypeImpl) self).classifier = arg1;
                    arg1 = api.L6.KTypeImpl$a.$allocate();
                    ((api.L6.KTypeImpl$a) arg1).$init(self, arg2);
                    arg1 = api.L6.ReflectProperties.b(arg1);
                    ((api.L6.KTypeImpl) self).arguments = arg1;
                    return;
            }
        }
    }

    /** <init>(LI7/G;LB6/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    ((api.L6.KTypeImpl) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** i(LL6/C;LI7/G;)LI6/d; */
    public static Object i(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.L6.KTypeImpl) arg1).m(arg2);
        return arg1;
    }

    /** e()LI6/d; */
    public static Object getClassifier(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = ((api.L6.KTypeImpl) self).classifier;
        o1 = api.L6.KTypeImpl.l;
        i2 = 0;
        o2 = null;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.L6.ReflectProperties$b) o0).b(self, o1);
        o0 = bridge.Runtime.cast(o0, api.I6.KClassifier.class);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.L6.KTypeImpl ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.L6.KTypeImpl) self).type;
                    other = bridge.Runtime.cast(other, api.L6.KTypeImpl.class);
                    o1 = ((api.L6.KTypeImpl) other).type;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.L6.KTypeImpl) self).getClassifier();
                    o1 = ((api.L6.KTypeImpl) other).getClassifier();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = ((api.L6.KTypeImpl) self).getArguments();
                    other = ((api.L6.KTypeImpl) other).getArguments();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, other);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    other = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** getArguments()Ljava/util/List; */
    public static Object getArguments(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = ((api.L6.KTypeImpl) self).arguments;
        o1 = api.L6.KTypeImpl.l;
        i2 = 1;
        o1 = ((Object[]) o1)[i2];
        o0 = ((api.L6.ReflectProperties$b) o0).b(self, o1);
        o1 = "getValue(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KTypeImpl) self).type;
                    i0 = ((api.I7.KotlinType$G) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.L6.KTypeImpl) self).getClassifier();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L6.KTypeImpl) self).getArguments();
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** k()Z */
    public static int isMarkedNullable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.L6.KTypeImpl) self).type;
        i0 = ((api.I7.KotlinType$G) o0).K0();
        return i0;
    }

    /** m(LI7/G;)LI6/d; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.KotlinType$G) arg1).J0();
                    o0 = ((api.I7.TypeConstructor) o0).q();
                    i1 = (o0 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 17; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    o0 = api.L6.N.s(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    return o2;
                case 3:
                    i1 = ((api.java.lang.Class) o0).isArray();
                    if (i1 == 0) { block = 11; continue; }
                case 4:
                    arg1 = ((api.I7.KotlinType$G) arg1).H0();
                    arg1 = api.n6.q.O0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.I7.TypeProjection.class);
                    if (arg1 == null) { block = 10; continue; }
                case 5:
                    arg1 = ((api.I7.TypeProjection) arg1).getType();
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    arg1 = ((api.L6.KTypeImpl) self).m(arg1);
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    o0 = api.L6.KClassImpl.$allocate();
                    arg1 = api.K6.KTypesJvm.getJvmErasure2(arg1);
                    arg1 = api.A6.JvmClassMapping.b(arg1);
                    arg1 = api.L6.N.f(arg1);
                    ((api.L6.KClassImpl) o0).$init(arg1);
                    return o0;
                case 9:
                    arg1 = api.L6.KotlinReflectionInternalError.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot determine classifier for array element type: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(self);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.L6.KotlinReflectionInternalError) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 10:
                    arg1 = api.L6.KClassImpl.$allocate();
                    ((api.L6.KClassImpl) arg1).$init(o0);
                    return arg1;
                case 11:
                    iA1 = api.I7.TypeUtils.l(arg1);
                    if (iA1 != 0) { block = 16; continue; }
                case 12:
                    arg1 = api.L6.KClassImpl.$allocate();
                    o1 = api.X6.d.d(o0);
                    if (o1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o0 = o1;
                case 15:
                    ((api.L6.KClassImpl) arg1).$init(o0);
                    return arg1;
                case 16:
                    arg1 = api.L6.KClassImpl.$allocate();
                    ((api.L6.KClassImpl) arg1).$init(o0);
                    return arg1;
                case 17:
                    iA1 = (o0 instanceof api.R6.TypeParameterDescriptor ? 1 : 0);
                    if (iA1 == 0) { block = 19; continue; }
                case 18:
                    arg1 = api.L6.KTypeParameterImpl.$allocate();
                    o0 = bridge.Runtime.cast(o0, api.R6.TypeParameterDescriptor.class);
                    ((api.L6.KTypeParameterImpl) arg1).$init(o2, o0);
                    return arg1;
                case 19:
                    iA1 = (o0 instanceof api.R6.TypeAliasDescriptor ? 1 : 0);
                    if (iA1 != 0) { block = 21; continue; }
                case 20:
                    return o2;
                case 21:
                    arg1 = api.m6.Standard.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "An operation is not implemented: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "Type alias classifiers are not yet supported";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.m6.Standard) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** n()LI7/G; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L6.KTypeImpl) self).type;
        return o0;
    }

    /** q()Ljava/lang/reflect/Type; */
    public static Object getJavaType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L6.KTypeImpl) self).computeJavaType;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.L6.ReflectProperties$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Type.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.L6.ReflectionObjectRenderer.a;
        o1 = ((api.L6.KTypeImpl) self).type;
        o0 = ((api.L6.ReflectionObjectRenderer) o0).h(o1);
        return o0;
    }
}
