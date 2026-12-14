package lowered.androidx.appcompat.app;

/** androidx.appcompat.app.AlertDialog$Builder */
public final class AlertDialog$Builder {
    /** Landroidx/appcompat/app/AlertController$AlertParams; */
    public Object P;
    public int mTheme;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        i0 = api.androidx.appcompat.app.AlertDialog.resolveDialogTheme(arg1, i0);
        ((api.androidx.appcompat.app.AlertDialog$Builder) self).$init(arg1, i0);
        return;
    }

    /** <init>(Landroid/content/Context;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.appcompat.app.AlertController$AlertParams.$allocate();
        o1 = api.android.view.ContextThemeWrapper.$allocate();
        i2 = api.androidx.appcompat.app.AlertDialog.resolveDialogTheme(arg1, arg2);
        ((api.android.view.ContextThemeWrapper) o1).$init(arg1, i2);
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).$init(o1);
        ((api.androidx.appcompat.app.AlertDialog$Builder) self).P = o0;
        ((api.androidx.appcompat.app.AlertDialog$Builder) self).mTheme = arg2;
        return;
    }

    /** create()Landroidx/appcompat/app/AlertDialog; */
    public static Object create(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.app.AlertDialog.$allocate();
                    o1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
                    o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) o1).mContext;
                    i2 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).mTheme;
                    ((api.androidx.appcompat.app.AlertDialog) o0).$init(o1, i2);
                    o1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
                    o2 = ((api.androidx.appcompat.app.AlertDialog) o0).mAlert;
                    ((api.androidx.appcompat.app.AlertController$AlertParams) o1).apply(o2);
                    o1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
                    i1 = ((api.androidx.appcompat.app.AlertController$AlertParams) o1).mCancelable;
                    ((api.android.app.Dialog) o0).setCancelable(i1);
                    o1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
                    i1 = ((api.androidx.appcompat.app.AlertController$AlertParams) o1).mCancelable;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    ((api.android.app.Dialog) o0).setCanceledOnTouchOutside(i1);
                case 2:
                    o1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
                    o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) o1).mOnCancelListener;
                    ((api.android.app.Dialog) o0).setOnCancelListener(o1);
                    o1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
                    o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) o1).mOnDismissListener;
                    ((api.android.app.Dialog) o0).setOnDismissListener(o1);
                    o1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
                    o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) o1).mOnKeyListener;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.app.Dialog) o0).setOnKeyListener(o1);
                case 4:
                    return o0;
            }
        }
    }

    /** getContext()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        o0 = ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mContext;
        return o0;
    }

    /** setAdapter(Landroid/widget/ListAdapter;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setAdapter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mAdapter = arg1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mOnClickListener = arg2;
        return self;
    }

    /** setCancelable(Z)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setCancelable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mCancelable = arg1;
        return self;
    }

    /** setCursor(Landroid/database/Cursor;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/String;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setCursor(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mCursor = arg1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mLabelColumn = arg3;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mOnClickListener = arg2;
        return self;
    }

    /** setCustomTitle(Landroid/view/View;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setCustomTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mCustomTitleView = arg1;
        return self;
    }

    /** setIcon(I)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setIcon(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mIconId = arg1;
        return self;
    }

    /** setIcon(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setIcon$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mIcon = arg1;
        return self;
    }

    /** setIconAttribute(I)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setIconAttribute(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        o0 = api.android.util.TypedValue.$allocate();
        ((api.android.util.TypedValue) o0).$init();
        o1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) o1).mContext;
        o1 = ((api.android.content.Context) o1).getTheme();
        i2 = 1;
        ((api.android.content.res.Resources$Theme) o1).resolveAttribute(arg1, o0, i2);
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        i0 = ((api.android.util.TypedValue) o0).resourceId;
        ((api.androidx.appcompat.app.AlertController$AlertParams) oA1).mIconId = i0;
        return self;
    }

    /** setInverseBackgroundForced(Z)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setInverseBackgroundForced(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mForceInverseBackground = arg1;
        return self;
    }

    /** setItems(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setItems(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mContext;
        o1 = ((api.android.content.Context) o1).getResources();
        oA1 = ((api.android.content.res.Resources) o1).getTextArray(arg1);
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mItems = oA1;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) oA1).mOnClickListener = arg2;
        return self;
    }

    /** setItems([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setItems$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mItems = arg1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mOnClickListener = arg2;
        return self;
    }

    /** setMessage(I)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setMessage(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mContext;
        oA1 = ((api.android.content.Context) o1).getText(arg1);
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mMessage = oA1;
        return self;
    }

    /** setMessage(Ljava/lang/CharSequence;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setMessage$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mMessage = arg1;
        return self;
    }

    /** setMultiChoiceItems(I[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setMultiChoiceItems(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int iA2 = 0;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mContext;
        o1 = ((api.android.content.Context) o1).getResources();
        oA1 = ((api.android.content.res.Resources) o1).getTextArray(arg1);
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mItems = oA1;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) oA1).mOnCheckboxClickListener = arg3;
        ((api.androidx.appcompat.app.AlertController$AlertParams) oA1).mCheckedItems = arg2;
        iA2 = 1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) oA1).mIsMultiChoice = iA2;
        return self;
    }

    /** setMultiChoiceItems(Landroid/database/Cursor;Ljava/lang/String;Ljava/lang/String;Landroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setMultiChoiceItems$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mCursor = arg1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mOnCheckboxClickListener = arg4;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mIsCheckedColumn = arg2;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mLabelColumn = arg3;
        iA1 = 1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mIsMultiChoice = iA1;
        return self;
    }

    /** setMultiChoiceItems([Ljava/lang/CharSequence;[ZLandroid/content/DialogInterface$OnMultiChoiceClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setMultiChoiceItems$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mItems = arg1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mOnCheckboxClickListener = arg3;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mCheckedItems = arg2;
        iA1 = 1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mIsMultiChoice = iA1;
        return self;
    }

    /** setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setNegativeButton(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mContext;
        oA1 = ((api.android.content.Context) o1).getText(arg1);
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mNegativeButtonText = oA1;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) oA1).mNegativeButtonListener = arg2;
        return self;
    }

    /** setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setNegativeButton$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mNegativeButtonText = arg1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mNegativeButtonListener = arg2;
        return self;
    }

    /** setNegativeButtonIcon(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setNegativeButtonIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mNegativeButtonIcon = arg1;
        return self;
    }

    /** setNeutralButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setNeutralButton(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mContext;
        oA1 = ((api.android.content.Context) o1).getText(arg1);
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mNeutralButtonText = oA1;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) oA1).mNeutralButtonListener = arg2;
        return self;
    }

    /** setNeutralButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setNeutralButton$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mNeutralButtonText = arg1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mNeutralButtonListener = arg2;
        return self;
    }

    /** setNeutralButtonIcon(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setNeutralButtonIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mNeutralButtonIcon = arg1;
        return self;
    }

    /** setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setOnCancelListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mOnCancelListener = arg1;
        return self;
    }

    /** setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setOnDismissListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mOnDismissListener = arg1;
        return self;
    }

    /** setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setOnItemSelectedListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mOnItemSelectedListener = arg1;
        return self;
    }

    /** setOnKeyListener(Landroid/content/DialogInterface$OnKeyListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setOnKeyListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mOnKeyListener = arg1;
        return self;
    }

    /** setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setPositiveButton(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mContext;
        oA1 = ((api.android.content.Context) o1).getText(arg1);
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mPositiveButtonText = oA1;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) oA1).mPositiveButtonListener = arg2;
        return self;
    }

    /** setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setPositiveButton$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mPositiveButtonText = arg1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mPositiveButtonListener = arg2;
        return self;
    }

    /** setPositiveButtonIcon(Landroid/graphics/drawable/Drawable;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setPositiveButtonIcon(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mPositiveButtonIcon = arg1;
        return self;
    }

    /** setRecycleOnMeasureEnabled(Z)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setRecycleOnMeasureEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mRecycleOnMeasure = arg1;
        return self;
    }

    /** setSingleChoiceItems(IILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setSingleChoiceItems(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mContext;
        o1 = ((api.android.content.Context) o1).getResources();
        oA1 = ((api.android.content.res.Resources) o1).getTextArray(arg1);
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mItems = oA1;
        oA1 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) oA1).mOnClickListener = arg3;
        ((api.androidx.appcompat.app.AlertController$AlertParams) oA1).mCheckedItem = arg2;
        arg2 = 1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) oA1).mIsSingleChoice = arg2;
        return self;
    }

    /** setSingleChoiceItems(Landroid/database/Cursor;ILjava/lang/String;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setSingleChoiceItems$2(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mCursor = arg1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mOnClickListener = arg4;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mCheckedItem = arg2;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mLabelColumn = arg3;
        iA1 = 1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mIsSingleChoice = iA1;
        return self;
    }

    /** setSingleChoiceItems(Landroid/widget/ListAdapter;ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setSingleChoiceItems$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mAdapter = arg1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mOnClickListener = arg3;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mCheckedItem = arg2;
        iA1 = 1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mIsSingleChoice = iA1;
        return self;
    }

    /** setSingleChoiceItems([Ljava/lang/CharSequence;ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setSingleChoiceItems$4(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mItems = arg1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mOnClickListener = arg3;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mCheckedItem = arg2;
        iA1 = 1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mIsSingleChoice = iA1;
        return self;
    }

    /** setTitle(I)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setTitle(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        o1 = ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mContext;
        oA1 = ((api.android.content.Context) o1).getText(arg1);
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mTitle = oA1;
        return self;
    }

    /** setTitle(Ljava/lang/CharSequence;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setTitle$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mTitle = arg1;
        return self;
    }

    /** setView(I)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setView(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        i1 = 0;
        o1 = null;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mView = o1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mViewLayoutResId = arg1;
        arg1 = 0;
        oA1 = null;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mViewSpacingSpecified = arg1;
        return self;
    }

    /** setView(Landroid/view/View;)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setView$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mView = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mViewLayoutResId = iA1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mViewSpacingSpecified = iA1;
        return self;
    }

    /** setView(Landroid/view/View;IIII)Landroidx/appcompat/app/AlertDialog$Builder; */
    public static Object setView$3(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).P;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mView = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mViewLayoutResId = iA1;
        iA1 = 1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mViewSpacingSpecified = iA1;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mViewSpacingLeft = arg2;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mViewSpacingTop = arg3;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mViewSpacingRight = arg4;
        ((api.androidx.appcompat.app.AlertController$AlertParams) o0).mViewSpacingBottom = arg5;
        return self;
    }

    /** show()Landroidx/appcompat/app/AlertDialog; */
    public static Object show(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.app.AlertDialog$Builder) self).create();
        ((api.android.app.Dialog) o0).show();
        return o0;
    }
}
