package lowered.a7;

/** JavaNullabilityAnnotationSettings.kt (a7.v) */
public final class JavaNullabilityAnnotationSettings$v {
    /** Lq7/c; */
    public static Object a;
    /** Lq7/c; */
    public static Object b;
    /** Lq7/c; */
    public static Object c;
    /** Lq7/c; */
    public static Object d;
    public static String e;
    /** [Lq7/c; */
    public static Object[] f;
    /** La7/D; */
    public static Object g;
    /** La7/w; */
    public static Object h;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0, i25 = 0;
        o0 = api.q7.FqName.$allocate();
        o1 = "org.jspecify.nullness";
        ((api.q7.FqName) o0).$init(o1);
        api.a7.JavaNullabilityAnnotationSettings$v.a = o0;
        o1 = api.q7.FqName.$allocate();
        o2 = "org.jspecify.annotations";
        ((api.q7.FqName) o1).$init(o2);
        api.a7.JavaNullabilityAnnotationSettings$v.b = o1;
        o2 = api.q7.FqName.$allocate();
        o3 = "io.reactivex.rxjava3.annotations";
        ((api.q7.FqName) o2).$init(o3);
        api.a7.JavaNullabilityAnnotationSettings$v.c = o2;
        o3 = api.q7.FqName.$allocate();
        o4 = "org.checkerframework.checker.nullness.compatqual";
        ((api.q7.FqName) o3).$init(o4);
        api.a7.JavaNullabilityAnnotationSettings$v.d = o3;
        o4 = ((api.q7.FqName) o2).b();
        o5 = "asString(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
        api.a7.JavaNullabilityAnnotationSettings$v.e = o4;
        o5 = api.q7.FqName.$allocate();
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        ((api.java.lang.StringBuilder) o6).append(o4);
        o7 = ".Nullable";
        ((api.java.lang.StringBuilder) o6).append(o7);
        o6 = ((api.java.lang.StringBuilder) o6).$toString();
        ((api.q7.FqName) o5).$init(o6);
        o6 = api.q7.FqName.$allocate();
        o7 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o7).$init();
        ((api.java.lang.StringBuilder) o7).append(o4);
        o4 = ".NonNull";
        ((api.java.lang.StringBuilder) o7).append(o4);
        o4 = ((api.java.lang.StringBuilder) o7).$toString();
        ((api.q7.FqName) o6).$init(o4);
        o4 = new api.q7.FqName[] {(api.q7.FqName) o5, (api.q7.FqName) o6};
        api.a7.JavaNullabilityAnnotationSettings$v.f = o4;
        o4 = api.a7.JavaNullabilityAnnotationSettings$E.$allocate();
        o5 = api.q7.FqName.$allocate();
        o6 = "org.jetbrains.annotations";
        ((api.q7.FqName) o5).$init(o6);
        o6 = api.a7.JavaNullabilityAnnotationsStatus.d;
        o7 = ((api.a7.JavaNullabilityAnnotationsStatus$a) o6).a();
        o8 = api.m6.Tuples$t.a(o5, o7);
        o5 = api.q7.FqName.$allocate();
        o7 = "androidx.annotation";
        ((api.q7.FqName) o5).$init(o7);
        o7 = ((api.a7.JavaNullabilityAnnotationsStatus$a) o6).a();
        o9 = api.m6.Tuples$t.a(o5, o7);
        o5 = api.q7.FqName.$allocate();
        o7 = "android.support.annotation";
        ((api.q7.FqName) o5).$init(o7);
        o7 = ((api.a7.JavaNullabilityAnnotationsStatus$a) o6).a();
        o10 = api.m6.Tuples$t.a(o5, o7);
        o5 = api.q7.FqName.$allocate();
        o7 = "android.annotation";
        ((api.q7.FqName) o5).$init(o7);
        o7 = ((api.a7.JavaNullabilityAnnotationsStatus$a) o6).a();
        o11 = api.m6.Tuples$t.a(o5, o7);
        o5 = api.q7.FqName.$allocate();
        o7 = "com.android.annotations";
        ((api.q7.FqName) o5).$init(o7);
        o7 = ((api.a7.JavaNullabilityAnnotationsStatus$a) o6).a();
        o12 = api.m6.Tuples$t.a(o5, o7);
        o5 = api.q7.FqName.$allocate();
        o7 = "org.eclipse.jdt.annotation";
        ((api.q7.FqName) o5).$init(o7);
        o7 = ((api.a7.JavaNullabilityAnnotationsStatus$a) o6).a();
        o13 = api.m6.Tuples$t.a(o5, o7);
        o5 = api.q7.FqName.$allocate();
        o7 = "org.checkerframework.checker.nullness.qual";
        ((api.q7.FqName) o5).$init(o7);
        o7 = ((api.a7.JavaNullabilityAnnotationsStatus$a) o6).a();
        o14 = api.m6.Tuples$t.a(o5, o7);
        o5 = ((api.a7.JavaNullabilityAnnotationsStatus$a) o6).a();
        o15 = api.m6.Tuples$t.a(o3, o5);
        o3 = api.q7.FqName.$allocate();
        o5 = "javax.annotation";
        ((api.q7.FqName) o3).$init(o5);
        o5 = ((api.a7.JavaNullabilityAnnotationsStatus$a) o6).a();
        o16 = api.m6.Tuples$t.a(o3, o5);
        o3 = api.q7.FqName.$allocate();
        o5 = "edu.umd.cs.findbugs.annotations";
        ((api.q7.FqName) o3).$init(o5);
        o5 = ((api.a7.JavaNullabilityAnnotationsStatus$a) o6).a();
        o17 = api.m6.Tuples$t.a(o3, o5);
        o3 = api.q7.FqName.$allocate();
        o5 = "io.reactivex.annotations";
        ((api.q7.FqName) o3).$init(o5);
        o5 = ((api.a7.JavaNullabilityAnnotationsStatus$a) o6).a();
        o18 = api.m6.Tuples$t.a(o3, o5);
        o3 = api.q7.FqName.$allocate();
        o5 = "androidx.annotation.RecentlyNullable";
        ((api.q7.FqName) o3).$init(o5);
        o5 = api.a7.JavaNullabilityAnnotationsStatus.$allocate();
        o7 = api.a7.ReportLevel.WARN;
        i23 = 4;
        i24 = 0;
        o24 = null;
        i21 = 0;
        o21 = null;
        i22 = 0;
        o22 = null;
        o19 = o5;
        o20 = o7;
        ((api.a7.JavaNullabilityAnnotationsStatus) o19).$init(o20, o21, o22, i23, o24);
        o19 = api.m6.Tuples$t.a(o3, o5);
        o3 = api.q7.FqName.$allocate();
        o5 = "androidx.annotation.RecentlyNonNull";
        ((api.q7.FqName) o3).$init(o5);
        o5 = api.a7.JavaNullabilityAnnotationsStatus.$allocate();
        i24 = 4;
        i25 = 0;
        o25 = null;
        i23 = 0;
        o23 = null;
        o20 = o5;
        o21 = o7;
        ((api.a7.JavaNullabilityAnnotationsStatus) o20).$init(o21, o22, o23, i24, o25);
        o20 = api.m6.Tuples$t.a(o3, o5);
        o3 = api.q7.FqName.$allocate();
        o5 = "lombok";
        ((api.q7.FqName) o3).$init(o5);
        o5 = ((api.a7.JavaNullabilityAnnotationsStatus$a) o6).a();
        o21 = api.m6.Tuples$t.a(o3, o5);
        o3 = api.a7.JavaNullabilityAnnotationsStatus.$allocate();
        o5 = api.m6.KotlinVersion$e.$allocate();
        i6 = 2;
        o25 = o4;
        i4 = 0;
        o4 = null;
        ((api.m6.KotlinVersion$e) o5).$init(i6, i4);
        o4 = api.a7.ReportLevel.STRICT;
        ((api.a7.JavaNullabilityAnnotationsStatus) o3).$init(o7, o5, o4);
        o22 = api.m6.Tuples$t.a(o0, o3);
        o0 = api.a7.JavaNullabilityAnnotationsStatus.$allocate();
        o3 = api.m6.KotlinVersion$e.$allocate();
        i5 = 0;
        o5 = null;
        ((api.m6.KotlinVersion$e) o3).$init(i6, i5);
        ((api.a7.JavaNullabilityAnnotationsStatus) o0).$init(o7, o3, o4);
        o23 = api.m6.Tuples$t.a(o1, o0);
        o0 = api.a7.JavaNullabilityAnnotationsStatus.$allocate();
        o1 = api.m6.KotlinVersion$e.$allocate();
        i3 = 1;
        i5 = 8;
        ((api.m6.KotlinVersion$e) o1).$init(i3, i5);
        ((api.a7.JavaNullabilityAnnotationsStatus) o0).$init(o7, o1, o4);
        o24 = api.m6.Tuples$t.a(o2, o0);
        o0 = new api.m6.Tuples$n[] {(api.m6.Tuples$n) o8, (api.m6.Tuples$n) o9, (api.m6.Tuples$n) o10, (api.m6.Tuples$n) o11, (api.m6.Tuples$n) o12, (api.m6.Tuples$n) o13, (api.m6.Tuples$n) o14, (api.m6.Tuples$n) o15, (api.m6.Tuples$n) o16, (api.m6.Tuples$n) o17, (api.m6.Tuples$n) o18, (api.m6.Tuples$n) o19, (api.m6.Tuples$n) o20, (api.m6.Tuples$n) o21, (api.m6.Tuples$n) o22, (api.m6.Tuples$n) o23, (api.m6.Tuples$n) o24};
        o0 = api.n6.L.k(o0);
        o1 = o25;
        ((api.a7.JavaNullabilityAnnotationSettings$E) o1).$init(o0);
        api.a7.JavaNullabilityAnnotationSettings$v.g = o1;
        o0 = api.a7.JavaNullabilityAnnotationsStatus.$allocate();
        i23 = 4;
        i24 = 0;
        o24 = null;
        i21 = 0;
        o21 = null;
        i22 = 0;
        o22 = null;
        o19 = o0;
        o20 = o7;
        ((api.a7.JavaNullabilityAnnotationsStatus) o19).$init(o20, o21, o22, i23, o24);
        api.a7.JavaNullabilityAnnotationSettings$v.h = o0;
        return;
    }

    /** a(Lm6/e;)La7/z; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configuredKotlinVersion";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.a7.JavaNullabilityAnnotationSettings$v.h;
                    o1 = ((api.a7.JavaNullabilityAnnotationsStatus) o0).d();
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.a7.JavaNullabilityAnnotationsStatus) o0).d();
                    iA0 = ((api.m6.KotlinVersion$e) o1).d(arg1);
                    if (iA0 > 0) { block = 4; continue; }
                case 2:
                    arg1 = ((api.a7.JavaNullabilityAnnotationsStatus) o0).b();
                case 3:
                    o1 = arg1;
                    block = 5; continue;
                case 4:
                    arg1 = ((api.a7.JavaNullabilityAnnotationsStatus) o0).c();
                    block = 3; continue;
                case 5:
                    o2 = api.a7.JavaNullabilityAnnotationSettings$v.c(o1);
                    arg1 = api.a7.Jsr305Settings.$allocate();
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = arg1;
                    ((api.a7.Jsr305Settings) o0).$init(o1, o2, o3, i4, o5);
                    return arg1;
            }
        }
    }

    /** b(Lm6/e;ILjava/lang/Object;)La7/z; */
    public static Object b(Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.m6.KotlinVersion$e.m;
                case 2:
                    arg1 = api.a7.JavaNullabilityAnnotationSettings$v.a(arg1);
                    return arg1;
            }
        }
    }

    /** c(La7/G;)La7/G; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "globalReportLevel";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.a7.ReportLevel.WARN;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                case 2:
                    return arg1;
            }
        }
    }

    /** d(Lq7/c;)La7/G; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "annotationFqName";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.a7.JavaNullabilityAnnotationSettings$D.a;
        o0 = ((api.a7.JavaNullabilityAnnotationSettings$a$D$a) o0).a();
        i1 = 0;
        o1 = null;
        i2 = 4;
        arg1 = api.a7.JavaNullabilityAnnotationSettings$v.h(arg1, o0, o1, i2, o1);
        return arg1;
    }

    /** e()Lq7/c; */
    public static Object e() throws Throwable {
        Object o0 = null;
        o0 = api.a7.JavaNullabilityAnnotationSettings$v.b;
        return o0;
    }

    /** f()[Lq7/c; */
    public static Object f() throws Throwable {
        Object o0 = null;
        o0 = api.a7.JavaNullabilityAnnotationSettings$v.f;
        return o0;
    }

    /** g(Lq7/c;La7/D;Lm6/e;)La7/G; */
    public static Object g(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "annotation";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "configuredReportLevels";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "configuredKotlinVersion";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    arg2 = ((api.a7.JavaNullabilityAnnotationSettings$D) arg2).a(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.a7.ReportLevel.class);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    arg2 = api.a7.JavaNullabilityAnnotationSettings$v.g;
                    arg1 = ((api.a7.JavaNullabilityAnnotationSettings$D) arg2).a(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.a7.JavaNullabilityAnnotationsStatus.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = api.a7.ReportLevel.IGNORE;
                    return arg1;
                case 4:
                    arg2 = ((api.a7.JavaNullabilityAnnotationsStatus) arg1).d();
                    if (arg2 == null) { block = 7; continue; }
                case 5:
                    arg2 = ((api.a7.JavaNullabilityAnnotationsStatus) arg1).d();
                    iA1 = ((api.m6.KotlinVersion$e) arg2).d(arg3);
                    if (iA1 > 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.a7.JavaNullabilityAnnotationsStatus) arg1).b();
                    block = 8; continue;
                case 7:
                    arg1 = ((api.a7.JavaNullabilityAnnotationsStatus) arg1).c();
                case 8:
                    return arg1;
            }
        }
    }

    /** h(Lq7/c;La7/D;Lm6/e;ILjava/lang/Object;)La7/G; */
    public static Object h(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.m6.KotlinVersion$e.$allocate();
                    arg4 = 7;
                    iA4 = 20;
                    i0 = 1;
                    ((api.m6.KotlinVersion$e) arg3).$init(i0, arg4, iA4);
                case 2:
                    arg1 = api.a7.JavaNullabilityAnnotationSettings$v.g(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }
}
