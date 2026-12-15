package lowered.androidx.appcompat.widget;

/** AppCompatTextHelper.java (androidx.appcompat.widget.AppCompatTextHelper) */
public final class AppCompatTextHelper {
    public static final int MONOSPACE = 3;
    public static final int SANS = 1;
    public static final int SERIF = 2;
    public static final int TEXT_FONT_WEIGHT_UNSPECIFIED = -1;
    public boolean mAsyncFontPending;
    /** Landroidx/appcompat/widget/AppCompatTextViewAutoSizeHelper; */
    public Object mAutoSizeTextHelper;
    /** Landroidx/appcompat/widget/TintInfo; */
    public Object mDrawableBottomTint;
    /** Landroidx/appcompat/widget/TintInfo; */
    public Object mDrawableEndTint;
    /** Landroidx/appcompat/widget/TintInfo; */
    public Object mDrawableLeftTint;
    /** Landroidx/appcompat/widget/TintInfo; */
    public Object mDrawableRightTint;
    /** Landroidx/appcompat/widget/TintInfo; */
    public Object mDrawableStartTint;
    /** Landroidx/appcompat/widget/TintInfo; */
    public Object mDrawableTint;
    /** Landroidx/appcompat/widget/TintInfo; */
    public Object mDrawableTopTint;
    /** Landroid/graphics/Typeface; */
    public Object mFontTypeface;
    public int mFontWeight;
    public int mStyle;
    /** Landroid/widget/TextView; */
    public Object mView;

