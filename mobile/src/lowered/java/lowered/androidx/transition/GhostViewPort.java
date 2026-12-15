package lowered.androidx.transition;

/** GhostViewPort.java (androidx.transition.GhostViewPort) */
public final class GhostViewPort {
    /** Landroid/graphics/Matrix; */
    public Object mMatrix;
    /** Landroid/view/ViewTreeObserver$OnPreDrawListener; */
    public Object mOnPreDrawListener;
    public int mReferences;
    /** Landroid/view/ViewGroup; */
    public Object mStartParent;
    /** Landroid/view/View; */
    public Object mStartView;
    /** Landroid/view/View; */
    public Object mView;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = ((api.android.view.View) arg1).getContext();
        ((api.android.view.ViewGroup) self).$init(o0);
        o0 = api.androidx.transition.GhostViewPort$1.$allocate();
        ((api.androidx.transition.GhostViewPort$1) o0).$init(self);
        ((api.androidx.transition.GhostViewPort) self).mOnPreDrawListener = o0;
        ((api.androidx.transition.GhostViewPort) self).mView = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.android.view.View) self).setWillNotDraw(iA1);
        ((api.android.view.ViewGroup) self).setClipChildren(iA1);
        iA1 = 2;
        i0 = 0;
        o0 = null;
        ((api.android.view.View) self).setLayerType(iA1, o0);
        return;
    }

    /** addGhost(Landroid/view/View;Landroid/view/ViewGroup;Landroid/graphics/Matrix;)Landroidx/transition/GhostViewPort; */
    public static Object addGhost(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.view.View) arg1).getParent();
                    i0 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 1:
                    o0 = api.androidx.transition.GhostViewHolder.getHolder(arg2);
                    o1 = api.androidx.transition.GhostViewPort.getGhostView(arg1);
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    o2 = ((api.android.view.View) o1).getParent();
                    o2 = bridge.Runtime.cast(o2, api.androidx.transition.GhostViewHolder.class);
                    if (o2 == o0) { block = 4; continue; }
                case 3:
                    i3 = ((api.androidx.transition.GhostViewPort) o1).mReferences;
                    ((api.android.view.ViewGroup) o2).removeView(o1);
                    i1 = 0;
                    o1 = null;
                    block = 5; continue;
                case 4:
                    i3 = 0;
                    o3 = null;
                case 5:
                    if (o1 != null) { block = 12; continue; }
                case 6:
                    if (arg3 != null) { block = 8; continue; }
                case 7:
                    arg3 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) arg3).$init();
                    api.androidx.transition.GhostViewPort.calculateMatrix(arg1, arg2, arg3);
                case 8:
                    o1 = api.androidx.transition.GhostViewPort.$allocate();
                    ((api.androidx.transition.GhostViewPort) o1).$init(arg1);
                    ((api.androidx.transition.GhostViewPort) o1).setMatrix(arg3);
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = api.androidx.transition.GhostViewHolder.$allocate();
                    ((api.androidx.transition.GhostViewHolder) o0).$init(arg2);
                    block = 11; continue;
                case 10:
                    ((api.androidx.transition.GhostViewHolder) o0).popToOverlayTop();
                case 11:
                    api.androidx.transition.GhostViewPort.copySize(arg2, o0);
                    api.androidx.transition.GhostViewPort.copySize(arg2, o1);
                    ((api.androidx.transition.GhostViewHolder) o0).addGhostView(o1);
                    ((api.androidx.transition.GhostViewPort) o1).mReferences = i3;
                    block = 14; continue;
                case 12:
                    if (arg3 == null) { block = 14; continue; }
                case 13:
                    ((api.androidx.transition.GhostViewPort) o1).setMatrix(arg3);
                case 14:
                    iA0 = ((api.androidx.transition.GhostViewPort) o1).mReferences;
                    iA0 = iA0 + 1;
                    ((api.androidx.transition.GhostViewPort) o1).mReferences = iA0;
                    return o1;
                case 15:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Ghosted views must be parented by a ViewGroup";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** calculateMatrix(Landroid/view/View;Landroid/view/ViewGroup;Landroid/graphics/Matrix;)V */
    public static void calculateMatrix(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA0 = 0;
        arg1 = ((api.android.view.View) arg1).getParent();
        arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
        ((api.android.graphics.Matrix) arg3).reset();
        api.androidx.transition.ViewUtils.transformMatrixToGlobal(arg1, arg3);
        i0 = ((api.android.view.View) arg1).getScrollX();
        i0 = -i0;
        i0 = Float.floatToRawIntBits((float) i0);
        iA0 = ((api.android.view.View) arg1).getScrollY();
        iA0 = -iA0;
        iA0 = Float.floatToRawIntBits((float) iA0);
        ((api.android.graphics.Matrix) arg3).preTranslate(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA0));
        api.androidx.transition.ViewUtils.transformMatrixToLocal(arg2, arg3);
        return;
    }

    /** copySize(Landroid/view/View;Landroid/view/View;)V */
    public static void copySize(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        i0 = ((api.android.view.View) arg2).getLeft();
        i1 = ((api.android.view.View) arg2).getTop();
        i2 = ((api.android.view.View) arg2).getLeft();
        i3 = ((api.android.view.View) arg1).getWidth();
        i2 = i2 + i3;
        i3 = ((api.android.view.View) arg2).getTop();
        iA0 = ((api.android.view.View) arg1).getHeight();
        i3 = i3 + iA0;
        api.androidx.transition.ViewUtils.setLeftTopRightBottom(arg2, i0, i1, i2, i3);
        return;
    }

    /** getGhostView(Landroid/view/View;)Landroidx/transition/GhostViewPort; */
    public static Object getGhostView(Object arg1) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.transition.R$id.ghost_view;
        arg1 = ((api.android.view.View) arg1).getTag(i0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.GhostViewPort.class);
        return arg1;
    }

    /** removeGhost(Landroid/view/View;)V */
    public static void removeGhost(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.transition.GhostViewPort.getGhostView(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.transition.GhostViewPort) arg1).mReferences;
                    i0 = i0 + -1;
                    ((api.androidx.transition.GhostViewPort) arg1).mReferences = i0;
                    if (i0 > 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.view.View) arg1).getParent();
                    o0 = bridge.Runtime.cast(o0, api.androidx.transition.GhostViewHolder.class);
                    ((api.android.view.ViewGroup) o0).removeView(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setGhostView(Landroid/view/View;Landroidx/transition/GhostViewPort;)V */
    public static void setGhostView(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.transition.R$id.ghost_view;
        ((api.android.view.View) arg1).setTag(i0, arg2);
        return;
    }

    /** onAttachedToWindow()V */
    public static void onAttachedToWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.ViewGroup) self).$parent$onAttachedToWindow();
                    o0 = ((api.androidx.transition.GhostViewPort) self).mView;
                    api.androidx.transition.GhostViewPort.setGhostView(o0, self);
                    o0 = ((api.androidx.transition.GhostViewPort) self).mView;
                    o0 = ((api.android.view.View) o0).getViewTreeObserver();
                    o1 = ((api.androidx.transition.GhostViewPort) self).mOnPreDrawListener;
                    ((api.android.view.ViewTreeObserver) o0).addOnPreDrawListener(o1);
                    o0 = ((api.androidx.transition.GhostViewPort) self).mView;
                    i1 = 4;
                    api.androidx.transition.ViewUtils.setTransitionVisibility(o0, i1);
                    o0 = ((api.androidx.transition.GhostViewPort) self).mView;
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.transition.GhostViewPort) self).mView;
                    o0 = ((api.android.view.View) o0).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    ((api.android.view.View) o0).invalidate();
                case 2:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.transition.GhostViewPort) self).mView;
                    o0 = ((api.android.view.View) o0).getViewTreeObserver();
                    o1 = ((api.androidx.transition.GhostViewPort) self).mOnPreDrawListener;
                    ((api.android.view.ViewTreeObserver) o0).removeOnPreDrawListener(o1);
                    o0 = ((api.androidx.transition.GhostViewPort) self).mView;
                    i1 = 0;
                    o1 = null;
                    api.androidx.transition.ViewUtils.setTransitionVisibility(o0, i1);
                    o0 = ((api.androidx.transition.GhostViewPort) self).mView;
                    i1 = 0;
                    o1 = null;
                    api.androidx.transition.GhostViewPort.setGhostView(o0, o1);
                    o0 = ((api.androidx.transition.GhostViewPort) self).mView;
                    o0 = ((api.android.view.View) o0).getParent();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.transition.GhostViewPort) self).mView;
                    o0 = ((api.android.view.View) o0).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    ((api.android.view.View) o0).invalidate();
                case 2:
                    ((api.android.view.ViewGroup) self).$parent$onDetachedFromWindow();
                    return;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l2 = 0L;
        i0 = 1;
        api.androidx.transition.CanvasUtils.enableZ(arg1, i0);
        o0 = ((api.androidx.transition.GhostViewPort) self).mMatrix;
        ((api.android.graphics.Canvas) arg1).setMatrix(o0);
        o0 = ((api.androidx.transition.GhostViewPort) self).mView;
        i1 = 0;
        o1 = null;
        api.androidx.transition.ViewUtils.setTransitionVisibility(o0, i1);
        o0 = ((api.androidx.transition.GhostViewPort) self).mView;
        ((api.android.view.View) o0).invalidate();
        o0 = ((api.androidx.transition.GhostViewPort) self).mView;
        i2 = 4;
        api.androidx.transition.ViewUtils.setTransitionVisibility(o0, i2);
        o0 = ((api.androidx.transition.GhostViewPort) self).mView;
        l2 = ((api.android.view.View) self).getDrawingTime();
        ((api.android.view.ViewGroup) self).drawChild(arg1, o0, l2);
        api.androidx.transition.CanvasUtils.enableZ(arg1, i1);
        return;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        return;
    }

    /** reserveEndViewTransition(Landroid/view/ViewGroup;Landroid/view/View;)V */
    public static void reserveEndViewTransition(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.transition.GhostViewPort) self).mStartParent = arg1;
        ((api.androidx.transition.GhostViewPort) self).mStartView = arg2;
        return;
    }

    /** setMatrix(Landroid/graphics/Matrix;)V */
    public static void setMatrix(Object self, Object arg1) throws Throwable {
        ((api.androidx.transition.GhostViewPort) self).mMatrix = arg1;
        return;
    }

    /** setVisibility(I)V */
    public static void setVisibility(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setVisibility(arg1);
                    o0 = ((api.androidx.transition.GhostViewPort) self).mView;
                    o0 = api.androidx.transition.GhostViewPort.getGhostView(o0);
                    if (o0 != self) { block = 5; continue; }
                case 1:
                    if (arg1 != 0) { block = 3; continue; }
                case 2:
                    arg1 = 4;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    o0 = ((api.androidx.transition.GhostViewPort) self).mView;
                    api.androidx.transition.ViewUtils.setTransitionVisibility(o0, arg1);
                case 5:
                    return;
            }
        }
    }
}
