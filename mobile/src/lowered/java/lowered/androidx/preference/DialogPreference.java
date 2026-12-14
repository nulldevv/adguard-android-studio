package lowered.androidx.preference;

/** androidx.preference.DialogPreference */
public final class DialogPreference {
    /** Landroid/graphics/drawable/Drawable; */
    public Object mDialogIcon;
    public int mDialogLayoutResId;
    /** Ljava/lang/CharSequence; */
    public Object mDialogMessage;
    /** Ljava/lang/CharSequence; */
    public Object mDialogTitle;
    /** Ljava/lang/CharSequence; */
    public Object mNegativeButtonText;
    /** Ljava/lang/CharSequence; */
    public Object mPositiveButtonText;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.DialogPreference) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.androidx.preference.R$attr.dialogPreferenceStyle;
        i1 = 0x1010091;
        i0 = api.androidx.core.content.res.TypedArrayUtils.getAttr(arg1, i0, i1);
        ((api.androidx.preference.DialogPreference) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.DialogPreference) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA4 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.Preference) self).$init(arg1, arg2, arg3, arg4);
                    o0 = api.androidx.preference.R$styleable.DialogPreference;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0, arg3, arg4);
                    iA2 = api.androidx.preference.R$styleable.DialogPreference_dialogTitle;
                    arg3 = api.androidx.preference.R$styleable.DialogPreference_android_dialogTitle;
                    arg2 = api.androidx.core.content.res.TypedArrayUtils.getString(arg1, iA2, arg3);
                    ((api.androidx.preference.DialogPreference) self).mDialogTitle = arg2;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.preference.Preference) self).getTitle();
                    ((api.androidx.preference.DialogPreference) self).mDialogTitle = arg2;
                case 2:
                    iA2 = api.androidx.preference.R$styleable.DialogPreference_dialogMessage;
                    arg3 = api.androidx.preference.R$styleable.DialogPreference_android_dialogMessage;
                    arg2 = api.androidx.core.content.res.TypedArrayUtils.getString(arg1, iA2, arg3);
                    ((api.androidx.preference.DialogPreference) self).mDialogMessage = arg2;
                    iA2 = api.androidx.preference.R$styleable.DialogPreference_dialogIcon;
                    arg3 = api.androidx.preference.R$styleable.DialogPreference_android_dialogIcon;
                    arg2 = api.androidx.core.content.res.TypedArrayUtils.getDrawable(arg1, iA2, arg3);
                    ((api.androidx.preference.DialogPreference) self).mDialogIcon = arg2;
                    iA2 = api.androidx.preference.R$styleable.DialogPreference_positiveButtonText;
                    arg3 = api.androidx.preference.R$styleable.DialogPreference_android_positiveButtonText;
                    arg2 = api.androidx.core.content.res.TypedArrayUtils.getString(arg1, iA2, arg3);
                    ((api.androidx.preference.DialogPreference) self).mPositiveButtonText = arg2;
                    iA2 = api.androidx.preference.R$styleable.DialogPreference_negativeButtonText;
                    arg3 = api.androidx.preference.R$styleable.DialogPreference_android_negativeButtonText;
                    arg2 = api.androidx.core.content.res.TypedArrayUtils.getString(arg1, iA2, arg3);
                    ((api.androidx.preference.DialogPreference) self).mNegativeButtonText = arg2;
                    iA2 = api.androidx.preference.R$styleable.DialogPreference_dialogLayout;
                    arg3 = api.androidx.preference.R$styleable.DialogPreference_android_dialogLayout;
                    arg4 = 0;
                    oA4 = null;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getResourceId(arg1, iA2, arg3, arg4);
                    ((api.androidx.preference.DialogPreference) self).mDialogLayoutResId = iA2;
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** getDialogIcon()Landroid/graphics/drawable/Drawable; */
    public static Object getDialogIcon(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.DialogPreference) self).mDialogIcon;
        return o0;
    }

    /** getDialogLayoutResource()I */
    public static int getDialogLayoutResource(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.DialogPreference) self).mDialogLayoutResId;
        return i0;
    }

    /** getDialogMessage()Ljava/lang/CharSequence; */
    public static Object getDialogMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.DialogPreference) self).mDialogMessage;
        return o0;
    }

    /** getDialogTitle()Ljava/lang/CharSequence; */
    public static Object getDialogTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.DialogPreference) self).mDialogTitle;
        return o0;
    }

    /** getNegativeButtonText()Ljava/lang/CharSequence; */
    public static Object getNegativeButtonText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.DialogPreference) self).mNegativeButtonText;
        return o0;
    }

    /** getPositiveButtonText()Ljava/lang/CharSequence; */
    public static Object getPositiveButtonText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.DialogPreference) self).mPositiveButtonText;
        return o0;
    }

    /** onClick()V */
    public static void onClick(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.Preference) self).getPreferenceManager();
        ((api.androidx.preference.PreferenceManager) o0).showDialog(self);
        return;
    }

    /** setDialogIcon(I)V */
    public static void setDialogIcon(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.Preference) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.androidx.preference.DialogPreference) self).mDialogIcon = oA1;
        return;
    }

    /** setDialogIcon(Landroid/graphics/drawable/Drawable;)V */
    public static void setDialogIcon$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.DialogPreference) self).mDialogIcon = arg1;
        return;
    }

    /** setDialogLayoutResource(I)V */
    public static void setDialogLayoutResource(Object self, int arg1) throws Throwable {
        ((api.androidx.preference.DialogPreference) self).mDialogLayoutResId = arg1;
        return;
    }

    /** setDialogMessage(I)V */
    public static void setDialogMessage(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.Preference) self).getContext();
        oA1 = ((api.android.content.Context) o0).getString(arg1);
        ((api.androidx.preference.DialogPreference) self).setDialogMessage(oA1);
        return;
    }

    /** setDialogMessage(Ljava/lang/CharSequence;)V */
    public static void setDialogMessage$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.DialogPreference) self).mDialogMessage = arg1;
        return;
    }

    /** setDialogTitle(I)V */
    public static void setDialogTitle(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.Preference) self).getContext();
        oA1 = ((api.android.content.Context) o0).getString(arg1);
        ((api.androidx.preference.DialogPreference) self).setDialogTitle(oA1);
        return;
    }

    /** setDialogTitle(Ljava/lang/CharSequence;)V */
    public static void setDialogTitle$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.DialogPreference) self).mDialogTitle = arg1;
        return;
    }

    /** setNegativeButtonText(I)V */
    public static void setNegativeButtonText(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.Preference) self).getContext();
        oA1 = ((api.android.content.Context) o0).getString(arg1);
        ((api.androidx.preference.DialogPreference) self).setNegativeButtonText(oA1);
        return;
    }

    /** setNegativeButtonText(Ljava/lang/CharSequence;)V */
    public static void setNegativeButtonText$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.DialogPreference) self).mNegativeButtonText = arg1;
        return;
    }

    /** setPositiveButtonText(I)V */
    public static void setPositiveButtonText(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.Preference) self).getContext();
        oA1 = ((api.android.content.Context) o0).getString(arg1);
        ((api.androidx.preference.DialogPreference) self).setPositiveButtonText(oA1);
        return;
    }

    /** setPositiveButtonText(Ljava/lang/CharSequence;)V */
    public static void setPositiveButtonText$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.DialogPreference) self).mPositiveButtonText = arg1;
        return;
    }
}
