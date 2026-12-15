package lowered.androidx.preference;

/** MultiSelectListPreference.java (androidx.preference.MultiSelectListPreference) */
public final class MultiSelectListPreference {
    /** [Ljava/lang/CharSequence; */
    public Object[] mEntries;
    /** [Ljava/lang/CharSequence; */
    public Object[] mEntryValues;
    /** Ljava/util/Set; */
    public Object mValues;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.MultiSelectListPreference) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.androidx.preference.R$attr.dialogPreferenceStyle;
        i1 = 0x1010091;
        i0 = api.androidx.core.content.res.TypedArrayUtils.getAttr(arg1, i0, i1);
        ((api.androidx.preference.MultiSelectListPreference) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.MultiSelectListPreference) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        ((api.androidx.preference.DialogPreference) self).$init(arg1, arg2, arg3, arg4);
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.androidx.preference.MultiSelectListPreference) self).mValues = o0;
        o0 = api.androidx.preference.R$styleable.MultiSelectListPreference;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0, arg3, arg4);
        iA2 = api.androidx.preference.R$styleable.MultiSelectListPreference_entries;
        arg3 = api.androidx.preference.R$styleable.MultiSelectListPreference_android_entries;
        arg2 = api.androidx.core.content.res.TypedArrayUtils.getTextArray(arg1, iA2, arg3);
        ((api.androidx.preference.MultiSelectListPreference) self).mEntries = arg2;
        iA2 = api.androidx.preference.R$styleable.MultiSelectListPreference_entryValues;
        arg3 = api.androidx.preference.R$styleable.MultiSelectListPreference_android_entryValues;
        arg2 = api.androidx.core.content.res.TypedArrayUtils.getTextArray(arg1, iA2, arg3);
        ((api.androidx.preference.MultiSelectListPreference) self).mEntryValues = arg2;
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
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
                    o0 = ((api.androidx.preference.MultiSelectListPreference) self).mEntryValues;
                    if (o0 == null) { block = 7; continue; }
                case 2:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i0 = i0 + -1;
                case 3:
                    if (i0 < 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.androidx.preference.MultiSelectListPreference) self).mEntryValues;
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
        o0 = ((api.androidx.preference.MultiSelectListPreference) self).mEntries;
        return o0;
    }

    /** getEntryValues()[Ljava/lang/CharSequence; */
    public static Object getEntryValues(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.MultiSelectListPreference) self).mEntryValues;
        return o0;
    }

    /** getSelectedItems()[Z */
    public static Object getSelectedItems(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.MultiSelectListPreference) self).mEntryValues;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o2 = ((api.androidx.preference.MultiSelectListPreference) self).mValues;
                    o3 = new boolean[i1];
                    i4 = 0;
                    o4 = null;
                case 1:
                    if (i4 >= i1) { block = 3; continue; }
                case 2:
                    o5 = ((Object[]) o0)[i4];
                    o5 = ((api.java.lang.CharSequence) o5).$toString();
                    i5 = ((api.java.util.Set) o2).contains(o5);
                    ((byte[]) o3)[i4] = (byte) i5;
                    i4 = i4 + 1;
                    block = 1; continue;
                case 3:
                    return o3;
            }
        }
    }

    /** getValues()Ljava/util/Set; */
    public static Object getValues(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.MultiSelectListPreference) self).mValues;
        return o0;
    }

    /** onGetDefaultValue(Landroid/content/res/TypedArray;I)Ljava/lang/Object; */
    public static Object onGetDefaultValue(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.res.TypedArray) arg1).getTextArray(arg2);
                    oA2 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) oA2).$init();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    o2 = ((api.java.lang.CharSequence) o2).$toString();
                    ((api.java.util.Set) oA2).add(o2);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return oA2;
            }
        }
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
                    o1 = api.androidx.preference.MultiSelectListPreference$SavedState.class;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.preference.MultiSelectListPreference$SavedState.class);
                    o0 = ((api.android.view.AbsSavedState) arg1).getSuperState();
                    ((api.androidx.preference.Preference) self).$parent$onRestoreInstanceState(o0);
                    arg1 = ((api.androidx.preference.MultiSelectListPreference$SavedState) arg1).mValues;
                    ((api.androidx.preference.MultiSelectListPreference) self).setValues(arg1);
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
                    o1 = api.androidx.preference.MultiSelectListPreference$SavedState.$allocate();
                    ((api.androidx.preference.MultiSelectListPreference$SavedState) o1).$init(o0);
                    o0 = ((api.androidx.preference.MultiSelectListPreference) self).getValues();
                    ((api.androidx.preference.MultiSelectListPreference$SavedState) o1).mValues = o0;
                    return o1;
            }
        }
    }

    /** onSetInitialValue(Ljava/lang/Object;)V */
    public static void onSetInitialValue(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Set.class);
        arg1 = ((api.androidx.preference.Preference) self).getPersistedStringSet(arg1);
        ((api.androidx.preference.MultiSelectListPreference) self).setValues(arg1);
        return;
    }

    /** setEntries(I)V */
    public static void setEntries(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.Preference) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getTextArray(arg1);
        ((api.androidx.preference.MultiSelectListPreference) self).setEntries(oA1);
        return;
    }

    /** setEntries([Ljava/lang/CharSequence;)V */
    public static void setEntries$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.MultiSelectListPreference) self).mEntries = arg1;
        return;
    }

    /** setEntryValues(I)V */
    public static void setEntryValues(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.Preference) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        oA1 = ((api.android.content.res.Resources) o0).getTextArray(arg1);
        ((api.androidx.preference.MultiSelectListPreference) self).setEntryValues(oA1);
        return;
    }

    /** setEntryValues([Ljava/lang/CharSequence;)V */
    public static void setEntryValues$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.MultiSelectListPreference) self).mEntryValues = arg1;
        return;
    }

    /** setValues(Ljava/util/Set;)V */
    public static void setValues(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.MultiSelectListPreference) self).mValues;
        ((api.java.util.Set) o0).clear();
        o0 = ((api.androidx.preference.MultiSelectListPreference) self).mValues;
        ((api.java.util.Set) o0).addAll(arg1);
        ((api.androidx.preference.Preference) self).persistStringSet(arg1);
        ((api.androidx.preference.Preference) self).notifyChanged();
        return;
    }
}
