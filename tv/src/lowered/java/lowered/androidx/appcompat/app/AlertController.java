package lowered.androidx.appcompat.app;

/** AlertController.java (androidx.appcompat.app.AlertController) */
public final class AlertController {
    /** Landroid/widget/ListAdapter; */
    public Object mAdapter;
    public int mAlertDialogLayout;
    /** Landroid/view/View$OnClickListener; */
    public Object mButtonHandler;
    public int mButtonIconDimen;
    /** Landroid/widget/Button; */
    public Object mButtonNegative;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mButtonNegativeIcon;
    /** Landroid/os/Message; */
    public Object mButtonNegativeMessage;
    /** Ljava/lang/CharSequence; */
    public Object mButtonNegativeText;
    /** Landroid/widget/Button; */
    public Object mButtonNeutral;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mButtonNeutralIcon;
    /** Landroid/os/Message; */
    public Object mButtonNeutralMessage;
    /** Ljava/lang/CharSequence; */
    public Object mButtonNeutralText;
    public int mButtonPanelLayoutHint;
    public int mButtonPanelSideLayout;
    /** Landroid/widget/Button; */
    public Object mButtonPositive;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mButtonPositiveIcon;
    /** Landroid/os/Message; */
    public Object mButtonPositiveMessage;
    /** Ljava/lang/CharSequence; */
    public Object mButtonPositiveText;
    public int mCheckedItem;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/view/View; */
    public Object mCustomTitleView;
    /** Landroidx/appcompat/app/AppCompatDialog; */
    public Object mDialog;
    /** Landroid/os/Handler; */
    public Object mHandler;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mIcon;
    public int mIconId;
    /** Landroid/widget/ImageView; */
    public Object mIconView;
    public int mListItemLayout;
    public int mListLayout;
    /** Landroid/widget/ListView; */
    public Object mListView;
    /** Ljava/lang/CharSequence; */
    public Object mMessage;
    /** Landroid/widget/TextView; */
    public Object mMessageView;
    public int mMultiChoiceItemLayout;
    /** Landroidx/core/widget/NestedScrollView; */
    public Object mScrollView;
    public boolean mShowTitle;
    public int mSingleChoiceItemLayout;
    /** Ljava/lang/CharSequence; */
    public Object mTitle;
    /** Landroid/widget/TextView; */
    public Object mTitleView;
    /** Landroid/view/View; */
    public Object mView;
    public int mViewLayoutResId;
    public int mViewSpacingBottom;
    public int mViewSpacingLeft;
    public int mViewSpacingRight;
    public boolean mViewSpacingSpecified;
    public int mViewSpacingTop;
    /** Landroid/view/Window; */
    public Object mWindow;

