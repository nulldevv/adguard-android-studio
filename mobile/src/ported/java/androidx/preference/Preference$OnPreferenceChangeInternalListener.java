package androidx.preference;

/** Preference.java */
interface Preference$OnPreferenceChangeInternalListener {
    void onPreferenceChange(androidx.preference.Preference preference);

    void onPreferenceHierarchyChange(androidx.preference.Preference preference);

    void onPreferenceVisibilityChange(androidx.preference.Preference preference);
}
