package lowered.com.google.android.material.carousel;

/** KeylineStateList.java (com.google.android.material.carousel.KeylineStateList) */
public final class KeylineStateList {
    public static final int NO_INDEX = -1;
    /** Lcom/google/android/material/carousel/KeylineState; */
    public Object defaultState;
    public float leftShiftRange;
    /** Ljava/util/List; */
    public Object leftStateSteps;
    /** [F */
    public float[] leftStateStepsInterpolationPoints;
    public float rightShiftRange;
    /** Ljava/util/List; */
    public Object rightStateSteps;
    /** [F */
    public float[] rightStateStepsInterpolationPoints;

    /** <init>(Lcom/google/android/material/carousel/KeylineState;Ljava/util/List;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.com.google.android.material.carousel.KeylineStateList) self).defaultState = arg1;
        o0 = api.java.util.Collections.unmodifiableList(arg2);
        ((api.com.google.android.material.carousel.KeylineStateList) self).leftStateSteps = o0;
        o0 = api.java.util.Collections.unmodifiableList(arg3);
        ((api.com.google.android.material.carousel.KeylineStateList) self).rightStateSteps = o0;
        i0 = ((api.java.util.List) arg2).size();
        i1 = 1;
        i0 = i0 - i1;
        o0 = ((api.java.util.List) arg2).get(i0);
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.carousel.KeylineState.class);
        o0 = ((api.com.google.android.material.carousel.KeylineState) o0).getFirstKeyline();
        i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).loc);
        o2 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstKeyline();
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o2).loc);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
        ((api.com.google.android.material.carousel.KeylineStateList) self).leftShiftRange = Float.intBitsToFloat(i0);
        arg1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getLastKeyline();
        iA1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) arg1).loc);
        i2 = ((api.java.util.List) arg3).size();
        i2 = i2 - i1;
        o2 = ((api.java.util.List) arg3).get(i2);
        o2 = bridge.Runtime.cast(o2, api.com.google.android.material.carousel.KeylineState.class);
        o2 = ((api.com.google.android.material.carousel.KeylineState) o2).getLastKeyline();
        i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o2).loc);
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i2));
        ((api.com.google.android.material.carousel.KeylineStateList) self).rightShiftRange = Float.intBitsToFloat(iA1);
        arg2 = api.com.google.android.material.carousel.KeylineStateList.getStateStepInterpolationPoints(Float.intBitsToFloat(i0), arg2, i1);
        ((api.com.google.android.material.carousel.KeylineStateList) self).leftStateStepsInterpolationPoints = arg2;
        iA2 = 0;
        arg2 = null;
        arg1 = api.com.google.android.material.carousel.KeylineStateList.getStateStepInterpolationPoints(Float.intBitsToFloat(iA1), arg3, iA2);
        ((api.com.google.android.material.carousel.KeylineStateList) self).rightStateStepsInterpolationPoints = arg1;
        return;
    }

    /** findFirstInBoundsKeylineIndex(Lcom/google/android/material/carousel/KeylineState;)I */
    public static int findFirstInBoundsKeylineIndex(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getKeylines();
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getKeylines();
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).locOffset);
                    i2 = 0;
                    o2 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 < 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** findFirstIndexAfterLastFocalKeylineWithMask(Lcom/google/android/material/carousel/KeylineState;F)I */
    public static int findFirstIndexAfterLastFocalKeylineWithMask(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.KeylineState) arg1).getLastFocalKeylineIndex();
                case 1:
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getKeylines();
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getKeylines();
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).mask);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getKeylines();
                    iA0 = ((api.java.util.List) arg1).size();
                    iA0 = iA0 + -1;
                    return iA0;
            }
        }
    }

    /** findLastInBoundsKeylineIndex(Lcom/google/android/material/carousel/Carousel;Lcom/google/android/material/carousel/KeylineState;)I */
    public static int findLastInBoundsKeylineIndex(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.carousel.KeylineState) arg2).getKeylines();
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg2).getKeylines();
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).locOffset);
                    i2 = ((api.com.google.android.material.carousel.Carousel) arg1).getContainerWidth();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i1 > 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    iA0 = -1;
                    return iA0;
            }
        }
    }

    /** findLastIndexBeforeFirstFocalKeylineWithMask(Lcom/google/android/material/carousel/KeylineState;F)I */
    public static int findLastIndexBeforeFirstFocalKeylineWithMask(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstFocalKeylineIndex();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getKeylines();
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).mask);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** from(Lcom/google/android/material/carousel/Carousel;Lcom/google/android/material/carousel/KeylineState;)Lcom/google/android/material/carousel/KeylineStateList; */
    public static Object from(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.carousel.KeylineStateList.$allocate();
        o1 = api.com.google.android.material.carousel.KeylineStateList.getStateStepsLeft(arg2);
        arg1 = api.com.google.android.material.carousel.KeylineStateList.getStateStepsRight(arg1, arg2);
        ((api.com.google.android.material.carousel.KeylineStateList) o0).$init(arg2, o1, arg1);
        return o0;
    }

    /** getStateStepInterpolationPoints(FLjava/util/List;Z)[F */
    public static Object getStateStepInterpolationPoints(float arg1, Object arg2, int arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        Object o1 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    o1 = new float[i0];
                    i2 = 1;
                case 1:
                    if (i2 >= i0) { block = 9; continue; }
                case 2:
                    i3 = i2 + -1;
                    o4 = ((api.java.util.List) arg2).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.com.google.android.material.carousel.KeylineState.class);
                    o5 = ((api.java.util.List) arg2).get(i2);
                    o5 = bridge.Runtime.cast(o5, api.com.google.android.material.carousel.KeylineState.class);
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    o5 = ((api.com.google.android.material.carousel.KeylineState) o5).getFirstKeyline();
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o5).loc);
                    o4 = ((api.com.google.android.material.carousel.KeylineState) o4).getFirstKeyline();
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o4).loc);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i4));
                    block = 5; continue;
                case 4:
                    o4 = ((api.com.google.android.material.carousel.KeylineState) o4).getLastKeyline();
                    i4 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o4).loc);
                    o5 = ((api.com.google.android.material.carousel.KeylineState) o5).getLastKeyline();
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o5).loc);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5));
                case 5:
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(bits0));
                    i4 = i0 + -1;
                    if (i2 != i4) { block = 7; continue; }
                case 6:
                    i3 = 0x3f800000;
                    block = 8; continue;
                case 7:
                    i3 = Float.floatToRawIntBits(((float[]) o1)[i3]);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5));
                case 8:
                    ((float[]) o1)[i2] = Float.intBitsToFloat(i3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    return o1;
            }
        }
    }

    /** getStateStepsLeft(Lcom/google/android/material/carousel/KeylineState;)Ljava/util/List; */
    public static Object getStateStepsLeft(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.java.util.List) o0).add(arg1);
                    i7 = api.com.google.android.material.carousel.KeylineStateList.findFirstInBoundsKeylineIndex(arg1);
                    i1 = api.com.google.android.material.carousel.KeylineStateList.isFirstFocalItemAtLeftOfContainer(arg1);
                    if (i1 != 0) { block = 8; continue; }
                case 1:
                    i1 = -1;
                    if (i7 != i1) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    i1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstFocalKeylineIndex();
                    i1 = i1 + -1;
                    i8 = i1 - i7;
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstKeyline();
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).locOffset);
                    o2 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstKeyline();
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o2).maskedItemSize);
                    i3 = 0x40000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    i1 = 0;
                    o1 = null;
                    i10 = i1;
                case 4:
                    if (i10 > i8) { block = 8; continue; }
                case 5:
                    i1 = ((api.java.util.List) o0).size();
                    i1 = i1 + -1;
                    o1 = ((api.java.util.List) o0).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.carousel.KeylineState.class);
                    i2 = i7 + i10;
                    o3 = ((api.com.google.android.material.carousel.KeylineState) arg1).getKeylines();
                    i3 = ((api.java.util.List) o3).size();
                    i3 = i3 + -1;
                    i2 = i2 + -1;
                    if (i2 < 0) { block = 7; continue; }
                case 6:
                    o3 = ((api.com.google.android.material.carousel.KeylineState) arg1).getKeylines();
                    o2 = ((api.java.util.List) o3).get(i2);
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o2).mask);
                    i2 = api.com.google.android.material.carousel.KeylineStateList.findFirstIndexAfterLastFocalKeylineWithMask(o1, Float.intBitsToFloat(i2));
                    i2 = i2 + -1;
                    i3 = i2;
                case 7:
                    i2 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstFocalKeylineIndex();
                    i2 = i2 - i10;
                    i5 = i2 + -1;
                    i2 = ((api.com.google.android.material.carousel.KeylineState) arg1).getLastFocalKeylineIndex();
                    i2 = i2 - i10;
                    i6 = i2 + -1;
                    i2 = i7;
                    i4 = i9;
                    o1 = api.com.google.android.material.carousel.KeylineStateList.moveKeylineAndCreateKeylineState(o1, i2, i3, Float.intBitsToFloat(i4), i5, i6);
                    ((api.java.util.List) o0).add(o1);
                    i10 = i10 + 1;
                    block = 4; continue;
                case 8:
                    return o0;
            }
        }
    }

    /** getStateStepsRight(Lcom/google/android/material/carousel/Carousel;Lcom/google/android/material/carousel/KeylineState;)Ljava/util/List; */
    public static Object getStateStepsRight(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.java.util.List) o0).add(arg2);
                    i7 = api.com.google.android.material.carousel.KeylineStateList.findLastInBoundsKeylineIndex(arg1, arg2);
                    iA0 = api.com.google.android.material.carousel.KeylineStateList.isLastFocalItemAtRightOfContainer(arg1, arg2);
                    if (iA0 != 0) { block = 9; continue; }
                case 1:
                    iA0 = -1;
                    if (i7 != iA0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    iA0 = ((api.com.google.android.material.carousel.KeylineState) arg2).getLastFocalKeylineIndex();
                    iA0 = i7 - iA0;
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg2).getFirstKeyline();
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).locOffset);
                    o2 = ((api.com.google.android.material.carousel.KeylineState) arg2).getFirstKeyline();
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o2).maskedItemSize);
                    i3 = 0x40000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    i9 = 0;
                    o9 = null;
                    i10 = i9;
                case 4:
                    if (i10 >= iA0) { block = 9; continue; }
                case 5:
                    i1 = ((api.java.util.List) o0).size();
                    i1 = i1 + -1;
                    o1 = ((api.java.util.List) o0).get(i1);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.carousel.KeylineState.class);
                    i2 = i7 - i10;
                    i2 = i2 + 1;
                    o3 = ((api.com.google.android.material.carousel.KeylineState) arg2).getKeylines();
                    i3 = ((api.java.util.List) o3).size();
                    if (i2 >= i3) { block = 7; continue; }
                case 6:
                    o3 = ((api.com.google.android.material.carousel.KeylineState) arg2).getKeylines();
                    o2 = ((api.java.util.List) o3).get(i2);
                    o2 = bridge.Runtime.cast(o2, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o2).mask);
                    i2 = api.com.google.android.material.carousel.KeylineStateList.findLastIndexBeforeFirstFocalKeylineWithMask(o1, Float.intBitsToFloat(i2));
                    i2 = i2 + 1;
                    i3 = i2;
                    block = 8; continue;
                case 7:
                    i3 = i9;
                case 8:
                    i2 = ((api.com.google.android.material.carousel.KeylineState) arg2).getFirstFocalKeylineIndex();
                    i2 = i2 + i10;
                    i5 = i2 + 1;
                    i2 = ((api.com.google.android.material.carousel.KeylineState) arg2).getLastFocalKeylineIndex();
                    i2 = i2 + i10;
                    i6 = i2 + 1;
                    i2 = i7;
                    i4 = i8;
                    o1 = api.com.google.android.material.carousel.KeylineStateList.moveKeylineAndCreateKeylineState(o1, i2, i3, Float.intBitsToFloat(i4), i5, i6);
                    ((api.java.util.List) o0).add(o1);
                    i10 = i10 + 1;
                    block = 4; continue;
                case 9:
                    return o0;
            }
        }
    }

    /** isFirstFocalItemAtLeftOfContainer(Lcom/google/android/material/carousel/KeylineState;)Z */
    public static int isFirstFocalItemAtLeftOfContainer(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstFocalKeyline();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).locOffset);
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstFocalKeyline();
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).maskedItemSize);
                    i2 = 0x40000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 <= 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstFocalKeyline();
                    arg1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getFirstKeyline();
                    if (o0 != arg1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** isLastFocalItemAtRightOfContainer(Lcom/google/android/material/carousel/Carousel;Lcom/google/android/material/carousel/KeylineState;)Z */
    public static int isLastFocalItemAtRightOfContainer(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.carousel.KeylineState) arg2).getLastFocalKeyline();
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o0).locOffset);
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg2).getLastFocalKeyline();
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).maskedItemSize);
                    i2 = 0x40000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    iA0 = ((api.com.google.android.material.carousel.Carousel) arg1).getContainerWidth();
                    iA0 = Float.floatToRawIntBits((float) iA0);
                    iA0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA0));
                    if (iA0 >= 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.com.google.android.material.carousel.KeylineState) arg2).getLastFocalKeyline();
                    arg2 = ((api.com.google.android.material.carousel.KeylineState) arg2).getLastKeyline();
                    if (arg1 != arg2) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** lerp(Ljava/util/List;F[F)Lcom/google/android/material/carousel/KeylineState; */
    public static Object lerp(Object arg1, float arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                    i2 = Float.floatToRawIntBits(((float[]) arg3)[i1]);
                    i3 = 1;
                case 1:
                    if (i3 >= i0) { block = 5; continue; }
                case 2:
                    i4 = Float.floatToRawIntBits(((float[]) arg3)[i3]);
                    i5 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i4));
                    if (i5 > 0) { block = 4; continue; }
                case 3:
                    iA2 = i3 + -1;
                    i0 = 0;
                    o0 = null;
                    i1 = 0x3f800000;
                    bits1 = Float.floatToRawIntBits(api.com.google.android.material.animation.AnimationUtils.lerp(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i4), Float.intBitsToFloat(bits1)));
                    arg3 = ((api.java.util.List) arg1).get(iA2);
                    arg3 = bridge.Runtime.cast(arg3, api.com.google.android.material.carousel.KeylineState.class);
                    arg1 = ((api.java.util.List) arg1).get(i3);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.carousel.KeylineState.class);
                    arg1 = api.com.google.android.material.carousel.KeylineState.lerp(arg3, arg1, Float.intBitsToFloat(bits1));
                    return arg1;
                case 4:
                    i3 = i3 + 1;
                    i2 = i4;
                    block = 1; continue;
                case 5:
                    arg1 = ((api.java.util.List) arg1).get(i1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.carousel.KeylineState.class);
                    return arg1;
            }
        }
    }

    /** moveKeylineAndCreateKeylineState(Lcom/google/android/material/carousel/KeylineState;IIFII)Lcom/google/android/material/carousel/KeylineState; */
    public static Object moveKeylineAndCreateKeylineState(Object arg1, int arg2, int arg3, float arg4, int arg5, int arg6) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    o1 = ((api.com.google.android.material.carousel.KeylineState) arg1).getKeylines();
                    ((api.java.util.ArrayList) o0).$init(o1);
                    oA1 = ((api.java.util.List) o0).remove(arg2);
                    oA1 = bridge.Runtime.cast(oA1, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    ((api.java.util.List) o0).add(arg3, oA1);
                    oA1 = api.com.google.android.material.carousel.KeylineState$Builder.$allocate();
                    iA0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState) arg1).getItemSize());
                    ((api.com.google.android.material.carousel.KeylineState$Builder) oA1).$init(Float.intBitsToFloat(iA0));
                    iA0 = 0;
                    arg1 = null;
                    arg3 = iA0;
                case 1:
                    i1 = ((api.java.util.List) o0).size();
                    if (arg3 >= i1) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.List) o0).get(arg3);
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.carousel.KeylineState$Keyline.class);
                    i2 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).maskedItemSize);
                    i3 = 0x40000000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(bits3));
                    if (arg3 < arg5) { block = 5; continue; }
                case 3:
                    if (arg3 > arg6) { block = 5; continue; }
                case 4:
                    i4 = 1;
                    block = 6; continue;
                case 5:
                    i4 = iA0;
                case 6:
                    i5 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).mask);
                    ((api.com.google.android.material.carousel.KeylineState$Builder) oA1).addKeyline(Float.intBitsToFloat(i3), Float.intBitsToFloat(i5), Float.intBitsToFloat(i2), i4);
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineState$Keyline) o1).maskedItemSize);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) + Float.intBitsToFloat(i1));
                    arg3 = arg3 + 1;
                    block = 1; continue;
                case 7:
                    arg1 = ((api.com.google.android.material.carousel.KeylineState$Builder) oA1).build();
                    return arg1;
            }
        }
    }

    /** getDefaultState()Lcom/google/android/material/carousel/KeylineState; */
    public static Object getDefaultState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.carousel.KeylineStateList) self).defaultState;
        return o0;
    }

    /** getLeftState()Lcom/google/android/material/carousel/KeylineState; */
    public static Object getLeftState(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.carousel.KeylineStateList) self).leftStateSteps;
        i1 = ((api.java.util.List) o0).size();
        i1 = i1 + -1;
        o0 = ((api.java.util.List) o0).get(i1);
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.carousel.KeylineState.class);
        return o0;
    }

    /** getRightState()Lcom/google/android/material/carousel/KeylineState; */
    public static Object getRightState(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.com.google.android.material.carousel.KeylineStateList) self).rightStateSteps;
        i1 = ((api.java.util.List) o0).size();
        i1 = i1 + -1;
        o0 = ((api.java.util.List) o0).get(i1);
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.carousel.KeylineState.class);
        return o0;
    }

    /** getShiftedState(FFF)Lcom/google/android/material/carousel/KeylineState; */
    public static Object getShiftedState(Object self, float arg1, float arg2, float arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o3 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineStateList) self).leftShiftRange);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits2));
                    i1 = Float.floatToRawIntBits(((api.com.google.android.material.carousel.KeylineStateList) self).rightShiftRange);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(i1));
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    i3 = 0;
                    o3 = null;
                    i4 = 0x3f800000;
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    bits1 = Float.floatToRawIntBits(api.com.google.android.material.animation.AnimationUtils.lerp(Float.intBitsToFloat(i4), Float.intBitsToFloat(i3), Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1)));
                    oA2 = ((api.com.google.android.material.carousel.KeylineStateList) self).leftStateSteps;
                    oA3 = ((api.com.google.android.material.carousel.KeylineStateList) self).leftStateStepsInterpolationPoints;
                    oA1 = api.com.google.android.material.carousel.KeylineStateList.lerp(oA2, Float.intBitsToFloat(bits1), oA3);
                    return oA1;
                case 2:
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    if (bits2 <= 0) { block = 4; continue; }
                case 3:
                    bits1 = Float.floatToRawIntBits(api.com.google.android.material.animation.AnimationUtils.lerp(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i1), Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits1)));
                    oA2 = ((api.com.google.android.material.carousel.KeylineStateList) self).rightStateSteps;
                    oA3 = ((api.com.google.android.material.carousel.KeylineStateList) self).rightStateStepsInterpolationPoints;
                    oA1 = api.com.google.android.material.carousel.KeylineStateList.lerp(oA2, Float.intBitsToFloat(bits1), oA3);
                    return oA1;
                case 4:
                    oA1 = ((api.com.google.android.material.carousel.KeylineStateList) self).defaultState;
                    return oA1;
            }
        }
    }
}
