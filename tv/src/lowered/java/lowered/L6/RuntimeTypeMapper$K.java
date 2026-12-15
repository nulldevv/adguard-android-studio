package lowered.L6;

/** RuntimeTypeMapper.kt (L6.K) */
public final class RuntimeTypeMapper$K {
    /** LL6/K; */
    public static Object a;
    /** Lq7/b; */
    public static Object JAVA_LANG_VOID;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.L6.RuntimeTypeMapper$K.$allocate();
        ((api.L6.RuntimeTypeMapper$K) o0).$init();
        api.L6.RuntimeTypeMapper$K.a = o0;
        o0 = api.q7.FqName.$allocate();
        o1 = "java.lang.Void";
        ((api.q7.FqName) o0).$init(o1);
        o0 = api.q7.ClassId.m(o0);
        o1 = "topLevel(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.L6.RuntimeTypeMapper$K.JAVA_LANG_VOID = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/Class;)LO6/i; */
    public static Object a(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Class) arg1).getSimpleName();
                    arg1 = api.z7.JvmPrimitiveType.get(arg1);
                    arg1 = ((api.z7.JvmPrimitiveType) arg1).getPrimitiveType();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** b(LR6/y;)Z */
    public static int b(Object self, Object descriptor) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.u7.DescriptorFactory.p(descriptor);
                    i1 = 1;
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    i0 = api.u7.DescriptorFactory.q(descriptor);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = ((api.R6.Named) descriptor).getName();
                    o2 = api.Q6.CloneableClassScope.e;
                    o2 = ((api.Q6.CloneableClassScope$a) o2).a();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o2);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    descriptor = ((api.R6.CallableDescriptor) descriptor).i();
                    iA1 = ((api.java.util.List) descriptor).isEmpty();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    iA1 = 0;
                    descriptor = null;
                    return iA1;
                case 7:
                    return i1;
            }
        }
    }

    /** c(Ljava/lang/Class;)Lq7/b; */
    public static Object c(Object self, Object klass) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "klass";
                    api.kotlin.jvm.internal.Intrinsics.f(klass, o0);
                    i0 = ((api.java.lang.Class) klass).isArray();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    klass = ((api.java.lang.Class) klass).getComponentType();
                    o0 = "getComponentType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(klass, o0);
                    klass = ((api.L6.RuntimeTypeMapper$K) self).a(klass);
                    if (klass == null) { block = 3; continue; }
                case 2:
                    o0 = api.q7.ClassId.$allocate();
                    o1 = api.O6.StandardNames.y;
                    klass = ((api.O6.PrimitiveType) klass).getArrayTypeName();
                    ((api.q7.ClassId) o0).$init(o1, klass);
                    return o0;
                case 3:
                    klass = api.O6.StandardNames$a.i;
                    klass = ((api.q7.FqNameUnsafe) klass).l();
                    klass = api.q7.ClassId.m(klass);
                    o0 = "topLevel(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(klass, o0);
                    return klass;
                case 4:
                    o0 = api.java.lang.Void.TYPE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(klass, o0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    klass = api.L6.RuntimeTypeMapper$K.JAVA_LANG_VOID;
                    return klass;
                case 6:
                    o0 = ((api.L6.RuntimeTypeMapper$K) self).a(klass);
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    klass = api.q7.ClassId.$allocate();
                    o1 = api.O6.StandardNames.y;
                    o0 = ((api.O6.PrimitiveType) o0).getTypeName();
                    ((api.q7.ClassId) klass).$init(o1, o0);
                    return klass;
                case 8:
                    klass = api.X6.d.a(klass);
                    i0 = ((api.q7.ClassId) klass).k();
                    if (i0 != 0) { block = 11; continue; }
                case 9:
                    o0 = api.Q6.JavaToKotlinClassMap.a;
                    o1 = ((api.q7.ClassId) klass).b();
                    o2 = "asSingleFqName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o0 = ((api.Q6.JavaToKotlinClassMap) o0).m(o1);
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    return o0;
                case 11:
                    return klass;
            }
        }
    }

    /** d(LR6/y;)LL6/h$e; */
    public static Object d(Object self, Object descriptor) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        o0 = api.L6.RuntimeTypeMapper$e.$allocate();
        o1 = api.p7.JvmMemberSignature$b.$allocate();
        o2 = ((api.L6.RuntimeTypeMapper$K) self).e(descriptor);
        i3 = 1;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        descriptor = api.j7.y.c(descriptor, i5, i5, i3, o4);
        ((api.p7.JvmMemberSignature$b) o1).$init(o2, descriptor);
        ((api.L6.RuntimeTypeMapper$e) o0).$init(o1);
        return o0;
    }

    /** e(LR6/b;)Ljava/lang/String; */
    public static Object e(Object self, Object descriptor) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.a7.H.b(descriptor);
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    i0 = (descriptor instanceof api.R6.PropertyGetterDescriptor ? 1 : 0);
                    o1 = "asString(...)";
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    descriptor = api.y7.DescriptorUtils.t(descriptor);
                    descriptor = ((api.R6.Named) descriptor).getName();
                    descriptor = ((api.q7.Name) descriptor).e();
                    api.kotlin.jvm.internal.Intrinsics.e(descriptor, o1);
                    o0 = api.a7.JvmAbi.b(descriptor);
                    block = 6; continue;
                case 3:
                    i0 = (descriptor instanceof api.R6.PropertySetterDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    descriptor = api.y7.DescriptorUtils.t(descriptor);
                    descriptor = ((api.R6.Named) descriptor).getName();
                    descriptor = ((api.q7.Name) descriptor).e();
                    api.kotlin.jvm.internal.Intrinsics.e(descriptor, o1);
                    o0 = api.a7.JvmAbi.e(descriptor);
                    block = 6; continue;
                case 5:
                    descriptor = ((api.R6.Named) descriptor).getName();
                    o0 = ((api.q7.Name) descriptor).e();
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                case 6:
                    return o0;
            }
        }
    }

    /** f(LR6/V;)LL6/i; */
    public static Object f(Object self, Object possiblyOverriddenProperty) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "possiblyOverriddenProperty";
                    api.kotlin.jvm.internal.Intrinsics.f(possiblyOverriddenProperty, o0);
                    possiblyOverriddenProperty = api.u7.DescriptorUtils.L(possiblyOverriddenProperty);
                    possiblyOverriddenProperty = bridge.Runtime.cast(possiblyOverriddenProperty, api.R6.PropertyDescriptor.class);
                    o1 = ((api.R6.PropertyDescriptor) possiblyOverriddenProperty).a();
                    possiblyOverriddenProperty = "getOriginal(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, possiblyOverriddenProperty);
                    iA1 = (o1 instanceof api.G7.DeserializedMemberDescriptor$j ? 1 : 0);
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    possiblyOverriddenProperty = o1;
                    possiblyOverriddenProperty = bridge.Runtime.cast(possiblyOverriddenProperty, api.G7.DeserializedMemberDescriptor$j.class);
                    o2 = ((api.G7.DeserializedMemberDescriptor$j) possiblyOverriddenProperty).c1();
                    o3 = api.o7.JvmProtoBuf.d;
                    o4 = "propertySignature";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o4);
                    o3 = api.n7.ProtoBufUtil.a(o2, o3);
                    o3 = bridge.Runtime.cast(o3, api.o7.JvmProtoBuf$d.class);
                    if (o3 == null) { block = 30; continue; }
                case 2:
                    o6 = api.L6.RuntimeTypeMapper$c$i$c.$allocate();
                    o4 = ((api.G7.DeserializedMemberDescriptor$j) possiblyOverriddenProperty).X();
                    o5 = ((api.G7.DeserializedMemberDescriptor$j) possiblyOverriddenProperty).Q();
                    o0 = o6;
                    ((api.L6.RuntimeTypeMapper$c$i$c) o0).$init(o1, o2, o3, o4, o5);
                    return o6;
                case 3:
                    iA1 = (o1 instanceof api.c7.JavaPropertyDescriptor ? 1 : 0);
                    if (iA1 == 0) { block = 30; continue; }
                case 4:
                    possiblyOverriddenProperty = o1;
                    possiblyOverriddenProperty = bridge.Runtime.cast(possiblyOverriddenProperty, api.c7.JavaPropertyDescriptor.class);
                    possiblyOverriddenProperty = ((api.U6.DeclarationDescriptorNonRootImpl) possiblyOverriddenProperty).getSource();
                    i2 = (possiblyOverriddenProperty instanceof api.g7.JavaSourceElementFactory$a ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    possiblyOverriddenProperty = bridge.Runtime.cast(possiblyOverriddenProperty, api.g7.JavaSourceElementFactory$a.class);
                    block = 7; continue;
                case 6:
                    possiblyOverriddenProperty = o0;
                case 7:
                    if (possiblyOverriddenProperty == null) { block = 9; continue; }
                case 8:
                    possiblyOverriddenProperty = ((api.g7.JavaSourceElementFactory$a) possiblyOverriddenProperty).b();
                    block = 10; continue;
                case 9:
                    possiblyOverriddenProperty = o0;
                case 10:
                    i2 = (possiblyOverriddenProperty instanceof api.X6.ReflectJavaField ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o0 = api.L6.RuntimeTypeMapper$a$i$a.$allocate();
                    possiblyOverriddenProperty = bridge.Runtime.cast(possiblyOverriddenProperty, api.X6.ReflectJavaField.class);
                    possiblyOverriddenProperty = ((api.X6.ReflectJavaField) possiblyOverriddenProperty).T();
                    ((api.L6.RuntimeTypeMapper$a$i$a) o0).$init(possiblyOverriddenProperty);
                    block = 28; continue;
                case 12:
                    i2 = (possiblyOverriddenProperty instanceof api.X6.ReflectJavaMethod ? 1 : 0);
                    if (i2 == 0) { block = 29; continue; }
                case 13:
                    o2 = api.L6.RuntimeTypeMapper$b$i$b.$allocate();
                    possiblyOverriddenProperty = bridge.Runtime.cast(possiblyOverriddenProperty, api.X6.ReflectJavaMethod.class);
                    possiblyOverriddenProperty = ((api.X6.ReflectJavaMethod) possiblyOverriddenProperty).T();
                    o1 = ((api.R6.PropertyDescriptor) o1).getSetter();
                    if (o1 == null) { block = 15; continue; }
                case 14:
                    o1 = ((api.R6.DeclarationDescriptorWithSource) o1).getSource();
                    block = 16; continue;
                case 15:
                    o1 = o0;
                case 16:
                    i3 = (o1 instanceof api.g7.JavaSourceElementFactory$a ? 1 : 0);
                    if (i3 == 0) { block = 18; continue; }
                case 17:
                    o1 = bridge.Runtime.cast(o1, api.g7.JavaSourceElementFactory$a.class);
                    block = 19; continue;
                case 18:
                    o1 = o0;
                case 19:
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    o1 = ((api.g7.JavaSourceElementFactory$a) o1).b();
                    block = 22; continue;
                case 21:
                    o1 = o0;
                case 22:
                    i3 = (o1 instanceof api.X6.ReflectJavaMethod ? 1 : 0);
                    if (i3 == 0) { block = 24; continue; }
                case 23:
                    o1 = bridge.Runtime.cast(o1, api.X6.ReflectJavaMethod.class);
                    block = 25; continue;
                case 24:
                    o1 = o0;
                case 25:
                    if (o1 == null) { block = 27; continue; }
                case 26:
                    o0 = ((api.X6.ReflectJavaMethod) o1).T();
                case 27:
                    ((api.L6.RuntimeTypeMapper$b$i$b) o2).$init(possiblyOverriddenProperty, o0);
                    o0 = o2;
                case 28:
                    return o0;
                case 29:
                    o0 = api.L6.KotlinReflectionInternalError.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Incorrect resolution sequence for Java field ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = " (source = ";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append$2(possiblyOverriddenProperty);
                    iA1 = 41;
                    ((api.java.lang.StringBuilder) o2).append$2(iA1);
                    possiblyOverriddenProperty = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.L6.KotlinReflectionInternalError) o0).$init(possiblyOverriddenProperty);
                    throw (Throwable) o0;
                case 30:
                    possiblyOverriddenProperty = ((api.R6.PropertyDescriptor) o1).getGetter();
                    api.kotlin.jvm.internal.Intrinsics.c(possiblyOverriddenProperty);
                    possiblyOverriddenProperty = ((api.L6.RuntimeTypeMapper$K) self).d(possiblyOverriddenProperty);
                    o1 = ((api.R6.PropertyDescriptor) o1).getSetter();
                    if (o1 == null) { block = 32; continue; }
                case 31:
                    o0 = ((api.L6.RuntimeTypeMapper$K) self).d(o1);
                case 32:
                    o1 = api.L6.RuntimeTypeMapper$d$i$d.$allocate();
                    ((api.L6.RuntimeTypeMapper$d$i$d) o1).$init(possiblyOverriddenProperty, o0);
                    return o1;
            }
        }
    }

    /** g(LR6/y;)LL6/h; */
    public static Object g(Object self, Object possiblySubstitutedFunction) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "possiblySubstitutedFunction";
                    api.kotlin.jvm.internal.Intrinsics.f(possiblySubstitutedFunction, o0);
                    o0 = api.u7.DescriptorUtils.L(possiblySubstitutedFunction);
                    o0 = bridge.Runtime.cast(o0, api.R6.FunctionDescriptor.class);
                    o0 = ((api.R6.FunctionDescriptor) o0).a();
                    o1 = "getOriginal(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = (o0 instanceof api.G7.DeserializedMemberDescriptor$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 24; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.G7.DeserializedMemberDescriptor$b.class);
                    o3 = ((api.G7.DeserializedMemberDescriptor$g) o1).A();
                    i4 = (o3 instanceof api.l7.ProtoBuf$i ? 1 : 0);
                    if (i4 == 0) { block = 4; continue; }
                case 2:
                    o4 = api.p7.JvmProtoBufUtil.a;
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.l7.ProtoBuf$i.class);
                    o6 = ((api.G7.DeserializedMemberDescriptor$g) o1).X();
                    o7 = ((api.G7.DeserializedMemberDescriptor$g) o1).Q();
                    o4 = ((api.p7.JvmProtoBufUtil) o4).e(o5, o6, o7);
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    possiblySubstitutedFunction = api.L6.RuntimeTypeMapper$e.$allocate();
                    ((api.L6.RuntimeTypeMapper$e) possiblySubstitutedFunction).$init(o4);
                    return possiblySubstitutedFunction;
                case 4:
                    i4 = (o3 instanceof api.l7.ProtoBuf$d ? 1 : 0);
                    if (i4 == 0) { block = 23; continue; }
                case 5:
                    o4 = api.p7.JvmProtoBufUtil.a;
                    o3 = bridge.Runtime.cast(o3, api.l7.ProtoBuf$d.class);
                    o5 = ((api.G7.DeserializedMemberDescriptor$g) o1).X();
                    o1 = ((api.G7.DeserializedMemberDescriptor$g) o1).Q();
                    o1 = ((api.p7.JvmProtoBufUtil) o4).b(o3, o5, o1);
                    if (o1 == null) { block = 23; continue; }
                case 6:
                    o0 = ((api.R6.FunctionDescriptor) possiblySubstitutedFunction).b();
                    o3 = "getContainingDeclaration(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o3);
                    i0 = api.u7.h.b(o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    possiblySubstitutedFunction = api.L6.RuntimeTypeMapper$e.$allocate();
                    ((api.L6.RuntimeTypeMapper$e) possiblySubstitutedFunction).$init(o1);
                    block = 22; continue;
                case 8:
                    o0 = ((api.R6.FunctionDescriptor) possiblySubstitutedFunction).b();
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o3);
                    i0 = api.u7.h.d(o0);
                    if (i0 == 0) { block = 21; continue; }
                case 9:
                    possiblySubstitutedFunction = bridge.Runtime.cast(possiblySubstitutedFunction, api.R6.ConstructorDescriptor.class);
                    i0 = ((api.R6.ConstructorDescriptor) possiblySubstitutedFunction).x();
                    o3 = ")V";
                    o4 = "constructor-impl";
                    o5 = "Invalid signature: ";
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    if (i0 == 0) { block = 14; continue; }
                case 10:
                    possiblySubstitutedFunction = ((api.p7.JvmMemberSignature$b) o1).c();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(possiblySubstitutedFunction, o4);
                    if (iA1 == 0) { block = 13; continue; }
                case 11:
                    possiblySubstitutedFunction = ((api.p7.JvmMemberSignature$b) o1).b();
                    iA1 = api.V7.o.w(possiblySubstitutedFunction, o3, i7, i6, o2);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    possiblySubstitutedFunction = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) possiblySubstitutedFunction).$init();
                    ((api.java.lang.StringBuilder) possiblySubstitutedFunction).append(o5);
                    ((api.java.lang.StringBuilder) possiblySubstitutedFunction).append$2(o1);
                    possiblySubstitutedFunction = ((api.java.lang.StringBuilder) possiblySubstitutedFunction).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    possiblySubstitutedFunction = ((api.java.lang.Object) possiblySubstitutedFunction).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(possiblySubstitutedFunction);
                    throw (Throwable) o0;
                case 14:
                    o0 = ((api.p7.JvmMemberSignature$b) o1).c();
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o4);
                    if (i0 == 0) { block = 20; continue; }
                case 15:
                    possiblySubstitutedFunction = ((api.R6.ConstructorDescriptor) possiblySubstitutedFunction).y();
                    o0 = "getConstructedClass(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(possiblySubstitutedFunction, o0);
                    possiblySubstitutedFunction = api.M6.ValueClassAwareCaller$k.t(possiblySubstitutedFunction);
                    o0 = ((api.p7.JvmMemberSignature$b) o1).b();
                    i0 = api.V7.o.w(o0, o3, i7, i6, o2);
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o3 = ((api.p7.JvmMemberSignature$b) o1).b();
                    o4 = "V";
                    o3 = api.V7.o.u0(o3, o4);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(possiblySubstitutedFunction);
                    possiblySubstitutedFunction = ((api.java.lang.StringBuilder) o0).$toString();
                    i0 = 1;
                    o1 = api.p7.JvmMemberSignature$b.e(o1, o2, possiblySubstitutedFunction, i0, o2);
                    block = 18; continue;
                case 17:
                    o0 = ((api.p7.JvmMemberSignature$b) o1).b();
                    iA1 = api.V7.o.w(o0, possiblySubstitutedFunction, i7, i6, o2);
                    if (iA1 == 0) { block = 19; continue; }
                case 18:
                    possiblySubstitutedFunction = api.L6.RuntimeTypeMapper$e.$allocate();
                    ((api.L6.RuntimeTypeMapper$e) possiblySubstitutedFunction).$init(o1);
                    block = 22; continue;
                case 19:
                    possiblySubstitutedFunction = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) possiblySubstitutedFunction).$init();
                    ((api.java.lang.StringBuilder) possiblySubstitutedFunction).append(o5);
                    ((api.java.lang.StringBuilder) possiblySubstitutedFunction).append$2(o1);
                    possiblySubstitutedFunction = ((api.java.lang.StringBuilder) possiblySubstitutedFunction).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    possiblySubstitutedFunction = ((api.java.lang.Object) possiblySubstitutedFunction).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(possiblySubstitutedFunction);
                    throw (Throwable) o0;
                case 20:
                    possiblySubstitutedFunction = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) possiblySubstitutedFunction).$init();
                    ((api.java.lang.StringBuilder) possiblySubstitutedFunction).append(o5);
                    ((api.java.lang.StringBuilder) possiblySubstitutedFunction).append$2(o1);
                    possiblySubstitutedFunction = ((api.java.lang.StringBuilder) possiblySubstitutedFunction).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    possiblySubstitutedFunction = ((api.java.lang.Object) possiblySubstitutedFunction).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(possiblySubstitutedFunction);
                    throw (Throwable) o0;
                case 21:
                    possiblySubstitutedFunction = api.L6.RuntimeTypeMapper$d$h$d.$allocate();
                    ((api.L6.RuntimeTypeMapper$d$h$d) possiblySubstitutedFunction).$init(o1);
                case 22:
                    return possiblySubstitutedFunction;
                case 23:
                    possiblySubstitutedFunction = ((api.L6.RuntimeTypeMapper$K) self).d(o0);
                    return possiblySubstitutedFunction;
                case 24:
                    iA1 = (o0 instanceof api.c7.JavaMethodDescriptor ? 1 : 0);
                    if (iA1 == 0) { block = 37; continue; }
                case 25:
                    possiblySubstitutedFunction = o0;
                    possiblySubstitutedFunction = bridge.Runtime.cast(possiblySubstitutedFunction, api.c7.JavaMethodDescriptor.class);
                    possiblySubstitutedFunction = ((api.U6.DeclarationDescriptorNonRootImpl) possiblySubstitutedFunction).getSource();
                    i1 = (possiblySubstitutedFunction instanceof api.g7.JavaSourceElementFactory$a ? 1 : 0);
                    if (i1 == 0) { block = 27; continue; }
                case 26:
                    possiblySubstitutedFunction = bridge.Runtime.cast(possiblySubstitutedFunction, api.g7.JavaSourceElementFactory$a.class);
                    block = 28; continue;
                case 27:
                    possiblySubstitutedFunction = o2;
                case 28:
                    if (possiblySubstitutedFunction == null) { block = 30; continue; }
                case 29:
                    possiblySubstitutedFunction = ((api.g7.JavaSourceElementFactory$a) possiblySubstitutedFunction).b();
                    block = 31; continue;
                case 30:
                    possiblySubstitutedFunction = o2;
                case 31:
                    i1 = (possiblySubstitutedFunction instanceof api.X6.ReflectJavaMethod ? 1 : 0);
                    if (i1 == 0) { block = 33; continue; }
                case 32:
                    o2 = possiblySubstitutedFunction;
                    o2 = bridge.Runtime.cast(o2, api.X6.ReflectJavaMethod.class);
                case 33:
                    if (o2 == null) { block = 36; continue; }
                case 34:
                    possiblySubstitutedFunction = ((api.X6.ReflectJavaMethod) o2).T();
                    if (possiblySubstitutedFunction == null) { block = 36; continue; }
                case 35:
                    o0 = api.L6.RuntimeTypeMapper$c$h$c.$allocate();
                    ((api.L6.RuntimeTypeMapper$c$h$c) o0).$init(possiblySubstitutedFunction);
                    return o0;
                case 36:
                    possiblySubstitutedFunction = api.L6.KotlinReflectionInternalError.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Incorrect resolution sequence for Java method ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.L6.KotlinReflectionInternalError) possiblySubstitutedFunction).$init(o0);
                    throw (Throwable) possiblySubstitutedFunction;
                case 37:
                    iA1 = (o0 instanceof api.c7.JavaClassConstructorDescriptor ? 1 : 0);
                    i1 = 41;
                    o3 = " (";
                    if (iA1 == 0) { block = 50; continue; }
                case 38:
                    possiblySubstitutedFunction = o0;
                    possiblySubstitutedFunction = bridge.Runtime.cast(possiblySubstitutedFunction, api.c7.JavaClassConstructorDescriptor.class);
                    possiblySubstitutedFunction = ((api.U6.DeclarationDescriptorNonRootImpl) possiblySubstitutedFunction).getSource();
                    i4 = (possiblySubstitutedFunction instanceof api.g7.JavaSourceElementFactory$a ? 1 : 0);
                    if (i4 == 0) { block = 40; continue; }
                case 39:
                    possiblySubstitutedFunction = bridge.Runtime.cast(possiblySubstitutedFunction, api.g7.JavaSourceElementFactory$a.class);
                    block = 41; continue;
                case 40:
                    possiblySubstitutedFunction = o2;
                case 41:
                    if (possiblySubstitutedFunction == null) { block = 43; continue; }
                case 42:
                    o2 = ((api.g7.JavaSourceElementFactory$a) possiblySubstitutedFunction).b();
                case 43:
                    iA1 = (o2 instanceof api.X6.ReflectJavaConstructor ? 1 : 0);
                    if (iA1 == 0) { block = 45; continue; }
                case 44:
                    possiblySubstitutedFunction = api.L6.RuntimeTypeMapper$b$h$b.$allocate();
                    o2 = bridge.Runtime.cast(o2, api.X6.ReflectJavaConstructor.class);
                    o0 = ((api.X6.ReflectJavaConstructor) o2).T();
                    ((api.L6.RuntimeTypeMapper$b$h$b) possiblySubstitutedFunction).$init(o0);
                    block = 48; continue;
                case 45:
                    iA1 = (o2 instanceof api.X6.ReflectJavaClass$l ? 1 : 0);
                    if (iA1 == 0) { block = 49; continue; }
                case 46:
                    possiblySubstitutedFunction = o2;
                    possiblySubstitutedFunction = bridge.Runtime.cast(possiblySubstitutedFunction, api.X6.ReflectJavaClass$l.class);
                    i4 = ((api.X6.ReflectJavaClass$l) possiblySubstitutedFunction).t();
                    if (i4 == 0) { block = 49; continue; }
                case 47:
                    o0 = api.L6.RuntimeTypeMapper$a$h$a.$allocate();
                    possiblySubstitutedFunction = ((api.X6.ReflectJavaClass$l) possiblySubstitutedFunction).S();
                    ((api.L6.RuntimeTypeMapper$a$h$a) o0).$init(possiblySubstitutedFunction);
                    possiblySubstitutedFunction = o0;
                case 48:
                    return possiblySubstitutedFunction;
                case 49:
                    possiblySubstitutedFunction = api.L6.KotlinReflectionInternalError.$allocate();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Incorrect resolution sequence for Java constructor ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o0);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    ((api.java.lang.StringBuilder) o4).append$2(o2);
                    ((api.java.lang.StringBuilder) o4).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.L6.KotlinReflectionInternalError) possiblySubstitutedFunction).$init(o0);
                    throw (Throwable) possiblySubstitutedFunction;
                case 50:
                    iA1 = ((api.L6.RuntimeTypeMapper$K) self).b(o0);
                    if (iA1 == 0) { block = 52; continue; }
                case 51:
                    possiblySubstitutedFunction = ((api.L6.RuntimeTypeMapper$K) self).d(o0);
                    return possiblySubstitutedFunction;
                case 52:
                    possiblySubstitutedFunction = api.L6.KotlinReflectionInternalError.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o4 = "Unknown origin of ";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = ((api.java.lang.Object) o0).$getClass();
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    ((api.java.lang.StringBuilder) o2).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.L6.KotlinReflectionInternalError) possiblySubstitutedFunction).$init(o0);
                    throw (Throwable) possiblySubstitutedFunction;
            }
        }
    }
}
