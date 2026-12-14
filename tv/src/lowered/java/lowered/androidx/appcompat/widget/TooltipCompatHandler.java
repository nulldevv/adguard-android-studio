package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.TooltipCompatHandler */
public final class TooltipCompatHandler {
    public static final long HOVER_HIDE_TIMEOUT_MS = 15000L;
    public static final long HOVER_HIDE_TIMEOUT_SHORT_MS = 3000L;
    public static final long LONG_CLICK_HIDE_TIMEOUT_MS = 2500L;
    public static final String TAG = "TooltipCompatHandler";
    /** Landroidx/appcompat/widget/TooltipCompatHandler; */
    public static Object sActiveHandler;
    /** Landroidx/appcompat/widget/TooltipCompatHandler; */
    public static Object sPendingHandler;
    /** Landroid/view/View; */
    public Object mAnchor;
    public int mAnchorX;
    public int mAnchorY;
    public boolean mForceNextChangeSignificant;
    public boolean mFromTouch;
    /** Ljava/lang/Runnable; */
    public Object mHideRunnable;
    public int mHoverSlop;
    /** Landroidx/appcompat/widget/TooltipPopup; */
    public Object mPopup;
    /** Ljava/lang/Runnable; */
    public Object mShowRunnable;
    /** Ljava/lang/CharSequence; */
    public Object mTooltipText;

