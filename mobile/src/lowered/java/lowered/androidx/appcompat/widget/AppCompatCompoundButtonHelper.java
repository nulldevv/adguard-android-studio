package lowered.androidx.appcompat.widget;

/** AppCompatCompoundButtonHelper.java (androidx.appcompat.widget.AppCompatCompoundButtonHelper) */
public final class AppCompatCompoundButtonHelper {
    /** Landroid/content/res/ColorStateList; */
    public Object mButtonTintList;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object mButtonTintMode;
    public boolean mHasButtonTint;
    public boolean mHasButtonTintMode;
    public boolean mSkipNextApply;
    /** Landroid/widget/CompoundButton; */
    public Object mView;

    /** <init>(Landroid/widget/CompoundButton;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mButtonTintList = o0;
        ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mButtonTintMode = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mHasButtonTint = i0;
        ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mHasButtonTintMode = i0;
        ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mView = arg1;
        return;
    }

    /** applyButtonTint()V */
    public static void applyButtonTint(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mView;
                    o0 = api.androidx.core.widget.CompoundButtonCompat.getButtonDrawable(o0);
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mHasButtonTint;
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mHasButtonTintMode;
                    if (i1 == 0) { block = 10; continue; }
                case 3:
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(o0);
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    i1 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mHasButtonTint;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mButtonTintList;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, o1);
                case 5:
                    i1 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mHasButtonTintMode;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mButtonTintMode;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(o0, o1);
                case 7:
                    i1 = ((api.android.graphics.drawable.Drawable) o0).isStateful();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mView;
                    o1 = ((api.android.view.View) o1).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) o0).setState(o1);
                case 9:
                    o1 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mView;
                    ((api.android.widget.CompoundButton) o1).setButtonDrawable(o0);
                case 10:
                    return;
            }
        }
    }

    /** getSupportButtonTintList()Landroid/content/res/ColorStateList; */
    public static Object getSupportButtonTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mButtonTintList;
        return o0;
    }

    /** getSupportButtonTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getSupportButtonTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mButtonTintMode;
        return o0;
    }

    /** loadFromAttributes(Landroid/util/AttributeSet;I)V */
    public static void loadFromAttributes(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, oA2 = null;
        int i1 = 0, i2 = 0, i8 = 0, i9 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mView;
                    o0 = ((api.android.view.View) o0).getContext();
                    o1 = api.androidx.appcompat.R$styleable.CompoundButton;
                    i2 = 0;
                    o2 = null;
                    o0 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o0, arg1, o1, arg2, i2);
                    o3 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mView;
                    o4 = ((api.android.view.View) o3).getContext();
                    o5 = api.androidx.appcompat.R$styleable.CompoundButton;
                    o7 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getWrappedTypeArray();
                    i9 = 0;
                    o9 = null;
                    o6 = arg1;
                    i8 = arg2;
                    api.androidx.core.view.ViewCompat.saveAttributeDataForStyleable(o3, o4, o5, o6, o7, i8, i9);
                case 1:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.CompoundButton_buttonCompat;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                        if (iA1 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.CompoundButton_buttonCompat;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getResourceId(iA1, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    if (iA1 == 0) { block = 7; continue; }
                case 4:
                    try {
                        oA2 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mView;
                        o1 = ((api.android.view.View) oA2).getContext();
                        arg1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o1, iA1);
                        ((api.android.widget.CompoundButton) oA2).setButtonDrawable(arg1);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 10; continue;
                case 6:
                    arg1 = caughtError;
                    block = 15; continue;
                case 7:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.CompoundButton_android_button;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                        if (iA1 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.CompoundButton_android_button;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getResourceId(iA1, i2);
                        if (iA1 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        oA2 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mView;
                        o1 = ((api.android.view.View) oA2).getContext();
                        arg1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o1, iA1);
                        ((api.android.widget.CompoundButton) oA2).setButtonDrawable(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.CompoundButton_buttonTint;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                        if (iA1 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        arg1 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mView;
                        arg2 = api.androidx.appcompat.R$styleable.CompoundButton_buttonTint;
                        oA2 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getColorStateList(arg2);
                        api.androidx.core.widget.CompoundButtonCompat.setButtonTintList(arg1, oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.CompoundButton_buttonTintMode;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                        if (iA1 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        arg1 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mView;
                        arg2 = api.androidx.appcompat.R$styleable.CompoundButton_buttonTintMode;
                        i1 = -1;
                        arg2 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getInt(arg2, i1);
                        i1 = 0;
                        o1 = null;
                        oA2 = api.androidx.appcompat.widget.DrawableUtils.parseTintMode(arg2, o1);
                        api.androidx.core.widget.CompoundButtonCompat.setButtonTintMode(arg1, oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    ((api.androidx.appcompat.widget.TintTypedArray) o0).recycle();
                    return;
                case 15:
                    ((api.androidx.appcompat.widget.TintTypedArray) o0).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** onSetButtonDrawable()V */
    public static void onSetButtonDrawable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mSkipNextApply;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mSkipNextApply = i0;
                    return;
                case 2:
                    i0 = 1;
                    ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mSkipNextApply = i0;
                    ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).applyButtonTint();
                    return;
            }
        }
    }

    /** setSupportButtonTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportButtonTintList(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mButtonTintList = arg1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mHasButtonTint = iA1;
        ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).applyButtonTint();
        return;
    }

    /** setSupportButtonTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportButtonTintMode(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mButtonTintMode = arg1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).mHasButtonTintMode = iA1;
        ((api.androidx.appcompat.widget.AppCompatCompoundButtonHelper) self).applyButtonTint();
        return;
    }
}
