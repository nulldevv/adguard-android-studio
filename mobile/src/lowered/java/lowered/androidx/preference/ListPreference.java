package lowered.androidx.preference;

/** ListPreference.java (androidx.preference.ListPreference) */
public final class ListPreference {
    public static final String TAG = "ListPreference";
    /** [Ljava/lang/CharSequence; */
    public Object[] mEntries;
    /** [Ljava/lang/CharSequence; */
    public Object[] mEntryValues;
    public String mSummary;
    public String mValue;
    public boolean mValueSet;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.ListPreference) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.androidx.preference.R$attr.dialogPreferenceStyle;
        i1 = 0x1010091;
        i0 = api.androidx.core.content.res.TypedArrayUtils.getAttr(arg1, i0, i1);
        ((api.androidx.preference.ListPreference) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.ListPreference) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.DialogPreference) self).$init(arg1, arg2, arg3, arg4);
                    o0 = api.androidx.preference.R$styleable.ListPreference;
                    o0 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0, arg3, arg4);
                    i1 = api.androidx.preference.R$styleable.ListPreference_entries;
                    i2 = api.androidx.preference.R$styleable.ListPreference_android_entries;
                    o1 = api.androidx.core.content.res.TypedArrayUtils.getTextArray(o0, i1, i2);
                    ((api.androidx.preference.ListPreference) self).mEntries = o1;
                    i1 = api.androidx.preference.R$styleable.ListPreference_entryValues;
                    i2 = api.androidx.preference.R$styleable.ListPreference_android_entryValues;
                    o1 = api.androidx.core.content.res.TypedArrayUtils.getTextArray(o0, i1, i2);
                    ((api.androidx.preference.ListPreference) self).mEntryValues = o1;
                    i1 = api.androidx.preference.R$styleable.ListPreference_useSimpleSummaryProvider;
                    i2 = 0;
                    o2 = null;
                    i1 = api.androidx.core.content.res.TypedArrayUtils.getBoolean(o0, i1, i1, i2);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.preference.ListPreference$SimpleSummaryProvider.getInstance();
                    ((api.androidx.preference.Preference) self).setSummaryProvider(o1);
                case 2:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    o0 = api.androidx.preference.R$styleable.Preference;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0, arg3, arg4);
                    iA2 = api.androidx.preference.R$styleable.Preference_summary;
                    arg3 = api.androidx.preference.R$styleable.Preference_android_summary;
                    arg2 = api.androidx.core.content.res.TypedArrayUtils.getString(arg1, iA2, arg3);
                    ((api.androidx.preference.ListPreference) self).mSummary = arg2;
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** getValueIndex()I */
    public static int getValueIndex(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.preference.ListPreference) self).mValue;
        i0 = ((api.androidx.preference.ListPreference) self).findIndexOfValue(o0);
        return i0;
    }

    /** findIndexOfValue(Ljava/lang/String;)I */
    public static int findIndexOfValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    o0 = ((api.androidx.preference.ListPreference) self).mEntryValues;
                    if (o0 == null) { block = 7; continue; }
                case 2:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 + -1;
                case 3:
                    if (i0 < 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.androidx.preference.ListPreference) self).mEntryValues;
                    o1 = ((Object[]) o1)[i0];
                    o1 = ((api.java.lang.CharSequence) o1).$toString();
                    i1 = api.android.text.TextUtils.$equals(o1, arg1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    i0 = i0 + -1;
                    block = 3; continue;
                case 7:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** getEntries()[Ljava/lang/CharSequence; */
    public static Object getEntries(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.ListPreference) self).mEntries;
        return o0;
    }

    /** getEntry()Ljava/lang/CharSequence; */
    public static Object getEntry(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.ListPreference) self).getValueIndex();
                    if (i0 < 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.preference.ListPreference) self).mEntries;
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o0 = ((Object[]) o1)[i0];
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** getEntryValues()[Ljava/lang/CharSequence; */
    public static Object getEntryValues(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.ListPreference) self).mEntryValues;
        return o0;
    }

    /** getSummary()Ljava/lang/CharSequence; */
    public static Object getSummary(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).getSummaryProvider();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.preference.Preference) self).getSummaryProvider();
                    o0 = ((api.androidx.preference.Preference$SummaryProvider) o0).provideSummary(self);
                    return o0;
                case 2:
                    o0 = ((api.androidx.preference.ListPreference) self).getEntry();
                    o1 = ((api.androidx.preference.Preference) self).$parent$getSummary();
                    o2 = ((api.androidx.preference.ListPreference) self).mSummary;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = "";
                case 6:
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o0 = api.java.lang.String.format(o2, o0);
                    i2 = api.android.text.TextUtils.$equals(o0, o1);
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    return o1;
                case 8:
                    o1 = "ListPreference";
                    o2 = "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o1, o2);
                    return o0;
            }
        }
    }

    /** getValue()Ljava/lang/String; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.ListPreference) self).mValue;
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
                    o1 = api.androidx.preference.ListPreference$SavedState.class;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.preference.ListPreference$SavedState.class);
                    o0 = ((api.android.view.AbsSavedState) arg1).getSuperState();
                    ((api.androidx.preference.Preference) self).$parent$onRestoreInstanceState(o0);
                    arg1 = ((api.androidx.preference.ListPreference$SavedState) arg1).mValue;
                    ((api.androidx.preference.ListPreference) self).setValue(arg1);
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
                    o1 = api.androidx.preference.ListPreference$SavedState.$allocate();
                    ((api.androidx.preference.ListPreference$SavedState) o1).$init(o0);
                    o0 = ((api.androidx.preference.ListPreference) self).getValue();
                    ((api.androidx.preference.ListPreference$SavedState) o1).mValue = o0;
                    return o1;
            }
        }
    }

    /** onSetInitialValue(Ljava/lang/Object;)V */
    public static void onSetInitialValue(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        arg1 = ((api.androidx.preference.Preference) self).getPersistedString(arg1);
        ((api.androidx.preference.ListPreference) self).setValue(arg1);
        return;
    }

    /** setEntries(I)V */
    public static void setEntries(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.Preference) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getTextArray(arg1);
        ((api.androidx.preference.ListPreference) self).setEntries(oA1);
        return;
    }

    /** setEntries([Ljava/lang/CharSequence;)V */
    public static void setEntries$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.ListPreference) self).mEntries = arg1;
        return;
    }

    /** setEntryValues(I)V */
    public static void setEntryValues(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.Preference) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getTextArray(arg1);
        ((api.androidx.preference.ListPreference) self).setEntryValues(oA1);
        return;
    }

    /** setEntryValues([Ljava/lang/CharSequence;)V */
    public static void setEntryValues$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.ListPreference) self).mEntryValues = arg1;
        return;
    }

    /** setSummary(Ljava/lang/CharSequence;)V */
    public static void setSummary(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.Preference) self).$parent$setSummary(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.preference.ListPreference) self).mSummary = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.lang.CharSequence) arg1).$toString();
                    ((api.androidx.preference.ListPreference) self).mSummary = arg1;
                case 3:
                    return;
            }
        }
    }

    /** setValue(Ljava/lang/String;)V */
    public static void setValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.ListPreference) self).mValue;
                    i0 = api.android.text.TextUtils.$equals(o0, arg1);
                    i1 = 1;
                    i0 = i0 ^ i1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i2 = ((api.androidx.preference.ListPreference) self).mValueSet;
                    if (i2 != 0) { block = 4; continue; }
                case 2:
                    ((api.androidx.preference.ListPreference) self).mValue = arg1;
                    ((api.androidx.preference.ListPreference) self).mValueSet = i1;
                    ((api.androidx.preference.Preference) self).persistString(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 4:
                    return;
            }
        }
    }

    /** setValueIndex(I)V */
    public static void setValueIndex(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.ListPreference) self).mEntryValues;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = ((Object[]) o0)[arg1];
                    oA1 = ((api.java.lang.CharSequence) oA1).$toString();
                    ((api.androidx.preference.ListPreference) self).setValue(oA1);
                case 2:
                    return;
            }
        }
    }
}
