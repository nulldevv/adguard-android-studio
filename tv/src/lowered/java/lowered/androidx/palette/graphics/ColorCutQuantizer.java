package lowered.androidx.palette.graphics;

/** ColorCutQuantizer.java (androidx.palette.graphics.ColorCutQuantizer) */
public final class ColorCutQuantizer {
    public static final int COMPONENT_BLUE = -1;
    public static final int COMPONENT_GREEN = -2;
    public static final int COMPONENT_RED = -3;
    public static final String LOG_TAG = "ColorCutQuantizer";
    public static final boolean LOG_TIMINGS = false;
    public static final int QUANTIZE_WORD_MASK = 31;
    public static final int QUANTIZE_WORD_WIDTH = 5;
    /** Ljava/util/Comparator; */
    public static Object VBOX_COMPARATOR_VOLUME;
    /** [I */
    public int[] mColors;
    /** [Landroidx/palette/graphics/Palette$Filter; */
    public Object[] mFilters;
    /** [I */
    public int[] mHistogram;
    /** Ljava/util/List; */
    public Object mQuantizedColors;
    /** [F */
    public float[] mTempHsl;
    /** Landroid/util/TimingLogger; */
    public Object mTimingLogger;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.palette.graphics.ColorCutQuantizer$1.$allocate();
        ((api.androidx.palette.graphics.ColorCutQuantizer$1) o0).$init();
        api.androidx.palette.graphics.ColorCutQuantizer.VBOX_COMPARATOR_VOLUME = o0;
        return;
    }

    /** <init>([II[Landroidx/palette/graphics/Palette$Filter;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 3;
                    o0 = new float[i0];
                    ((api.androidx.palette.graphics.ColorCutQuantizer) self).mTempHsl = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.palette.graphics.ColorCutQuantizer) self).mTimingLogger = o0;
                    ((api.androidx.palette.graphics.ColorCutQuantizer) self).mFilters = arg3;
                    iA3 = 32768;
                    o0 = new int[iA3];
                    ((api.androidx.palette.graphics.ColorCutQuantizer) self).mHistogram = o0;
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    i3 = ((int[]) arg1)[i2];
                    i3 = api.androidx.palette.graphics.ColorCutQuantizer.quantizeFromRgb888(i3);
                    ((int[]) arg1)[i2] = i3;
                    i4 = ((int[]) o0)[i3];
                    i4 = i4 + 1;
                    ((int[]) o0)[i3] = i4;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    iA1 = i1;
                    i2 = iA1;
                case 4:
                    if (iA1 >= iA3) { block = 11; continue; }
                case 5:
                    i3 = ((int[]) o0)[iA1];
                    if (i3 <= 0) { block = 8; continue; }
                case 6:
                    i3 = ((api.androidx.palette.graphics.ColorCutQuantizer) self).shouldIgnoreColor(iA1);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    ((int[]) o0)[iA1] = i1;
                case 8:
                    i3 = ((int[]) o0)[iA1];
                    if (i3 <= 0) { block = 10; continue; }
                case 9:
                    i2 = i2 + 1;
                case 10:
                    iA1 = iA1 + 1;
                    block = 4; continue;
                case 11:
                    arg1 = new int[i2];
                    ((api.androidx.palette.graphics.ColorCutQuantizer) self).mColors = arg1;
                    i3 = i1;
                    i4 = i3;
                case 12:
                    if (i3 >= iA3) { block = 16; continue; }
                case 13:
                    i5 = ((int[]) o0)[i3];
                    if (i5 <= 0) { block = 15; continue; }
                case 14:
                    i5 = i4 + 1;
                    ((int[]) arg1)[i4] = i3;
                    i4 = i5;
                case 15:
                    i3 = i3 + 1;
                    block = 12; continue;
                case 16:
                    if (i2 > arg2) { block = 20; continue; }
                case 17:
                    oA2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA2).$init();
                    ((api.androidx.palette.graphics.ColorCutQuantizer) self).mQuantizedColors = oA2;
                case 18:
                    if (i1 >= i2) { block = 21; continue; }
                case 19:
                    arg2 = ((int[]) arg1)[i1];
                    arg3 = ((api.androidx.palette.graphics.ColorCutQuantizer) self).mQuantizedColors;
                    o3 = api.androidx.palette.graphics.Palette$Swatch.$allocate();
                    i4 = api.androidx.palette.graphics.ColorCutQuantizer.approximateToRgb888(arg2);
                    arg2 = ((int[]) o0)[arg2];
                    ((api.androidx.palette.graphics.Palette$Swatch) o3).$init(i4, arg2);
                    ((api.java.util.List) arg3).add(o3);
                    i1 = i1 + 1;
                    block = 18; continue;
                case 20:
                    arg1 = ((api.androidx.palette.graphics.ColorCutQuantizer) self).quantizePixels(arg2);
                    ((api.androidx.palette.graphics.ColorCutQuantizer) self).mQuantizedColors = arg1;
                case 21:
                    return;
            }
        }
    }

    /** approximateToRgb888(I)I */
    public static int approximateToRgb888(int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.androidx.palette.graphics.ColorCutQuantizer.quantizedRed(arg1);
        i1 = api.androidx.palette.graphics.ColorCutQuantizer.quantizedGreen(arg1);
        arg1 = api.androidx.palette.graphics.ColorCutQuantizer.quantizedBlue(arg1);
        arg1 = api.androidx.palette.graphics.ColorCutQuantizer.approximateToRgb888(i0, i1, arg1);
        return arg1;
    }

    /** approximateToRgb888(III)I */
    public static int approximateToRgb888$2(int arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = 5;
        i1 = 8;
        arg1 = api.androidx.palette.graphics.ColorCutQuantizer.modifyWordWidth(arg1, i0, i1);
        arg2 = api.androidx.palette.graphics.ColorCutQuantizer.modifyWordWidth(arg2, i0, i1);
        arg3 = api.androidx.palette.graphics.ColorCutQuantizer.modifyWordWidth(arg3, i0, i1);
        arg1 = api.android.graphics.Color.rgb(arg1, arg2, arg3);
        return arg1;
    }

    /** generateAverageColors(Ljava/util/Collection;)Ljava/util/List; */
    public static Object generateAverageColors(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.Collection) arg1).size();
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.palette.graphics.ColorCutQuantizer$Vbox.class);
                    o1 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) o1).getAverageColor();
                    i2 = ((api.androidx.palette.graphics.ColorCutQuantizer) self).shouldIgnoreColor(o1);
                    if (i2 != 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.ArrayList) o0).add(o1);
                    block = 1; continue;
                case 4:
                    return o0;
            }
        }
    }

    /** modifySignificantOctet([IIII)V */
    public static void modifySignificantOctet(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -2;
                    if (arg2 == i0) { block = 5; continue; }
                case 1:
                    i0 = -1;
                    if (arg2 == i0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    if (arg3 > arg4) { block = 7; continue; }
                case 4:
                    arg2 = ((int[]) arg1)[arg3];
                    i0 = api.androidx.palette.graphics.ColorCutQuantizer.quantizedBlue(arg2);
                    i0 = i0 << 10;
                    i1 = api.androidx.palette.graphics.ColorCutQuantizer.quantizedGreen(arg2);
                    i1 = i1 << 5;
                    i0 = i0 | i1;
                    arg2 = api.androidx.palette.graphics.ColorCutQuantizer.quantizedRed(arg2);
                    arg2 = arg2 | i0;
                    ((int[]) arg1)[arg3] = arg2;
                    arg3 = arg3 + 1;
                    block = 3; continue;
                case 5:
                    if (arg3 > arg4) { block = 7; continue; }
                case 6:
                    arg2 = ((int[]) arg1)[arg3];
                    i0 = api.androidx.palette.graphics.ColorCutQuantizer.quantizedGreen(arg2);
                    i0 = i0 << 10;
                    i1 = api.androidx.palette.graphics.ColorCutQuantizer.quantizedRed(arg2);
                    i1 = i1 << 5;
                    i0 = i0 | i1;
                    arg2 = api.androidx.palette.graphics.ColorCutQuantizer.quantizedBlue(arg2);
                    arg2 = arg2 | i0;
                    ((int[]) arg1)[arg3] = arg2;
                    arg3 = arg3 + 1;
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** modifyWordWidth(III)I */
    public static int modifyWordWidth(int arg1, int arg2, int arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 <= arg2) { block = 2; continue; }
                case 1:
                    arg2 = arg3 - arg2;
                    arg1 = arg1 << arg2;
                    block = 3; continue;
                case 2:
                    arg2 = arg2 - arg3;
                    arg1 = arg1 >> arg2;
                case 3:
                    arg2 = 1;
                    arg3 = arg2 << arg3;
                    arg3 = arg3 - arg2;
                    arg1 = arg1 & arg3;
                    return arg1;
            }
        }
    }

    /** quantizeFromRgb888(I)I */
    public static int quantizeFromRgb888(int arg1) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = api.android.graphics.Color.red(arg1);
        i1 = 8;
        i2 = 5;
        i0 = api.androidx.palette.graphics.ColorCutQuantizer.modifyWordWidth(i0, i1, i2);
        i3 = api.android.graphics.Color.green(arg1);
        i3 = api.androidx.palette.graphics.ColorCutQuantizer.modifyWordWidth(i3, i1, i2);
        arg1 = api.android.graphics.Color.blue(arg1);
        arg1 = api.androidx.palette.graphics.ColorCutQuantizer.modifyWordWidth(arg1, i1, i2);
        i0 = i0 << 10;
        i1 = i3 << 5;
        i0 = i0 | i1;
        arg1 = arg1 | i0;
        return arg1;
    }

    /** quantizePixels(I)Ljava/util/List; */
    public static Object quantizePixels(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i2 = 0, i3 = 0;
        o0 = api.java.util.PriorityQueue.$allocate();
        o1 = api.androidx.palette.graphics.ColorCutQuantizer.VBOX_COMPARATOR_VOLUME;
        ((api.java.util.PriorityQueue) o0).$init(arg1, o1);
        o1 = api.androidx.palette.graphics.ColorCutQuantizer$Vbox.$allocate();
        o2 = ((api.androidx.palette.graphics.ColorCutQuantizer) self).mColors;
        i2 = java.lang.reflect.Array.getLength(o2);
        i2 = i2 + -1;
        i3 = 0;
        o3 = null;
        ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) o1).$init(self, i3, i2);
        ((api.java.util.PriorityQueue) o0).offer(o1);
        ((api.androidx.palette.graphics.ColorCutQuantizer) self).splitBoxes(o0, arg1);
        oA1 = ((api.androidx.palette.graphics.ColorCutQuantizer) self).generateAverageColors(o0);
        return oA1;
    }

    /** quantizedBlue(I)I */
    public static int quantizedBlue(int arg1) throws Throwable {
        arg1 = arg1 & 31;
        return arg1;
    }

    /** quantizedGreen(I)I */
    public static int quantizedGreen(int arg1) throws Throwable {
        arg1 = arg1 >> 5;
        arg1 = arg1 & 31;
        return arg1;
    }

    /** quantizedRed(I)I */
    public static int quantizedRed(int arg1) throws Throwable {
        arg1 = arg1 >> 10;
        arg1 = arg1 & 31;
        return arg1;
    }

    /** shouldIgnoreColor(I)Z */
    public static int shouldIgnoreColor(Object self, int arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.androidx.palette.graphics.ColorCutQuantizer.approximateToRgb888(arg1);
        o0 = ((api.androidx.palette.graphics.ColorCutQuantizer) self).mTempHsl;
        api.androidx.core.graphics.ColorUtils.colorToHSL(arg1, o0);
        o0 = ((api.androidx.palette.graphics.ColorCutQuantizer) self).mTempHsl;
        arg1 = ((api.androidx.palette.graphics.ColorCutQuantizer) self).shouldIgnoreColor(arg1, o0);
        return arg1;
    }

    /** shouldIgnoreColor(I[F)Z */
    public static int shouldIgnoreColor$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.ColorCutQuantizer) self).mFilters;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    if (i2 <= 0) { block = 7; continue; }
                case 2:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i2 = i1;
                case 3:
                    if (i2 >= i0) { block = 7; continue; }
                case 4:
                    o3 = ((api.androidx.palette.graphics.ColorCutQuantizer) self).mFilters;
                    o3 = ((Object[]) o3)[i2];
                    i3 = ((api.androidx.palette.graphics.Palette$Filter) o3).isAllowed(arg1, arg2);
                    if (i3 != 0) { block = 6; continue; }
                case 5:
                    arg1 = 1;
                    return arg1;
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    return i1;
            }
        }
    }

    /** shouldIgnoreColor(Landroidx/palette/graphics/Palette$Swatch;)Z */
    public static int shouldIgnoreColor$3(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.androidx.palette.graphics.Palette$Swatch) arg1).getRgb();
        arg1 = ((api.androidx.palette.graphics.Palette$Swatch) arg1).getHsl();
        iA1 = ((api.androidx.palette.graphics.ColorCutQuantizer) self).shouldIgnoreColor(i0, arg1);
        return iA1;
    }

    /** splitBoxes(Ljava/util/PriorityQueue;I)V */
    public static void splitBoxes(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.PriorityQueue) arg1).size();
                    if (i0 >= arg2) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.util.PriorityQueue) arg1).poll();
                    o0 = bridge.Runtime.cast(o0, api.androidx.palette.graphics.ColorCutQuantizer$Vbox.class);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) o0).canSplit();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.palette.graphics.ColorCutQuantizer$Vbox) o0).splitBox();
                    ((api.java.util.PriorityQueue) arg1).offer(o1);
                    ((api.java.util.PriorityQueue) arg1).offer(o0);
                    block = 0; continue;
                case 4:
                    return;
            }
        }
    }

    /** getQuantizedColors()Ljava/util/List; */
    public static Object getQuantizedColors(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.palette.graphics.ColorCutQuantizer) self).mQuantizedColors;
        return o0;
    }
}