    /** <init>(Landroid/view/View;Ljava/lang/CharSequence;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.appcompat.widget.A.$allocate();
        ((api.androidx.appcompat.widget.A) o0).$init(self);
        ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mShowRunnable = o0;
        o0 = api.androidx.appcompat.widget.B.$allocate();
        ((api.androidx.appcompat.widget.B) o0).$init(self);
        ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mHideRunnable = o0;
        ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchor = arg1;
        ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mTooltipText = arg2;
        arg2 = ((api.android.view.View) arg1).getContext();
        arg2 = api.android.view.ViewConfiguration.get(arg2);
        iA2 = api.androidx.core.view.ViewConfigurationCompat.getScaledHoverSlop(arg2);
        ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mHoverSlop = iA2;
        ((api.androidx.appcompat.widget.TooltipCompatHandler) self).forceNextChangeSignificant();
        ((api.android.view.View) arg1).setOnLongClickListener(self);
        ((api.android.view.View) arg1).setOnHoverListener(self);
        return;
    }

    /** a(Landroidx/appcompat/widget/TooltipCompatHandler;)V */
    public static void a(Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.TooltipCompatHandler) arg1).lambda$new$0();
        return;
    }

    /** cancelPendingShow()V */
    public static void cancelPendingShow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchor;
        o1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mShowRunnable;
        ((api.android.view.View) o0).removeCallbacks(o1);
        return;
    }

    /** forceNextChangeSignificant()V */
    public static void forceNextChangeSignificant(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mForceNextChangeSignificant = i0;
        return;
    }

    /** lambda$new$0()V */
    public static void lambda$new$0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.TooltipCompatHandler) self).show(i0);
        return;
    }

    /** scheduleShow()V */
    public static void scheduleShow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        long l2 = 0L;
        o0 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchor;
        o1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mShowRunnable;
        i2 = api.android.view.ViewConfiguration.getLongPressTimeout();
        l2 = (long) i2;
        ((api.android.view.View) o0).postDelayed(o1, l2);
        return;
    }

    /** setPendingHandler(Landroidx/appcompat/widget/TooltipCompatHandler;)V */
    public static void setPendingHandler(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.TooltipCompatHandler.sPendingHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.TooltipCompatHandler) o0).cancelPendingShow();
                case 2:
                    api.androidx.appcompat.widget.TooltipCompatHandler.sPendingHandler = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.TooltipCompatHandler) arg1).scheduleShow();
                case 4:
                    return;
            }
        }
    }

    /** setTooltipText(Landroid/view/View;Ljava/lang/CharSequence;)V */
    public static void setTooltipText(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.TooltipCompatHandler.sPendingHandler;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.TooltipCompatHandler) o0).mAnchor;
                    if (o0 != arg1) { block = 3; continue; }
                case 2:
                    api.androidx.appcompat.widget.TooltipCompatHandler.setPendingHandler(o1);
                case 3:
                    i0 = api.android.text.TextUtils.isEmpty(arg2);
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    arg2 = api.androidx.appcompat.widget.TooltipCompatHandler.sActiveHandler;
                    if (arg2 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.widget.TooltipCompatHandler) arg2).mAnchor;
                    if (o0 != arg1) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.widget.TooltipCompatHandler) arg2).hide();
                case 7:
                    ((api.android.view.View) arg1).setOnLongClickListener(o1);
                    iA1 = 0;
                    arg2 = null;
                    ((api.android.view.View) arg1).setLongClickable(iA1);
                    ((api.android.view.View) arg1).setOnHoverListener(o1);
                    block = 9; continue;
                case 8:
                    o0 = api.androidx.appcompat.widget.TooltipCompatHandler.$allocate();
                    ((api.androidx.appcompat.widget.TooltipCompatHandler) o0).$init(arg1, arg2);
                case 9:
                    return;
            }
        }
    }

    /** updateAnchorPos(Landroid/view/MotionEvent;)Z */
    public static int updateAnchorPos(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i0 = (int) Float.intBitsToFloat(i0);
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    i1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mForceNextChangeSignificant;
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchorX;
                    i1 = i0 - i1;
                    i1 = api.java.lang.Math.abs(i1);
                    i3 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mHoverSlop;
                    if (i1 > i3) { block = 5; continue; }
                case 2:
                    i1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchorY;
                    i1 = iA1 - i1;
                    i1 = api.java.lang.Math.abs(i1);
                    i3 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mHoverSlop;
                    if (i1 <= i3) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    return i2;
                case 5:
                    ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchorX = i0;
                    ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchorY = iA1;
                    ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mForceNextChangeSignificant = i2;
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** hide()V */
    public static void hide(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.TooltipCompatHandler.sActiveHandler;
                    i1 = 0;
                    o1 = null;
                    if (o0 != self) { block = 4; continue; }
                case 1:
                    api.androidx.appcompat.widget.TooltipCompatHandler.sActiveHandler = o1;
                    o0 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mPopup;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.widget.TooltipPopup) o0).hide();
                    ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mPopup = o1;
                    ((api.androidx.appcompat.widget.TooltipCompatHandler) self).forceNextChangeSignificant();
                    o0 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchor;
                    ((api.android.view.View) o0).removeOnAttachStateChangeListener(self);
                    block = 4; continue;
                case 3:
                    o0 = "TooltipCompatHandler";
                    o2 = "sActiveHandler.mPopup == null";
                    api.io.sentry.android.core.w0.d(o0, o2);
                case 4:
                    o0 = api.androidx.appcompat.widget.TooltipCompatHandler.sPendingHandler;
                    if (o0 != self) { block = 6; continue; }
                case 5:
                    api.androidx.appcompat.widget.TooltipCompatHandler.setPendingHandler(o1);
                case 6:
                    o0 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchor;
                    o1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mHideRunnable;
                    ((api.android.view.View) o0).removeCallbacks(o1);
                    return;
            }
        }
    }

    /** onHover(Landroid/view/View;Landroid/view/MotionEvent;)Z */
    public static int onHover(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mPopup;
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mFromTouch;
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    return i0;
                case 3:
                    arg1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchor;
                    arg1 = ((api.android.view.View) arg1).getContext();
                    o1 = "accessibility";
                    arg1 = ((api.android.content.Context) arg1).getSystemService(o1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.accessibility.AccessibilityManager.class);
                    i1 = ((api.android.view.accessibility.AccessibilityManager) arg1).isEnabled();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    iA1 = ((api.android.view.accessibility.AccessibilityManager) arg1).isTouchExplorationEnabled();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    iA1 = ((api.android.view.MotionEvent) arg2).getAction();
                    i1 = 7;
                    if (iA1 == i1) { block = 10; continue; }
                case 7:
                    iA2 = 10;
                    if (iA1 == iA2) { block = 9; continue; }
                case 8:
                    block = 14; continue;
                case 9:
                    ((api.androidx.appcompat.widget.TooltipCompatHandler) self).forceNextChangeSignificant();
                    ((api.androidx.appcompat.widget.TooltipCompatHandler) self).hide();
                    block = 14; continue;
                case 10:
                    arg1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchor;
                    iA1 = ((api.android.view.View) arg1).isEnabled();
                    if (iA1 == 0) { block = 14; continue; }
                case 11:
                    arg1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mPopup;
                    if (arg1 != null) { block = 14; continue; }
                case 12:
                    iA1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).updateAnchorPos(arg2);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    api.androidx.appcompat.widget.TooltipCompatHandler.setPendingHandler(self);
                case 14:
                    return i0;
            }
        }
    }

    /** onLongClick(Landroid/view/View;)Z */
    public static int onLongClick(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.android.view.View) arg1).getWidth();
        i0 = i0 / 2;
        ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchorX = i0;
        iA1 = ((api.android.view.View) arg1).getHeight();
        iA1 = iA1 / 2;
        ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchorY = iA1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.TooltipCompatHandler) self).show(iA1);
        return iA1;
    }

    /** onViewAttachedToWindow(Landroid/view/View;)V */
    public static void onViewAttachedToWindow(Object self, Object arg1) throws Throwable {
        return;
    }

    /** onViewDetachedFromWindow(Landroid/view/View;)V */
    public static void onViewDetachedFromWindow(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.TooltipCompatHandler) self).hide();
        return;
    }

    /** show(Z)V */
    public static void show(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, oA1 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchor;
                    i0 = ((api.android.view.View) o0).isAttachedToWindow();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                    api.androidx.appcompat.widget.TooltipCompatHandler.setPendingHandler(o0);
                    o0 = api.androidx.appcompat.widget.TooltipCompatHandler.sActiveHandler;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.TooltipCompatHandler) o0).hide();
                case 4:
                    api.androidx.appcompat.widget.TooltipCompatHandler.sActiveHandler = self;
                    ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mFromTouch = arg1;
                    o1 = api.androidx.appcompat.widget.TooltipPopup.$allocate();
                    oA1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchor;
                    oA1 = ((api.android.view.View) oA1).getContext();
                    ((api.androidx.appcompat.widget.TooltipPopup) o1).$init(oA1);
                    ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mPopup = o1;
                    o2 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchor;
                    i3 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchorX;
                    i4 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchorY;
                    i5 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mFromTouch;
                    o6 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mTooltipText;
                    ((api.androidx.appcompat.widget.TooltipPopup) o1).show(o2, i3, i4, i5, o6);
                    oA1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchor;
                    ((api.android.view.View) oA1).addOnAttachStateChangeListener(self);
                    arg1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mFromTouch;
                    if (arg1 == 0) { block = 6; continue; }
                case 5:
                    l0 = 2500L;
                    block = 10; continue;
                case 6:
                    oA1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchor;
                    arg1 = api.androidx.core.view.ViewCompat.getWindowSystemUiVisibility(oA1);
                    i0 = 1;
                    arg1 = arg1 & i0;
                    if (arg1 != i0) { block = 9; continue; }
                case 7:
                    arg1 = api.android.view.ViewConfiguration.getLongPressTimeout();
                    l0 = (long) arg1;
                    l2 = 3000L;
                case 8:
                    l0 = l2 - l0;
                    block = 10; continue;
                case 9:
                    arg1 = api.android.view.ViewConfiguration.getLongPressTimeout();
                    l0 = (long) arg1;
                    l2 = 15000L;
                    block = 8; continue;
                case 10:
                    oA1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchor;
                    o2 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mHideRunnable;
                    ((api.android.view.View) oA1).removeCallbacks(o2);
                    oA1 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mAnchor;
                    o2 = ((api.androidx.appcompat.widget.TooltipCompatHandler) self).mHideRunnable;
                    ((api.android.view.View) oA1).postDelayed(o2, l0);
                    return;
            }
        }
    }
}
