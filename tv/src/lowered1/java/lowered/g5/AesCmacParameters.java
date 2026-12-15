package lowered.g5;

/** AesCmacParameters.java (g5.d) */
public final class AesCmacParameters {
    public int a;
    public int b;
    /** Lg5/d$c; */
    public Object c;

    /** <init>(IILg5/d$c;)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        ((api.g5.MacParameters) self).$init();
        ((api.g5.AesCmacParameters) self).a = arg1;
        ((api.g5.AesCmacParameters) self).b = arg2;
        ((api.g5.AesCmacParameters) self).c = arg3;
        return;
    }

    /** <init>(IILg5/d$c;Lg5/d$a;)V */
    public static void initialize$2(Object self, int arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        ((api.g5.AesCmacParameters) self).$init(arg1, arg2, arg3);
        return;
    }

    /** a()Lg5/d$b; */
    public static Object a() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.g5.AesCmacParameters$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g5.AesCmacParameters$b) o0).$init(o1);
        return o0;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.g5.AesCmacParameters) self).b;
        return i0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.g5.AesCmacParameters) self).a;
        return i0;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g5.AesCmacParameters) self).c;
                    o1 = api.g5.AesCmacParameters$c.e;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    i0 = ((api.g5.AesCmacParameters) self).b();
                    return i0;
                case 2:
                    o1 = api.g5.AesCmacParameters$c.b;
                    if (o0 != o1) { block = 5; continue; }
                case 3:
                    i0 = ((api.g5.AesCmacParameters) self).b();
                case 4:
                    i0 = i0 + 5;
                    return i0;
                case 5:
                    o1 = api.g5.AesCmacParameters$c.c;
                    if (o0 != o1) { block = 7; continue; }
                case 6:
                    i0 = ((api.g5.AesCmacParameters) self).b();
                    block = 4; continue;
                case 7:
                    o1 = api.g5.AesCmacParameters$c.d;
                    if (o0 != o1) { block = 9; continue; }
                case 8:
                    i0 = ((api.g5.AesCmacParameters) self).b();
                    block = 4; continue;
                case 9:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Unknown variant";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** e()Lg5/d$c; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g5.AesCmacParameters) self).c;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.g5.AesCmacParameters ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.g5.AesCmacParameters.class);
                    i0 = ((api.g5.AesCmacParameters) arg1).c();
                    i2 = ((api.g5.AesCmacParameters) self).c();
                    if (i0 != i2) { block = 6; continue; }
                case 3:
                    i0 = ((api.g5.AesCmacParameters) arg1).d();
                    i2 = ((api.g5.AesCmacParameters) self).d();
                    if (i0 != i2) { block = 6; continue; }
                case 4:
                    arg1 = ((api.g5.AesCmacParameters) arg1).e();
                    o0 = ((api.g5.AesCmacParameters) self).e();
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.g5.AesCmacParameters) self).c;
                    o1 = api.g5.AesCmacParameters$c.e;
                    if (o0 == o1) { block = 2; continue; }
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

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.g5.AesCmacParameters) self).a;
        o0 = api.java.lang.Integer.valueOf(i0);
        i1 = ((api.g5.AesCmacParameters) self).b;
        o1 = api.java.lang.Integer.valueOf(i1);
        o2 = ((api.g5.AesCmacParameters) self).c;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o1, (api.java.lang.Object) o2};
        i0 = api.java.util.Objects.hash(o0);
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "AES-CMAC Parameters (variant: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.g5.AesCmacParameters) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.g5.AesCmacParameters) self).b;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = "-byte tags, and ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.g5.AesCmacParameters) self).a;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = "-byte key)";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
