package androidx.preference;

/** EditTextPreferenceDialogFragment.java */
public class EditTextPreferenceDialogFragment extends androidx.preference.PreferenceDialogFragment {
    private static final String SAVE_STATE_TEXT = "EditTextPreferenceDialogFragment.text";
    private android.widget.EditText mEditText;
    private CharSequence mText;

    public EditTextPreferenceDialogFragment() {
        super();
    }

    private androidx.preference.EditTextPreference getEditTextPreference() {
        androidx.preference.DialogPreference dialogPreference = this.getPreference();
        return (androidx.preference.EditTextPreference) dialogPreference;
    }

    public static androidx.preference.EditTextPreferenceDialogFragment newInstance(String text) {
        androidx.preference.EditTextPreferenceDialogFragment editTextPreferenceDialogFragment = new androidx.preference.EditTextPreferenceDialogFragment();
        android.os.Bundle bundle = new android.os.Bundle(1);
        ((android.os.BaseBundle) bundle).putString("key", text);
        ((android.app.Fragment) editTextPreferenceDialogFragment).setArguments(bundle);
        return editTextPreferenceDialogFragment;
    }

    public boolean needInputMethod() {
        return true;
    }

    public void onBindDialogView(android.view.View view) {
        super.onBindDialogView(view);
        android.view.View view2 = view.findViewById(0x1020003);
        android.widget.EditText editText = (android.widget.EditText) view2;
        this.mEditText = editText;
        ((android.view.View) editText).requestFocus();
        android.widget.EditText editText2 = this.mEditText;
        if (editText2 == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
            throw illegalStateException;
        }
        CharSequence charSequence = this.mText;
        ((android.widget.TextView) editText2).setText(charSequence);
        android.widget.EditText editText3 = this.mEditText;
        android.text.Editable editable = editText3.getText();
        int value = ((CharSequence) editable).length();
        editText3.setSelection(value);
    }

    public void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            CharSequence charSequence = bundle.getCharSequence("EditTextPreferenceDialogFragment.text");
            this.mText = charSequence;
            return;
        }
        androidx.preference.EditTextPreference editTextPreference = this.getEditTextPreference();
        String text = editTextPreference.getText();
        this.mText = text;
    }

    public void onDialogClosed(boolean flag) {
        if (!flag) {
            return;
        }
        android.widget.EditText editText = this.mEditText;
        android.text.Editable editable = editText.getText();
        String text = editable.toString();
        androidx.preference.EditTextPreference editTextPreference = this.getEditTextPreference();
        boolean flag2 = ((androidx.preference.Preference) editTextPreference).callChangeListener((Object) text);
        if (!flag2) {
            return;
        }
        androidx.preference.EditTextPreference editTextPreference2 = this.getEditTextPreference();
        editTextPreference2.setText(text);
    }

    public void onSaveInstanceState(android.os.Bundle bundle) {
        super.onSaveInstanceState(bundle);
        CharSequence charSequence = this.mText;
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", charSequence);
    }
}
