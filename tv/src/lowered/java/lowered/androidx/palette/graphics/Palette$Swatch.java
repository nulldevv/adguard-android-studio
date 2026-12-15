package lowered.androidx.palette.graphics;

/** Palette.java (androidx.palette.graphics.Palette$Swatch) */
public final class Palette$Swatch {
    public int mBlue;
    public int mBodyTextColor;
    public boolean mGeneratedTextColors;
    public int mGreen;
    /** [F */
    public float[] mHsl;
    public int mPopulation;
    public int mRed;
    public int mRgb;
    public int mTitleTextColor;

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = api.android.graphics.Color.red(arg1);
        ((api.androidx.palette.graphics.Palette$Swatch) self).mRed = i0;
        i0 = api.android.graphics.Color.green(arg1);
        ((api.androidx.palette.graphics.Palette$Swatch) self).mGreen = i0;
        i0 = api.android.graphics.Color.blue(arg1);
        ((api.androidx.palette.graphics.Palette$Swatch) self).mBlue = i0;
        ((api.androidx.palette.graphics.Palette$Swatch) self).mRgb = arg1;
        ((api.androidx.palette.graphics.Palette$Swatch) self).mPopulation = arg2;
        return;
    }

    /** <init>(IIII)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.palette.graphics.Palette$Swatch) self).mRed = arg1;
        ((api.androidx.palette.graphics.Palette$Swatch) self).mGreen = arg2;
        ((api.androidx.palette.graphics.Palette$Swatch) self).mBlue = arg3;
        arg1 = api.android.graphics.Color.rgb(arg1, arg2, arg3);
        ((api.androidx.palette.graphics.Palette$Swatch) self).mRgb = arg1;
        ((api.androidx.palette.graphics.Palette$Swatch) self).mPopulation = arg4;
        return;
    }

    /** <init>([FI)V */
    public static void initialize$3(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.core.graphics.ColorUtils.HSLToColor(arg1);
        ((api.androidx.palette.graphics.Palette$Swatch) self).$init(i0, arg2);
        ((api.androidx.palette.graphics.Palette$Swatch) self).mHsl = arg1;
        return;
    }

    /** ensureTextColorsGenerated()V */
    public static void ensureTextColorsGenerated(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.palette.graphics.Palette$Swatch) self).mGeneratedTextColors;
                    if (i0 != 0) { block = 14; continue; }
                case 1:
                    i0 = ((api.androidx.palette.graphics.Palette$Swatch) self).mRgb;
                    i1 = -1;
                    i2 = 0x40900000;
                    i0 = api.androidx.core.graphics.ColorUtils.calculateMinimumAlpha(i1, i0, Float.intBitsToFloat(i2));
                    i3 = ((api.androidx.palette.graphics.Palette$Swatch) self).mRgb;
                    i4 = 0x40400000;
                    i3 = api.androidx.core.graphics.ColorUtils.calculateMinimumAlpha(i1, i3, Float.intBitsToFloat(i4));
                    i5 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 2:
                    if (i3 == i1) { block = 4; continue; }
                case 3:
                    i0 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(i1, i0);
                    ((api.androidx.palette.graphics.Palette$Swatch) self).mBodyTextColor = i0;
                    i0 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(i1, i3);
                    ((api.androidx.palette.graphics.Palette$Swatch) self).mTitleTextColor = i0;
                    ((api.androidx.palette.graphics.Palette$Swatch) self).mGeneratedTextColors = i5;
                    return;
                case 4:
                    i6 = ((api.androidx.palette.graphics.Palette$Swatch) self).mRgb;
                    i7 = -16777216;
                    i2 = api.androidx.core.graphics.ColorUtils.calculateMinimumAlpha(i7, i6, Float.intBitsToFloat(i2));
                    i6 = ((api.androidx.palette.graphics.Palette$Swatch) self).mRgb;
                    i4 = api.androidx.core.graphics.ColorUtils.calculateMinimumAlpha(i7, i6, Float.intBitsToFloat(i4));
                    if (i2 == i1) { block = 7; continue; }
                case 5:
                    if (i4 == i1) { block = 7; continue; }
                case 6:
                    i0 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(i7, i2);
                    ((api.androidx.palette.graphics.Palette$Swatch) self).mBodyTextColor = i0;
                    i0 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(i7, i4);
                    ((api.androidx.palette.graphics.Palette$Swatch) self).mTitleTextColor = i0;
                    ((api.androidx.palette.graphics.Palette$Swatch) self).mGeneratedTextColors = i5;
                    return;
                case 7:
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    i0 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(i1, i0);
                    block = 10; continue;
                case 9:
                    i0 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(i7, i2);
                case 10:
                    ((api.androidx.palette.graphics.Palette$Swatch) self).mBodyTextColor = i0;
                    if (i3 == i1) { block = 12; continue; }
                case 11:
                    i0 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(i1, i3);
                    block = 13; continue;
                case 12:
                    i0 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(i7, i4);
                case 13:
                    ((api.androidx.palette.graphics.Palette$Swatch) self).mTitleTextColor = i0;
                    ((api.androidx.palette.graphics.Palette$Swatch) self).mGeneratedTextColors = i5;
                case 14:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 10; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = api.androidx.palette.graphics.Palette$Swatch.class;
                    if (o3 == o2) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.palette.graphics.Palette$Swatch.class);
                    i2 = ((api.androidx.palette.graphics.Palette$Swatch) self).mPopulation;
                    i3 = ((api.androidx.palette.graphics.Palette$Swatch) arg1).mPopulation;
                    if (i2 != i3) { block = 8; continue; }
                case 6:
                    i2 = ((api.androidx.palette.graphics.Palette$Swatch) self).mRgb;
                    iA1 = ((api.androidx.palette.graphics.Palette$Swatch) arg1).mRgb;
                    if (i2 != iA1) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = i1;
                case 9:
                    return i0;
                case 10:
                    return i1;
            }
        }
    }

    /** getBodyTextColor()I */
    public static int getBodyTextColor(Object self) throws Throwable {
        int i0 = 0;
        ((api.androidx.palette.graphics.Palette$Swatch) self).ensureTextColorsGenerated();
        i0 = ((api.androidx.palette.graphics.Palette$Swatch) self).mBodyTextColor;
        return i0;
    }

    /** getHsl()[F */
    public static Object getHsl(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.Palette$Swatch) self).mHsl;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    o0 = new float[i0];
                    ((api.androidx.palette.graphics.Palette$Swatch) self).mHsl = o0;
                case 2:
                    i0 = ((api.androidx.palette.graphics.Palette$Swatch) self).mRed;
                    i1 = ((api.androidx.palette.graphics.Palette$Swatch) self).mGreen;
                    i2 = ((api.androidx.palette.graphics.Palette$Swatch) self).mBlue;
                    o3 = ((api.androidx.palette.graphics.Palette$Swatch) self).mHsl;
                    api.androidx.core.graphics.ColorUtils.RGBToHSL(i0, i1, i2, o3);
                    o0 = ((api.androidx.palette.graphics.Palette$Swatch) self).mHsl;
                    return o0;
            }
        }
    }

    /** getPopulation()I */
    public static int getPopulation(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.palette.graphics.Palette$Swatch) self).mPopulation;
        return i0;
    }

    /** getRgb()I */
    public static int getRgb(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.palette.graphics.Palette$Swatch) self).mRgb;
        return i0;
    }

    /** getTitleTextColor()I */
    public static int getTitleTextColor(Object self) throws Throwable {
        int i0 = 0;
        ((api.androidx.palette.graphics.Palette$Swatch) self).ensureTextColorsGenerated();
        i0 = ((api.androidx.palette.graphics.Palette$Swatch) self).mTitleTextColor;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.palette.graphics.Palette$Swatch) self).mRgb;
        i0 = i0 * 31;
        i1 = ((api.androidx.palette.graphics.Palette$Swatch) self).mPopulation;
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        o1 = api.androidx.palette.graphics.Palette$Swatch.class;
        o1 = ((api.java.lang.Class) o1).getSimpleName();
        ((api.java.lang.StringBuilder) o0).$init$2(o1);
        o1 = " [RGB: #";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.palette.graphics.Palette$Swatch) self).getRgb();
        o1 = api.java.lang.Integer.toHexString(i1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 93;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o2 = " [HSL: ";
        ((api.java.lang.StringBuilder) o0).append(o2);
        o2 = ((api.androidx.palette.graphics.Palette$Swatch) self).getHsl();
        o2 = api.java.util.Arrays.$toString$3(o2);
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o2 = " [Population: ";
        ((api.java.lang.StringBuilder) o0).append(o2);
        i2 = ((api.androidx.palette.graphics.Palette$Swatch) self).mPopulation;
        ((api.java.lang.StringBuilder) o0).append(i2);
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o2 = " [Title Text: #";
        ((api.java.lang.StringBuilder) o0).append(o2);
        i2 = ((api.androidx.palette.graphics.Palette$Swatch) self).getTitleTextColor();
        o2 = api.java.lang.Integer.toHexString(i2);
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o2 = " [Body Text: #";
        ((api.java.lang.StringBuilder) o0).append(o2);
        i2 = ((api.androidx.palette.graphics.Palette$Swatch) self).getBodyTextColor();
        o2 = api.java.lang.Integer.toHexString(i2);
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
