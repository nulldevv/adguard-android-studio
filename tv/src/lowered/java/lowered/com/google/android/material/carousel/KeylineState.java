package lowered.com.google.android.material.carousel;

/** KeylineState.java (com.google.android.material.carousel.KeylineState) */
public final class KeylineState {
    public int firstFocalKeylineIndex;
    public float itemSize;
    /** Ljava/util/List; */
    public Object keylines;
    public int lastFocalKeylineIndex;

    /** <init>(FLjava/util/List;II)V */
    public static void initialize(Object self, float arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        ((api.java.lang.Object) self).$init();
        ((api.com.google.android.material.carousel.KeylineState) self).itemSize = Float.intBitsToFloat(bits1);
        oA1 = api.java.util.Collections.unmodifiableList(arg2);
        ((api.com.google.android.material.carousel.KeylineState) self).keylines = oA1;
        ((api.com.google.android.material.carousel.KeylineState) self).firstFocalKeylineIndex = arg3;
        ((api.com.google.android.material.carousel.KeylineState) self).lastFocalKeylineIndex = arg4;
        return;
    }

    /** <init>(FLjava/util/List;IILcom/google/android/material/carousel/KeylineState$1;)V */
    public static void initialize$2(Object self, float arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.google.android.material.carousel.KeylineState) self).$init(Float.intBitsToFloat(bits1), arg2, arg3, arg4);
        return;
    }

    /** lerp(Lcom/google/android/material/carousel/KeylineState;Lcom/google/android/material/carousel/KeylineState;F)Lcom/google/android/material/carousel/KeylineState; */
    public static Object lerp(Object arg1, Object arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) arg1).getItemSize());
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) arg2).getItemSize());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.carousel.KeylineState) arg1).getKeylines();
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg2).getKeylines();
                    i2 = ((api.java.util.List) o0).size();
                    i3 = ((api.java.util.List) o1).size();
                    if (i2 != i3) { block = 6; continue; }
                case 2:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    i3 = 0;
                    o3 = null;
                case 3:
                    o4 = ((api.com.google.android.material.carousel.KeylineState) arg1).getKeylines();
                    i4 = ((api.java.util.List) o4).size();
                    if (i3 >= i4) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.List) o0).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    o5 = ((api.java.util.List) o1).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    o4 = api.com.google.android.material.carousel.KeylineState$Keyline.lerp(o4, o5, Float.intBitsToFloat(bits2));
                    ((api.java.util.List) o2).add(o4);
                    i3 = i3 + 1;
                    block = 3; continue;
                case 5:
                    i0 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstFocalKeylineIndex();
                    i1 = ((api.com.google.android.material.carousel.KeylineState) arg2).getFirstFocalKeylineIndex();
                    i0 = api.com.google.android.material.animation.AnimationUtils.lerp(i0, i1, Float.intBitsToFloat(bits2));
                    i1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getLastFocalKeylineIndex();
                    iA1 = ((api.com.google.android.material.carousel.KeylineState) arg2).getLastFocalKeylineIndex();
                    iA1 = api.com.google.android.material.animation.AnimationUtils.lerp(i1, iA1, Float.intBitsToFloat(bits2));
                    oA2 = api.com.google.android.material.carousel.KeylineState.$allocate();
                    iA0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) arg1).getItemSize());
                    ((api.com.google.android.material.carousel.KeylineState) oA2).$init(Float.intBitsToFloat(iA0), o2, i0, iA1);
                    return oA2;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Keylines being linearly interpolated must have the same number of keylines.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Keylines being linearly interpolated must have the same item size.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** reverse(Lcom/google/android/material/carousel/KeylineState;)Lcom/google/android/material/carousel/KeylineState; */
    public static Object reverse(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.carousel.KeylineState$Builder.$allocate();
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) arg1).getItemSize());
                    ((api.com.google.android.material.carousel.KeylineState$Builder) o0).$init(Float.intBitsToFloat(i1));
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstKeyline();
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).locOffset);
                    o2 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstKeyline();
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o2).maskedItemSize);
                    i3 = 0x40000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    o2 = ((api.com.google.android.material.carousel.KeylineState) arg1).getKeylines();
                    i2 = ((api.java.util.List) o2).size();
                    i4 = 1;
                    i2 = i2 - i4;
                case 1:
                    if (i2 < 0) { block = 7; continue; }
                case 2:
                    o5 = ((api.com.google.android.material.carousel.KeylineState) arg1).getKeylines();
                    o5 = ((api.java.util.List) o5).get(i2);
                    o5 = bridge.Runtime.cast(o5, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    i6 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o5).maskedItemSize);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i3));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i1));
                    i7 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstFocalKeylineIndex();
                    if (i2 < i7) { block = 5; continue; }
                case 3:
                    i7 = ((api.com.google.android.material.carousel.KeylineState) arg1).getLastFocalKeylineIndex();
                    if (i2 > i7) { block = 5; continue; }
                case 4:
                    i7 = i4;
                    block = 6; continue;
                case 5:
                    i7 = 0;
                    o7 = null;
                case 6:
                    i8 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o5).mask);
                    i9 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o5).maskedItemSize);
                    ((api.com.google.android.material.carousel.KeylineState$Builder) o0).addKeyline(Float.intBitsToFloat(i6), Float.intBitsToFloat(i8), Float.intBitsToFloat(i9), i7);
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o5).maskedItemSize);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i5));
                    i2 = i2 + -1;
                    block = 1; continue;
                case 7:
                    arg1 = ((api.com.google.android.material.carousel.KeylineState$Builder) o0).build();
                    return arg1;
            }
        }
    }

    /** getFirstFocalKeyline()Lcom/google/android/material/carousel/KeylineState$Keyline; */
    public static Object getFirstFocalKeyline(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.carousel.KeylineState) self).keylines;
        i1 = ((api.com.google.android.material.carousel.KeylineState) self).firstFocalKeylineIndex;
        o0 = ((api.java.util.List) o0).get(i1);
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.carousel.KeylineState$Keyline.class);
        return o0;
    }

    /** getFirstFocalKeylineIndex()I */
    public static int getFirstFocalKeylineIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.carousel.KeylineState) self).firstFocalKeylineIndex;
        return i0;
    }

    /** getFirstKeyline()Lcom/google/android/material/carousel/KeylineState$Keyline; */
    public static Object getFirstKeyline(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.carousel.KeylineState) self).keylines;
        i1 = 0;
        o1 = null;
        o0 = ((api.java.util.List) o0).get(i1);
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.carousel.KeylineState$Keyline.class);
        return o0;
    }

    /** getItemSize()F */
    public static float getItemSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) self).itemSize);
        return Float.intBitsToFloat(i0);
    }

    /** getKeylines()Ljava/util/List; */
    public static Object getKeylines(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.carousel.KeylineState) self).keylines;
        return o0;
    }

    /** getLastFocalKeyline()Lcom/google/android/material/carousel/KeylineState$Keyline; */
    public static Object getLastFocalKeyline(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.carousel.KeylineState) self).keylines;
        i1 = ((api.com.google.android.material.carousel.KeylineState) self).lastFocalKeylineIndex;
        o0 = ((api.java.util.List) o0).get(i1);
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.carousel.KeylineState$Keyline.class);
        return o0;
    }

    /** getLastFocalKeylineIndex()I */
    public static int getLastFocalKeylineIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.carousel.KeylineState) self).lastFocalKeylineIndex;
        return i0;
    }

    /** getLastKeyline()Lcom/google/android/material/carousel/KeylineState$Keyline; */
    public static Object getLastKeyline(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.carousel.KeylineState) self).keylines;
        i1 = ((api.java.util.List) o0).size();
        i1 = i1 + -1;
        o0 = ((api.java.util.List) o0).get(i1);
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.carousel.KeylineState$Keyline.class);
        return o0;
    }
}
