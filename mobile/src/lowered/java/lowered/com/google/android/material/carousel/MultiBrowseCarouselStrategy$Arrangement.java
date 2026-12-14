package lowered.com.google.android.material.carousel;

/** com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement */
public final class MultiBrowseCarouselStrategy$Arrangement {
    public float cost;
    public int largeCount;
    public float largeSize;
    public int mediumCount;
    public float mediumSize;
    public int priority;
    public int smallCount;
    public float smallSize;

    /** <init>(IFFFIFIFIF)V */
    public static void initialize(Object self, int arg1, float arg2, float arg3, float arg4, int arg5, float arg6, int arg7, float arg8, int arg9, float arg10) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits8 = Float.floatToRawIntBits(arg8);
        int bits10 = Float.floatToRawIntBits(arg10);
        ((api.java.lang.Object) self).$init();
        ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).priority = arg1;
        arg1 = Float.floatToRawIntBits(api.androidx.core.math.MathUtils.clamp(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4)));
        ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallSize = Float.intBitsToFloat(arg1);
        ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallCount = arg5;
        ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumSize = Float.intBitsToFloat(bits6);
        ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumCount = arg7;
        ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeSize = Float.intBitsToFloat(bits8);
        ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeCount = arg9;
        ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).fit(Float.intBitsToFloat(bits10), Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits8));
        arg1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).cost(Float.intBitsToFloat(bits8)));
        ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).cost = Float.intBitsToFloat(arg1);
        return;
    }

    /** calculateLargeSize(FIFII)F */
    public static float calculateLargeSize(Object self, float arg1, int arg2, float arg3, int arg4, int arg5) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 <= 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    bits3 = 0;
                    oA3 = null;
                case 3:
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg4 = Float.floatToRawIntBits((float) arg4);
                    i0 = 0x40000000;
                    arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) / Float.intBitsToFloat(i0));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(arg4));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(bits3));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(arg2));
                    arg2 = Float.floatToRawIntBits((float) arg5);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(arg4));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(arg2));
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** cost(F)F */
    public static float cost(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).isValid();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    bits1 = 0x7f7fffff;
                    return Float.intBitsToFloat(bits1);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeSize);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits1)));
                    i0 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).priority;
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** fit(FFFF)V */
    public static void fit(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).getSpace());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    i1 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallCount;
                    i2 = 0;
                    o2 = null;
                    if (i1 <= 0) { block = 3; continue; }
                case 1:
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i3 <= 0) { block = 3; continue; }
                case 2:
                    bits2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallSize);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(bits2));
                    bits3 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits3)));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits3));
                    ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallSize = Float.intBitsToFloat(bits2);
                    block = 6; continue;
                case 3:
                    if (i1 <= 0) { block = 6; continue; }
                case 4:
                    bits3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (bits3 >= 0) { block = 6; continue; }
                case 5:
                    bits3 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallSize);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits3));
                    bits2 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits2)));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) + Float.intBitsToFloat(bits2));
                    ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallSize = Float.intBitsToFloat(bits3);
                case 6:
                    i5 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallCount;
                    i6 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallSize);
                    i7 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumCount;
                    i8 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeCount;
                    o3 = self;
                    i4 = bits1;
                    bits1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) o3).calculateLargeSize(Float.intBitsToFloat(i4), i5, Float.intBitsToFloat(i6), i7, i8));
                    ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeSize = Float.intBitsToFloat(bits1);
                    bits2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallSize);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits1));
                    bits3 = 0x40000000;
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(bits3));
                    ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumSize = Float.intBitsToFloat(bits2);
                    bits3 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumCount;
                    if (bits3 <= 0) { block = 11; continue; }
                case 7:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits4));
                    if (i0 == 0) { block = 11; continue; }
                case 8:
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits1));
                    bits1 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeCount;
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) * Float.intBitsToFloat(bits1));
                    bits1 = 0x3dcccccd;
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(bits1));
                    bits1 = Float.floatToRawIntBits((float) bits3);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(bits1));
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits4)));
                    bits1 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2)));
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits4), Float.intBitsToFloat(i2));
                    if (bits2 <= 0) { block = 10; continue; }
                case 9:
                    bits2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumSize);
                    bits3 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumCount;
                    bits3 = Float.floatToRawIntBits((float) bits3);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits3));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits3));
                    ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumSize = Float.intBitsToFloat(bits2);
                    bits2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeSize);
                    bits3 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeCount;
                    bits3 = Float.floatToRawIntBits((float) bits3);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits3));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits1));
                    ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeSize = Float.intBitsToFloat(bits2);
                    block = 11; continue;
                case 10:
                    bits2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumSize);
                    bits3 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumCount;
                    bits3 = Float.floatToRawIntBits((float) bits3);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits3));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits3));
                    ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumSize = Float.intBitsToFloat(bits2);
                    bits2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeSize);
                    bits3 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeCount;
                    bits3 = Float.floatToRawIntBits((float) bits3);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits3));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits1));
                    ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeSize = Float.intBitsToFloat(bits2);
                case 11:
                    return;
            }
        }
    }

    /** getSpace()F */
    public static float getSpace(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeSize);
        i1 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeCount;
        i1 = Float.floatToRawIntBits((float) i1);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumSize);
        i2 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumCount;
        i2 = Float.floatToRawIntBits((float) i2);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallSize);
        i2 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallCount;
        i2 = Float.floatToRawIntBits((float) i2);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
        return Float.intBitsToFloat(i0);
    }

    /** isValid()Z */
    public static int isValid(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeCount;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 <= 0) { block = 7; continue; }
                case 1:
                    i3 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallCount;
                    if (i3 <= 0) { block = 7; continue; }
                case 2:
                    i3 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumCount;
                    if (i3 <= 0) { block = 7; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeSize);
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumSize);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i3));
                    if (i0 <= 0) { block = 6; continue; }
                case 4:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallSize);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    i1 = i2;
                case 6:
                    return i1;
                case 7:
                    if (i0 <= 0) { block = 12; continue; }
                case 8:
                    i0 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallCount;
                    if (i0 <= 0) { block = 12; continue; }
                case 9:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeSize);
                    i3 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallSize);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i3));
                    if (i0 <= 0) { block = 11; continue; }
                case 10:
                    i1 = i2;
                case 11:
                    return i1;
                case 12:
                    return i2;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Arrangement [priority=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).priority;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", smallCount=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallCount;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", smallSize=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).smallSize);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
        o1 = ", mediumCount=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumCount;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", mediumSize=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).mediumSize);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
        o1 = ", largeCount=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeCount;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", largeSize=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).largeSize);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
        o1 = ", cost=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement) self).cost);
        ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(i1));
        o1 = "]";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
