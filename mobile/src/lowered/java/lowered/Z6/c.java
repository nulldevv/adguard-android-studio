package lowered.Z6;

/** Z6.c */
public final class c {
    public float a;
    public int b;
    public int c;
    public int d;
    /** [Ljava/lang/Object; */
    public Object[] e;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = 16;
        i1 = 0x3f400000;
        ((api.Z6.c) self).$init(i0, Float.intBitsToFloat(i1));
        return;
    }

    /** <init>(IF)V */
    public static void initialize$2(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.Z6.c) self).a = Float.intBitsToFloat(bits2);
        arg1 = api.Z6.d.a(arg1);
        i0 = arg1 + -1;
        ((api.Z6.c) self).b = i0;
        i0 = Float.floatToRawIntBits((float) arg1);
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i0));
        bits2 = (int) Float.intBitsToFloat(bits2);
        ((api.Z6.c) self).d = bits2;
        oA1 = new api.java.lang.Object[arg1];
        ((api.Z6.c) self).e = oA1;
        return;
    }

    /** c(I)I */
    public static int c(int arg1) throws Throwable {
        int i0 = 0;
        i0 = -1640531527;
        arg1 = arg1 * i0;
        i0 = arg1 >>> 16;
        arg1 = arg1 ^ i0;
        return arg1;
    }

    /** a(Ljava/lang/Object;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z6.c) self).e;
                    i1 = ((api.Z6.c) self).b;
                    i2 = ((api.java.lang.Object) arg1).$hashCode();
                    i2 = api.Z6.c.c(i2);
                    i2 = i2 & i1;
                    o3 = ((Object[]) o0)[i2];
                    i4 = 1;
                    if (o3 == null) { block = 7; continue; }
                case 1:
                    i3 = ((api.java.lang.Object) o3).$equals(arg1);
                    i5 = 0;
                    o5 = null;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    return i5;
                case 3:
                    i2 = i2 + i4;
                    i2 = i2 & i1;
                    o3 = ((Object[]) o0)[i2];
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i3 = ((api.java.lang.Object) o3).$equals(arg1);
                    if (i3 == 0) { block = 3; continue; }
                case 6:
                    return i5;
                case 7:
                    ((Object[]) o0)[i2] = arg1;
                    iA1 = ((api.Z6.c) self).c;
                    iA1 = iA1 + i4;
                    ((api.Z6.c) self).c = iA1;
                    i0 = ((api.Z6.c) self).d;
                    if (iA1 < i0) { block = 9; continue; }
                case 8:
                    ((api.Z6.c) self).d();
                case 9:
                    return i4;
            }
        }
    }

    /** b()[Ljava/lang/Object; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z6.c) self).e;
        return o0;
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z6.c) self).e;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = i1 << 1;
                    i3 = i2 + -1;
                    o4 = new api.java.lang.Object[i2];
                    i5 = ((api.Z6.c) self).c;
                case 1:
                    i6 = i5 + -1;
                    if (i5 == 0) { block = 7; continue; }
                case 2:
                    i1 = i1 + -1;
                    o5 = ((Object[]) o0)[i1];
                    if (o5 != null) { block = 4; continue; }
                case 3:
                    block = 2; continue;
                case 4:
                    i5 = ((api.java.lang.Object) o5).$hashCode();
                    i5 = api.Z6.c.c(i5);
                    i5 = i5 & i3;
                    o7 = ((Object[]) o4)[i5];
                    if (o7 == null) { block = 6; continue; }
                case 5:
                    i5 = i5 + 1;
                    i5 = i5 & i3;
                    o7 = ((Object[]) o4)[i5];
                    if (o7 != null) { block = 5; continue; }
                case 6:
                    o7 = ((Object[]) o0)[i1];
                    ((Object[]) o4)[i5] = o7;
                    i5 = i6;
                    block = 1; continue;
                case 7:
                    ((api.Z6.c) self).b = i3;
                    i0 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(((api.Z6.c) self).a);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.Z6.c) self).d = i0;
                    ((api.Z6.c) self).e = o4;
                    return;
            }
        }
    }

    /** e(Ljava/lang/Object;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z6.c) self).e;
                    i1 = ((api.Z6.c) self).b;
                    i2 = ((api.java.lang.Object) arg1).$hashCode();
                    i2 = api.Z6.c.c(i2);
                    i2 = i2 & i1;
                    o3 = ((Object[]) o0)[i2];
                    i4 = 0;
                    o4 = null;
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    return i4;
                case 2:
                    i3 = ((api.java.lang.Object) o3).$equals(arg1);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.Z6.c) self).f(i2, o0, i1);
                    return iA1;
                case 4:
                    i2 = i2 + 1;
                    i2 = i2 & i1;
                    o3 = ((Object[]) o0)[i2];
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    return i4;
                case 6:
                    i3 = ((api.java.lang.Object) o3).$equals(arg1);
                    if (i3 == 0) { block = 4; continue; }
                case 7:
                    iA1 = ((api.Z6.c) self).f(i2, o0, i1);
                    return iA1;
            }
        }
    }

    /** f(I[Ljava/lang/Object;I)Z */
    public static int f(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        Object o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z6.c) self).c;
                    i1 = 1;
                    i0 = i0 - i1;
                    ((api.Z6.c) self).c = i0;
                case 1:
                    i0 = arg1 + 1;
                case 2:
                    i0 = i0 & arg3;
                    o2 = ((Object[]) arg2)[i0];
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    arg3 = 0;
                    oA3 = null;
                    ((Object[]) arg2)[arg1] = oA3;
                    return i1;
                case 4:
                    i3 = ((api.java.lang.Object) o2).$hashCode();
                    i3 = api.Z6.c.c(i3);
                    i3 = i3 & arg3;
                    if (arg1 > i0) { block = 8; continue; }
                case 5:
                    if (arg1 >= i3) { block = 10; continue; }
                case 6:
                    if (i3 <= i0) { block = 11; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    if (arg1 < i3) { block = 11; continue; }
                case 9:
                    if (i3 <= i0) { block = 11; continue; }
                case 10:
                    ((Object[]) arg2)[arg1] = o2;
                    arg1 = i0;
                    block = 1; continue;
                case 11:
                    i0 = i0 + 1;
                    block = 2; continue;
            }
        }
    }
}
