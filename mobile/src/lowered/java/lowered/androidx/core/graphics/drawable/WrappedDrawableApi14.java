package lowered.androidx.core.graphics.drawable;

/** androidx.core.graphics.drawable.WrappedDrawableApi14 */
public final class WrappedDrawableApi14 {
    /** Landroid/graphics/PorterDuff$Mode; */
    public static Object DEFAULT_TINT_MODE;
    public boolean mColorFilterSet;
    public int mCurrentColor;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object mCurrentMode;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mDrawable;
    public boolean mMutated;
    /** Landroidx/core/graphics/drawable/WrappedDrawableState; */
    public Object mState;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.PorterDuff$Mode.SRC_IN;
        api.androidx.core.graphics.drawable.WrappedDrawableApi14.DEFAULT_TINT_MODE = o0;
        return;
    }

    /** <init>(Landroid/graphics/drawable/Drawable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.graphics.drawable.Drawable) self).$init();
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mutateConstantState();
        ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mState = o0;
        ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).setWrappedDrawable(arg1);
        return;
    }

    /** <init>(Landroidx/core/graphics/drawable/WrappedDrawableState;Landroid/content/res/Resources;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.graphics.drawable.Drawable) self).$init();
        ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mState = arg1;
        ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).updateLocalState(arg2);
        return;
    }

    /** mutateConstantState()Landroidx/core/graphics/drawable/WrappedDrawableState; */
    public static Object mutateConstantState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.core.graphics.drawable.WrappedDrawableState.$allocate();
        o1 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mState;
        ((api.androidx.core.graphics.drawable.WrappedDrawableState) o0).$init(o1);
        return o0;
    }

    /** updateLocalState(Landroid/content/res/Resources;)V */
    public static void updateLocalState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mState;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableState) o0).mDrawableState;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.graphics.drawable.Drawable$ConstantState) o0).newDrawable(arg1);
                    ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).setWrappedDrawable(arg1);
                case 3:
                    return;
            }
        }
    }

    /** updateTint([I)Z */
    public static int updateTint(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).isCompatTintEnabled();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mState;
                    o2 = ((api.androidx.core.graphics.drawable.WrappedDrawableState) o0).mTint;
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableState) o0).mTintMode;
                    if (o2 == null) { block = 8; continue; }
                case 3:
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    i3 = ((api.android.content.res.ColorStateList) o2).getDefaultColor();
                    iA1 = ((api.android.content.res.ColorStateList) o2).getColorForState(arg1, i3);
                    i2 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mColorFilterSet;
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    i2 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mCurrentColor;
                    if (iA1 != i2) { block = 7; continue; }
                case 6:
                    o2 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mCurrentMode;
                    if (o0 == o2) { block = 9; continue; }
                case 7:
                    ((api.android.graphics.drawable.Drawable) self).setColorFilter(iA1, o0);
                    ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mCurrentColor = iA1;
                    ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mCurrentMode = o0;
                    iA1 = 1;
                    ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mColorFilterSet = iA1;
                    return iA1;
                case 8:
                    ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mColorFilterSet = i1;
                    ((api.android.graphics.drawable.Drawable) self).clearColorFilter();
                case 9:
                    return i1;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
        return;
    }

    /** getChangingConfigurations()I */
    public static int getChangingConfigurations(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.drawable.Drawable) self).$parent$getChangingConfigurations();
                    o1 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mState;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.androidx.core.graphics.drawable.WrappedDrawableState) o1).getChangingConfigurations();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = i0 | i1;
                    o1 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
                    i1 = ((api.android.graphics.drawable.Drawable) o1).getChangingConfigurations();
                    i0 = i0 | i1;
                    return i0;
            }
        }
    }

    /** getConstantState()Landroid/graphics/drawable/Drawable$ConstantState; */
    public static Object getConstantState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mState;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.core.graphics.drawable.WrappedDrawableState) o0).canConstantState();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mState;
                    i1 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).getChangingConfigurations();
                    ((api.androidx.core.graphics.drawable.WrappedDrawableState) o0).mChangingConfigurations = i1;
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mState;
                    return o0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getCurrent()Landroid/graphics/drawable/Drawable; */
    public static Object getCurrent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        o0 = ((api.android.graphics.drawable.Drawable) o0).getCurrent();
        return o0;
    }

    /** getIntrinsicHeight()I */
    public static int getIntrinsicHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicHeight();
        return i0;
    }

    /** getIntrinsicWidth()I */
    public static int getIntrinsicWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
        return i0;
    }

    /** getLayoutDirection()I */
    public static int getLayoutDirection(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        i0 = api.androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(o0);
        return i0;
    }

    /** getMinimumHeight()I */
    public static int getMinimumHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        i0 = ((api.android.graphics.drawable.Drawable) o0).getMinimumHeight();
        return i0;
    }

    /** getMinimumWidth()I */
    public static int getMinimumWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        i0 = ((api.android.graphics.drawable.Drawable) o0).getMinimumWidth();
        return i0;
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        i0 = ((api.android.graphics.drawable.Drawable) o0).getOpacity();
        return i0;
    }

    /** getPadding(Landroid/graphics/Rect;)Z */
    public static int getPadding(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        iA1 = ((api.android.graphics.drawable.Drawable) o0).getPadding(arg1);
        return iA1;
    }

    /** getState()[I */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        o0 = ((api.android.graphics.drawable.Drawable) o0).getState();
        return o0;
    }

    /** getTransparentRegion()Landroid/graphics/Region; */
    public static Object getTransparentRegion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        o0 = ((api.android.graphics.drawable.Drawable) o0).getTransparentRegion();
        return o0;
    }

    /** getWrappedDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getWrappedDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        return o0;
    }

    /** invalidateDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void invalidateDrawable(Object self, Object arg1) throws Throwable {
        ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
        return;
    }

    /** isAutoMirrored()Z */
    public static int isAutoMirrored(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        i0 = api.androidx.core.graphics.drawable.DrawableCompat.isAutoMirrored(o0);
        return i0;
    }

    /** isCompatTintEnabled()Z */
    public static int isCompatTintEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).isCompatTintEnabled();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mState;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableState) o0).mTint;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i0 = ((api.android.content.res.ColorStateList) o0).isStateful();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isStateful();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 1;
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    return i0;
            }
        }
    }

    /** jumpToCurrentState()V */
    public static void jumpToCurrentState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        ((api.android.graphics.drawable.Drawable) o0).jumpToCurrentState();
        return;
    }

    /** mutate()Landroid/graphics/drawable/Drawable; */
    public static Object mutate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mMutated;
                    if (i0 != 0) { block = 10; continue; }
                case 1:
                    o0 = ((api.android.graphics.drawable.Drawable) self).$parent$mutate();
                    if (o0 != self) { block = 10; continue; }
                case 2:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mutateConstantState();
                    ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mState = o0;
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) o0).mutate();
                case 4:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mState;
                    if (o0 == null) { block = 9; continue; }
                case 5:
                    o1 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o1 = ((api.android.graphics.drawable.Drawable) o1).getConstantState();
                    block = 8; continue;
                case 7:
                    i1 = 0;
                    o1 = null;
                case 8:
                    ((api.androidx.core.graphics.drawable.WrappedDrawableState) o0).mDrawableState = o1;
                case 9:
                    i0 = 1;
                    ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mMutated = i0;
                case 10:
                    return self;
            }
        }
    }

    /** onBoundsChange(Landroid/graphics/Rect;)V */
    public static void onBoundsChange(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(arg1);
                case 2:
                    return;
            }
        }
    }

    /** onLayoutDirectionChanged(I)Z */
    public static int onLayoutDirectionChanged(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        arg1 = api.androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(o0, arg1);
        return arg1;
    }

    /** onLevelChange(I)Z */
    public static int onLevelChange(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        arg1 = ((api.android.graphics.drawable.Drawable) o0).setLevel(arg1);
        return arg1;
    }

    /** scheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V */
    public static void scheduleDrawable(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        ((api.android.graphics.drawable.Drawable) self).scheduleSelf(arg2, arg3);
        return;
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        ((api.android.graphics.drawable.Drawable) o0).setAlpha(arg1);
        return;
    }

    /** setAutoMirrored(Z)V */
    public static void setAutoMirrored(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        api.androidx.core.graphics.drawable.DrawableCompat.setAutoMirrored(o0, arg1);
        return;
    }

    /** setChangingConfigurations(I)V */
    public static void setChangingConfigurations(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        ((api.android.graphics.drawable.Drawable) o0).setChangingConfigurations(arg1);
        return;
    }

    /** setColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setColorFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        ((api.android.graphics.drawable.Drawable) o0).setColorFilter(arg1);
        return;
    }

    /** setDither(Z)V */
    public static void setDither(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        ((api.android.graphics.drawable.Drawable) o0).setDither(arg1);
        return;
    }

    /** setFilterBitmap(Z)V */
    public static void setFilterBitmap(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
        ((api.android.graphics.drawable.Drawable) o0).setFilterBitmap(arg1);
        return;
    }

    /** setState([I)Z */
    public static int setState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
                    i0 = ((api.android.graphics.drawable.Drawable) o0).setState(arg1);
                    iA1 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).updateTint(arg1);
                    if (iA1 != 0) { block = 4; continue; }
                case 1:
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** setTint(I)V */
    public static void setTint(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).setTintList(oA1);
        return;
    }

    /** setTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mState;
        ((api.androidx.core.graphics.drawable.WrappedDrawableState) o0).mTint = arg1;
        arg1 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).getState();
        ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).updateTint(arg1);
        return;
    }

    /** setTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mState;
        ((api.androidx.core.graphics.drawable.WrappedDrawableState) o0).mTintMode = arg1;
        arg1 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).getState();
        ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).updateTint(arg1);
        return;
    }

    /** setVisible(ZZ)Z */
    public static int setVisible(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.drawable.Drawable) self).$parent$setVisible(arg1, arg2);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
                    arg1 = ((api.android.graphics.drawable.Drawable) o0).setVisible(arg1, arg2);
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    return arg1;
            }
        }
    }

    /** setWrappedDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setWrappedDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.drawable.Drawable) o0).setCallback(o1);
                case 2:
                    ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mDrawable = arg1;
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(self);
                    i0 = ((api.android.graphics.drawable.Drawable) arg1).isVisible();
                    i1 = 1;
                    ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).setVisible(i0, i1);
                    o0 = ((api.android.graphics.drawable.Drawable) arg1).getState();
                    ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).setState(o0);
                    i0 = ((api.android.graphics.drawable.Drawable) arg1).getLevel();
                    ((api.android.graphics.drawable.Drawable) self).setLevel(i0);
                    o0 = ((api.android.graphics.drawable.Drawable) arg1).getBounds();
                    ((api.android.graphics.drawable.Drawable) self).setBounds(o0);
                    o0 = ((api.androidx.core.graphics.drawable.WrappedDrawableApi14) self).mState;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).getConstantState();
                    ((api.androidx.core.graphics.drawable.WrappedDrawableState) o0).mDrawableState = arg1;
                case 5:
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                    return;
            }
        }
    }

    /** unscheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V */
    public static void unscheduleDrawable(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.graphics.drawable.Drawable) self).unscheduleSelf(arg2);
        return;
    }
}
