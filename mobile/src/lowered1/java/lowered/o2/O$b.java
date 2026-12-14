package lowered.o2;

/** o2.O$b */
public final class O$b {
    /** Lo2/O$c; */
    public Object a;
    public int b;
    /** Ljava/lang/Integer; */
    public Object c;
    /** Ljava/lang/Integer; */
    public Object d;
    /** Lkotlin/jvm/functions/Function1; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object f;
    /** Lkotlin/jvm/functions/Function1; */
    public Object g;

    /** <init>(Lo2/O$c;ILjava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        o0 = "inputType";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "valueToString";
        api.kotlin.jvm.internal.p.g(arg5, o0);
        o0 = "stringToValue";
        api.kotlin.jvm.internal.p.g(arg6, o0);
        o0 = "writeValidated";
        api.kotlin.jvm.internal.p.g(arg7, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.O$b) self).a = arg1;
        ((api.o2.O$b) self).b = arg2;
        ((api.o2.O$b) self).c = arg3;
        ((api.o2.O$b) self).d = arg4;
        ((api.o2.O$b) self).e = arg5;
        ((api.o2.O$b) self).f = arg6;
        ((api.o2.O$b) self).g = arg7;
        return;
    }

    /** <init>(Lo2/O$c;ILjava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg8 & 4;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o5 = o1;
                    block = 3; continue;
                case 2:
                    o5 = arg3;
                case 3:
                    i0 = arg8 & 8;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o6 = o1;
                    block = 6; continue;
                case 5:
                    o6 = arg4;
                case 6:
                    o2 = self;
                    o3 = arg1;
                    i4 = arg2;
                    o7 = arg5;
                    o8 = arg6;
                    o9 = arg7;
                    ((api.o2.O$b) o2).$init(o3, i4, o5, o6, o7, o8, o9);
                    return;
            }
        }
    }

    /** a()Ljava/lang/Integer; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.O$b) self).d;
        return o0;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o2.O$b) self).b;
        return i0;
    }

    /** c()Ljava/lang/Integer; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.O$b) self).c;
        return o0;
    }

    /** d()Lo2/O$c; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.O$b) self).a;
        return o0;
    }

    /** e()Lkotlin/jvm/functions/Function1; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.O$b) self).f;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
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
                    i1 = (arg1 instanceof api.o2.O$b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.O$b.class);
                    o1 = ((api.o2.O$b) self).a;
                    o3 = ((api.o2.O$b) arg1).a;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.o2.O$b) self).b;
                    i3 = ((api.o2.O$b) arg1).b;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.o2.O$b) self).c;
                    o3 = ((api.o2.O$b) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.o2.O$b) self).d;
                    o3 = ((api.o2.O$b) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.o2.O$b) self).e;
                    o3 = ((api.o2.O$b) arg1).e;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.o2.O$b) self).f;
                    o3 = ((api.o2.O$b) arg1).f;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.o2.O$b) self).g;
                    arg1 = ((api.o2.O$b) arg1).g;
                    iA1 = api.kotlin.jvm.internal.p.b(o1, arg1);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    return i0;
            }
        }
    }

    /** f()Lkotlin/jvm/functions/Function1; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.O$b) self).e;
        return o0;
    }

    /** g()Lkotlin/jvm/functions/Function1; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.O$b) self).g;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.O$b) self).a;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    i1 = ((api.o2.O$b) self).b;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.O$b) self).c;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.O$b) self).d;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o1 = ((api.o2.O$b) self).e;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.O$b) self).f;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.O$b) self).g;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0;
        o0 = ((api.o2.O$b) self).a;
        i1 = ((api.o2.O$b) self).b;
        o2 = ((api.o2.O$b) self).c;
        o3 = ((api.o2.O$b) self).d;
        o4 = ((api.o2.O$b) self).e;
        o5 = ((api.o2.O$b) self).f;
        o6 = ((api.o2.O$b) self).g;
        o7 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o7).$init();
        o8 = "EditDialogSpec(inputType=";
        ((api.java.lang.StringBuilder) o7).append(o8);
        ((api.java.lang.StringBuilder) o7).append$2(o0);
        o0 = ", inputLabel=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append(i1);
        o0 = ", inputPlaceholder=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o2);
        o0 = ", extendedMessage=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o3);
        o0 = ", valueToString=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o4);
        o0 = ", stringToValue=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o5);
        o0 = ", writeValidated=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o6);
        o0 = ")";
        ((api.java.lang.StringBuilder) o7).append(o0);
        o0 = ((api.java.lang.StringBuilder) o7).$toString();
        return o0;
    }
}
