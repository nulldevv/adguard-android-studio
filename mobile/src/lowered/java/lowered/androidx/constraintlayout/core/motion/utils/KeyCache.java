package lowered.androidx.constraintlayout.core.motion.utils;

/** KeyCache.java (androidx.constraintlayout.core.motion.utils.KeyCache) */
public final class KeyCache {
    /** Ljava/util/HashMap; */
    public Object map;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.core.motion.utils.KeyCache) self).map = o0;
        return;
    }

    /** getFloatValue(Ljava/lang/Object;Ljava/lang/String;I)F */
    public static float getFloatValue(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCache) self).map;
                    i0 = ((api.java.util.HashMap) o0).containsKey(arg1);
                    i1 = 0x7fc00000;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(i1);
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCache) self).map;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.HashMap.class);
                    if (arg1 == null) { block = 9; continue; }
                case 3:
                    i0 = ((api.java.util.HashMap) arg1).containsKey(arg2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    arg1 = ((api.java.util.HashMap) arg1).get(arg2);
                    arg1 = bridge.Runtime.cast(arg1, float[].class);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    return Float.intBitsToFloat(i1);
                case 7:
                    iA2 = java.lang.reflect.Array.getLength(arg1);
                    if (iA2 <= arg3) { block = 9; continue; }
                case 8:
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[arg3]);
                    return Float.intBitsToFloat(iA1);
                case 9:
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** setFloatValue(Ljava/lang/Object;Ljava/lang/String;IF)V */
    public static void setFloatValue(Object self, Object arg1, Object arg2, int arg3, float arg4) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCache) self).map;
                    i0 = ((api.java.util.HashMap) o0).containsKey(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    i1 = arg3 + 1;
                    o1 = new float[i1];
                    ((float[]) o1)[arg3] = Float.intBitsToFloat(bits4);
                    ((api.java.util.HashMap) o0).put(arg2, o1);
                    arg2 = ((api.androidx.constraintlayout.core.motion.utils.KeyCache) self).map;
                    ((api.java.util.HashMap) arg2).put(arg1, o0);
                    block = 11; continue;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.motion.utils.KeyCache) self).map;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.HashMap.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                case 4:
                    i1 = ((api.java.util.HashMap) o0).containsKey(arg2);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    i1 = arg3 + 1;
                    o1 = new float[i1];
                    ((float[]) o1)[arg3] = Float.intBitsToFloat(bits4);
                    ((api.java.util.HashMap) o0).put(arg2, o1);
                    arg2 = ((api.androidx.constraintlayout.core.motion.utils.KeyCache) self).map;
                    ((api.java.util.HashMap) arg2).put(arg1, o0);
                    block = 11; continue;
                case 6:
                    arg1 = ((api.java.util.HashMap) o0).get(arg2);
                    arg1 = bridge.Runtime.cast(arg1, float[].class);
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    arg1 = new float[iA1];
                case 8:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 > arg3) { block = 10; continue; }
                case 9:
                    i1 = arg3 + 1;
                    arg1 = api.java.util.Arrays.copyOf$2(arg1, i1);
                case 10:
                    ((float[]) arg1)[arg3] = Float.intBitsToFloat(bits4);
                    ((api.java.util.HashMap) o0).put(arg2, arg1);
                case 11:
                    return;
            }
        }
    }
}
