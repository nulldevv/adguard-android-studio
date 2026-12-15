package lowered.b8;

/** BinaryClassAnnotationAndConstantLoaderImpl.kt (b8.e) */
public final class BinaryClassAnnotationAndConstantLoaderImpl$e {
    /** LJ7/H; */
    public Object d;
    /** LJ7/K; */
    public Object e;
    /** Lw8/e; */
    public Object f;
    /** Lh8/e; */
    public Object g;

    /** <init>(LJ7/H;LJ7/K;Lz8/n;Lb8/r;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "module";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "notFoundClasses";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "storageManager";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "kotlinClassFinder";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        ((api.b8.AbstractBinaryClassAnnotationAndConstantLoader) self).$init(arg3, arg4);
        ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) self).d = arg1;
        ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) self).e = arg2;
        arg3 = api.w8.AnnotationDeserializer.$allocate();
        ((api.w8.AnnotationDeserializer) arg3).$init(arg1, arg2);
        ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) self).f = arg3;
        arg1 = api.h8.JvmMetadataVersion.i;
        ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) self).g = arg1;
        return;
    }

    /** I(Lb8/e;Li8/f;Ljava/lang/Object;)Lo8/g; */
    public static Object I(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) arg1).J(arg2, arg3);
        return arg1;
    }

    /** F(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object F(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) self).L(arg1, arg2);
        return arg1;
    }

    /** H(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object H(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.o8.g.class);
        arg1 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) self).O(arg1);
        return arg1;
    }

    /** J(Li8/f;Ljava/lang/Object;)Lo8/g; */
    public static Object J(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o8.ConstantValueFactory.a;
                    o1 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) self).d;
                    arg2 = ((api.o8.ConstantValueFactory) o0).c(arg2, o1);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.o8.k.b;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unsupported annotation argument: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg2 = ((api.o8.k$a) arg2).a(arg1);
                case 2:
                    return arg2;
            }
        }
    }

    /** K(Ld8/b;Lf8/c;)LK7/c; */
    public static Object K(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "proto";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "nameResolver";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) self).f;
        arg1 = ((api.w8.AnnotationDeserializer) o0).a(arg1, arg2);
        return arg1;
    }

    /** L(Ljava/lang/String;Ljava/lang/Object;)Lo8/g; */
    public static Object L(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "desc";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "initializer";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    o2 = "ZBCS";
                    i3 = 0;
                    o3 = null;
                    i0 = api.N8.o.P(o2, arg1, i3, i0, o1);
                    if (i0 == 0) { block = 16; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Integer.class);
                    iA2 = ((api.java.lang.Integer) arg2).intValue();
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = 66;
                    if (i0 == i1) { block = 13; continue; }
                case 2:
                    i1 = 67;
                    if (i0 == i1) { block = 11; continue; }
                case 3:
                    i1 = 83;
                    if (i0 == i1) { block = 9; continue; }
                case 4:
                    i1 = 90;
                    if (i0 != i1) { block = 15; continue; }
                case 5:
                    o0 = "Z";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 15; continue; }
                case 6:
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    i3 = 1;
                case 8:
                    arg2 = api.java.lang.Boolean.valueOf(i3);
                    block = 16; continue;
                case 9:
                    o0 = "S";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 15; continue; }
                case 10:
                    iA1 = (short) iA2;
                    arg2 = api.java.lang.Short.valueOf(iA1);
                    block = 16; continue;
                case 11:
                    o0 = "C";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 15; continue; }
                case 12:
                    iA1 = (char) iA2;
                    arg2 = api.java.lang.Character.valueOf(iA1);
                    block = 16; continue;
                case 13:
                    o0 = "B";
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    iA1 = (byte) iA2;
                    arg2 = api.java.lang.Byte.valueOf(iA1);
                    block = 16; continue;
                case 15:
                    arg2 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 16:
                    arg1 = api.o8.ConstantValueFactory.a;
                    o0 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) self).d;
                    arg1 = ((api.o8.ConstantValueFactory) arg1).c(arg2, o0);
                    return arg1;
            }
        }
    }

    /** M(Li8/b;)LJ7/e; */
    public static Object M(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) self).d;
        o1 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) self).e;
        arg1 = api.J7.x.c(o0, arg1, o1);
        return arg1;
    }

    /** N(Lh8/e;)V */
    public static void N(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) self).g = arg1;
        return;
    }

    /** O(Lo8/g;)Lo8/g; */
    public static Object O(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "constant";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.o8.d ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.o8.x.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.o8.d.class);
                    arg1 = ((api.o8.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).byteValue();
                    ((api.o8.x) o0).$init(iA1);
                case 2:
                    arg1 = o0;
                    block = 9; continue;
                case 3:
                    i0 = (arg1 instanceof api.o8.u ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.o8.A.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.o8.u.class);
                    arg1 = ((api.o8.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).shortValue();
                    ((api.o8.A) o0).$init(iA1);
                    block = 2; continue;
                case 5:
                    i0 = (arg1 instanceof api.o8.m ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.o8.y.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.o8.m.class);
                    arg1 = ((api.o8.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    ((api.o8.y) o0).$init(iA1);
                    block = 2; continue;
                case 7:
                    i0 = (arg1 instanceof api.o8.r ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = api.o8.z.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.o8.r.class);
                    arg1 = ((api.o8.g) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
                    l1 = ((api.java.lang.Number) arg1).longValue();
                    ((api.o8.z) o0).$init(l1);
                    block = 2; continue;
                case 9:
                    return arg1;
            }
        }
    }

    /** t()Lh8/e; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) self).g;
        return o0;
    }

    /** w(Li8/b;LJ7/b0;Ljava/util/List;)Lb8/t$a; */
    public static Object w(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = "annotationClassId";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "source";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "result";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o3 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) self).M(arg1);
        o0 = api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b.$allocate();
        o1 = o0;
        o2 = self;
        o4 = arg1;
        o5 = arg3;
        o6 = arg2;
        ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$b) o1).$init(o2, o3, o4, o5, o6);
        return o0;
    }

    /** x(Ld8/b;Lf8/c;)Ljava/lang/Object; */
    public static Object x(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.b8.BinaryClassAnnotationAndConstantLoaderImpl$e) self).K(arg1, arg2);
        return arg1;
    }
}
