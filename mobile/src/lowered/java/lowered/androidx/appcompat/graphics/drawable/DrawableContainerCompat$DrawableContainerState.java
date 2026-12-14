package lowered.androidx.appcompat.graphics.drawable;

/** androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState */
public final class DrawableContainerCompat$DrawableContainerState {
    public boolean mAutoMirrored;
    public boolean mCanConstantState;
    public int mChangingConfigurations;
    public boolean mCheckedConstantSize;
    public boolean mCheckedConstantState;
    public boolean mCheckedOpacity;
    public boolean mCheckedPadding;
    public boolean mCheckedStateful;
    public int mChildrenChangingConfigurations;
    /** Landroid/graphics/ColorFilter; */
    public Object mColorFilter;
    public int mConstantHeight;
    public int mConstantMinimumHeight;
    public int mConstantMinimumWidth;
    /** Landroid/graphics/Rect; */
    public Object mConstantPadding;
    public boolean mConstantSize;
    public int mConstantWidth;
    public int mDensity;
    public boolean mDither;
    /** Landroid/util/SparseArray; */
    public Object mDrawableFutures;
    /** [Landroid/graphics/drawable/Drawable; */
    public Object[] mDrawables;
    public int mEnterFadeDuration;
    public int mExitFadeDuration;
    public boolean mHasColorFilter;
    public boolean mHasTintList;
    public boolean mHasTintMode;
    public int mLayoutDirection;
    public boolean mMutated;
    public int mNumChildren;
    public int mOpacity;
    /** Landroidx/appcompat/graphics/drawable/DrawableContainerCompat; */
    public Object mOwner;
    /** Landroid/content/res/Resources; */
    public Object mSourceRes;
    public boolean mStateful;
    /** Landroid/content/res/ColorStateList; */
    public Object mTintList;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object mTintMode;
    public boolean mVariablePadding;

