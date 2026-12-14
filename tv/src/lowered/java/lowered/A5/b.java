package lowered.A5;

/** A5.b */
public final class b {
    /** [[B */
    public byte[][] a;
    public int b;
    public int c;

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 2;
        o0 = new int[i0];
        i1 = 1;
        ((int[]) o0)[i1] = arg1;
        i1 = 0;
        o1 = null;
        ((int[]) o0)[i1] = arg2;
        o1 = api.java.lang.Byte.TYPE;
        o0 = api.java.lang.reflect.Array.newInstance(o1, o0);
        o0 = bridge.Runtime.cast(o0, byte[][].class);
        ((api.A5.b) self).a = o0;
        ((api.A5.b) self).b = arg1;
        ((api.A5.b) self).c = arg2;
        return;
    }

    /** a(B)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A5.b) self).a;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    api.java.util.Arrays.fill(o3, arg1);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** b(II)B */
    public static int b(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.A5.b) self).a;
        oA2 = ((Object[]) o0)[arg2];
        arg1 = ((byte[]) oA2)[arg1];
        return arg1;
    }

    /** c()[[B */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A5.b) self).a;
        return o0;
    }

    /** d()I */
    public static int d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A5.b) self).c;
        return i0;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A5.b) self).b;
        return i0;
    }

    /** f(III)V */
    public static void f(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.A5.b) self).a;
        oA2 = ((Object[]) o0)[arg2];
        arg3 = (byte) arg3;
        ((byte[]) oA2)[arg1] = (byte) arg3;
        return;
    }

    /** g(IIZ)V */
    public static void g(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        o0 = ((api.A5.b) self).a;
        oA2 = ((Object[]) o0)[arg2];
        arg3 = (byte) arg3;
        ((byte[]) oA2)[arg1] = (byte) arg3;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = ((api.A5.b) self).b;
                    i1 = i1 * 2;
                    i2 = ((api.A5.b) self).c;
                    i1 = i1 * i2;
                    i1 = i1 + 2;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = ((api.A5.b) self).c;
                    if (i2 >= i3) { block = 11; continue; }
                case 2:
                    o3 = ((api.A5.b) self).a;
                    o3 = ((Object[]) o3)[i2];
                    i4 = i1;
                case 3:
                    i5 = ((api.A5.b) self).b;
                    if (i4 >= i5) { block = 10; continue; }
                case 4:
                    i5 = ((byte[]) o3)[i4];
                    if (i5 == 0) { block = 8; continue; }
                case 5:
                    i6 = 1;
                    if (i5 == i6) { block = 7; continue; }
                case 6:
                    o5 = "  ";
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    block = 9; continue;
                case 7:
                    o5 = " 1";
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    block = 9; continue;
                case 8:
                    o5 = " 0";
                    ((api.java.lang.StringBuilder) o0).append(o5);
                case 9:
                    i4 = i4 + 1;
                    block = 3; continue;
                case 10:
                    i3 = 10;
                    ((api.java.lang.StringBuilder) o0).append$2(i3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 11:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
