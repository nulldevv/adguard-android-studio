package androidx.appcompat.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.Resources.Theme;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.ConstantState;
import android.util.SparseArray;
import androidx.appcompat.graphics.drawable.DrawableContainerCompat$Api21Impl;
import androidx.core.graphics.drawable.DrawableCompat;

/** DrawableContainerCompat.java */
abstract class DrawableContainerCompat$DrawableContainerState extends ConstantState {
    boolean mAutoMirrored;
    boolean mCanConstantState;
    int mChangingConfigurations;
    boolean mCheckedConstantSize;
    boolean mCheckedConstantState;
    boolean mCheckedOpacity;
    boolean mCheckedPadding;
    boolean mCheckedStateful;
    int mChildrenChangingConfigurations;
    ColorFilter mColorFilter;
    int mConstantHeight;
    int mConstantMinimumHeight;
    int mConstantMinimumWidth;
    Rect mConstantPadding;
    boolean mConstantSize;
    int mConstantWidth;
    int mDensity;
    boolean mDither;
    SparseArray mDrawableFutures;
    Drawable[] mDrawables;
    int mEnterFadeDuration;
    int mExitFadeDuration;
    boolean mHasColorFilter;
    boolean mHasTintList;
    boolean mHasTintMode;
    int mLayoutDirection;
    boolean mMutated;
    int mNumChildren;
    int mOpacity;
    final DrawableContainerCompat mOwner;
    Resources mSourceRes;
    boolean mStateful;
    ColorStateList mTintList;
    Mode mTintMode;
    boolean mVariablePadding;

