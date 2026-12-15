package lowered.com.adguard.mobile.multikit.common.ui.stories;

/** StoriesPagerContainer.kt (com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) */
public final class StoriesPagerContainer {
    /** Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$a; */
    public static Object G;
    /** Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b; */
    public Object interaction;
    public long interactionGeneration;
    public boolean hasPrev;
    public boolean hasNext;
    public int sysLeftEdgePx;
    public int sysRightEdgePx;
    /** Landroid/widget/FrameLayout; */
    public Object currentPage;
    /** Landroid/widget/FrameLayout; */
    public Object adjacentPage;
    /** Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c; */
    public Object listener;
    public boolean disposed;
    public int touchSlop;
    /** Landroid/view/VelocityTracker; */
    public Object velocityTracker;
    public float downX;
    public float downY;
    public float lastX;
    public float dragStartY;
    public boolean isDragging;
    public boolean isVerticalDragging;
    public boolean isBoundaryDragging;
    public int dragDirection;
    public int boundaryDirection;
    public int activePointerId;
    public float lastVerticalTranslation;
    /** Landroid/animation/ValueAnimator; */
    public Object settleAnimator;
    /** Landroid/animation/ValueAnimator; */
    public Object verticalSettleAnimator;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.G = o0;
        return;
    }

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
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.android.widget.FrameLayout) self).$init(context, attrs, defStyleAttr);
        context = api.android.view.ViewConfiguration.get(context);
        iA1 = ((api.android.view.ViewConfiguration) context).getScaledTouchSlop();
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).touchSlop = iA1;
        iA1 = -1;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).activePointerId = iA1;
        iA1 = 24;
        iA1 = Float.floatToRawIntBits((float) iA1);
        attrs = ((api.android.view.View) self).getResources();
        attrs = ((api.android.content.res.Resources) attrs).getDisplayMetrics();
        iA2 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) attrs).density);
        iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(iA1));
        iA2 = (int) Float.intBitsToFloat(iA2);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).sysLeftEdgePx = iA2;
        attrs = ((api.android.view.View) self).getResources();
        attrs = ((api.android.content.res.Resources) attrs).getDisplayMetrics();
        iA2 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) attrs).density);
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(iA2));
        iA1 = (int) Float.intBitsToFloat(iA1);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).sysRightEdgePx = iA1;
        context = api.c5.d.$allocate();
        ((api.c5.d) context).$init(self);
        api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(self, context);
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
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** F(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/widget/FrameLayout;FFFLandroid/animation/ValueAnimator;)V */
    public static void F(long arg1, Object arg2, Object arg3, float arg4, float arg5, float arg6, Object arg7) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        int bits5 = Float.floatToRawIntBits(arg6);
        Object o0 = null, oA0 = null, oA1 = null;
        int iA0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$curr";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "animator";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg2).interactionGeneration;
                    iA0 = Long.compare(arg1, l0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA0 = ((api.android.animation.ValueAnimator) arg7).getAnimatedValue();
                    oA1 = "null cannot be cast to non-null type kotlin.Float";
                    api.kotlin.jvm.internal.Intrinsics.e(oA0, oA1);
                    oA0 = bridge.Runtime.cast(oA0, api.java.lang.Float.class);
                    iA0 = Float.floatToRawIntBits(((api.java.lang.Float) oA0).floatValue());
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits3));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) * Float.intBitsToFloat(iA0));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) + Float.intBitsToFloat(bits4));
                    ((api.android.view.View) arg3).setTranslationX(Float.intBitsToFloat(bits3));
                    iA1 = 0x3f800000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(bits5));
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(iA0));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) + Float.intBitsToFloat(iA1));
                    ((api.android.view.View) arg3).setAlpha(Float.intBitsToFloat(bits5));
                    return;
            }
        }
    }

    /** H(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFLandroid/widget/FrameLayout;Landroid/widget/FrameLayout;ILandroid/animation/ValueAnimator;)V */
    public static void H(long arg1, Object arg2, float arg3, float arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        Object o0 = null, oA0 = null, oA1 = null;
        int iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$curr";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "$adj";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    o0 = "animator";
                    api.kotlin.jvm.internal.Intrinsics.g(arg8, o0);
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg2).interactionGeneration;
                    iA0 = Long.compare(arg1, l0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA0 = ((api.android.animation.ValueAnimator) arg8).getAnimatedValue();
                    oA1 = "null cannot be cast to non-null type kotlin.Float";
                    api.kotlin.jvm.internal.Intrinsics.e(oA0, oA1);
                    oA0 = bridge.Runtime.cast(oA0, api.java.lang.Float.class);
                    iA0 = Float.floatToRawIntBits(((api.java.lang.Float) oA0).floatValue());
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(bits2));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(iA0));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits3));
                    ((api.android.view.View) arg5).setTranslationX(Float.intBitsToFloat(bits2));
                    iA0 = -1;
                    if (arg7 != iA0) { block = 4; continue; }
                case 3:
                    iA0 = ((api.android.view.View) arg2).getWidth();
                    iA0 = Float.floatToRawIntBits((float) iA0);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(iA0));
                    block = 5; continue;
                case 4:
                    iA0 = ((api.android.view.View) arg2).getWidth();
                    iA0 = Float.floatToRawIntBits((float) iA0);
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) - Float.intBitsToFloat(iA0));
                case 5:
                    ((api.android.view.View) arg6).setTranslationX(Float.intBitsToFloat(bits2));
                    return;
            }
        }
    }

    /** J(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFFFLandroid/animation/ValueAnimator;)V */
    public static void J(long arg1, Object arg2, float arg3, float arg4, float arg5, float arg6, Object arg7) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        int bits5 = Float.floatToRawIntBits(arg6);
        Object o0 = null, oA0 = null, oA1 = null;
        int iA0 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "animator";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg2).interactionGeneration;
                    iA0 = Long.compare(arg1, l0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA0 = ((api.android.animation.ValueAnimator) arg7).getAnimatedValue();
                    oA1 = "null cannot be cast to non-null type kotlin.Float";
                    api.kotlin.jvm.internal.Intrinsics.e(oA0, oA1);
                    oA0 = bridge.Runtime.cast(oA0, api.java.lang.Float.class);
                    iA0 = Float.floatToRawIntBits(((api.java.lang.Float) oA0).floatValue());
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(bits2));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(iA0));
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) + Float.intBitsToFloat(bits3));
                    ((api.android.view.View) arg2).setTranslationY(Float.intBitsToFloat(bits2));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) - Float.intBitsToFloat(bits4));
                    bits5 = Float.floatToRawIntBits(Float.intBitsToFloat(bits5) * Float.intBitsToFloat(iA0));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) + Float.intBitsToFloat(bits5));
                    ((api.android.view.View) arg2).setAlpha(Float.intBitsToFloat(bits4));
                    return;
            }
        }
    }

    /** a(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/widget/FrameLayout;FFFLandroid/animation/ValueAnimator;)V */
    public static void a(long arg1, Object arg2, Object arg3, float arg4, float arg5, float arg6, Object arg7) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        int bits5 = Float.floatToRawIntBits(arg6);
        api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.F(arg1, arg2, arg3, Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits5), arg7);
        return;
    }

    /** b(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFLandroid/widget/FrameLayout;Landroid/widget/FrameLayout;ILandroid/animation/ValueAnimator;)V */
    public static void b(long arg1, Object arg2, float arg3, float arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.H(arg1, arg2, Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), arg5, arg6, arg7, arg8);
        return;
    }

    /** c(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object c(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.e(arg1, arg2, arg3);
        return arg1;
    }

    /** d(JLcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;FFFFLandroid/animation/ValueAnimator;)V */
    public static void d(long arg1, Object arg2, float arg3, float arg4, float arg5, float arg6, Object arg7) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        int bits5 = Float.floatToRawIntBits(arg6);
        api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer.J(arg1, arg2, Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4), Float.intBitsToFloat(bits5), arg7);
        return;
    }

    /** e(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object e(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "<anonymous parameter 0>";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg2 = "insets";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg2);
        iA1 = api.androidx.core.view.WindowInsetsCompat$Type.systemGestures();
        arg2 = ((api.androidx.core.view.WindowInsetsCompat) arg3).getInsets(iA1);
        o0 = "getInsets(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        i0 = ((api.androidx.core.graphics.Insets) arg2).left;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).sysLeftEdgePx = i0;
        iA1 = ((api.androidx.core.graphics.Insets) arg2).right;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).sysRightEdgePx = iA1;
        return arg3;
    }

    /** f(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V */
    public static void f(Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).v();
        return;
    }

    /** g(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V */
    public static void g(Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).x();
        return;
    }

    /** h(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)V */
    public static void h(Object arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).B();
        return;
    }

    /** i(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)J */
    public static long i(Object arg1) throws Throwable {
        long l0 = 0L;
        l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).interactionGeneration;
        return l0;
    }

    /** j(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).listener;
        return arg1;
    }

    /** k(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;I)V */
    public static void k(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).boundaryDirection = arg2;
        return;
    }

    /** l(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/animation/ValueAnimator;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).settleAnimator = arg2;
        return;
    }

    /** m(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/animation/ValueAnimator;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).verticalSettleAnimator = arg2;
        return;
    }

    /** settleBoundaryToPosition(F)V */
    public static void settleBoundaryToPosition(Object self, float targetX) throws Throwable {
        int bits1 = Float.floatToRawIntBits(targetX);
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o8 = null, o11 = null, o12 = null, oA1 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).currentPage;
                    if (o8 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i5 = Float.floatToRawIntBits(((api.android.view.View) o8).getTranslationX());
                    i7 = Float.floatToRawIntBits(((api.android.view.View) o8).getAlpha());
                    l9 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).interactionGeneration;
                    i0 = 2;
                    o0 = new float[i0];
                    ((float[]) o0)[0] = Float.intBitsToFloat(0);
                    ((float[]) o0)[1] = Float.intBitsToFloat(1065353216);
                    o11 = api.android.animation.ValueAnimator.ofFloat(o0);
                    l0 = 250L;
                    ((api.android.animation.ValueAnimator) o11).setDuration(l0);
                    o0 = api.android.view.animation.DecelerateInterpolator.$allocate();
                    ((api.android.view.animation.DecelerateInterpolator) o0).$init();
                    ((api.android.animation.ValueAnimator) o11).setInterpolator(o0);
                    o12 = api.c5.f.$allocate();
                    o0 = o12;
                    l1 = l9;
                    o3 = self;
                    o4 = o8;
                    i6 = bits1;
                    ((api.c5.f) o0).$init(l1, o3, o4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    ((api.android.animation.ValueAnimator) o11).addUpdateListener(o12);
                    o1 = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) o1).$init();
                    oA1 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$j.$allocate();
                    o0 = oA1;
                    l2 = l9;
                    o4 = self;
                    o5 = o8;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$j) o0).$init(o1, l2, o4, o5);
                    ((api.android.animation.Animator) o11).addListener(oA1);
                    ((api.android.animation.ValueAnimator) o11).start();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).settleAnimator = o11;
                    return;
            }
        }
    }

    /** A(FZ)V */
    public static void A(Object self, float velocityX, int cancelled) throws Throwable {
        int bits1 = Float.floatToRawIntBits(velocityX);
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).currentPage;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.android.view.View) o0).getTranslationX());
                    i1 = ((api.android.view.View) self).getWidth();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 0x3e99999a;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    if (cancelled != 0) { block = 12; continue; }
                case 3:
                    cancelled = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    cancelled = bridge.Runtime.cmpl(Float.intBitsToFloat(cancelled), Float.intBitsToFloat(i1));
                    i0 = -1;
                    if (cancelled > 0) { block = 8; continue; }
                case 4:
                    cancelled = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).dragDirection;
                    if (cancelled != i0) { block = 6; continue; }
                case 5:
                    i1 = -1010302976;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    if (i1 < 0) { block = 8; continue; }
                case 6:
                    i1 = 1;
                    if (cancelled != i1) { block = 12; continue; }
                case 7:
                    cancelled = 0x43c80000;
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(cancelled));
                    if (bits1 <= 0) { block = 12; continue; }
                case 8:
                    bits1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).dragDirection;
                    if (bits1 != i0) { block = 10; continue; }
                case 9:
                    bits1 = ((api.android.view.View) self).getWidth();
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    bits1 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits1));
                    block = 11; continue;
                case 10:
                    bits1 = ((api.android.view.View) self).getWidth();
                    bits1 = Float.floatToRawIntBits((float) bits1);
                case 11:
                    oA2 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$f.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$f) oA2).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).G(Float.intBitsToFloat(bits1), oA2);
                    block = 13; continue;
                case 12:
                    oA1 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$g.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$g) oA1).$init(self);
                    cancelled = 0;
                    oA2 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).G(Float.intBitsToFloat(cancelled), oA1);
                case 13:
                    return;
            }
        }
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).interaction = o0;
        l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).interactionGeneration;
        l2 = 1L;
        l0 = l0 + l2;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).interactionGeneration = l0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isDragging = i0;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isBoundaryDragging = i0;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isVerticalDragging = i0;
        return;
    }

    /** C(Z)V */
    public static void C(Object self, int cancelled) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).getHeight();
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.android.view.View) self).getTranslationY());
                    i2 = ((api.android.view.View) self).getHeight();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    if (cancelled != 0) { block = 6; continue; }
                case 4:
                    cancelled = 0x3e19999a;
                    cancelled = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(cancelled));
                    if (cancelled <= 0) { block = 6; continue; }
                case 5:
                    cancelled = ((api.android.view.View) self).getHeight();
                    cancelled = Float.floatToRawIntBits((float) cancelled);
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$h.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$h) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).I(Float.intBitsToFloat(cancelled), o0);
                    block = 7; continue;
                case 6:
                    oA1 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$i.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$i) oA1).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).I(Float.intBitsToFloat(i1), oA1);
                case 7:
                    return;
            }
        }
    }

    /** D(I)V */
    public static void D(Object self, int direction) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).adjacentPage;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setVisibility(i1);
                    i1 = -1;
                    if (direction != i1) { block = 3; continue; }
                case 2:
                    direction = ((api.android.view.View) self).getWidth();
                    direction = Float.floatToRawIntBits((float) direction);
                    block = 4; continue;
                case 3:
                    direction = ((api.android.view.View) self).getWidth();
                    direction = Float.floatToRawIntBits((float) direction);
                    direction = Float.floatToRawIntBits(-Float.intBitsToFloat(direction));
                case 4:
                    ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(direction));
                case 5:
                    return;
            }
        }
    }

    /** E()V */
    public static void E(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).currentPage;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(i1));
                case 3:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).adjacentPage;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i2 = 4;
                    ((api.android.view.View) o0).setVisibility(i2);
                    ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(i1));
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).dragDirection = i0;
                    return;
            }
        }
    }

    /** G(FLt7/a;)V */
    public static void G(Object self, float targetX, Object onEnd) throws Throwable {
        int bits1 = Float.floatToRawIntBits(targetX);
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o12 = null, o13 = null;
        int i0 = 0, i4 = 0, i5 = 0, i8 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o6 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o9).currentPage;
                    if (o6 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o7 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o9).adjacentPage;
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i4 = Float.floatToRawIntBits(((api.android.view.View) o6).getTranslationX());
                    l10 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o9).interactionGeneration;
                    i8 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o9).dragDirection;
                    i0 = 2;
                    o0 = new float[i0];
                    ((float[]) o0)[0] = Float.intBitsToFloat(0);
                    ((float[]) o0)[1] = Float.intBitsToFloat(1065353216);
                    o12 = api.android.animation.ValueAnimator.ofFloat(o0);
                    l0 = 250L;
                    ((api.android.animation.ValueAnimator) o12).setDuration(l0);
                    o0 = api.android.view.animation.DecelerateInterpolator.$allocate();
                    ((api.android.view.animation.DecelerateInterpolator) o0).$init();
                    ((api.android.animation.ValueAnimator) o12).setInterpolator(o0);
                    o13 = api.c5.g.$allocate();
                    o0 = o13;
                    l1 = l10;
                    o3 = self;
                    i5 = bits1;
                    ((api.c5.g) o0).$init(l1, o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), o6, o7, i8);
                    ((api.android.animation.ValueAnimator) o12).addUpdateListener(o13);
                    o1 = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) o1).$init();
                    o6 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$k.$allocate();
                    o0 = o6;
                    l2 = l10;
                    o4 = self;
                    o5 = onEnd;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$k) o0).$init(o1, l2, o4, o5);
                    ((api.android.animation.Animator) o12).addListener(o6);
                    ((api.android.animation.ValueAnimator) o12).start();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o9).settleAnimator = o12;
                    return;
            }
        }
    }

    /** I(FLt7/a;)V */
    public static void I(Object self, float targetY, Object onEnd) throws Throwable {
        int bits1 = Float.floatToRawIntBits(targetY);
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i4 = Float.floatToRawIntBits(((api.android.view.View) self).getTranslationY());
                    i6 = Float.floatToRawIntBits(((api.android.view.View) self).getAlpha());
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    i2 = 0x3f800000;
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    i7 = i0;
                    block = 3; continue;
                case 2:
                    i7 = i2;
                case 3:
                    l8 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).interactionGeneration;
                    i0 = 2;
                    o0 = new float[i0];
                    ((float[]) o0)[0] = Float.intBitsToFloat(0);
                    ((float[]) o0)[1] = Float.intBitsToFloat(1065353216);
                    o10 = api.android.animation.ValueAnimator.ofFloat(o0);
                    l0 = 200L;
                    ((api.android.animation.ValueAnimator) o10).setDuration(l0);
                    o0 = api.android.view.animation.DecelerateInterpolator.$allocate();
                    ((api.android.view.animation.DecelerateInterpolator) o0).$init();
                    ((api.android.animation.ValueAnimator) o10).setInterpolator(o0);
                    o11 = api.c5.e.$allocate();
                    o0 = o11;
                    l1 = l8;
                    o3 = self;
                    i5 = bits1;
                    ((api.c5.e) o0).$init(l1, o3, Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    ((api.android.animation.ValueAnimator) o10).addUpdateListener(o11);
                    o1 = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) o1).$init();
                    o6 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$l.$allocate();
                    o0 = o6;
                    l2 = l8;
                    o4 = self;
                    o5 = onEnd;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$l) o0).$init(o1, l2, o4, o5);
                    ((api.android.animation.Animator) o10).addListener(o6);
                    ((api.android.animation.ValueAnimator) o10).start();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).verticalSettleAnimator = o10;
                    return;
            }
        }
    }

    /** K()V */
    public static void K(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).adjacentPage;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).currentPage;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).currentPage = o0;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).adjacentPage = o1;
                    api.W4.VisibilityExtensions.c(o0);
                    i2 = 0;
                    o2 = null;
                    ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(i2));
                    ((api.android.view.View) o0).bringToFront();
                    i0 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    api.W4.VisibilityExtensions.b(o1, i4, i0, o3);
                    ((api.android.view.View) o1).setTranslationX(Float.intBitsToFloat(i2));
                    return;
            }
        }
    }

    /** getAdjacentPageContainer()Landroid/widget/FrameLayout; */
    public static Object getAdjacentPageContainer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).adjacentPage;
        return o0;
    }

    /** getCurrentPageContainer()Landroid/widget/FrameLayout; */
    public static Object getCurrentPageContainer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).currentPage;
        return o0;
    }

    /** n(I)V */
    public static void n(Object self, int direction) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).disposed;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).currentPage;
                    if (o0 == null) { block = 13; continue; }
                case 3:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).adjacentPage;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 13; continue;
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).t();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).dragDirection = direction;
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$b.Horizontal;
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).s(o0);
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).listener;
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) o2).f(direction);
                case 7:
                    l2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).interactionGeneration;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).D(direction);
                    i0 = -1;
                    if (direction != i0) { block = 11; continue; }
                case 10:
                    direction = ((api.android.view.View) self).getWidth();
                    direction = Float.floatToRawIntBits((float) direction);
                    direction = Float.floatToRawIntBits(-Float.intBitsToFloat(direction));
                    block = 12; continue;
                case 11:
                    direction = ((api.android.view.View) self).getWidth();
                    direction = Float.floatToRawIntBits((float) direction);
                case 12:
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$e.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$e) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).G(Float.intBitsToFloat(direction), o0);
                    return;
                case 13:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).listener;
                    if (oA1 == null) { block = 15; continue; }
                case 14:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) oA1).e();
                case 15:
                    return;
            }
        }
    }

    /** o(F)V */
    public static void o(Object self, float deltaX) throws Throwable {
        int bits1 = Float.floatToRawIntBits(deltaX);
        Object o0 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).currentPage;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = 0x3e800000;
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(((api.android.view.View) o0).getTranslationX());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(bits1));
                    bits1 = ((api.android.view.View) self).getWidth();
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    i2 = 0x3e99999a;
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i2));
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).boundaryDirection;
                    i3 = -1;
                    i4 = 0;
                    o4 = null;
                    if (i2 != i3) { block = 4; continue; }
                case 3:
                    i2 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits1));
                    i1 = Float.floatToRawIntBits(api.z7.l.i(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i4)));
                    block = 5; continue;
                case 4:
                    i1 = Float.floatToRawIntBits(api.z7.l.i(Float.intBitsToFloat(i1), Float.intBitsToFloat(i4), Float.intBitsToFloat(bits1)));
                case 5:
                    ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(i1));
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i4));
                    if (i2 <= 0) { block = 7; continue; }
                case 6:
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i1)));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(bits1));
                case 7:
                    bits1 = 0x3f000000;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(bits1));
                    i1 = 0x3f800000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i4));
                    bits1 = Float.floatToRawIntBits(api.z7.l.i(Float.intBitsToFloat(i2), Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1)));
                    ((api.android.view.View) o0).setAlpha(Float.intBitsToFloat(bits1));
                    return;
            }
        }
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        ((api.android.view.View) self).$parent$onAttachedToWindow();
        ((api.android.view.View) self).requestApplyInsets();
        return;
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).t();
        ((api.android.view.View) self).$parent$onDetachedFromWindow();
        return;
    }

    /** onFinishInflate()V */
    public static void onFinishInflate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        ((api.android.view.View) self).$parent$onFinishInflate();
        o0 = api.android.widget.FrameLayout.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.android.widget.FrameLayout) o0).$init(o1);
        i1 = api.i3.f.T;
        ((api.android.view.View) o0).setId(i1);
        o1 = api.android.widget.FrameLayout$LayoutParams.$allocate();
        i2 = -1;
        ((api.android.widget.FrameLayout$LayoutParams) o1).$init(i2, i2);
        ((api.android.view.View) o0).setLayoutParams(o1);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).currentPage = o0;
        o0 = api.android.widget.FrameLayout.$allocate();
        o1 = ((api.android.view.View) self).getContext();
        ((api.android.widget.FrameLayout) o0).$init(o1);
        i1 = api.i3.f.S;
        ((api.android.view.View) o0).setId(i1);
        o1 = api.android.widget.FrameLayout$LayoutParams.$allocate();
        ((api.android.widget.FrameLayout$LayoutParams) o1).$init(i2, i2);
        ((api.android.view.View) o0).setLayoutParams(o1);
        i1 = 4;
        ((api.android.view.View) o0).setVisibility(i1);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).adjacentPage = o0;
        ((api.android.view.ViewGroup) self).addView(o0);
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).currentPage;
        ((api.android.view.ViewGroup) self).addView(o0);
        return;
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object ev) throws Throwable {
        Object o0 = null, o1 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ev";
                    api.kotlin.jvm.internal.Intrinsics.g(ev, o0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).disposed;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.android.view.MotionEvent) ev).getActionMasked();
                    if (i0 == 0) { block = 42; continue; }
                case 3:
                    i2 = 1;
                    if (i0 == i2) { block = 38; continue; }
                case 4:
                    i3 = 2;
                    if (i0 == i3) { block = 7; continue; }
                case 5:
                    iA1 = 3;
                    if (i0 == iA1) { block = 38; continue; }
                case 6:
                    block = 41; continue;
                case 7:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).velocityTracker;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.android.view.VelocityTracker) o0).addMovement(ev);
                case 9:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) ev).getX());
                    i3 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).downX);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) ev).getY());
                    i4 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).downY);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i3)));
                    i6 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).downX);
                    i7 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).sysLeftEdgePx;
                    i7 = Float.floatToRawIntBits((float) i7);
                    i7 = bridge.Runtime.cmpg(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    if (i7 < 0) { block = 13; continue; }
                case 10:
                    i7 = ((api.android.view.View) self).getWidth();
                    i8 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).sysRightEdgePx;
                    i7 = i7 - i8;
                    i7 = Float.floatToRawIntBits((float) i7);
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    if (i6 <= 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i6 = i1;
                    block = 14; continue;
                case 13:
                    i6 = i2;
                case 14:
                    i7 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).touchSlop;
                    i8 = Float.floatToRawIntBits((float) i7);
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i8));
                    i9 = 0;
                    o9 = null;
                    i10 = 0x3fc00000;
                    if (i8 <= 0) { block = 27; continue; }
                case 15:
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i10));
                    i8 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i8));
                    if (i8 <= 0) { block = 27; continue; }
                case 16:
                    if (i6 == 0) { block = 18; continue; }
                case 17:
                    return i1;
                case 18:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i9));
                    i3 = -1;
                    if (i0 >= 0) { block = 20; continue; }
                case 19:
                    i0 = i3;
                    block = 21; continue;
                case 20:
                    i0 = i2;
                case 21:
                    if (i0 != i3) { block = 23; continue; }
                case 22:
                    i3 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).hasNext;
                    if (i3 != 0) { block = 25; continue; }
                case 23:
                    if (i0 != i2) { block = 26; continue; }
                case 24:
                    i3 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).hasPrev;
                    if (i3 == 0) { block = 26; continue; }
                case 25:
                    i1 = i2;
                case 26:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) ev).getX());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).r(i0, Float.intBitsToFloat(iA1), i1);
                    return i2;
                case 27:
                    i0 = Float.floatToRawIntBits((float) i7);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 41; continue; }
                case 28:
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i10));
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
                    if (i0 <= 0) { block = 41; continue; }
                case 29:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).activePointerId;
                    i0 = ((api.android.view.MotionEvent) ev).findPointerIndex(i0);
                    if (i0 >= 0) { block = 31; continue; }
                case 30:
                    return i1;
                case 31:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isVerticalDragging = i2;
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) ev).getY(i0));
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).dragStartY = Float.intBitsToFloat(iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).lastVerticalTranslation = Float.intBitsToFloat(i9);
                    ev = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$b.Vertical;
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).s(ev);
                    ev = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).listener;
                    if (ev == null) { block = 33; continue; }
                case 32:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) ev).b();
                case 33:
                    l3 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).interactionGeneration;
                    iA1 = Long.compare(l0, l3);
                    if (iA1 == 0) { block = 35; continue; }
                case 34:
                    return i2;
                case 35:
                    ev = ((api.android.view.View) self).getParent();
                    if (ev == null) { block = 37; continue; }
                case 36:
                    ((api.android.view.ViewParent) ev).requestDisallowInterceptTouchEvent(i2);
                case 37:
                    return i2;
                case 38:
                    ev = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).velocityTracker;
                    if (ev == null) { block = 40; continue; }
                case 39:
                    ((api.android.view.VelocityTracker) ev).recycle();
                case 40:
                    iA1 = 0;
                    ev = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).velocityTracker = ev;
                case 41:
                    return i1;
                case 42:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).u();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).w();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).t();
                    i0 = ((api.android.view.MotionEvent) ev).getPointerId(i1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).activePointerId = i0;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) ev).getX());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).downX = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) ev).getY());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).downY = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) ev).getX());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).lastX = Float.intBitsToFloat(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isDragging = i1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isVerticalDragging = i1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isBoundaryDragging = i1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).dragDirection = i1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).boundaryDirection = i1;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).velocityTracker;
                    if (o0 == null) { block = 44; continue; }
                case 43:
                    ((api.android.view.VelocityTracker) o0).recycle();
                case 44:
                    o0 = api.android.view.VelocityTracker.obtain();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).velocityTracker = o0;
                    if (o0 == null) { block = 46; continue; }
                case 45:
                    ((api.android.view.VelocityTracker) o0).addMovement(ev);
                case 46:
                    return i1;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object event) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).disposed;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).velocityTracker;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.VelocityTracker) o0).addMovement(event);
                case 4:
                    i0 = ((api.android.view.MotionEvent) event).getActionMasked();
                    i2 = 0;
                    o2 = null;
                    i3 = 3;
                    i4 = 1;
                    if (i0 == i4) { block = 16; continue; }
                case 5:
                    i5 = 2;
                    if (i0 == i5) { block = 8; continue; }
                case 6:
                    if (i0 == i3) { block = 16; continue; }
                case 7:
                    block = 43; continue;
                case 8:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isDragging;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getX());
                    i1 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).lastX);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getX());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).lastX = Float.intBitsToFloat(iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).p(Float.intBitsToFloat(i0));
                    block = 43; continue;
                case 10:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isBoundaryDragging;
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getX());
                    i1 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).lastX);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getX());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).lastX = Float.intBitsToFloat(iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).o(Float.intBitsToFloat(i0));
                    block = 43; continue;
                case 12:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isVerticalDragging;
                    if (i0 == 0) { block = 43; continue; }
                case 13:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).activePointerId;
                    i0 = ((api.android.view.MotionEvent) event).findPointerIndex(i0);
                    if (i0 >= 0) { block = 15; continue; }
                case 14:
                    return i4;
                case 15:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getY(i0));
                    i0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).dragStartY);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits(api.z7.l.b(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i2)));
                    i0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).lastVerticalTranslation);
                    i1 = 0x3e99999a;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i1 = 0x3f333333;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(iA1));
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).lastVerticalTranslation = Float.intBitsToFloat(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).q(Float.intBitsToFloat(i0));
                    block = 43; continue;
                case 16:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isDragging;
                    i5 = 1000;
                    if (i0 == 0) { block = 25; continue; }
                case 17:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).velocityTracker;
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    ((api.android.view.VelocityTracker) o0).computeCurrentVelocity(i5);
                case 19:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).velocityTracker;
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    i2 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getXVelocity());
                case 21:
                    iA1 = ((api.android.view.MotionEvent) event).getActionMasked();
                    if (iA1 != i3) { block = 23; continue; }
                case 22:
                    iA1 = i4;
                    block = 24; continue;
                case 23:
                    iA1 = i1;
                case 24:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).A(Float.intBitsToFloat(i2), iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isDragging = i1;
                    block = 39; continue;
                case 25:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isBoundaryDragging;
                    if (i0 == 0) { block = 34; continue; }
                case 26:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).velocityTracker;
                    if (o0 == null) { block = 28; continue; }
                case 27:
                    ((api.android.view.VelocityTracker) o0).computeCurrentVelocity(i5);
                case 28:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).velocityTracker;
                    if (o0 == null) { block = 30; continue; }
                case 29:
                    i2 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getXVelocity());
                case 30:
                    iA1 = ((api.android.view.MotionEvent) event).getActionMasked();
                    if (iA1 != i3) { block = 32; continue; }
                case 31:
                    iA1 = i4;
                    block = 33; continue;
                case 32:
                    iA1 = i1;
                case 33:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).z(Float.intBitsToFloat(i2), iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isBoundaryDragging = i1;
                    block = 39; continue;
                case 34:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isVerticalDragging;
                    if (i0 == 0) { block = 39; continue; }
                case 35:
                    iA1 = ((api.android.view.MotionEvent) event).getActionMasked();
                    if (iA1 != i3) { block = 37; continue; }
                case 36:
                    iA1 = i4;
                    block = 38; continue;
                case 37:
                    iA1 = i1;
                case 38:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).C(iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isVerticalDragging = i1;
                case 39:
                    event = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).velocityTracker;
                    if (event == null) { block = 41; continue; }
                case 40:
                    ((api.android.view.VelocityTracker) event).recycle();
                case 41:
                    iA1 = 0;
                    event = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).velocityTracker = event;
                    event = ((api.android.view.View) self).getParent();
                    if (event == null) { block = 43; continue; }
                case 42:
                    ((api.android.view.ViewParent) event).requestDisallowInterceptTouchEvent(i1);
                case 43:
                    return i4;
            }
        }
    }

    /** p(F)V */
    public static void p(Object self, float deltaX) throws Throwable {
        int bits1 = Float.floatToRawIntBits(deltaX);
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).currentPage;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).adjacentPage;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i2 = Float.floatToRawIntBits(((api.android.view.View) o0).getTranslationX());
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(bits1));
                    bits1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).dragDirection;
                    i3 = 0;
                    o3 = null;
                    i4 = -1;
                    if (bits1 != i4) { block = 6; continue; }
                case 5:
                    bits1 = ((api.android.view.View) self).getWidth();
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    bits1 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits1));
                    bits1 = Float.floatToRawIntBits(api.z7.l.i(Float.intBitsToFloat(i2), Float.intBitsToFloat(bits1), Float.intBitsToFloat(i3)));
                    block = 7; continue;
                case 6:
                    bits1 = ((api.android.view.View) self).getWidth();
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    bits1 = Float.floatToRawIntBits(api.z7.l.i(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(bits1)));
                case 7:
                    ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(bits1));
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).dragDirection;
                    if (i0 != i4) { block = 9; continue; }
                case 8:
                    i0 = ((api.android.view.View) self).getWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
                    block = 10; continue;
                case 9:
                    i0 = ((api.android.view.View) self).getWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i0));
                case 10:
                    ((api.android.view.View) o1).setTranslationX(Float.intBitsToFloat(bits1));
                    return;
            }
        }
    }

    /** q(F)V */
    public static void q(Object self, float translationY) throws Throwable {
        int bits1 = Float.floatToRawIntBits(translationY);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).setTranslationY(Float.intBitsToFloat(bits1));
                    i0 = ((api.android.view.View) self).getHeight();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).getHeight();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i0));
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = 0x3f333333;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
                    i2 = 0x3f800000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i1));
                    i3 = 0x3e99999a;
                    i1 = Float.floatToRawIntBits(api.z7.l.i(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3), Float.intBitsToFloat(i2)));
                    ((api.android.view.View) self).setAlpha(Float.intBitsToFloat(i1));
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).listener;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) o1).g(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                case 5:
                    return;
            }
        }
    }

    /** r(IFZ)V */
    public static void r(Object self, int direction, float arg2, int canDrag) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isDragging = canDrag;
                    i0 = canDrag ^ 1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).isBoundaryDragging = i0;
                    i0 = 0;
                    o0 = null;
                    if (canDrag == 0) { block = 2; continue; }
                case 1:
                    i1 = direction;
                    block = 3; continue;
                case 2:
                    i1 = i0;
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).dragDirection = i1;
                    if (canDrag == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = direction;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).boundaryDirection = i0;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).lastX = Float.intBitsToFloat(bits2);
                    if (canDrag == 0) { block = 8; continue; }
                case 7:
                    oA2 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$b.Horizontal;
                    block = 9; continue;
                case 8:
                    oA2 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$b.Boundary;
                case 9:
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).s(oA2);
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).listener;
                    if (oA2 == null) { block = 11; continue; }
                case 10:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) oA2).f(direction);
                case 11:
                    l2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).interactionGeneration;
                    bits2 = Long.compare(l0, l2);
                    if (bits2 == 0) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    if (canDrag == 0) { block = 15; continue; }
                case 14:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).D(direction);
                case 15:
                    oA1 = ((api.android.view.View) self).getParent();
                    if (oA1 == null) { block = 17; continue; }
                case 16:
                    bits2 = 1;
                    ((api.android.view.ViewParent) oA1).requestDisallowInterceptTouchEvent(bits2);
                case 17:
                    return;
            }
        }
    }

    /** s(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b;)J */
    public static long s(Object self, Object type) throws Throwable {
        long l0 = 0L, l2 = 0L;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).interaction = type;
        l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).interactionGeneration;
        l2 = 1L;
        l0 = l0 + l2;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).interactionGeneration = l0;
        return l0;
    }

    /** setHasNext(Z)V */
    public static void setHasNext(Object self, int has) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).hasNext = has;
        return;
    }

    /** setHasPrev(Z)V */
    public static void setHasPrev(Object self, int has) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).hasPrev = has;
        return;
    }

    /** setListener(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;)V */
    public static void setListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).disposed = i0;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).listener = listener;
        return;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).interaction;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B();
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).settleAnimator;
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).verticalSettleAnimator;
                    i3 = 0;
                    o3 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).settleAnimator = o3;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).verticalSettleAnimator = o3;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.ValueAnimator) o1).cancel();
                case 2:
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    ((api.android.animation.ValueAnimator) o2).cancel();
                case 4:
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    ((api.android.animation.ValueAnimator) o1).removeAllUpdateListeners();
                case 6:
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    ((api.android.animation.Animator) o1).removeAllListeners();
                case 8:
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    ((api.android.animation.ValueAnimator) o2).removeAllUpdateListeners();
                case 10:
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    ((api.android.animation.Animator) o2).removeAllListeners();
                case 12:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).velocityTracker;
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    ((api.android.view.VelocityTracker) o1).recycle();
                case 14:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).velocityTracker = o3;
                    i1 = -1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).activePointerId = i1;
                    i2 = 0;
                    o2 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).boundaryDirection = i2;
                    i3 = 0;
                    o3 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).lastVerticalTranslation = Float.intBitsToFloat(i3);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).E();
                    o4 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).currentPage;
                    i5 = 0x3f800000;
                    if (o4 != null) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    ((api.android.view.View) o4).setAlpha(Float.intBitsToFloat(i5));
                case 17:
                    ((api.android.view.View) self).setTranslationY(Float.intBitsToFloat(i3));
                    ((api.android.view.View) self).setAlpha(Float.intBitsToFloat(i5));
                    o3 = ((api.android.view.View) self).getParent();
                    if (o3 == null) { block = 19; continue; }
                case 18:
                    ((api.android.view.ViewParent) o3).requestDisallowInterceptTouchEvent(i2);
                case 19:
                    if (o0 != null) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    o1 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$d.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i1 = ((int[]) o1)[i0];
                case 22:
                    i0 = 1;
                    if (i1 == i0) { block = 28; continue; }
                case 23:
                    i0 = 2;
                    if (i1 == i0) { block = 28; continue; }
                case 24:
                    i0 = 3;
                    if (i1 == i0) { block = 26; continue; }
                case 25:
                    block = 30; continue;
                case 26:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).listener;
                    if (o0 == null) { block = 30; continue; }
                case 27:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) o0).d(i2);
                    block = 30; continue;
                case 28:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).listener;
                    if (o0 == null) { block = 30; continue; }
                case 29:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) o0).e();
                case 30:
                    return;
            }
        }
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).settleAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.ValueAnimator) o0).cancel();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).settleAnimator = o0;
                    return;
            }
        }
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).E();
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).listener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) o0).e();
                case 2:
                    return;
            }
        }
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).verticalSettleAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.ValueAnimator) o0).cancel();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).verticalSettleAnimator = o0;
                    return;
            }
        }
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).dragDirection;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).E();
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).listener;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) o1).a(i0);
                case 2:
                    return;
            }
        }
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 1;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).disposed = i0;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).t();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).listener = o0;
        return;
    }

    /** z(FZ)V */
    public static void z(Object self, float velocityX, int cancelled) throws Throwable {
        int bits1 = Float.floatToRawIntBits(velocityX);
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (cancelled != 0) { block = 6; continue; }
                case 1:
                    cancelled = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).boundaryDirection;
                    i0 = -1;
                    i1 = 1;
                    if (cancelled != i0) { block = 3; continue; }
                case 2:
                    i0 = -1001914368;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 < 0) { block = 7; continue; }
                case 3:
                    if (cancelled != i1) { block = 6; continue; }
                case 4:
                    cancelled = 0x44480000;
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(cancelled));
                    if (bits1 <= 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    lA1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).interactionGeneration;
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).listener;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).boundaryDirection;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) o0).c(i1);
                case 10:
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).interactionGeneration;
                    bits1 = Long.compare(lA1, l0);
                    if (bits1 == 0) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    bits1 = 0;
                    oA1 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).settleBoundaryToPosition(Float.intBitsToFloat(bits1));
                    return;
            }
        }
    }
}