    /** <init>(Landroidx/appcompat/graphics/drawable/DrawableContainerCompat$DrawableContainerState;Landroidx/appcompat/graphics/drawable/DrawableContainerCompat;Landroid/content/res/Resources;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.graphics.drawable.Drawable$ConstantState) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mVariablePadding = i0;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantSize = i0;
                    i1 = 1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDither = i1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mEnterFadeDuration = i0;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mExitFadeDuration = i0;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mOwner = arg2;
                    iA2 = 0;
                    arg2 = null;
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    o2 = arg3;
                    block = 5; continue;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mSourceRes;
                    block = 5; continue;
                case 4:
                    o2 = arg2;
                case 5:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mSourceRes = o2;
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mDensity;
                    block = 8; continue;
                case 7:
                    i2 = i0;
                case 8:
                    iA3 = api.androidx.appcompat.graphics.drawable.DrawableContainerCompat.resolveDensity(arg3, i2);
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDensity = iA3;
                    if (arg1 == null) { block = 30; continue; }
                case 9:
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mChangingConfigurations;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mChangingConfigurations = i2;
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mChildrenChangingConfigurations;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mChildrenChangingConfigurations = i2;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedConstantState = i1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCanConstantState = i1;
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mVariablePadding;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mVariablePadding = i2;
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mConstantSize;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantSize = i2;
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mDither;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDither = i2;
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mMutated;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mMutated = i2;
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mLayoutDirection;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mLayoutDirection = i2;
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mEnterFadeDuration;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mEnterFadeDuration = i2;
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mExitFadeDuration;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mExitFadeDuration = i2;
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mAutoMirrored;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mAutoMirrored = i2;
                    o2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mColorFilter;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mColorFilter = o2;
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mHasColorFilter;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mHasColorFilter = i2;
                    o2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mTintList;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mTintList = o2;
                    o2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mTintMode;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mTintMode = o2;
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mHasTintList;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mHasTintList = i2;
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mHasTintMode;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mHasTintMode = i2;
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mDensity;
                    if (i2 != iA3) { block = 16; continue; }
                case 10:
                    iA3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mCheckedPadding;
                    if (iA3 == 0) { block = 14; continue; }
                case 11:
                    arg3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mConstantPadding;
                    if (arg3 == null) { block = 13; continue; }
                case 12:
                    arg2 = api.android.graphics.Rect.$allocate();
                    arg3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mConstantPadding;
                    ((api.android.graphics.Rect) arg2).$init(arg3);
                case 13:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantPadding = arg2;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedPadding = i1;
                case 14:
                    iA2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mCheckedConstantSize;
                    if (iA2 == 0) { block = 16; continue; }
                case 15:
                    iA2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mConstantWidth;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantWidth = iA2;
                    iA2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mConstantHeight;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantHeight = iA2;
                    iA2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mConstantMinimumWidth;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantMinimumWidth = iA2;
                    iA2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mConstantMinimumHeight;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantMinimumHeight = iA2;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedConstantSize = i1;
                case 16:
                    iA2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mCheckedOpacity;
                    if (iA2 == 0) { block = 18; continue; }
                case 17:
                    iA2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mOpacity;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mOpacity = iA2;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedOpacity = i1;
                case 18:
                    iA2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mCheckedStateful;
                    if (iA2 == 0) { block = 20; continue; }
                case 19:
                    iA2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mStateful;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mStateful = iA2;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedStateful = i1;
                case 20:
                    arg2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mDrawables;
                    iA3 = java.lang.reflect.Array.getLength(arg2);
                    arg3 = new api.android.graphics.drawable.Drawable[iA3];
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables = arg3;
                    iA3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mNumChildren;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren = iA3;
                    arg1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) arg1).mDrawableFutures;
                    if (arg1 == null) { block = 22; continue; }
                case 21:
                    arg1 = ((api.android.util.SparseArray) arg1).$clone();
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawableFutures = arg1;
                    block = 23; continue;
                case 22:
                    arg1 = api.android.util.SparseArray.$allocate();
                    iA3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren;
                    ((api.android.util.SparseArray) arg1).$init(iA3);
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawableFutures = arg1;
                case 23:
                    iA1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren;
                case 24:
                    if (i0 >= iA1) { block = 31; continue; }
                case 25:
                    arg3 = ((Object[]) arg2)[i0];
                    if (arg3 == null) { block = 29; continue; }
                case 26:
                    arg3 = ((api.android.graphics.drawable.Drawable) arg3).getConstantState();
                    if (arg3 == null) { block = 28; continue; }
                case 27:
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawableFutures;
                    ((api.android.util.SparseArray) o1).put(i0, arg3);
                    block = 29; continue;
                case 28:
                    arg3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    o1 = ((Object[]) arg2)[i0];
                    ((Object[]) arg3)[i0] = o1;
                case 29:
                    i0 = i0 + 1;
                    block = 24; continue;
                case 30:
                    iA1 = 10;
                    arg1 = new api.android.graphics.drawable.Drawable[iA1];
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables = arg1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren = i0;
                case 31:
                    return;
            }
        }
    }

    /** createAllFutures()V */
    public static void createAllFutures(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawableFutures;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.android.util.SparseArray) o0).size();
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 4; continue; }
                case 3:
                    o2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawableFutures;
                    i2 = ((api.android.util.SparseArray) o2).keyAt(i1);
                    o3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawableFutures;
                    o3 = ((api.android.util.SparseArray) o3).valueAt(i1);
                    o3 = bridge.Runtime.cast(o3, api.android.graphics.drawable.Drawable$ConstantState.class);
                    o4 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    o5 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mSourceRes;
                    o3 = ((api.android.graphics.drawable.Drawable$ConstantState) o3).newDrawable(o5);
                    o3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).prepareDrawable(o3);
                    ((Object[]) o4)[i2] = o3;
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawableFutures = o0;
                case 5:
                    return;
            }
        }
    }

    /** prepareDrawable(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable; */
    public static Object prepareDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mLayoutDirection;
        api.androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(arg1, i0);
        arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mOwner;
        ((api.android.graphics.drawable.Drawable) arg1).setCallback(o0);
        return arg1;
    }

    /** addChild(Landroid/graphics/drawable/Drawable;)I */
    public static int addChild(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren;
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    i1 = i0 + 10;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).growArray(i0, i1);
                case 2:
                    ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    ((api.android.graphics.drawable.Drawable) arg1).setVisible(i1, i2);
                    o3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mOwner;
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(o3);
                    o3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    ((Object[]) o3)[i0] = arg1;
                    i3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren;
                    i3 = i3 + i2;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren = i3;
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mChildrenChangingConfigurations;
                    iA1 = ((api.android.graphics.drawable.Drawable) arg1).getChangingConfigurations();
                    iA1 = iA1 | i2;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mChildrenChangingConfigurations = iA1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).invalidateCache();
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantPadding = arg1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedPadding = i1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedConstantSize = i1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedConstantState = i1;
                    return i0;
            }
        }
    }

    /** applyTheme(Landroid/content/res/Resources$Theme;)V */
    public static void applyTheme(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).createAllFutures();
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren;
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i0) { block = 7; continue; }
                case 3:
                    o3 = ((Object[]) o1)[i2];
                    if (o3 == null) { block = 6; continue; }
                case 4:
                    i3 = api.androidx.core.graphics.drawable.DrawableCompat.canApplyTheme(o3);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = ((Object[]) o1)[i2];
                    api.androidx.core.graphics.drawable.DrawableCompat.applyTheme(o3, arg1);
                    i3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mChildrenChangingConfigurations;
                    o4 = ((Object[]) o1)[i2];
                    i4 = ((api.android.graphics.drawable.Drawable) o4).getChangingConfigurations();
                    i3 = i3 | i4;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mChildrenChangingConfigurations = i3;
                case 6:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 7:
                    arg1 = api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$Api21Impl.getResources(arg1);
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).updateDensity(arg1);
                case 8:
                    return;
            }
        }
    }

    /** canApplyTheme()Z */
    public static int canApplyTheme(Object self) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren;
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i0) { block = 9; continue; }
                case 2:
                    o4 = ((Object[]) o1)[i3];
                    i5 = 1;
                    if (o4 == null) { block = 5; continue; }
                case 3:
                    i4 = api.androidx.core.graphics.drawable.DrawableCompat.canApplyTheme(o4);
                    if (i4 == 0) { block = 8; continue; }
                case 4:
                    return i5;
                case 5:
                    o4 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawableFutures;
                    o4 = ((api.android.util.SparseArray) o4).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.android.graphics.drawable.Drawable$ConstantState.class);
                    if (o4 == null) { block = 8; continue; }
                case 6:
                    i4 = api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$Api21Impl.canApplyTheme(o4);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    return i5;
                case 8:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 9:
                    return i2;
            }
        }
    }

    /** canConstantState()Z */
    public static int canConstantState(Object self) throws Throwable {
        Object o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedConstantState;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCanConstantState;
                    return i0;
                case 2:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).createAllFutures();
                    i0 = 1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedConstantState = i0;
                    i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren;
                    o2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 3:
                    if (i4 >= i1) { block = 7; continue; }
                case 4:
                    o5 = ((Object[]) o2)[i4];
                    o5 = ((api.android.graphics.drawable.Drawable) o5).getConstantState();
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCanConstantState = i3;
                    return i3;
                case 6:
                    i4 = i4 + 1;
                    block = 3; continue;
                case 7:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCanConstantState = i0;
                    return i0;
            }
        }
    }

    /** clearMutated()V */
    public static void clearMutated(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mMutated = i0;
        return;
    }

    /** computeConstantSize()V */
    public static void computeConstantSize(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedConstantSize = i0;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).createAllFutures();
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren;
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    i2 = -1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantHeight = i2;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantWidth = i2;
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantMinimumHeight = i2;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantMinimumWidth = i2;
                case 1:
                    if (i2 >= i0) { block = 11; continue; }
                case 2:
                    o3 = ((Object[]) o1)[i2];
                    i4 = ((api.android.graphics.drawable.Drawable) o3).getIntrinsicWidth();
                    i5 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantWidth;
                    if (i4 <= i5) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantWidth = i4;
                case 4:
                    i4 = ((api.android.graphics.drawable.Drawable) o3).getIntrinsicHeight();
                    i5 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantHeight;
                    if (i4 <= i5) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantHeight = i4;
                case 6:
                    i4 = ((api.android.graphics.drawable.Drawable) o3).getMinimumWidth();
                    i5 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantMinimumWidth;
                    if (i4 <= i5) { block = 8; continue; }
                case 7:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantMinimumWidth = i4;
                case 8:
                    i3 = ((api.android.graphics.drawable.Drawable) o3).getMinimumHeight();
                    i4 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantMinimumHeight;
                    if (i3 <= i4) { block = 10; continue; }
                case 9:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantMinimumHeight = i3;
                case 10:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 11:
                    return;
            }
        }
    }

    /** getCapacity()I */
    public static int getCapacity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
        i0 = java.lang.reflect.Array.getLength(o0);
        return i0;
    }

    /** getChangingConfigurations()I */
    public static int getChangingConfigurations(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mChangingConfigurations;
        i1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mChildrenChangingConfigurations;
        i0 = i0 | i1;
        return i0;
    }

    /** getChild(I)Landroid/graphics/drawable/Drawable; */
    public static Object getChild(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    o0 = ((Object[]) o0)[arg1];
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawableFutures;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    i0 = ((api.android.util.SparseArray) o0).indexOfKey(arg1);
                    if (i0 < 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawableFutures;
                    o2 = ((api.android.util.SparseArray) o2).valueAt(i0);
                    o2 = bridge.Runtime.cast(o2, api.android.graphics.drawable.Drawable$ConstantState.class);
                    o3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mSourceRes;
                    o2 = ((api.android.graphics.drawable.Drawable$ConstantState) o2).newDrawable(o3);
                    o2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).prepareDrawable(o2);
                    o3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    ((Object[]) o3)[arg1] = o2;
                    oA1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawableFutures;
                    ((api.android.util.SparseArray) oA1).removeAt(i0);
                    oA1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawableFutures;
                    arg1 = ((api.android.util.SparseArray) oA1).size();
                    if (arg1 != 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawableFutures = o1;
                case 6:
                    return o2;
                case 7:
                    return o1;
            }
        }
    }

    /** getChildCount()I */
    public static int getChildCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren;
        return i0;
    }

    /** getConstantHeight()I */
    public static int getConstantHeight(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedConstantSize;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).computeConstantSize();
                case 2:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantHeight;
                    return i0;
            }
        }
    }

    /** getConstantMinimumHeight()I */
    public static int getConstantMinimumHeight(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedConstantSize;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).computeConstantSize();
                case 2:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantMinimumHeight;
                    return i0;
            }
        }
    }

    /** getConstantMinimumWidth()I */
    public static int getConstantMinimumWidth(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedConstantSize;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).computeConstantSize();
                case 2:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantMinimumWidth;
                    return i0;
            }
        }
    }

    /** getConstantPadding()Landroid/graphics/Rect; */
    public static Object getConstantPadding(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mVariablePadding;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantPadding;
                    if (o0 != null) { block = 20; continue; }
                case 3:
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedPadding;
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    block = 20; continue;
                case 5:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).createAllFutures();
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    i2 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren;
                    o3 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    i4 = 0;
                    o4 = null;
                    i5 = i4;
                case 6:
                    if (i5 >= i2) { block = 19; continue; }
                case 7:
                    o6 = ((Object[]) o3)[i5];
                    i6 = ((api.android.graphics.drawable.Drawable) o6).getPadding(o0);
                    if (i6 == 0) { block = 18; continue; }
                case 8:
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    o1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o1).$init(i4, i4, i4, i4);
                case 10:
                    i6 = ((api.android.graphics.Rect) o0).left;
                    i7 = ((api.android.graphics.Rect) o1).left;
                    if (i6 <= i7) { block = 12; continue; }
                case 11:
                    ((api.android.graphics.Rect) o1).left = i6;
                case 12:
                    i6 = ((api.android.graphics.Rect) o0).top;
                    i7 = ((api.android.graphics.Rect) o1).top;
                    if (i6 <= i7) { block = 14; continue; }
                case 13:
                    ((api.android.graphics.Rect) o1).top = i6;
                case 14:
                    i6 = ((api.android.graphics.Rect) o0).right;
                    i7 = ((api.android.graphics.Rect) o1).right;
                    if (i6 <= i7) { block = 16; continue; }
                case 15:
                    ((api.android.graphics.Rect) o1).right = i6;
                case 16:
                    i6 = ((api.android.graphics.Rect) o0).bottom;
                    i7 = ((api.android.graphics.Rect) o1).bottom;
                    if (i6 <= i7) { block = 18; continue; }
                case 17:
                    ((api.android.graphics.Rect) o1).bottom = i6;
                case 18:
                    i5 = i5 + 1;
                    block = 6; continue;
                case 19:
                    i0 = 1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedPadding = i0;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantPadding = o1;
                    return o1;
                case 20:
                    return o0;
            }
        }
    }

    /** getConstantWidth()I */
    public static int getConstantWidth(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedConstantSize;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).computeConstantSize();
                case 2:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantWidth;
                    return i0;
            }
        }
    }

    /** getEnterFadeDuration()I */
    public static int getEnterFadeDuration(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mEnterFadeDuration;
        return i0;
    }

    /** getExitFadeDuration()I */
    public static int getExitFadeDuration(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mExitFadeDuration;
        return i0;
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        Object o1 = null, o2 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedOpacity;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mOpacity;
                    return i0;
                case 2:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).createAllFutures();
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren;
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    i2 = 0;
                    o2 = null;
                    o2 = ((Object[]) o1)[i2];
                    i2 = ((api.android.graphics.drawable.Drawable) o2).getOpacity();
                    block = 5; continue;
                case 4:
                    i2 = -2;
                case 5:
                    i3 = 1;
                    i4 = i3;
                case 6:
                    if (i4 >= i0) { block = 8; continue; }
                case 7:
                    o5 = ((Object[]) o1)[i4];
                    i5 = ((api.android.graphics.drawable.Drawable) o5).getOpacity();
                    i2 = api.android.graphics.drawable.Drawable.resolveOpacity(i2, i5);
                    i4 = i4 + 1;
                    block = 6; continue;
                case 8:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mOpacity = i2;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedOpacity = i3;
                    return i2;
            }
        }
    }

    /** growArray(II)V */
    public static void growArray(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = new api.android.graphics.drawable.Drawable[arg2];
                    o0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    api.java.lang.System.arraycopy(o0, i1, oA2, i1, arg1);
                case 2:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables = oA2;
                    return;
            }
        }
    }

    /** invalidateCache()V */
    public static void invalidateCache(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedOpacity = i0;
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedStateful = i0;
        return;
    }

    /** isConstantSize()Z */
    public static int isConstantSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantSize;
        return i0;
    }

    /** isStateful()Z */
    public static int isStateful(Object self) throws Throwable {
        Object o1 = null, o2 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedStateful;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mStateful;
                    return i0;
                case 2:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).createAllFutures();
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren;
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    i4 = 1;
                    if (i3 >= i0) { block = 7; continue; }
                case 4:
                    o5 = ((Object[]) o1)[i3];
                    i5 = ((api.android.graphics.drawable.Drawable) o5).isStateful();
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    i2 = i4;
                    block = 7; continue;
                case 6:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 7:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mStateful = i2;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedStateful = i4;
                    return i2;
            }
        }
    }

    /** mutate()V */
    public static void mutate(Object self) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren;
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) o1)[i2];
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) o3).mutate();
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i0 = 1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mMutated = i0;
                    return;
            }
        }
    }

    /** setConstantSize(Z)V */
    public static void setConstantSize(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mConstantSize = arg1;
        return;
    }

    /** setEnterFadeDuration(I)V */
    public static void setEnterFadeDuration(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mEnterFadeDuration = arg1;
        return;
    }

    /** setExitFadeDuration(I)V */
    public static void setExitFadeDuration(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mExitFadeDuration = arg1;
        return;
    }

    /** setLayoutDirection(II)Z */
    public static int setLayoutDirection(Object self, int arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mNumChildren;
                    o1 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDrawables;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i2 >= i0) { block = 6; continue; }
                case 2:
                    o4 = ((Object[]) o1)[i2];
                    if (o4 == null) { block = 5; continue; }
                case 3:
                    i4 = api.androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(o4, arg1);
                    if (i2 != arg2) { block = 5; continue; }
                case 4:
                    i3 = i4;
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mLayoutDirection = arg1;
                    return i3;
            }
        }
    }

    /** setVariablePadding(Z)V */
    public static void setVariablePadding(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mVariablePadding = arg1;
        return;
    }

    /** updateDensity(Landroid/content/res/Resources;)V */
    public static void updateDensity(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mSourceRes = arg1;
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDensity;
                    iA1 = api.androidx.appcompat.graphics.drawable.DrawableContainerCompat.resolveDensity(arg1, i0);
                    i0 = ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDensity;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mDensity = iA1;
                    if (i0 == iA1) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedConstantSize = iA1;
                    ((api.androidx.appcompat.graphics.drawable.DrawableContainerCompat$DrawableContainerState) self).mCheckedPadding = iA1;
                case 3:
                    return;
            }
        }
    }
}
