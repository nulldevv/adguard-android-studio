package androidx.transition;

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
    static Method sInvalidateChildInParentFastMethod;
    private boolean mDisposed;
    ArrayList mDrawables = null;
    ViewGroup mHostView;
    View mRequestingView;
    ViewOverlayApi14 mViewOverlay;

    static {
        try {
            Class type = int.class;
            sInvalidateChildInParentFastMethod = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", type, type, Rect.class);
        } catch (NoSuchMethodException noSuchMethodException) {
        }
    }

    public ViewOverlayApi14$OverlayViewGroup(Context context, ViewGroup mHostView, View mRequestingView, ViewOverlayApi14 mViewOverlay) {
        super(context);
        this.mHostView = mHostView;
        this.mRequestingView = mRequestingView;
        this.setRight(mHostView.getWidth());
        this.setBottom(mHostView.getHeight());
        mHostView.addView(this);
        this.mViewOverlay = mViewOverlay;
    }

    private void assertNotDisposed() {
        if (this.mDisposed) {
            throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
        }
    }

    private void disposeIfEmpty() {
        if (this.getChildCount() == 0) {
            ArrayList mDrawables = this.mDrawables;
            if (mDrawables == null || mDrawables.size() == 0) {
                this.mDisposed = true;
                this.mHostView.removeView(this);
            }
        }
    }

    private void getOffset(int[] indices) {
        int[] indices2 = new int[2];
        int[] indices3 = new int[2];
        this.mHostView.getLocationOnScreen(indices2);
        this.mRequestingView.getLocationOnScreen(indices3);
        indices[0] = indices3[0] - indices2[0];
        indices[1] = indices3[1] - indices2[1];
    }

    public void add(Drawable drawable) {
        this.assertNotDisposed();
        if (this.mDrawables == null) {
            this.mDrawables = new ArrayList();
        }

        if (!this.mDrawables.contains(drawable)) {
            this.mDrawables.add(drawable);
            this.invalidate(drawable.getBounds());
            drawable.setCallback(this);
        }
    }

    public void add(View view) {
        this.assertNotDisposed();
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup)view.getParent();
            if (viewGroup != this.mHostView && viewGroup.getParent() != null && ViewCompat.isAttachedToWindow(viewGroup)) {
                int[] indices = new int[2];
                int[] indices2 = new int[2];
                viewGroup.getLocationOnScreen(indices);
                this.mHostView.getLocationOnScreen(indices2);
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
        this.mHostView.getLocationOnScreen(indices);
        this.mRequestingView.getLocationOnScreen(indices2);
        int number = 0;
        canvas.translate(indices2[0] - indices[0], indices2[1] - indices[1]);
        canvas.clipRect(new Rect(0, 0, this.mRequestingView.getWidth(), this.mRequestingView.getHeight()));
        super.dispatchDraw(canvas);
        ArrayList mDrawables = this.mDrawables;
        int number2;
        if (mDrawables == null) {
            number2 = 0;
        } else {
            number2 = mDrawables.size();
        }

        while (number < number2) {
            ((Drawable)this.mDrawables.get(number)).draw(canvas);
            number++;
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public ViewParent invalidateChildInParent(int[] indices, Rect rect) {
        if (this.mHostView != null) {
            rect.offset(indices[0], indices[1]);
            if (this.mHostView != null) {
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
        if (this.mHostView != null && sInvalidateChildInParentFastMethod != null) {
            try {
                this.getOffset(new int[2]);
                sInvalidateChildInParentFastMethod.invoke(this.mHostView, number, number2, rect);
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
        ArrayList mDrawables = this.mDrawables;
        if (mDrawables != null) {
            mDrawables.remove(drawable);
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
            ArrayList mDrawables = this.mDrawables;
            if (mDrawables == null || !mDrawables.contains(drawable)) {
                return false;
            }
        }

        return true;
    }
}
