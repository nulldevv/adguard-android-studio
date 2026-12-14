package lowered.I2;

/** I2.u$a */
public final class u$a {
    /** LC/a; */
    public Object a;
    public boolean b;
    public boolean c;
    /** LX4/a; */
    public Object d;

    /** <init>(LC/a;ZZLX4/a;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.u$a) self).a = arg1;
        ((api.I2.u$a) self).b = arg2;
        ((api.I2.u$a) self).c = arg3;
        ((api.I2.u$a) self).d = arg4;
        return;
    }

    /** a()LX4/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.u$a) self).d;
        return o0;
    }

    /** b()LC/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.u$a) self).a;
        return o0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.u$a) self).c;
        return i0;
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.u$a) self).b;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.I2.u$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.I2.u$a.class);
                    o1 = ((api.I2.u$a) self).a;
                    o3 = ((api.I2.u$a) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.I2.u$a) self).b;
                    i3 = ((api.I2.u$a) arg1).b;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.I2.u$a) self).c;
                    i3 = ((api.I2.u$a) arg1).c;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.I2.u$a) self).d;
                    arg1 = ((api.I2.u$a) arg1).d;
                    if (o1 == arg1) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.I2.u$a) self).a;
        i0 = ((api.C.a) o0).$hashCode();
        i0 = i0 * 31;
        i1 = ((api.I2.u$a) self).b;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.u$a) self).c;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.u$a) self).d;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.I2.u$a) self).a;
        i1 = ((api.I2.u$a) self).b;
        i2 = ((api.I2.u$a) self).c;
        o3 = ((api.I2.u$a) self).d;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "Configuration(extension=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append$2(o0);
        o0 = ", fullFunctionalityAvailable=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(i1);
        o0 = ", extensionsEnabled=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(i2);
        o0 = ", colorStrategy=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o3);
        o0 = ")";
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        return o0;
    }
}
