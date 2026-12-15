package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/** ViewOverlayApi14.java */
class ViewOverlayApi14$OverlayViewGroup extends ViewGroup {
    static Method invalidateChildInParentFastMethod;
    private boolean disposed;
    ArrayList drawables = null;
    ViewGroup hostView;
    View requestingView;
    ViewOverlayApi14 viewOverlay;

    static {
        try {
            Class type = int.class;
            invalidateChildInParentFastMethod = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", type, type, Rect.class);
        } catch (NoSuchMethodException noSuchMethodException) {
        }
    }

    public ViewOverlayApi14$OverlayViewGroup(Context context, ViewGroup hostView, View requestingView, ViewOverlayApi14 viewOverlay) {
        super(context);
        this.hostView = hostView;
        this.requestingView = requestingView;
        this.setRight(hostView.getWidth());
        this.setBottom(hostView.getHeight());
        hostView.addView(this);
        this.viewOverlay = viewOverlay;
    }

    private void assertNotDisposed() {
        if (this.disposed) {
            throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
        }
    }

    private void disposeIfEmpty() {
        if (this.getChildCount() == 0) {
            ArrayList drawables = this.drawables;
            if (drawables == null || drawables.size() == 0) {
                this.disposed = true;
                this.hostView.removeView(this);
            }
        }
    }

    private void getOffset(int[] indices) {
        int[] indices2 = new int[2];
        int[] indices3 = new int[2];
        this.hostView.getLocationOnScreen(indices2);
        this.requestingView.getLocationOnScreen(indices3);
        indices[0] = indices3[0] - indices2[0];
        indices[1] = indices3[1] - indices2[1];
    }

    public void add(Drawable drawable) {
        this.assertNotDisposed();
        if (this.drawables == null) {
            this.drawables = new ArrayList();
        }

        if (!this.drawables.contains(drawable)) {
            this.drawables.add(drawable);
            this.invalidate(drawable.getBounds());
            drawable.setCallback(this);
        }
    }

    public void add(View view) {
        this.assertNotDisposed();
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup)view.getParent();
            if (viewGroup != this.hostView && viewGroup.getParent() != null && ViewCompat.isAttachedToWindow(viewGroup)) {
                int[] indices = new int[2];
                int[] indices2 = new int[2];
                viewGroup.getLocationOnScreen(indices);
                this.hostView.getLocationOnScreen(indices2);
                ViewCompat.offsetLeftAndRight(view, indices[0] - indices2[0]);
                ViewCompat.offsetTopAndBottom(view, indices[1] - indices2[1]);
            }

            viewGroup.removeView(view);
            if (view.getParent() != null) {
                viewGroup.removeView(view);
            }
        }

        super.addView(view);
    }

    public void dispatchDraw(Canvas canvas) {
        int[] indices = new int[2];
        int[] indices2 = new int[2];
        this.hostView.getLocationOnScreen(indices);
        this.requestingView.getLocationOnScreen(indices2);
        int number = 0;
        canvas.translate(indices2[0] - indices[0], indices2[1] - indices[1]);
        canvas.clipRect(new Rect(0, 0, this.requestingView.getWidth(), this.requestingView.getHeight()));
        super.dispatchDraw(canvas);
        ArrayList drawables = this.drawables;
        int number2;
        if (drawables == null) {
            number2 = 0;
        } else {
            number2 = drawables.size();
        }

        while (number < number2) {
            ((Drawable)this.drawables.get(number)).draw(canvas);
            number++;
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public ViewParent invalidateChildInParent(int[] indices, Rect rect) {
        if (this.hostView != null) {
            rect.offset(indices[0], indices[1]);
            if (this.hostView != null) {
                indices[0] = 0;
                indices[1] = 0;
                int[] indices2 = new int[2];
                this.getOffset(indices2);
                rect.offset(indices2[0], indices2[1]);
                return super.invalidateChildInParent(indices, rect);
            }

            this.invalidate(rect);
        }

        return null;
    }

    public ViewParent invalidateChildInParentFast(int number, int number2, Rect rect) {
        if (this.hostView != null && invalidateChildInParentFastMethod != null) {
            try {
                this.getOffset(new int[2]);
                invalidateChildInParentFastMethod.invoke(this.hostView, number, number2, rect);
            } catch (IllegalAccessException illegalAccessException) {
                illegalAccessException.printStackTrace();
            } catch (InvocationTargetException invocationTargetException) {
                invocationTargetException.printStackTrace();
            }
        }

        return null;
    }

    public void invalidateDrawable(Drawable drawable) {
        this.invalidate(drawable.getBounds());
    }

    public void onLayout(boolean flag, int number, int number2, int number3, int number4) {
    }

    public void remove(Drawable drawable) {
        ArrayList drawables = this.drawables;
        if (drawables != null) {
            drawables.remove(drawable);
            this.invalidate(drawable.getBounds());
            drawable.setCallback(null);
            this.disposeIfEmpty();
        }
    }

    public void remove(View view) {
        super.removeView(view);
        this.disposeIfEmpty();
    }

    public boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable)) {
            ArrayList drawables = this.drawables;
            if (drawables == null || !drawables.contains(drawable)) {
                return false;
            }
        }

        return true;
    }
}
