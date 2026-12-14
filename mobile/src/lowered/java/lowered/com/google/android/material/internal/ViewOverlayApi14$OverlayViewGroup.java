package lowered.com.google.android.material.internal;

/** com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup */
public final class ViewOverlayApi14$OverlayViewGroup {
    /** Ljava/lang/reflect/Method; */
    public static Object invalidateChildInParentFastMethod;
    public boolean disposed;
    /** Ljava/util/ArrayList; */
    public Object drawables;
    /** Landroid/view/ViewGroup; */
    public Object hostView;
    /** Landroid/view/View; */
    public Object requestingView;
    /** Lcom/google/android/material/internal/ViewOverlayApi14; */
    public Object viewOverlay;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.android.view.ViewGroup.class;
                        o1 = "invalidateChildInParentFast";
                        o2 = api.java.lang.Integer.TYPE;
                        o3 = api.android.graphics.Rect.class;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2, (api.java.lang.Class) o2, (api.java.lang.Class) o3};
                        o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o1, o2);
                        api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup.invalidateChildInParentFastMethod = o0;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/view/View;Lcom/google/android/material/internal/ViewOverlayApi14;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.android.view.ViewGroup) self).$init(arg1);
        iA1 = 0;
        arg1 = null;
        ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).drawables = arg1;
        ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).hostView = arg2;
        ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).requestingView = arg3;
        iA1 = ((api.android.view.View) arg2).getWidth();
        ((api.android.view.View) self).setRight(iA1);
        iA1 = ((api.android.view.View) arg2).getHeight();
        ((api.android.view.View) self).setBottom(iA1);
        ((api.android.view.ViewGroup) arg2).addView(self);
        ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).viewOverlay = arg4;
        return;
    }

    /** assertNotDisposed()V */
    public static void assertNotDisposed(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).disposed;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()";
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** disposeIfEmpty()V */
    public static void disposeIfEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) self).getChildCount();
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).drawables;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    i0 = ((api.java.util.ArrayList) o0).size();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).disposed = i0;
                    o0 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).hostView;
                    ((api.android.view.ViewGroup) o0).removeView(self);
                case 4:
                    return;
            }
        }
    }

    /** getOffset([I)V */
    public static void getOffset(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        i0 = 2;
        o1 = new int[i0];
        o0 = new int[i0];
        o2 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).hostView;
        ((api.android.view.View) o2).getLocationOnScreen(o1);
        o2 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).requestingView;
        ((api.android.view.View) o2).getLocationOnScreen(o0);
        i2 = 0;
        o2 = null;
        i3 = ((int[]) o0)[i2];
        i4 = ((int[]) o1)[i2];
        i3 = i3 - i4;
        ((int[]) arg1)[i2] = i3;
        i2 = 1;
        i0 = ((int[]) o0)[i2];
        i1 = ((int[]) o1)[i2];
        i0 = i0 - i1;
        ((int[]) arg1)[i2] = i0;
        return;
    }

    /** add(Landroid/graphics/drawable/Drawable;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).assertNotDisposed();
                    o0 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).drawables;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).drawables = o0;
                case 2:
                    o0 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).drawables;
                    i0 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).drawables;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    o0 = ((api.android.graphics.drawable.Drawable) arg1).getBounds();
                    ((api.android.view.View) self).invalidate(o0);
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(self);
                case 4:
                    return;
            }
        }
    }

    /** add(Landroid/view/View;)V */
    public static void add$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).assertNotDisposed();
                    o0 = ((api.android.view.View) arg1).getParent();
                    i0 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    o0 = ((api.android.view.View) arg1).getParent();
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    o1 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).hostView;
                    if (o0 == o1) { block = 5; continue; }
                case 2:
                    o1 = ((api.android.view.View) o0).getParent();
                    if (o1 == null) { block = 5; continue; }
                case 3:
                    i1 = api.androidx.core.view.ViewCompat.isAttachedToWindow(o0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = 2;
                    o2 = new int[i1];
                    o1 = new int[i1];
                    ((api.android.view.View) o0).getLocationOnScreen(o2);
                    o3 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).hostView;
                    ((api.android.view.View) o3).getLocationOnScreen(o1);
                    i3 = 0;
                    o3 = null;
                    i4 = ((int[]) o2)[i3];
                    i3 = ((int[]) o1)[i3];
                    i4 = i4 - i3;
                    api.androidx.core.view.ViewCompat.offsetLeftAndRight(arg1, i4);
                    i3 = 1;
                    i2 = ((int[]) o2)[i3];
                    i1 = ((int[]) o1)[i3];
                    i2 = i2 - i1;
                    api.androidx.core.view.ViewCompat.offsetTopAndBottom(arg1, i2);
                case 5:
                    ((api.android.view.ViewGroup) o0).removeView(arg1);
                    o1 = ((api.android.view.View) arg1).getParent();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.android.view.ViewGroup) o0).removeView(arg1);
                case 7:
                    ((api.android.view.ViewGroup) self).$parent$addView(arg1);
                    return;
            }
        }
    }

    /** dispatchDraw(Landroid/graphics/Canvas;)V */
    public static void dispatchDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    o1 = new int[i0];
                    o0 = new int[i0];
                    o2 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).hostView;
                    ((api.android.view.View) o2).getLocationOnScreen(o1);
                    o2 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).requestingView;
                    ((api.android.view.View) o2).getLocationOnScreen(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = ((int[]) o0)[i2];
                    i4 = ((int[]) o1)[i2];
                    i3 = i3 - i4;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = 1;
                    i0 = ((int[]) o0)[i4];
                    i1 = ((int[]) o1)[i4];
                    i0 = i0 - i1;
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i3), Float.intBitsToFloat(i0));
                    o0 = api.android.graphics.Rect.$allocate();
                    o1 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).requestingView;
                    i1 = ((api.android.view.View) o1).getWidth();
                    o3 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).requestingView;
                    i3 = ((api.android.view.View) o3).getHeight();
                    ((api.android.graphics.Rect) o0).$init(i2, i2, i1, i3);
                    ((api.android.graphics.Canvas) arg1).clipRect$2(o0);
                    ((api.android.view.ViewGroup) self).$parent$dispatchDraw(arg1);
                    o0 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).drawables;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.util.ArrayList) o0).size();
                case 3:
                    if (i2 >= i0) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).drawables;
                    o1 = ((api.java.util.ArrayList) o1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.android.graphics.drawable.Drawable.class);
                    ((api.android.graphics.drawable.Drawable) o1).draw(arg1);
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** dispatchTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int dispatchTouchEvent(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** invalidateChildInParent([ILandroid/graphics/Rect;)Landroid/view/ViewParent; */
    public static Object invalidateChildInParent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).hostView;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i1 = ((int[]) arg1)[i0];
                    i2 = 1;
                    i3 = ((int[]) arg1)[i2];
                    ((api.android.graphics.Rect) arg2).offset(i1, i3);
                    o1 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).hostView;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    ((int[]) arg1)[i0] = i0;
                    ((int[]) arg1)[i2] = i0;
                    i1 = 2;
                    o1 = new int[i1];
                    ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).getOffset(o1);
                    i0 = ((int[]) o1)[i0];
                    i1 = ((int[]) o1)[i2];
                    ((api.android.graphics.Rect) arg2).offset(i0, i1);
                    arg1 = ((api.android.view.ViewGroup) self).$parent$invalidateChildInParent(arg1, arg2);
                    return arg1;
                case 3:
                    ((api.android.view.View) self).invalidate(arg2);
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** invalidateChildInParentFast(IILandroid/graphics/Rect;)Landroid/view/ViewParent; */
    public static Object invalidateChildInParentFast(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).hostView;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    o0 = api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup.invalidateChildInParentFastMethod;
                    if (o0 == null) { block = 9; continue; }
                case 2:
                    i0 = 2;
                case 3:
                    try {
                        o0 = new int[i0];
                        ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).getOffset(o0);
                        o0 = api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup.invalidateChildInParentFastMethod;
                        o1 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).hostView;
                        oA1 = api.java.lang.Integer.valueOf(arg1);
                        oA2 = api.java.lang.Integer.valueOf(arg2);
                        oA1 = new api.java.lang.Object[] {(api.java.lang.Object) oA1, (api.java.lang.Object) oA2, (api.java.lang.Object) arg3};
                        ((api.java.lang.reflect.Method) o0).invoke(o1, oA1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 9; continue;
                case 5:
                    oA1 = caughtError;
                    block = 7; continue;
                case 6:
                    oA1 = caughtError;
                    block = 8; continue;
                case 7:
                    ((api.java.lang.Throwable) oA1).printStackTrace();
                    block = 9; continue;
                case 8:
                    ((api.java.lang.Throwable) oA1).printStackTrace();
                case 9:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** invalidateDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void invalidateDrawable(Object self, Object arg1) throws Throwable {
        arg1 = ((api.android.graphics.drawable.Drawable) arg1).getBounds();
        ((api.android.view.View) self).invalidate(arg1);
        return;
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        return;
    }

    /** remove(Landroid/graphics/drawable/Drawable;)V */
    public static void remove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).drawables;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.java.util.ArrayList) o0).remove(arg1);
                    o0 = ((api.android.graphics.drawable.Drawable) arg1).getBounds();
                    ((api.android.view.View) self).invalidate(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(o0);
                    ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).disposeIfEmpty();
                case 2:
                    return;
            }
        }
    }

    /** remove(Landroid/view/View;)V */
    public static void remove$2(Object self, Object arg1) throws Throwable {
        ((api.android.view.ViewGroup) self).$parent$removeView(arg1);
        ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).disposeIfEmpty();
        return;
    }

    /** verifyDrawable(Landroid/graphics/drawable/Drawable;)Z */
    public static int verifyDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) self).$parent$verifyDrawable(arg1);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.google.android.material.internal.ViewOverlayApi14$OverlayViewGroup) self).drawables;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    iA1 = ((api.java.util.ArrayList) o0).contains(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }
}