    public DrawableContainerCompat$DrawableContainerState(DrawableContainerCompat$DrawableContainerState drawableContainerState, DrawableContainerCompat mOwner, Resources resources) {
        byte octet = 0;
        this.mVariablePadding = false;
        this.mConstantSize = false;
        this.mDither = true;
        this.mEnterFadeDuration = 0;
        this.mExitFadeDuration = 0;
        this.mOwner = mOwner;
        Object value = null;
        Resources resources2;
        if (resources != null) {
            resources2 = resources;
        } else if (drawableContainerState != null) {
            resources2 = drawableContainerState.mSourceRes;
        } else {
            resources2 = null;
        }

        this.mSourceRes = resources2;
        int number;
        if (drawableContainerState != null) {
            number = drawableContainerState.mDensity;
        } else {
            number = 0;
        }

        number = DrawableContainerCompat.resolveDensity(resources, number);
        this.mDensity = number;
        if (drawableContainerState != null) {
            this.mChangingConfigurations = drawableContainerState.mChangingConfigurations;
            this.mChildrenChangingConfigurations = drawableContainerState.mChildrenChangingConfigurations;
            this.mCheckedConstantState = true;
            this.mCanConstantState = true;
            this.mVariablePadding = drawableContainerState.mVariablePadding;
            this.mConstantSize = drawableContainerState.mConstantSize;
            this.mDither = drawableContainerState.mDither;
            this.mMutated = drawableContainerState.mMutated;
            this.mLayoutDirection = drawableContainerState.mLayoutDirection;
            this.mEnterFadeDuration = drawableContainerState.mEnterFadeDuration;
            this.mExitFadeDuration = drawableContainerState.mExitFadeDuration;
            this.mAutoMirrored = drawableContainerState.mAutoMirrored;
            this.mColorFilter = drawableContainerState.mColorFilter;
            this.mHasColorFilter = drawableContainerState.mHasColorFilter;
            this.mTintList = drawableContainerState.mTintList;
            this.mTintMode = drawableContainerState.mTintMode;
            this.mHasTintList = drawableContainerState.mHasTintList;
            this.mHasTintMode = drawableContainerState.mHasTintMode;
            if (drawableContainerState.mDensity == number) {
                if (drawableContainerState.mCheckedPadding) {
                    Rect rect = (Rect)value;
                    if (drawableContainerState.mConstantPadding != null) {
                        rect = new Rect(drawableContainerState.mConstantPadding);
                    }

                    this.mConstantPadding = rect;
                    this.mCheckedPadding = true;
                }

                if (drawableContainerState.mCheckedConstantSize) {
                    this.mConstantWidth = drawableContainerState.mConstantWidth;
                    this.mConstantHeight = drawableContainerState.mConstantHeight;
                    this.mConstantMinimumWidth = drawableContainerState.mConstantMinimumWidth;
                    this.mConstantMinimumHeight = drawableContainerState.mConstantMinimumHeight;
                    this.mCheckedConstantSize = true;
                }
            }

            if (drawableContainerState.mCheckedOpacity) {
                this.mOpacity = drawableContainerState.mOpacity;
                this.mCheckedOpacity = true;
            }

            if (drawableContainerState.mCheckedStateful) {
                this.mStateful = drawableContainerState.mStateful;
                this.mCheckedStateful = true;
            }

            Drawable[] values = drawableContainerState.mDrawables;
            this.mDrawables = new Drawable[values.length];
            this.mNumChildren = drawableContainerState.mNumChildren;
            SparseArray sparseArray = drawableContainerState.mDrawableFutures;
            if (sparseArray != null) {
                this.mDrawableFutures = sparseArray.clone();
            } else {
                this.mDrawableFutures = new SparseArray(this.mNumChildren);
            }

            int mNumChildren = this.mNumChildren;

            for (int index = octet; index < mNumChildren; index++) {
                Drawable drawable = values[index];
                if (drawable != null) {
                    ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.mDrawableFutures.put(index, constantState);
                    } else {
                        this.mDrawables[index] = values[index];
                    }
                }
            }
        } else {
            this.mDrawables = new Drawable[10];
            this.mNumChildren = 0;
        }
    }

    private void createAllFutures() {
        SparseArray mDrawableFutures = this.mDrawableFutures;
        if (mDrawableFutures != null) {
            int number = mDrawableFutures.size();

            for (int index = 0; index < number; index++) {
                int number2 = this.mDrawableFutures.keyAt(index);
                ConstantState constantState = (ConstantState)this.mDrawableFutures.valueAt(index);
                this.mDrawables[number2] = this.prepareDrawable(constantState.newDrawable(this.mSourceRes));
            }

            this.mDrawableFutures = null;
        }
    }

    private Drawable prepareDrawable(Drawable drawable) {
        DrawableCompat.setLayoutDirection(drawable, this.mLayoutDirection);
        drawable = drawable.mutate();
        drawable.setCallback(this.mOwner);
        return drawable;
    }

    public final int addChild(Drawable drawable) {
        int mNumChildren = this.mNumChildren;
        if (mNumChildren >= this.mDrawables.length) {
            this.growArray(mNumChildren, mNumChildren + 10);
        }

        drawable.mutate();
        drawable.setVisible(false, true);
        drawable.setCallback(this.mOwner);
        this.mDrawables[mNumChildren] = drawable;
        this.mNumChildren++;
        int mChildrenChangingConfigurations = this.mChildrenChangingConfigurations;
        this.mChildrenChangingConfigurations = drawable.getChangingConfigurations() | mChildrenChangingConfigurations;
        this.invalidateCache();
        this.mConstantPadding = null;
        this.mCheckedPadding = false;
        this.mCheckedConstantSize = false;
        this.mCheckedConstantState = false;
        return mNumChildren;
    }

    public final void applyTheme(Theme theme) {
        if (theme != null) {
            this.createAllFutures();
            int mNumChildren = this.mNumChildren;
            Drawable[] mDrawables = this.mDrawables;

            for (int index = 0; index < mNumChildren; index++) {
                Drawable drawable = mDrawables[index];
                if (drawable != null && DrawableCompat.canApplyTheme(drawable)) {
                    DrawableCompat.applyTheme(mDrawables[index], theme);
                    this.mChildrenChangingConfigurations = this.mChildrenChangingConfigurations | mDrawables[index].getChangingConfigurations();
                }
            }

            this.updateDensity(DrawableContainerCompat$Api21Impl.getResources(theme));
        }
    }

    public boolean canApplyTheme() {
        int mNumChildren = this.mNumChildren;
        Drawable[] mDrawables = this.mDrawables;

        for (int index = 0; index < mNumChildren; index++) {
            Drawable drawable = mDrawables[index];
            if (drawable != null) {
                if (DrawableCompat.canApplyTheme(drawable)) {
                    return true;
                }
            } else {
                ConstantState constantState = (ConstantState)this.mDrawableFutures.get(index);
                if (constantState != null && DrawableContainerCompat$Api21Impl.canApplyTheme(constantState)) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean canConstantState() {
        if (this.mCheckedConstantState) {
            return this.mCanConstantState;
        } else {
            this.createAllFutures();
            this.mCheckedConstantState = true;
            int mNumChildren = this.mNumChildren;
            Drawable[] mDrawables = this.mDrawables;

            for (int index = 0; index < mNumChildren; index++) {
                if (mDrawables[index].getConstantState() == null) {
                    this.mCanConstantState = false;
                    return false;
                }
            }

            this.mCanConstantState = true;
            return true;
        }
    }

    public final void clearMutated() {
        this.mMutated = false;
    }

    public void computeConstantSize() {
        this.mCheckedConstantSize = true;
        this.createAllFutures();
        int mNumChildren = this.mNumChildren;
        Drawable[] mDrawables = this.mDrawables;
        this.mConstantHeight = -1;
        this.mConstantWidth = -1;
        int number = 0;
        this.mConstantMinimumHeight = 0;

        for (this.mConstantMinimumWidth = 0; number < mNumChildren; number++) {
            Drawable drawable = mDrawables[number];
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (intrinsicWidth > this.mConstantWidth) {
                this.mConstantWidth = intrinsicWidth;
            }

            intrinsicWidth = drawable.getIntrinsicHeight();
            if (intrinsicWidth > this.mConstantHeight) {
                this.mConstantHeight = intrinsicWidth;
            }

            intrinsicWidth = drawable.getMinimumWidth();
            if (intrinsicWidth > this.mConstantMinimumWidth) {
                this.mConstantMinimumWidth = intrinsicWidth;
            }

            intrinsicWidth = drawable.getMinimumHeight();
            if (intrinsicWidth > this.mConstantMinimumHeight) {
                this.mConstantMinimumHeight = intrinsicWidth;
            }
        }
    }

    public final int getCapacity() {
        return this.mDrawables.length;
    }

    public int getChangingConfigurations() {
        return this.mChangingConfigurations | this.mChildrenChangingConfigurations;
    }

    public final Drawable getChild(int number) {
        Drawable drawable = this.mDrawables[number];
        if (drawable != null) {
            return drawable;
        } else {
            SparseArray mDrawableFutures = this.mDrawableFutures;
            if (mDrawableFutures != null) {
                int number2 = mDrawableFutures.indexOfKey(number);
                if (number2 >= 0) {
                    drawable = this.prepareDrawable(((ConstantState)this.mDrawableFutures.valueAt(number2)).newDrawable(this.mSourceRes));
                    this.mDrawables[number] = drawable;
                    this.mDrawableFutures.removeAt(number2);
                    if (this.mDrawableFutures.size() == 0) {
                        this.mDrawableFutures = null;
                    }

                    return drawable;
                }
            }

            return null;
        }
    }

    public final int getChildCount() {
        return this.mNumChildren;
    }

    public final int getConstantHeight() {
        if (!this.mCheckedConstantSize) {
            this.computeConstantSize();
        }

        return this.mConstantHeight;
    }

    public final int getConstantMinimumHeight() {
        if (!this.mCheckedConstantSize) {
            this.computeConstantSize();
        }

        return this.mConstantMinimumHeight;
    }

    public final int getConstantMinimumWidth() {
        if (!this.mCheckedConstantSize) {
            this.computeConstantSize();
        }

        return this.mConstantMinimumWidth;
    }

    public final Rect getConstantPadding() {
        boolean mVariablePadding = this.mVariablePadding;
        Rect rect = null;
        if (mVariablePadding) {
            return null;
        } else {
            Rect mConstantPadding = this.mConstantPadding;
            if (mConstantPadding == null && !this.mCheckedPadding) {
                this.createAllFutures();
                Rect rect2 = new Rect();
                int mNumChildren = this.mNumChildren;
                Drawable[] mDrawables = this.mDrawables;
                int number = 0;

                while (number < mNumChildren) {
                    Rect rect3 = rect;
                    if (mDrawables[number].getPadding(rect2)) {
                        mConstantPadding = rect;
                        if (rect == null) {
                            mConstantPadding = new Rect(0, 0, 0, 0);
                        }

                        int number2 = rect2.left;
                        if (number2 > mConstantPadding.left) {
                            mConstantPadding.left = number2;
                        }

                        number2 = rect2.top;
                        if (number2 > mConstantPadding.top) {
                            mConstantPadding.top = number2;
                        }

                        number2 = rect2.right;
                        if (number2 > mConstantPadding.right) {
                            mConstantPadding.right = number2;
                        }

                        number2 = rect2.bottom;
                        rect3 = mConstantPadding;
                        if (number2 > mConstantPadding.bottom) {
                            mConstantPadding.bottom = number2;
                            rect3 = mConstantPadding;
                        }
                    }

                    number++;
                    rect = rect3;
                }

                this.mCheckedPadding = true;
                this.mConstantPadding = rect;
                return rect;
            } else {
                return mConstantPadding;
            }
        }
    }

    public final int getConstantWidth() {
        if (!this.mCheckedConstantSize) {
            this.computeConstantSize();
        }

        return this.mConstantWidth;
    }

    public final int getEnterFadeDuration() {
        return this.mEnterFadeDuration;
    }

    public final int getExitFadeDuration() {
        return this.mExitFadeDuration;
    }

    public final int getOpacity() {
        if (this.mCheckedOpacity) {
            return this.mOpacity;
        } else {
            this.createAllFutures();
            int mNumChildren = this.mNumChildren;
            Drawable[] mDrawables = this.mDrawables;
            int number;
            if (mNumChildren > 0) {
                number = mDrawables[0].getOpacity();
            } else {
                number = -2;
            }

            for (int index = 1; index < mNumChildren; index++) {
                number = Drawable.resolveOpacity(number, mDrawables[index].getOpacity());
            }

            this.mOpacity = number;
            this.mCheckedOpacity = true;
            return number;
        }
    }

    public void growArray(int number, int number2) {
        Drawable[] values = new Drawable[number2];
        Drawable[] mDrawables = this.mDrawables;
        if (mDrawables != null) {
            System.arraycopy(mDrawables, 0, values, 0, number);
        }

        this.mDrawables = values;
    }

    public void invalidateCache() {
        this.mCheckedOpacity = false;
        this.mCheckedStateful = false;
    }

    public final boolean isConstantSize() {
        return this.mConstantSize;
    }

    public final boolean isStateful() {
        if (this.mCheckedStateful) {
            return this.mStateful;
        } else {
            this.createAllFutures();
            int mNumChildren = this.mNumChildren;
            Drawable[] mDrawables = this.mDrawables;
            boolean flag = false;
            int number = 0;

            boolean flag2;
            while (true) {
                flag2 = flag;
                if (number >= mNumChildren) {
                    break;
                }

                if (mDrawables[number].isStateful()) {
                    flag2 = true;
                    break;
                }

                number++;
            }

            this.mStateful = flag2;
            this.mCheckedStateful = true;
            return flag2;
        }
    }

    public void mutate() {
        int mNumChildren = this.mNumChildren;
        Drawable[] mDrawables = this.mDrawables;

        for (int index = 0; index < mNumChildren; index++) {
            Drawable drawable = mDrawables[index];
            if (drawable != null) {
                drawable.mutate();
            }
        }

        this.mMutated = true;
    }

    public final void setConstantSize(boolean mConstantSize) {
        this.mConstantSize = mConstantSize;
    }

    public final void setEnterFadeDuration(int mEnterFadeDuration) {
        this.mEnterFadeDuration = mEnterFadeDuration;
    }

    public final void setExitFadeDuration(int mExitFadeDuration) {
        this.mExitFadeDuration = mExitFadeDuration;
    }

    public final boolean setLayoutDirection(int mLayoutDirection, int number) {
        int mNumChildren = this.mNumChildren;
        Drawable[] mDrawables = this.mDrawables;
        int number2 = 0;
        boolean flag = false;

        while (number2 < mNumChildren) {
            Drawable drawable = mDrawables[number2];
            boolean flag2 = flag;
            if (drawable != null) {
                boolean flag3 = DrawableCompat.setLayoutDirection(drawable, mLayoutDirection);
                flag2 = flag;
                if (number2 == number) {
                    flag2 = flag3;
                }
            }

            number2++;
            flag = flag2;
        }

        this.mLayoutDirection = mLayoutDirection;
        return flag;
    }

    public final void setVariablePadding(boolean mVariablePadding) {
        this.mVariablePadding = mVariablePadding;
    }

    public final void updateDensity(Resources mSourceRes) {
        if (mSourceRes != null) {
            this.mSourceRes = mSourceRes;
            int number = DrawableContainerCompat.resolveDensity(mSourceRes, this.mDensity);
            int mDensity = this.mDensity;
            this.mDensity = number;
            if (mDensity != number) {
                this.mCheckedConstantSize = false;
                this.mCheckedPadding = false;
            }
        }
    }
}
