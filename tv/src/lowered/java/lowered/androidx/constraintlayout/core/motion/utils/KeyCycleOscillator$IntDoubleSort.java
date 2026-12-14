package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$IntDoubleSort */
public final class KeyCycleOscillator$IntDoubleSort {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** partition([I[FII)I */
    public static int partition(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((int[]) arg1)[arg4];
                    i1 = arg3;
                case 1:
                    if (arg3 >= arg4) { block = 5; continue; }
                case 2:
                    i2 = ((int[]) arg1)[arg3];
                    if (i2 > i0) { block = 4; continue; }
                case 3:
                    api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$IntDoubleSort.swap(arg1, arg2, i1, arg3);
                    i1 = i1 + 1;
                case 4:
                    arg3 = arg3 + 1;
                    block = 1; continue;
                case 5:
                    api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$IntDoubleSort.swap(arg1, arg2, i1, arg4);
                    return i1;
            }
        }
    }

    /** sort([I[FII)V */
    public static void sort(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 + 10;
                    o0 = new int[i0];
                    i1 = 0;
                    o1 = null;
                    ((int[]) o0)[i1] = arg4;
                    arg4 = 1;
                    ((int[]) o0)[arg4] = arg3;
                    arg3 = 2;
                case 1:
                    if (arg3 <= 0) { block = 5; continue; }
                case 2:
                    i1 = arg3 + -1;
                    i1 = ((int[]) o0)[i1];
                    i2 = arg3 + -2;
                    i3 = ((int[]) o0)[i2];
                    if (i1 >= i3) { block = 4; continue; }
                case 3:
                    i4 = api.androidx.constraintlayout.core.motion.utils.KeyCycleOscillator$IntDoubleSort.partition(arg1, arg2, i1, i3);
                    i5 = arg3 + -1;
                    i6 = i4 + -1;
                    ((int[]) o0)[i2] = i6;
                    ((int[]) o0)[i5] = i1;
                    i1 = arg3 + 1;
                    ((int[]) o0)[arg3] = i3;
                    arg3 = arg3 + 2;
                    i4 = i4 + arg4;
                    ((int[]) o0)[i1] = i4;
                    block = 1; continue;
                case 4:
                    arg3 = i2;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** swap([I[FII)V */
    public static void swap(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        i0 = ((int[]) arg1)[arg3];
        i1 = ((int[]) arg1)[arg4];
        ((int[]) arg1)[arg3] = i1;
        ((int[]) arg1)[arg4] = i0;
        iA0 = Float.floatToRawIntBits(((float[]) arg2)[arg3]);
        i0 = Float.floatToRawIntBits(((float[]) arg2)[arg4]);
        ((float[]) arg2)[arg3] = Float.intBitsToFloat(i0);
        ((float[]) arg2)[arg4] = Float.intBitsToFloat(iA0);
        return;
    }
}
