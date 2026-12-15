package lowered.androidx.appcompat.widget;

/** AppCompatBackgroundHelper.java (androidx.appcompat.widget.AppCompatBackgroundHelper) */
public final class AppCompatBackgroundHelper {
    public int mBackgroundResId;
    /** Landroidx/appcompat/widget/TintInfo; */
    public Object mBackgroundTint;
    /** Landroidx/appcompat/widget/AppCompatDrawableManager; */
    public Object mDrawableManager;
    /** Landroidx/appcompat/widget/TintInfo; */
    public Object mInternalBackgroundTint;
    /** Landroidx/appcompat/widget/TintInfo; */
    public Object mTmpInfo;
    /** Landroid/view/View; */
    public Object mView;

    /** <init>(Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mBackgroundResId = i0;
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mView = arg1;
        arg1 = api.androidx.appcompat.widget.AppCompatDrawableManager.get();
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mDrawableManager = arg1;
        return;
    }

    /** applyFrameworkTintUsingColorFilter(Landroid/graphics/drawable/Drawable;)Z */
    public static int applyFrameworkTintUsingColorFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mTmpInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.TintInfo.$allocate();
                    ((api.androidx.appcompat.widget.TintInfo) o0).$init();
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mTmpInfo = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mTmpInfo;
                    ((api.androidx.appcompat.widget.TintInfo) o0).clear();
                    o1 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mView;
                    o1 = api.androidx.core.view.ViewCompat.getBackgroundTintList(o1);
                    i2 = 1;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.TintInfo) o0).mHasTintList = i2;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mTintList = o1;
                case 4:
                    o1 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mView;
                    o1 = api.androidx.core.view.ViewCompat.getBackgroundTintMode(o1);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.widget.TintInfo) o0).mHasTintMode = i2;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mTintMode = o1;
                case 6:
                    i1 = ((api.androidx.appcompat.widget.TintInfo) o0).mHasTintList;
                    if (i1 != 0) { block = 10; continue; }
                case 7:
                    i1 = ((api.androidx.appcompat.widget.TintInfo) o0).mHasTintMode;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 10:
                    o1 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mView;
                    o1 = ((api.android.view.View) o1).getDrawableState();
                    api.androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable(arg1, o0, o1);
                    return i2;
            }
        }
    }

    /** shouldApplyFrameworkTintUsingColorFilter()Z */
    public static int shouldApplyFrameworkTintUsingColorFilter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mInternalBackgroundTint;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** applySupportBackgroundTint()V */
    public static void applySupportBackgroundTint(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mView;
                    o0 = ((api.android.view.View) o0).getBackground();
                    if (o0 == null) { block = 8; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).shouldApplyFrameworkTintUsingColorFilter();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i1 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).applyFrameworkTintUsingColorFilter(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mBackgroundTint;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mView;
                    o2 = ((api.android.view.View) o2).getDrawableState();
                    api.androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable(o0, o1, o2);
                    block = 8; continue;
                case 6:
                    o1 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mInternalBackgroundTint;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mView;
                    o2 = ((api.android.view.View) o2).getDrawableState();
                    api.androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable(o0, o1, o2);
                case 8:
                    return;
            }
        }
    }

    /** getSupportBackgroundTintList()Landroid/content/res/ColorStateList; */
    public static Object getSupportBackgroundTintList(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mBackgroundTint;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.TintInfo) o0).mTintList;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getSupportBackgroundTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getSupportBackgroundTintMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mBackgroundTint;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.TintInfo) o0).mTintMode;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** loadFromAttributes(Landroid/util/AttributeSet;I)V */
    public static void loadFromAttributes(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, oA2 = null;
        int i1 = 0, i2 = 0, i6 = 0, i7 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mView;
                    o0 = ((api.android.view.View) o0).getContext();
                    o1 = api.androidx.appcompat.R$styleable.ViewBackgroundHelper;
                    i2 = 0;
                    o2 = null;
                    o0 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o0, arg1, o1, arg2, i2);
                    o1 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mView;
                    o2 = ((api.android.view.View) o1).getContext();
                    o3 = api.androidx.appcompat.R$styleable.ViewBackgroundHelper;
                    o5 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getWrappedTypeArray();
                    i7 = 0;
                    o7 = null;
                    o4 = arg1;
                    i6 = arg2;
                    api.androidx.core.view.ViewCompat.saveAttributeDataForStyleable(o1, o2, o3, o4, o5, i6, i7);
                case 1:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.ViewBackgroundHelper_android_background;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                        arg2 = -1;
                        if (iA1 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.ViewBackgroundHelper_android_background;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getResourceId(iA1, arg2);
                        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mBackgroundResId = iA1;
                        arg1 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mDrawableManager;
                        o1 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mView;
                        o1 = ((api.android.view.View) o1).getContext();
                        i2 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mBackgroundResId;
                        arg1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) arg1).getTintList(o1, i2);
                        if (arg1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).setInternalBackgroundTint(arg1);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.ViewBackgroundHelper_backgroundTint;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                        if (iA1 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        arg1 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mView;
                        i1 = api.androidx.appcompat.R$styleable.ViewBackgroundHelper_backgroundTint;
                        o1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getColorStateList(i1);
                        api.androidx.core.view.ViewCompat.setBackgroundTintList(arg1, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.ViewBackgroundHelper_backgroundTintMode;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                        if (iA1 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mView;
                        i1 = api.androidx.appcompat.R$styleable.ViewBackgroundHelper_backgroundTintMode;
                        arg2 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getInt(i1, arg2);
                        i1 = 0;
                        o1 = null;
                        oA2 = api.androidx.appcompat.widget.DrawableUtils.parseTintMode(arg2, o1);
                        api.androidx.core.view.ViewCompat.setBackgroundTintMode(arg1, oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    ((api.androidx.appcompat.widget.TintTypedArray) o0).recycle();
                    return;
                case 10:
                    ((api.androidx.appcompat.widget.TintTypedArray) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** onSetBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void onSetBackgroundDrawable(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = -1;
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mBackgroundResId = iA1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).setInternalBackgroundTint(arg1);
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).applySupportBackgroundTint();
        return;
    }

    /** onSetBackgroundResource(I)V */
    public static void onSetBackgroundResource(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mBackgroundResId = arg1;
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mDrawableManager;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mView;
                    o1 = ((api.android.view.View) o1).getContext();
                    oA1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) o0).getTintList(o1, arg1);
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).setInternalBackgroundTint(oA1);
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).applySupportBackgroundTint();
                    return;
            }
        }
    }

    /** setInternalBackgroundTint(Landroid/content/res/ColorStateList;)V */
    public static void setInternalBackgroundTint(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mInternalBackgroundTint;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.appcompat.widget.TintInfo.$allocate();
                    ((api.androidx.appcompat.widget.TintInfo) o0).$init();
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mInternalBackgroundTint = o0;
                case 3:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mInternalBackgroundTint;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mTintList = arg1;
                    iA1 = 1;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mHasTintList = iA1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mInternalBackgroundTint = arg1;
                case 5:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).applySupportBackgroundTint();
                    return;
            }
        }
    }

    /** setSupportBackgroundTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportBackgroundTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mBackgroundTint;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.TintInfo.$allocate();
                    ((api.androidx.appcompat.widget.TintInfo) o0).$init();
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mBackgroundTint = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mBackgroundTint;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mTintList = arg1;
                    iA1 = 1;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mHasTintList = iA1;
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).applySupportBackgroundTint();
                    return;
            }
        }
    }

    /** setSupportBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportBackgroundTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mBackgroundTint;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.TintInfo.$allocate();
                    ((api.androidx.appcompat.widget.TintInfo) o0).$init();
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mBackgroundTint = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).mBackgroundTint;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mTintMode = arg1;
                    iA1 = 1;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mHasTintMode = iA1;
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) self).applySupportBackgroundTint();
                    return;
            }
        }
    }
}
