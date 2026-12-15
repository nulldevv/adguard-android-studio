package lowered.X4;

/** PrimitiveSet.java (X4.v$d) */
public final class PrimitiveSet$d {
    /** [B */
    public byte[] e;

    /** <init>([B)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.util.Arrays.copyOf$5(arg1, i0);
        ((api.X4.PrimitiveSet$d) self).e = arg1;
        return;
    }

    /** <init>([BLX4/v$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.X4.PrimitiveSet$d) self).$init(arg1);
        return;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.X4.PrimitiveSet$d.class);
        iA1 = ((api.X4.PrimitiveSet$d) self).d(arg1);
        return iA1;
    }

    /** d(LX4/v$d;)I */
    public static int d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X4.PrimitiveSet$d) self).e;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o2 = ((api.X4.PrimitiveSet$d) arg1).e;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 == i3) { block = 2; continue; }
                case 1:
                    iA1 = java.lang.reflect.Array.getLength(o0);
                    i0 = java.lang.reflect.Array.getLength(o2);
                    iA1 = iA1 - i0;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 3:
                    o2 = ((api.X4.PrimitiveSet$d) self).e;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i1 >= i3) { block = 7; continue; }
                case 4:
                    i2 = ((byte[]) o2)[i1];
                    o3 = ((api.X4.PrimitiveSet$d) arg1).e;
                    i3 = ((byte[]) o3)[i1];
                    if (i2 == i3) { block = 6; continue; }
                case 5:
                    i2 = i2 - i3;
                    return i2;
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    return i0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X4.PrimitiveSet$d ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.X4.PrimitiveSet$d.class);
                    o0 = ((api.X4.PrimitiveSet$d) self).e;
                    arg1 = ((api.X4.PrimitiveSet$d) arg1).e;
                    iA1 = api.java.util.Arrays.$equals(o0, arg1);
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.X4.PrimitiveSet$d) self).e;
        i0 = api.java.util.Arrays.$hashCode$4(o0);
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X4.PrimitiveSet$d) self).e;
        o0 = api.m5.Hex.b(o0);
        return o0;
    }
}
