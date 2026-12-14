package lowered.androidx.appcompat.graphics.drawable;

/** androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator */
public final class AnimatedStateListDrawableCompat$FrameInterpolator {
    /** [I */
    public int[] mFrameTimes;
    public int mFrames;
    public int mTotalDuration;

    /** <init>(Landroid/graphics/drawable/AnimationDrawable;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator) self).updateFrames(arg1, arg2);
        return;
    }

    /** getInterpolation(F)F */
    public static float getInterpolation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator) self).mTotalDuration;
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
                    i0 = 0x3f000000;
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    i0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator) self).mFrames;
                    o1 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator) self).mFrameTimes;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 4; continue; }
                case 2:
                    i3 = ((int[]) o1)[i2];
                    if (bits1 < i3) { block = 4; continue; }
                case 3:
                    bits1 = bits1 - i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 4:
                    if (i2 >= i0) { block = 6; continue; }
                case 5:
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    i1 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator) self).mTotalDuration;
                    i1 = Float.floatToRawIntBits((float) i1);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i1));
                    block = 7; continue;
                case 6:
                    bits1 = 0;
                    oA1 = null;
                case 7:
                    i1 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(bits1));
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** getTotalDuration()I */
    public static int getTotalDuration(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator) self).mTotalDuration;
        return i0;
    }

    /** updateFrames(Landroid/graphics/drawable/AnimationDrawable;Z)I */
    public static int updateFrames(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.drawable.AnimationDrawable) arg1).getNumberOfFrames();
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator) self).mFrames = i0;
                    o1 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator) self).mFrameTimes;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o1 = new int[i0];
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator) self).mFrameTimes = o1;
                case 3:
                    o1 = ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator) self).mFrameTimes;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 4:
                    if (i2 >= i0) { block = 9; continue; }
                case 5:
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    i4 = i0 - i2;
                    i4 = i4 + -1;
                    block = 8; continue;
                case 7:
                    i4 = i2;
                case 8:
                    i4 = ((api.android.graphics.drawable.AnimationDrawable) arg1).getDuration(i4);
                    ((int[]) o1)[i2] = i4;
                    i3 = i3 + i4;
                    i2 = i2 + 1;
                    block = 4; continue;
                case 9:
                    ((api.androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat$FrameInterpolator) self).mTotalDuration = i3;
                    return i3;
            }
        }
    }
}
