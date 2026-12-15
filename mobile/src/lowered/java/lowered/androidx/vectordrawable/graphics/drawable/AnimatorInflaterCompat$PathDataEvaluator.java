package lowered.androidx.vectordrawable.graphics.drawable;

/** AnimatorInflaterCompat.java (androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator) */
public final class AnimatorInflaterCompat$PathDataEvaluator {
    /** [Landroidx/core/graphics/PathParser$PathDataNode; */
    public Object[] mNodeArray;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>([Landroidx/core/graphics/PathParser$PathDataNode;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator) self).mNodeArray = arg1;
        return;
    }

    /** evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object evaluate(Object self, float arg1, Object arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        arg2 = bridge.Runtime.cast(arg2, api.androidx.core.graphics.PathParser$PathDataNode[].class);
        arg3 = bridge.Runtime.cast(arg3, api.androidx.core.graphics.PathParser$PathDataNode[].class);
        oA1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator) self).evaluate(Float.intBitsToFloat(bits1), arg2, arg3);
        return oA1;
    }

    /** evaluate(F[Landroidx/core/graphics/PathParser$PathDataNode;[Landroidx/core/graphics/PathParser$PathDataNode;)[Landroidx/core/graphics/PathParser$PathDataNode; */
    public static Object evaluate$2(Object self, float arg1, Object arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.graphics.PathParser.canMorph(arg2, arg3);
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator) self).mNodeArray;
                    i0 = api.androidx.core.graphics.PathParser.canMorph(o0, arg2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.core.graphics.PathParser.deepCopyNodes(arg2);
                    ((api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator) self).mNodeArray = o0;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator) self).mNodeArray;
                    o1 = ((Object[]) o1)[i0];
                    o2 = ((Object[]) arg2)[i0];
                    o3 = ((Object[]) arg3)[i0];
                    ((api.androidx.core.graphics.PathParser$PathDataNode) o1).interpolatePathDataNode(o2, o3, Float.intBitsToFloat(bits1));
                    i0 = i0 + 1;
                    block = 4; continue;
                case 6:
                    oA1 = ((api.androidx.vectordrawable.graphics.drawable.AnimatorInflaterCompat$PathDataEvaluator) self).mNodeArray;
                    return oA1;
                case 7:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Can\'t interpolate between two incompatible pathData";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg2);
                    throw (Throwable) oA1;
            }
        }
    }
}
