package androidx.preference;

/** ListPreference.java */
public final class ListPreference$SimpleSummaryProvider implements androidx.preference.Preference$SummaryProvider {
    private static androidx.preference.ListPreference$SimpleSummaryProvider sSimpleSummaryProvider;

    private ListPreference$SimpleSummaryProvider() {}

    public static androidx.preference.ListPreference$SimpleSummaryProvider getInstance() {
        androidx.preference.ListPreference$SimpleSummaryProvider simpleSummaryProvider = androidx.preference.ListPreference$SimpleSummaryProvider.sSimpleSummaryProvider;
        if (simpleSummaryProvider != null) {
            return androidx.preference.ListPreference$SimpleSummaryProvider.sSimpleSummaryProvider;
        }
        androidx.preference.ListPreference$SimpleSummaryProvider simpleSummaryProvider2 = new androidx.preference.ListPreference$SimpleSummaryProvider();
        androidx.preference.ListPreference$SimpleSummaryProvider.sSimpleSummaryProvider = simpleSummaryProvider2;
        return androidx.preference.ListPreference$SimpleSummaryProvider.sSimpleSummaryProvider;
    }

    public CharSequence provideSummary(androidx.preference.ListPreference listPreference) {
        CharSequence charSequence = listPreference.getEntry();
        boolean flag = android.text.TextUtils.isEmpty(charSequence);
        if (!flag) {
            return listPreference.getEntry();
        }
        android.content.Context context = ((androidx.preference.Preference) listPreference).getContext();
        int value = androidx.preference.R.string.not_set;
        String text = context.getString(value);
        return text;
    }

    public CharSequence provideSummary(androidx.preference.Preference preference) {
        androidx.preference.ListPreference listPreference = (androidx.preference.ListPreference) preference;
        return this.provideSummary(listPreference);
    }
}
