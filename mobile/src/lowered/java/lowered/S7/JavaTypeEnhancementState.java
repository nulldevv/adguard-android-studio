package lowered.S7;

/** JavaTypeEnhancementState.kt (S7.x) */
public final class JavaTypeEnhancementState {
    /** LS7/x$b; */
    public static Object d;
    /** LS7/x; */
    public static Object e;
    /** LS7/z; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;
    public boolean c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.S7.JavaTypeEnhancementState$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.S7.JavaTypeEnhancementState$b) o0).$init(o1);
        api.S7.JavaTypeEnhancementState.d = o0;
        o0 = api.S7.JavaTypeEnhancementState.$allocate();
        i2 = 1;
        o1 = api.S7.JavaNullabilityAnnotationSettings$v.b(o1, i2, o1);
        o2 = api.S7.JavaTypeEnhancementState$a.e;
        ((api.S7.JavaTypeEnhancementState) o0).$init(o1, o2);
        api.S7.JavaTypeEnhancementState.e = o0;
        return;
    }

    /** <init>(LS7/z;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "jsr305";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "getReportLevelForAnnotation";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.S7.JavaTypeEnhancementState) self).a = arg1;
                    ((api.S7.JavaTypeEnhancementState) self).b = arg2;
                    iA1 = ((api.S7.Jsr305Settings) arg1).d();
                    if (iA1 != 0) { block = 4; continue; }
                case 1:
                    arg1 = api.S7.JavaNullabilityAnnotationSettings$v.e();
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    arg2 = api.S7.ReportLevel.IGNORE;
                    if (arg1 != arg2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    ((api.S7.JavaTypeEnhancementState) self).c = iA1;
                    return;
            }
        }
    }

    /** a()LS7/x; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.S7.JavaTypeEnhancementState.e;
        return o0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S7.JavaTypeEnhancementState) self).c;
        return i0;
    }

    /** c()Lkotlin/jvm/functions/Function1; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S7.JavaTypeEnhancementState) self).b;
        return o0;
    }

    /** d()LS7/z; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S7.JavaTypeEnhancementState) self).a;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "JavaTypeEnhancementState(jsr305=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.S7.JavaTypeEnhancementState) self).a;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", getReportLevelForAnnotation=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.S7.JavaTypeEnhancementState) self).b;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
