package lowered.androidx.palette.graphics;

/** Palette.java (androidx.palette.graphics.Palette$Builder) */
public final class Palette$Builder {
    /** Landroid/graphics/Bitmap; */
    public Object mBitmap;
    /** Ljava/util/List; */
    public Object mFilters;
    public int mMaxColors;
    /** Landroid/graphics/Rect; */
    public Object mRegion;
    public int mResizeArea;
    public int mResizeMaxDimension;
    /** Ljava/util/List; */
    public Object mSwatches;
    /** Ljava/util/List; */
    public Object mTargets;

    /** <init>(Landroid/graphics/Bitmap;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.palette.graphics.Palette$Builder) self).mTargets = o0;
                    i1 = 16;
                    ((api.androidx.palette.graphics.Palette$Builder) self).mMaxColors = i1;
                    i1 = 12544;
                    ((api.androidx.palette.graphics.Palette$Builder) self).mResizeArea = i1;
                    i1 = -1;
                    ((api.androidx.palette.graphics.Palette$Builder) self).mResizeMaxDimension = i1;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    ((api.androidx.palette.graphics.Palette$Builder) self).mFilters = o1;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i2 = ((api.android.graphics.Bitmap) arg1).isRecycled();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    o2 = api.androidx.palette.graphics.Palette.DEFAULT_FILTER;
                    ((api.java.util.List) o1).add(o2);
                    ((api.androidx.palette.graphics.Palette$Builder) self).mBitmap = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.palette.graphics.Palette$Builder) self).mSwatches = arg1;
                    arg1 = api.androidx.palette.graphics.Target.LIGHT_VIBRANT;
                    ((api.java.util.List) o0).add(arg1);
                    arg1 = api.androidx.palette.graphics.Target.VIBRANT;
                    ((api.java.util.List) o0).add(arg1);
                    arg1 = api.androidx.palette.graphics.Target.DARK_VIBRANT;
                    ((api.java.util.List) o0).add(arg1);
                    arg1 = api.androidx.palette.graphics.Target.LIGHT_MUTED;
                    ((api.java.util.List) o0).add(arg1);
                    arg1 = api.androidx.palette.graphics.Target.MUTED;
                    ((api.java.util.List) o0).add(arg1);
                    arg1 = api.androidx.palette.graphics.Target.DARK_MUTED;
                    ((api.java.util.List) o0).add(arg1);
                    return;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Bitmap is not valid";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** <init>(Ljava/util/List;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.palette.graphics.Palette$Builder) self).mTargets = o0;
                    i0 = 16;
                    ((api.androidx.palette.graphics.Palette$Builder) self).mMaxColors = i0;
                    i0 = 12544;
                    ((api.androidx.palette.graphics.Palette$Builder) self).mResizeArea = i0;
                    i0 = -1;
                    ((api.androidx.palette.graphics.Palette$Builder) self).mResizeMaxDimension = i0;
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.androidx.palette.graphics.Palette$Builder) self).mFilters = o0;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.List) arg1).isEmpty();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    o1 = api.androidx.palette.graphics.Palette.DEFAULT_FILTER;
                    ((api.java.util.List) o0).add(o1);
                    ((api.androidx.palette.graphics.Palette$Builder) self).mSwatches = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.palette.graphics.Palette$Builder) self).mBitmap = arg1;
                    return;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "List of Swatches is not valid";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getPixelsFromBitmap(Landroid/graphics/Bitmap;)[I */
    public static Object getPixelsFromBitmap(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i8 = ((api.android.graphics.Bitmap) arg1).getWidth();
                    i7 = ((api.android.graphics.Bitmap) arg1).getHeight();
                    i0 = i8 * i7;
                    o9 = new int[i0];
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i2 = 0;
                    o2 = null;
                    o0 = arg1;
                    o1 = o9;
                    i3 = i8;
                    i6 = i8;
                    ((api.android.graphics.Bitmap) o0).getPixels(o1, i2, i3, i4, i5, i6, i7);
                    arg1 = ((api.androidx.palette.graphics.Palette$Builder) self).mRegion;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o9;
                case 2:
                    iA1 = ((api.android.graphics.Rect) arg1).width();
                    o0 = ((api.androidx.palette.graphics.Palette$Builder) self).mRegion;
                    i0 = ((api.android.graphics.Rect) o0).height();
                    i1 = iA1 * i0;
                    o1 = new int[i1];
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    o3 = ((api.androidx.palette.graphics.Palette$Builder) self).mRegion;
                    i4 = ((api.android.graphics.Rect) o3).top;
                    i4 = i4 + i2;
                    i4 = i4 * i8;
                    i3 = ((api.android.graphics.Rect) o3).left;
                    i4 = i4 + i3;
                    i3 = i2 * iA1;
                    api.java.lang.System.arraycopy(o9, i4, o1, i3, iA1);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** scaleBitmapDown(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap; */
    public static Object scaleBitmapDown(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.palette.graphics.Palette$Builder) self).mResizeArea;
                    l1 = -4616189618054758400L;
                    if (i0 <= 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.graphics.Bitmap) arg1).getWidth();
                    i3 = ((api.android.graphics.Bitmap) arg1).getHeight();
                    i0 = i0 * i3;
                    i3 = ((api.androidx.palette.graphics.Palette$Builder) self).mResizeArea;
                    if (i0 <= i3) { block = 6; continue; }
                case 2:
                    l1 = Double.doubleToRawLongBits((double) i3);
                    l3 = Double.doubleToRawLongBits((double) i0);
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l3));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l1)));
                    block = 6; continue;
                case 3:
                    i0 = ((api.androidx.palette.graphics.Palette$Builder) self).mResizeMaxDimension;
                    if (i0 <= 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.android.graphics.Bitmap) arg1).getWidth();
                    i3 = ((api.android.graphics.Bitmap) arg1).getHeight();
                    i0 = api.java.lang.Math.max(i0, i3);
                    i3 = ((api.androidx.palette.graphics.Palette$Builder) self).mResizeMaxDimension;
                    if (i0 <= i3) { block = 6; continue; }
                case 5:
                    l1 = Double.doubleToRawLongBits((double) i3);
                    l3 = Double.doubleToRawLongBits((double) i0);
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l3));
                case 6:
                    l3 = 0L;
                    i0 = bridge.Runtime.cmpg(Double.longBitsToDouble(l1), Double.longBitsToDouble(l3));
                    if (i0 > 0) { block = 8; continue; }
                case 7:
                    return arg1;
                case 8:
                    i0 = ((api.android.graphics.Bitmap) arg1).getWidth();
                    l3 = Double.doubleToRawLongBits((double) i0);
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l1));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l3)));
                    i0 = (int) Double.longBitsToDouble(l3);
                    i3 = ((api.android.graphics.Bitmap) arg1).getHeight();
                    l3 = Double.doubleToRawLongBits((double) i3);
                    l3 = Double.doubleToRawLongBits(Double.longBitsToDouble(l3) * Double.longBitsToDouble(l1));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l3)));
                    i1 = (int) Double.longBitsToDouble(l1);
                    i2 = 0;
                    o2 = null;
                    arg1 = api.android.graphics.Bitmap.createScaledBitmap(arg1, i0, i1, i2);
                    return arg1;
            }
        }
    }

    /** addFilter(Landroidx/palette/graphics/Palette$Filter;)Landroidx/palette/graphics/Palette$Builder; */
    public static Object addFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.palette.graphics.Palette$Builder) self).mFilters;
                    ((api.java.util.List) o0).add(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** addTarget(Landroidx/palette/graphics/Target;)Landroidx/palette/graphics/Palette$Builder; */
    public static Object addTarget(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.Palette$Builder) self).mTargets;
                    i0 = ((api.java.util.List) o0).contains(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.palette.graphics.Palette$Builder) self).mTargets;
                    ((api.java.util.List) o0).add(arg1);
                case 2:
                    return self;
            }
        }
    }

    /** clearFilters()Landroidx/palette/graphics/Palette$Builder; */
    public static Object clearFilters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.palette.graphics.Palette$Builder) self).mFilters;
        ((api.java.util.List) o0).clear();
        return self;
    }

    /** clearRegion()Landroidx/palette/graphics/Palette$Builder; */
    public static Object clearRegion(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.palette.graphics.Palette$Builder) self).mRegion = o0;
        return self;
    }

    /** clearTargets()Landroidx/palette/graphics/Palette$Builder; */
    public static Object clearTargets(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.Palette$Builder) self).mTargets;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.List) o0).clear();
                case 2:
                    return self;
            }
        }
    }

    /** generate(Landroidx/palette/graphics/Palette$PaletteAsyncListener;)Landroid/os/AsyncTask; */
    public static Object generate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.palette.graphics.Palette$Builder$1.$allocate();
                    ((api.androidx.palette.graphics.Palette$Builder$1) o0).$init(self, arg1);
                    arg1 = api.android.os.AsyncTask.THREAD_POOL_EXECUTOR;
                    o1 = ((api.androidx.palette.graphics.Palette$Builder) self).mBitmap;
                    o1 = new api.android.graphics.Bitmap[] {(api.android.graphics.Bitmap) o1};
                    arg1 = ((api.android.os.AsyncTask) o0).executeOnExecutor(arg1, o1);
                    return arg1;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "listener can not be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** generate()Landroidx/palette/graphics/Palette; */
    public static Object generate$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.Palette$Builder) self).mBitmap;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    o0 = ((api.androidx.palette.graphics.Palette$Builder) self).scaleBitmapDown(o0);
                    o1 = ((api.androidx.palette.graphics.Palette$Builder) self).mRegion;
                    o2 = ((api.androidx.palette.graphics.Palette$Builder) self).mBitmap;
                    if (o0 == o2) { block = 4; continue; }
                case 2:
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    i2 = ((api.android.graphics.Bitmap) o0).getWidth();
                    l2 = Double.doubleToRawLongBits((double) i2);
                    o4 = ((api.androidx.palette.graphics.Palette$Builder) self).mBitmap;
                    i4 = ((api.android.graphics.Bitmap) o4).getWidth();
                    l4 = Double.doubleToRawLongBits((double) i4);
                    l2 = Double.doubleToRawLongBits(Double.longBitsToDouble(l2) / Double.longBitsToDouble(l4));
                    i4 = ((api.android.graphics.Rect) o1).left;
                    l4 = Double.doubleToRawLongBits((double) i4);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l2));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l4)));
                    i4 = (int) Double.longBitsToDouble(l4);
                    ((api.android.graphics.Rect) o1).left = i4;
                    i4 = ((api.android.graphics.Rect) o1).top;
                    l4 = Double.doubleToRawLongBits((double) i4);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l2));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l4)));
                    i4 = (int) Double.longBitsToDouble(l4);
                    ((api.android.graphics.Rect) o1).top = i4;
                    i4 = ((api.android.graphics.Rect) o1).right;
                    l4 = Double.doubleToRawLongBits((double) i4);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l2));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l4)));
                    i4 = (int) Double.longBitsToDouble(l4);
                    i5 = ((api.android.graphics.Bitmap) o0).getWidth();
                    i4 = api.java.lang.Math.min(i4, i5);
                    ((api.android.graphics.Rect) o1).right = i4;
                    i4 = ((api.android.graphics.Rect) o1).bottom;
                    l4 = Double.doubleToRawLongBits((double) i4);
                    l4 = Double.doubleToRawLongBits(Double.longBitsToDouble(l4) * Double.longBitsToDouble(l2));
                    l2 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l4)));
                    i2 = (int) Double.longBitsToDouble(l2);
                    i3 = ((api.android.graphics.Bitmap) o0).getHeight();
                    i2 = api.java.lang.Math.min(i2, i3);
                    ((api.android.graphics.Rect) o1).bottom = i2;
                case 4:
                    o1 = api.androidx.palette.graphics.ColorCutQuantizer.$allocate();
                    o2 = ((api.androidx.palette.graphics.Palette$Builder) self).getPixelsFromBitmap(o0);
                    i3 = ((api.androidx.palette.graphics.Palette$Builder) self).mMaxColors;
                    o4 = ((api.androidx.palette.graphics.Palette$Builder) self).mFilters;
                    i4 = ((api.java.util.List) o4).isEmpty();
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    i4 = 0;
                    o4 = null;
                    block = 7; continue;
                case 6:
                    o4 = ((api.androidx.palette.graphics.Palette$Builder) self).mFilters;
                    i5 = ((api.java.util.List) o4).size();
                    o5 = new api.androidx.palette.graphics.Palette$Filter[i5];
                    o4 = ((api.java.util.List) o4).toArray(o5);
                    o4 = bridge.Runtime.cast(o4, api.androidx.palette.graphics.Palette$Filter[].class);
                case 7:
                    ((api.androidx.palette.graphics.ColorCutQuantizer) o1).$init(o2, i3, o4);
                    o2 = ((api.androidx.palette.graphics.Palette$Builder) self).mBitmap;
                    if (o0 == o2) { block = 9; continue; }
                case 8:
                    ((api.android.graphics.Bitmap) o0).recycle();
                case 9:
                    o0 = ((api.androidx.palette.graphics.ColorCutQuantizer) o1).getQuantizedColors();
                    block = 11; continue;
                case 10:
                    o0 = ((api.androidx.palette.graphics.Palette$Builder) self).mSwatches;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o1 = api.androidx.palette.graphics.Palette.$allocate();
                    o2 = ((api.androidx.palette.graphics.Palette$Builder) self).mTargets;
                    ((api.androidx.palette.graphics.Palette) o1).$init(o0, o2);
                    ((api.androidx.palette.graphics.Palette) o1).generate();
                    return o1;
                case 12:
                    o0 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** maximumColorCount(I)Landroidx/palette/graphics/Palette$Builder; */
    public static Object maximumColorCount(Object self, int arg1) throws Throwable {
        ((api.androidx.palette.graphics.Palette$Builder) self).mMaxColors = arg1;
        return self;
    }

    /** resizeBitmapArea(I)Landroidx/palette/graphics/Palette$Builder; */
    public static Object resizeBitmapArea(Object self, int arg1) throws Throwable {
        ((api.androidx.palette.graphics.Palette$Builder) self).mResizeArea = arg1;
        arg1 = -1;
        ((api.androidx.palette.graphics.Palette$Builder) self).mResizeMaxDimension = arg1;
        return self;
    }

    /** resizeBitmapSize(I)Landroidx/palette/graphics/Palette$Builder; */
    public static Object resizeBitmapSize(Object self, int arg1) throws Throwable {
        ((api.androidx.palette.graphics.Palette$Builder) self).mResizeMaxDimension = arg1;
        arg1 = -1;
        ((api.androidx.palette.graphics.Palette$Builder) self).mResizeArea = arg1;
        return self;
    }

    /** setRegion(IIII)Landroidx/palette/graphics/Palette$Builder; */
    public static Object setRegion(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.palette.graphics.Palette$Builder) self).mBitmap;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.palette.graphics.Palette$Builder) self).mRegion;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.androidx.palette.graphics.Palette$Builder) self).mRegion = o0;
                case 3:
                    o0 = ((api.androidx.palette.graphics.Palette$Builder) self).mRegion;
                    o1 = ((api.androidx.palette.graphics.Palette$Builder) self).mBitmap;
                    i1 = ((api.android.graphics.Bitmap) o1).getWidth();
                    o2 = ((api.androidx.palette.graphics.Palette$Builder) self).mBitmap;
                    i2 = ((api.android.graphics.Bitmap) o2).getHeight();
                    i3 = 0;
                    o3 = null;
                    ((api.android.graphics.Rect) o0).set(i3, i3, i1, i2);
                    o0 = ((api.androidx.palette.graphics.Palette$Builder) self).mRegion;
                    arg1 = ((api.android.graphics.Rect) o0).intersect(arg1, arg2, arg3, arg4);
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "The given region must intersect with the Bitmap\'s dimensions.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 6:
                    return self;
            }
        }
    }
}
