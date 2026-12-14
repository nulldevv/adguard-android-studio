package lowered.P8;

/** P8.v */
public final class v {
    /** Ljava/lang/Object; */
    public Object a;
    /** LP8/j; */
    public Object b;
    /** Lkotlin/jvm/functions/Function1; */
    public Object c;
    /** Ljava/lang/Object; */
    public Object d;
    /** Ljava/lang/Throwable; */
    public Object e;

    /** <init>(Ljava/lang/Object;LP8/j;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Ljava/lang/Throwable;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.P8.v) self).a = arg1;
        ((api.P8.v) self).b = arg2;
        ((api.P8.v) self).c = arg3;
        ((api.P8.v) self).d = arg4;
        ((api.P8.v) self).e = arg5;
        return;
    }

    /** <init>(Ljava/lang/Object;LP8/j;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Ljava/lang/Throwable;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, iA2 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg6 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    o3 = o0;
                    block = 3; continue;
                case 2:
                    o3 = arg2;
                case 3:
                    iA2 = arg6 & 4;
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    o4 = o0;
                    block = 6; continue;
                case 5:
                    o4 = arg3;
                case 6:
                    iA2 = arg6 & 8;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    o5 = o0;
                    block = 9; continue;
                case 8:
                    o5 = arg4;
                case 9:
                    iA2 = arg6 & 16;
                    if (iA2 == 0) { block = 11; continue; }
                case 10:
                    o6 = o0;
                    block = 12; continue;
                case 11:
                    o6 = arg5;
                case 12:
                    o1 = self;
                    o2 = arg1;
                    ((api.P8.v) o1).$init(o2, o3, o4, o5, o6);
                    return;
            }
        }
    }

    /** b(LP8/v;Ljava/lang/Object;LP8/j;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Ljava/lang/Throwable;ILjava/lang/Object;)LP8/v; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA6 = null;
        int iA2 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg7 & 1;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.P8.v) arg1).a;
                case 2:
                    iA7 = arg7 & 2;
                    if (iA7 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.P8.v) arg1).b;
                case 4:
                    arg8 = arg3;
                    iA2 = arg7 & 4;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.P8.v) arg1).c;
                case 6:
                    o0 = arg4;
                    iA2 = arg7 & 8;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.P8.v) arg1).d;
                case 8:
                    o1 = arg5;
                    iA2 = arg7 & 16;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg6 = ((api.P8.v) arg1).e;
                case 10:
                    o2 = arg6;
                    arg3 = arg1;
                    arg4 = arg2;
                    arg5 = arg8;
                    arg6 = o0;
                    oA6 = o1;
                    arg8 = o2;
                    arg1 = ((api.P8.v) arg3).a(arg4, arg5, arg6, oA6, arg8);
                    return arg1;
            }
        }
    }

    /** a(Ljava/lang/Object;LP8/j;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Ljava/lang/Throwable;)LP8/v; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.P8.v.$allocate();
        o0 = o6;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        ((api.P8.v) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.v) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** d(LP8/m;Ljava/lang/Throwable;)V */
    public static void d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.v) self).b;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.P8.m) arg1).m(o0, arg2);
                case 2:
                    o0 = ((api.P8.v) self).c;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.P8.m) arg1).n(o0, arg2);
                case 4:
                    return;
            }
        }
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
                    i1 = (arg1 instanceof api.P8.v ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.P8.v.class);
                    o1 = ((api.P8.v) self).a;
                    o3 = ((api.P8.v) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.P8.v) self).b;
                    o3 = ((api.P8.v) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.P8.v) self).c;
                    o3 = ((api.P8.v) arg1).c;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.P8.v) self).d;
                    o3 = ((api.P8.v) arg1).d;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.P8.v) self).e;
                    arg1 = ((api.P8.v) arg1).e;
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
                    o0 = ((api.P8.v) self).a;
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
                    o2 = ((api.P8.v) self).b;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P8.v) self).c;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P8.v) self).d;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.P8.v) self).e;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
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
        o1 = "CompletedContinuation(result=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.P8.v) self).a;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", cancelHandler=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.P8.v) self).b;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", onCancellation=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.P8.v) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", idempotentResume=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.P8.v) self).d;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", cancelCause=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.P8.v) self).e;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
