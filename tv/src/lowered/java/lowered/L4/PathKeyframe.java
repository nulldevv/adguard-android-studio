package lowered.L4;

/** PathKeyframe.java (L4.i) */
public final class PathKeyframe {
    /** Landroid/graphics/Path; */
    public Object q;
    /** LV4/a; */
    public Object r;

    /** <init>(Lcom/airbnb/lottie/h;LV4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i8 = 0;
        o0 = ((api.V4.Keyframe) arg2).b;
        o3 = o0;
        o3 = bridge.Runtime.cast(o3, api.android.graphics.PointF.class);
        o0 = ((api.V4.Keyframe) arg2).c;
        o4 = o0;
        o4 = bridge.Runtime.cast(o4, api.android.graphics.PointF.class);
        o5 = ((api.V4.Keyframe) arg2).d;
        o6 = ((api.V4.Keyframe) arg2).e;
        o7 = ((api.V4.Keyframe) arg2).f;
        i8 = Float.floatToRawIntBits(((api.V4.Keyframe) arg2).g);
        o9 = ((api.V4.Keyframe) arg2).h;
        o1 = self;
        o2 = arg1;
        ((api.V4.Keyframe) o1).$init(o2, o3, o4, o5, o6, o7, Float.intBitsToFloat(i8), o9);
        ((api.L4.PathKeyframe) self).r = arg2;
        ((api.L4.PathKeyframe) self).i();
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V4.Keyframe) self).c;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.V4.Keyframe) self).b;
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.PointF.class);
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.android.graphics.PointF.class);
                    i2 = Float.floatToRawIntBits(((api.android.graphics.PointF) o2).x);
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.PointF.class);
                    i0 = Float.floatToRawIntBits(((api.android.graphics.PointF) o0).y);
                    i0 = ((api.android.graphics.PointF) o1).$equals(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    o1 = ((api.V4.Keyframe) self).b;
                    if (o1 == null) { block = 9; continue; }
                case 6:
                    o2 = ((api.V4.Keyframe) self).c;
                    if (o2 == null) { block = 9; continue; }
                case 7:
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.PointF.class);
                    o2 = bridge.Runtime.cast(o2, api.android.graphics.PointF.class);
                    o0 = ((api.L4.PathKeyframe) self).r;
                    o3 = ((api.V4.Keyframe) o0).o;
                    o0 = ((api.V4.Keyframe) o0).p;
                    o0 = api.U4.Utils.d(o1, o2, o3, o0);
                    ((api.L4.PathKeyframe) self).q = o0;
                case 9:
                    return;
            }
        }
    }

    /** j()Landroid/graphics/Path; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L4.PathKeyframe) self).q;
        return o0;
    }
}
