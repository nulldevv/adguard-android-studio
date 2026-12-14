package lowered.androidx.core.content.res;

/** androidx.core.content.res.GradientColorInflaterCompat$ColorStops */
public final class GradientColorInflaterCompat$ColorStops {
    /** [I */
    public int[] mColors;
    /** [F */
    public float[] mOffsets;

    /** <init>(II)V */
    public static void initialize(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        ((api.java.lang.Object) self).$init();
        oA1 = new int[] {arg1, arg2};
        ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) self).mColors = oA1;
        arg1 = 2;
        oA1 = new float[arg1];
        ((float[]) oA1)[0] = Float.intBitsToFloat(0);
        ((float[]) oA1)[1] = Float.intBitsToFloat(1065353216);
        ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) self).mOffsets = oA1;
        return;
    }

    /** <init>(III)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null;
        ((api.java.lang.Object) self).$init();
        oA1 = new int[] {arg1, arg2, arg3};
        ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) self).mColors = oA1;
        arg1 = 3;
        oA1 = new float[arg1];
        ((float[]) oA1)[0] = Float.intBitsToFloat(0);
        ((float[]) oA1)[1] = Float.intBitsToFloat(1056964608);
        ((float[]) oA1)[2] = Float.intBitsToFloat(1065353216);
        ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) self).mOffsets = oA1;
        return;
    }

    /** <init>(Ljava/util/List;Ljava/util/List;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = ((api.java.util.List) arg1).size();
                    o1 = new int[i0];
                    ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) self).mColors = o1;
                    o1 = new float[i0];
                    ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) self).mOffsets = o1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) self).mColors;
                    o3 = ((api.java.util.List) arg1).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    ((int[]) o2)[i1] = i3;
                    o2 = ((api.androidx.core.content.res.GradientColorInflaterCompat$ColorStops) self).mOffsets;
                    o3 = ((api.java.util.List) arg2).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Float.class);
                    i3 = Float.floatToRawIntBits(((api.java.lang.Float) o3).floatValue());
                    ((float[]) o2)[i1] = Float.intBitsToFloat(i3);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
