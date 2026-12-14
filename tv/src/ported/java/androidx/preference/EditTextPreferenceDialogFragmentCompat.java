package androidx.preference;

/** EditTextPreferenceDialogFragmentCompat.java */
public class EditTextPreferenceDialogFragmentCompat extends androidx.preference.PreferenceDialogFragmentCompat {
    private static final String SAVE_STATE_TEXT = "EditTextPreferenceDialogFragment.text";
    private static final int SHOW_REQUEST_TIMEOUT = 1000;
    private android.widget.EditText mEditText;
    private long mShowRequestTime;
    private final Runnable mShowSoftInputRunnable;
    private CharSequence mText;

    public EditTextPreferenceDialogFragmentCompat() {
        super();
        androidx.preference.EditTextPreferenceDialogFragmentCompat$1 item = new androidx.preference.EditTextPreferenceDialogFragmentCompat$1(this);
        this.mShowSoftInputRunnable = item;
        this.mShowRequestTime = -1L;
    }

    private androidx.preference.EditTextPreference getEditTextPreference() {
        androidx.preference.DialogPreference dialogPreference = this.getPreference();
        return (androidx.preference.EditTextPreference) dialogPreference;
    }

    private boolean hasPendingShowSoftInputRequest() {
        long value = this.mShowRequestTime;
        int value2 = Long.compare(value, -1L);
        if (value2 == 0) {
            return false;
        }
        long value3 = (value + 1000L);
        long value4 = android.os.SystemClock.currentThreadTimeMillis();
        int value5 = Long.compare(value3, value4);
        if (value5 <= 0) {
            return false;
        }
        return true;
    }

    public static androidx.preference.EditTextPreferenceDialogFragmentCompat newInstance(String text) {
        androidx.preference.EditTextPreferenceDialogFragmentCompat editTextPreferenceDialogFragmentCompat = new androidx.preference.EditTextPreferenceDialogFragmentCompat();
        android.os.Bundle bundle = new android.os.Bundle(1);
        ((android.os.BaseBundle) bundle).putString("key", text);
        ((androidx.fragment.app.Fragment) editTextPreferenceDialogFragmentCompat).setArguments(bundle);
        return editTextPreferenceDialogFragmentCompat;
    }

    private void setPendingShowSoftInputRequest(boolean flag) {
        if (!flag) {
            this.mShowRequestTime = -1L;
            return;
        }
        long value = android.os.SystemClock.currentThreadTimeMillis();
        this.mShowRequestTime = value;
    }

    public boolean needInputMethod() {
        return true;
    }

    public void onBindDialogView(android.view.View view) {
        super.onBindDialogView(view);
        android.view.View view2 = view.findViewById(0x1020003);
        android.widget.EditText editText = (android.widget.EditText) view2;
        this.mEditText = editText;
        if (editText == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Dialog view must contain an EditText with id @android:id/edit");
            throw illegalStateException;
        }
        ((android.view.View) editText).requestFocus();
        android.widget.EditText editText2 = this.mEditText;
        CharSequence charSequence = this.mText;
        ((android.widget.TextView) editText2).setText(charSequence);
        android.widget.EditText editText3 = this.mEditText;
        android.text.Editable editable = editText3.getText();
        int value = ((CharSequence) editable).length();
        editText3.setSelection(value);
        androidx.preference.EditTextPreference editTextPreference = this.getEditTextPreference();
        androidx.preference.EditTextPreference$OnBindEditTextListener onBindEditTextListener = editTextPreference.getOnBindEditTextListener();
        if (onBindEditTextListener == null) {
            return;
        }
        androidx.preference.EditTextPreference editTextPreference2 = this.getEditTextPreference();
        androidx.preference.EditTextPreference$OnBindEditTextListener onBindEditTextListener2 = editTextPreference2.getOnBindEditTextListener();
        android.widget.EditText editText4 = this.mEditText;
        onBindEditTextListener2.onBindEditText(editText4);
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
        editTextPreference.setText(text);
    }

    public void onSaveInstanceState(android.os.Bundle bundle) {
        super.onSaveInstanceState(bundle);
        CharSequence charSequence = this.mText;
        bundle.putCharSequence("EditTextPreferenceDialogFragment.text", charSequence);
    }

    public void scheduleShowSoftInput() {
        this.setPendingShowSoftInputRequest(true);
        this.scheduleShowSoftInputInner();
    }

    public void scheduleShowSoftInputInner() {
        boolean flag = this.hasPendingShowSoftInputRequest();
        if (!flag) {
            return;
        }
        android.widget.EditText editText = this.mEditText;
        if (editText == null) {
            this.setPendingShowSoftInputRequest(false);
            return;
        }
        boolean flag2 = ((android.view.View) editText).isFocused();
        if (flag2) {
            android.widget.EditText editText2 = this.mEditText;
            android.content.Context context = ((android.view.View) editText2).getContext();
            Object object = context.getSystemService("input_method");
            android.view.inputmethod.InputMethodManager inputMethodManager = (android.view.inputmethod.InputMethodManager) object;
            android.widget.EditText editText3 = this.mEditText;
            boolean flag3 = inputMethodManager.showSoftInput((android.view.View) editText3, 0);
            if (!flag3) {
                android.widget.EditText editText4 = this.mEditText;
                Runnable runnable = this.mShowSoftInputRunnable;
                ((android.view.View) editText4).removeCallbacks(runnable);
                android.widget.EditText editText5 = this.mEditText;
                Runnable runnable2 = this.mShowSoftInputRunnable;
                ((android.view.View) editText5).postDelayed(runnable2, 50L);
                return;
            }
            this.setPendingShowSoftInputRequest(false);
            return;
        }
        this.setPendingShowSoftInputRequest(false);
    }
}
