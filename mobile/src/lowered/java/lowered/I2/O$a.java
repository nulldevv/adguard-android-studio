package lowered.I2;

/** I2.O$a */
public final class O$a {
    /** Lz/d; */
    public Object a;
    /** Lz/e; */
    public Object b;

    /** <init>(Lz/d;Lz/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "eventName";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "refererPage";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.O$a) self).a = arg1;
        ((api.I2.O$a) self).b = arg2;
        return;
    }

    /** a()Lz/d; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.O$a) self).a;
        return o0;
    }

    /** b()Lz/e; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.O$a) self).b;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.I2.O$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.I2.O$a.class);
                    o1 = ((api.I2.O$a) self).a;
                    o3 = ((api.I2.O$a) arg1).a;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.I2.O$a) self).b;
                    arg1 = ((api.I2.O$a) arg1).b;
                    if (o1 == arg1) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.I2.O$a) self).a;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.I2.O$a) self).b;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.I2.O$a) self).a;
        o1 = ((api.I2.O$a) self).b;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "BatterySettingsDialogShownEvent(eventName=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o0);
        o0 = ", refererPage=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
