package lowered.Q3;

/** Q3.d$a */
public final class d$a {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i7 = 63;
        i8 = 0;
        o8 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        ((api.Q3.d$a) o0).$init(i1, i2, i3, i4, i5, i6, i7, o8);
        return;
    }

    /** <init>(ZZZZZZ)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.Q3.d$a) self).a = arg1;
        ((api.Q3.d$a) self).b = arg2;
        ((api.Q3.d$a) self).c = arg3;
        ((api.Q3.d$a) self).d = arg4;
        ((api.Q3.d$a) self).e = arg5;
        ((api.Q3.d$a) self).f = arg6;
        return;
    }

    /** <init>(ZZZZZZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object oA1 = null, oA6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg7 & 1;
                    i0 = 1;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    iA8 = i0;
                    block = 3; continue;
                case 2:
                    iA8 = arg1;
                case 3:
                    arg1 = arg7 & 2;
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    i1 = i0;
                    block = 6; continue;
                case 5:
                    i1 = arg2;
                case 6:
                    arg1 = arg7 & 4;
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    i2 = i0;
                    block = 9; continue;
                case 8:
                    i2 = arg3;
                case 9:
                    arg1 = arg7 & 8;
                    if (arg1 == 0) { block = 11; continue; }
                case 10:
                    i3 = i0;
                    block = 12; continue;
                case 11:
                    i3 = arg4;
                case 12:
                    arg1 = arg7 & 16;
                    if (arg1 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i0 = arg5;
                case 15:
                    arg1 = arg7 & 32;
                    if (arg1 == 0) { block = 17; continue; }
                case 16:
                    arg6 = 0;
                    oA6 = null;
                case 17:
                    arg7 = arg6;
                    oA1 = self;
                    arg2 = iA8;
                    arg3 = i1;
                    arg4 = i2;
                    arg5 = i3;
                    arg6 = i0;
                    ((api.Q3.d$a) oA1).$init(arg2, arg3, arg4, arg5, arg6, arg7);
                    return;
            }
        }
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Q3.d$a) self).b;
        return i0;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Q3.d$a) self).c;
        return i0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Q3.d$a) self).d;
        return i0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Q3.d$a) self).a;
        return i0;
    }

    /** e()Z */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Q3.d$a) self).e;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.Q3.d$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.Q3.d$a.class);
                    i1 = ((api.Q3.d$a) self).a;
                    i3 = ((api.Q3.d$a) arg1).a;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.Q3.d$a) self).b;
                    i3 = ((api.Q3.d$a) arg1).b;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.Q3.d$a) self).c;
                    i3 = ((api.Q3.d$a) arg1).c;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.Q3.d$a) self).d;
                    i3 = ((api.Q3.d$a) arg1).d;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.Q3.d$a) self).e;
                    i3 = ((api.Q3.d$a) arg1).e;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.Q3.d$a) self).f;
                    iA1 = ((api.Q3.d$a) arg1).f;
                    if (i1 == iA1) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.Q3.d$a) self).f;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.Q3.d$a) self).a;
        i0 = api.java.lang.Boolean.$hashCode(i0);
        i0 = i0 * 31;
        i1 = ((api.Q3.d$a) self).b;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.Q3.d$a) self).c;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.Q3.d$a) self).d;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.Q3.d$a) self).e;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.Q3.d$a) self).f;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i0 = ((api.Q3.d$a) self).a;
        i1 = ((api.Q3.d$a) self).b;
        i2 = ((api.Q3.d$a) self).c;
        i3 = ((api.Q3.d$a) self).d;
        i4 = ((api.Q3.d$a) self).e;
        i5 = ((api.Q3.d$a) self).f;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "EdgeToEdgeParams(applyTop=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append$3(i0);
        o0 = ", applyBottom=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$3(i1);
        o0 = ", applyLeft=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$3(i2);
        o0 = ", applyRight=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$3(i3);
        o0 = ", includeDisplayCutout=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$3(i4);
        o0 = ", includeIme=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$3(i5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}
