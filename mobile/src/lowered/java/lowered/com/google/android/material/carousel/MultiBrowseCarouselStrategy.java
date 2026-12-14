package lowered.com.google.android.material.carousel;

/** com.google.android.material.carousel.MultiBrowseCarouselStrategy */
public final class MultiBrowseCarouselStrategy {
    /** [I */
    public static int[] MEDIUM_COUNTS;
    /** [I */
    public static int[] MEDIUM_COUNTS_COMPACT;
    public static final float MEDIUM_ITEM_FLEX_PERCENTAGE = 0x1.99999a0000000p-4f;
    /** [I */
    public static int[] SMALL_COUNTS;
    public boolean forceCompactArrangement;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        o1 = new int[] {i0};
        api.com.google.android.material.carousel.MultiBrowseCarouselStrategy.SMALL_COUNTS = o1;
        i1 = 0;
        o1 = null;
        o0 = new int[] {i0, i1};
        api.com.google.android.material.carousel.MultiBrowseCarouselStrategy.MEDIUM_COUNTS = o0;
        o0 = new int[] {i1};
        api.com.google.android.material.carousel.MultiBrowseCarouselStrategy.MEDIUM_COUNTS_COMPACT = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy) self).$init(i0);
        return;
    }

    /** <init>(Z)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.carousel.CarouselStrategy) self).$init();
        ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy) self).forceCompactArrangement = arg1;
        return;
    }

    /** findLowestCostArrangement(FFFF[IF[IF[I)Lcom/google/android/material/carousel/MultiBrowseCarouselStrategy$Arrangement; */
    public static Object findLowestCostArrangement(float arg1, float arg2, float arg3, float arg4, Object arg5, float arg6, Object arg7, float arg8, Object arg9) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg6);
        int bits7 = Float.floatToRawIntBits(arg8);
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o7 = null, o8 = null, o11 = null, o12 = null, o14 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0, i24 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg5;
                    o1 = arg7;
                    o2 = arg9;
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    i7 = 0;
                    o7 = null;
                case 1:
                    if (i7 >= i3) { block = 14; continue; }
                case 2:
                    i19 = ((int[]) o2)[i7];
                    i15 = java.lang.reflect.Array.getLength(o1);
                    i14 = 0;
                    o14 = null;
                case 3:
                    if (i14 >= i15) { block = 13; continue; }
                case 4:
                    i20 = ((int[]) o1)[i14];
                    i13 = java.lang.reflect.Array.getLength(o0);
                    i12 = 0;
                    o12 = null;
                case 5:
                    if (i12 >= i13) { block = 12; continue; }
                case 6:
                    i16 = ((int[]) o0)[i12];
                    o11 = api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement.$allocate();
                    o8 = o11;
                    i9 = i5;
                    i10 = bits1;
                    o6 = o11;
                    i11 = bits2;
                    i21 = i12;
                    i12 = bits3;
                    i22 = i13;
                    i13 = i16;
                    i23 = i14;
                    i14 = bits5;
                    i24 = i15;
                    i15 = i20;
                    i16 = bits7;
                    i17 = i19;
                    i18 = bits0;
                    ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o8).$init(i9, Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), i13, Float.intBitsToFloat(i14), i15, Float.intBitsToFloat(i16), i17, Float.intBitsToFloat(i18));
                    if (o4 == null) { block = 8; continue; }
                case 7:
                    i8 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o6).cost);
                    i9 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o4).cost);
                    i8 = bridge.Runtime.cmpg(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9));
                    if (i8 >= 0) { block = 11; continue; }
                case 8:
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o6).cost);
                    i8 = 0;
                    o8 = null;
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i8));
                    if (i4 != 0) { block = 10; continue; }
                case 9:
                    return o6;
                case 10:
                    o4 = o6;
                case 11:
                    i5 = i5 + 1;
                    i12 = i21 + 1;
                    i13 = i22;
                    i14 = i23;
                    i15 = i24;
                    block = 5; continue;
                case 12:
                    i23 = i14;
                    i24 = i15;
                    i14 = i23 + 1;
                    block = 3; continue;
                case 13:
                    i7 = i7 + 1;
                    block = 1; continue;
                case 14:
                    return o4;
            }
        }
    }

    /** getExtraSmallSize(Landroid/content/Context;)F */
    public static float getExtraSmallSize(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        arg1 = ((api.android.content.Context) arg1).getResources();
        i0 = api.com.google.android.material.R$dimen.m3_carousel_gone_size;
        iA1 = Float.floatToRawIntBits(((api.android.content.res.Resources) arg1).getDimension(i0));
        return Float.intBitsToFloat(iA1);
    }

    /** getSmallSizeMax(Landroid/content/Context;)F */
    public static float getSmallSizeMax(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        arg1 = ((api.android.content.Context) arg1).getResources();
        i0 = api.com.google.android.material.R$dimen.m3_carousel_small_item_size_max;
        iA1 = Float.floatToRawIntBits(((api.android.content.res.Resources) arg1).getDimension(i0));
        return Float.intBitsToFloat(iA1);
    }

    /** getSmallSizeMin(Landroid/content/Context;)F */
    public static float getSmallSizeMin(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        arg1 = ((api.android.content.Context) arg1).getResources();
        i0 = api.com.google.android.material.R$dimen.m3_carousel_small_item_size_min;
        iA1 = Float.floatToRawIntBits(((api.android.content.res.Resources) arg1).getDimension(i0));
        return Float.intBitsToFloat(iA1);
    }

    /** maxValue([I)I */
    public static int maxValue(Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = -2147483648;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    i3 = ((int[]) arg1)[i2];
                    if (i3 <= i1) { block = 4; continue; }
                case 3:
                    i1 = i3;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** onFirstChildMeasuredWithMargins(Lcom/google/android/material/carousel/Carousel;Landroid/view/View;)Lcom/google/android/material/carousel/KeylineState; */
    public static Object onFirstChildMeasuredWithMargins(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0;
        long l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = ((api.com.google.android.material.carousel.Carousel) arg1).getContainerWidth();
                    i2 = Float.floatToRawIntBits((float) i1);
                    o1 = ((api.android.view.View) arg2).getLayoutParams();
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.RecyclerView$LayoutParams.class);
                    i3 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).leftMargin;
                    i1 = ((api.android.view.ViewGroup$MarginLayoutParams) o1).rightMargin;
                    i3 = i3 + i1;
                    i1 = Float.floatToRawIntBits((float) i3);
                    o3 = ((api.android.view.View) arg2).getContext();
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy) o0).getSmallSizeMin(o3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i1));
                    o3 = ((api.android.view.View) arg2).getContext();
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy) o0).getSmallSizeMax(o3));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i1));
                    i3 = ((api.android.view.View) arg2).getMeasuredWidth();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i1));
                    i9 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i6), Float.intBitsToFloat(i2)));
                    i6 = 0x40400000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i6));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i1));
                    o6 = ((api.android.view.View) arg2).getContext();
                    i6 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy) o0).getSmallSizeMin(o6));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i1));
                    o7 = ((api.android.view.View) arg2).getContext();
                    i7 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy) o0).getSmallSizeMax(o7));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i1));
                    i3 = Float.floatToRawIntBits(api.androidx.core.math.MathUtils.clamp(Float.intBitsToFloat(i3), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) + Float.intBitsToFloat(i3));
                    i11 = 0x40000000;
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i11));
                    o6 = api.com.google.android.material.carousel.MultiBrowseCarouselStrategy.SMALL_COUNTS;
                    i8 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy) o0).forceCompactArrangement;
                    if (i8 == 0) { block = 2; continue; }
                case 1:
                    o8 = api.com.google.android.material.carousel.MultiBrowseCarouselStrategy.MEDIUM_COUNTS_COMPACT;
                    block = 3; continue;
                case 2:
                    o8 = api.com.google.android.material.carousel.MultiBrowseCarouselStrategy.MEDIUM_COUNTS;
                case 3:
                    i10 = api.com.google.android.material.carousel.MultiBrowseCarouselStrategy.maxValue(o8);
                    i10 = Float.floatToRawIntBits((float) i10);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i7));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i10));
                    i12 = api.com.google.android.material.carousel.MultiBrowseCarouselStrategy.maxValue(o6);
                    i12 = Float.floatToRawIntBits((float) i12);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i12) * Float.intBitsToFloat(i5));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) - Float.intBitsToFloat(i12));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) / Float.intBitsToFloat(i9));
                    l12 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i10));
                    l12 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l12)));
                    l14 = 4607182418800017408L;
                    l12 = Double.doubleToRawLongBits(api.java.lang.Math.max(Double.longBitsToDouble(l14), Double.longBitsToDouble(l12)));
                    i10 = (int) Double.longBitsToDouble(l12);
                    i12 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i9));
                    l12 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i12));
                    l12 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l12)));
                    i12 = (int) Double.longBitsToDouble(l12);
                    i10 = i12 - i10;
                    i10 = i10 + 1;
                    o13 = new int[i10];
                    i14 = 0;
                    o14 = null;
                    i15 = i14;
                case 4:
                    if (i15 >= i10) { block = 6; continue; }
                case 5:
                    i16 = i12 - i15;
                    ((int[]) o13)[i15] = i16;
                    i15 = i15 + 1;
                    block = 4; continue;
                case 6:
                    o10 = o13;
                    o2 = api.com.google.android.material.carousel.MultiBrowseCarouselStrategy.findLowestCostArrangement(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6, Float.intBitsToFloat(i7), o8, Float.intBitsToFloat(i9), o10);
                    o3 = ((api.android.view.View) arg2).getContext();
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy) o0).getExtraSmallSize(o3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i11));
                    i5 = 0;
                    o5 = null;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i4));
                    i7 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).largeSize);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i11));
                    i16 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i5));
                    i5 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).largeCount;
                    i5 = i5 + -1;
                    i5 = api.java.lang.Math.max(i14, i5);
                    i5 = Float.floatToRawIntBits((float) i5);
                    i7 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).largeSize);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i7));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i16) + Float.intBitsToFloat(i5));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i11));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i5));
                    i8 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).mediumCount;
                    if (i8 <= 0) { block = 8; continue; }
                case 7:
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).mediumSize);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i11));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i7));
                case 8:
                    if (i8 <= 0) { block = 10; continue; }
                case 9:
                    i7 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).mediumSize);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i11));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i5));
                case 10:
                    i8 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).smallCount;
                    if (i8 <= 0) { block = 12; continue; }
                case 11:
                    i8 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).smallSize);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i11));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i8));
                    block = 13; continue;
                case 12:
                    i7 = i5;
                case 13:
                    i8 = ((api.com.google.android.material.carousel.Carousel) arg1).getContainerWidth();
                    i8 = Float.floatToRawIntBits((float) i8);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) + Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).largeSize);
                    i4 = Float.floatToRawIntBits(api.com.google.android.material.carousel.CarouselStrategy.getChildMaskPercentage(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i1)));
                    i9 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).smallSize);
                    i10 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).largeSize);
                    i9 = Float.floatToRawIntBits(api.com.google.android.material.carousel.CarouselStrategy.getChildMaskPercentage(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10), Float.intBitsToFloat(i1)));
                    i10 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).mediumSize);
                    i11 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).largeSize);
                    i1 = Float.floatToRawIntBits(api.com.google.android.material.carousel.CarouselStrategy.getChildMaskPercentage(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat(i1)));
                    o10 = api.com.google.android.material.carousel.KeylineState$Builder.$allocate();
                    i11 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).largeSize);
                    ((api.com.google.android.material.carousel.KeylineState$Builder) o10).$init(Float.intBitsToFloat(i11));
                    o15 = ((api.com.google.android.material.carousel.KeylineState$Builder) o10).addKeyline(Float.intBitsToFloat(i6), Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                    i6 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).largeSize);
                    i10 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).largeCount;
                    i20 = 1;
                    i17 = 0;
                    o17 = null;
                    i18 = i6;
                    i19 = i10;
                    o6 = ((api.com.google.android.material.carousel.KeylineState$Builder) o15).addKeylineRange(Float.intBitsToFloat(i16), Float.intBitsToFloat(i17), Float.intBitsToFloat(i18), i19, i20);
                    i10 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).mediumCount;
                    if (i10 <= 0) { block = 15; continue; }
                case 14:
                    i10 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).mediumSize);
                    ((api.com.google.android.material.carousel.KeylineState$Builder) o6).addKeyline(Float.intBitsToFloat(i5), Float.intBitsToFloat(i1), Float.intBitsToFloat(i10));
                case 15:
                    i1 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).smallCount;
                    if (i1 <= 0) { block = 17; continue; }
                case 16:
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o2).smallSize);
                    ((api.com.google.android.material.carousel.KeylineState$Builder) o6).addKeylineRange(Float.intBitsToFloat(i7), Float.intBitsToFloat(i9), Float.intBitsToFloat(i2), i1);
                case 17:
                    ((api.com.google.android.material.carousel.KeylineState$Builder) o6).addKeyline(Float.intBitsToFloat(i8), Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                    o1 = ((api.com.google.android.material.carousel.KeylineState$Builder) o6).build();
                    return o1;
            }
        }
    }
}
