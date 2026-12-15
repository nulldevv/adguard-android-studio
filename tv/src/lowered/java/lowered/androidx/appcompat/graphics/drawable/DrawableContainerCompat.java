package lowered.androidx.appcompat.graphics.drawable;

/** DrawableContainerCompat.java (androidx.appcompat.graphics.drawable.DrawableContainerCompat) */
public final class DrawableContainerCompat {
    public static final boolean DEBUG = false;
    public static final boolean DEFAULT_DITHER = true;
    public static final String TAG = "DrawableContainerCompat";
    public int mAlpha;
    /** Ljava/lang/Runnable; */
    public Object mAnimationRunnable;
    /** Landroidx/appcompat/graphics/drawable/DrawableContainerCompat$BlockInvalidateCallback; */
    public Object mBlockInvalidateCallback;
    public int mCurIndex;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mCurrDrawable;
    /** Landroidx/appcompat/graphics/drawable/DrawableContainerCompat$DrawableContainerState; */
    public Object mDrawableContainerState;
    public long mEnterAnimationEnd;
    public long mExitAnimationEnd;
    public boolean mHasAlpha;
    /** Landroid/graphics/Rect; */
    public Object mHotspotBounds;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mLastDrawable;
    public boolean mMutated;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.android.graphics.drawable.Drawable) self).$init();
        i0 = 255;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mAlpha = i0;
        i0 = -1;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurIndex = i0;
        return;
    }

    /** initializeDrawableForDisplay(Landroid/graphics/drawable/Drawable;)V */
    public static void initializeDrawableForDisplay(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mBlockInvalidateCallback;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$BlockInvalidateCallback.$allocate();
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$BlockInvalidateCallback) o0).$init();
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mBlockInvalidateCallback = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mBlockInvalidateCallback;
                    o1 = ((api.android.graphics.drawable.Drawable) arg1).getCallback();
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$BlockInvalidateCallback) o0).wrap(o1);
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(o0);
                case 3:
                    try {
                        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mEnterFadeDuration;
                        if (i0 > 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mHasAlpha;
                        if (i0 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mAlpha;
                        ((api.android.graphics.drawable.Drawable) arg1).setAlpha(i0);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                        i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mHasColorFilter;
                        if (i1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mColorFilter;
                        ((api.android.graphics.drawable.Drawable) arg1).setColorFilter(o0);
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mHasTintList;
                        if (i1 == 0) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mTintList;
                        api.androidx.core.graphics.drawable.DrawableCompat.setTintList(arg1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                        i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mHasTintMode;
                        if (i1 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mTintMode;
                        api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(arg1, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        i0 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                        i1 = 1;
                        ((api.android.graphics.drawable.Drawable) arg1).setVisible(i0, i1);
                        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mDither;
                        ((api.android.graphics.drawable.Drawable) arg1).setDither(i0);
                        o0 = ((api.android.graphics.drawable.Drawable) self).getState();
                        ((api.android.graphics.drawable.Drawable) arg1).setState(o0);
                        i0 = ((api.android.graphics.drawable.Drawable) self).getLevel();
                        ((api.android.graphics.drawable.Drawable) arg1).setLevel(i0);
                        o0 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                        ((api.android.graphics.drawable.Drawable) arg1).setBounds(o0);
                        i0 = api.androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(self);
                        api.androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(arg1, i0);
                        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mAutoMirrored;
                        api.androidx.core.graphics.drawable.DrawableCompat.setAutoMirrored(arg1, i0);
                        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mHotspotBounds;
                        if (o0 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        i1 = ((api.android.graphics.Rect) o0).left;
                        i2 = ((api.android.graphics.Rect) o0).top;
                        i3 = ((api.android.graphics.Rect) o0).right;
                        i0 = ((api.android.graphics.Rect) o0).bottom;
                        api.androidx.core.graphics.drawable.DrawableCompat.setHotspotBounds(arg1, i1, i2, i3, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mBlockInvalidateCallback;
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$BlockInvalidateCallback) o0).unwrap();
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(o0);
                    return;
                case 16:
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mBlockInvalidateCallback;
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$BlockInvalidateCallback) o1).unwrap();
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** needsMirroring()Z */
    public static int needsMirroring(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).isAutoMirrored();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = api.androidx.core.graphics.drawable.DrawableCompat.getLayoutDirection(self);
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    return i1;
            }
        }
    }

    /** resolveDensity(Landroid/content/res/Resources;I)I */
    public static int resolveDensity(Object arg1, int arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg1 = ((api.android.content.res.Resources) arg1).getDisplayMetrics();
                    arg2 = ((api.android.util.DisplayMetrics) arg1).densityDpi;
                case 3:
                    if (arg2 != 0) { block = 5; continue; }
                case 4:
                    arg2 = 160;
                case 5:
                    return arg2;
            }
        }
    }

    /** animate(Z)V */
    public static void animate(Object self, int arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o8 = null, o9 = null, o10 = null, oA1 = null;
        int i0 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        long l1 = 0L, l3 = 0L, l4 = 0L, l6 = 0L, l9 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mHasAlpha = i0;
                    l1 = api.android.os.SystemClock.uptimeMillis();
                    o3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    l4 = 255L;
                    l6 = 0L;
                    i8 = 0;
                    o8 = null;
                    if (o3 == null) { block = 5; continue; }
                case 1:
                    l9 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mEnterAnimationEnd;
                    i11 = Long.compare(l9, l6);
                    if (i11 == 0) { block = 6; continue; }
                case 2:
                    i11 = Long.compare(l9, l1);
                    if (i11 > 0) { block = 4; continue; }
                case 3:
                    i9 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mAlpha;
                    ((api.android.graphics.drawable.Drawable) o3).setAlpha(i9);
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mEnterAnimationEnd = l6;
                    block = 6; continue;
                case 4:
                    l9 = l9 - l1;
                    l9 = l9 * l4;
                    i9 = (int) l9;
                    o10 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i10 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o10).mEnterFadeDuration;
                    i9 = i9 / i10;
                    i9 = 255 - i9;
                    i10 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mAlpha;
                    i9 = i9 * i10;
                    i9 = i9 / 255;
                    ((api.android.graphics.drawable.Drawable) o3).setAlpha(i9);
                    i3 = i0;
                    block = 7; continue;
                case 5:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mEnterAnimationEnd = l6;
                case 6:
                    i3 = i8;
                case 7:
                    o9 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mLastDrawable;
                    if (o9 == null) { block = 12; continue; }
                case 8:
                    l10 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mExitAnimationEnd;
                    i12 = Long.compare(l10, l6);
                    if (i12 == 0) { block = 13; continue; }
                case 9:
                    i12 = Long.compare(l10, l1);
                    if (i12 > 0) { block = 11; continue; }
                case 10:
                    ((api.android.graphics.drawable.Drawable) o9).setVisible(i8, i8);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mLastDrawable = o0;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mExitAnimationEnd = l6;
                    block = 13; continue;
                case 11:
                    l10 = l10 - l1;
                    l10 = l10 * l4;
                    i3 = (int) l10;
                    o4 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i4 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o4).mExitFadeDuration;
                    i3 = i3 / i4;
                    i4 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mAlpha;
                    i3 = i3 * i4;
                    i3 = i3 / 255;
                    ((api.android.graphics.drawable.Drawable) o9).setAlpha(i3);
                    block = 14; continue;
                case 12:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mExitAnimationEnd = l6;
                case 13:
                    i0 = i3;
                case 14:
                    if (arg1 == 0) { block = 17; continue; }
                case 15:
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    oA1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mAnimationRunnable;
                    l3 = 16L;
                    l1 = l1 + l3;
                    ((api.android.graphics.drawable.Drawable) self).scheduleSelf(oA1, l1);
                case 17:
                    return;
            }
        }
    }

    /** applyTheme(Landroid/content/res/Resources$Theme;)V */
    public static void applyTheme(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).applyTheme(arg1);
        return;
    }

    /** canApplyTheme()Z */
    public static int canApplyTheme(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).canApplyTheme();
        return i0;
    }

    /** clearMutated()V */
    public static void clearMutated(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).clearMutated();
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mMutated = i0;
        return;
    }

    /** cloneConstantState()Landroidx/appcompat/graphics/drawable/DrawableContainerCompat$DrawableContainerState; */
    public static Object cloneConstantState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
        return o0;
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                case 2:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mLastDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) o0).draw(arg1);
                case 4:
                    return;
            }
        }
    }

    /** getAlpha()I */
    public static int getAlpha(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mAlpha;
        return i0;
    }

    /** getChangingConfigurations()I */
    public static int getChangingConfigurations(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.android.graphics.drawable.Drawable) self).$parent$getChangingConfigurations();
        o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
        i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o1).getChangingConfigurations();
        i0 = i0 | i1;
        return i0;
    }

    /** getConstantState()Landroid/graphics/drawable/Drawable$ConstantState; */
    public static Object getConstantState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).canConstantState();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).getChangingConfigurations();
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mChangingConfigurations = i1;
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getCurrent()Landroid/graphics/drawable/Drawable; */
    public static Object getCurrent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
        return o0;
    }

    /** getCurrentIndex()I */
    public static int getCurrentIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurIndex;
        return i0;
    }

    /** getHotspotBounds(Landroid/graphics/Rect;)V */
    public static void getHotspotBounds(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mHotspotBounds;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.Rect) arg1).set(o0);
                    block = 3; continue;
                case 2:
                    ((api.android.graphics.drawable.Drawable) self).$parent$getHotspotBounds(arg1);
                case 3:
                    return;
            }
        }
    }

    /** getIntrinsicHeight()I */
    public static int getIntrinsicHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).isConstantSize();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).getConstantHeight();
                    return i0;
                case 2:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicHeight();
                    block = 5; continue;
                case 4:
                    i0 = -1;
                case 5:
                    return i0;
            }
        }
    }

    /** getIntrinsicWidth()I */
    public static int getIntrinsicWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).isConstantSize();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).getConstantWidth();
                    return i0;
                case 2:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                    block = 5; continue;
                case 4:
                    i0 = -1;
                case 5:
                    return i0;
            }
        }
    }

    /** getMinimumHeight()I */
    public static int getMinimumHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).isConstantSize();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).getConstantMinimumHeight();
                    return i0;
                case 2:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getMinimumHeight();
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** getMinimumWidth()I */
    public static int getMinimumWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).isConstantSize();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).getConstantMinimumWidth();
                    return i0;
                case 2:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getMinimumWidth();
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isVisible();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).getOpacity();
                    block = 5; continue;
                case 4:
                    i0 = -2;
                case 5:
                    return i0;
            }
        }
    }

    /** getOutline(Landroid/graphics/Outline;)V */
    public static void getOutline(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$Api21Impl.getOutline(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** getPadding(Landroid/graphics/Rect;)Z */
    public static int getPadding(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).getConstantPadding();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    ((api.android.graphics.Rect) arg1).set(o0);
                    i1 = ((api.android.graphics.Rect) o0).left;
                    i2 = ((api.android.graphics.Rect) o0).top;
                    i1 = i1 | i2;
                    i2 = ((api.android.graphics.Rect) o0).bottom;
                    i1 = i1 | i2;
                    i0 = ((api.android.graphics.Rect) o0).right;
                    i0 = i0 | i1;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 7; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 4:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getPadding(arg1);
                    block = 7; continue;
                case 6:
                    i0 = ((api.android.graphics.drawable.Drawable) self).$parent$getPadding(arg1);
                case 7:
                    i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).needsMirroring();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    i1 = ((api.android.graphics.Rect) arg1).left;
                    i2 = ((api.android.graphics.Rect) arg1).right;
                    ((api.android.graphics.Rect) arg1).left = i2;
                    ((api.android.graphics.Rect) arg1).right = i1;
                case 9:
                    return i0;
            }
        }
    }

    /** invalidateDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void invalidateDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).invalidateCache();
                case 2:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (arg1 != o0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    ((api.android.graphics.drawable.Drawable$Callback) arg1).invalidateDrawable(self);
                case 5:
                    return;
            }
        }
    }

    /** isAutoMirrored()Z */
    public static int isAutoMirrored(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mAutoMirrored;
        return i0;
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).isStateful();
        return i0;
    }

    /** jumpToCurrentState()V */
    public static void jumpToCurrentState(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mLastDrawable;
                    i1 = 1;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).jumpToCurrentState();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mLastDrawable = o0;
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o2 == null) { block = 6; continue; }
                case 4:
                    ((api.android.graphics.drawable.Drawable) o2).jumpToCurrentState();
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mHasAlpha;
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    i3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mAlpha;
                    ((api.android.graphics.drawable.Drawable) o2).setAlpha(i3);
                case 6:
                    l2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mExitAnimationEnd;
                    l4 = 0L;
                    i2 = Long.compare(l2, l4);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mExitAnimationEnd = l4;
                    block = 9; continue;
                case 8:
                    i1 = i0;
                case 9:
                    l2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mEnterAnimationEnd;
                    i0 = Long.compare(l2, l4);
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mEnterAnimationEnd = l4;
                    block = 12; continue;
                case 11:
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                case 13:
                    return;
            }
        }
    }

    /** mutate()Landroid/graphics/drawable/Drawable; */
    public static Object mutate(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mMutated;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.android.graphics.drawable.Drawable) self).$parent$mutate();
                    if (o0 != self) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).cloneConstantState();
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mutate();
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).setConstantState(o0);
                    i0 = 1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mMutated = i0;
                case 3:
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
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mLastDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(arg1);
                case 2:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(arg1);
                case 4:
                    return;
            }
        }
    }

    /** onLayoutDirectionChanged(I)Z */
    public static int onLayoutDirectionChanged(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
        i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).getCurrentIndex();
        arg1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).setLayoutDirection(arg1, i1);
        return arg1;
    }

    /** onLevelChange(I)Z */
    public static int onLevelChange(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mLastDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.graphics.drawable.Drawable) o0).setLevel(arg1);
                    return arg1;
                case 2:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.android.graphics.drawable.Drawable) o0).setLevel(arg1);
                    return arg1;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** onStateChange([I)Z */
    public static int onStateChange(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mLastDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.graphics.drawable.Drawable) o0).setState(arg1);
                    return iA1;
                case 2:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.android.graphics.drawable.Drawable) o0).setState(arg1);
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** scheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V */
    public static void scheduleDrawable(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (arg1 != o0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    ((api.android.graphics.drawable.Drawable$Callback) arg1).scheduleDrawable(self, arg2, arg3);
                case 3:
                    return;
            }
        }
    }

    /** selectDrawable(I)Z */
    public static int selectDrawable(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i4 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurIndex;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    l2 = api.android.os.SystemClock.uptimeMillis();
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mExitFadeDuration;
                    i4 = 0;
                    o4 = null;
                    l5 = 0L;
                    if (i0 <= 0) { block = 8; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mLastDrawable;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.android.graphics.drawable.Drawable) o0).setVisible(i1, i1);
                case 5:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mLastDrawable = o0;
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mExitFadeDuration;
                    l0 = (long) i0;
                    l0 = l0 + l2;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mExitAnimationEnd = l0;
                    block = 10; continue;
                case 7:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mLastDrawable = o4;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mExitAnimationEnd = l5;
                    block = 10; continue;
                case 8:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    ((api.android.graphics.drawable.Drawable) o0).setVisible(i1, i1);
                case 10:
                    if (arg1 < 0) { block = 16; continue; }
                case 11:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mNumChildren;
                    if (arg1 >= i1) { block = 16; continue; }
                case 12:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).getChild(arg1);
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable = o0;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurIndex = arg1;
                    if (o0 == null) { block = 17; continue; }
                case 13:
                    oA1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    arg1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) oA1).mEnterFadeDuration;
                    if (arg1 <= 0) { block = 15; continue; }
                case 14:
                    l7 = (long) arg1;
                    l2 = l2 + l7;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mEnterAnimationEnd = l2;
                case 15:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).initializeDrawableForDisplay(o0);
                    block = 17; continue;
                case 16:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable = o4;
                    arg1 = -1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurIndex = arg1;
                case 17:
                    l0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mEnterAnimationEnd;
                    arg1 = Long.compare(l0, l5);
                    i0 = 1;
                    if (arg1 != 0) { block = 19; continue; }
                case 18:
                    l1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mExitAnimationEnd;
                    arg1 = Long.compare(l1, l5);
                    if (arg1 == 0) { block = 23; continue; }
                case 19:
                    oA1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mAnimationRunnable;
                    if (oA1 != null) { block = 21; continue; }
                case 20:
                    oA1 = api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$1.$allocate();
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$1) oA1).$init(self);
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mAnimationRunnable = oA1;
                    block = 22; continue;
                case 21:
                    ((api.android.graphics.drawable.Drawable) self).unscheduleSelf(oA1);
                case 22:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).animate(i0);
                case 23:
                    ((api.android.graphics.drawable.Drawable) self).invalidateSelf();
                    return i0;
            }
        }
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mHasAlpha;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mAlpha;
                    if (i0 == arg1) { block = 6; continue; }
                case 2:
                    i0 = 1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mHasAlpha = i0;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mAlpha = arg1;
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    l1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mEnterAnimationEnd;
                    l3 = 0L;
                    i1 = Long.compare(l1, l3);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    ((api.android.graphics.drawable.Drawable) o0).setAlpha(arg1);
                    block = 6; continue;
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).animate(arg1);
                case 6:
                    return;
            }
        }
    }

    /** setAutoMirrored(Z)V */
    public static void setAutoMirrored(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mAutoMirrored;
                    if (i1 == arg1) { block = 3; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mAutoMirrored = arg1;
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    api.androidx.core.graphics.drawable.DrawableCompat.setAutoMirrored(o0, arg1);
                case 3:
                    return;
            }
        }
    }

    /** setColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setColorFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i1 = 1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mHasColorFilter = i1;
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mColorFilter;
                    if (o1 == arg1) { block = 3; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mColorFilter = arg1;
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.graphics.drawable.Drawable) o0).setColorFilter(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setConstantState(Landroidx/appcompat/graphics/drawable/DrawableContainerCompat$DrawableContainerState;)V */
    public static void setConstantState(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState = arg1;
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurIndex;
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).getChild(i0);
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable = arg1;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).initializeDrawableForDisplay(arg1);
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mLastDrawable = arg1;
                    return;
            }
        }
    }

    /** setCurrentIndex(I)V */
    public static void setCurrentIndex(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).selectDrawable(arg1);
        return;
    }

    /** setDither(Z)V */
    public static void setDither(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mDither;
                    if (i1 == arg1) { block = 3; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mDither = arg1;
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.android.graphics.drawable.Drawable) o0).setDither(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setEnterFadeDuration(I)V */
    public static void setEnterFadeDuration(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mEnterFadeDuration = arg1;
        return;
    }

    /** setExitFadeDuration(I)V */
    public static void setExitFadeDuration(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mExitFadeDuration = arg1;
        return;
    }

    /** setHotspot(FF)V */
    public static void setHotspot(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.setHotspot(o0, Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                case 2:
                    return;
            }
        }
    }

    /** setHotspotBounds(IIII)V */
    public static void setHotspotBounds(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mHotspotBounds;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init(arg1, arg2, arg3, arg4);
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mHotspotBounds = o0;
                    block = 3; continue;
                case 2:
                    ((api.android.graphics.Rect) o0).set(arg1, arg2, arg3, arg4);
                case 3:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    api.androidx.core.graphics.drawable.DrawableCompat.setHotspotBounds(o0, arg1, arg2, arg3, arg4);
                case 5:
                    return;
            }
        }
    }

    /** setTint(I)V */
    public static void setTint(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.android.content.res.ColorStateList.valueOf(arg1);
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).setTintList(oA1);
        return;
    }

    /** setTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i1 = 1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mHasTintList = i1;
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mTintList;
                    if (o1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mTintList = arg1;
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
                    i1 = 1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mHasTintMode = i1;
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mTintMode;
                    if (o1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).mTintMode = arg1;
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setVisible(ZZ)Z */
    public static int setVisible(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.drawable.Drawable) self).$parent$setVisible(arg1, arg2);
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mLastDrawable;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o1).setVisible(arg1, arg2);
                case 2:
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) o1).setVisible(arg1, arg2);
                case 4:
                    return i0;
            }
        }
    }

    /** unscheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V */
    public static void unscheduleDrawable(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mCurrDrawable;
                    if (arg1 != o0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    ((api.android.graphics.drawable.Drawable$Callback) arg1).unscheduleDrawable(self, arg2);
                case 3:
                    return;
            }
        }
    }

    /** updateDensity(Landroid/content/res/Resources;)V */
    public static void updateDensity(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat) self).mDrawableContainerState;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) o0).updateDensity(arg1);
        return;
    }
}
