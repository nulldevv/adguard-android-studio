package lowered.androidx.appcompat.widget;

/** AppCompatSpinner.java (androidx.appcompat.widget.AppCompatSpinner) */
public final class AppCompatSpinner {
    /** [I */
    public static int[] ATTRS_ANDROID_SPINNERMODE;
    public static final int MAX_ITEMS_MEASURED = 15;
    public static final int MODE_DIALOG = 0;
    public static final int MODE_DROPDOWN = 1;
    public static final int MODE_THEME = -1;
    public static final String TAG = "AppCompatSpinner";
    /** Landroidx/appcompat/widget/AppCompatBackgroundHelper; */
    public Object mBackgroundTintHelper;
    public int mDropDownWidth;
    /** Landroidx/appcompat/widget/ForwardingListener; */
    public Object mForwardingListener;
    /** Landroidx/appcompat/widget/AppCompatSpinner$SpinnerPopup; */
    public Object mPopup;
    /** Landroid/content/Context; */
    public Object mPopupContext;
    public boolean mPopupSet;
    /** Landroid/widget/SpinnerAdapter; */
    public Object mTempAdapter;
    /** Landroid/graphics/Rect; */
    public Object mTempRect;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0x10102f1;
        o0 = new int[] {i0};
        api.androidx.appcompat.widget.AppCompatSpinner.ATTRS_ANDROID_SPINNERMODE = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatSpinner) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = api.androidx.appcompat.R$attr.spinnerStyle;
        ((api.androidx.appcompat.widget.AppCompatSpinner) self).$init(arg1, o0, i1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.spinnerStyle;
        ((api.androidx.appcompat.widget.AppCompatSpinner) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0;
        i0 = -1;
        ((api.androidx.appcompat.widget.AppCompatSpinner) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        i3 = arg3;
        i4 = arg4;
        ((api.androidx.appcompat.widget.AppCompatSpinner) o0).$init(o1, o2, i3, i4, o5);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/content/res/Resources$Theme;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.Spinner) self).$init(arg1, arg2, arg3);
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).mTempRect = o0;
                    o0 = ((api.android.view.View) self).getContext();
                    api.androidx.appcompat.widget.ThemeUtils.checkAppCompatTheme(self, o0);
                    o0 = api.androidx.appcompat.R$styleable.Spinner;
                    i1 = 0;
                    o1 = null;
                    o0 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(arg1, arg2, o0, arg3, i1);
                    o2 = api.androidx.appcompat.widget.AppCompatBackgroundHelper.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o2).$init(self);
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).mBackgroundTintHelper = o2;
                    if (arg5 == null) { block = 2; continue; }
                case 1:
                    o2 = api.androidx.appcompat.view.ContextThemeWrapper.$allocate();
                    ((api.androidx.appcompat.view.ContextThemeWrapper) o2).$init(arg1, arg5);
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopupContext = o2;
                    block = 5; continue;
                case 2:
                    iA5 = api.androidx.appcompat.R$styleable.Spinner_popupTheme;
                    iA5 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getResourceId(iA5, i1);
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.androidx.appcompat.view.ContextThemeWrapper.$allocate();
                    ((api.androidx.appcompat.view.ContextThemeWrapper) o2).$init(arg1, iA5);
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopupContext = o2;
                    block = 5; continue;
                case 4:
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopupContext = arg1;
                case 5:
                    iA5 = -1;
                    i2 = 0;
                    o2 = null;
                    if (arg4 != iA5) { block = 21; continue; }
                case 6:
                    try {
                        arg5 = api.androidx.appcompat.widget.AppCompatSpinner.ATTRS_ANDROID_SPINNERMODE;
                        arg5 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, arg5, arg3, i1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 7:
                    try {
                        i3 = ((api.android.content.res.TypedArray) arg5).hasValue(i1);
                        if (i3 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 8:
                    try {
                        arg4 = ((api.android.content.res.TypedArray) arg5).getInt(i1, i1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 9:
                    block = 12; continue;
                case 10:
                    arg1 = caughtError;
                    o2 = arg5;
                    block = 18; continue;
                case 11:
                    o3 = caughtError;
                    block = 15; continue;
                case 12:
                    ((api.android.content.res.TypedArray) arg5).recycle();
                    block = 21; continue;
                case 13:
                    arg1 = caughtError;
                    block = 18; continue;
                case 14:
                    o3 = caughtError;
                    arg5 = o2;
                case 15:
                    try {
                        o4 = "AppCompatSpinner";
                        o5 = "Could not read android:spinnerMode";
                        api.android.util.Log.i(o4, o5, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 16:
                    if (arg5 == null) { block = 21; continue; }
                case 17:
                    block = 12; continue;
                case 18:
                    if (o2 == null) { block = 20; continue; }
                case 19:
                    ((api.android.content.res.TypedArray) o2).recycle();
                case 20:
                    throw (Throwable) arg1;
                case 21:
                    iA5 = 1;
                    if (arg4 == 0) { block = 25; continue; }
                case 22:
                    if (arg4 == iA5) { block = 24; continue; }
                case 23:
                    block = 26; continue;
                case 24:
                    oA4 = api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup.$allocate();
                    o3 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopupContext;
                    ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) oA4).$init(self, o3, arg2, arg3);
                    o3 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopupContext;
                    o4 = api.androidx.appcompat.R$styleable.Spinner;
                    o1 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o3, arg2, o4, arg3, i1);
                    i3 = api.androidx.appcompat.R$styleable.Spinner_android_dropDownWidth;
                    i4 = -2;
                    i3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getLayoutDimension(i3, i4);
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).mDropDownWidth = i3;
                    i3 = api.androidx.appcompat.R$styleable.Spinner_android_popupBackground;
                    o3 = ((api.androidx.appcompat.widget.TintTypedArray) o1).getDrawable(i3);
                    ((api.androidx.appcompat.widget.ListPopupWindow) oA4).setBackgroundDrawable(o3);
                    i3 = api.androidx.appcompat.R$styleable.Spinner_android_prompt;
                    o3 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getString(i3);
                    ((api.androidx.appcompat.widget.AppCompatSpinner$DropdownPopup) oA4).setPromptText(o3);
                    ((api.androidx.appcompat.widget.TintTypedArray) o1).recycle();
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup = oA4;
                    o1 = api.androidx.appcompat.widget.AppCompatSpinner$1.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatSpinner$1) o1).$init(self, self, oA4);
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).mForwardingListener = o1;
                    block = 26; continue;
                case 25:
                    oA4 = api.androidx.appcompat.widget.AppCompatSpinner$DialogPopup.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatSpinner$DialogPopup) oA4).$init(self);
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup = oA4;
                    i1 = api.androidx.appcompat.R$styleable.Spinner_android_prompt;
                    o1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getString(i1);
                    ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) oA4).setPromptText(o1);
                case 26:
                    arg4 = api.androidx.appcompat.R$styleable.Spinner_android_entries;
                    oA4 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getTextArray(arg4);
                    if (oA4 == null) { block = 28; continue; }
                case 27:
                    o1 = api.android.widget.ArrayAdapter.$allocate();
                    i3 = 0x1090008;
                    ((api.android.widget.ArrayAdapter) o1).$init(arg1, i3, oA4);
                    iA1 = api.androidx.appcompat.R$layout.support_simple_spinner_dropdown_item;
                    ((api.android.widget.ArrayAdapter) o1).setDropDownViewResource(iA1);
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).setAdapter(o1);
                case 28:
                    ((api.androidx.appcompat.widget.TintTypedArray) o0).recycle();
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopupSet = iA5;
                    arg1 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mTempAdapter;
                    if (arg1 == null) { block = 30; continue; }
                case 29:
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).setAdapter(arg1);
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).mTempAdapter = o2;
                case 30:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mBackgroundTintHelper;
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) arg1).loadFromAttributes(arg2, arg3);
                    return;
            }
        }
    }

    /** compatMeasureContentWidth(Landroid/widget/SpinnerAdapter;Landroid/graphics/drawable/Drawable;)I */
    public static int compatMeasureContentWidth(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o5 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = ((api.android.view.View) self).getMeasuredWidth();
                    i1 = api.android.view.View$MeasureSpec.makeMeasureSpec(i1, i0);
                    i2 = ((api.android.view.View) self).getMeasuredHeight();
                    i2 = api.android.view.View$MeasureSpec.makeMeasureSpec(i2, i0);
                    i3 = ((api.android.widget.AdapterView) self).getSelectedItemPosition();
                    i3 = api.java.lang.Math.max(i0, i3);
                    i4 = ((api.android.widget.Adapter) arg1).getCount();
                    i5 = i3 + 15;
                    i4 = api.java.lang.Math.min(i4, i5);
                    i5 = i4 - i3;
                    i5 = 15 - i5;
                    i3 = i3 - i5;
                    i3 = api.java.lang.Math.max(i0, i3);
                    i5 = 0;
                    o5 = null;
                    i6 = i3;
                    o7 = o5;
                    i3 = i0;
                case 3:
                    if (i6 >= i4) { block = 9; continue; }
                case 4:
                    i8 = ((api.android.widget.Adapter) arg1).getItemViewType(i6);
                    if (i8 == i0) { block = 6; continue; }
                case 5:
                    o7 = o5;
                    i0 = i8;
                case 6:
                    o7 = ((api.android.widget.Adapter) arg1).getView(i6, o7, self);
                    o8 = ((api.android.view.View) o7).getLayoutParams();
                    if (o8 != null) { block = 8; continue; }
                case 7:
                    o8 = api.android.view.ViewGroup$LayoutParams.$allocate();
                    i9 = -2;
                    ((api.android.view.ViewGroup$LayoutParams) o8).$init(i9, i9);
                    ((api.android.view.View) o7).setLayoutParams(o8);
                case 8:
                    ((api.android.view.View) o7).measure(i1, i2);
                    i8 = ((api.android.view.View) o7).getMeasuredWidth();
                    i3 = api.java.lang.Math.max(i3, i8);
                    i6 = i6 + 1;
                    block = 3; continue;
                case 9:
                    if (arg2 == null) { block = 11; continue; }
                case 10:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mTempRect;
                    ((api.android.graphics.drawable.Drawable) arg2).getPadding(arg1);
                    arg1 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mTempRect;
                    iA2 = ((api.android.graphics.Rect) arg1).left;
                    iA1 = ((api.android.graphics.Rect) arg1).right;
                    iA2 = iA2 + iA1;
                    i3 = i3 + iA2;
                case 11:
                    return i3;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).applySupportBackgroundTint();
                case 2:
                    return;
            }
        }
    }

    /** getDropDownHorizontalOffset()I */
    public static int getDropDownHorizontalOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o0).getHorizontalOffset();
                    return i0;
                case 2:
                    i0 = ((api.android.widget.Spinner) self).$parent$getDropDownHorizontalOffset();
                    return i0;
            }
        }
    }

    /** getDropDownVerticalOffset()I */
    public static int getDropDownVerticalOffset(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o0).getVerticalOffset();
                    return i0;
                case 2:
                    i0 = ((api.android.widget.Spinner) self).$parent$getDropDownVerticalOffset();
                    return i0;
            }
        }
    }

    /** getDropDownWidth()I */
    public static int getDropDownWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mDropDownWidth;
                    return i0;
                case 2:
                    i0 = ((api.android.widget.Spinner) self).$parent$getDropDownWidth();
                    return i0;
            }
        }
    }

    /** getInternalPopup()Landroidx/appcompat/widget/AppCompatSpinner$SpinnerPopup; */
    public static Object getInternalPopup(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
        return o0;
    }

    /** getPopupBackground()Landroid/graphics/drawable/Drawable; */
    public static Object getPopupBackground(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o0).getBackground();
                    return o0;
                case 2:
                    o0 = ((api.android.widget.Spinner) self).$parent$getPopupBackground();
                    return o0;
            }
        }
    }

    /** getPopupContext()Landroid/content/Context; */
    public static Object getPopupContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopupContext;
        return o0;
    }

    /** getPrompt()Ljava/lang/CharSequence; */
    public static Object getPrompt(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o0).getHintText();
                    block = 3; continue;
                case 2:
                    o0 = ((api.android.widget.Spinner) self).$parent$getPrompt();
                case 3:
                    return o0;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mBackgroundTintHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mBackgroundTintHelper;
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

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.Spinner) self).$parent$onDetachedFromWindow();
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o0).isShowing();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o0).dismiss();
                case 3:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.Spinner) self).$parent$onMeasure(arg1, arg2);
                    oA2 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    if (oA2 == null) { block = 3; continue; }
                case 1:
                    arg2 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i0 = -2147483648;
                    if (arg2 != i0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.android.view.View) self).getMeasuredWidth();
                    o0 = ((api.android.widget.AbsSpinner) self).getAdapter();
                    o1 = ((api.android.view.View) self).getBackground();
                    i0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).compatMeasureContentWidth(o0, o1);
                    arg2 = api.java.lang.Math.max(arg2, i0);
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    arg1 = api.java.lang.Math.min(arg2, arg1);
                    arg2 = ((api.android.view.View) self).getMeasuredHeight();
                    ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.AppCompatSpinner$SavedState.class);
                    o0 = ((api.android.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.widget.Spinner) self).$parent$onRestoreInstanceState(o0);
                    iA1 = ((api.androidx.appcompat.widget.AppCompatSpinner$SavedState) arg1).mShowDropdown;
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.android.view.View) self).getViewTreeObserver();
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.appcompat.widget.AppCompatSpinner$2.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatSpinner$2) o0).$init(self);
                    ((api.android.view.ViewTreeObserver) arg1).addOnGlobalLayoutListener(o0);
                case 3:
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.AppCompatSpinner$SavedState.$allocate();
                    o1 = ((api.android.widget.Spinner) self).$parent$onSaveInstanceState();
                    ((api.androidx.appcompat.widget.AppCompatSpinner$SavedState) o0).$init(o1);
                    o1 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o1).isShowing();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = 1;
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    ((api.androidx.appcompat.widget.AppCompatSpinner$SavedState) o0).mShowDropdown = i1;
                    return o0;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mForwardingListener;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.ForwardingListener) o0).onTouch(self, arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    return iA1;
                case 3:
                    iA1 = ((api.android.widget.Spinner) self).$parent$onTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** performClick()Z */
    public static int performClick(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o0).isShowing();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).showPopup();
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    i0 = ((api.android.widget.Spinner) self).$parent$performClick();
                    return i0;
            }
        }
    }

    /** setAdapter(Landroid/widget/Adapter;)V */
    public static void setAdapter(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.widget.SpinnerAdapter.class);
        ((api.androidx.appcompat.widget.AppCompatSpinner) self).setAdapter(arg1);
        return;
    }

    /** setAdapter(Landroid/widget/SpinnerAdapter;)V */
    public static void setAdapter$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopupSet;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).mTempAdapter = arg1;
                    return;
                case 2:
                    ((api.android.widget.Spinner) self).$parent$setAdapter(arg1);
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopupContext;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.android.view.View) self).getContext();
                case 5:
                    o1 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    o2 = api.androidx.appcompat.widget.AppCompatSpinner$DropDownAdapter.$allocate();
                    o0 = ((api.android.content.Context) o0).getTheme();
                    ((api.androidx.appcompat.widget.AppCompatSpinner$DropDownAdapter) o2).$init(arg1, o0);
                    ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o1).setAdapter(o2);
                case 6:
                    return;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mBackgroundTintHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).onSetBackgroundResource(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setDropDownHorizontalOffset(I)V */
    public static void setDropDownHorizontalOffset(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o0).setHorizontalOriginalOffset(arg1);
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o0).setHorizontalOffset(arg1);
                    block = 3; continue;
                case 2:
                    ((api.android.widget.Spinner) self).$parent$setDropDownHorizontalOffset(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setDropDownVerticalOffset(I)V */
    public static void setDropDownVerticalOffset(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o0).setVerticalOffset(arg1);
                    block = 3; continue;
                case 2:
                    ((api.android.widget.Spinner) self).$parent$setDropDownVerticalOffset(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setDropDownWidth(I)V */
    public static void setDropDownWidth(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatSpinner) self).mDropDownWidth = arg1;
                    block = 3; continue;
                case 2:
                    ((api.android.widget.Spinner) self).$parent$setDropDownWidth(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setPopupBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setPopupBackgroundDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o0).setBackgroundDrawable(arg1);
                    block = 3; continue;
                case 2:
                    ((api.android.widget.Spinner) self).$parent$setPopupBackgroundDrawable(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setPopupBackgroundResource(I)V */
    public static void setPopupBackgroundResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).getPopupContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.androidx.appcompat.widget.AppCompatSpinner) self).setPopupBackgroundDrawable(oA1);
        return;
    }

    /** setPrompt(Ljava/lang/CharSequence;)V */
    public static void setPrompt(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o0).setPromptText(arg1);
                    block = 3; continue;
                case 2:
                    ((api.android.widget.Spinner) self).$parent$setPrompt(arg1);
                case 3:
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mBackgroundTintHelper;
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mBackgroundTintHelper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.AppCompatBackgroundHelper) o0).setSupportBackgroundTintMode(arg1);
                case 2:
                    return;
            }
        }
    }

    /** showPopup()V */
    public static void showPopup(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0;
        o0 = ((api.androidx.appcompat.widget.AppCompatSpinner) self).mPopup;
        i1 = ((api.android.view.View) self).getTextDirection();
        i2 = ((api.android.view.View) self).getTextAlignment();
        ((api.androidx.appcompat.widget.AppCompatSpinner$SpinnerPopup) o0).show(i1, i2);
        return;
    }
}
