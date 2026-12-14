package lowered.com.skydoves.balloon.radius;

/** com.skydoves.balloon.radius.RadiusLayout */
public final class RadiusLayout {
    /** Landroid/graphics/Path; */
    public Object e;
    public float i;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        ((api.com.skydoves.balloon.radius.RadiusLayout) o0).$init(o1, o2, i3, i4, o5);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.android.widget.FrameLayout) self).$init(arg1, arg2, arg3);
        arg1 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) arg1).$init();
        ((api.com.skydoves.balloon.radius.RadiusLayout) self).e = arg1;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int iA2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = 0;
                    oA3 = null;
                case 4:
                    ((api.com.skydoves.balloon.radius.RadiusLayout) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** dispatchDraw(Landroid/graphics/Canvas;)V */
    public static void dispatchDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "canvas";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.com.skydoves.balloon.radius.RadiusLayout) self).e;
        ((api.android.graphics.Canvas) arg1).clipPath(o0);
        ((api.android.view.View) self).$parent$dispatchDraw(arg1);
        return;
    }

    /** getRadius()F */
    public static float getRadius(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.com.skydoves.balloon.radius.RadiusLayout) self).i);
        return Float.intBitsToFloat(i0);
    }

    /** onSizeChanged(IIII)V */
    public static void onSizeChanged(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA3 = null, oA4 = null;
        int i0 = 0;
        ((api.android.view.View) self).$parent$onSizeChanged(arg1, arg2, arg3, arg4);
        oA3 = ((api.com.skydoves.balloon.radius.RadiusLayout) self).e;
        oA4 = api.android.graphics.RectF.$allocate();
        arg1 = Float.floatToRawIntBits((float) arg1);
        arg2 = Float.floatToRawIntBits((float) arg2);
        i0 = 0;
        o0 = null;
        ((api.android.graphics.RectF) oA4).$init(Float.intBitsToFloat(i0), Float.intBitsToFloat(i0), Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2));
        arg1 = Float.floatToRawIntBits(((api.com.skydoves.balloon.radius.RadiusLayout) self).getRadius());
        arg2 = Float.floatToRawIntBits(((api.com.skydoves.balloon.radius.RadiusLayout) self).getRadius());
        o0 = api.android.graphics.Path$Direction.CW;
        ((api.android.graphics.Path) oA3).addRoundRect(oA4, Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2), o0);
        return;
    }

    /** setRadius(F)V */
    public static void setRadius(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.android.content.res.Resources.getSystem();
        o1 = "Resources.getSystem()";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
        i1 = 1;
        bits1 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(i1, Float.intBitsToFloat(bits1), o0));
        ((api.com.skydoves.balloon.radius.RadiusLayout) self).i = Float.intBitsToFloat(bits1);
        ((api.android.view.View) self).invalidate();
        return;
    }
}
