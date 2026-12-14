package lowered.com.adguard.mobile.multikit.common.ui.stories;

/** com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer */
public final class StoriesPagerContainer {
    /** Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$a; */
    public static Object G;
    /** Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$b; */
    public Object A;
    public long B;
    public boolean C;
    public boolean D;
    public int E;
    public int F;
    /** Landroid/widget/FrameLayout; */
    public Object e;
    /** Landroid/widget/FrameLayout; */
    public Object i;
    /** Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c; */
    public Object j;
    public boolean k;
    public int l;
    /** Landroid/view/VelocityTracker; */
    public Object m;
    public float n;
    public float o;
    public float p;
    public float q;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public float x;
    /** Landroid/animation/ValueAnimator; */
    public Object y;
    /** Landroid/animation/ValueAnimator; */
    public Object z;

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
        api.kotlin.jvm.internal.p.g(arg1, o0);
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
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.android.widget.FrameLayout) self).$init(arg1, arg2, arg3);
        arg1 = api.android.view.ViewConfiguration.get(arg1);
        iA1 = ((api.android.view.ViewConfiguration) arg1).getScaledTouchSlop();
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).l = iA1;
        iA1 = -1;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).w = iA1;
        iA1 = 24;
        iA1 = Float.floatToRawIntBits((float) iA1);
        arg2 = ((api.android.view.View) self).getResources();
        arg2 = ((api.android.content.res.Resources) arg2).getDisplayMetrics();
        iA2 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg2).density);
        iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(iA1));
        iA2 = (int) Float.intBitsToFloat(iA2);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).E = iA2;
        arg2 = ((api.android.view.View) self).getResources();
        arg2 = ((api.android.content.res.Resources) arg2).getDisplayMetrics();
        iA2 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) arg2).density);
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(iA2));
        iA1 = (int) Float.intBitsToFloat(iA1);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).F = iA1;
        arg1 = api.c5.d.$allocate();
        ((api.c5.d) arg1).$init(self);
        api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(self, arg1);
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
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "$curr";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "animator";
                    api.kotlin.jvm.internal.p.g(arg7, o0);
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg2).B;
                    iA0 = Long.compare(arg1, l0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA0 = ((api.android.animation.ValueAnimator) arg7).getAnimatedValue();
                    oA1 = "null cannot be cast to non-null type kotlin.Float";
                    api.kotlin.jvm.internal.p.e(oA0, oA1);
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
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "$curr";
                    api.kotlin.jvm.internal.p.g(arg5, o0);
                    o0 = "$adj";
                    api.kotlin.jvm.internal.p.g(arg6, o0);
                    o0 = "animator";
                    api.kotlin.jvm.internal.p.g(arg8, o0);
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg2).B;
                    iA0 = Long.compare(arg1, l0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA0 = ((api.android.animation.ValueAnimator) arg8).getAnimatedValue();
                    oA1 = "null cannot be cast to non-null type kotlin.Float";
                    api.kotlin.jvm.internal.p.e(oA0, oA1);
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
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "animator";
                    api.kotlin.jvm.internal.p.g(arg7, o0);
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg2).B;
                    iA0 = Long.compare(arg1, l0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA0 = ((api.android.animation.ValueAnimator) arg7).getAnimatedValue();
                    oA1 = "null cannot be cast to non-null type kotlin.Float";
                    api.kotlin.jvm.internal.p.e(oA0, oA1);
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
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "<anonymous parameter 0>";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        arg2 = "insets";
        api.kotlin.jvm.internal.p.g(arg3, arg2);
        iA1 = api.androidx.core.view.WindowInsetsCompat$Type.systemGestures();
        arg2 = ((api.androidx.core.view.WindowInsetsCompat) arg3).getInsets(iA1);
        o0 = "getInsets(...)";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        i0 = ((api.androidx.core.graphics.Insets) arg2).left;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).E = i0;
        iA1 = ((api.androidx.core.graphics.Insets) arg2).right;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).F = iA1;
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
        l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).B;
        return l0;
    }

    /** j(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;)Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c; */
    public static Object j(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).j;
        return arg1;
    }

    /** k(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;I)V */
    public static void k(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).v = arg2;
        return;
    }

    /** l(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/animation/ValueAnimator;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).y = arg2;
        return;
    }

    /** m(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer;Landroid/animation/ValueAnimator;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) arg1).z = arg2;
        return;
    }

    /** settleBoundaryToPosition(F)V */
    public static void settleBoundaryToPosition(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o8 = null, o11 = null, o12 = null, oA1 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).e;
                    if (o8 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i5 = Float.floatToRawIntBits(((api.android.view.View) o8).getTranslationX());
                    i7 = Float.floatToRawIntBits(((api.android.view.View) o8).getAlpha());
                    l9 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B;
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
                    o1 = api.kotlin.jvm.internal.D.$allocate();
                    ((api.kotlin.jvm.internal.D) o1).$init();
                    oA1 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$j.$allocate();
                    o0 = oA1;
                    l2 = l9;
                    o4 = self;
                    o5 = o8;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$j) o0).$init(o1, l2, o4, o5);
                    ((api.android.animation.Animator) o11).addListener(oA1);
                    ((api.android.animation.ValueAnimator) o11).start();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).y = o11;
                    return;
            }
        }
    }

    /** A(FZ)V */
    public static void A(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.android.view.View) o0).getTranslationX());
                    i1 = ((api.android.view.View) self).getWidth();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 0x3e99999a;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    if (arg2 != 0) { block = 12; continue; }
                case 3:
                    arg2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    arg2 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i1));
                    i0 = -1;
                    if (arg2 > 0) { block = 8; continue; }
                case 4:
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).u;
                    if (arg2 != i0) { block = 6; continue; }
                case 5:
                    i1 = -1010302976;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    if (i1 < 0) { block = 8; continue; }
                case 6:
                    i1 = 1;
                    if (arg2 != i1) { block = 12; continue; }
                case 7:
                    arg2 = 0x43c80000;
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(arg2));
                    if (bits1 <= 0) { block = 12; continue; }
                case 8:
                    bits1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).u;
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
                    arg2 = 0;
                    oA2 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).G(Float.intBitsToFloat(arg2), oA1);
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
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).A = o0;
        l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B;
        l2 = 1L;
        l0 = l0 + l2;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B = l0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).r = i0;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).t = i0;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).s = i0;
        return;
    }

    /** C(Z)V */
    public static void C(Object self, int arg1) throws Throwable {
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
                    if (arg1 != 0) { block = 6; continue; }
                case 4:
                    arg1 = 0x3e19999a;
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(arg1));
                    if (arg1 <= 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.android.view.View) self).getHeight();
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$h.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$h) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).I(Float.intBitsToFloat(arg1), o0);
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
    public static void D(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).i;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setVisibility(i1);
                    i1 = -1;
                    if (arg1 != i1) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.view.View) self).getWidth();
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    block = 4; continue;
                case 3:
                    arg1 = ((api.android.view.View) self).getWidth();
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg1 = Float.floatToRawIntBits(-Float.intBitsToFloat(arg1));
                case 4:
                    ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(arg1));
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).e;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(i1));
                case 3:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).i;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i2 = 4;
                    ((api.android.view.View) o0).setVisibility(i2);
                    ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(i1));
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).u = i0;
                    return;
            }
        }
    }

    /** G(FLt7/a;)V */
    public static void G(Object self, float arg1, Object arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o12 = null, o13 = null;
        int i0 = 0, i4 = 0, i5 = 0, i8 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o9 = self;
                    o6 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o9).e;
                    if (o6 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o7 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o9).i;
                    if (o7 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i4 = Float.floatToRawIntBits(((api.android.view.View) o6).getTranslationX());
                    l10 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o9).B;
                    i8 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o9).u;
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
                    o1 = api.kotlin.jvm.internal.D.$allocate();
                    ((api.kotlin.jvm.internal.D) o1).$init();
                    o6 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$k.$allocate();
                    o0 = o6;
                    l2 = l10;
                    o4 = self;
                    o5 = arg2;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$k) o0).$init(o1, l2, o4, o5);
                    ((api.android.animation.Animator) o12).addListener(o6);
                    ((api.android.animation.ValueAnimator) o12).start();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) o9).y = o12;
                    return;
            }
        }
    }

    /** I(FLt7/a;)V */
    public static void I(Object self, float arg1, Object arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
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
                    l8 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B;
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
                    o1 = api.kotlin.jvm.internal.D.$allocate();
                    ((api.kotlin.jvm.internal.D) o1).$init();
                    o6 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$l.$allocate();
                    o0 = o6;
                    l2 = l8;
                    o4 = self;
                    o5 = arg2;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$l) o0).$init(o1, l2, o4, o5);
                    ((api.android.animation.Animator) o10).addListener(o6);
                    ((api.android.animation.ValueAnimator) o10).start();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).z = o10;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).e;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).e = o0;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).i = o1;
                    api.W4.r.c(o0);
                    i2 = 0;
                    o2 = null;
                    ((api.android.view.View) o0).setTranslationX(Float.intBitsToFloat(i2));
                    ((api.android.view.View) o0).bringToFront();
                    i0 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    api.W4.r.b(o1, i4, i0, o3);
                    ((api.android.view.View) o1).setTranslationX(Float.intBitsToFloat(i2));
                    return;
            }
        }
    }

    /** getAdjacentPageContainer()Landroid/widget/FrameLayout; */
    public static Object getAdjacentPageContainer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).i;
        return o0;
    }

    /** getCurrentPageContainer()Landroid/widget/FrameLayout; */
    public static Object getCurrentPageContainer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).e;
        return o0;
    }

    /** n(I)V */
    public static void n(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).k;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).e;
                    if (o0 == null) { block = 13; continue; }
                case 3:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).i;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 13; continue;
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).t();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).u = arg1;
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$b.Horizontal;
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).s(o0);
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).j;
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) o2).f(arg1);
                case 7:
                    l2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    return;
                case 9:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).D(arg1);
                    i0 = -1;
                    if (arg1 != i0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.android.view.View) self).getWidth();
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg1 = Float.floatToRawIntBits(-Float.intBitsToFloat(arg1));
                    block = 12; continue;
                case 11:
                    arg1 = ((api.android.view.View) self).getWidth();
                    arg1 = Float.floatToRawIntBits((float) arg1);
                case 12:
                    o0 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$e.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$e) o0).$init(self);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).G(Float.intBitsToFloat(arg1), o0);
                    return;
                case 13:
                    oA1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).j;
                    if (oA1 == null) { block = 15; continue; }
                case 14:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) oA1).e();
                case 15:
                    return;
            }
        }
    }

    /** o(F)V */
    public static void o(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).e;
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
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).v;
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
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).e = o0;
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
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).i = o0;
        ((api.android.view.ViewGroup) self).addView(o0);
        o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).e;
        ((api.android.view.ViewGroup) self).addView(o0);
        return;
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        long l0 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ev";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).k;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).m;
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.android.view.VelocityTracker) o0).addMovement(arg1);
                case 9:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i3 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).n);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i4 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).o);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i5 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i3)));
                    i6 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).n);
                    i7 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).E;
                    i7 = Float.floatToRawIntBits((float) i7);
                    i7 = bridge.Runtime.cmpg(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    if (i7 < 0) { block = 13; continue; }
                case 10:
                    i7 = ((api.android.view.View) self).getWidth();
                    i8 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).F;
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
                    i7 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).l;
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
                    i3 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).D;
                    if (i3 != 0) { block = 25; continue; }
                case 23:
                    if (i0 != i2) { block = 26; continue; }
                case 24:
                    i3 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).C;
                    if (i3 == 0) { block = 26; continue; }
                case 25:
                    i1 = i2;
                case 26:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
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
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).w;
                    i0 = ((api.android.view.MotionEvent) arg1).findPointerIndex(i0);
                    if (i0 >= 0) { block = 31; continue; }
                case 30:
                    return i1;
                case 31:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).s = i2;
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i0));
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).q = Float.intBitsToFloat(iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).x = Float.intBitsToFloat(i9);
                    arg1 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$b.Vertical;
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).s(arg1);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).j;
                    if (arg1 == null) { block = 33; continue; }
                case 32:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) arg1).b();
                case 33:
                    l3 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B;
                    iA1 = Long.compare(l0, l3);
                    if (iA1 == 0) { block = 35; continue; }
                case 34:
                    return i2;
                case 35:
                    arg1 = ((api.android.view.View) self).getParent();
                    if (arg1 == null) { block = 37; continue; }
                case 36:
                    ((api.android.view.ViewParent) arg1).requestDisallowInterceptTouchEvent(i2);
                case 37:
                    return i2;
                case 38:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).m;
                    if (arg1 == null) { block = 40; continue; }
                case 39:
                    ((api.android.view.VelocityTracker) arg1).recycle();
                case 40:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).m = arg1;
                case 41:
                    return i1;
                case 42:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).u();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).w();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).t();
                    i0 = ((api.android.view.MotionEvent) arg1).getPointerId(i1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).w = i0;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).n = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).o = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).p = Float.intBitsToFloat(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).r = i1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).s = i1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).t = i1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).u = i1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).v = i1;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).m;
                    if (o0 == null) { block = 44; continue; }
                case 43:
                    ((api.android.view.VelocityTracker) o0).recycle();
                case 44:
                    o0 = api.android.view.VelocityTracker.obtain();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).m = o0;
                    if (o0 == null) { block = 46; continue; }
                case 45:
                    ((api.android.view.VelocityTracker) o0).addMovement(arg1);
                case 46:
                    return i1;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).k;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).m;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.VelocityTracker) o0).addMovement(arg1);
                case 4:
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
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
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).r;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i1 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).p);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).p = Float.intBitsToFloat(iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).p(Float.intBitsToFloat(i0));
                    block = 43; continue;
                case 10:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).t;
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i1 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).p);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).p = Float.intBitsToFloat(iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).o(Float.intBitsToFloat(i0));
                    block = 43; continue;
                case 12:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).s;
                    if (i0 == 0) { block = 43; continue; }
                case 13:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).w;
                    i0 = ((api.android.view.MotionEvent) arg1).findPointerIndex(i0);
                    if (i0 >= 0) { block = 15; continue; }
                case 14:
                    return i4;
                case 15:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY(i0));
                    i0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).q);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i0));
                    iA1 = Float.floatToRawIntBits(api.z7.l.b(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i2)));
                    i0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).x);
                    i1 = 0x3e99999a;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i1 = 0x3f333333;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(iA1));
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).x = Float.intBitsToFloat(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).q(Float.intBitsToFloat(i0));
                    block = 43; continue;
                case 16:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).r;
                    i5 = 1000;
                    if (i0 == 0) { block = 25; continue; }
                case 17:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).m;
                    if (o0 == null) { block = 19; continue; }
                case 18:
                    ((api.android.view.VelocityTracker) o0).computeCurrentVelocity(i5);
                case 19:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).m;
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    i2 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getXVelocity());
                case 21:
                    iA1 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    if (iA1 != i3) { block = 23; continue; }
                case 22:
                    iA1 = i4;
                    block = 24; continue;
                case 23:
                    iA1 = i1;
                case 24:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).A(Float.intBitsToFloat(i2), iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).r = i1;
                    block = 39; continue;
                case 25:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).t;
                    if (i0 == 0) { block = 34; continue; }
                case 26:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).m;
                    if (o0 == null) { block = 28; continue; }
                case 27:
                    ((api.android.view.VelocityTracker) o0).computeCurrentVelocity(i5);
                case 28:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).m;
                    if (o0 == null) { block = 30; continue; }
                case 29:
                    i2 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o0).getXVelocity());
                case 30:
                    iA1 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    if (iA1 != i3) { block = 32; continue; }
                case 31:
                    iA1 = i4;
                    block = 33; continue;
                case 32:
                    iA1 = i1;
                case 33:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).z(Float.intBitsToFloat(i2), iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).t = i1;
                    block = 39; continue;
                case 34:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).s;
                    if (i0 == 0) { block = 39; continue; }
                case 35:
                    iA1 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    if (iA1 != i3) { block = 37; continue; }
                case 36:
                    iA1 = i4;
                    block = 38; continue;
                case 37:
                    iA1 = i1;
                case 38:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).C(iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).s = i1;
                case 39:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).m;
                    if (arg1 == null) { block = 41; continue; }
                case 40:
                    ((api.android.view.VelocityTracker) arg1).recycle();
                case 41:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).m = arg1;
                    arg1 = ((api.android.view.View) self).getParent();
                    if (arg1 == null) { block = 43; continue; }
                case 42:
                    ((api.android.view.ViewParent) arg1).requestDisallowInterceptTouchEvent(i1);
                case 43:
                    return i4;
            }
        }
    }

    /** p(F)V */
    public static void p(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).i;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i2 = Float.floatToRawIntBits(((api.android.view.View) o0).getTranslationX());
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(bits1));
                    bits1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).u;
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
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).u;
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
    public static void q(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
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
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).j;
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) o1).g(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                case 5:
                    return;
            }
        }
    }

    /** r(IFZ)V */
    public static void r(Object self, int arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).r = arg3;
                    i0 = arg3 ^ 1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).t = i0;
                    i0 = 0;
                    o0 = null;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    i1 = arg1;
                    block = 3; continue;
                case 2:
                    i1 = i0;
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).u = i1;
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = arg1;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).v = i0;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).p = Float.intBitsToFloat(bits2);
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    oA2 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$b.Horizontal;
                    block = 9; continue;
                case 8:
                    oA2 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$b.Boundary;
                case 9:
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).s(oA2);
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).j;
                    if (oA2 == null) { block = 11; continue; }
                case 10:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) oA2).f(arg1);
                case 11:
                    l2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B;
                    bits2 = Long.compare(l0, l2);
                    if (bits2 == 0) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    if (arg3 == 0) { block = 15; continue; }
                case 14:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).D(arg1);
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
    public static long s(Object self, Object arg1) throws Throwable {
        long l0 = 0L, l2 = 0L;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).A = arg1;
        l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B;
        l2 = 1L;
        l0 = l0 + l2;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B = l0;
        return l0;
    }

    /** setHasNext(Z)V */
    public static void setHasNext(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).D = arg1;
        return;
    }

    /** setHasPrev(Z)V */
    public static void setHasPrev(Object self, int arg1) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).C = arg1;
        return;
    }

    /** setListener(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesPagerContainer$c;)V */
    public static void setListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "listener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).k = i0;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).j = arg1;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).A;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B();
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).y;
                    o2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).z;
                    i3 = 0;
                    o3 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).y = o3;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).z = o3;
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
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).m;
                    if (o1 == null) { block = 14; continue; }
                case 13:
                    ((api.android.view.VelocityTracker) o1).recycle();
                case 14:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).m = o3;
                    i1 = -1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).w = i1;
                    i2 = 0;
                    o2 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).v = i2;
                    i3 = 0;
                    o3 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).x = Float.intBitsToFloat(i3);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).E();
                    o4 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).e;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).j;
                    if (o0 == null) { block = 30; continue; }
                case 27:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) o0).d(i2);
                    block = 30; continue;
                case 28:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).j;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).y;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.ValueAnimator) o0).cancel();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).y = o0;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).j;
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).z;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.ValueAnimator) o0).cancel();
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).z = o0;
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
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).u;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B();
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).E();
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).j;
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
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).k = i0;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).t();
        i0 = 0;
        o0 = null;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).j = o0;
        return;
    }

    /** z(FZ)V */
    public static void z(Object self, float arg1, int arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != 0) { block = 6; continue; }
                case 1:
                    arg2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).v;
                    i0 = -1;
                    i1 = 1;
                    if (arg2 != i0) { block = 3; continue; }
                case 2:
                    i0 = -1001914368;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 < 0) { block = 7; continue; }
                case 3:
                    if (arg2 != i1) { block = 6; continue; }
                case 4:
                    arg2 = 0x44480000;
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(arg2));
                    if (bits1 <= 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    lA1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B;
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).j;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).v;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer$c) o0).c(i1);
                case 10:
                    l0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesPagerContainer) self).B;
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
