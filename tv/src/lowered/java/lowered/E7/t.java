package lowered.E7;

/** E7.t */
public final class t {
    /** Ljava/lang/Object; */
    public Object a;
    /** Ljava/lang/Object; */
    public Object b;
    /** Ljava/lang/Object; */
    public Object c;
    /** Ljava/lang/Object; */
    public Object d;
    public String e;
    /** Lq7/b; */
    public Object f;

    /** <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Lq7/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "filePath";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "classId";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E7.t) self).a = arg1;
        ((api.E7.t) self).b = arg2;
        ((api.E7.t) self).c = arg3;
        ((api.E7.t) self).d = arg4;
        ((api.E7.t) self).e = arg5;
        ((api.E7.t) self).f = arg6;
        return;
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
                    i1 = (arg1 instanceof api.E7.t ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.E7.t.class);
                    o1 = ((api.E7.t) self).a;
                    o3 = ((api.E7.t) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.E7.t) self).b;
                    o3 = ((api.E7.t) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.E7.t) self).c;
                    o3 = ((api.E7.t) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.E7.t) self).d;
                    o3 = ((api.E7.t) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.E7.t) self).e;
                    o3 = ((api.E7.t) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.E7.t) self).f;
                    arg1 = ((api.E7.t) arg1).f;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E7.t) self).a;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.E7.t) self).b;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.E7.t) self).c;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.E7.t) self).d;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E7.t) self).e;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.E7.t) self).f;
                    i1 = ((api.q7.b) o1).$hashCode();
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
        o1 = "IncompatibleVersionErrorData(actualVersion=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.E7.t) self).a;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", compilerVersion=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.E7.t) self).b;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", languageVersion=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.E7.t) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", expectedVersion=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.E7.t) self).d;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", filePath=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.E7.t) self).e;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", classId=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.E7.t) self).f;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