    /** <init>(Landroid/content/Context;Landroidx/appcompat/app/AppCompatDialog;Landroid/view/Window;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA3 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.app.AlertController) self).mViewSpacingSpecified = i0;
        ((api.androidx.appcompat.app.AlertController) self).mIconId = i0;
        i1 = -1;
        ((api.androidx.appcompat.app.AlertController) self).mCheckedItem = i1;
        ((api.androidx.appcompat.app.AlertController) self).mButtonPanelLayoutHint = i0;
        o1 = api.androidx.appcompat.app.AlertController$1.$allocate();
        ((api.androidx.appcompat.app.AlertController$1) o1).$init(self);
        ((api.androidx.appcompat.app.AlertController) self).mButtonHandler = o1;
        ((api.androidx.appcompat.app.AlertController) self).mContext = arg1;
        ((api.androidx.appcompat.app.AlertController) self).mDialog = arg2;
        ((api.androidx.appcompat.app.AlertController) self).mWindow = arg3;
        arg3 = api.androidx.appcompat.app.AlertController$ButtonHandler.$allocate();
        ((api.androidx.appcompat.app.AlertController$ButtonHandler) arg3).$init(arg2);
        ((api.androidx.appcompat.app.AlertController) self).mHandler = arg3;
        arg3 = api.androidx.appcompat.R$styleable.AlertDialog;
        i1 = api.androidx.appcompat.R$attr.alertDialogStyle;
        i2 = 0;
        o2 = null;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(o2, arg3, i1, i0);
        iA3 = api.androidx.appcompat.R$styleable.AlertDialog_android_layout;
        iA3 = ((api.android.content.res.TypedArray) arg1).getResourceId(iA3, i0);
        ((api.androidx.appcompat.app.AlertController) self).mAlertDialogLayout = iA3;
        iA3 = api.androidx.appcompat.R$styleable.AlertDialog_buttonPanelSideLayout;
        iA3 = ((api.android.content.res.TypedArray) arg1).getResourceId(iA3, i0);
        ((api.androidx.appcompat.app.AlertController) self).mButtonPanelSideLayout = iA3;
        iA3 = api.androidx.appcompat.R$styleable.AlertDialog_listLayout;
        iA3 = ((api.android.content.res.TypedArray) arg1).getResourceId(iA3, i0);
        ((api.androidx.appcompat.app.AlertController) self).mListLayout = iA3;
        iA3 = api.androidx.appcompat.R$styleable.AlertDialog_multiChoiceItemLayout;
        iA3 = ((api.android.content.res.TypedArray) arg1).getResourceId(iA3, i0);
        ((api.androidx.appcompat.app.AlertController) self).mMultiChoiceItemLayout = iA3;
        iA3 = api.androidx.appcompat.R$styleable.AlertDialog_singleChoiceItemLayout;
        iA3 = ((api.android.content.res.TypedArray) arg1).getResourceId(iA3, i0);
        ((api.androidx.appcompat.app.AlertController) self).mSingleChoiceItemLayout = iA3;
        iA3 = api.androidx.appcompat.R$styleable.AlertDialog_listItemLayout;
        iA3 = ((api.android.content.res.TypedArray) arg1).getResourceId(iA3, i0);
        ((api.androidx.appcompat.app.AlertController) self).mListItemLayout = iA3;
        iA3 = api.androidx.appcompat.R$styleable.AlertDialog_showTitle;
        i1 = 1;
        iA3 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA3, i1);
        ((api.androidx.appcompat.app.AlertController) self).mShowTitle = iA3;
        iA3 = api.androidx.appcompat.R$styleable.AlertDialog_buttonIconDimen;
        iA3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(iA3, i0);
        ((api.androidx.appcompat.app.AlertController) self).mButtonIconDimen = iA3;
        ((api.android.content.res.TypedArray) arg1).recycle();
        ((api.androidx.appcompat.app.AppCompatDialog) arg2).supportRequestWindowFeature(i1);
        return;
    }

    /** canTextInput(Landroid/view/View;)Z */
    public static int canTextInput(Object arg1) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.View) arg1).onCheckIsTextEditor();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    i0 = ((api.android.view.ViewGroup) arg1).getChildCount();
                case 5:
                    if (i0 <= 0) { block = 8; continue; }
                case 6:
                    i0 = i0 + -1;
                    o3 = ((api.android.view.ViewGroup) arg1).getChildAt(i0);
                    i3 = api.androidx.appcompat.app.AlertController.canTextInput(o3);
                    if (i3 == 0) { block = 5; continue; }
                case 7:
                    return i1;
                case 8:
                    return i2;
            }
        }
    }

    /** centerButton(Landroid/widget/Button;)V */
    public static void centerButton(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.android.view.View) arg1).getLayoutParams();
        o0 = bridge.Runtime.cast(o0, api.android.widget.LinearLayout$LayoutParams.class);
        i1 = 1;
        ((api.android.widget.LinearLayout$LayoutParams) o0).gravity = i1;
        i1 = 0x3f000000;
        ((api.android.widget.LinearLayout$LayoutParams) o0).weight = Float.intBitsToFloat(i1);
        ((api.android.view.View) arg1).setLayoutParams(o0);
        return;
    }

    /** manageScrollIndicators(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V */
    public static void manageScrollIndicators(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 4;
                    i1 = 0;
                    o1 = null;
                    if (arg2 == null) { block = 5; continue; }
                case 1:
                    i2 = -1;
                    i2 = ((api.android.view.View) arg1).canScrollVertically(i2);
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    i2 = i1;
                    block = 4; continue;
                case 3:
                    i2 = i0;
                case 4:
                    ((api.android.view.View) arg2).setVisibility(i2);
                case 5:
                    if (arg3 == null) { block = 9; continue; }
                case 6:
                    iA1 = 1;
                    iA0 = ((api.android.view.View) arg1).canScrollVertically(iA1);
                    if (iA0 == 0) { block = 8; continue; }
                case 7:
                    i0 = i1;
                case 8:
                    ((api.android.view.View) arg3).setVisibility(i0);
                case 9:
                    return;
            }
        }
    }

    /** resolvePanel(Landroid/view/View;Landroid/view/View;)Landroid/view/ViewGroup; */
    public static Object resolvePanel(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    iA1 = (arg2 instanceof api.android.view.ViewStub ? 1 : 0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.android.view.ViewStub.class);
                    arg2 = ((api.android.view.ViewStub) arg2).inflate();
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.android.view.ViewGroup.class);
                    return arg2;
                case 4:
                    if (arg2 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.android.view.View) arg2).getParent();
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    ((api.android.view.ViewGroup) o0).removeView(arg2);
                case 7:
                    iA2 = (arg1 instanceof api.android.view.ViewStub ? 1 : 0);
                    if (iA2 == 0) { block = 9; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewStub.class);
                    arg1 = ((api.android.view.ViewStub) arg1).inflate();
                case 9:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    return arg1;
            }
        }
    }

    /** selectContentView()I */
    public static int selectContentView(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.app.AlertController) self).mButtonPanelSideLayout;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.app.AlertController) self).mAlertDialogLayout;
                    return i0;
                case 2:
                    i1 = ((api.androidx.appcompat.app.AlertController) self).mButtonPanelLayoutHint;
                    i2 = 1;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    i0 = ((api.androidx.appcompat.app.AlertController) self).mAlertDialogLayout;
                    return i0;
            }
        }
    }

    /** setScrollIndicators(Landroid/view/ViewGroup;Landroid/view/View;II)V */
    public static void setScrollIndicators(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mWindow;
                    i1 = api.androidx.appcompat.R$id.scrollIndicatorUp;
                    o0 = ((api.android.view.Window) o0).findViewById(i1);
                    o1 = ((api.androidx.appcompat.app.AlertController) self).mWindow;
                    i2 = api.androidx.appcompat.R$id.scrollIndicatorDown;
                    o1 = ((api.android.view.Window) o1).findViewById(i2);
                    api.androidx.core.view.ViewCompat.setScrollIndicators(arg2, arg3, arg4);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.ViewGroup) arg1).removeView(o0);
                case 2:
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.view.ViewGroup) arg1).removeView(o1);
                case 4:
                    return;
            }
        }
    }

    /** setupButtons(Landroid/view/ViewGroup;)V */
    public static void setupButtons(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x1020019;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
                    ((api.androidx.appcompat.app.AlertController) self).mButtonPositive = o0;
                    o1 = ((api.androidx.appcompat.app.AlertController) self).mButtonHandler;
                    ((api.android.view.View) o0).setOnClickListener(o1);
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mButtonPositiveText;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    i1 = 8;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mButtonPositiveIcon;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mButtonPositive;
                    ((api.android.view.View) o0).setVisibility(i1);
                    i0 = i4;
                    block = 6; continue;
                case 3:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mButtonPositive;
                    o5 = ((api.androidx.appcompat.app.AlertController) self).mButtonPositiveText;
                    ((api.android.widget.TextView) o0).setText(o5);
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mButtonPositiveIcon;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i5 = ((api.androidx.appcompat.app.AlertController) self).mButtonIconDimen;
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(i4, i4, i5, i5);
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mButtonPositive;
                    o5 = ((api.androidx.appcompat.app.AlertController) self).mButtonPositiveIcon;
                    ((api.android.widget.TextView) o0).setCompoundDrawables(o5, o2, o2, o2);
                case 5:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mButtonPositive;
                    ((api.android.view.View) o0).setVisibility(i4);
                    i0 = i3;
                case 6:
                    i5 = 0x102001a;
                    o5 = ((api.android.view.View) arg1).findViewById(i5);
                    o5 = bridge.Runtime.cast(o5, api.android.widget.Button.class);
                    ((api.androidx.appcompat.app.AlertController) self).mButtonNegative = o5;
                    o6 = ((api.androidx.appcompat.app.AlertController) self).mButtonHandler;
                    ((api.android.view.View) o5).setOnClickListener(o6);
                    o5 = ((api.androidx.appcompat.app.AlertController) self).mButtonNegativeText;
                    i5 = api.android.text.TextUtils.isEmpty(o5);
                    if (i5 == 0) { block = 9; continue; }
                case 7:
                    o5 = ((api.androidx.appcompat.app.AlertController) self).mButtonNegativeIcon;
                    if (o5 != null) { block = 9; continue; }
                case 8:
                    o5 = ((api.androidx.appcompat.app.AlertController) self).mButtonNegative;
                    ((api.android.view.View) o5).setVisibility(i1);
                    block = 12; continue;
                case 9:
                    o5 = ((api.androidx.appcompat.app.AlertController) self).mButtonNegative;
                    o6 = ((api.androidx.appcompat.app.AlertController) self).mButtonNegativeText;
                    ((api.android.widget.TextView) o5).setText(o6);
                    o5 = ((api.androidx.appcompat.app.AlertController) self).mButtonNegativeIcon;
                    if (o5 == null) { block = 11; continue; }
                case 10:
                    i6 = ((api.androidx.appcompat.app.AlertController) self).mButtonIconDimen;
                    ((api.android.graphics.drawable.Drawable) o5).setBounds(i4, i4, i6, i6);
                    o5 = ((api.androidx.appcompat.app.AlertController) self).mButtonNegative;
                    o6 = ((api.androidx.appcompat.app.AlertController) self).mButtonNegativeIcon;
                    ((api.android.widget.TextView) o5).setCompoundDrawables(o6, o2, o2, o2);
                case 11:
                    o5 = ((api.androidx.appcompat.app.AlertController) self).mButtonNegative;
                    ((api.android.view.View) o5).setVisibility(i4);
                    i0 = i0 | 2;
                case 12:
                    i5 = 0x102001b;
                    o5 = ((api.android.view.View) arg1).findViewById(i5);
                    o5 = bridge.Runtime.cast(o5, api.android.widget.Button.class);
                    ((api.androidx.appcompat.app.AlertController) self).mButtonNeutral = o5;
                    o6 = ((api.androidx.appcompat.app.AlertController) self).mButtonHandler;
                    ((api.android.view.View) o5).setOnClickListener(o6);
                    o5 = ((api.androidx.appcompat.app.AlertController) self).mButtonNeutralText;
                    i5 = api.android.text.TextUtils.isEmpty(o5);
                    if (i5 == 0) { block = 15; continue; }
                case 13:
                    o5 = ((api.androidx.appcompat.app.AlertController) self).mButtonNeutralIcon;
                    if (o5 != null) { block = 15; continue; }
                case 14:
                    o2 = ((api.androidx.appcompat.app.AlertController) self).mButtonNeutral;
                    ((api.android.view.View) o2).setVisibility(i1);
                    block = 18; continue;
                case 15:
                    o5 = ((api.androidx.appcompat.app.AlertController) self).mButtonNeutral;
                    o6 = ((api.androidx.appcompat.app.AlertController) self).mButtonNeutralText;
                    ((api.android.widget.TextView) o5).setText(o6);
                    o5 = ((api.androidx.appcompat.app.AlertController) self).mButtonNeutralIcon;
                    if (o5 == null) { block = 17; continue; }
                case 16:
                    i6 = ((api.androidx.appcompat.app.AlertController) self).mButtonIconDimen;
                    ((api.android.graphics.drawable.Drawable) o5).setBounds(i4, i4, i6, i6);
                    o5 = ((api.androidx.appcompat.app.AlertController) self).mButtonNeutral;
                    o6 = ((api.androidx.appcompat.app.AlertController) self).mButtonNeutralIcon;
                    ((api.android.widget.TextView) o5).setCompoundDrawables(o6, o2, o2, o2);
                case 17:
                    o2 = ((api.androidx.appcompat.app.AlertController) self).mButtonNeutral;
                    ((api.android.view.View) o2).setVisibility(i4);
                    i0 = i0 | 4;
                case 18:
                    o2 = ((api.androidx.appcompat.app.AlertController) self).mContext;
                    i2 = api.androidx.appcompat.app.AlertController.shouldCenterSingleButton(o2);
                    if (i2 == 0) { block = 25; continue; }
                case 19:
                    if (i0 != i3) { block = 21; continue; }
                case 20:
                    o2 = ((api.androidx.appcompat.app.AlertController) self).mButtonPositive;
                    ((api.androidx.appcompat.app.AlertController) self).centerButton(o2);
                    block = 25; continue;
                case 21:
                    i2 = 2;
                    if (i0 != i2) { block = 23; continue; }
                case 22:
                    o2 = ((api.androidx.appcompat.app.AlertController) self).mButtonNegative;
                    ((api.androidx.appcompat.app.AlertController) self).centerButton(o2);
                    block = 25; continue;
                case 23:
                    i2 = 4;
                    if (i0 != i2) { block = 25; continue; }
                case 24:
                    o2 = ((api.androidx.appcompat.app.AlertController) self).mButtonNeutral;
                    ((api.androidx.appcompat.app.AlertController) self).centerButton(o2);
                case 25:
                    if (i0 == 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    ((api.android.view.View) arg1).setVisibility(i1);
                case 28:
                    return;
            }
        }
    }

    /** setupContent(Landroid/view/ViewGroup;)V */
    public static void setupContent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mWindow;
                    i1 = api.androidx.appcompat.R$id.scrollView;
                    o0 = ((api.android.view.Window) o0).findViewById(i1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.widget.NestedScrollView.class);
                    ((api.androidx.appcompat.app.AlertController) self).mScrollView = o0;
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setFocusable(i1);
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mScrollView;
                    ((api.androidx.core.widget.NestedScrollView) o0).setNestedScrollingEnabled(i1);
                    i0 = 0x102000b;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    ((api.androidx.appcompat.app.AlertController) self).mMessageView = o0;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.appcompat.app.AlertController) self).mMessage;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.widget.TextView) o0).setText(o1);
                    block = 7; continue;
                case 4:
                    i1 = 8;
                    ((api.android.view.View) o0).setVisibility(i1);
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mScrollView;
                    o2 = ((api.androidx.appcompat.app.AlertController) self).mMessageView;
                    ((api.android.view.ViewGroup) o0).removeView(o2);
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mListView;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.appcompat.app.AlertController) self).mScrollView;
                    arg1 = ((api.android.view.View) arg1).getParent();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mScrollView;
                    i0 = ((api.android.view.ViewGroup) arg1).indexOfChild(o0);
                    ((api.android.view.ViewGroup) arg1).removeViewAt(i0);
                    o1 = ((api.androidx.appcompat.app.AlertController) self).mListView;
                    o2 = api.android.view.ViewGroup$LayoutParams.$allocate();
                    i3 = -1;
                    ((api.android.view.ViewGroup$LayoutParams) o2).$init(i3, i3);
                    ((api.android.view.ViewGroup) arg1).addView(o1, i0, o2);
                    block = 7; continue;
                case 6:
                    ((api.android.view.View) arg1).setVisibility(i1);
                case 7:
                    return;
            }
        }
    }

    /** setupCustomContent(Landroid/view/ViewGroup;)V */
    public static void setupCustomContent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mView;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    i0 = ((api.androidx.appcompat.app.AlertController) self).mViewLayoutResId;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mContext;
                    o0 = api.android.view.LayoutInflater.from(o0);
                    i2 = ((api.androidx.appcompat.app.AlertController) self).mViewLayoutResId;
                    o0 = ((api.android.view.LayoutInflater) o0).inflate(i2, arg1, i1);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    i1 = 1;
                case 7:
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    i2 = api.androidx.appcompat.app.AlertController.canTextInput(o0);
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.appcompat.app.AlertController) self).mWindow;
                    i3 = 0x20000;
                    ((api.android.view.Window) o2).setFlags(i3, i3);
                case 10:
                    if (i1 == 0) { block = 15; continue; }
                case 11:
                    o1 = ((api.androidx.appcompat.app.AlertController) self).mWindow;
                    i2 = api.androidx.appcompat.R$id.custom;
                    o1 = ((api.android.view.Window) o1).findViewById(i2);
                    o1 = bridge.Runtime.cast(o1, api.android.widget.FrameLayout.class);
                    o2 = api.android.view.ViewGroup$LayoutParams.$allocate();
                    i3 = -1;
                    ((api.android.view.ViewGroup$LayoutParams) o2).$init(i3, i3);
                    ((api.android.view.ViewGroup) o1).addView(o0, o2);
                    i0 = ((api.androidx.appcompat.app.AlertController) self).mViewSpacingSpecified;
                    if (i0 == 0) { block = 13; continue; }
                case 12:
                    i0 = ((api.androidx.appcompat.app.AlertController) self).mViewSpacingLeft;
                    i2 = ((api.androidx.appcompat.app.AlertController) self).mViewSpacingTop;
                    i3 = ((api.androidx.appcompat.app.AlertController) self).mViewSpacingRight;
                    i4 = ((api.androidx.appcompat.app.AlertController) self).mViewSpacingBottom;
                    ((api.android.view.View) o1).setPadding(i0, i2, i3, i4);
                case 13:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mListView;
                    if (o0 == null) { block = 16; continue; }
                case 14:
                    arg1 = ((api.android.view.View) arg1).getLayoutParams();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.LinearLayoutCompat$LayoutParams.class);
                    i0 = 0;
                    o0 = null;
                    ((api.android.widget.LinearLayout$LayoutParams) arg1).weight = Float.intBitsToFloat(i0);
                    block = 16; continue;
                case 15:
                    i0 = 8;
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 16:
                    return;
            }
        }
    }

    /** setupTitle(Landroid/view/ViewGroup;)V */
    public static void setupTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mCustomTitleView;
                    i1 = 8;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.android.view.ViewGroup$LayoutParams.$allocate();
                    i2 = -1;
                    i3 = -2;
                    ((api.android.view.ViewGroup$LayoutParams) o0).$init(i2, i3);
                    o2 = ((api.androidx.appcompat.app.AlertController) self).mCustomTitleView;
                    i3 = 0;
                    o3 = null;
                    ((api.android.view.ViewGroup) arg1).addView(o2, i3, o0);
                    arg1 = ((api.androidx.appcompat.app.AlertController) self).mWindow;
                    i0 = api.androidx.appcompat.R$id.title_template;
                    arg1 = ((api.android.view.Window) arg1).findViewById(i0);
                    ((api.android.view.View) arg1).setVisibility(i1);
                    block = 10; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mWindow;
                    i2 = 0x1020006;
                    o0 = ((api.android.view.Window) o0).findViewById(i2);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    ((api.androidx.appcompat.app.AlertController) self).mIconView = o0;
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mTitle;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 9; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.app.AlertController) self).mShowTitle;
                    if (i0 == 0) { block = 9; continue; }
                case 4:
                    arg1 = ((api.androidx.appcompat.app.AlertController) self).mWindow;
                    i0 = api.androidx.appcompat.R$id.alertTitle;
                    arg1 = ((api.android.view.Window) arg1).findViewById(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    ((api.androidx.appcompat.app.AlertController) self).mTitleView = arg1;
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mTitle;
                    ((api.android.widget.TextView) arg1).setText(o0);
                    iA1 = ((api.androidx.appcompat.app.AlertController) self).mIconId;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mIconView;
                    ((api.android.widget.ImageView) o0).setImageResource(iA1);
                    block = 10; continue;
                case 6:
                    arg1 = ((api.androidx.appcompat.app.AlertController) self).mIcon;
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mIconView;
                    ((api.android.widget.ImageView) o0).setImageDrawable(arg1);
                    block = 10; continue;
                case 8:
                    arg1 = ((api.androidx.appcompat.app.AlertController) self).mTitleView;
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mIconView;
                    i0 = ((api.android.view.View) o0).getPaddingLeft();
                    o2 = ((api.androidx.appcompat.app.AlertController) self).mIconView;
                    i2 = ((api.android.view.View) o2).getPaddingTop();
                    o3 = ((api.androidx.appcompat.app.AlertController) self).mIconView;
                    i3 = ((api.android.view.View) o3).getPaddingRight();
                    o4 = ((api.androidx.appcompat.app.AlertController) self).mIconView;
                    i4 = ((api.android.view.View) o4).getPaddingBottom();
                    ((api.android.widget.TextView) arg1).setPadding(i0, i2, i3, i4);
                    arg1 = ((api.androidx.appcompat.app.AlertController) self).mIconView;
                    ((api.android.widget.ImageView) arg1).setVisibility(i1);
                    block = 10; continue;
                case 9:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mWindow;
                    i2 = api.androidx.appcompat.R$id.title_template;
                    o0 = ((api.android.view.Window) o0).findViewById(i2);
                    ((api.android.view.View) o0).setVisibility(i1);
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mIconView;
                    ((api.android.widget.ImageView) o0).setVisibility(i1);
                    ((api.android.view.View) arg1).setVisibility(i1);
                case 10:
                    return;
            }
        }
    }

    /** setupView()V */
    public static void setupView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mWindow;
                    i1 = api.androidx.appcompat.R$id.parentPanel;
                    o0 = ((api.android.view.Window) o0).findViewById(i1);
                    i1 = api.androidx.appcompat.R$id.topPanel;
                    o1 = ((api.android.view.View) o0).findViewById(i1);
                    i2 = api.androidx.appcompat.R$id.contentPanel;
                    o2 = ((api.android.view.View) o0).findViewById(i2);
                    i3 = api.androidx.appcompat.R$id.buttonPanel;
                    o3 = ((api.android.view.View) o0).findViewById(i3);
                    i4 = api.androidx.appcompat.R$id.customPanel;
                    o0 = ((api.android.view.View) o0).findViewById(i4);
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    ((api.androidx.appcompat.app.AlertController) self).setupCustomContent(o0);
                    i4 = api.androidx.appcompat.R$id.topPanel;
                    o4 = ((api.android.view.View) o0).findViewById(i4);
                    i5 = api.androidx.appcompat.R$id.contentPanel;
                    o5 = ((api.android.view.View) o0).findViewById(i5);
                    i6 = api.androidx.appcompat.R$id.buttonPanel;
                    o6 = ((api.android.view.View) o0).findViewById(i6);
                    o1 = ((api.androidx.appcompat.app.AlertController) self).resolvePanel(o4, o1);
                    o2 = ((api.androidx.appcompat.app.AlertController) self).resolvePanel(o5, o2);
                    o3 = ((api.androidx.appcompat.app.AlertController) self).resolvePanel(o6, o3);
                    ((api.androidx.appcompat.app.AlertController) self).setupContent(o2);
                    ((api.androidx.appcompat.app.AlertController) self).setupButtons(o3);
                    ((api.androidx.appcompat.app.AlertController) self).setupTitle(o1);
                    i0 = ((api.android.view.View) o0).getVisibility();
                    i4 = 8;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    if (i0 == i4) { block = 2; continue; }
                case 1:
                    i0 = i5;
                    block = 3; continue;
                case 2:
                    i0 = i6;
                case 3:
                    if (o1 == null) { block = 6; continue; }
                case 4:
                    i7 = ((api.android.view.View) o1).getVisibility();
                    if (i7 == i4) { block = 6; continue; }
                case 5:
                    i7 = i5;
                    block = 7; continue;
                case 6:
                    i7 = i6;
                case 7:
                    if (o3 == null) { block = 10; continue; }
                case 8:
                    i3 = ((api.android.view.View) o3).getVisibility();
                    if (i3 == i4) { block = 10; continue; }
                case 9:
                    i3 = i5;
                    block = 11; continue;
                case 10:
                    i3 = i6;
                case 11:
                    if (i3 != 0) { block = 15; continue; }
                case 12:
                    if (o2 == null) { block = 15; continue; }
                case 13:
                    i4 = api.androidx.appcompat.R$id.textSpacerNoButtons;
                    o4 = ((api.android.view.View) o2).findViewById(i4);
                    if (o4 == null) { block = 15; continue; }
                case 14:
                    ((api.android.view.View) o4).setVisibility(i6);
                case 15:
                    if (i7 == 0) { block = 25; continue; }
                case 16:
                    o4 = ((api.androidx.appcompat.app.AlertController) self).mScrollView;
                    if (o4 == null) { block = 18; continue; }
                case 17:
                    ((api.android.view.ViewGroup) o4).setClipToPadding(i5);
                case 18:
                    o4 = ((api.androidx.appcompat.app.AlertController) self).mMessage;
                    if (o4 != null) { block = 22; continue; }
                case 19:
                    o4 = ((api.androidx.appcompat.app.AlertController) self).mListView;
                    if (o4 == null) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    i1 = 0;
                    o1 = null;
                    block = 23; continue;
                case 22:
                    i4 = api.androidx.appcompat.R$id.titleDividerNoCustom;
                    o1 = ((api.android.view.View) o1).findViewById(i4);
                case 23:
                    if (o1 == null) { block = 28; continue; }
                case 24:
                    ((api.android.view.View) o1).setVisibility(i6);
                    block = 28; continue;
                case 25:
                    if (o2 == null) { block = 28; continue; }
                case 26:
                    i1 = api.androidx.appcompat.R$id.textSpacerNoTitle;
                    o1 = ((api.android.view.View) o2).findViewById(i1);
                    if (o1 == null) { block = 28; continue; }
                case 27:
                    ((api.android.view.View) o1).setVisibility(i6);
                case 28:
                    o1 = ((api.androidx.appcompat.app.AlertController) self).mListView;
                    i4 = (o1 instanceof api.androidx.appcompat.app.AlertController$RecycleListView ? 1 : 0);
                    if (i4 == 0) { block = 30; continue; }
                case 29:
                    o1 = bridge.Runtime.cast(o1, api.androidx.appcompat.app.AlertController$RecycleListView.class);
                    ((api.androidx.appcompat.app.AlertController$RecycleListView) o1).setHasDecor(i7, i3);
                case 30:
                    if (i0 != 0) { block = 38; continue; }
                case 31:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mListView;
                    if (o0 == null) { block = 33; continue; }
                case 32:
                    block = 34; continue;
                case 33:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mScrollView;
                case 34:
                    if (o0 == null) { block = 38; continue; }
                case 35:
                    if (i3 == 0) { block = 37; continue; }
                case 36:
                    i6 = 2;
                case 37:
                    i1 = i7 | i6;
                    i3 = 3;
                    ((api.androidx.appcompat.app.AlertController) self).setScrollIndicators(o2, o0, i1, i3);
                case 38:
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mListView;
                    if (o0 == null) { block = 42; continue; }
                case 39:
                    o1 = ((api.androidx.appcompat.app.AlertController) self).mAdapter;
                    if (o1 == null) { block = 42; continue; }
                case 40:
                    ((api.android.widget.ListView) o0).setAdapter(o1);
                    i1 = ((api.androidx.appcompat.app.AlertController) self).mCheckedItem;
                    i2 = -1;
                    if (i1 <= i2) { block = 42; continue; }
                case 41:
                    ((api.android.widget.AbsListView) o0).setItemChecked(i1, i5);
                    ((api.android.widget.ListView) o0).setSelection(i1);
                case 42:
                    return;
            }
        }
    }

    /** shouldCenterSingleButton(Landroid/content/Context;)Z */
    public static int shouldCenterSingleButton(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    arg1 = ((api.android.content.Context) arg1).getTheme();
                    i1 = api.androidx.appcompat.R$attr.alertDialogCenterButtons;
                    i2 = 1;
                    ((api.android.content.res.Resources$Theme) arg1).resolveAttribute(i1, o0, i2);
                    iA0 = ((api.android.util.TypedValue) o0).data;
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    return i2;
            }
        }
    }

    /** getButton(I)Landroid/widget/Button; */
    public static Object getButton(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -3;
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    i0 = -2;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = -1;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 4:
                    oA1 = ((api.androidx.appcompat.app.AlertController) self).mButtonPositive;
                    return oA1;
                case 5:
                    oA1 = ((api.androidx.appcompat.app.AlertController) self).mButtonNegative;
                    return oA1;
                case 6:
                    oA1 = ((api.androidx.appcompat.app.AlertController) self).mButtonNeutral;
                    return oA1;
            }
        }
    }

    /** getIconAttributeResId(I)I */
    public static int getIconAttributeResId(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.android.util.TypedValue.$allocate();
        ((api.android.util.TypedValue) o0).$init();
        o1 = ((api.androidx.appcompat.app.AlertController) self).mContext;
        o1 = ((api.android.content.Context) o1).getTheme();
        i2 = 1;
        ((api.android.content.res.Resources$Theme) o1).resolveAttribute(arg1, o0, i2);
        arg1 = ((api.android.util.TypedValue) o0).resourceId;
        return arg1;
    }

    /** getListView()Landroid/widget/ListView; */
    public static Object getListView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertController) self).mListView;
        return o0;
    }

    /** installContent()V */
    public static void installContent(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        i0 = ((api.androidx.appcompat.app.AlertController) self).selectContentView();
        o1 = ((api.androidx.appcompat.app.AlertController) self).mDialog;
        ((api.androidx.appcompat.app.AppCompatDialog) o1).setContentView(i0);
        ((api.androidx.appcompat.app.AlertController) self).setupView();
        return;
    }

    /** onKeyDown(ILandroid/view/KeyEvent;)Z */
    public static int onKeyDown(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.appcompat.app.AlertController) self).mScrollView;
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.androidx.core.widget.NestedScrollView) oA1).executeKeyEvent(arg2);
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** onKeyUp(ILandroid/view/KeyEvent;)Z */
    public static int onKeyUp(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.appcompat.app.AlertController) self).mScrollView;
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.androidx.core.widget.NestedScrollView) oA1).executeKeyEvent(arg2);
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = 1;
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** setButton(ILjava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;Landroid/os/Message;Landroid/graphics/drawable/Drawable;)V */
    public static void setButton(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object oA1 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 != null) { block = 3; continue; }
                case 1:
                    if (arg3 == null) { block = 3; continue; }
                case 2:
                    arg4 = ((api.androidx.appcompat.app.AlertController) self).mHandler;
                    arg4 = ((api.android.os.Handler) arg4).obtainMessage(arg1, arg3);
                case 3:
                    iA3 = -3;
                    if (arg1 == iA3) { block = 9; continue; }
                case 4:
                    iA3 = -2;
                    if (arg1 == iA3) { block = 8; continue; }
                case 5:
                    iA3 = -1;
                    if (arg1 != iA3) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.app.AlertController) self).mButtonPositiveText = arg2;
                    ((api.androidx.appcompat.app.AlertController) self).mButtonPositiveMessage = arg4;
                    ((api.androidx.appcompat.app.AlertController) self).mButtonPositiveIcon = arg5;
                    block = 10; continue;
                case 7:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Button does not exist";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(arg2);
                    throw (Throwable) oA1;
                case 8:
                    ((api.androidx.appcompat.app.AlertController) self).mButtonNegativeText = arg2;
                    ((api.androidx.appcompat.app.AlertController) self).mButtonNegativeMessage = arg4;
                    ((api.androidx.appcompat.app.AlertController) self).mButtonNegativeIcon = arg5;
                    block = 10; continue;
                case 9:
                    ((api.androidx.appcompat.app.AlertController) self).mButtonNeutralText = arg2;
                    ((api.androidx.appcompat.app.AlertController) self).mButtonNeutralMessage = arg4;
                    ((api.androidx.appcompat.app.AlertController) self).mButtonNeutralIcon = arg5;
                case 10:
                    return;
            }
        }
    }

    /** setButtonPanelLayoutHint(I)V */
    public static void setButtonPanelLayoutHint(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.app.AlertController) self).mButtonPanelLayoutHint = arg1;
        return;
    }

    /** setCustomTitle(Landroid/view/View;)V */
    public static void setCustomTitle(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.app.AlertController) self).mCustomTitleView = arg1;
        return;
    }

    /** setIcon(I)V */
    public static void setIcon(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.AlertController) self).mIcon = o0;
                    ((api.androidx.appcompat.app.AlertController) self).mIconId = arg1;
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mIconView;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = 0;
                    oA1 = null;
                    ((api.android.widget.ImageView) o0).setVisibility(arg1);
                    oA1 = ((api.androidx.appcompat.app.AlertController) self).mIconView;
                    i0 = ((api.androidx.appcompat.app.AlertController) self).mIconId;
                    ((api.android.widget.ImageView) oA1).setImageResource(i0);
                    block = 4; continue;
                case 3:
                    arg1 = 8;
                    ((api.android.widget.ImageView) o0).setVisibility(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setIcon$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AlertController) self).mIcon = arg1;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.app.AlertController) self).mIconId = i0;
                    o1 = ((api.androidx.appcompat.app.AlertController) self).mIconView;
                    if (o1 == null) { block = 4; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    ((api.android.widget.ImageView) o1).setVisibility(i0);
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mIconView;
                    ((api.android.widget.ImageView) o0).setImageDrawable(arg1);
                    block = 4; continue;
                case 3:
                    iA1 = 8;
                    ((api.android.widget.ImageView) o1).setVisibility(iA1);
                case 4:
                    return;
            }
        }
    }

    /** setMessage(Ljava/lang/CharSequence;)V */
    public static void setMessage(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AlertController) self).mMessage = arg1;
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mMessageView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setText(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setTitle(Ljava/lang/CharSequence;)V */
    public static void setTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.app.AlertController) self).mTitle = arg1;
                    o0 = ((api.androidx.appcompat.app.AlertController) self).mTitleView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setText(arg1);
                case 2:
                    return;
            }
        }
    }

    /** setView(I)V */
    public static void setView(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.app.AlertController) self).mView = o0;
        ((api.androidx.appcompat.app.AlertController) self).mViewLayoutResId = arg1;
        arg1 = 0;
        oA1 = null;
        ((api.androidx.appcompat.app.AlertController) self).mViewSpacingSpecified = arg1;
        return;
    }

    /** setView(Landroid/view/View;)V */
    public static void setView$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.app.AlertController) self).mView = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.app.AlertController) self).mViewLayoutResId = iA1;
        ((api.androidx.appcompat.app.AlertController) self).mViewSpacingSpecified = iA1;
        return;
    }

    /** setView(Landroid/view/View;IIII)V */
    public static void setView$3(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.app.AlertController) self).mView = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.app.AlertController) self).mViewLayoutResId = iA1;
        iA1 = 1;
        ((api.androidx.appcompat.app.AlertController) self).mViewSpacingSpecified = iA1;
        ((api.androidx.appcompat.app.AlertController) self).mViewSpacingLeft = arg2;
        ((api.androidx.appcompat.app.AlertController) self).mViewSpacingTop = arg3;
        ((api.androidx.appcompat.app.AlertController) self).mViewSpacingRight = arg4;
        ((api.androidx.appcompat.app.AlertController) self).mViewSpacingBottom = arg5;
        return;
    }
}
