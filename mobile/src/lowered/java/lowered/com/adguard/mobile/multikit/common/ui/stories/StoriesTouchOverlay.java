package lowered.com.adguard.mobile.multikit.common.ui.stories;

/** StoriesTouchOverlay.kt (com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) */
public final class StoriesTouchOverlay {
    /** Landroid/view/GestureDetector; */
    public Object gestureDetector;
    public int touchSlop;
    public float downX;
    public float downY;
    public boolean allow;
    public boolean longPressTriggered;
    /** Lc5/q; */
    public Object listener;
    /** Landroid/view/ViewGroup; */
    public Object contentContainer;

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
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object context, Object attrs, int defStyleAttr) throws Throwable {
        Object o0 = null, oA3 = null;
        int iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.android.widget.FrameLayout) self).$init(context, attrs, defStyleAttr);
        attrs = api.android.view.GestureDetector.$allocate();
        oA3 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay$a.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay$a) oA3).$init(self);
        ((api.android.view.GestureDetector) attrs).$init(context, oA3);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).gestureDetector = attrs;
        context = api.android.view.ViewConfiguration.get(context);
        iA1 = ((api.android.view.ViewConfiguration) context).getScaledTouchSlop();
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).touchSlop = iA1;
        iA1 = 1;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).allow = iA1;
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
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;)Lc5/q; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) arg1).listener;
        return arg1;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;Landroid/view/MotionEvent;)Z */
    public static int b(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) arg1).e(arg2);
        return iA0;
    }

    /** c(Lcom/adguard/mobile/multikit/common/ui/stories/StoriesTouchOverlay;Z)V */
    public static void c(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) arg1).longPressTriggered = arg2;
        return;
    }

    /** d(Landroid/view/ViewGroup;II)Z */
    public static int d(Object self, Object group, int arg2, int arg3) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) group).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 12; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) group).getChildAt(i2);
                    i4 = ((api.android.view.View) o3).isShown();
                    if (i4 == 0) { block = 11; continue; }
                case 3:
                    o4 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o4).$init();
                    ((api.android.view.View) o3).getGlobalVisibleRect(o4);
                    i4 = ((api.android.graphics.Rect) o4).contains(arg2, arg3);
                    if (i4 == 0) { block = 11; continue; }
                case 4:
                    i4 = ((api.android.view.View) o3).isClickable();
                    i5 = 1;
                    if (i4 != 0) { block = 10; continue; }
                case 5:
                    i4 = ((api.android.view.View) o3).isLongClickable();
                    if (i4 != 0) { block = 10; continue; }
                case 6:
                    i4 = ((api.android.view.View) o3).hasOnClickListeners();
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    i4 = (o3 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i4 == 0) { block = 11; continue; }
                case 9:
                    o3 = bridge.Runtime.cast(o3, api.android.view.ViewGroup.class);
                    i3 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).d(o3, arg2, arg3);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    return i5;
                case 11:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 12:
                    return i1;
            }
        }
    }

    /** e(Landroid/view/MotionEvent;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).contentContainer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    i1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawX());
                    i1 = (int) Float.intBitsToFloat(i1);
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getRawY());
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).d(o0, i1, iA1);
                    return iA1;
            }
        }
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object ev) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ev";
                    api.kotlin.jvm.internal.Intrinsics.g(ev, o0);
                    i0 = ((api.android.view.MotionEvent) ev).getActionMasked();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) ev).getX());
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).downX);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) ev).getY());
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).downY);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i2));
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).touchSlop;
                    i3 = Float.floatToRawIntBits((float) i2);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i3));
                    if (i0 > 0) { block = 7; continue; }
                case 4:
                    i0 = Float.floatToRawIntBits((float) i2);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (iA1 <= 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).allow;
                    return iA1;
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).allow = i1;
                    return i1;
                case 8:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).e(ev);
                    i0 = i0 ^ 1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).allow = i0;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) ev).getX());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).downX = Float.intBitsToFloat(i0);
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) ev).getY());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).downY = Float.intBitsToFloat(iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).longPressTriggered = i1;
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).allow;
                    return iA1;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).allow;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    event = null;
                    return iA1;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).gestureDetector;
                    ((api.android.view.GestureDetector) o0).onTouchEvent(event);
                    i0 = ((api.android.view.MotionEvent) event).getActionMasked();
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 3:
                    iA1 = 3;
                    if (i0 == iA1) { block = 5; continue; }
                case 4:
                    block = 18; continue;
                case 5:
                    event = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).listener;
                    if (event == null) { block = 18; continue; }
                case 6:
                    ((api.c5.StoryTapListener) event).c();
                    block = 18; continue;
                case 7:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getX());
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).downX);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getY());
                    i3 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).downY);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i2)));
                    i3 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).touchSlop;
                    i4 = Float.floatToRawIntBits((float) i3);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4));
                    if (i0 >= 0) { block = 16; continue; }
                case 8:
                    i0 = Float.floatToRawIntBits((float) i3);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                    if (i0 >= 0) { block = 16; continue; }
                case 9:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).longPressTriggered;
                    if (i0 != 0) { block = 16; continue; }
                case 10:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).e(event);
                    if (i0 != 0) { block = 16; continue; }
                case 11:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getX());
                    i0 = ((api.android.view.View) self).getWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i2 = 0x40000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (iA1 >= 0) { block = 14; continue; }
                case 12:
                    event = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).listener;
                    if (event == null) { block = 16; continue; }
                case 13:
                    ((api.c5.StoryTapListener) event).b();
                    block = 16; continue;
                case 14:
                    event = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).listener;
                    if (event == null) { block = 16; continue; }
                case 15:
                    ((api.c5.StoryTapListener) event).d();
                case 16:
                    event = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).listener;
                    if (event == null) { block = 18; continue; }
                case 17:
                    ((api.c5.StoryTapListener) event).c();
                case 18:
                    return i1;
            }
        }
    }

    /** setContentContainer(Landroid/view/ViewGroup;)V */
    public static void setContentContainer(Object self, Object container) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.Intrinsics.g(container, o0);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).contentContainer = container;
        return;
    }

    /** setTapListener(Lc5/q;)V */
    public static void setTapListener(Object self, Object listener) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).listener = listener;
        return;
    }
}
