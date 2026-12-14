package lowered.androidx.core.graphics;

/** androidx.core.graphics.PathParser$PathDataNode */
public final class PathParser$PathDataNode {
    /** [F */
    public float[] mParams;
    public char mType;

    /** <init>(C[F)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.graphics.PathParser$PathDataNode) self).mType = arg1;
        ((api.androidx.core.graphics.PathParser$PathDataNode) self).mParams = arg2;
        return;
    }

    /** <init>(Landroidx/core/graphics/PathParser$PathDataNode;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = ((api.androidx.core.graphics.PathParser$PathDataNode) arg1).mType;
        ((api.androidx.core.graphics.PathParser$PathDataNode) self).mType = i0;
        arg1 = ((api.androidx.core.graphics.PathParser$PathDataNode) arg1).mParams;
        i0 = 0;
        o0 = null;
        i1 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.androidx.core.graphics.PathParser.copyOfRange(arg1, i0, i1);
        ((api.androidx.core.graphics.PathParser$PathDataNode) self).mParams = arg1;
        return;
    }

    /** access$000(Landroidx/core/graphics/PathParser$PathDataNode;)C */
    public static int access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.androidx.core.graphics.PathParser$PathDataNode) arg1).mType;
        return iA0;
    }

    /** access$002(Landroidx/core/graphics/PathParser$PathDataNode;C)C */
    public static int access$002(Object arg1, int arg2) throws Throwable {
        ((api.androidx.core.graphics.PathParser$PathDataNode) arg1).mType = arg2;
        return arg2;
    }

    /** access$100(Landroidx/core/graphics/PathParser$PathDataNode;)[F */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.androidx.core.graphics.PathParser$PathDataNode) arg1).mParams;
        return arg1;
    }

    /** access$200(Landroid/graphics/Path;[FCC[F)V */
    public static void access$200(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        api.androidx.core.graphics.PathParser$PathDataNode.addCommand(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** addCommand(Landroid/graphics/Path;[FCC[F)V */
    public static void addCommand(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o22 = null, o23 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = arg1;
                    i11 = arg4;
                    o12 = arg5;
                    i13 = 0;
                    o13 = null;
                    i0 = Float.floatToRawIntBits(((float[]) arg2)[i13]);
                    i14 = 1;
                    i1 = Float.floatToRawIntBits(((float[]) arg2)[i14]);
                    i15 = 2;
                    i2 = Float.floatToRawIntBits(((float[]) arg2)[i15]);
                    i16 = 3;
                    i3 = Float.floatToRawIntBits(((float[]) arg2)[i16]);
                    i17 = 4;
                    i4 = Float.floatToRawIntBits(((float[]) arg2)[i17]);
                    i18 = 5;
                    i5 = Float.floatToRawIntBits(((float[]) arg2)[i18]);
                    switch (i11) {
                        case 65: block = 7; continue;
                        case 67: block = 5; continue;
                        case 72: block = 4; continue;
                        case 76: block = 1; continue;
                        case 77: block = 1; continue;
                        case 81: block = 3; continue;
                        case 83: block = 3; continue;
                        case 84: block = 1; continue;
                        case 86: block = 4; continue;
                        case 90: block = 2; continue;
                        case 97: block = 7; continue;
                        case 99: block = 5; continue;
                        case 104: block = 4; continue;
                        case 108: block = 1; continue;
                        case 109: block = 1; continue;
                        case 113: block = 3; continue;
                        case 115: block = 3; continue;
                        case 116: block = 1; continue;
                        case 118: block = 4; continue;
                        case 122: block = 2; continue;
                    }
                case 1:
                    i19 = i15;
                    block = 8; continue;
                case 2:
                    ((api.android.graphics.Path) arg1).close();
                    ((api.android.graphics.Path) o10).moveTo(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    i0 = i4;
                    i2 = i0;
                    i1 = i5;
                    i3 = i1;
                    block = 1; continue;
                case 3:
                    i19 = i17;
                    block = 8; continue;
                case 4:
                    i19 = i14;
                    block = 8; continue;
                case 5:
                    i6 = 6;
                case 6:
                    i19 = i6;
                    block = 8; continue;
                case 7:
                    i6 = 7;
                    block = 6; continue;
                case 8:
                    i9 = i0;
                    i8 = i1;
                    i20 = i4;
                    i21 = i5;
                    i7 = i13;
                    i0 = arg3;
                case 9:
                    i1 = java.lang.reflect.Array.getLength(o12);
                    if (i7 >= i1) { block = 95; continue; }
                case 10:
                    i1 = 65;
                    if (i11 == i1) { block = 87; continue; }
                case 11:
                    i1 = 67;
                    if (i11 == i1) { block = 86; continue; }
                case 12:
                    i5 = 72;
                    if (i11 == i5) { block = 85; continue; }
                case 13:
                    i5 = 81;
                    if (i11 == i5) { block = 84; continue; }
                case 14:
                    i6 = 86;
                    if (i11 == i6) { block = 83; continue; }
                case 15:
                    i6 = 97;
                    if (i11 == i6) { block = 75; continue; }
                case 16:
                    i6 = 99;
                    if (i11 == i6) { block = 74; continue; }
                case 17:
                    i15 = 104;
                    if (i11 == i15) { block = 73; continue; }
                case 18:
                    i15 = 113;
                    if (i11 == i15) { block = 72; continue; }
                case 19:
                    i14 = 118;
                    if (i11 == i14) { block = 71; continue; }
                case 20:
                    i14 = 76;
                    if (i11 == i14) { block = 70; continue; }
                case 21:
                    i14 = 77;
                    if (i11 == i14) { block = 67; continue; }
                case 22:
                    i14 = 115;
                    i13 = 83;
                    i22 = 0x40000000;
                    if (i11 == i13) { block = 59; continue; }
                case 23:
                    i4 = 116;
                    i13 = 84;
                    if (i11 == i13) { block = 53; continue; }
                case 24:
                    i1 = 108;
                    if (i11 == i1) { block = 51; continue; }
                case 25:
                    i1 = 109;
                    if (i11 == i1) { block = 47; continue; }
                case 26:
                    if (i11 == i14) { block = 37; continue; }
                case 27:
                    if (i11 == i4) { block = 29; continue; }
                case 28:
                    i24 = i7;
                    block = 94; continue;
                case 29:
                    if (i0 == i15) { block = 35; continue; }
                case 30:
                    if (i0 == i4) { block = 35; continue; }
                case 31:
                    if (i0 == i5) { block = 35; continue; }
                case 32:
                    if (i0 != i13) { block = 34; continue; }
                case 33:
                    block = 35; continue;
                case 34:
                    i0 = 0;
                    o0 = null;
                    i4 = 0;
                    o4 = null;
                    block = 36; continue;
                case 35:
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i3));
                case 36:
                    i1 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i2 = i7 + 1;
                    i3 = Float.floatToRawIntBits(((float[]) o12)[i2]);
                    ((api.android.graphics.Path) o10).rQuadTo(Float.intBitsToFloat(i4), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i9));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i8));
                    i1 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((float[]) o12)[i2]);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i1));
                    i3 = i0;
                    i2 = i4;
                    block = 28; continue;
                case 37:
                    if (i0 == i6) { block = 43; continue; }
                case 38:
                    if (i0 == i14) { block = 43; continue; }
                case 39:
                    i1 = 67;
                    if (i0 == i1) { block = 43; continue; }
                case 40:
                    i1 = 83;
                    if (i0 != i1) { block = 42; continue; }
                case 41:
                    block = 43; continue;
                case 42:
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    block = 44; continue;
                case 43:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i3));
                    i2 = i1;
                    i1 = i0;
                case 44:
                    i3 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i13 = i7 + 1;
                    i4 = Float.floatToRawIntBits(((float[]) o12)[i13]);
                    i14 = i7 + 2;
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i14]);
                    i15 = i7 + 3;
                    i6 = Float.floatToRawIntBits(((float[]) o12)[i15]);
                    o0 = arg1;
                    ((api.android.graphics.Path) o0).rCubicTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i9));
                    i1 = Float.floatToRawIntBits(((float[]) o12)[i13]);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i8));
                    i2 = Float.floatToRawIntBits(((float[]) o12)[i14]);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((float[]) o12)[i15]);
                case 45:
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i2));
                case 46:
                    i2 = i0;
                    i3 = i1;
                    block = 28; continue;
                case 47:
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i0));
                    i1 = i7 + 1;
                    i1 = Float.floatToRawIntBits(((float[]) o12)[i1]);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i1));
                    if (i7 <= 0) { block = 49; continue; }
                case 48:
                    ((api.android.graphics.Path) o10).rLineTo(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    block = 28; continue;
                case 49:
                    ((api.android.graphics.Path) o10).rMoveTo(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                case 50:
                    i24 = i7;
                    i21 = i8;
                    i20 = i9;
                    block = 94; continue;
                case 51:
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i1 = i7 + 1;
                    i4 = Float.floatToRawIntBits(((float[]) o12)[i1]);
                    ((api.android.graphics.Path) o10).rLineTo(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4));
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i1]);
                case 52:
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i0));
                    block = 28; continue;
                case 53:
                    if (i0 == i15) { block = 57; continue; }
                case 54:
                    if (i0 == i4) { block = 57; continue; }
                case 55:
                    if (i0 == i5) { block = 57; continue; }
                case 56:
                    if (i0 != i13) { block = 58; continue; }
                case 57:
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i22));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i2));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i22));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i3));
                case 58:
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i1 = i7 + 1;
                    i2 = Float.floatToRawIntBits(((float[]) o12)[i1]);
                    ((api.android.graphics.Path) o10).quadTo(Float.intBitsToFloat(i9), Float.intBitsToFloat(i8), Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i1 = Float.floatToRawIntBits(((float[]) o12)[i1]);
                    i24 = i7;
                    i3 = i8;
                    i2 = i9;
                    i9 = i0;
                    i8 = i1;
                    block = 94; continue;
                case 59:
                    if (i0 == i6) { block = 65; continue; }
                case 60:
                    if (i0 == i14) { block = 65; continue; }
                case 61:
                    i1 = 67;
                    if (i0 == i1) { block = 65; continue; }
                case 62:
                    i1 = 83;
                    if (i0 != i1) { block = 64; continue; }
                case 63:
                    block = 65; continue;
                case 64:
                    i2 = i8;
                    i1 = i9;
                    block = 66; continue;
                case 65:
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i22));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i2));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i22));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i3));
                    block = 64; continue;
                case 66:
                    i3 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i8 = i7 + 1;
                    i4 = Float.floatToRawIntBits(((float[]) o12)[i8]);
                    i9 = i7 + 2;
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i9]);
                    i13 = i7 + 3;
                    i6 = Float.floatToRawIntBits(((float[]) o12)[i13]);
                    o0 = arg1;
                    ((api.android.graphics.Path) o0).cubicTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i1 = Float.floatToRawIntBits(((float[]) o12)[i8]);
                    i9 = Float.floatToRawIntBits(((float[]) o12)[i9]);
                    i8 = Float.floatToRawIntBits(((float[]) o12)[i13]);
                    block = 46; continue;
                case 67:
                    i9 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i0 = i7 + 1;
                    i8 = Float.floatToRawIntBits(((float[]) o12)[i0]);
                    if (i7 <= 0) { block = 69; continue; }
                case 68:
                    ((api.android.graphics.Path) o10).lineTo(Float.intBitsToFloat(i9), Float.intBitsToFloat(i8));
                    block = 28; continue;
                case 69:
                    ((api.android.graphics.Path) o10).moveTo(Float.intBitsToFloat(i9), Float.intBitsToFloat(i8));
                    block = 50; continue;
                case 70:
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i1 = i7 + 1;
                    i4 = Float.floatToRawIntBits(((float[]) o12)[i1]);
                    ((api.android.graphics.Path) o10).lineTo(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4));
                    i9 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i8 = Float.floatToRawIntBits(((float[]) o12)[i1]);
                    block = 28; continue;
                case 71:
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.Path) o10).rLineTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    block = 52; continue;
                case 72:
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i1 = i7 + 1;
                    i2 = Float.floatToRawIntBits(((float[]) o12)[i1]);
                    i3 = i7 + 2;
                    i4 = Float.floatToRawIntBits(((float[]) o12)[i3]);
                    i5 = i7 + 3;
                    i6 = Float.floatToRawIntBits(((float[]) o12)[i5]);
                    ((api.android.graphics.Path) o10).rQuadTo(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2), Float.intBitsToFloat(i4), Float.intBitsToFloat(i6));
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i9));
                    i1 = Float.floatToRawIntBits(((float[]) o12)[i1]);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i8));
                    i2 = Float.floatToRawIntBits(((float[]) o12)[i3]);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((float[]) o12)[i5]);
                    block = 45; continue;
                case 73:
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.Path) o10).rLineTo(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i0));
                    block = 28; continue;
                case 74:
                    i1 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i0 = i7 + 1;
                    i2 = Float.floatToRawIntBits(((float[]) o12)[i0]);
                    i13 = i7 + 2;
                    i3 = Float.floatToRawIntBits(((float[]) o12)[i13]);
                    i14 = i7 + 3;
                    i4 = Float.floatToRawIntBits(((float[]) o12)[i14]);
                    i15 = i7 + 4;
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i15]);
                    i22 = i7 + 5;
                    i6 = Float.floatToRawIntBits(((float[]) o12)[i22]);
                    o0 = arg1;
                    ((api.android.graphics.Path) o0).rCubicTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i13]);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i9));
                    i1 = Float.floatToRawIntBits(((float[]) o12)[i14]);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i8));
                    i2 = Float.floatToRawIntBits(((float[]) o12)[i15]);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((float[]) o12)[i22]);
                    block = 45; continue;
                case 75:
                    i13 = i7 + 5;
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i13]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i9));
                    i14 = i7 + 6;
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i14]);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i8));
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i0 = i7 + 1;
                    i6 = Float.floatToRawIntBits(((float[]) o12)[i0]);
                    i0 = i7 + 2;
                    i15 = Float.floatToRawIntBits(((float[]) o12)[i0]);
                    i0 = i7 + 3;
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i0]);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 77; continue; }
                case 76:
                    i22 = 1;
                    block = 78; continue;
                case 77:
                    i22 = 0;
                    o22 = null;
                case 78:
                    i0 = i7 + 4;
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i0]);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 80; continue; }
                case 79:
                    i23 = 1;
                    block = 81; continue;
                case 80:
                    i23 = 0;
                    o23 = null;
                case 81:
                    o0 = arg1;
                    i1 = i9;
                    i2 = i8;
                    i24 = i7;
                    i7 = i15;
                    i15 = i8;
                    i8 = i22;
                    i11 = i9;
                    i9 = i23;
                    api.androidx.core.graphics.PathParser$PathDataNode.drawArc(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), i8, i9);
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i13]);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i14]);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) + Float.intBitsToFloat(i0));
                case 82:
                    i3 = i8;
                    i2 = i9;
                    block = 94; continue;
                case 83:
                    i24 = i7;
                    i11 = i9;
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i24]);
                    ((api.android.graphics.Path) o10).lineTo(Float.intBitsToFloat(i11), Float.intBitsToFloat(i0));
                    i8 = Float.floatToRawIntBits(((float[]) o12)[i24]);
                    block = 94; continue;
                case 84:
                    i24 = i7;
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i24]);
                    i7 = i24 + 1;
                    i1 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i2 = i24 + 2;
                    i3 = Float.floatToRawIntBits(((float[]) o12)[i2]);
                    i4 = i24 + 3;
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i4]);
                    ((api.android.graphics.Path) o10).quadTo(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i3), Float.intBitsToFloat(i5));
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i24]);
                    i1 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i9 = Float.floatToRawIntBits(((float[]) o12)[i2]);
                    i8 = Float.floatToRawIntBits(((float[]) o12)[i4]);
                    i2 = i0;
                    i3 = i1;
                    block = 94; continue;
                case 85:
                    i24 = i7;
                    i15 = i8;
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i24]);
                    ((api.android.graphics.Path) o10).lineTo(Float.intBitsToFloat(i0), Float.intBitsToFloat(i15));
                    i9 = Float.floatToRawIntBits(((float[]) o12)[i24]);
                    block = 94; continue;
                case 86:
                    i24 = i7;
                    i1 = Float.floatToRawIntBits(((float[]) o12)[i24]);
                    i7 = i24 + 1;
                    i2 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i7 = i24 + 2;
                    i3 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i8 = i24 + 3;
                    i4 = Float.floatToRawIntBits(((float[]) o12)[i8]);
                    i9 = i24 + 4;
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i9]);
                    i11 = i24 + 5;
                    i6 = Float.floatToRawIntBits(((float[]) o12)[i11]);
                    o0 = arg1;
                    ((api.android.graphics.Path) o0).cubicTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                    i9 = Float.floatToRawIntBits(((float[]) o12)[i9]);
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i11]);
                    i1 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i2 = Float.floatToRawIntBits(((float[]) o12)[i8]);
                    i8 = i0;
                    i3 = i2;
                    i2 = i1;
                    block = 94; continue;
                case 87:
                    i24 = i7;
                    i15 = i8;
                    i11 = i9;
                    i13 = i24 + 5;
                    i3 = Float.floatToRawIntBits(((float[]) o12)[i13]);
                    i14 = i24 + 6;
                    i4 = Float.floatToRawIntBits(((float[]) o12)[i14]);
                    i5 = Float.floatToRawIntBits(((float[]) o12)[i24]);
                    i7 = i24 + 1;
                    i6 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i7 = i24 + 2;
                    i7 = Float.floatToRawIntBits(((float[]) o12)[i7]);
                    i0 = i24 + 3;
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i0]);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 89; continue; }
                case 88:
                    i8 = 1;
                    block = 90; continue;
                case 89:
                    i8 = 0;
                    o8 = null;
                case 90:
                    i0 = i24 + 4;
                    i0 = Float.floatToRawIntBits(((float[]) o12)[i0]);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 92; continue; }
                case 91:
                    i9 = 1;
                    block = 93; continue;
                case 92:
                    i9 = 0;
                    o9 = null;
                case 93:
                    o0 = arg1;
                    i1 = i11;
                    i2 = i15;
                    api.androidx.core.graphics.PathParser$PathDataNode.drawArc(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), i8, i9);
                    i9 = Float.floatToRawIntBits(((float[]) o12)[i13]);
                    i8 = Float.floatToRawIntBits(((float[]) o12)[i14]);
                    block = 82; continue;
                case 94:
                    i7 = i24 + i19;
                    i0 = arg4;
                    i11 = i0;
                    i13 = 0;
                    o13 = null;
                    i14 = 1;
                    i15 = 2;
                    block = 9; continue;
                case 95:
                    i15 = i8;
                    i11 = i9;
                    i0 = i13;
                    ((float[]) arg2)[i0] = Float.intBitsToFloat(i11);
                    i0 = 1;
                    ((float[]) arg2)[i0] = Float.intBitsToFloat(i15);
                    i0 = 2;
                    ((float[]) arg2)[i0] = Float.intBitsToFloat(i2);
                    ((float[]) arg2)[i16] = Float.intBitsToFloat(i3);
                    ((float[]) arg2)[i17] = Float.intBitsToFloat(i20);
                    ((float[]) arg2)[i18] = Float.intBitsToFloat(i21);
                    return;
            }
        }
    }

    /** arcToBezier(Landroid/graphics/Path;DDDDDDDDD)V */
    public static void arcToBezier(Object arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10) throws Throwable {
        long bits1 = Double.doubleToRawLongBits(arg2);
        long bits2 = Double.doubleToRawLongBits(arg3);
        long bits3 = Double.doubleToRawLongBits(arg4);
        long bits4 = Double.doubleToRawLongBits(arg5);
        long bits5 = Double.doubleToRawLongBits(arg6);
        long bits6 = Double.doubleToRawLongBits(arg7);
        long bits7 = Double.doubleToRawLongBits(arg8);
        long bits8 = Double.doubleToRawLongBits(arg9);
        long bits9 = Double.doubleToRawLongBits(arg10);
        Object o13 = null, o14 = null, o23 = null, o42 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i13 = 0, i23 = 0, i41 = 0, i43 = 0, i44 = 0, i45 = 0, i46 = 0, i47 = 0, i48 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L, l23 = 0L, l25 = 0L, l27 = 0L, l29 = 0L, l31 = 0L, l33 = 0L, l35 = 0L, l37 = 0L, l39 = 0L, l42 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = bits3;
                    l2 = 4616189618054758400L;
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits9) * Double.longBitsToDouble(l2));
                    l6 = 4614256656552045848L;
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) / Double.longBitsToDouble(l6));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.abs(Double.longBitsToDouble(l4)));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l4)));
                    i4 = (int) Double.longBitsToDouble(l4);
                    l5 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(bits7)));
                    l7 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(bits7)));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(bits8)));
                    l11 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(bits8)));
                    l13 = Double.doubleToRawLongBits(-Double.longBitsToDouble(l0));
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l5));
                    l17 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l11));
                    l19 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits4) * Double.longBitsToDouble(l7));
                    l21 = Double.doubleToRawLongBits(Double.longBitsToDouble(l19) * Double.longBitsToDouble(l9));
                    l17 = Double.doubleToRawLongBits(Double.longBitsToDouble(l17) - Double.longBitsToDouble(l21));
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l7));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) * Double.longBitsToDouble(l13));
                    l21 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits4) * Double.longBitsToDouble(l5));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l21));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) + Double.longBitsToDouble(l9));
                    l9 = Double.doubleToRawLongBits((double) i4);
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits9) / Double.longBitsToDouble(l9));
                    i23 = 0;
                    o23 = null;
                    l25 = l11;
                    l27 = l17;
                    i2 = i23;
                    l11 = bits5;
                    l17 = bits6;
                    l23 = bits8;
                case 1:
                    if (i2 >= i4) { block = 3; continue; }
                case 2:
                    l31 = Double.doubleToRawLongBits(Double.longBitsToDouble(l23) + Double.longBitsToDouble(l9));
                    l33 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l31)));
                    l35 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l31)));
                    l37 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l5));
                    l37 = Double.doubleToRawLongBits(Double.longBitsToDouble(l37) * Double.longBitsToDouble(l35));
                    l37 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits1) + Double.longBitsToDouble(l37));
                    l39 = Double.doubleToRawLongBits(Double.longBitsToDouble(l19) * Double.longBitsToDouble(l33));
                    i41 = i4;
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l37) - Double.longBitsToDouble(l39));
                    l37 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l7));
                    l37 = Double.doubleToRawLongBits(Double.longBitsToDouble(l37) * Double.longBitsToDouble(l35));
                    l37 = Double.doubleToRawLongBits(Double.longBitsToDouble(bits2) + Double.longBitsToDouble(l37));
                    l39 = Double.doubleToRawLongBits(Double.longBitsToDouble(l21) * Double.longBitsToDouble(l33));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l37) + Double.longBitsToDouble(l39));
                    l37 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) * Double.longBitsToDouble(l33));
                    l39 = Double.doubleToRawLongBits(Double.longBitsToDouble(l19) * Double.longBitsToDouble(l35));
                    l37 = Double.doubleToRawLongBits(Double.longBitsToDouble(l37) - Double.longBitsToDouble(l39));
                    l33 = Double.doubleToRawLongBits(Double.longBitsToDouble(l33) * Double.longBitsToDouble(l13));
                    l35 = Double.doubleToRawLongBits(Double.longBitsToDouble(l35) * Double.longBitsToDouble(l21));
                    l33 = Double.doubleToRawLongBits(Double.longBitsToDouble(l33) + Double.longBitsToDouble(l35));
                    l23 = Double.doubleToRawLongBits(Double.longBitsToDouble(l31) - Double.longBitsToDouble(l23));
                    l35 = 4611686018427387904L;
                    l35 = Double.doubleToRawLongBits(Double.longBitsToDouble(l23) / Double.longBitsToDouble(l35));
                    l35 = Double.doubleToRawLongBits(api.java.lang.Math.tan(Double.longBitsToDouble(l35)));
                    l23 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l23)));
                    l39 = 4613937818241073152L;
                    l42 = Double.doubleToRawLongBits(Double.longBitsToDouble(l35) * Double.longBitsToDouble(l39));
                    l42 = Double.doubleToRawLongBits(Double.longBitsToDouble(l42) * Double.longBitsToDouble(l35));
                    l29 = 4616189618054758400L;
                    l42 = Double.doubleToRawLongBits(Double.longBitsToDouble(l42) + Double.longBitsToDouble(l29));
                    l35 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l42)));
                    l42 = 4607182418800017408L;
                    l35 = Double.doubleToRawLongBits(Double.longBitsToDouble(l35) - Double.longBitsToDouble(l42));
                    l23 = Double.doubleToRawLongBits(Double.longBitsToDouble(l23) * Double.longBitsToDouble(l35));
                    l23 = Double.doubleToRawLongBits(Double.longBitsToDouble(l23) / Double.longBitsToDouble(l39));
                    l27 = Double.doubleToRawLongBits(Double.longBitsToDouble(l27) * Double.longBitsToDouble(l23));
                    l11 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) + Double.longBitsToDouble(l27));
                    l25 = Double.doubleToRawLongBits(Double.longBitsToDouble(l25) * Double.longBitsToDouble(l23));
                    l27 = l5;
                    l5 = Double.doubleToRawLongBits(Double.longBitsToDouble(l17) + Double.longBitsToDouble(l25));
                    l17 = Double.doubleToRawLongBits(Double.longBitsToDouble(l23) * Double.longBitsToDouble(l37));
                    bits7 = l7;
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) - Double.longBitsToDouble(l17));
                    l23 = Double.doubleToRawLongBits(Double.longBitsToDouble(l23) * Double.longBitsToDouble(l33));
                    bits4 = l9;
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l23));
                    l17 = l13;
                    i13 = 0;
                    o13 = null;
                    o14 = arg1;
                    ((api.android.graphics.Path) o14).rLineTo(Float.intBitsToFloat(i13), Float.intBitsToFloat(i13));
                    i11 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l11));
                    i5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l5));
                    i6 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l7));
                    i7 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                    i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l3));
                    i9 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l0));
                    o42 = arg1;
                    i43 = i11;
                    i44 = i5;
                    i45 = i6;
                    i46 = i7;
                    i47 = i8;
                    i48 = i9;
                    ((api.android.graphics.Path) o42).cubicTo(Float.intBitsToFloat(i43), Float.intBitsToFloat(i44), Float.intBitsToFloat(i45), Float.intBitsToFloat(i46), Float.intBitsToFloat(i47), Float.intBitsToFloat(i48));
                    i2 = i2 + 1;
                    l9 = bits4;
                    l7 = bits7;
                    l11 = l3;
                    l13 = l17;
                    l5 = l27;
                    l23 = l31;
                    l25 = l33;
                    l27 = l37;
                    i4 = i41;
                    l17 = l0;
                    l0 = bits3;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** drawArc(Landroid/graphics/Path;FFFFFFFZZ)V */
    public static void drawArc(Object arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, int arg9, int arg10) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        int bits5 = Float.floatToRawIntBits(arg6);
        int bits6 = Float.floatToRawIntBits(arg7);
        int bits7 = Float.floatToRawIntBits(arg8);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i12 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l4 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L, l21 = 0L, l23 = 0L, l25 = 0L, l27 = 0L, l29 = 0L, l31 = 0L, l33 = 0L, l35 = 0L, l37 = 0L, l39 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i1 = bits1;
                    i3 = bits3;
                    i0 = bits5;
                    i2 = bits6;
                    i7 = bits7;
                    i9 = arg10;
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                    l19 = Double.doubleToRawLongBits(api.java.lang.Math.toRadians(Double.longBitsToDouble(l4)));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(l19)));
                    l10 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l19)));
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l4));
                    i6 = bits2;
                    l17 = l13;
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i6));
                    l21 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l10));
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) + Double.longBitsToDouble(l21));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l15 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) / Double.longBitsToDouble(l6));
                    i8 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l10));
                    l21 = Double.doubleToRawLongBits(Double.longBitsToDouble(l13) * Double.longBitsToDouble(l4));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) + Double.longBitsToDouble(l21));
                    l21 = l13;
                    l13 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) / Double.longBitsToDouble(l13));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l4));
                    i12 = bits4;
                    l23 = l8;
                    l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i12));
                    l25 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l10));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) + Double.longBitsToDouble(l25));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l6));
                    i12 = Float.floatToRawIntBits(-Float.intBitsToFloat(i3));
                    l25 = l6;
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i12));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) * Double.longBitsToDouble(l10));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l4));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) + Double.longBitsToDouble(l8));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) / Double.longBitsToDouble(l13));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) - Double.longBitsToDouble(l1));
                    l27 = Double.doubleToRawLongBits(Double.longBitsToDouble(l23) - Double.longBitsToDouble(l6));
                    l29 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) + Double.longBitsToDouble(l1));
                    l31 = 4611686018427387904L;
                    l29 = Double.doubleToRawLongBits(Double.longBitsToDouble(l29) / Double.longBitsToDouble(l31));
                    l33 = Double.doubleToRawLongBits(Double.longBitsToDouble(l23) + Double.longBitsToDouble(l6));
                    l33 = Double.doubleToRawLongBits(Double.longBitsToDouble(l33) / Double.longBitsToDouble(l31));
                    l31 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l8));
                    l35 = Double.doubleToRawLongBits(Double.longBitsToDouble(l27) * Double.longBitsToDouble(l27));
                    l37 = l10;
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l31) + Double.longBitsToDouble(l35));
                    l31 = 0L;
                    i12 = bridge.Runtime.cmpl(Double.longBitsToDouble(l10), Double.longBitsToDouble(l31));
                    o3 = "PathParser";
                    if (i12 != 0) { block = 2; continue; }
                case 1:
                    o0 = " Points are coincident";
                    api.io.sentry.android.core.w0.f(o3, o0);
                    return;
                case 2:
                    l35 = 4607182418800017408L;
                    l35 = Double.doubleToRawLongBits(Double.longBitsToDouble(l35) / Double.longBitsToDouble(l10));
                    l39 = 4598175219545276416L;
                    l35 = Double.doubleToRawLongBits(Double.longBitsToDouble(l35) - Double.longBitsToDouble(l39));
                    i12 = bridge.Runtime.cmpg(Double.longBitsToDouble(l35), Double.longBitsToDouble(l31));
                    if (i12 >= 0) { block = 4; continue; }
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Points are too far apart ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(Double.longBitsToDouble(l10));
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.io.sentry.android.core.w0.f(o3, o1);
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l10)));
                    l3 = 4611685973391391630L;
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l3));
                    i1 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(bits6) * Float.intBitsToFloat(i1));
                    o0 = arg1;
                    i1 = bits1;
                    i2 = bits2;
                    i3 = bits3;
                    i4 = bits4;
                    i7 = bits7;
                    i8 = arg9;
                    i9 = arg10;
                    api.androidx.core.graphics.PathParser$PathDataNode.drawArc(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), i8, i9);
                    return;
                case 4:
                    l10 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l35)));
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l8) * Double.longBitsToDouble(l10));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) * Double.longBitsToDouble(l27));
                    i0 = arg9;
                    i3 = arg10;
                    if (i0 != i3) { block = 6; continue; }
                case 5:
                    l29 = Double.doubleToRawLongBits(Double.longBitsToDouble(l29) - Double.longBitsToDouble(l10));
                    l33 = Double.doubleToRawLongBits(Double.longBitsToDouble(l33) + Double.longBitsToDouble(l8));
                    block = 7; continue;
                case 6:
                    l29 = Double.doubleToRawLongBits(Double.longBitsToDouble(l29) + Double.longBitsToDouble(l10));
                    l33 = Double.doubleToRawLongBits(Double.longBitsToDouble(l33) - Double.longBitsToDouble(l8));
                case 7:
                    l8 = Double.doubleToRawLongBits(Double.longBitsToDouble(l23) - Double.longBitsToDouble(l33));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l15) - Double.longBitsToDouble(l29));
                    l23 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l8), Double.longBitsToDouble(l10)));
                    l6 = Double.doubleToRawLongBits(Double.longBitsToDouble(l6) - Double.longBitsToDouble(l33));
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) - Double.longBitsToDouble(l29));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.atan2(Double.longBitsToDouble(l6), Double.longBitsToDouble(l1)));
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l23));
                    i2 = bridge.Runtime.cmpl(Double.longBitsToDouble(l0), Double.longBitsToDouble(l31));
                    if (i2 < 0) { block = 9; continue; }
                case 8:
                    i6 = 1;
                    block = 10; continue;
                case 9:
                    i6 = 0;
                    o6 = null;
                case 10:
                    if (i3 == i6) { block = 14; continue; }
                case 11:
                    l6 = 4618760256179416344L;
                    if (i2 <= 0) { block = 13; continue; }
                case 12:
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(l6));
                    block = 14; continue;
                case 13:
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) + Double.longBitsToDouble(l6));
                case 14:
                    l29 = Double.doubleToRawLongBits(Double.longBitsToDouble(l29) * Double.longBitsToDouble(l25));
                    l33 = Double.doubleToRawLongBits(Double.longBitsToDouble(l33) * Double.longBitsToDouble(l13));
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l29) * Double.longBitsToDouble(l4));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l33) * Double.longBitsToDouble(l37));
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) - Double.longBitsToDouble(l10));
                    l2 = l25;
                    l29 = Double.doubleToRawLongBits(Double.longBitsToDouble(l29) * Double.longBitsToDouble(l37));
                    l33 = Double.doubleToRawLongBits(Double.longBitsToDouble(l33) * Double.longBitsToDouble(l4));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l29) + Double.longBitsToDouble(l33));
                    o6 = arg1;
                    l11 = l2;
                    l2 = l17;
                    l4 = l21;
                    l15 = l2;
                    l17 = l4;
                    l21 = l23;
                    l23 = l0;
                    api.androidx.core.graphics.PathParser$PathDataNode.arcToBezier(o6, Double.longBitsToDouble(l7), Double.longBitsToDouble(l9), Double.longBitsToDouble(l11), Double.longBitsToDouble(l13), Double.longBitsToDouble(l15), Double.longBitsToDouble(l17), Double.longBitsToDouble(l19), Double.longBitsToDouble(l21), Double.longBitsToDouble(l23));
                    return;
            }
        }
    }

    /** nodesToPath([Landroidx/core/graphics/PathParser$PathDataNode;Landroid/graphics/Path;)V */
    public static void nodesToPath(Object arg1, Object arg2) throws Throwable {
        api.androidx.core.graphics.PathParser.nodesToPath(arg1, arg2);
        return;
    }

    /** getParams()[F */
    public static Object getParams(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.PathParser$PathDataNode) self).mParams;
        return o0;
    }

    /** getType()C */
    public static int getType(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.core.graphics.PathParser$PathDataNode) self).mType;
        return i0;
    }

    /** interpolatePathDataNode(Landroidx/core/graphics/PathParser$PathDataNode;Landroidx/core/graphics/PathParser$PathDataNode;F)V */
    public static void interpolatePathDataNode(Object self, Object arg1, Object arg2, float arg3) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.PathParser$PathDataNode) arg1).mType;
                    ((api.androidx.core.graphics.PathParser$PathDataNode) self).mType = i0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.core.graphics.PathParser$PathDataNode) arg1).mParams;
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i0 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.core.graphics.PathParser$PathDataNode) self).mParams;
                    i1 = Float.floatToRawIntBits(((float[]) o1)[i0]);
                    i3 = 0x3f800000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(bits3));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.core.graphics.PathParser$PathDataNode) arg2).mParams;
                    i3 = Float.floatToRawIntBits(((float[]) o3)[i0]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(bits3));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i3));
                    ((float[]) o2)[i0] = Float.intBitsToFloat(i1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
