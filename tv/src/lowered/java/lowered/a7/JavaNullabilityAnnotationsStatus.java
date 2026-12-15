package lowered.a7;

/** JavaNullabilityAnnotationsStatus.kt (a7.w) */
public final class JavaNullabilityAnnotationsStatus {
    /** La7/w$a; */
    public static Object d;
    /** La7/w; */
    public static Object e;
    /** La7/G; */
    public Object a;
    /** Lm6/e; */
    public Object b;
    /** La7/G; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.a7.JavaNullabilityAnnotationsStatus$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.a7.JavaNullabilityAnnotationsStatus$a) o0).$init(o1);
        api.a7.JavaNullabilityAnnotationsStatus.d = o0;
        o0 = api.a7.JavaNullabilityAnnotationsStatus.$allocate();
        o3 = api.a7.ReportLevel.STRICT;
        i6 = 6;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o2 = o0;
        ((api.a7.JavaNullabilityAnnotationsStatus) o2).$init(o3, o4, o5, i6, o7);
        api.a7.JavaNullabilityAnnotationsStatus.e = o0;
        return;
    }

    /** <init>(La7/G;Lm6/e;La7/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "reportLevelBefore";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "reportLevelAfter";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.a7.JavaNullabilityAnnotationsStatus) self).a = arg1;
        ((api.a7.JavaNullabilityAnnotationsStatus) self).b = arg2;
        ((api.a7.JavaNullabilityAnnotationsStatus) self).c = arg3;
        return;
    }

    /** <init>(La7/G;Lm6/e;La7/G;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.m6.KotlinVersion$e.$allocate();
                    iA5 = 1;
                    i0 = 0;
                    o0 = null;
                    ((api.m6.KotlinVersion$e) arg2).$init(iA5, i0);
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = arg1;
                case 4:
                    ((api.a7.JavaNullabilityAnnotationsStatus) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a()La7/w; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.a7.JavaNullabilityAnnotationsStatus.e;
        return o0;
    }

    /** b()La7/G; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a7.JavaNullabilityAnnotationsStatus) self).c;
        return o0;
    }

    /** c()La7/G; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a7.JavaNullabilityAnnotationsStatus) self).a;
        return o0;
    }

    /** d()Lm6/e; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a7.JavaNullabilityAnnotationsStatus) self).b;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.a7.JavaNullabilityAnnotationsStatus ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.a7.JavaNullabilityAnnotationsStatus.class);
                    o1 = ((api.a7.JavaNullabilityAnnotationsStatus) self).a;
                    o3 = ((api.a7.JavaNullabilityAnnotationsStatus) arg1).a;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.a7.JavaNullabilityAnnotationsStatus) self).b;
                    o3 = ((api.a7.JavaNullabilityAnnotationsStatus) arg1).b;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.a7.JavaNullabilityAnnotationsStatus) self).c;
                    arg1 = ((api.a7.JavaNullabilityAnnotationsStatus) arg1).c;
                    if (o1 == arg1) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a7.JavaNullabilityAnnotationsStatus) self).a;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.a7.JavaNullabilityAnnotationsStatus) self).b;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.m6.KotlinVersion$e) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.a7.JavaNullabilityAnnotationsStatus) self).c;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "JavaNullabilityAnnotationsStatus(reportLevelBefore=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.a7.JavaNullabilityAnnotationsStatus) self).a;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", sinceVersion=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.a7.JavaNullabilityAnnotationsStatus) self).b;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", reportLevelAfter=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.a7.JavaNullabilityAnnotationsStatus) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
