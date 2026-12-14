package lowered.o2;

/** o2.v0 */
public final class v0 {
    public String a;
    /** Lo2/F0; */
    public Object b;
    /** Lo2/B0; */
    public Object c;
    /** Lo2/A0; */
    public Object d;
    /** Lo2/v0$a; */
    public Object e;

    /** <init>(Ljava/lang/String;Lo2/F0;Lo2/B0;Lo2/A0;Lo2/v0$a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        o0 = "id";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "title";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.v0) self).a = arg1;
        ((api.o2.v0) self).b = arg2;
        ((api.o2.v0) self).c = arg3;
        ((api.o2.v0) self).d = arg4;
        ((api.o2.v0) self).e = arg5;
        return;
    }

    /** <init>(Ljava/lang/String;Lo2/F0;Lo2/B0;Lo2/A0;Lo2/v0$a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA3 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg6 & 4;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    o4 = o0;
                    block = 3; continue;
                case 2:
                    o4 = arg3;
                case 3:
                    iA3 = arg6 & 8;
                    if (iA3 == 0) { block = 5; continue; }
                case 4:
                    o5 = o0;
                    block = 6; continue;
                case 5:
                    o5 = arg4;
                case 6:
                    iA3 = arg6 & 16;
                    if (iA3 == 0) { block = 8; continue; }
                case 7:
                    o6 = o0;
                    block = 9; continue;
                case 8:
                    o6 = arg5;
                case 9:
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    ((api.o2.v0) o1).$init(o2, o3, o4, o5, o6);
                    return;
            }
        }
    }

    /** a()Lo2/A0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.v0) self).d;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.v0) self).a;
        return o0;
    }

    /** c()Lo2/B0; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.v0) self).c;
        return o0;
    }

    /** d()Lo2/v0$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.v0) self).e;
        return o0;
    }

    /** e()Lo2/F0; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.v0) self).b;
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
                    i1 = (arg1 instanceof api.o2.v0 ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.v0.class);
                    o1 = ((api.o2.v0) self).a;
                    o3 = ((api.o2.v0) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.o2.v0) self).b;
                    o3 = ((api.o2.v0) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.o2.v0) self).c;
                    o3 = ((api.o2.v0) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.o2.v0) self).d;
                    o3 = ((api.o2.v0) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.o2.v0) self).e;
                    arg1 = ((api.o2.v0) arg1).e;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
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
                    o0 = ((api.o2.v0) self).a;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.o2.v0) self).b;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.v0) self).c;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.o2.B0) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.v0) self).d;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.v0) self).e;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = ((api.o2.v0$a) o1).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.o2.v0) self).a;
        o1 = ((api.o2.v0) self).b;
        o2 = ((api.o2.v0) self).c;
        o3 = ((api.o2.v0) self).d;
        o4 = ((api.o2.v0) self).e;
        o5 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o5).$init();
        o6 = "SettingCategory(id=";
        ((api.java.lang.StringBuilder) o5).append(o6);
        ((api.java.lang.StringBuilder) o5).append(o0);
        o0 = ", title=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o1);
        o0 = ", route=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o2);
        o0 = ", entryKey=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o3);
        o0 = ", screen=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o4);
        o0 = ")";
        ((api.java.lang.StringBuilder) o5).append(o0);
        o0 = ((api.java.lang.StringBuilder) o5).$toString();
        return o0;
    }
}
