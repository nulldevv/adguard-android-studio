package lowered.t5;

/** DataMatrixWriter.java (t5.a) */
public final class DataMatrixWriter {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(LA5/b;II)Lr5/b; */
    public static Object b(Object arg1, int arg2, int arg3) throws Throwable {
        Object o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.A5.ByteMatrix) arg1).e();
                    i1 = ((api.A5.ByteMatrix) arg1).d();
                    i2 = api.java.lang.Math.max(arg2, i0);
                    i3 = api.java.lang.Math.max(arg3, i1);
                    i4 = i2 / i0;
                    i5 = i3 / i1;
                    i4 = api.java.lang.Math.min(i4, i5);
                    i5 = i0 * i4;
                    i2 = i2 - i5;
                    i2 = i2 / 2;
                    i5 = i1 * i4;
                    i3 = i3 - i5;
                    i3 = i3 / 2;
                    i5 = 0;
                    o5 = null;
                    if (arg3 < i1) { block = 4; continue; }
                case 1:
                    if (arg2 >= i0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o6 = api.r5.BitMatrix.$allocate();
                    ((api.r5.BitMatrix) o6).$init(arg2, arg3);
                    block = 5; continue;
                case 4:
                    o6 = api.r5.BitMatrix.$allocate();
                    ((api.r5.BitMatrix) o6).$init(i0, i1);
                    i2 = i5;
                    i3 = i2;
                case 5:
                    ((api.r5.BitMatrix) o6).b();
                    arg2 = i5;
                case 6:
                    if (arg2 >= i1) { block = 13; continue; }
                case 7:
                    i7 = i2;
                    arg3 = i5;
                case 8:
                    if (arg3 >= i0) { block = 12; continue; }
                case 9:
                    i8 = ((api.A5.ByteMatrix) arg1).b(arg3, arg2);
                    i9 = 1;
                    if (i8 != i9) { block = 11; continue; }
                case 10:
                    ((api.r5.BitMatrix) o6).h(i7, i3, i4, i4);
                case 11:
                    arg3 = arg3 + 1;
                    i7 = i7 + i4;
                    block = 8; continue;
                case 12:
                    arg2 = arg2 + 1;
                    i3 = i3 + i4;
                    block = 6; continue;
                case 13:
                    return o6;
            }
        }
    }

    /** c(Lu5/e;Lu5/l;II)Lr5/b; */
    public static Object c(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.u5.SymbolInfo) arg2).h();
                    i1 = ((api.u5.SymbolInfo) arg2).g();
                    o2 = api.A5.ByteMatrix.$allocate();
                    i3 = ((api.u5.SymbolInfo) arg2).j();
                    i4 = ((api.u5.SymbolInfo) arg2).i();
                    ((api.A5.ByteMatrix) o2).$init(i3, i4);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                    i5 = i4;
                case 1:
                    if (i4 >= i1) { block = 28; continue; }
                case 2:
                    i6 = ((api.u5.SymbolInfo) arg2).e;
                    i6 = i4 % i6;
                    i7 = 1;
                    if (i6 != 0) { block = 10; continue; }
                case 3:
                    i6 = i3;
                    i8 = i6;
                case 4:
                    i9 = ((api.u5.SymbolInfo) arg2).j();
                    if (i6 >= i9) { block = 9; continue; }
                case 5:
                    i9 = i6 % 2;
                    if (i9 != 0) { block = 7; continue; }
                case 6:
                    i9 = i7;
                    block = 8; continue;
                case 7:
                    i9 = i3;
                case 8:
                    ((api.A5.ByteMatrix) o2).g(i8, i5, i9);
                    i8 = i8 + i7;
                    i6 = i6 + 1;
                    block = 4; continue;
                case 9:
                    i5 = i5 + 1;
                case 10:
                    i6 = i3;
                    i8 = i6;
                case 11:
                    if (i6 >= i0) { block = 21; continue; }
                case 12:
                    i9 = ((api.u5.SymbolInfo) arg2).d;
                    i9 = i6 % i9;
                    if (i9 != 0) { block = 14; continue; }
                case 13:
                    ((api.A5.ByteMatrix) o2).g(i8, i5, i7);
                    i8 = i8 + 1;
                case 14:
                    i9 = ((api.u5.DefaultPlacement) arg1).e(i6, i4);
                    ((api.A5.ByteMatrix) o2).g(i8, i5, i9);
                    i9 = i8 + 1;
                    i10 = ((api.u5.SymbolInfo) arg2).d;
                    i11 = i6 % i10;
                    i10 = i10 - i7;
                    if (i11 != i10) { block = 19; continue; }
                case 15:
                    i10 = i4 % 2;
                    if (i10 != 0) { block = 17; continue; }
                case 16:
                    i10 = i7;
                    block = 18; continue;
                case 17:
                    i10 = i3;
                case 18:
                    ((api.A5.ByteMatrix) o2).g(i9, i5, i10);
                    i8 = i8 + 2;
                    block = 20; continue;
                case 19:
                    i8 = i9;
                case 20:
                    i6 = i6 + 1;
                    block = 11; continue;
                case 21:
                    i6 = i5 + 1;
                    i8 = ((api.u5.SymbolInfo) arg2).e;
                    i9 = i4 % i8;
                    i8 = i8 - i7;
                    if (i9 != i8) { block = 26; continue; }
                case 22:
                    i8 = i3;
                    i9 = i8;
                case 23:
                    i10 = ((api.u5.SymbolInfo) arg2).j();
                    if (i8 >= i10) { block = 25; continue; }
                case 24:
                    ((api.A5.ByteMatrix) o2).g(i9, i6, i7);
                    i9 = i9 + i7;
                    i8 = i8 + 1;
                    block = 23; continue;
                case 25:
                    i5 = i5 + 2;
                    block = 27; continue;
                case 26:
                    i5 = i6;
                case 27:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 28:
                    arg1 = api.t5.DataMatrixWriter.b(o2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** a(Ljava/lang/String;Lo5/a;IILjava/util/Map;)Lr5/b; */
    public static Object a(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, oA3 = null, oA4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 != 0) { block = 34; continue; }
                case 1:
                    o0 = api.o5.BarcodeFormat.DATA_MATRIX;
                    if (arg2 != o0) { block = 33; continue; }
                case 2:
                    if (arg3 < 0) { block = 32; continue; }
                case 3:
                    if (arg4 < 0) { block = 32; continue; }
                case 4:
                    arg2 = api.u5.SymbolShapeHint.FORCE_NONE;
                    i0 = 0;
                    o0 = null;
                    if (arg5 == null) { block = 13; continue; }
                case 5:
                    o1 = api.o5.EncodeHintType.DATA_MATRIX_SHAPE;
                    o1 = ((api.java.util.Map) arg5).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.u5.SymbolShapeHint.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    arg2 = o1;
                case 7:
                    o1 = api.o5.EncodeHintType.MIN_SIZE;
                    o1 = ((api.java.util.Map) arg5).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.o5.Dimension.class);
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o1 = o0;
                case 10:
                    o2 = api.o5.EncodeHintType.MAX_SIZE;
                    o2 = ((api.java.util.Map) arg5).get(o2);
                    o2 = bridge.Runtime.cast(o2, api.o5.Dimension.class);
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    block = 14; continue;
                case 12:
                    o2 = o0;
                    block = 14; continue;
                case 13:
                    o1 = o0;
                    o2 = o1;
                case 14:
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (arg5 == null) { block = 26; continue; }
                case 15:
                    o5 = api.o5.EncodeHintType.DATA_MATRIX_COMPACT;
                    i6 = ((api.java.util.Map) arg5).containsKey(o5);
                    if (i6 == 0) { block = 26; continue; }
                case 16:
                    o5 = ((api.java.util.Map) arg5).get(o5);
                    o5 = ((api.java.lang.Object) o5).$toString();
                    i5 = api.java.lang.Boolean.parseBoolean(o5);
                    if (i5 == 0) { block = 26; continue; }
                case 17:
                    o5 = api.o5.EncodeHintType.GS1_FORMAT;
                    i6 = ((api.java.util.Map) arg5).containsKey(o5);
                    if (i6 == 0) { block = 20; continue; }
                case 18:
                    o5 = ((api.java.util.Map) arg5).get(o5);
                    o5 = ((api.java.lang.Object) o5).$toString();
                    i5 = api.java.lang.Boolean.parseBoolean(o5);
                    if (i5 == 0) { block = 20; continue; }
                case 19:
                    i3 = i4;
                case 20:
                    o5 = api.o5.EncodeHintType.CHARACTER_SET;
                    i6 = ((api.java.util.Map) arg5).containsKey(o5);
                    if (i6 == 0) { block = 22; continue; }
                case 21:
                    arg5 = ((api.java.util.Map) arg5).get(o5);
                    arg5 = ((api.java.lang.Object) arg5).$toString();
                    o0 = api.java.nio.charset.Charset.forName(arg5);
                case 22:
                    if (i3 == 0) { block = 24; continue; }
                case 23:
                    iA5 = 29;
                    block = 25; continue;
                case 24:
                    iA5 = -1;
                case 25:
                    arg1 = api.u5.MinimalEncoder.h(arg1, o0, iA5, arg2);
                    block = 31; continue;
                case 26:
                    if (arg5 == null) { block = 30; continue; }
                case 27:
                    o0 = api.o5.EncodeHintType.FORCE_C40;
                    i5 = ((api.java.util.Map) arg5).containsKey(o0);
                    if (i5 == 0) { block = 30; continue; }
                case 28:
                    arg5 = ((api.java.util.Map) arg5).get(o0);
                    arg5 = ((api.java.lang.Object) arg5).$toString();
                    iA5 = api.java.lang.Boolean.parseBoolean(arg5);
                    if (iA5 == 0) { block = 30; continue; }
                case 29:
                    i3 = i4;
                case 30:
                    arg1 = api.u5.HighLevelEncoder.b(arg1, arg2, o1, o2, i3);
                case 31:
                    iA5 = ((api.java.lang.String) arg1).length();
                    arg2 = api.u5.SymbolInfo.l(iA5, arg2, o1, o2, i4);
                    arg1 = api.u5.ErrorCorrection.b(arg1, arg2);
                    arg5 = api.u5.DefaultPlacement.$allocate();
                    i0 = ((api.u5.SymbolInfo) arg2).h();
                    i1 = ((api.u5.SymbolInfo) arg2).g();
                    ((api.u5.DefaultPlacement) arg5).$init(arg1, i0, i1);
                    ((api.u5.DefaultPlacement) arg5).h();
                    arg1 = api.t5.DataMatrixWriter.c(arg5, arg2, arg3, arg4);
                    return arg1;
                case 32:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg5 = "Requested dimensions can\'t be negative: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg5);
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = 120;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(arg4);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 33:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    oA4 = "Can only encode DATA_MATRIX, but got ";
                    ((api.java.lang.StringBuilder) oA3).append(oA4);
                    ((api.java.lang.StringBuilder) oA3).append$2(arg2);
                    arg2 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 34:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Found empty contents";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }
}