    /** <init>(Landroid/widget/TextView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mStyle = i0;
        i0 = -1;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontWeight = i0;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mView = arg1;
        o0 = api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.$allocate();
        ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o0).$init(arg1);
        ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mAutoSizeTextHelper = o0;
        return;
    }

    /** applyCompoundDrawableTint(Landroid/graphics/drawable/Drawable;Landroidx/appcompat/widget/TintInfo;)V */
    public static void applyCompoundDrawableTint(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mView;
                    o0 = ((api.android.view.View) o0).getDrawableState();
                    api.androidx.appcompat.widget.AppCompatDrawableManager.tintDrawable(arg1, arg2, o0);
                case 3:
                    return;
            }
        }
    }

    /** createTintInfo(Landroid/content/Context;Landroidx/appcompat/widget/AppCompatDrawableManager;I)Landroidx/appcompat/widget/TintInfo; */
    public static Object createTintInfo(Object arg1, Object arg2, int arg3) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) arg2).getTintList(arg1, arg3);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.appcompat.widget.TintInfo.$allocate();
                    ((api.androidx.appcompat.widget.TintInfo) arg2).$init();
                    arg3 = 1;
                    ((api.androidx.appcompat.widget.TintInfo) arg2).mHasTintList = arg3;
                    ((api.androidx.appcompat.widget.TintInfo) arg2).mTintList = arg1;
                    return arg2;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V */
    public static void setCompoundDrawables(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    if (arg5 != null) { block = 30; continue; }
                case 1:
                    if (arg6 == null) { block = 3; continue; }
                case 2:
                    block = 30; continue;
                case 3:
                    if (arg1 != null) { block = 7; continue; }
                case 4:
                    if (arg2 != null) { block = 7; continue; }
                case 5:
                    if (arg3 != null) { block = 7; continue; }
                case 6:
                    if (arg4 == null) { block = 43; continue; }
                case 7:
                    arg5 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mView;
                    arg5 = ((api.android.widget.TextView) arg5).getCompoundDrawablesRelative();
                    arg6 = ((Object[]) arg5)[i2];
                    if (arg6 != null) { block = 23; continue; }
                case 8:
                    o4 = ((Object[]) arg5)[i3];
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    block = 23; continue;
                case 10:
                    arg5 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mView;
                    arg5 = ((api.android.widget.TextView) arg5).getCompoundDrawables();
                    arg6 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mView;
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    arg1 = ((Object[]) arg5)[i2];
                case 13:
                    if (arg2 == null) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    arg2 = ((Object[]) arg5)[i1];
                case 16:
                    if (arg3 == null) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    arg3 = ((Object[]) arg5)[i3];
                case 19:
                    if (arg4 == null) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    arg4 = ((Object[]) arg5)[i0];
                case 22:
                    ((api.android.widget.TextView) arg6).setCompoundDrawablesWithIntrinsicBounds(arg1, arg2, arg3, arg4);
                    block = 43; continue;
                case 23:
                    if (arg2 == null) { block = 25; continue; }
                case 24:
                    block = 26; continue;
                case 25:
                    arg2 = ((Object[]) arg5)[i1];
                case 26:
                    if (arg4 == null) { block = 28; continue; }
                case 27:
                    block = 29; continue;
                case 28:
                    arg4 = ((Object[]) arg5)[i0];
                case 29:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mView;
                    arg3 = ((Object[]) arg5)[i3];
                    ((api.android.widget.TextView) arg1).setCompoundDrawablesRelativeWithIntrinsicBounds(arg6, arg2, arg3, arg4);
                    return;
                case 30:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mView;
                    arg1 = ((api.android.widget.TextView) arg1).getCompoundDrawablesRelative();
                    if (arg5 == null) { block = 32; continue; }
                case 31:
                    block = 33; continue;
                case 32:
                    arg5 = ((Object[]) arg1)[i2];
                case 33:
                    if (arg2 == null) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    arg2 = ((Object[]) arg1)[i1];
                case 36:
                    if (arg6 == null) { block = 38; continue; }
                case 37:
                    block = 39; continue;
                case 38:
                    arg6 = ((Object[]) arg1)[i3];
                case 39:
                    arg3 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mView;
                    if (arg4 == null) { block = 41; continue; }
                case 40:
                    block = 42; continue;
                case 41:
                    arg4 = ((Object[]) arg1)[i0];
                case 42:
                    ((api.android.widget.TextView) arg3).setCompoundDrawablesRelativeWithIntrinsicBounds(arg5, arg2, arg6, arg4);
                case 43:
                    return;
            }
        }
    }

    /** setCompoundTints()V */
    public static void setCompoundTints(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableTint;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableLeftTint = o0;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableTopTint = o0;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableRightTint = o0;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableBottomTint = o0;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableStartTint = o0;
        ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableEndTint = o0;
        return;
    }

    /** setTextSizeInternal(IF)V */
    public static void setTextSizeInternal(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mAutoSizeTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o0).setTextSizeInternal(arg1, Float.intBitsToFloat(bits2));
        return;
    }

    /** updateTypefaceAndStyle(Landroid/content/Context;Landroidx/appcompat/widget/TintTypedArray;)V */
    public static void updateTypefaceAndStyle(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.R$styleable.TextAppearance_android_textStyle;
                    i1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mStyle;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getInt(i0, i1);
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mStyle = i0;
                    i0 = api.androidx.appcompat.R$styleable.TextAppearance_android_textFontWeight;
                    i1 = -1;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getInt(i0, i1);
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontWeight = i0;
                    i2 = 2;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mStyle;
                    i0 = i0 & i2;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mStyle = i0;
                case 2:
                    i0 = api.androidx.appcompat.R$styleable.TextAppearance_android_fontFamily;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(i0);
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    if (i0 != 0) { block = 14; continue; }
                case 3:
                    i0 = api.androidx.appcompat.R$styleable.TextAppearance_fontFamily;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(i0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 14; continue;
                case 5:
                    iA1 = api.androidx.appcompat.R$styleable.TextAppearance_android_typeface;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(iA1);
                    if (iA1 == 0) { block = 13; continue; }
                case 6:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mAsyncFontPending = i4;
                    iA1 = api.androidx.appcompat.R$styleable.TextAppearance_android_typeface;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getInt(iA1, i3);
                    if (iA1 == i3) { block = 12; continue; }
                case 7:
                    if (iA1 == i2) { block = 11; continue; }
                case 8:
                    iA2 = 3;
                    if (iA1 == iA2) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    arg1 = api.android.graphics.Typeface.MONOSPACE;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontTypeface = arg1;
                    block = 13; continue;
                case 11:
                    arg1 = api.android.graphics.Typeface.SERIF;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontTypeface = arg1;
                    block = 13; continue;
                case 12:
                    arg1 = api.android.graphics.Typeface.SANS_SERIF;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontTypeface = arg1;
                case 13:
                    return;
                case 14:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontTypeface = o0;
                    i0 = api.androidx.appcompat.R$styleable.TextAppearance_fontFamily;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).hasValue(i0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    i0 = api.androidx.appcompat.R$styleable.TextAppearance_fontFamily;
                    block = 17; continue;
                case 16:
                    i0 = api.androidx.appcompat.R$styleable.TextAppearance_android_fontFamily;
                case 17:
                    i5 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontWeight;
                    i6 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mStyle;
                    iA1 = ((api.android.content.Context) arg1).isRestricted();
                    if (iA1 != 0) { block = 30; continue; }
                case 18:
                    arg1 = api.java.lang.ref.WeakReference.$allocate();
                    o7 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mView;
                    ((api.java.lang.ref.WeakReference) arg1).$init(o7);
                    o7 = api.androidx.appcompat.widget.AppCompatTextHelper$1.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatTextHelper$1) o7).$init(self, i5, i6, arg1);
                case 19:
                    try {
                        iA1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mStyle;
                        arg1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getFont(i0, iA1, o7);
                        if (arg1 == null) { block = 26; continue; }
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 20:
                    try {
                        i5 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontWeight;
                        if (i5 == i1) { block = 25; continue; }
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 21:
                    try {
                        arg1 = api.android.graphics.Typeface.create(arg1, i4);
                        i5 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontWeight;
                        i6 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mStyle;
                        i6 = i6 & i2;
                        if (i6 == 0) { block = 23; continue; }
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 22:
                    try {
                        i6 = i3;
                        block = 24; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 23:
                    try {
                        i6 = i4;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 24:
                    try {
                        arg1 = api.androidx.appcompat.widget.AppCompatTextHelper$Api28Impl.create(arg1, i5, i6);
                        ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontTypeface = arg1;
                        block = 26; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 25:
                    try {
                        ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontTypeface = arg1;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 26:
                    try {
                        arg1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontTypeface;
                        if (arg1 != null) { block = 28; continue; }
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 27:
                    try {
                        iA1 = i3;
                        block = 29; continue;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 28:
                    try {
                        iA1 = i4;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 29:
                    try {
                        ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mAsyncFontPending = iA1;
                    } catch (caught.api.java.lang.UnsupportedOperationException error) {
                        caughtError = error;
                        block = 30; continue;
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 30; continue;
                    }
                case 30:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontTypeface;
                    if (arg1 != null) { block = 38; continue; }
                case 31:
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) arg2).getString(i0);
                    if (arg1 == null) { block = 38; continue; }
                case 32:
                    iA2 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontWeight;
                    if (iA2 == i1) { block = 37; continue; }
                case 33:
                    arg1 = api.android.graphics.Typeface.create$2(arg1, i4);
                    iA2 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontWeight;
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mStyle;
                    i0 = i0 & i2;
                    if (i0 == 0) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    i3 = i4;
                case 36:
                    arg1 = api.androidx.appcompat.widget.AppCompatTextHelper$Api28Impl.create(arg1, iA2, i3);
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontTypeface = arg1;
                    block = 38; continue;
                case 37:
                    iA2 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mStyle;
                    arg1 = api.android.graphics.Typeface.create$2(arg1, iA2);
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontTypeface = arg1;
                case 38:
                    return;
            }
        }
    }

    /** applyCompoundDrawablesTints()V */
    public static void applyCompoundDrawablesTints(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableLeftTint;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableTopTint;
                    if (o0 != null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableRightTint;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableBottomTint;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mView;
                    o0 = ((api.android.widget.TextView) o0).getCompoundDrawables();
                    o3 = ((Object[]) o0)[i2];
                    o4 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableLeftTint;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).applyCompoundDrawableTint(o3, o4);
                    i3 = 1;
                    o3 = ((Object[]) o0)[i3];
                    o4 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableTopTint;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).applyCompoundDrawableTint(o3, o4);
                    o3 = ((Object[]) o0)[i1];
                    o4 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableRightTint;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).applyCompoundDrawableTint(o3, o4);
                    i3 = 3;
                    o0 = ((Object[]) o0)[i3];
                    o3 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableBottomTint;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).applyCompoundDrawableTint(o0, o3);
                case 5:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableStartTint;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableEndTint;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mView;
                    o0 = ((api.android.widget.TextView) o0).getCompoundDrawablesRelative();
                    o2 = ((Object[]) o0)[i2];
                    o3 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableStartTint;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).applyCompoundDrawableTint(o2, o3);
                    o0 = ((Object[]) o0)[i1];
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableEndTint;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).applyCompoundDrawableTint(o0, o1);
                case 8:
                    return;
            }
        }
    }

    /** autoSizeText()V */
    public static void autoSizeText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mAutoSizeTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o0).autoSizeText();
        return;
    }

    /** getAutoSizeMaxTextSize()I */
    public static int getAutoSizeMaxTextSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mAutoSizeTextHelper;
        i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o0).getAutoSizeMaxTextSize();
        return i0;
    }

    /** getAutoSizeMinTextSize()I */
    public static int getAutoSizeMinTextSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mAutoSizeTextHelper;
        i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o0).getAutoSizeMinTextSize();
        return i0;
    }

    /** getAutoSizeStepGranularity()I */
    public static int getAutoSizeStepGranularity(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mAutoSizeTextHelper;
        i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o0).getAutoSizeStepGranularity();
        return i0;
    }

    /** getAutoSizeTextAvailableSizes()[I */
    public static Object getAutoSizeTextAvailableSizes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mAutoSizeTextHelper;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o0).getAutoSizeTextAvailableSizes();
        return o0;
    }

    /** getAutoSizeTextType()I */
    public static int getAutoSizeTextType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mAutoSizeTextHelper;
        i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o0).getAutoSizeTextType();
        return i0;
    }

    /** getCompoundDrawableTintList()Landroid/content/res/ColorStateList; */
    public static Object getCompoundDrawableTintList(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableTint;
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

    /** getCompoundDrawableTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getCompoundDrawableTintMode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableTint;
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

    /** isAutoSizeEnabled()Z */
    public static int isAutoSizeEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mAutoSizeTextHelper;
        i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o0).isAutoSizeEnabled();
        return i0;
    }

    /** loadFromAttributes(Landroid/util/AttributeSet;I)V */
    public static void loadFromAttributes(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o8 = arg1;
                    i9 = arg2;
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    o10 = ((api.android.view.View) o0).getContext();
                    o11 = api.androidx.appcompat.widget.AppCompatDrawableManager.get();
                    o0 = api.androidx.appcompat.R$styleable.AppCompatTextHelper;
                    i12 = 0;
                    o12 = null;
                    o13 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o10, o8, o0, i9, i12);
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    o1 = ((api.android.view.View) o0).getContext();
                    o2 = api.androidx.appcompat.R$styleable.AppCompatTextHelper;
                    o4 = ((api.androidx.appcompat.widget.TintTypedArray) o13).getWrappedTypeArray();
                    i6 = 0;
                    o6 = null;
                    o3 = arg1;
                    i5 = arg2;
                    api.androidx.core.view.ViewCompat.saveAttributeDataForStyleable(o0, o1, o2, o3, o4, i5, i6);
                    i0 = api.androidx.appcompat.R$styleable.AppCompatTextHelper_android_textAppearance;
                    i14 = -1;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) o13).getResourceId(i0, i14);
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableLeft;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o13).hasValue(i1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableLeft;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o13).getResourceId(i1, i12);
                    o1 = api.androidx.appcompat.widget.AppCompatTextHelper.createTintInfo(o10, o11, i1);
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mDrawableLeftTint = o1;
                case 2:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableTop;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o13).hasValue(i1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableTop;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o13).getResourceId(i1, i12);
                    o1 = api.androidx.appcompat.widget.AppCompatTextHelper.createTintInfo(o10, o11, i1);
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mDrawableTopTint = o1;
                case 4:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableRight;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o13).hasValue(i1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableRight;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o13).getResourceId(i1, i12);
                    o1 = api.androidx.appcompat.widget.AppCompatTextHelper.createTintInfo(o10, o11, i1);
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mDrawableRightTint = o1;
                case 6:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableBottom;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o13).hasValue(i1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableBottom;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o13).getResourceId(i1, i12);
                    o1 = api.androidx.appcompat.widget.AppCompatTextHelper.createTintInfo(o10, o11, i1);
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mDrawableBottomTint = o1;
                case 8:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableStart;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o13).hasValue(i1);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableStart;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o13).getResourceId(i1, i12);
                    o1 = api.androidx.appcompat.widget.AppCompatTextHelper.createTintInfo(o10, o11, i1);
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mDrawableStartTint = o1;
                case 10:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableEnd;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o13).hasValue(i1);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTextHelper_android_drawableEnd;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o13).getResourceId(i1, i12);
                    o1 = api.androidx.appcompat.widget.AppCompatTextHelper.createTintInfo(o10, o11, i1);
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mDrawableEndTint = o1;
                case 12:
                    ((api.androidx.appcompat.widget.TintTypedArray) o13).recycle();
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    o1 = ((api.android.widget.TextView) o1).getTransformationMethod();
                    i1 = (o1 instanceof api.android.text.method.PasswordTransformationMethod ? 1 : 0);
                    i2 = 1;
                    i13 = 0;
                    o13 = null;
                    if (i0 == i14) { block = 24; continue; }
                case 13:
                    o3 = api.androidx.appcompat.R$styleable.TextAppearance;
                    o0 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o10, i0, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 14:
                    i3 = api.androidx.appcompat.R$styleable.TextAppearance_textAllCaps;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(i3);
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    i3 = api.androidx.appcompat.R$styleable.TextAppearance_textAllCaps;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getBoolean(i3, i12);
                    i4 = i2;
                    block = 17; continue;
                case 16:
                    i3 = i12;
                    i4 = i3;
                case 17:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).updateTypefaceAndStyle(o10, o0);
                    i5 = api.androidx.appcompat.R$styleable.TextAppearance_textLocale;
                    i5 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(i5);
                    if (i5 == 0) { block = 19; continue; }
                case 18:
                    i5 = api.androidx.appcompat.R$styleable.TextAppearance_textLocale;
                    o5 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getString(i5);
                    block = 20; continue;
                case 19:
                    o5 = o13;
                case 20:
                    i6 = api.androidx.appcompat.R$styleable.TextAppearance_fontVariationSettings;
                    i6 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(i6);
                    if (i6 == 0) { block = 22; continue; }
                case 21:
                    i6 = api.androidx.appcompat.R$styleable.TextAppearance_fontVariationSettings;
                    o6 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getString(i6);
                    block = 23; continue;
                case 22:
                    o6 = o13;
                case 23:
                    ((api.androidx.appcompat.widget.TintTypedArray) o0).recycle();
                    block = 25; continue;
                case 24:
                    i3 = i12;
                    i4 = i3;
                    o5 = o13;
                    o6 = o5;
                case 25:
                    o0 = api.androidx.appcompat.R$styleable.TextAppearance;
                    o0 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o10, o8, o0, i9, i12);
                    if (i1 != 0) { block = 28; continue; }
                case 26:
                    i15 = api.androidx.appcompat.R$styleable.TextAppearance_textAllCaps;
                    i15 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(i15);
                    if (i15 == 0) { block = 28; continue; }
                case 27:
                    i3 = api.androidx.appcompat.R$styleable.TextAppearance_textAllCaps;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getBoolean(i3, i12);
                    block = 29; continue;
                case 28:
                    i2 = i4;
                case 29:
                    i4 = api.androidx.appcompat.R$styleable.TextAppearance_textLocale;
                    i4 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(i4);
                    if (i4 == 0) { block = 31; continue; }
                case 30:
                    i4 = api.androidx.appcompat.R$styleable.TextAppearance_textLocale;
                    o5 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getString(i4);
                case 31:
                    i4 = api.androidx.appcompat.R$styleable.TextAppearance_fontVariationSettings;
                    i4 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(i4);
                    if (i4 == 0) { block = 33; continue; }
                case 32:
                    i4 = api.androidx.appcompat.R$styleable.TextAppearance_fontVariationSettings;
                    o6 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getString(i4);
                case 33:
                    i4 = api.androidx.appcompat.R$styleable.TextAppearance_android_textSize;
                    i4 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(i4);
                    if (i4 == 0) { block = 36; continue; }
                case 34:
                    i4 = api.androidx.appcompat.R$styleable.TextAppearance_android_textSize;
                    i4 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDimensionPixelSize(i4, i14);
                    if (i4 != 0) { block = 36; continue; }
                case 35:
                    o4 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    i15 = 0;
                    o15 = null;
                    ((api.android.widget.TextView) o4).setTextSize(i12, Float.intBitsToFloat(i15));
                case 36:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).updateTypefaceAndStyle(o10, o0);
                    ((api.androidx.appcompat.widget.TintTypedArray) o0).recycle();
                    if (i1 != 0) { block = 39; continue; }
                case 37:
                    if (i2 == 0) { block = 39; continue; }
                case 38:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).setAllCaps(i3);
                case 39:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mFontTypeface;
                    if (o0 == null) { block = 43; continue; }
                case 40:
                    i1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mFontWeight;
                    if (i1 != i14) { block = 42; continue; }
                case 41:
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    i2 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mStyle;
                    ((api.android.widget.TextView) o1).setTypeface(o0, i2);
                    block = 43; continue;
                case 42:
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    ((api.android.widget.TextView) o1).setTypeface(o0);
                case 43:
                    if (o6 == null) { block = 45; continue; }
                case 44:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    api.androidx.appcompat.widget.AppCompatTextHelper$Api26Impl.setFontVariationSettings(o0, o6);
                case 45:
                    if (o5 == null) { block = 47; continue; }
                case 46:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    o1 = api.androidx.appcompat.widget.AppCompatTextHelper$Api24Impl.forLanguageTags(o5);
                    api.androidx.appcompat.widget.AppCompatTextHelper$Api24Impl.setTextLocales(o0, o1);
                case 47:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mAutoSizeTextHelper;
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o0).loadFromAttributes(o8, i9);
                    i0 = api.androidx.appcompat.widget.ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE;
                    i9 = -1082130432;
                    if (i0 == 0) { block = 53; continue; }
                case 48:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mAutoSizeTextHelper;
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o0).getAutoSizeTextType();
                    if (i0 == 0) { block = 53; continue; }
                case 49:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mAutoSizeTextHelper;
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o0).getAutoSizeTextAvailableSizes();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 <= 0) { block = 53; continue; }
                case 50:
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    i1 = api.androidx.appcompat.widget.AppCompatTextHelper$Api26Impl.getAutoSizeStepGranularity(o1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i9));
                    if (i1 == 0) { block = 52; continue; }
                case 51:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mAutoSizeTextHelper;
                    i1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o1).getAutoSizeMinTextSize();
                    o2 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mAutoSizeTextHelper;
                    i2 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o2).getAutoSizeMaxTextSize();
                    o3 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mAutoSizeTextHelper;
                    i3 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o3).getAutoSizeStepGranularity();
                    api.androidx.appcompat.widget.AppCompatTextHelper$Api26Impl.setAutoSizeTextTypeUniformWithConfiguration(o0, i1, i2, i3, i12);
                    block = 53; continue;
                case 52:
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    api.androidx.appcompat.widget.AppCompatTextHelper$Api26Impl.setAutoSizeTextTypeUniformWithPresetSizes(o1, o0, i12);
                case 53:
                    o0 = api.androidx.appcompat.R$styleable.AppCompatTextView;
                    o8 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o10, o8, o0);
                    i0 = api.androidx.appcompat.R$styleable.AppCompatTextView_drawableLeftCompat;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) o8).getResourceId(i0, i14);
                    if (i0 == i14) { block = 55; continue; }
                case 54:
                    o0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) o11).getDrawable(o10, i0);
                    o1 = o0;
                    block = 56; continue;
                case 55:
                    o1 = o13;
                case 56:
                    i0 = api.androidx.appcompat.R$styleable.AppCompatTextView_drawableTopCompat;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) o8).getResourceId(i0, i14);
                    if (i0 == i14) { block = 58; continue; }
                case 57:
                    o0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) o11).getDrawable(o10, i0);
                    o2 = o0;
                    block = 59; continue;
                case 58:
                    o2 = o13;
                case 59:
                    i0 = api.androidx.appcompat.R$styleable.AppCompatTextView_drawableRightCompat;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) o8).getResourceId(i0, i14);
                    if (i0 == i14) { block = 61; continue; }
                case 60:
                    o0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) o11).getDrawable(o10, i0);
                    o3 = o0;
                    block = 62; continue;
                case 61:
                    o3 = o13;
                case 62:
                    i0 = api.androidx.appcompat.R$styleable.AppCompatTextView_drawableBottomCompat;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) o8).getResourceId(i0, i14);
                    if (i0 == i14) { block = 64; continue; }
                case 63:
                    o0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) o11).getDrawable(o10, i0);
                    o4 = o0;
                    block = 65; continue;
                case 64:
                    o4 = o13;
                case 65:
                    i0 = api.androidx.appcompat.R$styleable.AppCompatTextView_drawableStartCompat;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) o8).getResourceId(i0, i14);
                    if (i0 == i14) { block = 67; continue; }
                case 66:
                    o0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) o11).getDrawable(o10, i0);
                    o5 = o0;
                    block = 68; continue;
                case 67:
                    o5 = o13;
                case 68:
                    i0 = api.androidx.appcompat.R$styleable.AppCompatTextView_drawableEndCompat;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) o8).getResourceId(i0, i14);
                    if (i0 == i14) { block = 70; continue; }
                case 69:
                    o0 = ((api.androidx.appcompat.widget.AppCompatDrawableManager) o11).getDrawable(o10, i0);
                    o6 = o0;
                    block = 71; continue;
                case 70:
                    o6 = o13;
                case 71:
                    o0 = self;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).setCompoundDrawables(o1, o2, o3, o4, o5, o6);
                    i0 = api.androidx.appcompat.R$styleable.AppCompatTextView_drawableTint;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) o8).hasValue(i0);
                    if (i0 == 0) { block = 73; continue; }
                case 72:
                    i0 = api.androidx.appcompat.R$styleable.AppCompatTextView_drawableTint;
                    o0 = ((api.androidx.appcompat.widget.TintTypedArray) o8).getColorStateList(i0);
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    api.androidx.core.widget.TextViewCompat.setCompoundDrawableTintList(o1, o0);
                case 73:
                    i0 = api.androidx.appcompat.R$styleable.AppCompatTextView_drawableTintMode;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) o8).hasValue(i0);
                    if (i0 == 0) { block = 75; continue; }
                case 74:
                    i0 = api.androidx.appcompat.R$styleable.AppCompatTextView_drawableTintMode;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) o8).getInt(i0, i14);
                    o0 = api.androidx.appcompat.widget.DrawableUtils.parseTintMode(i0, o13);
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    api.androidx.core.widget.TextViewCompat.setCompoundDrawableTintMode(o1, o0);
                case 75:
                    i0 = api.androidx.appcompat.R$styleable.AppCompatTextView_firstBaselineToTopHeight;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) o8).getDimensionPixelSize(i0, i14);
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTextView_lastBaselineToBottomHeight;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o8).getDimensionPixelSize(i1, i14);
                    i2 = api.androidx.appcompat.R$styleable.AppCompatTextView_lineHeight;
                    i2 = ((api.androidx.appcompat.widget.TintTypedArray) o8).hasValue(i2);
                    if (i2 == 0) { block = 81; continue; }
                case 76:
                    i2 = api.androidx.appcompat.R$styleable.AppCompatTextView_lineHeight;
                    o2 = ((api.androidx.appcompat.widget.TintTypedArray) o8).peekValue(i2);
                    if (o2 == null) { block = 79; continue; }
                case 77:
                    i3 = ((api.android.util.TypedValue) o2).type;
                    i4 = 5;
                    if (i3 != i4) { block = 79; continue; }
                case 78:
                    i3 = ((api.android.util.TypedValue) o2).data;
                    i3 = api.androidx.core.util.TypedValueCompat.getUnitFromComplexDimension(i3);
                    i2 = ((api.android.util.TypedValue) o2).data;
                    i2 = Float.floatToRawIntBits(api.android.util.TypedValue.complexToFloat(i2));
                    block = 82; continue;
                case 79:
                    i2 = api.androidx.appcompat.R$styleable.AppCompatTextView_lineHeight;
                    i2 = ((api.androidx.appcompat.widget.TintTypedArray) o8).getDimensionPixelSize(i2, i14);
                    i2 = Float.floatToRawIntBits((float) i2);
                case 80:
                    i3 = i14;
                    block = 82; continue;
                case 81:
                    i2 = i9;
                    block = 80; continue;
                case 82:
                    ((api.androidx.appcompat.widget.TintTypedArray) o8).recycle();
                    if (i0 == i14) { block = 84; continue; }
                case 83:
                    o4 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    api.androidx.core.widget.TextViewCompat.setFirstBaselineToTopHeight(o4, i0);
                case 84:
                    if (i1 == i14) { block = 86; continue; }
                case 85:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    api.androidx.core.widget.TextViewCompat.setLastBaselineToBottomHeight(o0, i1);
                case 86:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i9));
                    if (i0 == 0) { block = 90; continue; }
                case 87:
                    if (i3 != i14) { block = 89; continue; }
                case 88:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    i1 = (int) Float.intBitsToFloat(i2);
                    api.androidx.core.widget.TextViewCompat.setLineHeight(o0, i1);
                    block = 90; continue;
                case 89:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) o7).mView;
                    api.androidx.core.widget.TextViewCompat.setLineHeight(o0, i3, Float.intBitsToFloat(i2));
                case 90:
                    return;
            }
        }
    }

    /** onAsyncTypefaceReceived(Ljava/lang/ref/WeakReference;Landroid/graphics/Typeface;)V */
    public static void onAsyncTypefaceReceived(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mAsyncFontPending;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontTypeface = arg2;
                    arg1 = ((api.java.lang.ref.Reference) arg1).get();
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    if (arg1 == null) { block = 5; continue; }
                case 2:
                    i0 = ((api.android.view.View) arg1).isAttachedToWindow();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mStyle;
                    o1 = api.androidx.appcompat.widget.AppCompatTextHelper$2.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatTextHelper$2) o1).$init(self, arg1, arg2, i0);
                    ((api.android.view.View) arg1).post(o1);
                    block = 5; continue;
                case 4:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mStyle;
                    ((api.android.widget.TextView) arg1).setTypeface(arg2, i0);
                case 5:
                    return;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.androidx.appcompat.widget.ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE;
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).autoSizeText();
                case 2:
                    return;
            }
        }
    }

    /** onSetCompoundDrawables()V */
    public static void onSetCompoundDrawables(Object self) throws Throwable {
        ((api.androidx.appcompat.widget.AppCompatTextHelper) self).applyCompoundDrawablesTints();
        return;
    }

    /** onSetTextAppearance(Landroid/content/Context;I)V */
    public static void onSetTextAppearance(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.R$styleable.TextAppearance;
                    oA2 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(arg1, arg2, o0);
                    i0 = api.androidx.appcompat.R$styleable.TextAppearance_textAllCaps;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) oA2).hasValue(i0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = api.androidx.appcompat.R$styleable.TextAppearance_textAllCaps;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) oA2).getBoolean(i0, i1);
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).setAllCaps(i0);
                case 2:
                    i0 = api.androidx.appcompat.R$styleable.TextAppearance_android_textSize;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) oA2).hasValue(i0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = api.androidx.appcompat.R$styleable.TextAppearance_android_textSize;
                    i2 = -1;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) oA2).getDimensionPixelSize(i0, i2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mView;
                    i2 = 0;
                    o2 = null;
                    ((api.android.widget.TextView) o0).setTextSize(i1, Float.intBitsToFloat(i2));
                case 5:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).updateTypefaceAndStyle(arg1, oA2);
                    iA1 = api.androidx.appcompat.R$styleable.TextAppearance_fontVariationSettings;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) oA2).hasValue(iA1);
                    if (iA1 == 0) { block = 8; continue; }
                case 6:
                    iA1 = api.androidx.appcompat.R$styleable.TextAppearance_fontVariationSettings;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) oA2).getString(iA1);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mView;
                    api.androidx.appcompat.widget.AppCompatTextHelper$Api26Impl.setFontVariationSettings(o0, arg1);
                case 8:
                    ((api.androidx.appcompat.widget.TintTypedArray) oA2).recycle();
                    arg1 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mFontTypeface;
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    oA2 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mView;
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mStyle;
                    ((api.android.widget.TextView) oA2).setTypeface(arg1, i0);
                case 10:
                    return;
            }
        }
    }

    /** populateSurroundingTextIfNeeded(Landroid/widget/TextView;Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;)V */
    public static void populateSurroundingTextIfNeeded(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 >= i1) { block = 3; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.widget.TextView) arg1).getText();
                    api.androidx.core.view.inputmethod.EditorInfoCompat.setInitialSurroundingText(arg3, arg1);
                case 3:
                    return;
            }
        }
    }

    /** setAllCaps(Z)V */
    public static void setAllCaps(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mView;
        ((api.android.widget.TextView) o0).setAllCaps(arg1);
        return;
    }

    /** setAutoSizeTextTypeUniformWithConfiguration(IIII)V */
    public static void setAutoSizeTextTypeUniformWithConfiguration(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mAutoSizeTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o0).setAutoSizeTextTypeUniformWithConfiguration(arg1, arg2, arg3, arg4);
        return;
    }

    /** setAutoSizeTextTypeUniformWithPresetSizes([II)V */
    public static void setAutoSizeTextTypeUniformWithPresetSizes(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mAutoSizeTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o0).setAutoSizeTextTypeUniformWithPresetSizes(arg1, arg2);
        return;
    }

    /** setAutoSizeTextTypeWithDefaults(I)V */
    public static void setAutoSizeTextTypeWithDefaults(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mAutoSizeTextHelper;
        ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) o0).setAutoSizeTextTypeWithDefaults(arg1);
        return;
    }

    /** setCompoundDrawableTintList(Landroid/content/res/ColorStateList;)V */
    public static void setCompoundDrawableTintList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableTint;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.TintInfo.$allocate();
                    ((api.androidx.appcompat.widget.TintInfo) o0).$init();
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableTint = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableTint;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mTintList = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    ((api.androidx.appcompat.widget.TintInfo) o0).mHasTintList = iA1;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).setCompoundTints();
                    return;
            }
        }
    }

    /** setCompoundDrawableTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setCompoundDrawableTintMode(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableTint;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.TintInfo.$allocate();
                    ((api.androidx.appcompat.widget.TintInfo) o0).$init();
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableTint = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).mDrawableTint;
                    ((api.androidx.appcompat.widget.TintInfo) o0).mTintMode = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    ((api.androidx.appcompat.widget.TintInfo) o0).mHasTintMode = iA1;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).setCompoundTints();
                    return;
            }
        }
    }

    /** setTextSize(IF)V */
    public static void setTextSize(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextHelper) self).isAutoSizeEnabled();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) self).setTextSizeInternal(arg1, Float.intBitsToFloat(bits2));
                case 3:
                    return;
            }
        }
    }
}
