package androidx.preference;

/** PreferenceGroup.kt */
public final class PreferenceGroupKt$iterator$1 implements java.util.Iterator, u7.a {
    final androidx.preference.PreferenceGroup $this_iterator;
    private int index;

    public PreferenceGroupKt$iterator$1(androidx.preference.PreferenceGroup preferenceGroup) {
        this.$this_iterator = preferenceGroup;
    }

    public boolean hasNext() {
        int value = this.index;
        androidx.preference.PreferenceGroup preferenceGroup = this.$this_iterator;
        int value2 = preferenceGroup.getPreferenceCount();
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public androidx.preference.Preference nextTyped() {
        androidx.preference.PreferenceGroup preferenceGroup = this.$this_iterator;
        int value = this.index;
        int value2 = (value + 1);
        this.index = value2;
        androidx.preference.Preference preference = preferenceGroup.getPreference(value);
        kotlin.jvm.internal.p.f((Object) preference, "getPreference(index++)");
        return preference;
    }

    public Object next() {
        androidx.preference.Preference preference = this.nextTyped();
        return preference;
    }

    public void remove() {
        androidx.preference.PreferenceGroup preferenceGroup = this.$this_iterator;
        int value = this.index;
        int value2 = (value + -1);
        this.index = value2;
        androidx.preference.Preference preference = preferenceGroup.getPreference(value2);
        preferenceGroup.removePreference(preference);
    }
}
