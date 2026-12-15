package lowered.S7;

/** AbstractAnnotationTypeQualifierResolver.kt (S7.a) */
public abstract class AbstractAnnotationTypeQualifierResolver {
    /** LS7/a$a; */
    public static Object c;
    /** Ljava/util/Map; */
    public static Object d;
    /** LS7/x; */
    public Object a;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public Object b;

    /** b(Ljava/lang/Object;Z)Ljava/lang/Iterable; */
    public abstract Object b(Object arg1, boolean arg2);

    /** i(Ljava/lang/Object;)Li8/c; */
    public abstract Object i(Object arg1);

    /** j(Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object j(Object arg1);

    /** k(Ljava/lang/Object;)Ljava/lang/Iterable; */
    public abstract Object k(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.S7.AbstractAnnotationTypeQualifierResolver$a.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.S7.AbstractAnnotationTypeQualifierResolver$a) o0).$init(o1);
                    api.S7.AbstractAnnotationTypeQualifierResolver.c = o0;
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o1 = api.S7.AnnotationQualifierApplicabilityType.values();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o1)[i3];
                    o5 = ((api.S7.AnnotationQualifierApplicabilityType) o4).getJavaTarget();
                    o6 = ((api.java.util.Map) o0).get(o5);
                    if (o6 != null) { block = 4; continue; }
                case 3:
                    ((api.java.util.Map) o0).put(o5, o4);
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    api.S7.AbstractAnnotationTypeQualifierResolver.d = o0;
                    return;
            }
        }
    }

    /** <init>(LS7/x;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "javaTypeEnhancementState";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.S7.AbstractAnnotationTypeQualifierResolver) self).a = arg1;
        arg1 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) arg1).$init();
        ((api.S7.AbstractAnnotationTypeQualifierResolver) self).b = arg1;
        return;
    }

    /** a(Ljava/util/Set;)Ljava/util/Set; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.S7.AnnotationQualifierApplicabilityType.TYPE_USE;
                    i0 = ((api.java.util.Set) arg1).contains(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.S7.AnnotationQualifierApplicabilityType.values();
                    o0 = api.f7.i.L0(o0);
                    o1 = api.S7.AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
                    o0 = api.f7.V.k(o0, o1);
                    arg1 = api.f7.V.l(o0, arg1);
                case 2:
                    return arg1;
            }
        }
    }

    /** c(LS7/y;Ljava/lang/Iterable;)LS7/y; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "annotations";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).a;
                    i0 = ((api.S7.JavaTypeEnhancementState) o0).b();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).d(o1);
                    if (o1 == null) { block = 3; continue; }
                case 5:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 3; continue;
                case 6:
                    iA2 = ((api.java.util.List) o0).isEmpty();
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    return arg1;
                case 8:
                    if (arg1 == null) { block = 11; continue; }
                case 9:
                    arg2 = ((api.S7.JavaTypeQualifiersByElementType) arg1).b();
                    if (arg2 == null) { block = 11; continue; }
                case 10:
                    o1 = api.java.util.EnumMap.$allocate();
                    ((api.java.util.EnumMap) o1).$init$2(arg2);
                    block = 12; continue;
                case 11:
                    o1 = api.java.util.EnumMap.$allocate();
                    arg2 = api.S7.AnnotationQualifierApplicabilityType.class;
                    ((api.java.util.EnumMap) o1).$init(arg2);
                case 12:
                    arg2 = ((api.java.util.List) o0).iterator();
                    i0 = 0;
                    o0 = null;
                case 13:
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 14:
                    o2 = ((api.java.util.Iterator) arg2).next();
                    o2 = bridge.Runtime.cast(o2, api.S7.AnnotationQualifiersFqNames$r.class);
                    o3 = ((api.S7.AnnotationQualifiersFqNames$r) o2).e();
                    o3 = ((api.java.util.Collection) o3).iterator();
                case 15:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 13; continue; }
                case 16:
                    o0 = ((api.java.util.Iterator) o3).next();
                    o0 = bridge.Runtime.cast(o0, api.S7.AnnotationQualifierApplicabilityType.class);
                    ((api.java.util.Map) o1).put(o0, o2);
                    i0 = 1;
                    block = 15; continue;
                case 17:
                    if (i0 != 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    arg1 = api.S7.JavaTypeQualifiersByElementType.$allocate();
                    ((api.S7.JavaTypeQualifiersByElementType) arg1).$init(o1);
                case 20:
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/Object;)LS7/r; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).r(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).t(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o2 = ((api.e7.Tuples$n) o0).a();
                    o0 = ((api.e7.Tuples$n) o0).b();
                    o5 = o0;
                    o5 = bridge.Runtime.cast(o5, api.java.util.Set.class);
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).q(arg1);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).p(o2);
                case 6:
                    i0 = ((api.S7.ReportLevel) arg1).isIgnore();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    o0 = api.S7.AbstractAnnotationTypeQualifierResolver$b.e;
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).g(o2, o0);
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    o2 = api.S7.AnnotationQualifiersFqNames$r.$allocate();
                    iA1 = ((api.S7.ReportLevel) arg1).isWarning();
                    i3 = 1;
                    o4 = api.a8.NullabilityQualifierWithMigrationStatus.b(o0, o1, iA1, i3, o1);
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    o3 = o2;
                    ((api.S7.AnnotationQualifiersFqNames$r) o3).$init(o4, o5, i6, i7, o8);
                    return o2;
            }
        }
    }

    /** e(Ljava/lang/Iterable;)La8/f; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "annotations";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).i(o2);
                    o3 = api.S7.JvmAnnotationNames$C.p();
                    i3 = ((api.java.util.Set) o3).contains(o2);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.a8.f.READ_ONLY;
                    block = 6; continue;
                case 4:
                    o3 = api.S7.JvmAnnotationNames$C.m();
                    i2 = ((api.java.util.Set) o3).contains(o2);
                    if (i2 == 0) { block = 1; continue; }
                case 5:
                    o2 = api.a8.f.MUTABLE;
                case 6:
                    if (o1 == null) { block = 9; continue; }
                case 7:
                    if (o1 == o2) { block = 9; continue; }
                case 8:
                    return o0;
                case 9:
                    o1 = o2;
                    block = 1; continue;
                case 10:
                    return o1;
            }
        }
    }

    /** f(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)La8/i; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "annotations";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "forceWarning";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                    o1 = o0;
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 14; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).g(o2, arg2);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    block = 12; continue;
                case 4:
                    if (o2 == null) { block = 1; continue; }
                case 5:
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o2, o1);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    i3 = ((api.a8.NullabilityQualifierWithMigrationStatus) o2).d();
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    i3 = ((api.a8.NullabilityQualifierWithMigrationStatus) o1).d();
                    if (i3 != 0) { block = 10; continue; }
                case 9:
                    block = 1; continue;
                case 10:
                    i3 = ((api.a8.NullabilityQualifierWithMigrationStatus) o2).d();
                    if (i3 != 0) { block = 13; continue; }
                case 11:
                    i1 = ((api.a8.NullabilityQualifierWithMigrationStatus) o1).d();
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o1 = o2;
                    block = 1; continue;
                case 13:
                    return o0;
                case 14:
                    return o1;
            }
        }
    }

    /** g(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)La8/i; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).n(arg1, i0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).s(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).p(arg1);
                    i2 = ((api.S7.ReportLevel) arg1).isIgnore();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    return o1;
                case 6:
                    arg2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
                    arg2 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).n(o0, iA2);
                    if (arg2 == null) { block = 8; continue; }
                case 7:
                    iA1 = ((api.S7.ReportLevel) arg1).isWarning();
                    i0 = 1;
                    o1 = api.a8.NullabilityQualifierWithMigrationStatus.b(arg2, o1, iA1, i0, o1);
                case 8:
                    return o1;
            }
        }
    }

    /** h(Ljava/lang/Object;Li8/c;)Ljava/lang/Object; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).k(arg1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).i(o0);
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg2);
                    if (i1 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** l(Ljava/lang/Object;Li8/c;)Z */
    public static int l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).k(arg1);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).i(o0);
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 6:
                    i1 = 1;
                case 7:
                    return i1;
            }
        }
    }

    /** m(Ljava/lang/Object;)Z */
    public static int m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "annotation";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.G7.StandardNames$a.H;
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).h(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).b(arg1, i0);
                    i1 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.java.util.Collection.class);
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = "TYPE";
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 6; continue; }
                case 8:
                    i0 = 1;
                case 9:
                    return i0;
            }
        }
    }

    /** n(Ljava/lang/Object;Z)La8/i; */
    public static Object n(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).i(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).a;
                    o2 = ((api.S7.JavaTypeEnhancementState) o2).c();
                    o2 = ((api.kotlin.jvm.functions.Function1) o2).invoke(o0);
                    o2 = bridge.Runtime.cast(o2, api.S7.ReportLevel.class);
                    i3 = ((api.S7.ReportLevel) o2).isIgnore();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o3 = api.S7.JvmAnnotationNames$C.o();
                    i3 = ((api.java.util.List) o3).contains(o0);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.a8.h.NULLABLE;
                    block = 39; continue;
                case 6:
                    o3 = api.S7.JvmAnnotationNames$C.n();
                    i3 = ((api.java.util.List) o3).contains(o0);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.a8.h.NOT_NULL;
                    block = 39; continue;
                case 8:
                    o3 = api.S7.JvmAnnotationNames$C.j();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o0, o3);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o3 = api.S7.JvmAnnotationNames$C.g();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o0, o3);
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.a8.h.NULLABLE;
                    block = 39; continue;
                case 12:
                    o3 = api.S7.JvmAnnotationNames$C.k();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o0, o3);
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o3 = api.S7.JvmAnnotationNames$C.h();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o0, o3);
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    arg1 = api.a8.h.FORCE_FLEXIBILITY;
                    block = 39; continue;
                case 16:
                    o3 = api.S7.JvmAnnotationNames$C.f();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o0, o3);
                    if (i3 == 0) { block = 31; continue; }
                case 17:
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).b(arg1, i4);
                    arg1 = api.f7.q.m0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    if (arg1 == null) { block = 30; continue; }
                case 18:
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    switch (i0) {
                        case 73135176: block = 27; continue;
                        case 74175084: block = 25; continue;
                        case 433141802: block = 22; continue;
                        case 1933739535: block = 20; continue;
                    }
                case 19:
                    block = 28; continue;
                case 20:
                    o0 = "ALWAYS";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 == 0) { block = 28; continue; }
                case 21:
                    block = 30; continue;
                case 22:
                    o0 = "UNKNOWN";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 24; continue; }
                case 23:
                    block = 28; continue;
                case 24:
                    arg1 = api.a8.h.FORCE_FLEXIBILITY;
                    block = 39; continue;
                case 25:
                    o0 = "NEVER";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 29; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    o0 = "MAYBE";
                    iA1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (iA1 != 0) { block = 29; continue; }
                case 28:
                    return o1;
                case 29:
                    arg1 = api.a8.h.NULLABLE;
                    block = 39; continue;
                case 30:
                    arg1 = api.a8.h.NOT_NULL;
                    block = 39; continue;
                case 31:
                    arg1 = api.S7.JvmAnnotationNames$C.d();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, arg1);
                    if (iA1 == 0) { block = 33; continue; }
                case 32:
                    arg1 = api.a8.h.NULLABLE;
                    block = 39; continue;
                case 33:
                    arg1 = api.S7.JvmAnnotationNames$C.c();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, arg1);
                    if (iA1 == 0) { block = 35; continue; }
                case 34:
                    arg1 = api.a8.h.NOT_NULL;
                    block = 39; continue;
                case 35:
                    arg1 = api.S7.JvmAnnotationNames$C.a();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, arg1);
                    if (iA1 == 0) { block = 37; continue; }
                case 36:
                    arg1 = api.a8.h.NOT_NULL;
                    block = 39; continue;
                case 37:
                    arg1 = api.S7.JvmAnnotationNames$C.b();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, arg1);
                    if (iA1 == 0) { block = 43; continue; }
                case 38:
                    arg1 = api.a8.h.NULLABLE;
                case 39:
                    o0 = api.a8.NullabilityQualifierWithMigrationStatus.$allocate();
                    i1 = ((api.S7.ReportLevel) o2).isWarning();
                    if (i1 != 0) { block = 41; continue; }
                case 40:
                    if (arg2 == 0) { block = 42; continue; }
                case 41:
                    i4 = 1;
                case 42:
                    ((api.a8.NullabilityQualifierWithMigrationStatus) o0).$init(arg1, i4);
                    return o0;
                case 43:
                    return o1;
            }
        }
    }

    /** o(Ljava/lang/Object;)LS7/G; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).i(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = api.S7.AnnotationQualifiersFqNames$c.c();
                    i1 = ((api.java.util.Map) o1).containsKey(o0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).a;
                    arg1 = ((api.S7.JavaTypeEnhancementState) arg1).c();
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.S7.ReportLevel.class);
                    return arg1;
                case 3:
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).p(arg1);
                    return arg1;
            }
        }
    }

    /** p(Ljava/lang/Object;)LS7/G; */
    public static Object p(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).q(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).a;
                    arg1 = ((api.S7.JavaTypeEnhancementState) arg1).d();
                    arg1 = ((api.S7.Jsr305Settings) arg1).a();
                    return arg1;
            }
        }
    }

    /** q(Ljava/lang/Object;)LS7/G; */
    public static Object q(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).a;
                    o0 = ((api.S7.JavaTypeEnhancementState) o0).d();
                    o0 = ((api.S7.Jsr305Settings) o0).c();
                    o1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).i(arg1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.S7.ReportLevel.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.S7.AnnotationQualifiersFqNames$c.d();
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).h(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 21; continue; }
                case 3:
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).b(arg1, i1);
                    if (arg1 == null) { block = 21; continue; }
                case 4:
                    arg1 = api.f7.q.m0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    block = 21; continue;
                case 6:
                    o1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).a;
                    o1 = ((api.S7.JavaTypeEnhancementState) o1).d();
                    o1 = ((api.S7.Jsr305Settings) o1).b();
                    if (o1 != null) { block = 20; continue; }
                case 7:
                    i1 = ((api.java.lang.String) arg1).$hashCode();
                    i2 = -2137067054;
                    if (i1 == i2) { block = 17; continue; }
                case 8:
                    i2 = -1838656823;
                    if (i1 == i2) { block = 14; continue; }
                case 9:
                    i2 = 0x288a86;
                    if (i1 == i2) { block = 11; continue; }
                case 10:
                    block = 21; continue;
                case 11:
                    o1 = "WARN";
                    iA1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (iA1 != 0) { block = 13; continue; }
                case 12:
                    block = 21; continue;
                case 13:
                    o0 = api.S7.ReportLevel.WARN;
                    block = 21; continue;
                case 14:
                    o1 = "STRICT";
                    iA1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    block = 21; continue;
                case 16:
                    o0 = api.S7.ReportLevel.STRICT;
                    block = 21; continue;
                case 17:
                    o1 = "IGNORE";
                    iA1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (iA1 != 0) { block = 19; continue; }
                case 18:
                    block = 21; continue;
                case 19:
                    o0 = api.S7.ReportLevel.IGNORE;
                    block = 21; continue;
                case 20:
                    o0 = o1;
                case 21:
                    return o0;
            }
        }
    }

    /** r(Ljava/lang/Object;)LS7/r; */
    public static Object r(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).a;
                    i0 = ((api.S7.JavaTypeEnhancementState) o0).b();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = api.S7.AnnotationQualifiersFqNames$c.a();
                    o2 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).i(arg1);
                    o0 = ((api.java.util.Map) o0).get(o2);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.S7.AnnotationQualifiersFqNames$r.class);
                    if (o2 == null) { block = 9; continue; }
                case 3:
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).o(arg1);
                    o0 = api.S7.ReportLevel.IGNORE;
                    if (arg1 == o0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = o1;
                case 6:
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    o0 = ((api.S7.AnnotationQualifiersFqNames$r) o2).d();
                    iA1 = ((api.S7.ReportLevel) arg1).isWarning();
                    i3 = 1;
                    o3 = api.a8.NullabilityQualifierWithMigrationStatus.b(o0, o1, iA1, i3, o1);
                    i6 = 6;
                    i7 = 0;
                    o7 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = api.S7.AnnotationQualifiersFqNames$r.b(o2, o3, o4, i5, i6, o7);
                case 9:
                    return o1;
            }
        }
    }

    /** s(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "annotation";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).a;
                    o0 = ((api.S7.JavaTypeEnhancementState) o0).d();
                    i0 = ((api.S7.Jsr305Settings) o0).d();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = api.S7.AnnotationQualifiersFqNames$c.b();
                    o2 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).i(arg1);
                    i0 = api.f7.q.b0(o0, o2);
                    if (i0 != 0) { block = 19; continue; }
                case 3:
                    o0 = api.S7.AnnotationQualifiersFqNames$c.f();
                    i0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).l(arg1, o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 19; continue;
                case 5:
                    o0 = api.S7.AnnotationQualifiersFqNames$c.g();
                    i0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).l(arg1, o0);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).b;
                    o2 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).j(arg1);
                    o3 = ((api.java.util.Map) o0).get(o2);
                    if (o3 != null) { block = 18; continue; }
                case 8:
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).k(arg1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 9:
                    i3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 10:
                    o3 = ((api.java.util.Iterator) arg1).next();
                    o3 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).s(o3);
                    if (o3 == null) { block = 9; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o3 = o1;
                case 13:
                    if (o3 != null) { block = 15; continue; }
                case 14:
                    return o1;
                case 15:
                    arg1 = ((api.java.util.concurrent.ConcurrentMap) o0).putIfAbsent(o2, o3);
                    if (arg1 != null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o3 = arg1;
                case 18:
                    return o3;
                case 19:
                    return arg1;
            }
        }
    }

    /** t(Ljava/lang/Object;)Le7/n; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).a;
                    o0 = ((api.S7.JavaTypeEnhancementState) o0).d();
                    i0 = ((api.S7.Jsr305Settings) o0).d();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = api.S7.AnnotationQualifiersFqNames$c.e();
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).h(arg1, o0);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).k(arg1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o3 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).s(o2);
                    if (o3 == null) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = o1;
                case 9:
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    return o1;
                case 11:
                    iA1 = 1;
                    arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).b(o0, iA1);
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 12:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 15; continue; }
                case 13:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o3 = api.S7.AbstractAnnotationTypeQualifierResolver.d;
                    o1 = ((api.java.util.Map) o3).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.S7.AnnotationQualifierApplicabilityType.class);
                    if (o1 == null) { block = 12; continue; }
                case 14:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 12; continue;
                case 15:
                    arg1 = api.e7.Tuples$n.$allocate();
                    o0 = ((api.S7.AbstractAnnotationTypeQualifierResolver) self).a(o0);
                    ((api.e7.Tuples$n) arg1).$init(o2, o0);
                    return arg1;
            }
        }
    }
}
