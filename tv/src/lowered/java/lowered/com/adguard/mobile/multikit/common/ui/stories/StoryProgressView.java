package lowered.com.adguard.mobile.multikit.common.ui.stories;

/** StoryProgressView.kt (com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) */
public final class StoryProgressView {
    public int segmentsCount;
    public int current;
    /** [F */
    public float[] progresses;
    /** Landroid/graphics/Paint; */
    public Object backgroundPaint;
    /** Landroid/graphics/Paint; */
    public Object fillPaint;
    public int gapPx;
    public boolean isPlaying;
    public boolean isPaused;
    public long startedAtMs;
    public long durationMs;
    public float startFraction;
    /** Landroid/content/res/ColorStateList; */
    public Object closeIconTint;
    /** Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a; */
    public Object progressFrame;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        i5 = 4;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        ((api.android.view.View) self).$init(context, attrs, defStyleAttr);
        i0 = 0;
        o0 = null;
        o1 = new float[i0];
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).progresses = o1;
        o1 = api.android.graphics.Paint.$allocate();
        i2 = 1;
        ((api.android.graphics.Paint) o1).$init(i2);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).backgroundPaint = o1;
        o3 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o3).$init(i2);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).fillPaint = o3;
        o2 = ((api.android.content.Context) context).getResources();
        i4 = api.l2.c.a;
        i2 = ((api.android.content.res.Resources) o2).getDimensionPixelSize(i4);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).gapPx = i2;
        o2 = api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView$a.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView$a) o2).$init(self);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).progressFrame = o2;
        i2 = 0x1010030;
        i2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).f(i2, i0);
        o4 = ((api.android.content.Context) context).getTheme();
        i5 = 0x1010033;
        o5 = new int[] {i5};
        o4 = ((api.android.content.res.Resources$Theme) o4).obtainStyledAttributes(o5);
        o5 = "obtainStyledAttributes(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
        i6 = 0x3f800000;
        i0 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o4).getFloat(i0, Float.intBitsToFloat(i6)));
        i7 = 0;
        o7 = null;
        i0 = Float.floatToRawIntBits(api.H6.l.h(Float.intBitsToFloat(i0), Float.intBitsToFloat(i7), Float.intBitsToFloat(i6)));
        ((api.android.content.res.TypedArray) o4).recycle();
        i4 = api.android.graphics.Color.alpha(i2);
        i4 = Float.floatToRawIntBits((float) i4);
        i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i0));
        i0 = api.D6.a.d(Float.intBitsToFloat(i4));
        i0 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(i2, i0);
        i4 = api.l2.b.S;
        i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).f(i4, i0);
        ((api.android.graphics.Paint) o1).setColor(i0);
        i0 = api.l2.b.R;
        i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).f(i0, i2);
        ((api.android.graphics.Paint) o3).setColor(i0);
        i0 = api.l2.b.Q;
        i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).f(i0, i2);
        o0 = api.android.content.res.ColorStateList.valueOf(i0);
        o2 = "valueOf(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).closeIconTint = o0;
        o0 = api.l2.i.i5;
        i2 = api.l2.h.f;
        context = ((api.android.content.Context) context).obtainStyledAttributes(attrs, o0, defStyleAttr, i2);
        api.kotlin.jvm.internal.Intrinsics.e(context, o5);
        iA2 = api.l2.i.l5;
        defStyleAttr = ((api.android.graphics.Paint) o1).getColor();
        iA2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).e(context, iA2, defStyleAttr);
        ((api.android.graphics.Paint) o1).setColor(iA2);
        iA2 = api.l2.i.k5;
        defStyleAttr = ((api.android.graphics.Paint) o3).getColor();
        iA2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).e(context, iA2, defStyleAttr);
        ((api.android.graphics.Paint) o3).setColor(iA2);
        iA2 = api.l2.i.j5;
        defStyleAttr = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).gapPx;
        iA2 = ((api.android.content.res.TypedArray) context).getDimensionPixelSize(iA2, defStyleAttr);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).gapPx = iA2;
        attrs = api.m6.Unit.a;
        ((api.android.content.res.TypedArray) context).recycle();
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
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;)Z */
    public static int a(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) arg1).isPlaying;
        return iA0;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;)V */
    public static void b(Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) arg1).g();
        return;
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).isPlaying;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).g();
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).d();
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).isPaused = i0;
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).isPlaying = i0;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).progressFrame;
        ((api.android.view.View) self).removeCallbacks(o0);
        return;
    }

    /** e(Landroid/content/res/TypedArray;II)I */
    public static int e(Object self, Object attributes, int index, int fallback) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.res.TypedArray) attributes).peekValue(index);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return fallback;
                case 2:
                    i0 = ((api.android.util.TypedValue) o0).type;
                    i1 = 2;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    fallback = ((api.android.content.res.TypedArray) attributes).getColor(index, fallback);
                case 5:
                    return fallback;
            }
        }
    }

    /** f(II)I */
    public static int f(Object self, int attribute, int fallback) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.android.view.View) self).getContext();
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i2 = 1;
                    attribute = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(attribute, o0, i2);
                    if (attribute != 0) { block = 2; continue; }
                case 1:
                    return fallback;
                case 2:
                    attribute = ((api.android.util.TypedValue) o0).type;
                    i1 = 28;
                    if (i1 > attribute) { block = 5; continue; }
                case 3:
                    i1 = 32;
                    if (attribute >= i1) { block = 5; continue; }
                case 4:
                    fallback = ((api.android.util.TypedValue) o0).data;
                    block = 7; continue;
                case 5:
                    attribute = ((api.android.util.TypedValue) o0).resourceId;
                    if (attribute == 0) { block = 7; continue; }
                case 6:
                    oA1 = ((api.android.view.View) self).getContext();
                    fallback = ((api.android.util.TypedValue) o0).resourceId;
                    fallback = api.androidx.core.content.ContextCompat.getColor(oA1, fallback);
                case 7:
                    return fallback;
            }
        }
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null, o5 = null, o7 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L, l7 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    l1 = api.android.os.SystemClock.elapsedRealtime();
                    l3 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) o0).startedAtMs;
                    l1 = l1 - l3;
                    l3 = 0L;
                    l1 = api.H6.l.d(l1, l3);
                    l5 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) o0).durationMs;
                    i3 = Long.compare(l5, l3);
                    i4 = 0x3f800000;
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    i3 = i4;
                    block = 3; continue;
                case 2:
                    i3 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) o0).startFraction);
                    l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i3));
                    l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l11 = Double.doubleToRawLongBits((double) l1);
                    l5 = Double.doubleToRawLongBits((double) l5);
                    l13 = Double.doubleToRawLongBits(Double.longBitsToDouble(l11) / Double.longBitsToDouble(l5));
                    l15 = 0L;
                    l17 = 4607182418800017408L;
                    l5 = Double.doubleToRawLongBits(api.H6.l.g(Double.longBitsToDouble(l13), Double.longBitsToDouble(l15), Double.longBitsToDouble(l17)));
                    l9 = Double.doubleToRawLongBits(Double.longBitsToDouble(l9) * Double.longBitsToDouble(l5));
                    l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) + Double.longBitsToDouble(l9));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l7));
                case 3:
                    i5 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) o0).segmentsCount;
                    i6 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) o0).current;
                    if (i6 < 0) { block = 6; continue; }
                case 4:
                    if (i6 >= i5) { block = 6; continue; }
                case 5:
                    o5 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) o0).progresses;
                    i7 = 0;
                    o7 = null;
                    i3 = Float.floatToRawIntBits(api.H6.l.h(Float.intBitsToFloat(i3), Float.intBitsToFloat(i7), Float.intBitsToFloat(i4)));
                    ((float[]) o5)[i6] = Float.intBitsToFloat(i3);
                case 6:
                    l3 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) o0).durationMs;
                    i1 = Long.compare(l1, l3);
                    if (i1 < 0) { block = 8; continue; }
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).d();
                case 8:
                    return;
            }
        }
    }

    /** getCloseIconTint$common_release()Landroid/content/res/ColorStateList; */
    public static Object getCloseIconTint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).closeIconTint;
        return o0;
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).c();
        ((api.android.view.View) self).$parent$onDetachedFromWindow();
        return;
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object canvas) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.Intrinsics.f(canvas, o0);
                    ((api.android.view.View) self).$parent$onDraw(canvas);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).segmentsCount;
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).isPlaying;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).g();
                case 4:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).gapPx;
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).segmentsCount;
                    i1 = i1 + -1;
                    i0 = i0 * i1;
                    i1 = ((api.android.view.View) self).getWidth();
                    i1 = i1 - i0;
                    i0 = Float.floatToRawIntBits((float) i1);
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).segmentsCount;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    i1 = ((api.android.view.View) self).getHeight();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i8 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).segmentsCount;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i10 = i2;
                    i9 = i3;
                case 5:
                    if (i9 >= i8) { block = 7; continue; }
                case 6:
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i0));
                    i4 = 0;
                    o4 = null;
                    o7 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).backgroundPaint;
                    o2 = canvas;
                    i3 = i10;
                    i5 = i11;
                    i6 = i1;
                    ((api.android.graphics.Canvas) o2).drawRect(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).progresses;
                    i2 = Float.floatToRawIntBits(((float[]) o2)[i9]);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i2));
                    o7 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).fillPaint;
                    o2 = canvas;
                    ((api.android.graphics.Canvas) o2).drawRect(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), o7);
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).gapPx;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) + Float.intBitsToFloat(i2));
                    i9 = i9 + 1;
                    block = 5; continue;
                case 7:
                    return;
            }
        }
    }

    /** setCurrent(I)V */
    public static void setCurrent(Object self, int index) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).segmentsCount;
                    i1 = 0;
                    o1 = null;
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    index = i1;
                    block = 3; continue;
                case 2:
                    i0 = i0 + -1;
                    index = api.H6.l.i(index, i1, i0);
                case 3:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).current;
                    if (index == i0) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).c();
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).current = index;
                    index = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).segmentsCount;
                case 6:
                    if (i1 >= index) { block = 15; continue; }
                case 7:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).progresses;
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).current;
                    if (i1 >= i2) { block = 9; continue; }
                case 8:
                    i2 = 0x3f800000;
                    block = 14; continue;
                case 9:
                    i3 = 0;
                    o3 = null;
                    if (i1 != i2) { block = 13; continue; }
                case 10:
                    if (i1 < 0) { block = 13; continue; }
                case 11:
                    i2 = api.n6.i.K(o0);
                    if (i1 > i2) { block = 13; continue; }
                case 12:
                    i2 = Float.floatToRawIntBits(((float[]) o0)[i1]);
                    block = 14; continue;
                case 13:
                    i2 = i3;
                case 14:
                    ((float[]) o0)[i1] = Float.intBitsToFloat(i2);
                    i1 = i1 + 1;
                    block = 6; continue;
                case 15:
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** setProgress(F)V */
    public static void setProgress(Object self, float fraction) throws Throwable {
        int bits1 = Float.floatToRawIntBits(fraction);
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).segmentsCount;
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).current;
                    if (i1 < 0) { block = 3; continue; }
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).progresses;
                    i2 = 0;
                    o2 = null;
                    i3 = 0x3f800000;
                    bits1 = Float.floatToRawIntBits(api.H6.l.h(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)));
                    ((float[]) o0)[i1] = Float.intBitsToFloat(bits1);
                    ((api.android.view.View) self).invalidate();
                case 3:
                    return;
            }
        }
    }

    /** setSegmentsCount(I)V */
    public static void setSegmentsCount(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).c();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).segmentsCount = arg1;
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).current;
                    i1 = arg1 + -1;
                    i2 = 0;
                    o2 = null;
                    i1 = api.H6.l.c(i1, i2);
                    i0 = api.H6.l.i(i0, i2, i1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).current = i0;
                    o0 = new float[arg1];
                case 1:
                    if (i2 >= arg1) { block = 6; continue; }
                case 2:
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).current;
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    i1 = 0x3f800000;
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    ((float[]) o0)[i2] = Float.intBitsToFloat(i1);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoryProgressView) self).progresses = o0;
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }
}
