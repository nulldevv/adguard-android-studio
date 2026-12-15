package lowered.androidx.core.graphics;

/** BitmapCompat.java (androidx.core.graphics.BitmapCompat) */
public final class BitmapCompat {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createScaledBitmap(Landroid/graphics/Bitmap;IILandroid/graphics/Rect;Z)Landroid/graphics/Bitmap; */
    public static Object createScaledBitmap(Object arg1, int arg2, int arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o17 = null, o18 = null, o19 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        long l9 = 0L, l10 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg2;
                    i2 = arg3;
                    o3 = arg4;
                    if (i1 <= 0) { block = 103; continue; }
                case 1:
                    if (i2 <= 0) { block = 103; continue; }
                case 2:
                    if (o3 == null) { block = 10; continue; }
                case 3:
                    i4 = ((api.android.graphics.Rect) arg4).isEmpty();
                    if (i4 != 0) { block = 9; continue; }
                case 4:
                    i4 = ((api.android.graphics.Rect) o3).left;
                    if (i4 < 0) { block = 9; continue; }
                case 5:
                    i4 = ((api.android.graphics.Rect) o3).right;
                    i5 = ((api.android.graphics.Bitmap) arg1).getWidth();
                    if (i4 > i5) { block = 9; continue; }
                case 6:
                    i4 = ((api.android.graphics.Rect) o3).top;
                    if (i4 < 0) { block = 9; continue; }
                case 7:
                    i4 = ((api.android.graphics.Rect) o3).bottom;
                    i5 = ((api.android.graphics.Bitmap) arg1).getHeight();
                    if (i4 > i5) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "srcRect must be contained by srcBm!";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 10:
                    i4 = api.android.os.Build$VERSION.SDK_INT;
                    o5 = api.androidx.core.graphics.BitmapCompat$Api27Impl.copyBitmapIfHardware(arg1);
                    if (o3 == null) { block = 12; continue; }
                case 11:
                    i6 = ((api.android.graphics.Rect) arg4).width();
                    block = 13; continue;
                case 12:
                    i6 = ((api.android.graphics.Bitmap) arg1).getWidth();
                case 13:
                    if (o3 == null) { block = 15; continue; }
                case 14:
                    i7 = ((api.android.graphics.Rect) arg4).height();
                    block = 16; continue;
                case 15:
                    i7 = ((api.android.graphics.Bitmap) arg1).getHeight();
                case 16:
                    i8 = Float.floatToRawIntBits((float) i1);
                    i9 = Float.floatToRawIntBits((float) i6);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i9));
                    i9 = Float.floatToRawIntBits((float) i2);
                    i10 = Float.floatToRawIntBits((float) i7);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i10));
                    if (o3 == null) { block = 18; continue; }
                case 17:
                    i11 = ((api.android.graphics.Rect) o3).left;
                    block = 19; continue;
                case 18:
                    i11 = 0;
                    o11 = null;
                case 19:
                    if (o3 == null) { block = 21; continue; }
                case 20:
                    i3 = ((api.android.graphics.Rect) o3).top;
                    block = 22; continue;
                case 21:
                    i3 = 0;
                    o3 = null;
                case 22:
                    i12 = 1;
                    if (i11 != 0) { block = 30; continue; }
                case 23:
                    if (i3 != 0) { block = 30; continue; }
                case 24:
                    i13 = ((api.android.graphics.Bitmap) arg1).getWidth();
                    if (i1 != i13) { block = 30; continue; }
                case 25:
                    i13 = ((api.android.graphics.Bitmap) arg1).getHeight();
                    if (i2 != i13) { block = 30; continue; }
                case 26:
                    i1 = ((api.android.graphics.Bitmap) arg1).isMutable();
                    if (i1 == 0) { block = 29; continue; }
                case 27:
                    if (o0 != o5) { block = 29; continue; }
                case 28:
                    o1 = ((api.android.graphics.Bitmap) arg1).getConfig();
                    o0 = ((api.android.graphics.Bitmap) o0).copy(o1, i12);
                    return o0;
                case 29:
                    return o5;
                case 30:
                    o13 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o13).$init(i12);
                    ((api.android.graphics.Paint) o13).setFilterBitmap(i12);
                    i14 = 29;
                    if (i4 < i14) { block = 32; continue; }
                case 31:
                    api.androidx.core.graphics.BitmapCompat$Api29Impl.setPaintBlendMode(o13);
                    block = 33; continue;
                case 32:
                    o4 = api.android.graphics.PorterDuffXfermode.$allocate();
                    o14 = api.android.graphics.PorterDuff$Mode.SRC;
                    ((api.android.graphics.PorterDuffXfermode) o4).$init(o14);
                    ((api.android.graphics.Paint) o13).setXfermode(o4);
                case 33:
                    if (i6 != i1) { block = 36; continue; }
                case 34:
                    if (i7 != i2) { block = 36; continue; }
                case 35:
                    o0 = ((api.android.graphics.Bitmap) o5).getConfig();
                    o0 = api.android.graphics.Bitmap.createBitmap(i1, i2, o0);
                    o1 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o1).$init(o0);
                    i2 = -i11;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = -i3;
                    i3 = Float.floatToRawIntBits((float) i3);
                    ((api.android.graphics.Canvas) o1).drawBitmap(o5, Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), o13);
                    return o0;
                case 36:
                    l14 = 4611686018427387904L;
                    l14 = Double.doubleToRawLongBits(api.java.lang.Math.log(Double.longBitsToDouble(l14)));
                    i4 = 0x3f800000;
                    i16 = bridge.Runtime.cmpl(Float.intBitsToFloat(i8), Float.intBitsToFloat(i4));
                    if (i16 <= 0) { block = 39; continue; }
                case 37:
                    i17 = i11;
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    l10 = Double.doubleToRawLongBits(api.java.lang.Math.log(Double.longBitsToDouble(l10)));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) / Double.longBitsToDouble(l14));
                    l10 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l10)));
                case 38:
                    i8 = (int) Double.longBitsToDouble(l10);
                    block = 40; continue;
                case 39:
                    i17 = i11;
                    l10 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                    l10 = Double.doubleToRawLongBits(api.java.lang.Math.log(Double.longBitsToDouble(l10)));
                    l10 = Double.doubleToRawLongBits(Double.longBitsToDouble(l10) / Double.longBitsToDouble(l14));
                    l10 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l10)));
                    block = 38; continue;
                case 40:
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i9), Float.intBitsToFloat(i4));
                    if (i4 <= 0) { block = 43; continue; }
                case 41:
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.log(Double.longBitsToDouble(l9)));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l14));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l9)));
                case 42:
                    i4 = (int) Double.longBitsToDouble(l9);
                    block = 44; continue;
                case 43:
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.log(Double.longBitsToDouble(l9)));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) / Double.longBitsToDouble(l14));
                    l9 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l9)));
                    block = 42; continue;
                case 44:
                    if (arg5 == 0) { block = 53; continue; }
                case 45:
                    i9 = api.androidx.core.graphics.BitmapCompat$Api27Impl.isAlreadyF16AndLinear(arg1);
                    if (i9 != 0) { block = 53; continue; }
                case 46:
                    if (i8 <= 0) { block = 48; continue; }
                case 47:
                    i9 = api.androidx.core.graphics.BitmapCompat.sizeAtStep(i6, i1, i12, i8);
                    block = 49; continue;
                case 48:
                    i9 = i6;
                case 49:
                    if (i4 <= 0) { block = 51; continue; }
                case 50:
                    i10 = api.androidx.core.graphics.BitmapCompat.sizeAtStep(i7, i2, i12, i4);
                    block = 52; continue;
                case 51:
                    i10 = i7;
                case 52:
                    o9 = api.androidx.core.graphics.BitmapCompat$Api27Impl.createBitmapWithSourceColorspace(i9, i10, o0, i12);
                    o10 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o10).$init(o9);
                    i11 = i17;
                    i11 = -i11;
                    i11 = Float.floatToRawIntBits((float) i11);
                    i3 = -i3;
                    i3 = Float.floatToRawIntBits((float) i3);
                    ((api.android.graphics.Canvas) o10).drawBitmap(o5, Float.intBitsToFloat(i11), Float.intBitsToFloat(i3), o13);
                    i10 = i12;
                    i3 = 0;
                    o3 = null;
                    i11 = 0;
                    o11 = null;
                    o19 = o9;
                    o9 = o5;
                    o5 = o19;
                    block = 54; continue;
                case 53:
                    i11 = i17;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                case 54:
                    o14 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o14).$init(i11, i3, i6, i7);
                    o3 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o3).$init();
                    i15 = i4;
                    i11 = i8;
                case 55:
                    if (i11 != 0) { block = 62; continue; }
                case 56:
                    if (i15 == 0) { block = 58; continue; }
                case 57:
                    block = 62; continue;
                case 58:
                    if (o9 == o0) { block = 61; continue; }
                case 59:
                    if (o9 == null) { block = 61; continue; }
                case 60:
                    ((api.android.graphics.Bitmap) o9).recycle();
                case 61:
                    return o5;
                case 62:
                    if (i11 >= 0) { block = 64; continue; }
                case 63:
                    i11 = i11 + 1;
                    block = 66; continue;
                case 64:
                    if (i11 <= 0) { block = 66; continue; }
                case 65:
                    i11 = i11 + -1;
                case 66:
                    if (i15 >= 0) { block = 68; continue; }
                case 67:
                    i15 = i15 + 1;
                    block = 70; continue;
                case 68:
                    if (i15 <= 0) { block = 70; continue; }
                case 69:
                    i15 = i15 + -1;
                case 70:
                    i12 = api.androidx.core.graphics.BitmapCompat.sizeAtStep(i6, i1, i11, i8);
                    o17 = o5;
                    i5 = api.androidx.core.graphics.BitmapCompat.sizeAtStep(i7, i2, i15, i4);
                    o18 = o13;
                    i13 = 0;
                    o13 = null;
                    ((api.android.graphics.Rect) o3).set(i13, i13, i12, i5);
                    if (i11 != 0) { block = 73; continue; }
                case 71:
                    if (i15 != 0) { block = 73; continue; }
                case 72:
                    i5 = 1;
                    block = 74; continue;
                case 73:
                    i5 = i13;
                case 74:
                    if (o9 == null) { block = 78; continue; }
                case 75:
                    i12 = ((api.android.graphics.Bitmap) o9).getWidth();
                    if (i12 != i1) { block = 78; continue; }
                case 76:
                    i12 = ((api.android.graphics.Bitmap) o9).getHeight();
                    if (i12 != i2) { block = 78; continue; }
                case 77:
                    i12 = 1;
                    block = 79; continue;
                case 78:
                    i12 = i13;
                case 79:
                    if (o9 == null) { block = 88; continue; }
                case 80:
                    if (o9 == o0) { block = 88; continue; }
                case 81:
                    if (arg5 == 0) { block = 83; continue; }
                case 82:
                    i16 = api.androidx.core.graphics.BitmapCompat$Api27Impl.isAlreadyF16AndLinear(o9);
                    if (i16 == 0) { block = 88; continue; }
                case 83:
                    if (i5 == 0) { block = 87; continue; }
                case 84:
                    if (i12 == 0) { block = 88; continue; }
                case 85:
                    if (i10 == 0) { block = 87; continue; }
                case 86:
                    block = 88; continue;
                case 87:
                    o5 = o9;
                    block = 102; continue;
                case 88:
                    if (o9 == o0) { block = 91; continue; }
                case 89:
                    if (o9 == null) { block = 91; continue; }
                case 90:
                    ((api.android.graphics.Bitmap) o9).recycle();
                case 91:
                    if (i11 <= 0) { block = 93; continue; }
                case 92:
                    i9 = i10;
                    block = 94; continue;
                case 93:
                    i9 = i11;
                case 94:
                    i9 = api.androidx.core.graphics.BitmapCompat.sizeAtStep(i6, i1, i9, i8);
                    if (i15 <= 0) { block = 96; continue; }
                case 95:
                    i12 = i10;
                    block = 97; continue;
                case 96:
                    i12 = i15;
                case 97:
                    i12 = api.androidx.core.graphics.BitmapCompat.sizeAtStep(i7, i2, i12, i4);
                    if (arg5 == 0) { block = 100; continue; }
                case 98:
                    if (i5 != 0) { block = 100; continue; }
                case 99:
                    i5 = 1;
                    block = 101; continue;
                case 100:
                    i5 = i13;
                case 101:
                    o5 = api.androidx.core.graphics.BitmapCompat$Api27Impl.createBitmapWithSourceColorspace(i9, i12, o0, i5);
                case 102:
                    o9 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o9).$init(o5);
                    o13 = o17;
                    o12 = o18;
                    ((api.android.graphics.Canvas) o9).drawBitmap(o13, o14, o3, o12);
                    ((api.android.graphics.Rect) o14).set(o3);
                    o9 = o13;
                    o13 = o12;
                    i12 = 1;
                    block = 55; continue;
                case 103:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "dstW and dstH must be > 0!";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getAllocationByteCount(Landroid/graphics/Bitmap;)I */
    public static int getAllocationByteCount(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.graphics.Bitmap) arg1).getAllocationByteCount();
        return iA0;
    }

    /** hasMipMap(Landroid/graphics/Bitmap;)Z */
    public static int hasMipMap(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.graphics.Bitmap) arg1).hasMipMap();
        return iA0;
    }

    /** setHasMipMap(Landroid/graphics/Bitmap;Z)V */
    public static void setHasMipMap(Object arg1, int arg2) throws Throwable {
        ((api.android.graphics.Bitmap) arg1).setHasMipMap(arg2);
        return;
    }

    /** sizeAtStep(IIII)I */
    public static int sizeAtStep(int arg1, int arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    i0 = 1;
                    if (arg3 <= 0) { block = 4; continue; }
                case 3:
                    arg4 = arg4 - arg3;
                    arg2 = i0 << arg4;
                    arg1 = arg1 * arg2;
                    return arg1;
                case 4:
                    arg1 = -arg3;
                    arg1 = arg1 - i0;
                    arg1 = arg2 << arg1;
                    return arg1;
            }
        }
    }
}
