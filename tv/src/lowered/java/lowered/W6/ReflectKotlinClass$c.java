package lowered.W6;

/** ReflectKotlinClass.kt (W6.c) */
public final class ReflectKotlinClass$c {
    /** LW6/c; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.W6.ReflectKotlinClass$c.$allocate();
        ((api.W6.ReflectKotlinClass$c) o0).$init();
        api.W6.ReflectKotlinClass$c.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/Class;)Lw7/f; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.lang.Class) arg1).isArray();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i0 = i0 + 1;
                    arg1 = ((api.java.lang.Class) arg1).getComponentType();
                    o1 = "getComponentType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    block = 1; continue;
                case 3:
                    i1 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (i1 == 0) { block = 9; continue; }
                case 4:
                    o1 = api.java.lang.Void.TYPE;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o1);
                    o2 = "topLevel(...)";
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.w7.ClassLiteralValue.$allocate();
                    o1 = api.O6.StandardNames$a.f;
                    o1 = ((api.q7.FqNameUnsafe) o1).l();
                    o1 = api.q7.ClassId.m(o1);
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    ((api.w7.ClassLiteralValue) arg1).$init(o1, i0);
                    return arg1;
                case 6:
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    arg1 = api.z7.JvmPrimitiveType.get(arg1);
                    arg1 = ((api.z7.JvmPrimitiveType) arg1).getPrimitiveType();
                    o1 = "getPrimitiveType(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    if (i0 <= 0) { block = 8; continue; }
                case 7:
                    o1 = api.w7.ClassLiteralValue.$allocate();
                    arg1 = ((api.O6.PrimitiveType) arg1).getArrayTypeFqName();
                    arg1 = api.q7.ClassId.m(arg1);
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
                    i0 = i0 + -1;
                    ((api.w7.ClassLiteralValue) o1).$init(arg1, i0);
                    return o1;
                case 8:
                    o1 = api.w7.ClassLiteralValue.$allocate();
                    arg1 = ((api.O6.PrimitiveType) arg1).getTypeFqName();
                    arg1 = api.q7.ClassId.m(arg1);
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
                    ((api.w7.ClassLiteralValue) o1).$init(arg1, i0);
                    return o1;
                case 9:
                    arg1 = api.X6.d.a(arg1);
                    o1 = api.Q6.JavaToKotlinClassMap.a;
                    o2 = ((api.q7.ClassId) arg1).b();
                    o3 = "asSingleFqName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o1 = ((api.Q6.JavaToKotlinClassMap) o1).m(o2);
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = o1;
                case 12:
                    o1 = api.w7.ClassLiteralValue.$allocate();
                    ((api.w7.ClassLiteralValue) o1).$init(arg1, i0);
                    return o1;
            }
        }
    }

    /** b(Ljava/lang/Class;Lj7/t$c;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "klass";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "visitor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg1 = ((api.java.lang.Class) arg1).getDeclaredAnnotations();
                    o0 = "getDeclaredAnnotations(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    ((api.W6.ReflectKotlinClass$c) self).f(arg2, o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    ((api.j7.KotlinJvmBinaryClass$c) arg2).a();
                    return;
            }
        }
    }

    /** c(Ljava/lang/Class;Lj7/t$d;)V */
    public static void c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i12 = 0, i13 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Class) arg1).getDeclaredConstructors();
                    o1 = "getDeclaredConstructors(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i1) { block = 21; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o5 = api.q7.SpecialNames.i;
                    o6 = api.W6.ReflectKotlinClass$m.a;
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    o6 = ((api.W6.ReflectKotlinClass$m) o6).a(o4);
                    o7 = arg2;
                    o5 = ((api.j7.KotlinJvmBinaryClass$d) o7).b(o5, o6);
                    if (o5 != null) { block = 4; continue; }
                case 3:
                    o11 = self;
                    o16 = o0;
                    i17 = i1;
                    block = 20; continue;
                case 4:
                    o6 = ((api.java.lang.reflect.Constructor) o4).getDeclaredAnnotations();
                    o8 = "getDeclaredAnnotations(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o8);
                    i8 = java.lang.reflect.Array.getLength(o6);
                    i9 = 0;
                    o9 = null;
                case 5:
                    if (i9 >= i8) { block = 7; continue; }
                case 6:
                    o10 = ((Object[]) o6)[i9];
                    api.kotlin.jvm.internal.Intrinsics.c(o10);
                    o11 = self;
                    ((api.W6.ReflectKotlinClass$c) o11).f(o5, o10);
                    i9 = i9 + 1;
                    block = 5; continue;
                case 7:
                    o11 = self;
                    o6 = ((api.java.lang.reflect.Constructor) o4).getParameterAnnotations();
                    api.kotlin.jvm.internal.Intrinsics.c(o6);
                    i8 = java.lang.reflect.Array.getLength(o6);
                    i9 = 1;
                    if (i8 != 0) { block = 9; continue; }
                case 8:
                    i8 = i9;
                    block = 10; continue;
                case 9:
                    i8 = 0;
                    o8 = null;
                case 10:
                    i8 = i8 ^ i9;
                    if (i8 == 0) { block = 19; continue; }
                case 11:
                    o4 = ((api.java.lang.reflect.Constructor) o4).getParameterTypes();
                    i4 = java.lang.reflect.Array.getLength(o4);
                    i8 = java.lang.reflect.Array.getLength(o6);
                    i4 = i4 - i8;
                    i8 = java.lang.reflect.Array.getLength(o6);
                    i9 = 0;
                    o9 = null;
                case 12:
                    if (i9 >= i8) { block = 19; continue; }
                case 13:
                    o10 = ((Object[]) o6)[i9];
                    api.kotlin.jvm.internal.Intrinsics.c(o10);
                    i12 = java.lang.reflect.Array.getLength(o10);
                    i13 = 0;
                    o13 = null;
                case 14:
                    if (i13 >= i12) { block = 18; continue; }
                case 15:
                    o14 = ((Object[]) o10)[i13];
                    o15 = api.A6.JvmClassMapping.a(o14);
                    o15 = api.A6.JvmClassMapping.b(o15);
                    i2 = i9 + i4;
                    o16 = o0;
                    o0 = api.X6.d.a(o15);
                    i17 = i1;
                    o1 = api.W6.ReflectAnnotationSource.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.c(o14);
                    ((api.W6.ReflectAnnotationSource) o1).$init(o14);
                    o0 = ((api.j7.KotlinJvmBinaryClass$e) o5).b(i2, o0, o1);
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    o1 = api.W6.ReflectKotlinClass$c.a;
                    ((api.W6.ReflectKotlinClass$c) o1).h(o0, o14, o15);
                case 17:
                    i13 = i13 + 1;
                    o0 = o16;
                    i1 = i17;
                    block = 14; continue;
                case 18:
                    o16 = o0;
                    i17 = i1;
                    i9 = i9 + 1;
                    block = 12; continue;
                case 19:
                    o16 = o0;
                    i17 = i1;
                    ((api.j7.KotlinJvmBinaryClass$c) o5).a();
                case 20:
                    i3 = i3 + 1;
                    o0 = o16;
                    i1 = i17;
                    block = 1; continue;
                case 21:
                    o11 = self;
                    return;
            }
        }
    }

    /** d(Ljava/lang/Class;Lj7/t$d;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getDeclaredFields();
                    o0 = "getDeclaredFields(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 9; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = ((api.java.lang.reflect.Field) o3).getName();
                    o4 = api.q7.Name.j(o4);
                    o5 = "identifier(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    o5 = api.W6.ReflectKotlinClass$m.a;
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    o5 = ((api.W6.ReflectKotlinClass$m) o5).b(o3);
                    i6 = 0;
                    o6 = null;
                    o4 = ((api.j7.KotlinJvmBinaryClass$d) arg2).a(o4, o5, o6);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o3 = ((api.java.lang.reflect.Field) o3).getDeclaredAnnotations();
                    o5 = "getDeclaredAnnotations(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o5);
                    i5 = java.lang.reflect.Array.getLength(o3);
                    i6 = i1;
                case 5:
                    if (i6 >= i5) { block = 7; continue; }
                case 6:
                    o7 = ((Object[]) o3)[i6];
                    api.kotlin.jvm.internal.Intrinsics.c(o7);
                    ((api.W6.ReflectKotlinClass$c) self).f(o4, o7);
                    i6 = i6 + 1;
                    block = 5; continue;
                case 7:
                    ((api.j7.KotlinJvmBinaryClass$c) o4).a();
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    return;
            }
        }
    }

    /** e(Ljava/lang/Class;Lj7/t$d;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i3 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Class) arg1).getDeclaredMethods();
                    o1 = "getDeclaredMethods(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i1) { block = 17; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o5 = ((api.java.lang.reflect.Method) o4).getName();
                    o5 = api.q7.Name.j(o5);
                    o6 = "identifier(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o5, o6);
                    o6 = api.W6.ReflectKotlinClass$m.a;
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    o6 = ((api.W6.ReflectKotlinClass$m) o6).c(o4);
                    o7 = arg2;
                    o5 = ((api.j7.KotlinJvmBinaryClass$d) o7).b(o5, o6);
                    if (o5 != null) { block = 4; continue; }
                case 3:
                    o11 = self;
                    block = 16; continue;
                case 4:
                    o6 = ((api.java.lang.reflect.Method) o4).getDeclaredAnnotations();
                    o8 = "getDeclaredAnnotations(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o8);
                    i8 = java.lang.reflect.Array.getLength(o6);
                    i9 = 0;
                    o9 = null;
                case 5:
                    if (i9 >= i8) { block = 7; continue; }
                case 6:
                    o10 = ((Object[]) o6)[i9];
                    api.kotlin.jvm.internal.Intrinsics.c(o10);
                    o11 = self;
                    ((api.W6.ReflectKotlinClass$c) o11).f(o5, o10);
                    i9 = i9 + 1;
                    block = 5; continue;
                case 7:
                    o11 = self;
                    o4 = ((api.java.lang.reflect.Method) o4).getParameterAnnotations();
                    o6 = "getParameterAnnotations(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o6);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.annotation.Annotation[][].class);
                    i6 = java.lang.reflect.Array.getLength(o4);
                    i8 = 0;
                    o8 = null;
                case 8:
                    if (i8 >= i6) { block = 15; continue; }
                case 9:
                    o9 = ((Object[]) o4)[i8];
                    api.kotlin.jvm.internal.Intrinsics.c(o9);
                    i10 = java.lang.reflect.Array.getLength(o9);
                    i12 = 0;
                    o12 = null;
                case 10:
                    if (i12 >= i10) { block = 14; continue; }
                case 11:
                    o13 = ((Object[]) o9)[i12];
                    o14 = api.A6.JvmClassMapping.a(o13);
                    o14 = api.A6.JvmClassMapping.b(o14);
                    o15 = api.X6.d.a(o14);
                    o2 = api.W6.ReflectAnnotationSource.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.c(o13);
                    ((api.W6.ReflectAnnotationSource) o2).$init(o13);
                    o2 = ((api.j7.KotlinJvmBinaryClass$e) o5).b(i8, o15, o2);
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    o15 = api.W6.ReflectKotlinClass$c.a;
                    ((api.W6.ReflectKotlinClass$c) o15).h(o2, o13, o14);
                case 13:
                    i12 = i12 + 1;
                    block = 10; continue;
                case 14:
                    i8 = i8 + 1;
                    block = 8; continue;
                case 15:
                    ((api.j7.KotlinJvmBinaryClass$c) o5).a();
                case 16:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 17:
                    o11 = self;
                    return;
            }
        }
    }

    /** f(Lj7/t$c;Ljava/lang/annotation/Annotation;)V */
    public static void f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A6.JvmClassMapping.a(arg2);
                    o0 = api.A6.JvmClassMapping.b(o0);
                    o1 = api.X6.d.a(o0);
                    o2 = api.W6.ReflectAnnotationSource.$allocate();
                    ((api.W6.ReflectAnnotationSource) o2).$init(arg2);
                    arg1 = ((api.j7.KotlinJvmBinaryClass$c) arg1).c(o1, o2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o1 = api.W6.ReflectKotlinClass$c.a;
                    ((api.W6.ReflectKotlinClass$c) o1).h(arg1, arg2, o0);
                case 2:
                    return;
            }
        }
    }

    /** g(Lj7/t$a;Lq7/f;Ljava/lang/Object;)V */
    public static void g(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) arg3).$getClass();
                    o1 = api.java.lang.Class.class;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    o3 = "null cannot be cast to non-null type java.lang.Class<*>";
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.d(arg3, o3);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Class.class);
                    arg3 = ((api.W6.ReflectKotlinClass$c) self).a(arg3);
                    ((api.j7.KotlinJvmBinaryClass$a) arg1).f(arg2, arg3);
                    block = 35; continue;
                case 2:
                    o2 = api.W6.ReflectKotlinClass$i.a();
                    i2 = ((api.java.util.Set) o2).contains(o0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    ((api.j7.KotlinJvmBinaryClass$a) arg1).c(arg2, arg3);
                    block = 35; continue;
                case 4:
                    i2 = api.X6.d.g(o0);
                    o4 = "identifier(...)";
                    o5 = "null cannot be cast to non-null type kotlin.Enum<*>";
                    if (i2 == 0) { block = 9; continue; }
                case 5:
                    i1 = ((api.java.lang.Class) o0).isEnum();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = ((api.java.lang.Class) o0).getEnclosingClass();
                case 8:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o0 = api.X6.d.a(o0);
                    api.kotlin.jvm.internal.Intrinsics.d(arg3, o5);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Enum.class);
                    arg3 = ((api.java.lang.Enum) arg3).name();
                    arg3 = api.q7.Name.j(arg3);
                    api.kotlin.jvm.internal.Intrinsics.e(arg3, o4);
                    ((api.j7.KotlinJvmBinaryClass$a) arg1).e(arg2, o0, arg3);
                    block = 35; continue;
                case 9:
                    o2 = api.java.lang.annotation.Annotation.class;
                    i6 = ((api.java.lang.Class) o2).isAssignableFrom(o0);
                    o7 = "null cannot be cast to non-null type kotlin.Annotation";
                    if (i6 == 0) { block = 13; continue; }
                case 10:
                    o0 = ((api.java.lang.Class) o0).getInterfaces();
                    o1 = "getInterfaces(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = api.n6.i.h0(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o1 = api.X6.d.a(o0);
                    arg1 = ((api.j7.KotlinJvmBinaryClass$a) arg1).d(arg2, o1);
                    if (arg1 != null) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    api.kotlin.jvm.internal.Intrinsics.d(arg3, o7);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.annotation.Annotation.class);
                    ((api.W6.ReflectKotlinClass$c) self).h(arg1, arg3, o0);
                    block = 35; continue;
                case 13:
                    i6 = ((api.java.lang.Class) o0).isArray();
                    if (i6 == 0) { block = 36; continue; }
                case 14:
                    arg1 = ((api.j7.KotlinJvmBinaryClass$a) arg1).b(arg2);
                    if (arg1 != null) { block = 16; continue; }
                case 15:
                    return;
                case 16:
                    arg2 = ((api.java.lang.Class) o0).getComponentType();
                    i0 = ((api.java.lang.Class) arg2).isEnum();
                    i6 = 0;
                    o6 = null;
                    o8 = "null cannot be cast to non-null type kotlin.Array<*>";
                    if (i0 == 0) { block = 20; continue; }
                case 17:
                    api.kotlin.jvm.internal.Intrinsics.c(arg2);
                    arg2 = api.X6.d.a(arg2);
                    api.kotlin.jvm.internal.Intrinsics.d(arg3, o8);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Object[].class);
                    i0 = java.lang.reflect.Array.getLength(arg3);
                case 18:
                    if (i6 >= i0) { block = 34; continue; }
                case 19:
                    o1 = ((Object[]) arg3)[i6];
                    api.kotlin.jvm.internal.Intrinsics.d(o1, o5);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Enum.class);
                    o1 = ((api.java.lang.Enum) o1).name();
                    o1 = api.q7.Name.j(o1);
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o4);
                    ((api.j7.KotlinJvmBinaryClass$b) arg1).c(arg2, o1);
                    i6 = i6 + 1;
                    block = 18; continue;
                case 20:
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg2, o1);
                    if (i0 == 0) { block = 24; continue; }
                case 21:
                    api.kotlin.jvm.internal.Intrinsics.d(arg3, o8);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Object[].class);
                    iA2 = java.lang.reflect.Array.getLength(arg3);
                case 22:
                    if (i6 >= iA2) { block = 34; continue; }
                case 23:
                    o0 = ((Object[]) arg3)[i6];
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    o0 = ((api.W6.ReflectKotlinClass$c) self).a(o0);
                    ((api.j7.KotlinJvmBinaryClass$b) arg1).e(o0);
                    i6 = i6 + 1;
                    block = 22; continue;
                case 24:
                    i0 = ((api.java.lang.Class) o2).isAssignableFrom(arg2);
                    if (i0 == 0) { block = 31; continue; }
                case 25:
                    api.kotlin.jvm.internal.Intrinsics.d(arg3, o8);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Object[].class);
                    i0 = java.lang.reflect.Array.getLength(arg3);
                case 26:
                    if (i6 >= i0) { block = 34; continue; }
                case 27:
                    o1 = ((Object[]) arg3)[i6];
                    api.kotlin.jvm.internal.Intrinsics.c(arg2);
                    o2 = api.X6.d.a(arg2);
                    o2 = ((api.j7.KotlinJvmBinaryClass$b) arg1).d(o2);
                    if (o2 != null) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    api.kotlin.jvm.internal.Intrinsics.d(o1, o7);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.annotation.Annotation.class);
                    ((api.W6.ReflectKotlinClass$c) self).h(o2, o1, arg2);
                case 30:
                    i6 = i6 + 1;
                    block = 26; continue;
                case 31:
                    api.kotlin.jvm.internal.Intrinsics.d(arg3, o8);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Object[].class);
                    iA2 = java.lang.reflect.Array.getLength(arg3);
                case 32:
                    if (i6 >= iA2) { block = 34; continue; }
                case 33:
                    o0 = ((Object[]) arg3)[i6];
                    ((api.j7.KotlinJvmBinaryClass$b) arg1).b(o0);
                    i6 = i6 + 1;
                    block = 32; continue;
                case 34:
                    ((api.j7.KotlinJvmBinaryClass$b) arg1).a();
                case 35:
                    return;
                case 36:
                    arg1 = api.java.lang.UnsupportedOperationException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "Unsupported annotation argument value (";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    o0 = "): ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    ((api.java.lang.StringBuilder) arg2).append$2(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.UnsupportedOperationException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** h(Lj7/t$a;Ljava/lang/annotation/Annotation;Ljava/lang/Class;)V */
    public static void h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.java.lang.Class) arg3).getDeclaredMethods();
                    o0 = "getDeclaredMethods(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg3, o0);
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((Object[]) arg3)[i1];
                    i3 = 0;
                    o3 = null;
                case 3:
                    try {
                        o3 = ((api.java.lang.reflect.Method) o2).invoke(arg2, o3);
                        api.kotlin.jvm.internal.Intrinsics.c(o3);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o2 = ((api.java.lang.reflect.Method) o2).getName();
                    o2 = api.q7.Name.j(o2);
                    o4 = "identifier(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o4);
                    ((api.W6.ReflectKotlinClass$c) self).g(arg1, o2, o3);
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    ((api.j7.KotlinJvmBinaryClass$a) arg1).a();
                    return;
            }
        }
    }

    /** i(Ljava/lang/Class;Lj7/t$d;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "klass";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "memberVisitor";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        ((api.W6.ReflectKotlinClass$c) self).e(arg1, arg2);
        ((api.W6.ReflectKotlinClass$c) self).c(arg1, arg2);
        ((api.W6.ReflectKotlinClass$c) self).d(arg1, arg2);
        return;
    }
}
