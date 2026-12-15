package lowered.androidx.preference;

/** EditTextPreference.java (androidx.preference.EditTextPreference) */
public final class EditTextPreference {
    /** Landroidx/preference/EditTextPreference$OnBindEditTextListener; */
    public Object mOnBindEditTextListener;
    public String mText;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.EditTextPreference) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.androidx.preference.R$attr.editTextPreferenceStyle;
        i1 = 0x1010092;
        i0 = api.androidx.core.content.res.TypedArrayUtils.getAttr(arg1, i0, i1);
        ((api.androidx.preference.EditTextPreference) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.EditTextPreference) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA3 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.DialogPreference) self).$init(arg1, arg2, arg3, arg4);
                    o0 = api.androidx.preference.R$styleable.EditTextPreference;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0, arg3, arg4);
                    iA2 = api.androidx.preference.R$styleable.EditTextPreference_useSimpleSummaryProvider;
                    arg3 = 0;
                    oA3 = null;
                    iA2 = api.androidx.core.content.res.TypedArrayUtils.getBoolean(arg1, iA2, iA2, arg3);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.androidx.preference.EditTextPreference$SimpleSummaryProvider.getInstance();
                    ((api.androidx.preference.Preference) self).setSummaryProvider(arg2);
                case 2:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** getOnBindEditTextListener()Landroidx/preference/EditTextPreference$OnBindEditTextListener; */
    public static Object getOnBindEditTextListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.EditTextPreference) self).mOnBindEditTextListener;
        return o0;
    }

    /** getText()Ljava/lang/String; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.EditTextPreference) self).mText;
        return o0;
    }

    /** onGetDefaultValue(Landroid/content/res/TypedArray;I)Ljava/lang/Object; */
    public static Object onGetDefaultValue(Object self, Object arg1, int arg2) throws Throwable {
        arg1 = ((api.android.content.res.TypedArray) arg1).getString(arg2);
        return arg1;
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = api.androidx.preference.EditTextPreference$SavedState.class;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.preference.EditTextPreference$SavedState.class);
                    o0 = ((api.android.view.AbsSavedState) arg1).getSuperState();
                    ((api.androidx.preference.Preference) self).$parent$onRestoreInstanceState(o0);
                    arg1 = ((api.androidx.preference.EditTextPreference$SavedState) arg1).mText;
                    ((api.androidx.preference.EditTextPreference) self).setText(arg1);
                    return;
                case 4:
                    ((api.androidx.preference.Preference) self).$parent$onRestoreInstanceState(arg1);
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
                    o0 = ((api.androidx.preference.Preference) self).$parent$onSaveInstanceState();
                    i1 = ((api.androidx.preference.Preference) self).isPersistent();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.androidx.preference.EditTextPreference$SavedState.$allocate();
                    ((api.androidx.preference.EditTextPreference$SavedState) o1).$init(o0);
                    o0 = ((api.androidx.preference.EditTextPreference) self).getText();
                    ((api.androidx.preference.EditTextPreference$SavedState) o1).mText = o0;
                    return o1;
            }
        }
    }

    /** onSetInitialValue(Ljava/lang/Object;)V */
    public static void onSetInitialValue(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        arg1 = ((api.androidx.preference.Preference) self).getPersistedString(arg1);
        ((api.androidx.preference.EditTextPreference) self).setText(arg1);
        return;
    }

    /** setOnBindEditTextListener(Landroidx/preference/EditTextPreference$OnBindEditTextListener;)V */
    public static void setOnBindEditTextListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.EditTextPreference) self).mOnBindEditTextListener = arg1;
        return;
    }

    /** setText(Ljava/lang/String;)V */
    public static void setText(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.EditTextPreference) self).shouldDisableDependents();
                    ((api.androidx.preference.EditTextPreference) self).mText = arg1;
                    ((api.androidx.preference.Preference) self).persistString(arg1);
                    iA1 = ((api.androidx.preference.EditTextPreference) self).shouldDisableDependents();
                    if (iA1 == i0) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.Preference) self).notifyDependencyChange(iA1);
                case 2:
                    ((api.androidx.preference.Preference) self).notifyChanged();
                    return;
            }
        }
    }

    /** shouldDisableDependents()Z */
    public static int shouldDisableDependents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.EditTextPreference) self).mText;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.preference.Preference) self).$parent$shouldDisableDependents();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }
}
