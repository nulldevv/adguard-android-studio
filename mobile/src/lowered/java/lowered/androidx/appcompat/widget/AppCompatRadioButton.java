package lowered.androidx.appcompat.widget;

/** AppCompatRadioButton.java (androidx.appcompat.widget.AppCompatRadioButton) */
public final class AppCompatRadioButton {
    /** Landroidx/appcompat/widget/AppCompatEmojiTextHelper; */
    public Object mAppCompatEmojiTextHelper;
    /** Landroidx/appcompat/widget/AppCompatBackgroundHelper; */
    public Object mBackgroundTintHelper;
    /** Landroidx/appcompat/widget/AppCompatCompoundButtonHelper; */
    public Object mCompoundButtonHelper;
    /** Landroidx/appcompat/widget/AppCompatTextHelper; */
    public Object mTextHelper;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatRadioButton) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.radioButtonStyle;
        ((api.androidx.appcompat.widget.AppCompatRadioButton) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        arg1 = api.androidx.appcompat.widget.TintContextWrapper.wrap(arg1);
        ((api.android.widget.RadioButton) self).$init(arg1, arg2, arg3);
        arg1 = ((api.android.view.View) self).getContext();
        api.androidx.appcompat.widget.ThemeUtils.checkAppCompatTheme(self, arg1);
        arg1 = api.androidx.appcompat.widget.AppCompatCompoundButtonHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mCompoundButtonHelper = arg1;
        ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) arg1).loadFromAttributes(arg2, arg3);
        arg1 = api.androidx.appcompat.widget.AppCompatBackgroundHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mBackgroundTintHelper = arg1;
        ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) arg1).loadFromAttributes(arg2, arg3);
        arg1 = api.androidx.appcompat.widget.AppCompatTextHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).$init(self);
        ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mTextHelper = arg1;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).loadFromAttributes(arg2, arg3);
        arg1 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).getEmojiTextViewHelper();
        ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) arg1).loadFromAttributes(arg2, arg3);
        return;
    }

    /** getEmojiTextViewHelper()Landroidx/appcompat/widget/AppCompatEmojiTextHelper; */
    public static Object getEmojiTextViewHelper(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mAppCompatEmojiTextHelper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.AppCompatEmojiTextHelper.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).$init(self);
                    ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mAppCompatEmojiTextHelper = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mAppCompatEmojiTextHelper;
                    return o0;
            }
        }
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$drawableStateChanged();
                    o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).applySupportBackgroundTint();
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mTextHelper;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).applyCompoundDrawablesTints();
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mBackgroundTintHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mBackgroundTintHelper;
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

    /** getSupportButtonTintList()Landroid/content/res/ColorStateList; */
    public static Object getSupportButtonTintList(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mCompoundButtonHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) o0).getSupportButtonTintList();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getSupportButtonTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getSupportButtonTintMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mCompoundButtonHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) o0).getSupportButtonTintMode();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** getSupportCompoundDrawablesTintList()Landroid/content/res/ColorStateList; */
    public static Object getSupportCompoundDrawablesTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mTextHelper;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).getCompoundDrawableTintList();
        return o0;
    }

    /** getSupportCompoundDrawablesTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getSupportCompoundDrawablesTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mTextHelper;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).getCompoundDrawableTintMode();
        return o0;
    }

    /** isEmojiCompatEnabled()Z */
    public static int isEmojiCompatEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).getEmojiTextViewHelper();
        i0 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).isEnabled();
        return i0;
    }

    /** setAllCaps(Z)V */
    public static void setAllCaps(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.android.widget.TextView) self).$parent$setAllCaps(arg1);
        o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).getEmojiTextViewHelper();
        ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).setAllCaps(arg1);
        return;
    }

    /** setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$setBackgroundDrawable(arg1);
                    o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mBackgroundTintHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).onSetBackgroundResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setButtonDrawable(I)V */
    public static void setButtonDrawable(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.androidx.appcompat.widget.AppCompatRadioButton) self).setButtonDrawable(oA1);
        return;
    }

    /** setButtonDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setButtonDrawable$2(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.CompoundButton) self).$parent$setButtonDrawable(arg1);
                    arg1 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mCompoundButtonHelper;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) arg1).onSetButtonDrawable();
                case 2:
                    return;
            }
        }
    }

    /** setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V */
    public static void setCompoundDrawables(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) self).$parent$setCompoundDrawables(arg1, arg2, arg3, arg4);
                    arg1 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mTextHelper;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).onSetCompoundDrawables();
                case 2:
                    return;
            }
        }
    }

    /** setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V */
    public static void setCompoundDrawablesRelative(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.TextView) self).$parent$setCompoundDrawablesRelative(arg1, arg2, arg3, arg4);
                    arg1 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mTextHelper;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).onSetCompoundDrawables();
                case 2:
                    return;
            }
        }
    }

    /** setEmojiCompatEnabled(Z)V */
    public static void setEmojiCompatEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).getEmojiTextViewHelper();
        ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).setEnabled(arg1);
        return;
    }

    /** setFilters([Landroid/text/InputFilter;)V */
    public static void setFilters(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).getEmojiTextViewHelper();
        arg1 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).getFilters(arg1);
        ((api.android.widget.TextView) self).$parent$setFilters(arg1);
        return;
    }

    /** setSupportBackgroundTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportBackgroundTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mBackgroundTintHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).setSupportBackgroundTintMode(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSupportButtonTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportButtonTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mCompoundButtonHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) o0).setSupportButtonTintList(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSupportButtonTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportButtonTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mCompoundButtonHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) o0).setSupportButtonTintMode(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setSupportCompoundDrawablesTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportCompoundDrawablesTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setCompoundDrawableTintList(arg1);
        arg1 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).applyCompoundDrawablesTints();
        return;
    }

    /** setSupportCompoundDrawablesTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportCompoundDrawablesTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setCompoundDrawableTintMode(arg1);
        arg1 = ((api.androidx.appcompat.widget.AppCompatRadioButton) self).mTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) arg1).applyCompoundDrawablesTints();
        return;
    }
}
