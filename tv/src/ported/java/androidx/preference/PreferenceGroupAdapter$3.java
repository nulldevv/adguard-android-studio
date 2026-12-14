package androidx.preference;

/** PreferenceGroupAdapter.java */
class PreferenceGroupAdapter$3 implements androidx.preference.Preference$OnPreferenceClickListener {
    final androidx.preference.PreferenceGroupAdapter this$0;
    final androidx.preference.PreferenceGroup val$group;

    public PreferenceGroupAdapter$3(androidx.preference.PreferenceGroupAdapter preferenceGroupAdapter, androidx.preference.PreferenceGroup preferenceGroup) {
        this.this$0 = preferenceGroupAdapter;
        this.val$group = preferenceGroup;
    }

    public boolean onPreferenceClick(androidx.preference.Preference preference) {
        androidx.preference.PreferenceGroup preferenceGroup = this.val$group;
        preferenceGroup.setInitialExpandedChildrenCount(0x7fffffff);
        androidx.preference.PreferenceGroupAdapter preferenceGroupAdapter = this.this$0;
        preferenceGroupAdapter.onPreferenceHierarchyChange(preference);
        androidx.preference.PreferenceGroup preferenceGroup2 = this.val$group;
        androidx.preference.PreferenceGroup$OnExpandButtonClickListener onExpandButtonClickListener = preferenceGroup2.getOnExpandButtonClickListener();
        if (onExpandButtonClickListener == null) {
            return true;
        }
        onExpandButtonClickListener.onExpandButtonClick();
        return true;
    }
}
