package lowered.c8;

/** ReadKotlinClassHeaderAnnotationVisitor.java (c8.b) */
public final class ReadKotlinClassHeaderAnnotationVisitor {
    public static boolean j;
    /** Ljava/util/Map; */
    public static Object k;
    /** [I */
    public int[] a;
    public String b;
    public int c;
    public String d;
    /** [Ljava/lang/String; */
    public String[] e;
    /** [Ljava/lang/String; */
    public String[] f;
    /** [Ljava/lang/String; */
    public String[] g;
    /** Lc8/a$a; */
    public Object h;
    /** [Ljava/lang/String; */
    public String[] i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "true";
                        o1 = "kotlin.ignore.old.metadata";
                        o1 = api.java.lang.System.getProperty(o1);
                        i0 = ((api.java.lang.String) o0).$equals(o1);
                        api.c8.ReadKotlinClassHeaderAnnotationVisitor.j = i0;
                    } catch (caught.api.java.security.AccessControlException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    api.c8.ReadKotlinClassHeaderAnnotationVisitor.j = i0;
                case 3:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    api.c8.ReadKotlinClassHeaderAnnotationVisitor.k = o0;
                    o1 = api.i8.FqName.$allocate();
                    o2 = "kotlin.jvm.internal.KotlinClass";
                    ((api.i8.FqName) o1).$init(o2);
                    o1 = api.i8.ClassId.m(o1);
                    o2 = api.c8.KotlinClassHeader$a.CLASS;
                    ((api.java.util.Map) o0).put(o1, o2);
                    o1 = api.i8.FqName.$allocate();
                    o2 = "kotlin.jvm.internal.KotlinFileFacade";
                    ((api.i8.FqName) o1).$init(o2);
                    o1 = api.i8.ClassId.m(o1);
                    o2 = api.c8.KotlinClassHeader$a.FILE_FACADE;
                    ((api.java.util.Map) o0).put(o1, o2);
                    o1 = api.i8.FqName.$allocate();
                    o2 = "kotlin.jvm.internal.KotlinMultifileClass";
                    ((api.i8.FqName) o1).$init(o2);
                    o1 = api.i8.ClassId.m(o1);
                    o2 = api.c8.KotlinClassHeader$a.MULTIFILE_CLASS;
                    ((api.java.util.Map) o0).put(o1, o2);
                    o1 = api.i8.FqName.$allocate();
                    o2 = "kotlin.jvm.internal.KotlinMultifileClassPart";
                    ((api.i8.FqName) o1).$init(o2);
                    o1 = api.i8.ClassId.m(o1);
                    o2 = api.c8.KotlinClassHeader$a.MULTIFILE_CLASS_PART;
                    ((api.java.util.Map) o0).put(o1, o2);
                    o1 = api.i8.FqName.$allocate();
                    o2 = "kotlin.jvm.internal.KotlinSyntheticClass";
                    ((api.i8.FqName) o1).$init(o2);
                    o1 = api.i8.ClassId.m(o1);
                    o2 = api.c8.KotlinClassHeader$a.SYNTHETIC_CLASS;
                    ((api.java.util.Map) o0).put(o1, o2);
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).a = o0;
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).b = o0;
        i1 = 0;
        o1 = null;
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).c = i1;
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).d = o0;
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).e = o0;
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).f = o0;
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).g = o0;
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).h = o0;
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).i = o0;
        return;
    }

    /** d(I)V */
    public static void d(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o0 = new api.java.lang.Object[i0];
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg1 == i2) { block = 2; continue; }
                case 1:
                    oA0 = "classId";
                    ((Object[]) o0)[i1] = oA0;
                    block = 3; continue;
                case 2:
                    oA0 = "source";
                    ((Object[]) o0)[i1] = oA0;
                case 3:
                    oA0 = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
                    ((Object[]) o0)[i2] = oA0;
                    arg1 = 2;
                    o1 = "visitAnnotation";
                    ((Object[]) o0)[arg1] = o1;
                    oA0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    oA0 = api.java.lang.String.format(oA0, o0);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(Lc8/b;[Ljava/lang/String;)[Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) arg1).i = arg2;
        return arg2;
    }

    /** f(Lc8/b;Lc8/a$a;)Lc8/a$a; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) arg1).h = arg2;
        return arg2;
    }

    /** g(Lc8/b;[I)[I */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) arg1).a = arg2;
        return arg2;
    }

    /** h(Lc8/b;Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) arg1).b = arg2;
        return arg2;
    }

    /** i(Lc8/b;I)I */
    public static int i(Object arg1, int arg2) throws Throwable {
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) arg1).c = arg2;
        return arg2;
    }

    /** j(Lc8/b;Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) arg1).d = arg2;
        return arg2;
    }

    /** k(Lc8/b;[Ljava/lang/String;)[Ljava/lang/String; */
    public static Object k(Object arg1, Object arg2) throws Throwable {
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) arg1).e = arg2;
        return arg2;
    }

    /** l(Lc8/b;[Ljava/lang/String;)[Ljava/lang/String; */
    public static Object l(Object arg1, Object arg2) throws Throwable {
        ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) arg1).f = arg2;
        return arg2;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        return;
    }

    /** c(Li8/b;LJ7/b0;)Lb8/t$a; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.c8.ReadKotlinClassHeaderAnnotationVisitor.d(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA2 = 1;
                    api.c8.ReadKotlinClassHeaderAnnotationVisitor.d(iA2);
                case 4:
                    arg2 = ((api.i8.ClassId) arg1).b();
                    o0 = api.S7.JvmAnnotationNames$B.a;
                    i0 = ((api.i8.FqName) arg2).$equals(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.c8.ReadKotlinClassHeaderAnnotationVisitor$c.$allocate();
                    ((api.c8.ReadKotlinClassHeaderAnnotationVisitor$c) arg1).$init(self, o1);
                    return arg1;
                case 6:
                    o0 = api.S7.JvmAnnotationNames$B.t;
                    iA2 = ((api.i8.FqName) arg2).$equals(o0);
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.c8.ReadKotlinClassHeaderAnnotationVisitor$d.$allocate();
                    ((api.c8.ReadKotlinClassHeaderAnnotationVisitor$d) arg1).$init(self, o1);
                    return arg1;
                case 8:
                    iA2 = api.c8.ReadKotlinClassHeaderAnnotationVisitor.j;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    arg2 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).h;
                    if (arg2 == null) { block = 12; continue; }
                case 11:
                    return o1;
                case 12:
                    arg2 = api.c8.ReadKotlinClassHeaderAnnotationVisitor.k;
                    arg1 = ((api.java.util.Map) arg2).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.c8.KotlinClassHeader$a.class);
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).h = arg1;
                    arg1 = api.c8.ReadKotlinClassHeaderAnnotationVisitor$e.$allocate();
                    ((api.c8.ReadKotlinClassHeaderAnnotationVisitor$e) arg1).$init(self, o1);
                    return arg1;
                case 14:
                    return o1;
            }
        }
    }

    /** m(Lh8/e;)Lc8/a; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).h;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 14; continue; }
                case 1:
                    o0 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).a;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    o4 = api.h8.JvmMetadataVersion.$allocate();
                    o0 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).a;
                    i2 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).c;
                    i2 = i2 & 8;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i2 = 1;
                    block = 6; continue;
                case 5:
                    i2 = 0;
                    o2 = null;
                case 6:
                    ((api.h8.JvmMetadataVersion) o4).$init(o0, i2);
                    iA1 = ((api.h8.JvmMetadataVersion) o4).h(arg1);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).e;
                    ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).g = arg1;
                    ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).e = o1;
                    block = 11; continue;
                case 8:
                    iA1 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).o();
                    if (iA1 == 0) { block = 11; continue; }
                case 9:
                    arg1 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).e;
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    return o1;
                case 11:
                    arg1 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).i;
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    o1 = api.h8.BitEncoding.e(arg1);
                case 13:
                    o11 = o1;
                    arg1 = api.c8.KotlinClassHeader.$allocate();
                    o3 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).h;
                    o5 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).e;
                    o6 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).g;
                    o7 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).f;
                    o8 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).b;
                    i9 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).c;
                    o10 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).d;
                    o2 = arg1;
                    ((api.c8.KotlinClassHeader) o2).$init(o3, o4, o5, o6, o7, o8, i9, o10, o11);
                    return arg1;
                case 14:
                    return o1;
            }
        }
    }

    /** n()Lc8/a; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.h8.JvmMetadataVersion.i;
        o0 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).m(o0);
        return o0;
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c8.ReadKotlinClassHeaderAnnotationVisitor) self).h;
                    o1 = api.c8.KotlinClassHeader$a.CLASS;
                    if (o0 == o1) { block = 5; continue; }
                case 1:
                    o1 = api.c8.KotlinClassHeader$a.FILE_FACADE;
                    if (o0 == o1) { block = 5; continue; }
                case 2:
                    o1 = api.c8.KotlinClassHeader$a.MULTIFILE_CLASS_PART;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    block = 6; continue;
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
            }
        }
    }
}
