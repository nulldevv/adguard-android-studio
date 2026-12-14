package lowered.androidx.core.view;

/** androidx.core.view.VelocityTrackerFallback */
public final class VelocityTrackerFallback {
    public static final long ASSUME_POINTER_STOPPED_MS = 40L;
    public static final int HISTORY_SIZE = 20;
    public static final long RANGE_MS = 100L;
    public int mDataPointsBufferLastUsedIndex;
    public int mDataPointsBufferSize;
    /** [J */
    public long[] mEventTimes;
    public float mLastComputedVelocity;
    /** [F */
    public float[] mMovements;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 20;
        o1 = new float[i0];
        ((api.androidx.core.view.VelocityTrackerFallback) self).mMovements = o1;
        o0 = new long[i0];
        ((api.androidx.core.view.VelocityTrackerFallback) self).mEventTimes = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.view.VelocityTrackerFallback) self).mLastComputedVelocity = Float.intBitsToFloat(i0);
        i0 = 0;
        o0 = null;
        ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferSize = i0;
        ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferLastUsedIndex = i0;
        return;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferSize = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.core.view.VelocityTrackerFallback) self).mLastComputedVelocity = Float.intBitsToFloat(i0);
        return;
    }

    /** getCurrentVelocity()F */
    public static float getCurrentVelocity(Object self) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0;
        long l2 = 0L, l6 = 0L, l7 = 0L, l8 = 0L, l9 = 0L, l10 = 0L, l12 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferSize;
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    if (i0 >= i2) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(i1);
                case 2:
                    i3 = ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferLastUsedIndex;
                    i4 = i3 + 20;
                    i5 = 1;
                    i0 = i0 - i5;
                    i4 = i4 - i0;
                    i4 = i4 % 20;
                    o0 = ((api.androidx.core.view.VelocityTrackerFallback) self).mEventTimes;
                    l6 = ((long[]) o0)[i3];
                case 3:
                    o0 = ((api.androidx.core.view.VelocityTrackerFallback) self).mEventTimes;
                    l8 = ((long[]) o0)[i4];
                    l10 = l6 - l8;
                    l12 = 100L;
                    i3 = Long.compare(l10, l12);
                    if (i3 <= 0) { block = 5; continue; }
                case 4:
                    i0 = ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferSize;
                    i0 = i0 - i5;
                    ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferSize = i0;
                    i4 = i4 + 1;
                    i4 = i4 % 20;
                    block = 3; continue;
                case 5:
                    i3 = ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferSize;
                    if (i3 >= i2) { block = 7; continue; }
                case 6:
                    return Float.intBitsToFloat(i1);
                case 7:
                    if (i3 != i2) { block = 11; continue; }
                case 8:
                    i4 = i4 + i5;
                    i4 = i4 % 20;
                    l2 = ((long[]) o0)[i4];
                    i0 = Long.compare(l8, l2);
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    return Float.intBitsToFloat(i1);
                case 10:
                    o0 = ((api.androidx.core.view.VelocityTrackerFallback) self).mMovements;
                    i0 = Float.floatToRawIntBits(((float[]) o0)[i4]);
                    l2 = l2 - l8;
                    i1 = Float.floatToRawIntBits((float) l2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    return Float.intBitsToFloat(i0);
                case 11:
                    i0 = 0;
                    o0 = null;
                    i2 = i1;
                    i1 = i0;
                case 12:
                    i3 = ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferSize;
                    i3 = i3 - i5;
                    if (i0 >= i3) { block = 18; continue; }
                case 13:
                    i3 = i0 + i4;
                    o6 = ((api.androidx.core.view.VelocityTrackerFallback) self).mEventTimes;
                    i7 = i3 % 20;
                    l7 = ((long[]) o6)[i7];
                    i3 = i3 + i5;
                    i3 = i3 % 20;
                    l9 = ((long[]) o6)[i3];
                    i6 = Long.compare(l9, l7);
                    if (i6 != 0) { block = 15; continue; }
                case 14:
                    block = 17; continue;
                case 15:
                    i1 = i1 + 1;
                    i6 = Float.floatToRawIntBits(api.androidx.core.view.VelocityTrackerFallback.kineticEnergyToVelocity(Float.intBitsToFloat(i2)));
                    o9 = ((api.androidx.core.view.VelocityTrackerFallback) self).mMovements;
                    i9 = Float.floatToRawIntBits(((float[]) o9)[i3]);
                    o10 = ((api.androidx.core.view.VelocityTrackerFallback) self).mEventTimes;
                    l10 = ((long[]) o10)[i3];
                    l10 = l10 - l7;
                    i3 = Float.floatToRawIntBits((float) l10);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) - Float.intBitsToFloat(i6));
                    i6 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i9)));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i6));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    if (i1 != i5) { block = 17; continue; }
                case 16:
                    i3 = 0x3f000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                case 17:
                    i0 = i0 + 1;
                    block = 12; continue;
                case 18:
                    i0 = Float.floatToRawIntBits(api.androidx.core.view.VelocityTrackerFallback.kineticEnergyToVelocity(Float.intBitsToFloat(i2)));
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** kineticEnergyToVelocity(F)F */
    public static float kineticEnergyToVelocity(float arg1) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits0), Float.intBitsToFloat(i0));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    i0 = -1082130432;
                    block = 3; continue;
                case 2:
                    i0 = 0x3f800000;
                case 3:
                    i1 = 0x40000000;
                    bits0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits0)));
                    bits0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits0) * Float.intBitsToFloat(i1));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits0));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l1)));
                    bits0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits0));
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** addMovement(Landroid/view/MotionEvent;)V */
    public static void addMovement(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.android.view.MotionEvent) arg1).getEventTime();
                    i2 = ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferSize;
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    o2 = ((api.androidx.core.view.VelocityTrackerFallback) self).mEventTimes;
                    i3 = ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferLastUsedIndex;
                    l2 = ((long[]) o2)[i3];
                    l2 = l0 - l2;
                    l4 = 40L;
                    i2 = Long.compare(l2, l4);
                    if (i2 <= 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.core.view.VelocityTrackerFallback) self).clear();
                case 3:
                    i2 = ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferLastUsedIndex;
                    i2 = i2 + 1;
                    i3 = 20;
                    i2 = i2 % i3;
                    ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferLastUsedIndex = i2;
                    i4 = ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferSize;
                    if (i4 == i3) { block = 5; continue; }
                case 4:
                    i4 = i4 + 1;
                    ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferSize = i4;
                case 5:
                    o3 = ((api.androidx.core.view.VelocityTrackerFallback) self).mMovements;
                    i4 = 26;
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getAxisValue(i4));
                    ((float[]) o3)[i2] = Float.intBitsToFloat(iA1);
                    arg1 = ((api.androidx.core.view.VelocityTrackerFallback) self).mEventTimes;
                    i2 = ((api.androidx.core.view.VelocityTrackerFallback) self).mDataPointsBufferLastUsedIndex;
                    ((long[]) arg1)[i2] = l0;
                    return;
            }
        }
    }

    /** computeCurrentVelocity(I)V */
    public static void computeCurrentVelocity(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 0x7f7fffff;
        ((api.androidx.core.view.VelocityTrackerFallback) self).computeCurrentVelocity(arg1, Float.intBitsToFloat(i0));
        return;
    }

    /** computeCurrentVelocity(IF)V */
    public static void computeCurrentVelocity$2(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.core.view.VelocityTrackerFallback) self).getCurrentVelocity());
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(arg1));
                    ((api.androidx.core.view.VelocityTrackerFallback) self).mLastComputedVelocity = Float.intBitsToFloat(i0);
                    arg1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits2)));
                    arg1 = Float.floatToRawIntBits(-Float.intBitsToFloat(arg1));
                    arg1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(arg1));
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits2)));
                    arg1 = Float.floatToRawIntBits(-Float.intBitsToFloat(arg1));
                    ((api.androidx.core.view.VelocityTrackerFallback) self).mLastComputedVelocity = Float.intBitsToFloat(arg1);
                    block = 4; continue;
                case 2:
                    arg1 = Float.floatToRawIntBits(((api.androidx.core.view.VelocityTrackerFallback) self).mLastComputedVelocity);
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits2)));
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(i0));
                    if (arg1 <= 0) { block = 4; continue; }
                case 3:
                    arg1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(bits2)));
                    ((api.androidx.core.view.VelocityTrackerFallback) self).mLastComputedVelocity = Float.intBitsToFloat(arg1);
                case 4:
                    return;
            }
        }
    }

    /** getAxisVelocity(I)F */
    public static float getAxisVelocity(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 26;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return Float.intBitsToFloat(arg1);
                case 2:
                    arg1 = Float.floatToRawIntBits(((api.androidx.core.view.VelocityTrackerFallback) self).mLastComputedVelocity);
                    return Float.intBitsToFloat(arg1);
            }
        }
    }
}
