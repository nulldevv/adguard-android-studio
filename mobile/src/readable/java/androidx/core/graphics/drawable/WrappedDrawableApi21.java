package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import io.sentry.android.core.w0;
import java.lang.reflect.Method;

class WrappedDrawableApi21 extends WrappedDrawableApi14 {
    private static final String TAG = "WrappedDrawableApi21";
    private static Method sIsProjectedDrawableMethod;

    public WrappedDrawableApi21(Drawable drawable) {
        super(drawable);
        this.findAndCacheIsProjectedDrawableMethod();
    }

    public WrappedDrawableApi21(WrappedDrawableState wrappedDrawableState, Resources resources) {
        super(wrappedDrawableState, resources);
        this.findAndCacheIsProjectedDrawableMethod();
    }

    private void findAndCacheIsProjectedDrawableMethod() {
        if (sIsProjectedDrawableMethod == null) {
            try {
                sIsProjectedDrawableMethod = Drawable.class.getDeclaredMethod("isProjected", null);
            } catch (Exception error) {
                w0.g("WrappedDrawableApi21", "Failed to retrieve Drawable#isProjected() method", error);
            }
        }
    }

    public Rect getDirtyBounds() {
        return super.mDrawable.getDirtyBounds();
    }

    public void getOutline(Outline outline) {
        super.mDrawable.getOutline(outline);
    }

    public boolean isCompatTintEnabled() {
        return false;
    }

    public boolean isProjected() {
        Drawable drawable = super.mDrawable;
        if (drawable != null) {
            Method sIsProjectedDrawableMethod2 = sIsProjectedDrawableMethod;
            if (sIsProjectedDrawableMethod2 != null) {
                try {
                    return (Boolean)sIsProjectedDrawableMethod2.invoke(drawable, null);
                } catch (Exception error) {
                    w0.g("WrappedDrawableApi21", "Error calling Drawable#isProjected() method", error);
                }
            }
        }

        return false;
    }

    public void setHotspot(float amount, float amount2) {
        super.mDrawable.setHotspot(amount, amount2);
    }

    public void setHotspotBounds(int number, int number2, int number3, int number4) {
        super.mDrawable.setHotspotBounds(number, number2, number3, number4);
    }

    public boolean setState(int[] indices) {
        if (super.setState(indices)) {
            this.invalidateSelf();
            return true;
        } else {
            return false;
        }
    }

    public void setTint(int number) {
        if (this.isCompatTintEnabled()) {
            super.setTint(number);
        } else {
            super.mDrawable.setTint(number);
        }
    }

    public void setTintList(ColorStateList colorStateList) {
        if (this.isCompatTintEnabled()) {
            super.setTintList(colorStateList);
        } else {
            super.mDrawable.setTintList(colorStateList);
        }
    }

    public void setTintMode(Mode mode) {
        if (this.isCompatTintEnabled()) {
            super.setTintMode(mode);
        } else {
            super.mDrawable.setTintMode(mode);
        }
    }
}
