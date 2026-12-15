package lowered.androidx.appcompat.widget;

/** AppCompatImageButton.java (androidx.appcompat.widget.AppCompatImageButton) */
public final class AppCompatImageButton {
    /** Landroidx/appcompat/widget/AppCompatBackgroundHelper; */
    public Object mBackgroundTintHelper;
    public boolean mHasLevel;
    /** Landroidx/appcompat/widget/AppCompatImageHelper; */
    public Object mImageHelper;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatImageButton) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.imageButtonStyle;
        ((api.androidx.appcompat.widget.AppCompatImageButton) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        arg1 = api.androidx.appcompat.widget.TintContextWrapper.wrap(arg1);
        ((api.android.widget.ImageButton) self).$init(arg1, arg2, arg3);
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.widget.AppCompatImageButton) self).mHasLevel = iA1;
        arg1 = ((api.android.view.View) self).getContext();
        api.androidx.appcompat.widget.ThemeUtils.checkAppCompatTheme(self, arg1);
        arg1 = api.androidx.appcompat.widget.AppCompatBackgroundHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatImageButton) self).mBackgroundTintHelper = arg1;
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) arg1).loadFromAttributes(arg2, arg3);
        arg1 = api.androidx.appcompat.widget.AppCompatImageHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatImageHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatImageButton) self).mImageHelper = arg1;
        ((api.androidx.appcompat.widget.AppCompatImageHelper) arg1).loadFromAttributes(arg2, arg3);
        return;
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$drawableStateChanged();
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).applySupportBackgroundTint();
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mImageHelper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) o0).applySupportImageTint();
                case 4:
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).getSupportBackgroundTintList();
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).getSupportBackgroundTintMode();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mImageHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) o0).getSupportImageTintList();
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mImageHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) o0).getSupportImageTintMode();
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mImageHelper;
                    i0 = ((api.androidx.appcompat.widget.AppCompatImageHelper) o0).hasOverlappingRendering();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) self).$parent$hasOverlappingRendering();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setBackgroundDrawable(arg1);
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).onSetBackgroundDrawable(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setBackgroundResource(I)V */
    public static void setBackgroundResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setBackgroundResource(arg1);
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).onSetBackgroundResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setImageBitmap(Landroid/graphics/Bitmap;)V */
    public static void setImageBitmap(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.ImageView) self).$parent$setImageBitmap(arg1);
                    arg1 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mImageHelper;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) arg1).applySupportImageTint();
                case 2:
                    return;
            }
        }
    }

    /** setImageDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setImageDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mImageHelper;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    i1 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mHasLevel;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) o0).obtainLevelFromDrawable(arg1);
                case 4:
                    ((api.android.widget.ImageView) self).$parent$setImageDrawable(arg1);
                    arg1 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mImageHelper;
                    if (arg1 == null) { block = 7; continue; }
                case 5:
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) arg1).applySupportImageTint();
                    iA1 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mHasLevel;
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mImageHelper;
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) arg1).applyImageLevel();
                case 7:
                    return;
            }
        }
    }

    /** setImageLevel(I)V */
    public static void setImageLevel(Object self, int arg1) throws Throwable {
        ((api.android.widget.ImageView) self).$parent$setImageLevel(arg1);
        arg1 = 1;
        ((api.androidx.appcompat.widget.AppCompatImageButton) self).mHasLevel = arg1;
        return;
    }

    /** setImageResource(I)V */
    public static void setImageResource(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mImageHelper;
        ((api.androidx.appcompat.widget.AppCompatImageHelper) o0).setImageResource(arg1);
        return;
    }

    /** setImageURI(Landroid/net/Uri;)V */
    public static void setImageURI(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.ImageView) self).$parent$setImageURI(arg1);
                    arg1 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mImageHelper;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) arg1).applySupportImageTint();
                case 2:
                    return;
            }
        }
    }

    /** setSupportBackgroundTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportBackgroundTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).setSupportBackgroundTintList(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSupportBackgroundTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportBackgroundTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).setSupportBackgroundTintMode(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSupportImageTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportImageTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mImageHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) o0).setSupportImageTintList(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSupportImageTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportImageTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatImageButton) self).mImageHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatImageHelper) o0).setSupportImageTintMode(arg1);
                case 2:
                    return;
            }
        }
    }
}
