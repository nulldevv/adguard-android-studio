package lowered.w5;

/** PDF417Writer.java (w5.a) */
public final class PDF417Writer {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b([[BI)Lr5/b; */
    public static Object b(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.r5.BitMatrix.$allocate();
                    i1 = 0;
                    o1 = null;
                    o2 = ((Object[]) arg1)[i1];
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i3 = arg2 * 2;
                    i2 = i2 + i3;
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    i4 = i4 + i3;
                    ((api.r5.BitMatrix) o0).$init(i2, i4);
                    ((api.r5.BitMatrix) o0).b();
                    i2 = ((api.r5.BitMatrix) o0).e();
                    i2 = i2 - arg2;
                    i3 = 1;
                    i2 = i2 - i3;
                    i4 = i1;
                case 1:
                    i5 = java.lang.reflect.Array.getLength(arg1);
                    if (i4 >= i5) { block = 8; continue; }
                case 2:
                    o5 = ((Object[]) arg1)[i4];
                    i6 = i1;
                case 3:
                    o7 = ((Object[]) arg1)[i1];
                    i7 = java.lang.reflect.Array.getLength(o7);
                    if (i6 >= i7) { block = 7; continue; }
                case 4:
                    i7 = ((byte[]) o5)[i6];
                    if (i7 != i3) { block = 6; continue; }
                case 5:
                    i7 = i6 + arg2;
                    ((api.r5.BitMatrix) o0).g(i7, i2);
                case 6:
                    i6 = i6 + 1;
                    block = 3; continue;
                case 7:
                    i4 = i4 + 1;
                    i2 = i2 + -1;
                    block = 1; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** c(Lx5/e;Ljava/lang/String;IIIIZ)Lr5/b; */
    public static Object c(Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7) throws Throwable {
        Object o1 = null, oA6 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.x5.PDF417) arg1).e(arg2, arg3, arg7);
                    arg2 = ((api.x5.PDF417) arg1).f();
                    arg3 = 1;
                    arg7 = 4;
                    arg2 = ((api.x5.BarcodeMatrix) arg2).b(arg3, arg7);
                    arg7 = 0;
                    oA6 = null;
                    if (arg5 <= arg4) { block = 2; continue; }
                case 1:
                    i0 = arg3;
                    block = 3; continue;
                case 2:
                    i0 = arg7;
                case 3:
                    o1 = ((Object[]) arg2)[arg7];
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i2 = java.lang.reflect.Array.getLength(arg2);
                    if (i1 >= i2) { block = 5; continue; }
                case 4:
                    i1 = arg3;
                    block = 6; continue;
                case 5:
                    i1 = arg7;
                case 6:
                    if (i0 == i1) { block = 8; continue; }
                case 7:
                    arg2 = api.w5.PDF417Writer.d(arg2);
                    i0 = arg3;
                    block = 9; continue;
                case 8:
                    i0 = arg7;
                case 9:
                    oA6 = ((Object[]) arg2)[arg7];
                    arg7 = java.lang.reflect.Array.getLength(oA6);
                    arg4 = arg4 / arg7;
                    arg7 = java.lang.reflect.Array.getLength(arg2);
                    arg5 = arg5 / arg7;
                    arg4 = api.java.lang.Math.min(arg4, arg5);
                    if (arg4 <= arg3) { block = 13; continue; }
                case 10:
                    arg1 = ((api.x5.PDF417) arg1).f();
                    iA1 = arg4 * 4;
                    arg1 = ((api.x5.BarcodeMatrix) arg1).b(arg4, iA1);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.w5.PDF417Writer.d(arg1);
                case 12:
                    arg1 = api.w5.PDF417Writer.b(arg1, arg6);
                    return arg1;
                case 13:
                    arg1 = api.w5.PDF417Writer.b(arg2, arg6);
                    return arg1;
            }
        }
    }

    /** d([[B)[[B */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = ((Object[]) arg1)[i0];
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = 2;
                    o3 = new int[i3];
                    i4 = 1;
                    ((int[]) o3)[i4] = i2;
                    ((int[]) o3)[i0] = i1;
                    o1 = api.java.lang.Byte.TYPE;
                    o1 = api.java.lang.reflect.Array.newInstance(o1, o3);
                    o1 = bridge.Runtime.cast(o1, byte[][].class);
                    i2 = i0;
                case 1:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 >= i3) { block = 6; continue; }
                case 2:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    i3 = i3 - i2;
                    i3 = i3 - i4;
                    i5 = i0;
                case 3:
                    o6 = ((Object[]) arg1)[i0];
                    i6 = java.lang.reflect.Array.getLength(o6);
                    if (i5 >= i6) { block = 5; continue; }
                case 4:
                    o6 = ((Object[]) o1)[i5];
                    o7 = ((Object[]) arg1)[i2];
                    i7 = ((byte[]) o7)[i5];
                    ((byte[]) o6)[i3] = (byte) i7;
                    i5 = i5 + 1;
                    block = 3; continue;
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return o1;
            }
        }
    }

    /** a(Ljava/lang/String;Lo5/a;IILjava/util/Map;)Lr5/b; */
    public static Object a(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA3 = null, oA4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.o5.BarcodeFormat.PDF_417;
                    if (arg2 != o0) { block = 18; continue; }
                case 1:
                    o1 = api.x5.PDF417.$allocate();
                    ((api.x5.PDF417) o1).$init();
                    iA2 = 0;
                    arg2 = null;
                    i0 = 30;
                    i2 = 2;
                    if (arg5 == null) { block = 17; continue; }
                case 2:
                    o3 = api.o5.EncodeHintType.PDF417_COMPACT;
                    i4 = ((api.java.util.Map) arg5).containsKey(o3);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.java.util.Map) arg5).get(o3);
                    o3 = ((api.java.lang.Object) o3).$toString();
                    i3 = api.java.lang.Boolean.parseBoolean(o3);
                    ((api.x5.PDF417) o1).h(i3);
                case 4:
                    o3 = api.o5.EncodeHintType.PDF417_COMPACTION;
                    i4 = ((api.java.util.Map) arg5).containsKey(o3);
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    o3 = ((api.java.util.Map) arg5).get(o3);
                    o3 = ((api.java.lang.Object) o3).$toString();
                    o3 = api.x5.Compaction.valueOf(o3);
                    ((api.x5.PDF417) o1).i(o3);
                case 6:
                    o3 = api.o5.EncodeHintType.PDF417_DIMENSIONS;
                    i4 = ((api.java.util.Map) arg5).containsKey(o3);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o3 = ((api.java.util.Map) arg5).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.x5.Dimensions.class);
                    i4 = ((api.x5.Dimensions) o3).a();
                    i5 = ((api.x5.Dimensions) o3).c();
                    i6 = ((api.x5.Dimensions) o3).b();
                    i3 = ((api.x5.Dimensions) o3).d();
                    ((api.x5.PDF417) o1).j(i4, i5, i6, i3);
                case 8:
                    o3 = api.o5.EncodeHintType.MARGIN;
                    i4 = ((api.java.util.Map) arg5).containsKey(o3);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.java.util.Map) arg5).get(o3);
                    o0 = ((api.java.lang.Object) o0).$toString();
                    i0 = api.java.lang.Integer.parseInt(o0);
                case 10:
                    o3 = api.o5.EncodeHintType.ERROR_CORRECTION;
                    i4 = ((api.java.util.Map) arg5).containsKey(o3);
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    o2 = ((api.java.util.Map) arg5).get(o3);
                    o2 = ((api.java.lang.Object) o2).$toString();
                    i2 = api.java.lang.Integer.parseInt(o2);
                case 12:
                    o3 = api.o5.EncodeHintType.CHARACTER_SET;
                    i4 = ((api.java.util.Map) arg5).containsKey(o3);
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    o3 = ((api.java.util.Map) arg5).get(o3);
                    o3 = ((api.java.lang.Object) o3).$toString();
                    o3 = api.java.nio.charset.Charset.forName(o3);
                    ((api.x5.PDF417) o1).k(o3);
                case 14:
                    o3 = api.o5.EncodeHintType.PDF417_AUTO_ECI;
                    i4 = ((api.java.util.Map) arg5).containsKey(o3);
                    if (i4 == 0) { block = 17; continue; }
                case 15:
                    arg5 = ((api.java.util.Map) arg5).get(o3);
                    arg5 = ((api.java.lang.Object) arg5).$toString();
                    iA5 = api.java.lang.Boolean.parseBoolean(arg5);
                    if (iA5 == 0) { block = 17; continue; }
                case 16:
                    iA2 = 1;
                case 17:
                    i7 = iA2;
                    i6 = i0;
                    i3 = i2;
                    o2 = arg1;
                    i4 = arg3;
                    i5 = arg4;
                    arg1 = api.w5.PDF417Writer.c(o1, o2, i3, i4, i5, i6, i7);
                    return arg1;
                case 18:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    oA4 = "Can only encode PDF_417, but got ";
                    ((api.java.lang.StringBuilder) oA3).append(oA4);
                    ((api.java.lang.StringBuilder) oA3).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
