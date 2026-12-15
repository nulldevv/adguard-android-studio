package lowered.androidx.appcompat.widget;

/** AppCompatImageHelper.java (androidx.appcompat.widget.AppCompatImageHelper) */
public final class AppCompatImageHelper {
    /** Landroidx/appcompat/widget/TintInfo; */
    public Object mImageTint;
    /** Landroidx/appcompat/widget/TintInfo; */
    public Object mInternalImageTint;
    public int mLevel;
    /** Landroidx/appcompat/widget/TintInfo; */
    public Object mTmpInfo;
    /** Landroid/widget/ImageView; */
    public Object mView;

    /** <init>(Landroid/widget/ImageView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mLevel = i0;
        ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView = arg1;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mTmpInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.TintInfo.$allocate();
                    ((api.androidx.appcompat.widget.TintInfo) o0).$init();
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mTmpInfo = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mTmpInfo;
                    ((api.androidx.appcompat.widget.TintInfo) o0).clear();
                    o1 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                    o1 = api.androidx.core.widget.ImageViewCompat.getImageTintList(o1);
                    i2 = 1;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.TintInfo) o0).mHasTintList = i2;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mTintList = o1;
                case 4:
                    o1 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                    o1 = api.androidx.core.widget.ImageViewCompat.getImageTintMode(o1);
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
                    o1 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mInternalImageTint;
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

    /** applyImageLevel()V */
    public static void applyImageLevel(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                    o0 = ((api.android.widget.ImageView) o0).getDrawable();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                    o0 = ((api.android.widget.ImageView) o0).getDrawable();
                    i1 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mLevel;
                    ((api.android.graphics.drawable.Drawable) o0).setLevel(i1);
                case 2:
                    return;
            }
        }
    }

    /** applySupportImageTint()V */
    public static void applySupportImageTint(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                    o0 = ((api.android.widget.ImageView) o0).getDrawable();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.appcompat.widget.DrawableUtils.fixDrawable(o0);
                case 2:
                    if (o0 == null) { block = 10; continue; }
                case 3:
                    i1 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).shouldApplyFrameworkTintUsingColorFilter();
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    i1 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).applyFrameworkTintUsingColorFilter(o0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o1 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mImageTint;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o2 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                    o2 = ((api.android.view.View) o2).getDrawableState();
                    api.androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable(o0, o1, o2);
                    block = 10; continue;
                case 8:
                    o1 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mInternalImageTint;
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                    o2 = ((api.android.view.View) o2).getDrawableState();
                    api.androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable(o0, o1, o2);
                case 10:
                    return;
            }
        }
    }

    /** getSupportImageTintList()Landroid/content/res/ColorStateList; */
    public static Object getSupportImageTintList(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mImageTint;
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

    /** getSupportImageTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getSupportImageTintMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mImageTint;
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

    /** hasOverlappingRendering()Z */
    public static int hasOverlappingRendering(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                    o0 = ((api.android.view.View) o0).getBackground();
                    i0 = (o0 instanceof api.android.graphics.drawable.RippleDrawable ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = 1;
                    return i0;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                    o0 = ((api.android.view.View) o0).getContext();
                    o1 = api.androidx.appcompat.R$styleable.AppCompatImageView;
                    i2 = 0;
                    o2 = null;
                    o0 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o0, arg1, o1, arg2, i2);
                    o1 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                    o2 = ((api.android.view.View) o1).getContext();
                    o3 = api.androidx.appcompat.R$styleable.AppCompatImageView;
                    o5 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getWrappedTypeArray();
                    i7 = 0;
                    o7 = null;
                    o4 = arg1;
                    i6 = arg2;
                    api.androidx.core.view.ViewCompat.saveAttributeDataForStyleable(o1, o2, o3, o4, o5, i6, i7);
                case 1:
                    try {
                        arg1 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                        arg1 = ((api.android.widget.ImageView) arg1).getDrawable();
                        arg2 = -1;
                        if (arg1 != null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i1 = api.androidx.appcompat.R$styleable.AppCompatImageView_srcCompat;
                        i1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getResourceId(i1, arg2);
                        if (i1 == arg2) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        arg1 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                        arg1 = ((api.android.view.View) arg1).getContext();
                        arg1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(arg1, i1);
                        if (arg1 == null) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                        ((api.android.widget.ImageView) o1).setImageDrawable(arg1);
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        if (arg1 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        api.androidx.appcompat.widget.DrawableUtils.fixDrawable(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.AppCompatImageView_tint;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                        if (iA1 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        arg1 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                        i1 = api.androidx.appcompat.R$styleable.AppCompatImageView_tint;
                        o1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getColorStateList(i1);
                        api.androidx.core.widget.ImageViewCompat.setImageTintList(arg1, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.AppCompatImageView_tintMode;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                        if (iA1 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        arg1 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                        i1 = api.androidx.appcompat.R$styleable.AppCompatImageView_tintMode;
                        arg2 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getInt(i1, arg2);
                        i1 = 0;
                        o1 = null;
                        oA2 = api.androidx.appcompat.widget.DrawableUtils.parseTintMode(arg2, o1);
                        api.androidx.core.widget.ImageViewCompat.setImageTintMode(arg1, oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    ((api.androidx.appcompat.widget.TintTypedArray) o0).recycle();
                    return;
                case 13:
                    ((api.androidx.appcompat.widget.TintTypedArray) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** obtainLevelFromDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void obtainLevelFromDrawable(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.android.graphics.drawable.Drawable) arg1).getLevel();
        ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mLevel = iA1;
        return;
    }

    /** setImageResource(I)V */
    public static void setImageResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                    o0 = ((api.android.view.View) o0).getContext();
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
                    if (oA1 == null) { block = 3; continue; }
                case 2:
                    api.androidx.appcompat.widget.DrawableUtils.fixDrawable(oA1);
                case 3:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                    ((api.android.widget.ImageView) o0).setImageDrawable(oA1);
                    block = 5; continue;
                case 4:
                    oA1 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mView;
                    i0 = 0;
                    o0 = null;
                    ((api.android.widget.ImageView) oA1).setImageDrawable(o0);
                case 5:
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) self).applySupportImageTint();
                    return;
            }
        }
    }

    /** setInternalImageTint(Landroid/content/res/ColorStateList;)V */
    public static void setInternalImageTint(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mInternalImageTint;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.appcompat.widget.TintInfo.$allocate();
                    ((api.androidx.appcompat.widget.TintInfo) o0).$init();
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mInternalImageTint = o0;
                case 3:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mInternalImageTint;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mTintList = arg1;
                    iA1 = 1;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mHasTintList = iA1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mInternalImageTint = arg1;
                case 5:
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) self).applySupportImageTint();
                    return;
            }
        }
    }

    /** setSupportImageTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportImageTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mImageTint;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.TintInfo.$allocate();
                    ((api.androidx.appcompat.widget.TintInfo) o0).$init();
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mImageTint = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mImageTint;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mTintList = arg1;
                    iA1 = 1;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mHasTintList = iA1;
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) self).applySupportImageTint();
                    return;
            }
        }
    }

    /** setSupportImageTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportImageTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mImageTint;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.TintInfo.$allocate();
                    ((api.androidx.appcompat.widget.TintInfo) o0).$init();
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mImageTint = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) self).mImageTint;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mTintMode = arg1;
                    iA1 = 1;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mHasTintMode = iA1;
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) self).applySupportImageTint();
                    return;
            }
        }
    }
}
