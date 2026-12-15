package lowered.androidx.appcompat.widget;

/** AppCompatCheckedTextViewHelper.java (androidx.appcompat.widget.AppCompatCheckedTextViewHelper) */
public final class AppCompatCheckedTextViewHelper {
    /** Landroid/content/res/ColorStateList; */
    public Object mCheckMarkTintList;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object mCheckMarkTintMode;
    public boolean mHasCheckMarkTint;
    public boolean mHasCheckMarkTintMode;
    public boolean mSkipNextApply;
    /** Landroid/widget/CheckedTextView; */
    public Object mView;

    /** <init>(Landroid/widget/CheckedTextView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mCheckMarkTintList = o0;
        ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mCheckMarkTintMode = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mHasCheckMarkTint = i0;
        ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mHasCheckMarkTintMode = i0;
        ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mView = arg1;
        return;
    }

    /** applyCheckMarkTint()V */
    public static void applyCheckMarkTint(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mView;
                    o0 = api.androidx.core.widget.CheckedTextViewCompat.getCheckMarkDrawable(o0);
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mHasCheckMarkTint;
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mHasCheckMarkTintMode;
                    if (i1 == 0) { block = 10; continue; }
                case 3:
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(o0);
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    i1 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mHasCheckMarkTint;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mCheckMarkTintList;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, o1);
                case 5:
                    i1 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mHasCheckMarkTintMode;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mCheckMarkTintMode;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(o0, o1);
                case 7:
                    i1 = ((api.android.graphics.drawable.Drawable) o0).isStateful();
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mView;
                    o1 = ((api.android.view.View) o1).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) o0).setState(o1);
                case 9:
                    o1 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mView;
                    ((api.android.widget.CheckedTextView) o1).setCheckMarkDrawable(o0);
                case 10:
                    return;
            }
        }
    }

    /** getSupportCheckMarkTintList()Landroid/content/res/ColorStateList; */
    public static Object getSupportCheckMarkTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mCheckMarkTintList;
        return o0;
    }

    /** getSupportCheckMarkTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getSupportCheckMarkTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mCheckMarkTintMode;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mView;
                    o0 = ((api.android.view.View) o0).getContext();
                    o1 = api.androidx.appcompat.R$styleable.CheckedTextView;
                    i2 = 0;
                    o2 = null;
                    o0 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o0, arg1, o1, arg2, i2);
                    o3 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mView;
                    o4 = ((api.android.view.View) o3).getContext();
                    o5 = api.androidx.appcompat.R$styleable.CheckedTextView;
                    o7 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getWrappedTypeArray();
                    i9 = 0;
                    o9 = null;
                    o6 = arg1;
                    i8 = arg2;
                    api.androidx.core.view.ViewCompat.saveAttributeDataForStyleable(o3, o4, o5, o6, o7, i8, i9);
                case 1:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.CheckedTextView_checkMarkCompat;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                        if (iA1 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.CheckedTextView_checkMarkCompat;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getResourceId(iA1, i2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    if (iA1 == 0) { block = 7; continue; }
                case 4:
                    try {
                        oA2 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mView;
                        o1 = ((api.android.view.View) oA2).getContext();
                        arg1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o1, iA1);
                        ((api.android.widget.CheckedTextView) oA2).setCheckMarkDrawable(arg1);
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
                        iA1 = api.androidx.appcompat.R$styleable.CheckedTextView_android_checkMark;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                        if (iA1 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.CheckedTextView_android_checkMark;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getResourceId(iA1, i2);
                        if (iA1 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        oA2 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mView;
                        o1 = ((api.android.view.View) oA2).getContext();
                        arg1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o1, iA1);
                        ((api.android.widget.CheckedTextView) oA2).setCheckMarkDrawable(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.CheckedTextView_checkMarkTint;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                        if (iA1 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        arg1 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mView;
                        arg2 = api.androidx.appcompat.R$styleable.CheckedTextView_checkMarkTint;
                        oA2 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getColorStateList(arg2);
                        api.androidx.core.widget.CheckedTextViewCompat.setCheckMarkTintList(arg1, oA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        iA1 = api.androidx.appcompat.R$styleable.CheckedTextView_checkMarkTintMode;
                        iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                        if (iA1 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        arg1 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mView;
                        arg2 = api.androidx.appcompat.R$styleable.CheckedTextView_checkMarkTintMode;
                        i1 = -1;
                        arg2 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getInt(arg2, i1);
                        i1 = 0;
                        o1 = null;
                        oA2 = api.androidx.appcompat.widget.DrawableUtils.parseTintMode(arg2, o1);
                        api.androidx.core.widget.CheckedTextViewCompat.setCheckMarkTintMode(arg1, oA2);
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

    /** onSetCheckMarkDrawable()V */
    public static void onSetCheckMarkDrawable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mSkipNextApply;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mSkipNextApply = i0;
                    return;
                case 2:
                    i0 = 1;
                    ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mSkipNextApply = i0;
                    ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).applyCheckMarkTint();
                    return;
            }
        }
    }

    /** setSupportCheckMarkTintList(Landroid/content/res/ColorStateList;)V */
    public static void setSupportCheckMarkTintList(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mCheckMarkTintList = arg1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mHasCheckMarkTint = iA1;
        ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).applyCheckMarkTint();
        return;
    }

    /** setSupportCheckMarkTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setSupportCheckMarkTintMode(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mCheckMarkTintMode = arg1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).mHasCheckMarkTintMode = iA1;
        ((api.androidx.appcompat.widget.AppCompatCheckedTextViewHelper) self).applyCheckMarkTint();
        return;
    }
}
