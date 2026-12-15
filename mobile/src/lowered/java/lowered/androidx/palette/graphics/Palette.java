package lowered.androidx.palette.graphics;

/** Palette.java (androidx.palette.graphics.Palette) */
public final class Palette {
    public static final int DEFAULT_CALCULATE_NUMBER_COLORS = 16;
    /** Landroidx/palette/graphics/Palette$Filter; */
    public static Object DEFAULT_FILTER;
    public static final int DEFAULT_RESIZE_BITMAP_AREA = 12544;
    public static final String LOG_TAG = "Palette";
    public static final boolean LOG_TIMINGS = false;
    public static final float MIN_CONTRAST_BODY_TEXT = 0x1.2000000000000p+2f;
    public static final float MIN_CONTRAST_TITLE_TEXT = 0x1.8000000000000p+1f;
    /** Landroidx/palette/graphics/Palette$Swatch; */
    public Object mDominantSwatch;
    /** Ljava/util/Map; */
    public Object mSelectedSwatches;
    /** Ljava/util/List; */
    public Object mSwatches;
    /** Ljava/util/List; */
    public Object mTargets;
    /** Landroid/util/SparseBooleanArray; */
    public Object mUsedColors;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Palette$1.$allocate();
        ((api.androidx.palette.graphics.Palette$1) o0).$init();
        api.androidx.palette.graphics.Palette.DEFAULT_FILTER = o0;
        return;
    }

    /** <init>(Ljava/util/List;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.palette.graphics.Palette) self).mSwatches = arg1;
        ((api.androidx.palette.graphics.Palette) self).mTargets = arg2;
        arg1 = api.android.util.SparseBooleanArray.$allocate();
        ((api.android.util.SparseBooleanArray) arg1).$init();
        ((api.androidx.palette.graphics.Palette) self).mUsedColors = arg1;
        arg1 = api.androidx.collection.ArrayMap.$allocate();
        ((api.androidx.collection.ArrayMap) arg1).$init();
        ((api.androidx.palette.graphics.Palette) self).mSelectedSwatches = arg1;
        arg1 = ((api.androidx.palette.graphics.Palette) self).findDominantSwatch();
        ((api.androidx.palette.graphics.Palette) self).mDominantSwatch = arg1;
        return;
    }

    /** findDominantSwatch()Landroidx/palette/graphics/Palette$Swatch; */
    public static Object findDominantSwatch(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.Palette) self).mSwatches;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = -2147483648;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i0) { block = 5; continue; }
                case 2:
                    o4 = ((api.androidx.palette.graphics.Palette) self).mSwatches;
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.palette.graphics.Palette$Swatch.class);
                    i5 = ((api.androidx.palette.graphics.Palette$Swatch) o4).getPopulation();
                    if (i5 <= i1) { block = 4; continue; }
                case 3:
                    i1 = ((api.androidx.palette.graphics.Palette$Swatch) o4).getPopulation();
                    o2 = o4;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    return o2;
            }
        }
    }

    /** from(Landroid/graphics/Bitmap;)Landroidx/palette/graphics/Palette$Builder; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Palette$Builder.$allocate();
        ((api.androidx.palette.graphics.Palette$Builder) o0).$init(arg1);
        return o0;
    }

    /** from(Ljava/util/List;)Landroidx/palette/graphics/Palette; */
    public static Object from$2(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Palette$Builder.$allocate();
        ((api.androidx.palette.graphics.Palette$Builder) o0).$init$2(arg1);
        arg1 = ((api.androidx.palette.graphics.Palette$Builder) o0).generate();
        return arg1;
    }

    /** generate(Landroid/graphics/Bitmap;)Landroidx/palette/graphics/Palette; */
    public static Object generate(Object arg1) throws Throwable {
        arg1 = api.androidx.palette.graphics.Palette.from(arg1);
        arg1 = ((api.androidx.palette.graphics.Palette$Builder) arg1).generate();
        return arg1;
    }

    /** generate(Landroid/graphics/Bitmap;I)Landroidx/palette/graphics/Palette; */
    public static Object generate$2(Object arg1, int arg2) throws Throwable {
        arg1 = api.androidx.palette.graphics.Palette.from(arg1);
        arg1 = ((api.androidx.palette.graphics.Palette$Builder) arg1).maximumColorCount(arg2);
        arg1 = ((api.androidx.palette.graphics.Palette$Builder) arg1).generate();
        return arg1;
    }

    /** generateAsync(Landroid/graphics/Bitmap;ILandroidx/palette/graphics/Palette$PaletteAsyncListener;)Landroid/os/AsyncTask; */
    public static Object generateAsync(Object arg1, int arg2, Object arg3) throws Throwable {
        arg1 = api.androidx.palette.graphics.Palette.from(arg1);
        arg1 = ((api.androidx.palette.graphics.Palette$Builder) arg1).maximumColorCount(arg2);
        arg1 = ((api.androidx.palette.graphics.Palette$Builder) arg1).generate(arg3);
        return arg1;
    }

    /** generateAsync(Landroid/graphics/Bitmap;Landroidx/palette/graphics/Palette$PaletteAsyncListener;)Landroid/os/AsyncTask; */
    public static Object generateAsync$2(Object arg1, Object arg2) throws Throwable {
        arg1 = api.androidx.palette.graphics.Palette.from(arg1);
        arg1 = ((api.androidx.palette.graphics.Palette$Builder) arg1).generate(arg2);
        return arg1;
    }

    /** generateScore(Landroidx/palette/graphics/Palette$Swatch;Landroidx/palette/graphics/Target;)F */
    public static float generateScore(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.Palette$Swatch) arg1).getHsl();
                    o1 = ((api.androidx.palette.graphics.Palette) self).mDominantSwatch;
                    i2 = 1;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.palette.graphics.Palette$Swatch) o1).getPopulation();
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    i3 = Float.floatToRawIntBits(((api.androidx.palette.graphics.Target) arg2).getSaturationWeight());
                    i4 = 0;
                    o4 = null;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    i5 = 0x3f800000;
                    if (i3 <= 0) { block = 5; continue; }
                case 4:
                    i3 = Float.floatToRawIntBits(((api.androidx.palette.graphics.Target) arg2).getSaturationWeight());
                    i2 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    i6 = Float.floatToRawIntBits(((api.androidx.palette.graphics.Target) arg2).getTargetSaturation());
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i6));
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i2)));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i2));
                    block = 6; continue;
                case 5:
                    i3 = i4;
                case 6:
                    i2 = Float.floatToRawIntBits(((api.androidx.palette.graphics.Target) arg2).getLightnessWeight());
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    if (i2 <= 0) { block = 8; continue; }
                case 7:
                    i2 = Float.floatToRawIntBits(((api.androidx.palette.graphics.Target) arg2).getLightnessWeight());
                    i6 = 2;
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i6]);
                    i6 = Float.floatToRawIntBits(((api.androidx.palette.graphics.Target) arg2).getTargetLightness());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i6));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i0));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i5));
                    block = 9; continue;
                case 8:
                    i2 = i4;
                case 9:
                    i0 = Float.floatToRawIntBits(((api.androidx.palette.graphics.Target) arg2).getPopulationWeight());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4));
                    if (i0 <= 0) { block = 11; continue; }
                case 10:
                    iA2 = Float.floatToRawIntBits(((api.androidx.palette.graphics.Target) arg2).getPopulationWeight());
                    iA1 = ((api.androidx.palette.graphics.Palette$Swatch) arg1).getPopulation();
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i0 = Float.floatToRawIntBits((float) i1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i0));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(iA1));
                case 11:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i4));
                    return Float.intBitsToFloat(i3);
            }
        }
    }

    /** generateScoredTarget(Landroidx/palette/graphics/Target;)Landroidx/palette/graphics/Palette$Swatch; */
    public static Object generateScoredTarget(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.Palette) self).getMaxScoredSwatchForTarget(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.palette.graphics.Target) arg1).isExclusive();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.androidx.palette.graphics.Palette) self).mUsedColors;
                    i1 = ((api.androidx.palette.graphics.Palette$Swatch) o0).getRgb();
                    i2 = 1;
                    ((api.android.util.SparseBooleanArray) arg1).append(i1, i2);
                case 3:
                    return o0;
            }
        }
    }

    /** getMaxScoredSwatchForTarget(Landroidx/palette/graphics/Target;)Landroidx/palette/graphics/Palette$Swatch; */
    public static Object getMaxScoredSwatchForTarget(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.Palette) self).mSwatches;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i0) { block = 7; continue; }
                case 2:
                    o4 = ((api.androidx.palette.graphics.Palette) self).mSwatches;
                    o4 = ((api.java.util.List) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.palette.graphics.Palette$Swatch.class);
                    i5 = ((api.androidx.palette.graphics.Palette) self).shouldBeScoredForTarget(o4, arg1);
                    if (i5 == 0) { block = 6; continue; }
                case 3:
                    i5 = Float.floatToRawIntBits(((api.androidx.palette.graphics.Palette) self).generateScore(o4, arg1));
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i1));
                    if (i6 <= 0) { block = 6; continue; }
                case 5:
                    o2 = o4;
                    i1 = i5;
                case 6:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 7:
                    return o2;
            }
        }
    }

    /** shouldBeScoredForTarget(Landroidx/palette/graphics/Palette$Swatch;Landroidx/palette/graphics/Target;)Z */
    public static int shouldBeScoredForTarget(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.Palette$Swatch) arg1).getHsl();
                    i1 = 1;
                    i2 = Float.floatToRawIntBits(((float[]) o0)[i1]);
                    i3 = Float.floatToRawIntBits(((api.androidx.palette.graphics.Target) arg2).getMinimumSaturation());
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i2 < 0) { block = 6; continue; }
                case 1:
                    i2 = Float.floatToRawIntBits(((float[]) o0)[i1]);
                    i3 = Float.floatToRawIntBits(((api.androidx.palette.graphics.Target) arg2).getMaximumSaturation());
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    if (i2 > 0) { block = 6; continue; }
                case 2:
                    i2 = 2;
                    i3 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    i4 = Float.floatToRawIntBits(((api.androidx.palette.graphics.Target) arg2).getMinimumLightness());
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i3 < 0) { block = 6; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    iA2 = Float.floatToRawIntBits(((api.androidx.palette.graphics.Target) arg2).getMaximumLightness());
                    iA2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA2));
                    if (iA2 > 0) { block = 6; continue; }
                case 4:
                    arg2 = ((api.androidx.palette.graphics.Palette) self).mUsedColors;
                    iA1 = ((api.androidx.palette.graphics.Palette$Swatch) arg1).getRgb();
                    iA1 = ((api.android.util.SparseBooleanArray) arg2).get(iA1);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    return i1;
            }
        }
    }

    /** generate()V */
    public static void generate$3(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.Palette) self).mTargets;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.palette.graphics.Palette) self).mTargets;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.palette.graphics.Target.class);
                    ((api.androidx.palette.graphics.Target) o2).normalizeWeights();
                    o3 = ((api.androidx.palette.graphics.Palette) self).mSelectedSwatches;
                    o4 = ((api.androidx.palette.graphics.Palette) self).generateScoredTarget(o2);
                    ((api.java.util.Map) o3).put(o2, o4);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.palette.graphics.Palette) self).mUsedColors;
                    ((api.android.util.SparseBooleanArray) o0).clear();
                    return;
            }
        }
    }

    /** getColorForTarget(Landroidx/palette/graphics/Target;I)I */
    public static int getColorForTarget(Object self, Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.palette.graphics.Palette) self).getSwatchForTarget(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.palette.graphics.Palette$Swatch) arg1).getRgb();
                case 2:
                    return arg2;
            }
        }
    }

    /** getDarkMutedColor(I)I */
    public static int getDarkMutedColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Target.DARK_MUTED;
        arg1 = ((api.androidx.palette.graphics.Palette) self).getColorForTarget(o0, arg1);
        return arg1;
    }

    /** getDarkMutedSwatch()Landroidx/palette/graphics/Palette$Swatch; */
    public static Object getDarkMutedSwatch(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Target.DARK_MUTED;
        o0 = ((api.androidx.palette.graphics.Palette) self).getSwatchForTarget(o0);
        return o0;
    }

    /** getDarkVibrantColor(I)I */
    public static int getDarkVibrantColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Target.DARK_VIBRANT;
        arg1 = ((api.androidx.palette.graphics.Palette) self).getColorForTarget(o0, arg1);
        return arg1;
    }

    /** getDarkVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch; */
    public static Object getDarkVibrantSwatch(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Target.DARK_VIBRANT;
        o0 = ((api.androidx.palette.graphics.Palette) self).getSwatchForTarget(o0);
        return o0;
    }

    /** getDominantColor(I)I */
    public static int getDominantColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.Palette) self).mDominantSwatch;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.palette.graphics.Palette$Swatch) o0).getRgb();
                case 2:
                    return arg1;
            }
        }
    }

    /** getDominantSwatch()Landroidx/palette/graphics/Palette$Swatch; */
    public static Object getDominantSwatch(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.palette.graphics.Palette) self).mDominantSwatch;
        return o0;
    }

    /** getLightMutedColor(I)I */
    public static int getLightMutedColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Target.LIGHT_MUTED;
        arg1 = ((api.androidx.palette.graphics.Palette) self).getColorForTarget(o0, arg1);
        return arg1;
    }

    /** getLightMutedSwatch()Landroidx/palette/graphics/Palette$Swatch; */
    public static Object getLightMutedSwatch(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Target.LIGHT_MUTED;
        o0 = ((api.androidx.palette.graphics.Palette) self).getSwatchForTarget(o0);
        return o0;
    }

    /** getLightVibrantColor(I)I */
    public static int getLightVibrantColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Target.LIGHT_VIBRANT;
        arg1 = ((api.androidx.palette.graphics.Palette) self).getColorForTarget(o0, arg1);
        return arg1;
    }

    /** getLightVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch; */
    public static Object getLightVibrantSwatch(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Target.LIGHT_VIBRANT;
        o0 = ((api.androidx.palette.graphics.Palette) self).getSwatchForTarget(o0);
        return o0;
    }

    /** getMutedColor(I)I */
    public static int getMutedColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Target.MUTED;
        arg1 = ((api.androidx.palette.graphics.Palette) self).getColorForTarget(o0, arg1);
        return arg1;
    }

    /** getMutedSwatch()Landroidx/palette/graphics/Palette$Swatch; */
    public static Object getMutedSwatch(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Target.MUTED;
        o0 = ((api.androidx.palette.graphics.Palette) self).getSwatchForTarget(o0);
        return o0;
    }

    /** getSwatchForTarget(Landroidx/palette/graphics/Target;)Landroidx/palette/graphics/Palette$Swatch; */
    public static Object getSwatchForTarget(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.palette.graphics.Palette) self).mSelectedSwatches;
        arg1 = ((api.java.util.Map) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.palette.graphics.Palette$Swatch.class);
        return arg1;
    }

    /** getSwatches()Ljava/util/List; */
    public static Object getSwatches(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.palette.graphics.Palette) self).mSwatches;
        o0 = api.java.util.Collections.unmodifiableList(o0);
        return o0;
    }

    /** getTargets()Ljava/util/List; */
    public static Object getTargets(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.palette.graphics.Palette) self).mTargets;
        o0 = api.java.util.Collections.unmodifiableList(o0);
        return o0;
    }

    /** getVibrantColor(I)I */
    public static int getVibrantColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Target.VIBRANT;
        arg1 = ((api.androidx.palette.graphics.Palette) self).getColorForTarget(o0, arg1);
        return arg1;
    }

    /** getVibrantSwatch()Landroidx/palette/graphics/Palette$Swatch; */
    public static Object getVibrantSwatch(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.Target.VIBRANT;
        o0 = ((api.androidx.palette.graphics.Palette) self).getSwatchForTarget(o0);
        return o0;
    }
}
