package lowered.androidx.constraintlayout.core.motion.utils;

/** androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray */
public final class KeyFrameArray$CustomArray {
    public static final int EMPTY = 999;
    public int count;
    /** [I */
    public int[] keys;
    /** [Landroidx/constraintlayout/core/motion/CustomAttribute; */
    public Object[] values;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 101;
        o1 = new int[i0];
        ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).keys = o1;
        o0 = new api.androidx.constraintlayout.core.motion.CustomAttribute[i0];
        ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).values = o0;
        ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).clear();
        return;
    }

    /** append(ILandroidx/constraintlayout/core/motion/CustomAttribute;)V */
    public static void append(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).values;
                    o0 = ((Object[]) o0)[arg1];
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).remove(arg1);
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).values;
                    ((Object[]) o0)[arg1] = arg2;
                    arg2 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).keys;
                    i0 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).count;
                    i1 = i0 + 1;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).count = i1;
                    ((int[]) arg2)[i0] = arg1;
                    api.java.util.Arrays.sort(arg2);
                    return;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).keys;
        i1 = 999;
        api.java.util.Arrays.fill$2(o0, i1);
        o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).values;
        i1 = 0;
        o1 = null;
        api.java.util.Arrays.fill(o0, o1);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).count = i0;
        return;
    }

    /** dump()V */
    public static void dump(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.System.out;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "V: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).keys;
                    i3 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).count;
                    o2 = api.java.util.Arrays.copyOf$4(o2, i3);
                    o2 = api.java.util.Arrays.$toString$4(o2);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.io.PrintStream) o0).println(o1);
                    o1 = "K: [";
                    ((api.java.io.PrintStream) o0).print(o1);
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).count;
                    if (i0 >= i1) { block = 6; continue; }
                case 2:
                    o1 = api.java.lang.System.out;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o3 = "";
                    block = 5; continue;
                case 4:
                    o3 = ", ";
                case 5:
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).valueAt(i0);
                    ((api.java.lang.StringBuilder) o2).append$2(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.io.PrintStream) o1).print(o2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 6:
                    o0 = api.java.lang.System.out;
                    o1 = "]";
                    ((api.java.io.PrintStream) o0).println(o1);
                    return;
            }
        }
    }

    /** keyAt(I)I */
    public static int keyAt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).keys;
        arg1 = ((int[]) o0)[arg1];
        return arg1;
    }

    /** remove(I)V */
    public static void remove(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).values;
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o0)[arg1] = o1;
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).count;
                    if (i0 >= i2) { block = 7; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).keys;
                    i3 = ((int[]) o2)[i0];
                    if (arg1 != i3) { block = 4; continue; }
                case 3:
                    i3 = 999;
                    ((int[]) o2)[i0] = i3;
                    i1 = i1 + 1;
                case 4:
                    if (i0 == i1) { block = 6; continue; }
                case 5:
                    i3 = ((int[]) o2)[i1];
                    ((int[]) o2)[i0] = i3;
                case 6:
                    i1 = i1 + 1;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 7:
                    i2 = i2 + -1;
                    ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).count = i2;
                    return;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).count;
        return i0;
    }

    /** valueAt(I)Landroidx/constraintlayout/core/motion/CustomAttribute; */
    public static Object valueAt(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).values;
        o1 = ((api.androidx.constraintlayout.core.motion.utils.KeyFrameArray$CustomArray) self).keys;
        arg1 = ((int[]) o1)[arg1];
        oA1 = ((Object[]) o0)[arg1];
        return oA1;
    }
}
