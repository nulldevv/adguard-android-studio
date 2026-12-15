package lowered.b8;

/** AbstractBinaryClassAnnotationAndConstantLoader.kt (b8.a) */
public abstract class AbstractBinaryClassAnnotationAndConstantLoader {
    /** Lz8/g; */
    public Object c;

    /** F(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object F(String arg1, Object arg2);

    /** H(Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object H(Object arg1);

    /** <init>(Lz8/n;Lb8/r;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "storageManager";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "kotlinClassFinder";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.b8.b) self).$init(arg2);
        arg2 = api.b8.AbstractBinaryClassAnnotationAndConstantLoader$d.$allocate();
        ((api.b8.AbstractBinaryClassAnnotationAndConstantLoader$d) arg2).$init(self);
        arg1 = ((api.z8.StorageManager) arg1).h(arg2);
        ((api.b8.AbstractBinaryClassAnnotationAndConstantLoader) self).c = arg1;
        return;
    }

    /** B(Lb8/a;Lb8/t;)Lb8/d; */
    public static Object B(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.b8.AbstractBinaryClassAnnotationAndConstantLoader) arg1).E(arg2);
        return arg1;
    }

    /** C(Lb8/t;)Lb8/d; */
    public static Object C(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "binaryClass";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.b8.AbstractBinaryClassAnnotationAndConstantLoader) self).c;
        arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.b8.AbstractBinaryClassAnnotationLoader$d.class);
        return arg1;
    }

    /** D(Li8/b;Ljava/util/Map;)Z */
    public static int D(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "annotationClassId";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.F7.SpecialJvmAnnotations.a;
                    o0 = ((api.F7.SpecialJvmAnnotations) o0).a();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg1 = "value";
                    arg1 = api.i8.Name.j(arg1);
                    arg1 = ((api.java.util.Map) arg2).get(arg1);
                    iA2 = (arg1 instanceof api.o8.q ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.o8.q.class);
                    block = 5; continue;
                case 4:
                    arg1 = o1;
                case 5:
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    arg1 = ((api.o8.g) arg1).b();
                    iA2 = (arg1 instanceof api.o8.q$b$b ? 1 : 0);
                    if (iA2 == 0) { block = 9; continue; }
                case 8:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.o8.q$b$b.class);
                case 9:
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    return i0;
                case 11:
                    arg1 = ((api.o8.q$b$b) o1).b();
                    iA1 = ((api.b8.b) self).v(arg1);
                    return iA1;
            }
        }
    }

    /** E(Lb8/t;)Lb8/d; */
    public static Object E(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        o6 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o6).$init();
        o7 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o7).$init();
        o8 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o8).$init();
        o9 = api.b8.AbstractBinaryClassAnnotationAndConstantLoader$b.$allocate();
        o0 = o9;
        o1 = self;
        o2 = o6;
        o3 = arg1;
        o4 = o8;
        o5 = o7;
        ((api.b8.AbstractBinaryClassAnnotationAndConstantLoader$b) o0).$init(o1, o2, o3, o4, o5);
        o0 = ((api.b8.b) self).q(arg1);
        ((api.b8.KotlinJvmBinaryClass) arg1).a(o9, o0);
        arg1 = api.b8.AbstractBinaryClassAnnotationLoader$d.$allocate();
        ((api.b8.AbstractBinaryClassAnnotationLoader$d) arg1).$init(o6, o7, o8);
        return arg1;
    }

    /** G(Lw8/A;Ld8/n;Lw8/b;LA8/G;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object; */
    public static Object G(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i9 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.b8.b.b;
                    o1 = api.f8.Flags.B;
                    i2 = ((api.d8.ProtoBuf$n) arg2).b0();
                    o4 = ((api.f8.Flags$b) o1).f(i2);
                    i5 = api.h8.JvmProtoBufUtil.f(arg2);
                    o6 = ((api.b8.b) self).u();
                    o7 = ((api.b8.b) self).t();
                    i2 = 1;
                    i3 = 1;
                    o1 = arg1;
                    o0 = ((api.b8.AbstractBinaryClassAnnotationLoader$b) o0).a(o1, i2, i3, o4, i5, o6, o7);
                    o0 = ((api.b8.b) self).o(arg1, o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.b8.KotlinJvmBinaryClass) o0).b();
                    o2 = ((api.c8.KotlinClassHeader) o2).d();
                    o3 = api.b8.DeserializedDescriptorResolver.b;
                    o3 = ((api.b8.DeserializedDescriptorResolver$a) o3).a();
                    i9 = ((api.f8.BinaryVersion) o2).d(o3);
                    o6 = ((api.w8.ProtoContainer) arg1).b();
                    o7 = ((api.w8.ProtoContainer) arg1).d();
                    o4 = self;
                    o5 = arg2;
                    o8 = arg3;
                    arg1 = ((api.b8.b) o4).r(o5, o6, o7, o8, i9);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    arg2 = ((api.b8.AbstractBinaryClassAnnotationAndConstantLoader) self).c;
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
                    arg1 = ((api.kotlin.jvm.functions.Function2) arg5).invoke(arg2, arg1);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    iA2 = api.G7.UnsignedType$o.d(arg4);
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.b8.AbstractBinaryClassAnnotationAndConstantLoader) self).H(arg1);
                case 8:
                    return arg1;
            }
        }
    }

    /** a(Lw8/A;Ld8/n;LA8/G;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "expectedType";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o4 = api.w8.AnnotatedCallableKind.PROPERTY;
        o6 = api.b8.AbstractBinaryClassAnnotationAndConstantLoader$c.e;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o5 = arg3;
        arg1 = ((api.b8.AbstractBinaryClassAnnotationAndConstantLoader) o1).G(o2, o3, o4, o5, o6);
        return arg1;
    }

    /** c(Lw8/A;Ld8/n;LA8/G;)Ljava/lang/Object; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "expectedType";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o4 = api.w8.AnnotatedCallableKind.PROPERTY_GETTER;
        o6 = api.b8.AbstractBinaryClassAnnotationAndConstantLoader$a.e;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o5 = arg3;
        arg1 = ((api.b8.AbstractBinaryClassAnnotationAndConstantLoader) o1).G(o2, o3, o4, o5, o6);
        return arg1;
    }

    /** p(Lb8/t;)Lb8/b$a; */
    public static Object p(Object self, Object arg1) throws Throwable {
        arg1 = ((api.b8.AbstractBinaryClassAnnotationAndConstantLoader) self).C(arg1);
        return arg1;
    }
}
