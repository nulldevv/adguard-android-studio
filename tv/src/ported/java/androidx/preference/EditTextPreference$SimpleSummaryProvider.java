package androidx.preference;

/** EditTextPreference.java */
public final class EditTextPreference$SimpleSummaryProvider implements androidx.preference.Preference$SummaryProvider {
    private static androidx.preference.EditTextPreference$SimpleSummaryProvider sSimpleSummaryProvider;

    private EditTextPreference$SimpleSummaryProvider() {}

    public static androidx.preference.EditTextPreference$SimpleSummaryProvider getInstance() {
        androidx.preference.EditTextPreference$SimpleSummaryProvider simpleSummaryProvider = androidx.preference.EditTextPreference$SimpleSummaryProvider.sSimpleSummaryProvider;
        if (simpleSummaryProvider != null) {
            return androidx.preference.EditTextPreference$SimpleSummaryProvider.sSimpleSummaryProvider;
        }
        androidx.preference.EditTextPreference$SimpleSummaryProvider simpleSummaryProvider2 = new androidx.preference.EditTextPreference$SimpleSummaryProvider();
        androidx.preference.EditTextPreference$SimpleSummaryProvider.sSimpleSummaryProvider = simpleSummaryProvider2;
        return androidx.preference.EditTextPreference$SimpleSummaryProvider.sSimpleSummaryProvider;
    }

    public CharSequence provideSummary(androidx.preference.EditTextPreference editTextPreference) {
        String text = editTextPreference.getText();
        boolean flag = android.text.TextUtils.isEmpty((CharSequence) text);
        if (!flag) {
            String text2 = editTextPreference.getText();
            return text2;
        }
        android.content.Context context = ((androidx.preference.Preference) editTextPreference).getContext();
        int value = androidx.preference.R.string.not_set;
        String text3 = context.getString(value);
        return text3;
    }

    public CharSequence provideSummary(androidx.preference.Preference preference) {
        androidx.preference.EditTextPreference editTextPreference = (androidx.preference.EditTextPreference) preference;
        return this.provideSummary(editTextPreference);
    }
}
