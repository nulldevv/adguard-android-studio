package lowered.com.adguard.mobile.multikit.common.ui.view;

/** InteractiveImageView.kt (com.adguard.mobile.multikit.common.ui.view.InteractiveImageView) */
public final class InteractiveImageView {
    /** Lk5/f; */
    public Object expandedDrawable;
    public int rippleDiameterPx;
    public int rippleColorRes;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.mobile.multikit.common.ui.view.InteractiveImageView) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, oA3 = null;
        int i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    ((api.androidx.appcompat.widget.AppCompatImageView) self).$init(context, attrs, defStyleAttr);
                    o3 = api.i3.j.i3;
                    oA3 = "InteractiveImageView";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, oA3);
                    o6 = api.com.adguard.mobile.multikit.common.ui.view.InteractiveImageView$a.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.InteractiveImageView$a) o6).$init(self);
                    i7 = 12;
                    i8 = 0;
                    o8 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = context;
                    o2 = attrs;
                    api.y3.ResourceExtensions.e(o1, o2, o3, i4, i5, o6, i7, o8);
                    context = ((api.android.view.View) self).getBackground();
                    if (context != null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.InteractiveImageView) self).c();
                case 2:
                    return;
            }
        }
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
                    ((api.com.adguard.mobile.multikit.common.ui.view.InteractiveImageView) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/InteractiveImageView;I)V */
    public static void a(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.InteractiveImageView) arg1).rippleColorRes = arg2;
        return;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/InteractiveImageView;I)V */
    public static void b(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.InteractiveImageView) arg1).rippleDiameterPx = arg2;
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) self).getContext();
                    i1 = api.i3.e.h;
                    o0 = api.androidx.core.content.ContextCompat.getDrawable(o0, i1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = (o0 instanceof api.android.graphics.drawable.RippleDrawable ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.drawable.RippleDrawable.class);
                case 5:
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.view.InteractiveImageView) self).rippleColorRes;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.android.view.View) self).getContext();
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.view.InteractiveImageView) self).rippleColorRes;
                    i0 = api.androidx.core.content.ContextCompat.getColor(o0, i2);
                    o0 = api.android.content.res.ColorStateList.valueOf(i0);
                    ((api.android.graphics.drawable.RippleDrawable) o1).setColor(o0);
                case 9:
                    o0 = api.k5.ExpandedDrawable.$allocate();
                    ((api.k5.ExpandedDrawable) o0).$init(o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.InteractiveImageView) self).expandedDrawable = o0;
                    ((api.android.view.View) self).setBackground(o0);
                    return;
            }
        }
    }

    /** d(II)V */
    public static void d(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.InteractiveImageView) self).expandedDrawable;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.view.InteractiveImageView) self).rippleDiameterPx;
                    if (i1 > 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i1 = ((api.android.view.View) self).getPaddingLeft();
                    i2 = ((api.android.view.View) self).getPaddingLeft();
                    arg1 = arg1 - i2;
                    i2 = ((api.android.view.View) self).getPaddingRight();
                    arg1 = arg1 - i2;
                    arg1 = arg1 / 2;
                    i1 = i1 + arg1;
                    arg1 = ((api.android.view.View) self).getPaddingTop();
                    i2 = ((api.android.view.View) self).getPaddingTop();
                    arg2 = arg2 - i2;
                    i2 = ((api.android.view.View) self).getPaddingBottom();
                    arg2 = arg2 - i2;
                    arg2 = arg2 / 2;
                    arg1 = arg1 + arg2;
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.view.InteractiveImageView) self).rippleDiameterPx;
                    arg2 = arg2 / 2;
                    i2 = i1 - arg2;
                    i3 = arg1 - arg2;
                    i1 = i1 + arg2;
                    arg1 = arg1 + arg2;
                    ((api.k5.ExpandedDrawable) o0).a(i2, i3, i1, arg1);
                    return;
            }
        }
    }

    /** drawableHotspotChanged(FF)V */
    public static void drawableHotspotChanged(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0, i1 = 0, i2 = 0;
        bits1 = ((api.android.view.View) self).getPaddingLeft();
        bits1 = Float.floatToRawIntBits((float) bits1);
        bits2 = ((api.android.view.View) self).getWidth();
        i0 = ((api.android.view.View) self).getPaddingLeft();
        bits2 = bits2 - i0;
        i0 = ((api.android.view.View) self).getPaddingRight();
        bits2 = bits2 - i0;
        bits2 = Float.floatToRawIntBits((float) bits2);
        i0 = 0x40000000;
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) / Float.intBitsToFloat(i0));
        bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(bits2));
        bits2 = ((api.android.view.View) self).getPaddingTop();
        bits2 = Float.floatToRawIntBits((float) bits2);
        i1 = ((api.android.view.View) self).getHeight();
        i2 = ((api.android.view.View) self).getPaddingTop();
        i1 = i1 - i2;
        i2 = ((api.android.view.View) self).getPaddingBottom();
        i1 = i1 - i2;
        i1 = Float.floatToRawIntBits((float) i1);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(i1));
        ((api.android.view.View) self).$parent$drawableHotspotChanged(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
        return;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onAttachedToWindow();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.InteractiveImageView) self).expandedDrawable;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getParent();
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.ViewGroup) o0).setClipChildren(i1);
                case 7:
                    return;
            }
        }
    }

    /** onSizeChanged(IIII)V */
    public static void onSizeChanged(Object self, int arg1, int arg2, int oldw, int oldh) throws Throwable {
        ((api.android.view.View) self).$parent$onSizeChanged(arg1, arg2, oldw, oldh);
        ((api.com.adguard.mobile.multikit.common.ui.view.InteractiveImageView) self).d(arg1, arg2);
        return;
    }
}
