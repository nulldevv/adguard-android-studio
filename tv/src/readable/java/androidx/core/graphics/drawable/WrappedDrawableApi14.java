package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable.ConstantState;

class WrappedDrawableApi14 extends Drawable implements Callback, WrappedDrawable, TintAwareDrawable {
    static final Mode DEFAULT_TINT_MODE = Mode.SRC_IN;
    private boolean mColorFilterSet;
    private int mCurrentColor;
    private Mode mCurrentMode;
    Drawable mDrawable;
    private boolean mMutated;
    WrappedDrawableState mState;

    public WrappedDrawableApi14(Drawable drawable) {
        this.mState = this.mutateConstantState();
        this.setWrappedDrawable(drawable);
    }

    public WrappedDrawableApi14(WrappedDrawableState mState, Resources resources) {
        this.mState = mState;
        this.updateLocalState(resources);
    }

    private WrappedDrawableState mutateConstantState() {
        return new WrappedDrawableState(this.mState);
    }

    private void updateLocalState(Resources resources) {
        WrappedDrawableState mState = this.mState;
        if (mState != null) {
            ConstantState constantState = mState.mDrawableState;
            if (constantState != null) {
                this.setWrappedDrawable(constantState.newDrawable(resources));
            }
        }
    }

    private boolean updateTint(int[] indices) {
        if (!this.isCompatTintEnabled()) {
            return false;
        } else {
            WrappedDrawableState mState = this.mState;
            ColorStateList colorStateList = mState.mTint;
            Mode mode = mState.mTintMode;
            if (colorStateList != null && mode != null) {
                int colorForState = colorStateList.getColorForState(indices, colorStateList.getDefaultColor());
                if (!this.mColorFilterSet || colorForState != this.mCurrentColor || mode != this.mCurrentMode) {
                    this.setColorFilter(colorForState, mode);
                    this.mCurrentColor = colorForState;
                    this.mCurrentMode = mode;
                    this.mColorFilterSet = true;
                    return true;
                }
            } else {
                this.mColorFilterSet = false;
                this.clearColorFilter();
            }

            return false;
        }
    }

    public void draw(Canvas canvas) {
        this.mDrawable.draw(canvas);
    }

    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        WrappedDrawableState mState = this.mState;
        int changingConfigurations2;
        if (mState != null) {
            changingConfigurations2 = mState.getChangingConfigurations();
        } else {
            changingConfigurations2 = 0;
        }

        return changingConfigurations | changingConfigurations2 | this.mDrawable.getChangingConfigurations();
    }

    public ConstantState getConstantState() {
        WrappedDrawableState mState = this.mState;
        if (mState != null && mState.canConstantState()) {
            this.mState.mChangingConfigurations = this.getChangingConfigurations();
            return this.mState;
        } else {
            return null;
        }
    }

    public Drawable getCurrent() {
        return this.mDrawable.getCurrent();
    }

    public int getIntrinsicHeight() {
        return this.mDrawable.getIntrinsicHeight();
    }

    public int getIntrinsicWidth() {
        return this.mDrawable.getIntrinsicWidth();
    }

    public int getLayoutDirection() {
        return DrawableCompat.getLayoutDirection(this.mDrawable);
    }

    public int getMinimumHeight() {
        return this.mDrawable.getMinimumHeight();
    }

    public int getMinimumWidth() {
        return this.mDrawable.getMinimumWidth();
    }

    public int getOpacity() {
        return this.mDrawable.getOpacity();
    }

    public boolean getPadding(Rect rect) {
        return this.mDrawable.getPadding(rect);
    }

    public int[] getState() {
        return this.mDrawable.getState();
    }

    public Region getTransparentRegion() {
        return this.mDrawable.getTransparentRegion();
    }

    public final Drawable getWrappedDrawable() {
        return this.mDrawable;
    }

    public void invalidateDrawable(Drawable drawable) {
        this.invalidateSelf();
    }

    public boolean isAutoMirrored() {
        return DrawableCompat.isAutoMirrored(this.mDrawable);
    }

    public boolean isCompatTintEnabled() {
        return true;
    }

    public boolean isStateful() {
        ColorStateList colorStateList;
        label25: {
            if (this.isCompatTintEnabled()) {
                WrappedDrawableState mState = this.mState;
                if (mState != null) {
                    colorStateList = mState.mTint;
                    break label25;
                }
            }

            colorStateList = null;
        }

        boolean flag;
        if ((colorStateList == null || !colorStateList.isStateful()) && !this.mDrawable.isStateful()) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public void jumpToCurrentState() {
        this.mDrawable.jumpToCurrentState();
    }

    public Drawable mutate() {
        if (!this.mMutated && super.mutate() == this) {
            this.mState = this.mutateConstantState();
            Drawable mDrawable = this.mDrawable;
            if (mDrawable != null) {
                mDrawable.mutate();
            }

            WrappedDrawableState mState = this.mState;
            if (mState != null) {
                mDrawable = this.mDrawable;
                ConstantState constantState;
                if (mDrawable != null) {
                    constantState = mDrawable.getConstantState();
                } else {
                    constantState = null;
                }

                mState.mDrawableState = constantState;
            }

            this.mMutated = true;
        }

        return this;
    }

    public void onBoundsChange(Rect rect) {
        Drawable mDrawable = this.mDrawable;
        if (mDrawable != null) {
            mDrawable.setBounds(rect);
        }
    }

    public boolean onLayoutDirectionChanged(int number) {
        return DrawableCompat.setLayoutDirection(this.mDrawable, number);
    }

    public boolean onLevelChange(int number) {
        return this.mDrawable.setLevel(number);
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long number) {
        this.scheduleSelf(runnable, number);
    }

    public void setAlpha(int number) {
        this.mDrawable.setAlpha(number);
    }

    public void setAutoMirrored(boolean flag) {
        DrawableCompat.setAutoMirrored(this.mDrawable, flag);
    }

    public void setChangingConfigurations(int number) {
        this.mDrawable.setChangingConfigurations(number);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.mDrawable.setColorFilter(colorFilter);
    }

    public void setDither(boolean flag) {
        this.mDrawable.setDither(flag);
    }

    public void setFilterBitmap(boolean flag) {
        this.mDrawable.setFilterBitmap(flag);
    }

    public boolean setState(int[] indices) {
        boolean flag = this.mDrawable.setState(indices);
        if (!this.updateTint(indices) && !flag) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public void setTint(int number) {
        this.setTintList(ColorStateList.valueOf(number));
    }

    public void setTintList(ColorStateList colorStateList) {
        this.mState.mTint = colorStateList;
        this.updateTint(this.getState());
    }

    public void setTintMode(Mode mode) {
        this.mState.mTintMode = mode;
        this.updateTint(this.getState());
    }

    public boolean setVisible(boolean flag, boolean flag2) {
        if (!super.setVisible(flag, flag2) && !this.mDrawable.setVisible(flag, flag2)) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public final void setWrappedDrawable(Drawable mDrawable) {
        Drawable mDrawable2 = this.mDrawable;
        if (mDrawable2 != null) {
            mDrawable2.setCallback(null);
        }

        this.mDrawable = mDrawable;
        if (mDrawable != null) {
            mDrawable.setCallback(this);
            this.setVisible(mDrawable.isVisible(), true);
            this.setState(mDrawable.getState());
            this.setLevel(mDrawable.getLevel());
            this.setBounds(mDrawable.getBounds());
            WrappedDrawableState mState = this.mState;
            if (mState != null) {
                mState.mDrawableState = mDrawable.getConstantState();
            }
        }

        this.invalidateSelf();
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        this.unscheduleSelf(runnable);
    }
}
