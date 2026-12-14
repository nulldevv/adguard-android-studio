package lowered.com.adguard.mobile.multikit.common.ui.stories;

/** com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay */
public final class StoriesTouchOverlay {
    /** Landroid/view/GestureDetector; */
    public Object e;
    public int i;
    public float j;
    public float k;
    public boolean l;
    public boolean m;
    /** Lc5/q; */
    public Object n;
    /** Landroid/view/ViewGroup; */
    public Object o;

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
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) o1).$init(o2, o3, i4, i5, o6);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int iA1 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.android.widget.FrameLayout) self).$init(arg1, arg2, arg3);
        arg2 = api.android.view.GestureDetector.$allocate();
        oA3 = api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay$a.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay$a) oA3).$init(self);
        ((api.android.view.GestureDetector) arg2).$init(arg1, oA3);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).e = arg2;
        arg1 = api.android.view.ViewConfiguration.get(arg1);
        iA1 = ((api.android.view.ViewConfiguration) arg1).getScaledTouchSlop();
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).i = iA1;
        iA1 = 1;
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).l = iA1;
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
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) arg1).n;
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
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) arg1).m = arg2;
        return;
    }

    /** d(Landroid/view/ViewGroup;II)Z */
    public static int d(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 12; continue; }
                case 2:
                    o3 = ((api.android.view.ViewGroup) arg1).getChildAt(i2);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).o;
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
    public static int onInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "ev";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).j);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).k);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i2));
                    iA1 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(iA1)));
                    i2 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).i;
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
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).l;
                    return iA1;
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).l = i1;
                    return i1;
                case 8:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).e(arg1);
                    i0 = i0 ^ 1;
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).l = i0;
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).j = Float.intBitsToFloat(i0);
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).k = Float.intBitsToFloat(iA1);
                    ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).m = i1;
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).l;
                    return iA1;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).l;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).e;
                    ((api.android.view.GestureDetector) o0).onTouchEvent(arg1);
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 3:
                    iA1 = 3;
                    if (i0 == iA1) { block = 5; continue; }
                case 4:
                    block = 18; continue;
                case 5:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).n;
                    if (arg1 == null) { block = 18; continue; }
                case 6:
                    ((api.c5.q) arg1).c();
                    block = 18; continue;
                case 7:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i2 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).j);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i0)));
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i3 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).k);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i2)));
                    i3 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).i;
                    i4 = Float.floatToRawIntBits((float) i3);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4));
                    if (i0 >= 0) { block = 16; continue; }
                case 8:
                    i0 = Float.floatToRawIntBits((float) i3);
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                    if (i0 >= 0) { block = 16; continue; }
                case 9:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).m;
                    if (i0 != 0) { block = 16; continue; }
                case 10:
                    i0 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).e(arg1);
                    if (i0 != 0) { block = 16; continue; }
                case 11:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i0 = ((api.android.view.View) self).getWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i2 = 0x40000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i0));
                    if (iA1 >= 0) { block = 14; continue; }
                case 12:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).n;
                    if (arg1 == null) { block = 16; continue; }
                case 13:
                    ((api.c5.q) arg1).b();
                    block = 16; continue;
                case 14:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).n;
                    if (arg1 == null) { block = 16; continue; }
                case 15:
                    ((api.c5.q) arg1).d();
                case 16:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).n;
                    if (arg1 == null) { block = 18; continue; }
                case 17:
                    ((api.c5.q) arg1).c();
                case 18:
                    return i1;
            }
        }
    }

    /** setContentContainer(Landroid/view/ViewGroup;)V */
    public static void setContentContainer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "container";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).o = arg1;
        return;
    }

    /** setTapListener(Lc5/q;)V */
    public static void setTapListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.com.adguard.mobile.multikit.common.ui.stories.StoriesTouchOverlay) self).n = arg1;
        return;
    }
}
