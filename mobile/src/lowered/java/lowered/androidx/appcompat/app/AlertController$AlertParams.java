package lowered.androidx.appcompat.app;

/** AlertController.java (androidx.appcompat.app.AlertController$AlertParams) */
public final class AlertController$AlertParams {
    /** Landroid/widget/ListAdapter; */
    public Object mAdapter;
    public boolean mCancelable;
    public int mCheckedItem;
    /** [Z */
    public boolean[] mCheckedItems;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/database/Cursor; */
    public Object mCursor;
    /** Landroid/view/View; */
    public Object mCustomTitleView;
    public boolean mForceInverseBackground;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mIcon;
    public int mIconAttrId;
    public int mIconId;
    /** Landroid/view/LayoutInflater; */
    public Object mInflater;
    public String mIsCheckedColumn;
    public boolean mIsMultiChoice;
    public boolean mIsSingleChoice;
    /** [Ljava/lang/CharSequence; */
    public Object[] mItems;
    public String mLabelColumn;
    /** Ljava/lang/CharSequence; */
    public Object mMessage;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mNegativeButtonIcon;
    /** Landroid/content/DialogInterface$OnClickListener; */
    public Object mNegativeButtonListener;
    /** Ljava/lang/CharSequence; */
    public Object mNegativeButtonText;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mNeutralButtonIcon;
    /** Landroid/content/DialogInterface$OnClickListener; */
    public Object mNeutralButtonListener;
    /** Ljava/lang/CharSequence; */
    public Object mNeutralButtonText;
    /** Landroid/content/DialogInterface$OnCancelListener; */
    public Object mOnCancelListener;
    /** Landroid/content/DialogInterface$OnMultiChoiceClickListener; */
    public Object mOnCheckboxClickListener;
    /** Landroid/content/DialogInterface$OnClickListener; */
    public Object mOnClickListener;
    /** Landroid/content/DialogInterface$OnDismissListener; */
    public Object mOnDismissListener;
    /** Landroid/widget/AdapterView$OnItemSelectedListener; */
    public Object mOnItemSelectedListener;
    /** Landroid/content/DialogInterface$OnKeyListener; */
    public Object mOnKeyListener;
    /** Landroidx/appcompat/app/AlertController$AlertParams$OnPrepareListViewListener; */
    public Object mOnPrepareListViewListener;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mPositiveButtonIcon;
    /** Landroid/content/DialogInterface$OnClickListener; */
    public Object mPositiveButtonListener;
    /** Ljava/lang/CharSequence; */
    public Object mPositiveButtonText;
    public boolean mRecycleOnMeasure;
    /** Ljava/lang/CharSequence; */
    public Object mTitle;
    /** Landroid/view/View; */
    public Object mView;
    public int mViewLayoutResId;
    public int mViewSpacingBottom;
    public int mViewSpacingLeft;
    public int mViewSpacingRight;
    public boolean mViewSpacingSpecified;
    public int mViewSpacingTop;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.app.AlertController$AlertParams) self).mIconId = i0;
        ((api.androidx.appcompat.app.AlertController$AlertParams) self).mIconAttrId = i0;
        ((api.androidx.appcompat.app.AlertController$AlertParams) self).mViewSpacingSpecified = i0;
        i0 = -1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) self).mCheckedItem = i0;
        i0 = 1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) self).mRecycleOnMeasure = i0;
        ((api.androidx.appcompat.app.AlertController$AlertParams) self).mContext = arg1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) self).mCancelable = i0;
        o0 = "layout_inflater";
        arg1 = ((api.android.content.Context) arg1).getSystemService(o0);
        arg1 = bridge.Runtime.cast(arg1, api.android.view.LayoutInflater.class);
        ((api.androidx.appcompat.app.AlertController$AlertParams) self).mInflater = arg1;
        return;
    }

    /** createListView(Landroidx/appcompat/app/AlertController;)V */
    public static void createListView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mInflater;
                    i1 = ((api.androidx.appcompat.app.AlertController) arg1).mListLayout;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.android.view.LayoutInflater) o0).inflate(i1, o2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.app.AlertController$RecycleListView.class);
                    i1 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mIsMultiChoice;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mCursor;
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o8 = api.androidx.appcompat.app.AlertController$AlertParams$1.$allocate();
                    o3 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mContext;
                    i4 = ((api.androidx.appcompat.app.AlertController) arg1).mMultiChoiceItemLayout;
                    i5 = 0x1020014;
                    o6 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mItems;
                    o1 = o8;
                    o2 = self;
                    o7 = o0;
                    ((api.androidx.appcompat.app.AlertController$AlertParams$1) o1).$init(o2, o3, i4, i5, o6, o7);
                    block = 13; continue;
                case 3:
                    o8 = api.androidx.appcompat.app.AlertController$AlertParams$2.$allocate();
                    o3 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mContext;
                    o4 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mCursor;
                    i5 = 0;
                    o5 = null;
                    o1 = o8;
                    o2 = self;
                    o6 = o0;
                    o7 = arg1;
                    ((api.androidx.appcompat.app.AlertController$AlertParams$2) o1).$init(o2, o3, o4, i5, o6, o7);
                    block = 13; continue;
                case 4:
                    i1 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mIsSingleChoice;
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    i1 = ((api.androidx.appcompat.app.AlertController) arg1).mSingleChoiceItemLayout;
                case 6:
                    i4 = i1;
                    block = 8; continue;
                case 7:
                    i1 = ((api.androidx.appcompat.app.AlertController) arg1).mListItemLayout;
                    block = 6; continue;
                case 8:
                    o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mCursor;
                    i2 = 0x1020014;
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    o8 = api.android.widget.SimpleCursorAdapter.$allocate();
                    o3 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mContext;
                    o5 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mCursor;
                    o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mLabelColumn;
                    o6 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    o7 = new int[] {i2};
                    o2 = o8;
                    ((api.android.widget.SimpleCursorAdapter) o2).$init(o3, i4, o5, o6, o7);
                    block = 13; continue;
                case 10:
                    o8 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mAdapter;
                    if (o8 == null) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o8 = api.androidx.appcompat.app.AlertController$CheckedItemAdapter.$allocate();
                    o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mContext;
                    o3 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mItems;
                    ((api.androidx.appcompat.app.AlertController$CheckedItemAdapter) o8).$init(o1, i4, i2, o3);
                case 13:
                    o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mOnPrepareListViewListener;
                    if (o1 == null) { block = 15; continue; }
                case 14:
                    ((api.androidx.appcompat.app.AlertController$AlertParams$OnPrepareListViewListener) o1).onPrepareListView(o0);
                case 15:
                    ((api.androidx.appcompat.app.AlertController) arg1).mAdapter = o8;
                    i1 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mCheckedItem;
                    ((api.androidx.appcompat.app.AlertController) arg1).mCheckedItem = i1;
                    o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mOnClickListener;
                    if (o1 == null) { block = 17; continue; }
                case 16:
                    o1 = api.androidx.appcompat.app.AlertController$AlertParams$3.$allocate();
                    ((api.androidx.appcompat.app.AlertController$AlertParams$3) o1).$init(self, arg1);
                    ((api.android.widget.AdapterView) o0).setOnItemClickListener(o1);
                    block = 19; continue;
                case 17:
                    o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mOnCheckboxClickListener;
                    if (o1 == null) { block = 19; continue; }
                case 18:
                    o1 = api.androidx.appcompat.app.AlertController$AlertParams$4.$allocate();
                    ((api.androidx.appcompat.app.AlertController$AlertParams$4) o1).$init(self, o0, arg1);
                    ((api.android.widget.AdapterView) o0).setOnItemClickListener(o1);
                case 19:
                    o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mOnItemSelectedListener;
                    if (o1 == null) { block = 21; continue; }
                case 20:
                    ((api.android.widget.AdapterView) o0).setOnItemSelectedListener(o1);
                case 21:
                    i1 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mIsSingleChoice;
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    i1 = 1;
                    ((api.android.widget.AbsListView) o0).setChoiceMode(i1);
                    block = 25; continue;
                case 23:
                    i1 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mIsMultiChoice;
                    if (i1 == 0) { block = 25; continue; }
                case 24:
                    i1 = 2;
                    ((api.android.widget.AbsListView) o0).setChoiceMode(i1);
                case 25:
                    ((api.androidx.appcompat.app.AlertController) arg1).mListView = o0;
                    return;
            }
        }
    }

    /** apply(Landroidx/appcompat/app/AlertController;)V */
    public static void apply(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mCustomTitleView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.app.AlertController) arg1).setCustomTitle(o0);
                    block = 10; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mTitle;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.app.AlertController) arg1).setTitle(o0);
                case 4:
                    o0 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mIcon;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.app.AlertController) arg1).setIcon(o0);
                case 6:
                    i0 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mIconId;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.appcompat.app.AlertController) arg1).setIcon(i0);
                case 8:
                    i0 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mIconAttrId;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i0 = ((api.androidx.appcompat.app.AlertController) arg1).getIconAttributeResId(i0);
                    ((api.androidx.appcompat.app.AlertController) arg1).setIcon(i0);
                case 10:
                    o0 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mMessage;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    ((api.androidx.appcompat.app.AlertController) arg1).setMessage(o0);
                case 12:
                    o3 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mPositiveButtonText;
                    if (o3 != null) { block = 14; continue; }
                case 13:
                    o0 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mPositiveButtonIcon;
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    o4 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mPositiveButtonListener;
                    i5 = 0;
                    o5 = null;
                    o6 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mPositiveButtonIcon;
                    i2 = -1;
                    o1 = arg1;
                    ((api.androidx.appcompat.app.AlertController) o1).setButton(i2, o3, o4, o5, o6);
                case 15:
                    o9 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mNegativeButtonText;
                    if (o9 != null) { block = 17; continue; }
                case 16:
                    o0 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mNegativeButtonIcon;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o10 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mNegativeButtonListener;
                    i11 = 0;
                    o11 = null;
                    o12 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mNegativeButtonIcon;
                    i8 = -2;
                    o7 = arg1;
                    ((api.androidx.appcompat.app.AlertController) o7).setButton(i8, o9, o10, o11, o12);
                case 18:
                    o2 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mNeutralButtonText;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    o0 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mNeutralButtonIcon;
                    if (o0 == null) { block = 21; continue; }
                case 20:
                    o3 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mNeutralButtonListener;
                    i4 = 0;
                    o4 = null;
                    o5 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mNeutralButtonIcon;
                    i1 = -3;
                    o0 = arg1;
                    ((api.androidx.appcompat.app.AlertController) o0).setButton(i1, o2, o3, o4, o5);
                case 21:
                    o0 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mItems;
                    if (o0 != null) { block = 24; continue; }
                case 22:
                    o0 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mCursor;
                    if (o0 != null) { block = 24; continue; }
                case 23:
                    o0 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mAdapter;
                    if (o0 == null) { block = 25; continue; }
                case 24:
                    ((api.androidx.appcompat.app.AlertController$AlertParams) self).createListView(arg1);
                case 25:
                    o2 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mView;
                    if (o2 == null) { block = 29; continue; }
                case 26:
                    i0 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mViewSpacingSpecified;
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    i3 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mViewSpacingLeft;
                    i4 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mViewSpacingTop;
                    i5 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mViewSpacingRight;
                    i6 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mViewSpacingBottom;
                    o1 = arg1;
                    ((api.androidx.appcompat.app.AlertController) o1).setView(o2, i3, i4, i5, i6);
                    block = 31; continue;
                case 28:
                    ((api.androidx.appcompat.app.AlertController) arg1).setView(o2);
                    block = 31; continue;
                case 29:
                    i0 = ((api.androidx.appcompat.app.AlertController$AlertParams) self).mViewLayoutResId;
                    if (i0 == 0) { block = 31; continue; }
                case 30:
                    ((api.androidx.appcompat.app.AlertController) arg1).setView(i0);
                case 31:
                    return;
            }
        }
    }
}
