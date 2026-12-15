package lowered.androidx.preference;

/** MultiSelectListPreferenceDialogFragmentCompat.java (androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) */
public final class MultiSelectListPreferenceDialogFragmentCompat {
    public static final String SAVE_STATE_CHANGED = "MultiSelectListPreferenceDialogFragmentCompat.changed";
    public static final String SAVE_STATE_ENTRIES = "MultiSelectListPreferenceDialogFragmentCompat.entries";
    public static final String SAVE_STATE_ENTRY_VALUES = "MultiSelectListPreferenceDialogFragmentCompat.entryValues";
    public static final String SAVE_STATE_VALUES = "MultiSelectListPreferenceDialogFragmentCompat.values";
    /** [Ljava/lang/CharSequence; */
    public Object[] mEntries;
    /** [Ljava/lang/CharSequence; */
    public Object[] mEntryValues;
    /** Ljava/util/Set; */
    public Object mNewValues;
    public boolean mPreferenceChanged;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.preference.PreferenceDialogFragmentCompat) self).$init();
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mNewValues = o0;
        return;
    }

    /** getListPreference()Landroidx/preference/MultiSelectListPreference; */
    public static Object getListPreference(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.PreferenceDialogFragmentCompat) self).getPreference();
        o0 = bridge.Runtime.cast(o0, api.androidx.preference.MultiSelectListPreference.class);
        return o0;
    }

    /** newInstance(Ljava/lang/String;)Landroidx/preference/MultiSelectListPreferenceDialogFragmentCompat; */
    public static Object newInstance(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat.$allocate();
        ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) o0).$init();
        o1 = api.android.os.Bundle.$allocate();
        i2 = 1;
        ((api.android.os.Bundle) o1).$init(i2);
        o2 = "key";
        ((api.android.os.BaseBundle) o1).putString(o2, arg1);
        ((api.androidx.fragment.app.Fragment) o0).setArguments(o1);
        return o0;
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.PreferenceDialogFragmentCompat) self).$parent$onCreate(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 5; continue; }
                case 1:
                    arg1 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).getListPreference();
                    o1 = ((api.androidx.preference.MultiSelectListPreference) arg1).getEntries();
                    if (o1 == null) { block = 4; continue; }
                case 2:
                    o1 = ((api.androidx.preference.MultiSelectListPreference) arg1).getEntryValues();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mNewValues;
                    ((api.java.util.Set) o1).clear();
                    o1 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mNewValues;
                    o2 = ((api.androidx.preference.MultiSelectListPreference) arg1).getValues();
                    ((api.java.util.Set) o1).addAll(o2);
                    ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mPreferenceChanged = i0;
                    o0 = ((api.androidx.preference.MultiSelectListPreference) arg1).getEntries();
                    ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mEntries = o0;
                    arg1 = ((api.androidx.preference.MultiSelectListPreference) arg1).getEntryValues();
                    ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mEntryValues = arg1;
                    block = 6; continue;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "MultiSelectListPreference requires an entries array and an entryValues array.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    o1 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mNewValues;
                    ((api.java.util.Set) o1).clear();
                    o1 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mNewValues;
                    o2 = "MultiSelectListPreferenceDialogFragmentCompat.values";
                    o2 = ((api.android.os.Bundle) arg1).getStringArrayList(o2);
                    ((api.java.util.Set) o1).addAll(o2);
                    o1 = "MultiSelectListPreferenceDialogFragmentCompat.changed";
                    i0 = ((api.android.os.BaseBundle) arg1).getBoolean(o1, i0);
                    ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mPreferenceChanged = i0;
                    o0 = "MultiSelectListPreferenceDialogFragmentCompat.entries";
                    o0 = ((api.android.os.Bundle) arg1).getCharSequenceArray(o0);
                    ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mEntries = o0;
                    o0 = "MultiSelectListPreferenceDialogFragmentCompat.entryValues";
                    arg1 = ((api.android.os.Bundle) arg1).getCharSequenceArray(o0);
                    ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mEntryValues = arg1;
                case 6:
                    return;
            }
        }
    }

    /** onDialogClosed(Z)V */
    public static void onDialogClosed(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mPreferenceChanged;
                    if (arg1 == 0) { block = 4; continue; }
                case 2:
                    oA1 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).getListPreference();
                    o0 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mNewValues;
                    i0 = ((api.androidx.preference.Preference) oA1).callChangeListener(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mNewValues;
                    ((api.androidx.preference.MultiSelectListPreference) oA1).setValues(o0);
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mPreferenceChanged = arg1;
                    return;
            }
        }
    }

    /** onPrepareDialogBuilder(Landroidx/appcompat/app/AlertDialog$Builder;)V */
    public static void onPrepareDialogBuilder(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.PreferenceDialogFragmentCompat) self).$parent$onPrepareDialogBuilder(arg1);
                    o0 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mEntryValues;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o1 = new boolean[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    o3 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mNewValues;
                    o4 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mEntryValues;
                    o4 = ((Object[]) o4)[i2];
                    o4 = ((api.java.lang.CharSequence) o4).$toString();
                    i3 = ((api.java.util.Set) o3).contains(o4);
                    ((byte[]) o1)[i2] = (byte) i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mEntries;
                    o2 = api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat$1.$allocate();
                    ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat$1) o2).$init(self);
                    ((api.androidx.appcompat.app.AlertDialog$Builder) arg1).setMultiChoiceItems(o0, o1, o2);
                    return;
            }
        }
    }

    /** onSaveInstanceState(Landroid/os/Bundle;)V */
    public static void onSaveInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.androidx.preference.PreferenceDialogFragmentCompat) self).$parent$onSaveInstanceState(arg1);
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mNewValues;
        ((api.java.util.ArrayList) o0).$init(o1);
        o1 = "MultiSelectListPreferenceDialogFragmentCompat.values";
        ((api.android.os.Bundle) arg1).putStringArrayList(o1, o0);
        o0 = "MultiSelectListPreferenceDialogFragmentCompat.changed";
        i1 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mPreferenceChanged;
        ((api.android.os.BaseBundle) arg1).putBoolean(o0, i1);
        o0 = "MultiSelectListPreferenceDialogFragmentCompat.entries";
        o1 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mEntries;
        ((api.android.os.Bundle) arg1).putCharSequenceArray(o0, o1);
        o0 = "MultiSelectListPreferenceDialogFragmentCompat.entryValues";
        o1 = ((api.androidx.preference.MultiSelectListPreferenceDialogFragmentCompat) self).mEntryValues;
        ((api.android.os.Bundle) arg1).putCharSequenceArray(o0, o1);
        return;
    }
}
