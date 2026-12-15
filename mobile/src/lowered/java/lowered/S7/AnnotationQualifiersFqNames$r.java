package lowered.S7;

/** AnnotationQualifiersFqNames.kt (S7.r) */
public final class AnnotationQualifiersFqNames$r {
    /** La8/i; */
    public Object a;
    /** Ljava/util/Collection; */
    public Object b;
    public boolean c;

    /** <init>(La8/i;Ljava/util/Collection;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "nullabilityQualifier";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "qualifierApplicabilityTypes";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.S7.AnnotationQualifiersFqNames$r) self).a = arg1;
        ((api.S7.AnnotationQualifiersFqNames$r) self).b = arg2;
        ((api.S7.AnnotationQualifiersFqNames$r) self).c = arg3;
        return;
    }

    /** <init>(La8/i;Ljava/util/Collection;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null, oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 1:
                    oA3 = ((api.a8.NullabilityQualifierWithMigrationStatus) arg1).c();
                    oA4 = api.a8.h.NOT_NULL;
                    if (oA3 != oA4) { block = 3; continue; }
                case 2:
                    arg3 = 1;
                    block = 4; continue;
                case 3:
                    arg3 = 0;
                    oA3 = null;
                case 4:
                    ((api.S7.AnnotationQualifiersFqNames$r) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** b(LS7/r;La8/i;Ljava/util/Collection;ZILjava/lang/Object;)LS7/r; */
    public static Object b(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 1;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.S7.AnnotationQualifiersFqNames$r) arg1).a;
                case 2:
                    iA5 = arg5 & 2;
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.S7.AnnotationQualifiersFqNames$r) arg1).b;
                case 4:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.S7.AnnotationQualifiersFqNames$r) arg1).c;
                case 6:
                    arg1 = ((api.S7.AnnotationQualifiersFqNames$r) arg1).a(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** a(La8/i;Ljava/util/Collection;Z)LS7/r; */
    public static Object a(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "nullabilityQualifier";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "qualifierApplicabilityTypes";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.S7.AnnotationQualifiersFqNames$r.$allocate();
        ((api.S7.AnnotationQualifiersFqNames$r) o0).$init(arg1, arg2, arg3);
        return o0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S7.AnnotationQualifiersFqNames$r) self).c;
        return i0;
    }

    /** d()La8/i; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S7.AnnotationQualifiersFqNames$r) self).a;
        return o0;
    }

    /** e()Ljava/util/Collection; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S7.AnnotationQualifiersFqNames$r) self).b;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.S7.AnnotationQualifiersFqNames$r ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.S7.AnnotationQualifiersFqNames$r.class);
                    o1 = ((api.S7.AnnotationQualifiersFqNames$r) self).a;
                    o3 = ((api.S7.AnnotationQualifiersFqNames$r) arg1).a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.S7.AnnotationQualifiersFqNames$r) self).b;
                    o3 = ((api.S7.AnnotationQualifiersFqNames$r) arg1).b;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.S7.AnnotationQualifiersFqNames$r) self).c;
                    iA1 = ((api.S7.AnnotationQualifiersFqNames$r) arg1).c;
                    if (i1 == iA1) { block = 10; continue; }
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
        o0 = ((api.S7.AnnotationQualifiersFqNames$r) self).a;
        i0 = ((api.a8.NullabilityQualifierWithMigrationStatus) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.S7.AnnotationQualifiersFqNames$r) self).b;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.S7.AnnotationQualifiersFqNames$r) self).c;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "JavaDefaultQualifiers(nullabilityQualifier=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.S7.AnnotationQualifiersFqNames$r) self).a;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", qualifierApplicabilityTypes=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.S7.AnnotationQualifiersFqNames$r) self).b;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", definitelyNotNull=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.S7.AnnotationQualifiersFqNames$r) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
