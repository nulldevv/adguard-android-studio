package lowered.k7;

/** k7.b */
public final class b {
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
    /** Lk7/a$a; */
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
                        api.k7.b.j = i0;
                    } catch (caught.api.java.security.AccessControlException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    api.k7.b.j = i0;
                case 3:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    api.k7.b.k = o0;
                    o1 = api.q7.c.$allocate();
                    o2 = "kotlin.jvm.internal.KotlinClass";
                    ((api.q7.c) o1).$init(o2);
                    o1 = api.q7.b.m(o1);
                    o2 = api.k7.a$a.CLASS;
                    ((api.java.util.Map) o0).put(o1, o2);
                    o1 = api.q7.c.$allocate();
                    o2 = "kotlin.jvm.internal.KotlinFileFacade";
                    ((api.q7.c) o1).$init(o2);
                    o1 = api.q7.b.m(o1);
                    o2 = api.k7.a$a.FILE_FACADE;
                    ((api.java.util.Map) o0).put(o1, o2);
                    o1 = api.q7.c.$allocate();
                    o2 = "kotlin.jvm.internal.KotlinMultifileClass";
                    ((api.q7.c) o1).$init(o2);
                    o1 = api.q7.b.m(o1);
                    o2 = api.k7.a$a.MULTIFILE_CLASS;
                    ((api.java.util.Map) o0).put(o1, o2);
                    o1 = api.q7.c.$allocate();
                    o2 = "kotlin.jvm.internal.KotlinMultifileClassPart";
                    ((api.q7.c) o1).$init(o2);
                    o1 = api.q7.b.m(o1);
                    o2 = api.k7.a$a.MULTIFILE_CLASS_PART;
                    ((api.java.util.Map) o0).put(o1, o2);
                    o1 = api.q7.c.$allocate();
                    o2 = "kotlin.jvm.internal.KotlinSyntheticClass";
                    ((api.q7.c) o1).$init(o2);
                    o1 = api.q7.b.m(o1);
                    o2 = api.k7.a$a.SYNTHETIC_CLASS;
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
        ((api.k7.b) self).a = o0;
        ((api.k7.b) self).b = o0;
        i1 = 0;
        o1 = null;
        ((api.k7.b) self).c = i1;
        ((api.k7.b) self).d = o0;
        ((api.k7.b) self).e = o0;
        ((api.k7.b) self).f = o0;
        ((api.k7.b) self).g = o0;
        ((api.k7.b) self).h = o0;
        ((api.k7.b) self).i = o0;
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

    /** e(Lk7/b;[Ljava/lang/String;)[Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        ((api.k7.b) arg1).i = arg2;
        return arg2;
    }

    /** f(Lk7/b;Lk7/a$a;)Lk7/a$a; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        ((api.k7.b) arg1).h = arg2;
        return arg2;
    }

    /** g(Lk7/b;[I)[I */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        ((api.k7.b) arg1).a = arg2;
        return arg2;
    }

    /** h(Lk7/b;Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object arg1, Object arg2) throws Throwable {
        ((api.k7.b) arg1).b = arg2;
        return arg2;
    }

    /** i(Lk7/b;I)I */
    public static int i(Object arg1, int arg2) throws Throwable {
        ((api.k7.b) arg1).c = arg2;
        return arg2;
    }

    /** j(Lk7/b;Ljava/lang/String;)Ljava/lang/String; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        ((api.k7.b) arg1).d = arg2;
        return arg2;
    }

    /** k(Lk7/b;[Ljava/lang/String;)[Ljava/lang/String; */
    public static Object k(Object arg1, Object arg2) throws Throwable {
        ((api.k7.b) arg1).e = arg2;
        return arg2;
    }

    /** l(Lk7/b;[Ljava/lang/String;)[Ljava/lang/String; */
    public static Object l(Object arg1, Object arg2) throws Throwable {
        ((api.k7.b) arg1).f = arg2;
        return arg2;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        return;
    }

    /** c(Lq7/b;LR6/b0;)Lj7/t$a; */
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
                    api.k7.b.d(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA2 = 1;
                    api.k7.b.d(iA2);
                case 4:
                    arg2 = ((api.q7.b) arg1).b();
                    o0 = api.a7.B.a;
                    i0 = ((api.q7.c) arg2).$equals(o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.k7.b$c.$allocate();
                    ((api.k7.b$c) arg1).$init(self, o1);
                    return arg1;
                case 6:
                    o0 = api.a7.B.t;
                    iA2 = ((api.q7.c) arg2).$equals(o0);
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.k7.b$d.$allocate();
                    ((api.k7.b$d) arg1).$init(self, o1);
                    return arg1;
                case 8:
                    iA2 = api.k7.b.j;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    arg2 = ((api.k7.b) self).h;
                    if (arg2 == null) { block = 12; continue; }
                case 11:
                    return o1;
                case 12:
                    arg2 = api.k7.b.k;
                    arg1 = ((api.java.util.Map) arg2).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.k7.a$a.class);
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    ((api.k7.b) self).h = arg1;
                    arg1 = api.k7.b$e.$allocate();
                    ((api.k7.b$e) arg1).$init(self, o1);
                    return arg1;
                case 14:
                    return o1;
            }
        }
    }

    /** m(Lp7/e;)Lk7/a; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.k7.b) self).h;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 14; continue; }
                case 1:
                    o0 = ((api.k7.b) self).a;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    o4 = api.p7.e.$allocate();
                    o0 = ((api.k7.b) self).a;
                    i2 = ((api.k7.b) self).c;
                    i2 = i2 & 8;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i2 = 1;
                    block = 6; continue;
                case 5:
                    i2 = 0;
                    o2 = null;
                case 6:
                    ((api.p7.e) o4).$init(o0, i2);
                    iA1 = ((api.p7.e) o4).h(arg1);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.k7.b) self).e;
                    ((api.k7.b) self).g = arg1;
                    ((api.k7.b) self).e = o1;
                    block = 11; continue;
                case 8:
                    iA1 = ((api.k7.b) self).o();
                    if (iA1 == 0) { block = 11; continue; }
                case 9:
                    arg1 = ((api.k7.b) self).e;
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    return o1;
                case 11:
                    arg1 = ((api.k7.b) self).i;
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    o1 = api.p7.a.e(arg1);
                case 13:
                    o11 = o1;
                    arg1 = api.k7.a.$allocate();
                    o3 = ((api.k7.b) self).h;
                    o5 = ((api.k7.b) self).e;
                    o6 = ((api.k7.b) self).g;
                    o7 = ((api.k7.b) self).f;
                    o8 = ((api.k7.b) self).b;
                    i9 = ((api.k7.b) self).c;
                    o10 = ((api.k7.b) self).d;
                    o2 = arg1;
                    ((api.k7.a) o2).$init(o3, o4, o5, o6, o7, o8, i9, o10, o11);
                    return arg1;
                case 14:
                    return o1;
            }
        }
    }

    /** n()Lk7/a; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.p7.e.i;
        o0 = ((api.k7.b) self).m(o0);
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
                    o0 = ((api.k7.b) self).h;
                    o1 = api.k7.a$a.CLASS;
                    if (o0 == o1) { block = 5; continue; }
                case 1:
                    o1 = api.k7.a$a.FILE_FACADE;
                    if (o0 == o1) { block = 5; continue; }
                case 2:
                    o1 = api.k7.a$a.MULTIFILE_CLASS_PART;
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
