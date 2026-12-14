package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.StopLogicEngine */
public final class StopLogicEngine {
    public static final float EPSILON = 0x1.4f8b580000000p-17f;
    public boolean mBackwards;
    public boolean mDone;
    public float mLastPosition;
    public int mNumberOfStages;
    public float mStage1Duration;
    public float mStage1EndPosition;
    public float mStage1Velocity;
    public float mStage2Duration;
    public float mStage2EndPosition;
    public float mStage2Velocity;
    public float mStage3Duration;
    public float mStage3EndPosition;
    public float mStage3Velocity;
    public float mStartPosition;
    public String mType;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mBackwards = i0;
        ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mDone = i0;
        return;
    }

    /** calcY(F)F */
    public static float calcY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mDone = i0;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Duration);
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    i2 = 0x40000000;
                    if (i1 > 0) { block = 2; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Velocity);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits1));
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Velocity);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(bits1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(bits1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i4));
                    return Float.intBitsToFloat(i3);
                case 2:
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mNumberOfStages;
                    i3 = 1;
                    if (i1 != i3) { block = 4; continue; }
                case 3:
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1EndPosition);
                    return Float.intBitsToFloat(bits1);
                case 4:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Duration);
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i4 >= 0) { block = 6; continue; }
                case 5:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1EndPosition);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Velocity);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Velocity);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(bits1));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(bits1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i4));
                    return Float.intBitsToFloat(i1);
                case 6:
                    i4 = 2;
                    if (i1 != i4) { block = 8; continue; }
                case 7:
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2EndPosition);
                    return Float.intBitsToFloat(bits1);
                case 8:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Duration);
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i1 > 0) { block = 10; continue; }
                case 9:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2EndPosition);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Velocity);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i4));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(bits1));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(bits1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i3));
                    return Float.intBitsToFloat(i1);
                case 10:
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mDone = i3;
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3EndPosition);
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** setup(FFFFF)V */
    public static void setup(Object self, float arg1, float arg2, float arg3, float arg4, float arg5) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, oA3 = null, oA4 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mDone = i0;
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    bits1 = 0x38d1b717;
                case 2:
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Velocity = Float.intBitsToFloat(bits1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits1));
                    i3 = 0x40000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    i5 = 3;
                    i6 = 2;
                    if (i4 >= 0) { block = 6; continue; }
                case 3:
                    bits5 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits1));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) / Float.intBitsToFloat(bits3));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) * Float.intBitsToFloat(bits1));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) / Float.intBitsToFloat(i3));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits5));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) * Float.intBitsToFloat(bits3));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits5));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l1)));
                    bits5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits5), Float.intBitsToFloat(bits4));
                    if (i1 >= 0) { block = 5; continue; }
                case 4:
                    oA4 = "backward accelerate, decelerate";
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mType = oA4;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mNumberOfStages = i6;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Velocity = Float.intBitsToFloat(bits1);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Velocity = Float.intBitsToFloat(bits5);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Velocity = Float.intBitsToFloat(i0);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) - Float.intBitsToFloat(bits1));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(bits3));
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Duration = Float.intBitsToFloat(bits4);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) / Float.intBitsToFloat(bits3));
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Duration = Float.intBitsToFloat(bits3);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits5));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(bits4));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i3));
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1EndPosition = Float.intBitsToFloat(bits1);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2EndPosition = Float.intBitsToFloat(bits2);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3EndPosition = Float.intBitsToFloat(bits2);
                    return;
                case 5:
                    oA5 = "backward accelerate cruse decelerate";
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mType = oA5;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mNumberOfStages = i5;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Velocity = Float.intBitsToFloat(bits1);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Velocity = Float.intBitsToFloat(bits4);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Velocity = Float.intBitsToFloat(bits4);
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits1));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) / Float.intBitsToFloat(bits3));
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Duration = Float.intBitsToFloat(bits5);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(bits3));
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Duration = Float.intBitsToFloat(bits3);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits4));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(bits5));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i3));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(bits4));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(i3));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits1));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) - Float.intBitsToFloat(bits3));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) / Float.intBitsToFloat(bits4));
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Duration = Float.intBitsToFloat(bits5);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1EndPosition = Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits3));
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2EndPosition = Float.intBitsToFloat(bits1);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3EndPosition = Float.intBitsToFloat(bits2);
                    return;
                case 6:
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(bits2));
                    if (i4 < 0) { block = 8; continue; }
                case 7:
                    oA3 = "hard stop";
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mType = oA3;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(bits2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(bits1));
                    bits3 = 1;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mNumberOfStages = bits3;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Velocity = Float.intBitsToFloat(bits1);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Velocity = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1EndPosition = Float.intBitsToFloat(bits2);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Duration = Float.intBitsToFloat(i3);
                    return;
                case 8:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i2));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(bits1));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i1));
                    bits5 = bridge.Runtime.cmpg(Float.intBitsToFloat(i7), Float.intBitsToFloat(bits5));
                    if (bits5 >= 0) { block = 10; continue; }
                case 9:
                    oA3 = "cruse decelerate";
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mType = oA3;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mNumberOfStages = i6;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Velocity = Float.intBitsToFloat(bits1);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Velocity = Float.intBitsToFloat(bits1);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Velocity = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1EndPosition = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2EndPosition = Float.intBitsToFloat(bits2);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Duration = Float.intBitsToFloat(i4);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Duration = Float.intBitsToFloat(i1);
                    return;
                case 10:
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(bits2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i3));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) + Float.intBitsToFloat(i1));
                    l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(bits5));
                    l1 = Double.doubleToRawLongBits(api.java.lang.Math.sqrt(Double.longBitsToDouble(l1)));
                    bits5 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) - Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(bits3));
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Duration = Float.intBitsToFloat(i1);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) / Float.intBitsToFloat(bits3));
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Duration = Float.intBitsToFloat(i2);
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits5), Float.intBitsToFloat(bits4));
                    if (i4 >= 0) { block = 12; continue; }
                case 11:
                    oA3 = "accelerate decelerate";
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mType = oA3;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mNumberOfStages = i6;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Velocity = Float.intBitsToFloat(bits1);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Velocity = Float.intBitsToFloat(bits5);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Velocity = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Duration = Float.intBitsToFloat(i1);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Duration = Float.intBitsToFloat(i2);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits5));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i1));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i3));
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1EndPosition = Float.intBitsToFloat(bits1);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2EndPosition = Float.intBitsToFloat(bits2);
                    return;
                case 12:
                    oA5 = "accelerate cruse decelerate";
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mType = oA5;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mNumberOfStages = i5;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Velocity = Float.intBitsToFloat(bits1);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Velocity = Float.intBitsToFloat(bits4);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Velocity = Float.intBitsToFloat(bits4);
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits1));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) / Float.intBitsToFloat(bits3));
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Duration = Float.intBitsToFloat(bits5);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) / Float.intBitsToFloat(bits3));
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Duration = Float.intBitsToFloat(bits3);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits4));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(bits5));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i3));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(bits4));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(i3));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits1));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) - Float.intBitsToFloat(bits3));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) / Float.intBitsToFloat(bits4));
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Duration = Float.intBitsToFloat(bits5);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1EndPosition = Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits3));
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2EndPosition = Float.intBitsToFloat(bits1);
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3EndPosition = Float.intBitsToFloat(bits2);
                    return;
            }
        }
    }

    /** config(FFFFFF)V */
    public static void config(Object self, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mDone = i1;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStartPosition = Float.intBitsToFloat(bits1);
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    if (i2 <= 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                case 2:
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mBackwards = i1;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(bits2));
                    o0 = self;
                    i3 = bits5;
                    i4 = bits6;
                    i5 = bits4;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) o0).setup(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    block = 5; continue;
                case 4:
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(bits1));
                    o0 = self;
                    i1 = bits3;
                    i3 = bits5;
                    i4 = bits6;
                    i5 = bits4;
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) o0).setup(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                case 5:
                    return;
            }
        }
    }

    /** debug(Ljava/lang/String;F)Ljava/lang/String; */
    public static Object debug(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = " ===== ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mType;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\n";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mBackwards;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "backwards";
                    block = 3; continue;
                case 2:
                    o0 = "forward ";
                case 3:
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = " time = ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(Float.intBitsToFloat(bits2));
                    o0 = "  stages ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mNumberOfStages;
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    o0 = " dur ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Duration);
                    ((api.java.lang.StringBuilder) o2).append(Float.intBitsToFloat(i3));
                    o3 = " vel ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Velocity);
                    ((api.java.lang.StringBuilder) o2).append(Float.intBitsToFloat(i4));
                    o4 = " pos ";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1EndPosition);
                    ((api.java.lang.StringBuilder) o2).append(Float.intBitsToFloat(i5));
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    i5 = ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mNumberOfStages;
                    i6 = 1;
                    if (i5 <= i6) { block = 5; continue; }
                case 4:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    ((api.java.lang.StringBuilder) o5).append(arg1);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Duration);
                    ((api.java.lang.StringBuilder) o5).append(Float.intBitsToFloat(i2));
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Velocity);
                    ((api.java.lang.StringBuilder) o5).append(Float.intBitsToFloat(i2));
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2EndPosition);
                    ((api.java.lang.StringBuilder) o5).append(Float.intBitsToFloat(i2));
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                case 5:
                    i5 = ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mNumberOfStages;
                    i7 = 2;
                    if (i5 <= i7) { block = 7; continue; }
                case 6:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    ((api.java.lang.StringBuilder) o5).append(arg1);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Duration);
                    ((api.java.lang.StringBuilder) o5).append(Float.intBitsToFloat(i0));
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Velocity);
                    ((api.java.lang.StringBuilder) o5).append(Float.intBitsToFloat(i0));
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3EndPosition);
                    ((api.java.lang.StringBuilder) o5).append(Float.intBitsToFloat(i0));
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                case 7:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Duration);
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (i1 > 0) { block = 9; continue; }
                case 8:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o2);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = "stage 0\n";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    return arg1;
                case 9:
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mNumberOfStages;
                    if (i1 != i6) { block = 11; continue; }
                case 10:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o2);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = "end stage 0\n";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    return arg1;
                case 11:
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Duration);
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (i3 >= 0) { block = 13; continue; }
                case 12:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o2);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = " stage 1\n";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    return arg1;
                case 13:
                    if (i1 != i7) { block = 15; continue; }
                case 14:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o2);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = "end stage 1\n";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    return arg1;
                case 15:
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Duration);
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (bits2 >= 0) { block = 17; continue; }
                case 16:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o2);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = " stage 2\n";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    return arg1;
                case 17:
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    ((api.java.lang.StringBuilder) oA2).append(o2);
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = " end stage 2\n";
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    return arg1;
            }
        }
    }

    /** getInterpolation(F)F */
    public static float getInterpolation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).calcY(Float.intBitsToFloat(bits1)));
                    ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mLastPosition = Float.intBitsToFloat(bits1);
                    bits1 = ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mBackwards;
                    if (bits1 == 0) { block = 2; continue; }
                case 1:
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStartPosition);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    block = 3; continue;
                case 2:
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStartPosition);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
                case 3:
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** getVelocity()F */
    public static float getVelocity(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mBackwards;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mLastPosition);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).getVelocity(Float.intBitsToFloat(i0)));
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mLastPosition);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).getVelocity(Float.intBitsToFloat(i0)));
                case 3:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getVelocity(F)F */
    public static float getVelocity$2(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Duration);
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i1 > 0) { block = 2; continue; }
                case 1:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage1Velocity);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Velocity);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(bits1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    return Float.intBitsToFloat(i1);
                case 2:
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mNumberOfStages;
                    i2 = 1;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    bits1 = 0;
                    oA1 = null;
                    return Float.intBitsToFloat(bits1);
                case 4:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Duration);
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i2 >= 0) { block = 6; continue; }
                case 5:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2Velocity);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Velocity);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(bits1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    return Float.intBitsToFloat(i1);
                case 6:
                    i2 = 2;
                    if (i1 != i2) { block = 8; continue; }
                case 7:
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage2EndPosition);
                    return Float.intBitsToFloat(bits1);
                case 8:
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Duration);
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i1 >= 0) { block = 10; continue; }
                case 9:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3Velocity);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i1));
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(bits1));
                    return Float.intBitsToFloat(i1);
                case 10:
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3EndPosition);
                    return Float.intBitsToFloat(bits1);
            }
        }
    }

    /** isStopped()Z */
    public static int isStopped(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).getVelocity());
                    i1 = 0x3727c5ac;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 >= 0) { block = 3; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mStage3EndPosition);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.motion.utils.StopLogicEngine) self).mLastPosition);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 >= 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }
}
