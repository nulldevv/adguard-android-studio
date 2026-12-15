package lowered.a7;

/** Jsr305Settings.kt (a7.z) */
public final class Jsr305Settings {
    /** La7/G; */
    public Object a;
    /** La7/G; */
    public Object b;
    /** Ljava/util/Map; */
    public Object c;
    /** Lm6/g; */
    public Object d;
    public boolean e;

    /** <init>(La7/G;La7/G;Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "globalLevel";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "userDefinedLevelForSpecificAnnotation";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.a7.Jsr305Settings) self).a = arg1;
                    ((api.a7.Jsr305Settings) self).b = arg2;
                    ((api.a7.Jsr305Settings) self).c = arg3;
                    o0 = api.a7.Jsr305Settings$a.$allocate();
                    ((api.a7.Jsr305Settings$a) o0).$init(self);
                    o0 = api.m6.h.a(o0);
                    ((api.a7.Jsr305Settings) self).d = o0;
                    o0 = api.a7.ReportLevel.IGNORE;
                    if (arg1 != o0) { block = 4; continue; }
                case 1:
                    if (arg2 != o0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.java.util.Map) arg3).isEmpty();
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    ((api.a7.Jsr305Settings) self).e = iA1;
                    return;
            }
        }
    }

    /** <init>(La7/G;La7/G;Ljava/util/Map;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = api.n6.L.h();
                case 4:
                    ((api.a7.Jsr305Settings) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a()La7/G; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a7.Jsr305Settings) self).a;
        return o0;
    }

    /** b()La7/G; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a7.Jsr305Settings) self).b;
        return o0;
    }

    /** c()Ljava/util/Map; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.a7.Jsr305Settings) self).c;
        return o0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.a7.Jsr305Settings) self).e;
        return i0;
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
                    i1 = (arg1 instanceof api.a7.Jsr305Settings ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.a7.Jsr305Settings.class);
                    o1 = ((api.a7.Jsr305Settings) self).a;
                    o3 = ((api.a7.Jsr305Settings) arg1).a;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.a7.Jsr305Settings) self).b;
                    o3 = ((api.a7.Jsr305Settings) arg1).b;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.a7.Jsr305Settings) self).c;
                    arg1 = ((api.a7.Jsr305Settings) arg1).c;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, arg1);
                    if (iA1 != 0) { block = 10; continue; }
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
                    o0 = ((api.a7.Jsr305Settings) self).a;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.a7.Jsr305Settings) self).b;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.a7.Jsr305Settings) self).c;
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
        o1 = "Jsr305Settings(globalLevel=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.a7.Jsr305Settings) self).a;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", migrationLevel=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.a7.Jsr305Settings) self).b;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", userDefinedLevelForSpecificAnnotation=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.a7.Jsr305Settings) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
