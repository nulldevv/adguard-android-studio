package androidx.preference;

/** ListPreferenceDialogFragmentCompat.java */
public class ListPreferenceDialogFragmentCompat extends androidx.preference.PreferenceDialogFragmentCompat {
    private static final String SAVE_STATE_ENTRIES = "ListPreferenceDialogFragment.entries";
    private static final String SAVE_STATE_ENTRY_VALUES = "ListPreferenceDialogFragment.entryValues";
    private static final String SAVE_STATE_INDEX = "ListPreferenceDialogFragment.index";
    int mClickedDialogEntryIndex;
    private CharSequence[] mEntries;
    private CharSequence[] mEntryValues;

    public ListPreferenceDialogFragmentCompat() {
        super();
    }

    private androidx.preference.ListPreference getListPreference() {
        androidx.preference.DialogPreference dialogPreference = this.getPreference();
        return (androidx.preference.ListPreference) dialogPreference;
    }

    public static androidx.preference.ListPreferenceDialogFragmentCompat newInstance(String text) {
        androidx.preference.ListPreferenceDialogFragmentCompat listPreferenceDialogFragmentCompat = new androidx.preference.ListPreferenceDialogFragmentCompat();
        android.os.Bundle bundle = new android.os.Bundle(1);
        ((android.os.BaseBundle) bundle).putString("key", text);
        ((androidx.fragment.app.Fragment) listPreferenceDialogFragmentCompat).setArguments(bundle);
        return listPreferenceDialogFragmentCompat;
    }

    public void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            int value = ((android.os.BaseBundle) bundle).getInt("ListPreferenceDialogFragment.index", 0);
            this.mClickedDialogEntryIndex = value;
            CharSequence[] array = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entries");
            this.mEntries = array;
            CharSequence[] array2 = bundle.getCharSequenceArray("ListPreferenceDialogFragment.entryValues");
            this.mEntryValues = array2;
            return;
        }
        androidx.preference.ListPreference listPreference = this.getListPreference();
        CharSequence[] array3 = listPreference.getEntries();
        if (array3 == null) {
            IllegalStateException illegalStateException = new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
            throw illegalStateException;
        }
        CharSequence[] array4 = listPreference.getEntryValues();
        if (array4 == null) {
            IllegalStateException illegalStateException2 = new IllegalStateException("ListPreference requires an entries array and an entryValues array.");
            throw illegalStateException2;
        }
        String text = listPreference.getValue();
        int value2 = listPreference.findIndexOfValue(text);
        this.mClickedDialogEntryIndex = value2;
        CharSequence[] array5 = listPreference.getEntries();
        this.mEntries = array5;
        CharSequence[] array6 = listPreference.getEntryValues();
        this.mEntryValues = array6;
    }

    public void onDialogClosed(boolean flag) {
        if (!flag) {
            return;
        }
        int value = this.mClickedDialogEntryIndex;
        if (value < 0) {
            return;
        }
        CharSequence[] array = this.mEntryValues;
        CharSequence charSequence = array[value];
        String text = charSequence.toString();
        androidx.preference.ListPreference listPreference = this.getListPreference();
        boolean flag2 = ((androidx.preference.Preference) listPreference).callChangeListener((Object) text);
        if (!flag2) {
            return;
        }
        listPreference.setValue(text);
    }

    public void onPrepareDialogBuilder(androidx.appcompat.app.AlertDialog$Builder builder) {
        super.onPrepareDialogBuilder(builder);
        CharSequence[] array = this.mEntries;
        int value = this.mClickedDialogEntryIndex;
        androidx.preference.ListPreferenceDialogFragmentCompat$1 item = new androidx.preference.ListPreferenceDialogFragmentCompat$1(this);
        builder.setSingleChoiceItems(array, value, (android.content.DialogInterface.OnClickListener) item);
        builder.setPositiveButton((CharSequence) null, (android.content.DialogInterface.OnClickListener) null);
    }

    public void onSaveInstanceState(android.os.Bundle bundle) {
        super.onSaveInstanceState(bundle);
        int value = this.mClickedDialogEntryIndex;
        ((android.os.BaseBundle) bundle).putInt("ListPreferenceDialogFragment.index", value);
        CharSequence[] array = this.mEntries;
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entries", array);
        CharSequence[] array2 = this.mEntryValues;
        bundle.putCharSequenceArray("ListPreferenceDialogFragment.entryValues", array2);
    }
}
