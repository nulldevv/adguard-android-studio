package lowered.L4;

/** ShapeKeyframeAnimation.java (L4.m) */
public final class ShapeKeyframeAnimation {
    /** LP4/n; */
    public Object i;
    /** Landroid/graphics/Path; */
    public Object j;
    /** Ljava/util/List; */
    public Object k;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.L4.BaseKeyframeAnimation) self).$init(arg1);
        arg1 = api.P4.ShapeData.$allocate();
        ((api.P4.ShapeData) arg1).$init();
        ((api.L4.ShapeKeyframeAnimation) self).i = arg1;
        arg1 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) arg1).$init();
        ((api.L4.ShapeKeyframeAnimation) self).j = arg1;
        return;
    }

    /** i(LV4/a;F)Ljava/lang/Object; */
    public static Object i(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        arg1 = ((api.L4.ShapeKeyframeAnimation) self).p(arg1, Float.intBitsToFloat(bits2));
        return arg1;
    }

    /** p(LV4/a;F)Landroid/graphics/Path; */
    public static Object p(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V4.Keyframe) arg1).b;
                    o0 = bridge.Runtime.cast(o0, api.P4.ShapeData.class);
                    arg1 = ((api.V4.Keyframe) arg1).c;
                    arg1 = bridge.Runtime.cast(arg1, api.P4.ShapeData.class);
                    o1 = ((api.L4.ShapeKeyframeAnimation) self).i;
                    ((api.P4.ShapeData) o1).c(o0, arg1, Float.intBitsToFloat(bits2));
                    arg1 = ((api.L4.ShapeKeyframeAnimation) self).i;
                    oA2 = ((api.L4.ShapeKeyframeAnimation) self).k;
                    if (oA2 == null) { block = 4; continue; }
                case 1:
                    bits2 = ((api.java.util.List) oA2).size();
                    bits2 = bits2 + -1;
                case 2:
                    if (bits2 < 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.L4.ShapeKeyframeAnimation) self).k;
                    o0 = ((api.java.util.List) o0).get(bits2);
                    o0 = bridge.Runtime.cast(o0, api.K4.ShapeModifierContent.class);
                    arg1 = ((api.K4.ShapeModifierContent) o0).d(arg1);
                    bits2 = bits2 + -1;
                    block = 2; continue;
                case 4:
                    oA2 = ((api.L4.ShapeKeyframeAnimation) self).j;
                    api.U4.MiscUtils.h(arg1, oA2);
                    arg1 = ((api.L4.ShapeKeyframeAnimation) self).j;
                    return arg1;
            }
        }
    }

    /** q(Ljava/util/List;)V */
    public static void q(Object self, Object arg1) throws Throwable {
        ((api.L4.ShapeKeyframeAnimation) self).k = arg1;
        return;
    }
}
