package lowered.N4;

/** RVFastScroller.kt (N4.N) */
public final class RVFastScroller {
    /** LN4/N$e; */
    public static Object y;
    /** Landroidx/recyclerview/widget/RecyclerView; */
    public Object a;
    public int colorNormal;
    public int colorPressed;
    /** Lt7/a; */
    public Object onScrollStarted;
    public int thumbWidth;
    public int touchWidth;
    public int padding;
    public float thumbY;
    public int thumbHeight;
    public float thumbScrollRange;
    public int rvWidth;
    public int rvHeight;
    public int rvPaddingTop;
    public int rvPaddingBottom;
    public int scrollableRange;
    public int state;
    public boolean needRecompute;
    /** Le7/g; */
    public Object layoutManager;
    public float alpha;
    /** Landroid/animation/ValueAnimator; */
    public Object showHideAnimator;
    public int animationState;
    /** Ljava/lang/Runnable; */
    public Object hideRunnable;
    public float lastRawY;
    public float pendingScrollOffset;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.N4.RVFastScroller$e.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N4.RVFastScroller$e) o0).$init(o1);
        api.N4.RVFastScroller.y = o0;
        return;
    }

    /** <init>(Landroidx/recyclerview/widget/RecyclerView;IILt7/a;)V */
    public static void initialize(Object self, Object rv, int colorNormal, int colorPressed, Object onScrollStarted) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rv";
                    api.kotlin.jvm.internal.Intrinsics.g(rv, o0);
                    ((api.androidx.recyclerview.widget.RecyclerView$ItemDecoration) self).$init();
                    ((api.N4.RVFastScroller) self).a = rv;
                    ((api.N4.RVFastScroller) self).colorNormal = colorNormal;
                    ((api.N4.RVFastScroller) self).colorPressed = colorPressed;
                    ((api.N4.RVFastScroller) self).onScrollStarted = onScrollStarted;
                    oA2 = ((api.android.view.View) rv).getContext();
                    oA3 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(oA2, oA3);
                    iA4 = api.i3.b.r1;
                    colorNormal = Float.floatToRawIntBits(api.y3.DimensionExtensions.b(oA2, iA4));
                    colorNormal = (int) Float.intBitsToFloat(colorNormal);
                    ((api.N4.RVFastScroller) self).thumbWidth = colorNormal;
                    oA2 = ((api.android.view.View) rv).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(oA2, oA3);
                    iA4 = api.i3.b.s1;
                    colorNormal = Float.floatToRawIntBits(api.y3.DimensionExtensions.b(oA2, iA4));
                    colorNormal = (int) Float.intBitsToFloat(colorNormal);
                    ((api.N4.RVFastScroller) self).touchWidth = colorNormal;
                    oA2 = ((api.android.view.View) rv).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(oA2, oA3);
                    colorPressed = api.i3.b.t1;
                    colorNormal = Float.floatToRawIntBits(api.y3.DimensionExtensions.b(oA2, colorPressed));
                    colorNormal = (int) Float.intBitsToFloat(colorNormal);
                    ((api.N4.RVFastScroller) self).padding = colorNormal;
                    colorNormal = 1;
                    ((api.N4.RVFastScroller) self).needRecompute = colorNormal;
                    oA2 = api.N4.RVFastScroller$f.$allocate();
                    ((api.N4.RVFastScroller$f) oA2).$init(self);
                    oA2 = api.e7.h.b(oA2);
                    ((api.N4.RVFastScroller) self).layoutManager = oA2;
                    colorNormal = 0x3f800000;
                    ((api.N4.RVFastScroller) self).alpha = Float.intBitsToFloat(colorNormal);
                    colorNormal = 2;
                    oA2 = new float[colorNormal];
                    ((float[]) oA2)[0] = Float.intBitsToFloat(0);
                    ((float[]) oA2)[1] = Float.intBitsToFloat(1065353216);
                    oA2 = api.android.animation.ValueAnimator.ofFloat(oA2);
                    oA3 = api.N4.RVFastScroller$c.$allocate();
                    ((api.N4.RVFastScroller$c) oA3).$init(self);
                    ((api.android.animation.Animator) oA2).addListener(oA3);
                    oA3 = api.N4.RVFastScroller$d.$allocate();
                    ((api.N4.RVFastScroller$d) oA3).$init(self);
                    ((api.android.animation.ValueAnimator) oA2).addUpdateListener(oA3);
                    ((api.N4.RVFastScroller) self).showHideAnimator = oA2;
                    oA2 = api.N4.M.$allocate();
                    ((api.N4.M) oA2).$init(self);
                    ((api.N4.RVFastScroller) self).hideRunnable = oA2;
                    colorNormal = 0;
                    oA2 = null;
                    ((api.android.view.View) rv).setVerticalScrollBarEnabled(colorNormal);
                    ((api.androidx.recyclerview.widget.RecyclerView) rv).addItemDecoration(self);
                    ((api.androidx.recyclerview.widget.RecyclerView) rv).addOnItemTouchListener(self);
                    oA2 = api.N4.RVFastScroller$a.$allocate();
                    ((api.N4.RVFastScroller$a) oA2).$init(self);
                    ((api.androidx.recyclerview.widget.RecyclerView) rv).addOnScrollListener(oA2);
                    rv = ((api.androidx.recyclerview.widget.RecyclerView) rv).getAdapter();
                    if (rv == null) { block = 2; continue; }
                case 1:
                    oA2 = api.N4.RVFastScroller$b.$allocate();
                    ((api.N4.RVFastScroller$b) oA2).$init(self);
                    ((api.androidx.recyclerview.widget.RecyclerView$Adapter) rv).registerAdapterDataObserver(oA2);
                case 2:
                    return;
            }
        }
    }

    /** a(LN4/N;)V */
    public static void a(Object arg1) throws Throwable {
        api.N4.RVFastScroller.n(arg1);
        return;
    }

    /** b(LN4/N;)V */
    public static void b(Object arg1) throws Throwable {
        ((api.N4.RVFastScroller) arg1).j();
        return;
    }

    /** c(LN4/N;)Landroidx/recyclerview/widget/RecyclerView; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.N4.RVFastScroller) arg1).a;
        return arg1;
    }

    /** d(LN4/N;)Landroid/animation/ValueAnimator; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.N4.RVFastScroller) arg1).showHideAnimator;
        return arg1;
    }

    /** e(LN4/N;)V */
    public static void e(Object arg1) throws Throwable {
        ((api.N4.RVFastScroller) arg1).requestRedraw();
        return;
    }

    /** f(LN4/N;F)V */
    public static void f(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.N4.RVFastScroller) arg1).alpha = Float.intBitsToFloat(bits1);
        return;
    }

    /** g(LN4/N;I)V */
    public static void g(Object arg1, int arg2) throws Throwable {
        ((api.N4.RVFastScroller) arg1).animationState = arg2;
        return;
    }

    /** h(LN4/N;Z)V */
    public static void h(Object arg1, int arg2) throws Throwable {
        ((api.N4.RVFastScroller) arg1).needRecompute = arg2;
        return;
    }

    /** hide(I)V */
    public static void hide(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.RVFastScroller) self).showHideAnimator;
                    i1 = ((api.N4.RVFastScroller) self).animationState;
                    i2 = 1;
                    i3 = 2;
                    if (i1 != i2) { block = 2; continue; }
                case 1:
                    ((api.android.animation.ValueAnimator) o0).cancel();
                    ((api.N4.RVFastScroller) self).animationState = i3;
                case 2:
                    i1 = ((api.N4.RVFastScroller) self).animationState;
                    if (i1 != i3) { block = 4; continue; }
                case 3:
                    i1 = 3;
                    ((api.N4.RVFastScroller) self).animationState = i1;
                    i1 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).alpha);
                    o3 = new float[i3];
                    i4 = 0;
                    o4 = null;
                    ((float[]) o3)[i4] = Float.intBitsToFloat(i1);
                    i1 = 0;
                    o1 = null;
                    ((float[]) o3)[i2] = Float.intBitsToFloat(i1);
                    ((api.android.animation.ValueAnimator) o0).setFloatValues(o3);
                    l1 = (long) arg1;
                    ((api.android.animation.ValueAnimator) o0).setDuration(l1);
                    ((api.android.animation.ValueAnimator) o0).start();
                case 4:
                    return;
            }
        }
    }

    /** i(LN4/N;I)V */
    public static void i(Object arg1, int arg2) throws Throwable {
        ((api.N4.RVFastScroller) arg1).setState(arg2);
        return;
    }

    /** isPointInsideVerticalThumb(FF)Z */
    public static int isPointInsideVerticalThumb(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.N4.RVFastScroller) self).rvPaddingTop;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).thumbY);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = ((api.N4.RVFastScroller) self).rvWidth;
                    i2 = ((api.N4.RVFastScroller) self).touchWidth;
                    i1 = i1 - i2;
                    i1 = Float.floatToRawIntBits((float) i1);
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    if (bits1 < 0) { block = 4; continue; }
                case 1:
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (bits1 < 0) { block = 4; continue; }
                case 2:
                    bits1 = ((api.N4.RVFastScroller) self).thumbHeight;
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits1));
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (bits1 >= 0) { block = 4; continue; }
                case 3:
                    bits1 = 1;
                    block = 5; continue;
                case 4:
                    bits1 = 0;
                    oA1 = null;
                case 5:
                    return bits1;
            }
        }
    }

    /** n(LN4/N;)V */
    public static void n(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 500;
        ((api.N4.RVFastScroller) arg1).hide(i0);
        return;
    }

    /** requestRedraw()V */
    public static void requestRedraw(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.RVFastScroller) self).a;
        ((api.android.view.View) o0).invalidate();
        return;
    }

    /** setState(I)V */
    public static void setState(Object self, int st) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.N4.RVFastScroller) self).state;
                    i1 = 1;
                    i2 = 2;
                    if (i0 != i2) { block = 3; continue; }
                case 1:
                    if (st == i2) { block = 3; continue; }
                case 2:
                    ((api.N4.RVFastScroller) self).needRecompute = i1;
                    i0 = 0;
                    o0 = null;
                    ((api.N4.RVFastScroller) self).pendingScrollOffset = Float.intBitsToFloat(i0);
                case 3:
                    if (st != 0) { block = 5; continue; }
                case 4:
                    ((api.N4.RVFastScroller) self).requestRedraw();
                    block = 6; continue;
                case 5:
                    ((api.N4.RVFastScroller) self).show();
                case 6:
                    i0 = ((api.N4.RVFastScroller) self).state;
                    if (i0 != i2) { block = 9; continue; }
                case 7:
                    if (st == i2) { block = 9; continue; }
                case 8:
                    i0 = 3000;
                    ((api.N4.RVFastScroller) self).resetHideDelay(i0);
                    block = 11; continue;
                case 9:
                    if (st != i1) { block = 11; continue; }
                case 10:
                    i0 = 1500;
                    ((api.N4.RVFastScroller) self).resetHideDelay(i0);
                case 11:
                    ((api.N4.RVFastScroller) self).state = st;
                    return;
            }
        }
    }

    /** cancelHide()V */
    public static void cancelHide(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.N4.RVFastScroller) self).a;
        o1 = ((api.N4.RVFastScroller) self).hideRunnable;
        ((api.android.view.View) o0).removeCallbacks(o1);
        return;
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.N4.RVFastScroller) self).rvWidth;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.N4.RVFastScroller) self).rvHeight;
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.N4.RVFastScroller) self).a;
                    i0 = ((api.android.view.View) o0).getWidth();
                    ((api.N4.RVFastScroller) self).rvWidth = i0;
                    o0 = ((api.N4.RVFastScroller) self).a;
                    i0 = ((api.android.view.View) o0).getHeight();
                    ((api.N4.RVFastScroller) self).rvHeight = i0;
                case 3:
                    o0 = ((api.N4.RVFastScroller) self).a;
                    i0 = ((api.android.view.View) o0).getPaddingTop();
                    ((api.N4.RVFastScroller) self).rvPaddingTop = i0;
                    o0 = ((api.N4.RVFastScroller) self).a;
                    i0 = ((api.android.view.View) o0).getPaddingBottom();
                    ((api.N4.RVFastScroller) self).rvPaddingBottom = i0;
                    i0 = 0;
                    o0 = null;
                    ((api.N4.RVFastScroller) self).needRecompute = i0;
                    o1 = ((api.N4.RVFastScroller) self).a;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView) o1).computeVerticalScrollOffset();
                    o2 = ((api.N4.RVFastScroller) self).a;
                    i2 = ((api.androidx.recyclerview.widget.RecyclerView) o2).computeVerticalScrollRange();
                    o3 = ((api.N4.RVFastScroller) self).a;
                    i3 = ((api.androidx.recyclerview.widget.RecyclerView) o3).computeVerticalScrollExtent();
                    i2 = i2 - i3;
                    ((api.N4.RVFastScroller) self).scrollableRange = i2;
                    if (i2 > 0) { block = 5; continue; }
                case 4:
                    ((api.N4.RVFastScroller) self).setState(i0);
                    return;
                case 5:
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i2 = ((api.N4.RVFastScroller) self).rvHeight;
                    i3 = ((api.N4.RVFastScroller) self).rvPaddingTop;
                    i2 = i2 - i3;
                    i3 = ((api.N4.RVFastScroller) self).rvPaddingBottom;
                    i2 = i2 - i3;
                    i3 = i2 / 3;
                    ((api.N4.RVFastScroller) self).thumbHeight = i3;
                    i2 = i2 - i3;
                    if (i2 > 0) { block = 7; continue; }
                case 6:
                    ((api.N4.RVFastScroller) self).setState(i0);
                    return;
                case 7:
                    i0 = Float.floatToRawIntBits((float) i2);
                    ((api.N4.RVFastScroller) self).thumbScrollRange = Float.intBitsToFloat(i0);
                    ((api.N4.RVFastScroller) self).p(Float.intBitsToFloat(i1));
                    i0 = ((api.N4.RVFastScroller) self).state;
                    i1 = 1;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    ((api.N4.RVFastScroller) self).setState(i1);
                case 10:
                    return;
            }
        }
    }

    /** k()Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/LinearRecyclerLayoutManager; */
    public static Object getLayoutManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N4.RVFastScroller) self).layoutManager;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager.class);
        return o0;
    }

    /** l(Landroid/view/MotionEvent;)Z */
    public static int l(Object self, Object me) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.N4.RVFastScroller) self).state;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == i2) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) me).getX());
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) me).getY());
                    i0 = ((api.N4.RVFastScroller) self).isPointInsideVerticalThumb(Float.intBitsToFloat(i0), Float.intBitsToFloat(i3));
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    ((api.N4.RVFastScroller) self).cancelHide();
                    i0 = 2;
                    ((api.N4.RVFastScroller) self).setState(i0);
                    ((api.N4.RVFastScroller) self).requestRedraw();
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) me).getRawY());
                    ((api.N4.RVFastScroller) self).lastRawY = Float.intBitsToFloat(iA1);
                    me = ((api.N4.RVFastScroller) self).onScrollStarted;
                    if (me == null) { block = 6; continue; }
                case 5:
                    ((api.t7.Functions$a) me).invoke();
                case 6:
                    return i2;
            }
        }
    }

    /** m(Landroid/view/MotionEvent;)V */
    public static void m(Object self, Object me) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.N4.RVFastScroller) self).state;
                    i1 = 2;
                    if (i0 != i1) { block = 9; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).thumbScrollRange);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    ((api.N4.RVFastScroller) self).show();
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) me).getRawY());
                    i0 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).lastRawY);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i0));
                    ((api.N4.RVFastScroller) self).lastRawY = Float.intBitsToFloat(iA1);
                    iA1 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).thumbY);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(iA1));
                    i2 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).thumbScrollRange);
                    i0 = Float.floatToRawIntBits(api.z7.l.i(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2)));
                    ((api.N4.RVFastScroller) self).thumbY = Float.intBitsToFloat(i0);
                    ((api.N4.RVFastScroller) self).requestRedraw();
                    o0 = ((api.N4.RVFastScroller) self).a;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).computeVerticalScrollRange();
                    i1 = ((api.N4.RVFastScroller) self).rvHeight;
                    i2 = ((api.N4.RVFastScroller) self).rvPaddingTop;
                    i1 = i1 - i2;
                    i2 = ((api.N4.RVFastScroller) self).rvPaddingBottom;
                    i1 = i1 - i2;
                    i0 = i0 - i1;
                    if (i0 > 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i1 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).pendingScrollOffset);
                    i2 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).thumbY);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(iA1));
                    iA1 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).thumbScrollRange);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(iA1));
                    iA1 = Float.floatToRawIntBits((float) i0);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(iA1));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    iA1 = (int) Float.intBitsToFloat(i1);
                    i0 = Float.floatToRawIntBits((float) iA1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i0));
                    ((api.N4.RVFastScroller) self).pendingScrollOffset = Float.intBitsToFloat(i1);
                    if (iA1 == 0) { block = 9; continue; }
                case 6:
                    i0 = api.java.lang.Math.abs(iA1);
                    i1 = ((api.N4.RVFastScroller) self).rvHeight;
                    if (i0 <= i1) { block = 8; continue; }
                case 7:
                    iA1 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).thumbY);
                    i0 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).thumbScrollRange);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i0));
                    ((api.N4.RVFastScroller) self).o(Float.intBitsToFloat(iA1));
                    block = 9; continue;
                case 8:
                    o0 = ((api.N4.RVFastScroller) self).a;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) o0).scrollBy(i1, iA1);
                case 9:
                    return;
            }
        }
    }

    /** o(F)V */
    public static void o(Object self, float ratio) throws Throwable {
        int bits1 = Float.floatToRawIntBits(ratio);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N4.RVFastScroller) self).getLayoutManager();
                    i0 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o0).findFirstVisibleItemPosition();
                    o1 = ((api.N4.RVFastScroller) self).getLayoutManager();
                    i1 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o1).findLastVisibleItemPosition();
                    i1 = i1 - i0;
                    o0 = ((api.N4.RVFastScroller) self).a;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getAdapter();
                    i2 = 0;
                    o2 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$Adapter) o0).getItemCount();
                    block = 3; continue;
                case 2:
                    i0 = i2;
                case 3:
                    i0 = i0 - i1;
                    if (i0 > 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i1 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits1));
                    bits1 = api.v7.a.d(Float.intBitsToFloat(i1));
                    bits1 = api.z7.l.j(bits1, i2, i0);
                    o0 = ((api.N4.RVFastScroller) self).getLayoutManager();
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) o0).scrollToPositionWithOffset(bits1, i2);
                    return;
            }
        }
    }

    /** onDrawOver(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onDrawOver(Object self, Object canvas, Object parent, Object st) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.Intrinsics.g(canvas, o0);
                    o0 = "parent";
                    api.kotlin.jvm.internal.Intrinsics.g(parent, o0);
                    parent = "st";
                    api.kotlin.jvm.internal.Intrinsics.g(st, parent);
                    iA2 = ((api.N4.RVFastScroller) self).rvWidth;
                    st = ((api.N4.RVFastScroller) self).a;
                    iA3 = ((api.android.view.View) st).getWidth();
                    i0 = 1;
                    if (iA2 != iA3) { block = 2; continue; }
                case 1:
                    iA2 = ((api.N4.RVFastScroller) self).rvHeight;
                    st = ((api.N4.RVFastScroller) self).a;
                    iA3 = ((api.android.view.View) st).getHeight();
                    if (iA2 == iA3) { block = 3; continue; }
                case 2:
                    parent = ((api.N4.RVFastScroller) self).a;
                    iA2 = ((api.android.view.View) parent).getWidth();
                    ((api.N4.RVFastScroller) self).rvWidth = iA2;
                    parent = ((api.N4.RVFastScroller) self).a;
                    iA2 = ((api.android.view.View) parent).getHeight();
                    ((api.N4.RVFastScroller) self).rvHeight = iA2;
                    ((api.N4.RVFastScroller) self).needRecompute = i0;
                case 3:
                    iA2 = ((api.N4.RVFastScroller) self).rvPaddingTop;
                    st = ((api.N4.RVFastScroller) self).a;
                    iA3 = ((api.android.view.View) st).getPaddingTop();
                    if (iA2 != iA3) { block = 5; continue; }
                case 4:
                    iA2 = ((api.N4.RVFastScroller) self).rvPaddingBottom;
                    st = ((api.N4.RVFastScroller) self).a;
                    iA3 = ((api.android.view.View) st).getPaddingBottom();
                    if (iA2 == iA3) { block = 6; continue; }
                case 5:
                    ((api.N4.RVFastScroller) self).needRecompute = i0;
                case 6:
                    iA2 = ((api.N4.RVFastScroller) self).needRecompute;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    ((api.N4.RVFastScroller) self).j();
                case 8:
                    iA2 = ((api.N4.RVFastScroller) self).animationState;
                    if (iA2 == 0) { block = 17; continue; }
                case 9:
                    iA2 = ((api.N4.RVFastScroller) self).state;
                    if (iA2 == 0) { block = 17; continue; }
                case 10:
                    ((api.android.graphics.Canvas) canvas).save();
                    iA2 = ((api.N4.RVFastScroller) self).rvWidth;
                    iA3 = ((api.N4.RVFastScroller) self).thumbWidth;
                    iA2 = iA2 - iA3;
                    i0 = ((api.N4.RVFastScroller) self).padding;
                    iA2 = iA2 - i0;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    i0 = ((api.N4.RVFastScroller) self).rvPaddingTop;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).thumbY);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = ((api.N4.RVFastScroller) self).thumbHeight;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i0));
                    iA3 = Float.floatToRawIntBits((float) iA3);
                    iA3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA3) + Float.intBitsToFloat(iA2));
                    ((api.android.graphics.Canvas) canvas).clipRect(Float.intBitsToFloat(iA2), Float.intBitsToFloat(i0), Float.intBitsToFloat(iA3), Float.intBitsToFloat(i1));
                    i2 = ((api.N4.RVFastScroller) self).state;
                    i3 = 2;
                    if (i2 != i3) { block = 12; continue; }
                case 11:
                    i2 = ((api.N4.RVFastScroller) self).colorPressed;
                    block = 13; continue;
                case 12:
                    i2 = ((api.N4.RVFastScroller) self).colorNormal;
                case 13:
                    i3 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).alpha);
                    i4 = 0x3f800000;
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i4 != 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i4 = 0xffffff;
                    i4 = i4 & i2;
                    i2 = i2 >>> 24;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i3));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i2 = i2 << 24;
                    i2 = i2 | i4;
                case 16:
                    o3 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o3).$init();
                    ((api.android.graphics.Paint) o3).setColor(i2);
                    i2 = ((api.N4.RVFastScroller) self).thumbWidth;
                    i2 = Float.floatToRawIntBits((float) i2);
                    o4 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o4).$init();
                    o5 = api.android.graphics.RectF.$allocate();
                    i6 = ((api.N4.RVFastScroller) self).padding;
                    i7 = Float.floatToRawIntBits((float) i6);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i7));
                    i6 = Float.floatToRawIntBits((float) i6);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i6));
                    ((api.android.graphics.RectF) o5).$init(Float.intBitsToFloat(iA2), Float.intBitsToFloat(i0), Float.intBitsToFloat(iA3), Float.intBitsToFloat(i1));
                    parent = api.android.graphics.Path$Direction.CW;
                    ((api.android.graphics.Path) o4).addRoundRect(o5, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), parent);
                    ((api.android.graphics.Canvas) canvas).drawPath(o4, o3);
                    ((api.android.graphics.Canvas) canvas).restore();
                case 17:
                    return;
            }
        }
    }

    /** onInterceptTouchEvent(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object rv, Object me) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rv";
                    api.kotlin.jvm.internal.Intrinsics.g(rv, o0);
                    rv = "me";
                    api.kotlin.jvm.internal.Intrinsics.g(me, rv);
                    iA1 = ((api.android.view.MotionEvent) me).getAction();
                    if (iA1 == 0) { block = 9; continue; }
                case 1:
                    iA2 = 0;
                    me = null;
                    i0 = 2;
                    i1 = 1;
                    if (iA1 == i1) { block = 7; continue; }
                case 2:
                    if (iA1 == i0) { block = 5; continue; }
                case 3:
                    i2 = 3;
                    if (iA1 == i2) { block = 7; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    iA1 = ((api.N4.RVFastScroller) self).state;
                    if (iA1 != i0) { block = 10; continue; }
                case 6:
                    iA2 = i1;
                    block = 10; continue;
                case 7:
                    iA1 = ((api.N4.RVFastScroller) self).state;
                    if (iA1 != i0) { block = 10; continue; }
                case 8:
                    ((api.N4.RVFastScroller) self).setState(i1);
                    ((api.N4.RVFastScroller) self).requestRedraw();
                    block = 6; continue;
                case 9:
                    iA2 = ((api.N4.RVFastScroller) self).l(me);
                case 10:
                    return iA2;
            }
        }
    }

    /** onRequestDisallowInterceptTouchEvent(Z)V */
    public static void onRequestDisallowInterceptTouchEvent(Object self, int disallowIntercept) throws Throwable {
        return;
    }

    /** onTouchEvent(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V */
    public static void onTouchEvent(Object self, Object rv, Object me) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rv";
                    api.kotlin.jvm.internal.Intrinsics.g(rv, o0);
                    o0 = "me";
                    api.kotlin.jvm.internal.Intrinsics.g(me, o0);
                    i0 = ((api.N4.RVFastScroller) self).state;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.android.view.MotionEvent) me).getAction();
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    i1 = 1;
                    if (i0 == i1) { block = 8; continue; }
                case 4:
                    i1 = 2;
                    if (i0 == i1) { block = 7; continue; }
                case 5:
                    i1 = 3;
                    if (i0 == i1) { block = 8; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    ((api.N4.RVFastScroller) self).m(me);
                    block = 9; continue;
                case 8:
                    ((api.N4.RVFastScroller) self).onInterceptTouchEvent(rv, me);
                case 9:
                    return;
            }
        }
    }

    /** p(F)V */
    public static void p(Object self, float ratio) throws Throwable {
        int bits1 = Float.floatToRawIntBits(ratio);
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.N4.RVFastScroller) self).state;
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    bits1 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).thumbY);
                    i0 = 0;
                    o0 = null;
                    i1 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).thumbScrollRange);
                    bits1 = Float.floatToRawIntBits(api.z7.l.i(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0), Float.intBitsToFloat(i1)));
                    ((api.N4.RVFastScroller) self).thumbY = Float.intBitsToFloat(bits1);
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).thumbScrollRange);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i0));
                    ((api.N4.RVFastScroller) self).thumbY = Float.intBitsToFloat(bits1);
                    return;
            }
        }
    }

    /** resetHideDelay(I)V */
    public static void resetHideDelay(Object self, int delay) throws Throwable {
        Object o0 = null, o1 = null;
        long l2 = 0L;
        ((api.N4.RVFastScroller) self).cancelHide();
        o0 = ((api.N4.RVFastScroller) self).a;
        o1 = ((api.N4.RVFastScroller) self).hideRunnable;
        l2 = (long) delay;
        ((api.android.view.View) o0).postDelayed(o1, l2);
        return;
    }

    /** show()V */
    public static void show(Object self) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    o2 = ((api.N4.RVFastScroller) self).showHideAnimator;
                    i3 = ((api.N4.RVFastScroller) self).animationState;
                    i4 = 3;
                    if (i3 != i4) { block = 2; continue; }
                case 1:
                    ((api.android.animation.ValueAnimator) o2).cancel();
                    ((api.N4.RVFastScroller) self).animationState = i1;
                case 2:
                    i3 = ((api.N4.RVFastScroller) self).animationState;
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    ((api.N4.RVFastScroller) self).animationState = i0;
                    i3 = Float.floatToRawIntBits(((api.N4.RVFastScroller) self).alpha);
                    i4 = 2;
                    o4 = new float[i4];
                    ((float[]) o4)[i1] = Float.intBitsToFloat(i3);
                    i1 = 0x3f800000;
                    ((float[]) o4)[i0] = Float.intBitsToFloat(i1);
                    ((api.android.animation.ValueAnimator) o2).setFloatValues(o4);
                    l0 = 200L;
                    ((api.android.animation.ValueAnimator) o2).setDuration(l0);
                    l0 = 0L;
                    ((api.android.animation.ValueAnimator) o2).setStartDelay(l0);
                    ((api.android.animation.ValueAnimator) o2).start();
                case 4:
                    return;
            }
        }
    }
}
