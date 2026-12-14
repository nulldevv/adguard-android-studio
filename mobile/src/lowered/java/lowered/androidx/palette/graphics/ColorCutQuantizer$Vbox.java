package lowered.androidx.palette.graphics;

/** androidx.palette.graphics.ColorCutQuantizer$Vbox */
public final class ColorCutQuantizer$Vbox {
    public int mLowerIndex;
    public int mMaxBlue;
    public int mMaxGreen;
    public int mMaxRed;
    public int mMinBlue;
    public int mMinGreen;
    public int mMinRed;
    public int mPopulation;
    public int mUpperIndex;
    /** Landroidx/palette/graphics/ColorCutQuantizer; */
    public Object this$0;

    /** <init>(Landroidx/palette/graphics/ColorCutQuantizer;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mLowerIndex = arg2;
        ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mUpperIndex = arg3;
        ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).fitBox();
        return;
    }

    /** canSplit()Z */
    public static int canSplit(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).getColorCount();
                    i1 = 1;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return i1;
            }
        }
    }

    /** findSplitPoint()I */
    public static int findSplitPoint(Object self) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).getLongestColorDimension();
                    o1 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).this$0;
                    o2 = ((api.androidx.palette.graphics.ColorCutQuantizer) o1).mColors;
                    o1 = ((api.androidx.palette.graphics.ColorCutQuantizer) o1).mHistogram;
                    i3 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mLowerIndex;
                    i4 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mUpperIndex;
                    api.androidx.palette.graphics.ColorCutQuantizer.modifySignificantOctet(o2, i0, i3, i4);
                    i3 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mLowerIndex;
                    i4 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mUpperIndex;
                    i4 = i4 + 1;
                    api.java.util.Arrays.sort(o2, i3, i4);
                    i3 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mLowerIndex;
                    i4 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mUpperIndex;
                    api.androidx.palette.graphics.ColorCutQuantizer.modifySignificantOctet(o2, i0, i3, i4);
                    i0 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mPopulation;
                    i0 = i0 / 2;
                    i3 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mLowerIndex;
                    i4 = 0;
                    o4 = null;
                case 1:
                    i5 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mUpperIndex;
                    if (i3 > i5) { block = 5; continue; }
                case 2:
                    i6 = ((int[]) o2)[i3];
                    i6 = ((int[]) o1)[i6];
                    i4 = i4 + i6;
                    if (i4 < i0) { block = 4; continue; }
                case 3:
                    i5 = i5 + -1;
                    i0 = api.java.lang.Math.min(i5, i3);
                    return i0;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    i0 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mLowerIndex;
                    return i0;
            }
        }
    }

    /** fitBox()V */
    public static void fitBox(Object self) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).this$0;
                    o1 = ((api.androidx.palette.graphics.ColorCutQuantizer) o0).mColors;
                    o0 = ((api.androidx.palette.graphics.ColorCutQuantizer) o0).mHistogram;
                    i2 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mLowerIndex;
                    i3 = 0x7fffffff;
                    i4 = -2147483648;
                    i5 = 0;
                    o5 = null;
                    i6 = i4;
                    i7 = i6;
                    i8 = i7;
                    i9 = i5;
                    i4 = i3;
                    i5 = i4;
                case 1:
                    i10 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mUpperIndex;
                    if (i2 > i10) { block = 15; continue; }
                case 2:
                    i10 = ((int[]) o1)[i2];
                    i11 = ((int[]) o0)[i10];
                    i9 = i9 + i11;
                    i11 = api.androidx.palette.graphics.ColorCutQuantizer.quantizedRed(i10);
                    i12 = api.androidx.palette.graphics.ColorCutQuantizer.quantizedGreen(i10);
                    i10 = api.androidx.palette.graphics.ColorCutQuantizer.quantizedBlue(i10);
                    if (i11 <= i6) { block = 4; continue; }
                case 3:
                    i6 = i11;
                case 4:
                    if (i11 >= i3) { block = 6; continue; }
                case 5:
                    i3 = i11;
                case 6:
                    if (i12 <= i7) { block = 8; continue; }
                case 7:
                    i7 = i12;
                case 8:
                    if (i12 >= i4) { block = 10; continue; }
                case 9:
                    i4 = i12;
                case 10:
                    if (i10 <= i8) { block = 12; continue; }
                case 11:
                    i8 = i10;
                case 12:
                    if (i10 >= i5) { block = 14; continue; }
                case 13:
                    i5 = i10;
                case 14:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 15:
                    ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMinRed = i3;
                    ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMaxRed = i6;
                    ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMinGreen = i4;
                    ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMaxGreen = i7;
                    ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMinBlue = i5;
                    ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMaxBlue = i8;
                    ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mPopulation = i9;
                    return;
            }
        }
    }

    /** getAverageColor()Landroidx/palette/graphics/Palette$Swatch; */
    public static Object getAverageColor(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).this$0;
                    o1 = ((api.androidx.palette.graphics.ColorCutQuantizer) o0).mColors;
                    o0 = ((api.androidx.palette.graphics.ColorCutQuantizer) o0).mHistogram;
                    i2 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mLowerIndex;
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                    i5 = i4;
                    i6 = i5;
                case 1:
                    i7 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mUpperIndex;
                    if (i2 > i7) { block = 3; continue; }
                case 2:
                    i7 = ((int[]) o1)[i2];
                    i8 = ((int[]) o0)[i7];
                    i4 = i4 + i8;
                    i9 = api.androidx.palette.graphics.ColorCutQuantizer.quantizedRed(i7);
                    i9 = i9 * i8;
                    i3 = i3 + i9;
                    i9 = api.androidx.palette.graphics.ColorCutQuantizer.quantizedGreen(i7);
                    i9 = i9 * i8;
                    i5 = i5 + i9;
                    i7 = api.androidx.palette.graphics.ColorCutQuantizer.quantizedBlue(i7);
                    i8 = i8 * i7;
                    i6 = i6 + i8;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    i0 = Float.floatToRawIntBits((float) i3);
                    i1 = Float.floatToRawIntBits((float) i4);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits((float) i5);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i1));
                    i2 = api.java.lang.Math.round(Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits((float) i6);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i1));
                    i1 = api.java.lang.Math.round(Float.intBitsToFloat(i3));
                    o3 = api.androidx.palette.graphics.Palette$Swatch.$allocate();
                    i0 = api.androidx.palette.graphics.ColorCutQuantizer.approximateToRgb888(i0, i2, i1);
                    ((api.androidx.palette.graphics.Palette$Swatch) o3).$init(i0, i4);
                    return o3;
            }
        }
    }

    /** getColorCount()I */
    public static int getColorCount(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mUpperIndex;
        i0 = i0 + 1;
        i1 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mLowerIndex;
        i0 = i0 - i1;
        return i0;
    }

    /** getLongestColorDimension()I */
    public static int getLongestColorDimension(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMaxRed;
                    i1 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMinRed;
                    i0 = i0 - i1;
                    i1 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMaxGreen;
                    i2 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMinGreen;
                    i1 = i1 - i2;
                    i2 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMaxBlue;
                    i3 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMinBlue;
                    i2 = i2 - i3;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    if (i0 < i2) { block = 3; continue; }
                case 2:
                    i0 = -3;
                    return i0;
                case 3:
                    if (i1 < i0) { block = 6; continue; }
                case 4:
                    if (i1 < i2) { block = 6; continue; }
                case 5:
                    i0 = -2;
                    return i0;
                case 6:
                    i0 = -1;
                    return i0;
            }
        }
    }

    /** getVolume()I */
    public static int getVolume(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMaxRed;
        i1 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMinRed;
        i0 = i0 - i1;
        i0 = i0 + 1;
        i1 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMaxGreen;
        i2 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMinGreen;
        i1 = i1 - i2;
        i1 = i1 + 1;
        i0 = i0 * i1;
        i1 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMaxBlue;
        i2 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mMinBlue;
        i1 = i1 - i2;
        i1 = i1 + 1;
        i0 = i0 * i1;
        return i0;
    }

    /** splitBox()Landroidx/palette/graphics/ColorCutQuantizer$Vbox; */
    public static Object splitBox(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).canSplit();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).findSplitPoint();
                    o1 = api.androidx.palette.graphics.ColorCutQuantizer$Vbox.$allocate();
                    o2 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).this$0;
                    i3 = i0 + 1;
                    i4 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mUpperIndex;
                    ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) o1).$init(o2, i3, i4);
                    ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).mUpperIndex = i0;
                    ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) self).fitBox();
                    return o1;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Can not split a box with only 1 color";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
