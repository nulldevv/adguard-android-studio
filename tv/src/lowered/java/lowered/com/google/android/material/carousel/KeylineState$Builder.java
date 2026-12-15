package lowered.com.google.android.material.carousel;

/** KeylineState.java (com.google.android.material.carousel.KeylineState$Builder) */
public final class KeylineState$Builder {
    public static final int NO_INDEX = -1;
    public static final float UNKNOWN_LOC = 0x1.0000000000000p-149f;
    public int firstFocalKeylineIndex;
    public float itemSize;
    public int lastFocalKeylineIndex;
    public float lastKeylineMaskedSize;
    /** Lcom/google/android/material/carousel/KeylineState$Keyline; */
    public Object tmpFirstFocalKeyline;
    /** Ljava/util/List; */
    public Object tmpKeylines;
    /** Lcom/google/android/material/carousel/KeylineState$Keyline; */
    public Object tmpLastFocalKeyline;

    /** <init>(F)V */
    public static void initialize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.google.android.material.carousel.KeylineState$Builder) self).tmpKeylines = o0;
        i0 = -1;
        ((api.com.google.android.material.carousel.KeylineState$Builder) self).firstFocalKeylineIndex = i0;
        ((api.com.google.android.material.carousel.KeylineState$Builder) self).lastFocalKeylineIndex = i0;
        i0 = 0;
        o0 = null;
        ((api.com.google.android.material.carousel.KeylineState$Builder) self).lastKeylineMaskedSize = Float.intBitsToFloat(i0);
        ((api.com.google.android.material.carousel.KeylineState$Builder) self).itemSize = Float.intBitsToFloat(bits1);
        return;
    }

    /** calculateKeylineLocationForItemPosition(FFII)F */
    public static float calculateKeylineLocationForItemPosition(float arg1, float arg2, int arg3, int arg4) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        arg3 = Float.floatToRawIntBits((float) arg3);
        arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) * Float.intBitsToFloat(bits1));
        bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) - Float.intBitsToFloat(arg3));
        arg3 = Float.floatToRawIntBits((float) arg4);
        arg3 = Float.floatToRawIntBits(Float.intBitsToFloat(arg3) * Float.intBitsToFloat(bits1));
        bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) + Float.intBitsToFloat(arg3));
        return Float.intBitsToFloat(bits0);
    }

    /** addKeyline(FFF)Lcom/google/android/material/carousel/KeylineState$Builder; */
    public static Object addKeyline(Object self, float arg1, float arg2, float arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA1 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).addKeyline(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), i0);
        return oA1;
    }

    /** addKeyline(FFFZ)Lcom/google/android/material/carousel/KeylineState$Builder; */
    public static Object addKeyline$2(Object self, float arg1, float arg2, float arg3, int arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits3), Float.intBitsToFloat(i0));
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.google.android.material.carousel.KeylineState$Keyline.$allocate();
                    i1 = 1;
                    ((api.com.google.android.material.carousel.KeylineState$Keyline) o0).$init(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    if (arg4 == 0) { block = 12; continue; }
                case 3:
                    oA1 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).tmpFirstFocalKeyline;
                    if (oA1 != null) { block = 5; continue; }
                case 4:
                    ((api.com.google.android.material.carousel.KeylineState$Builder) self).tmpFirstFocalKeyline = o0;
                    oA1 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).tmpKeylines;
                    bits1 = ((api.java.util.List) oA1).size();
                    ((api.com.google.android.material.carousel.KeylineState$Builder) self).firstFocalKeylineIndex = bits1;
                case 5:
                    bits1 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).lastFocalKeylineIndex;
                    bits2 = -1;
                    if (bits1 == bits2) { block = 9; continue; }
                case 6:
                    oA1 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).tmpKeylines;
                    bits1 = ((api.java.util.List) oA1).size();
                    bits2 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).lastFocalKeylineIndex;
                    bits1 = bits1 - bits2;
                    bits2 = 1;
                    if (bits1 > bits2) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 9:
                    oA1 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).tmpFirstFocalKeyline;
                    bits1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) oA1).maskedItemSize);
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits1));
                    if (bits1 != 0) { block = 11; continue; }
                case 10:
                    ((api.com.google.android.material.carousel.KeylineState$Builder) self).tmpLastFocalKeyline = o0;
                    oA1 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).tmpKeylines;
                    bits1 = ((api.java.util.List) oA1).size();
                    ((api.com.google.android.material.carousel.KeylineState$Builder) self).lastFocalKeylineIndex = bits1;
                    block = 20; continue;
                case 11:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Keylines that are marked as focal must all have the same masked item size.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 12:
                    oA1 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).tmpFirstFocalKeyline;
                    if (oA1 != null) { block = 16; continue; }
                case 13:
                    bits1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).maskedItemSize);
                    bits2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Builder) self).lastKeylineMaskedSize);
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (bits1 < 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Keylines before the first focal keyline must be ordered by incrementing masked item size.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 16:
                    oA1 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).tmpLastFocalKeyline;
                    if (oA1 == null) { block = 20; continue; }
                case 17:
                    bits1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).maskedItemSize);
                    bits2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Builder) self).lastKeylineMaskedSize);
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (bits1 > 0) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Keylines after the last focal keyline must be ordered by decreasing masked item size.";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 20:
                    bits1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).maskedItemSize);
                    ((api.com.google.android.material.carousel.KeylineState$Builder) self).lastKeylineMaskedSize = Float.intBitsToFloat(bits1);
                    oA1 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).tmpKeylines;
                    ((api.java.util.List) oA1).add(o0);
                    return self;
            }
        }
    }

    /** addKeylineRange(FFFI)Lcom/google/android/material/carousel/KeylineState$Builder; */
    public static Object addKeylineRange(Object self, float arg1, float arg2, float arg3, int arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o5 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        i1 = bits1;
        i2 = bits2;
        i3 = bits3;
        i4 = arg4;
        oA1 = ((api.com.google.android.material.carousel.KeylineState$Builder) o0).addKeylineRange(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), i4, i5);
        return oA1;
    }

    /** addKeylineRange(FFFIZ)Lcom/google/android/material/carousel/KeylineState$Builder; */
    public static Object addKeylineRange$2(Object self, float arg1, float arg2, float arg3, int arg4, int arg5) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 <= 0) { block = 6; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits3), Float.intBitsToFloat(i0));
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (i0 >= arg4) { block = 6; continue; }
                case 5:
                    i1 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits3));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(bits1));
                    ((api.com.google.android.material.carousel.KeylineState$Builder) self).addKeyline(Float.intBitsToFloat(i1), Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), arg5);
                    i0 = i0 + 1;
                    block = 4; continue;
                case 6:
                    return self;
            }
        }
    }

    /** build()Lcom/google/android/material/carousel/KeylineState; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).tmpFirstFocalKeyline;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                    i0 = 0;
                    o0 = null;
                case 2:
                    o1 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).tmpKeylines;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 4; continue; }
                case 3:
                    o1 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).tmpKeylines;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    o2 = api.com.google.android.material.carousel.KeylineState$Keyline.$allocate();
                    o4 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).tmpFirstFocalKeyline;
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o4).locOffset);
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Builder) self).itemSize);
                    i6 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).firstFocalKeylineIndex;
                    i4 = Float.floatToRawIntBits(api.com.google.android.material.carousel.KeylineState$Builder.calculateKeylineLocationForItemPosition(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), i6, i0));
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).locOffset);
                    i6 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).mask);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).maskedItemSize);
                    ((api.com.google.android.material.carousel.KeylineState$Keyline) o2).$init(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i1));
                    ((api.java.util.List) o3).add(o2);
                    i0 = i0 + 1;
                    block = 2; continue;
                case 4:
                    o0 = api.com.google.android.material.carousel.KeylineState.$allocate();
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Builder) self).itemSize);
                    i4 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).firstFocalKeylineIndex;
                    i5 = ((api.com.google.android.material.carousel.KeylineState$Builder) self).lastFocalKeylineIndex;
                    i6 = 0;
                    o6 = null;
                    o1 = o0;
                    ((api.com.google.android.material.carousel.KeylineState) o1).$init(Float.intBitsToFloat(i2), o3, i4, i5, o6);
                    return o0;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "There must be a keyline marked as focal.";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
