package androidx.preference;

/** PreferenceGroupAdapter.java */
class PreferenceGroupAdapter$PreferenceResourceDescriptor {
    String mClassName;
    int mLayoutResId;
    int mWidgetLayoutResId;

    public PreferenceGroupAdapter$PreferenceResourceDescriptor(androidx.preference.Preference preference) {
        Class type = preference.getClass();
        String text = type.getName();
        this.mClassName = text;
        int value = preference.getLayoutResource();
        this.mLayoutResId = value;
        int value2 = preference.getWidgetLayoutResource();
        this.mWidgetLayoutResId = value2;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof androidx.preference.PreferenceGroupAdapter$PreferenceResourceDescriptor;
        if (flag) {
            androidx.preference.PreferenceGroupAdapter$PreferenceResourceDescriptor preferenceResourceDescriptor = (androidx.preference.PreferenceGroupAdapter$PreferenceResourceDescriptor) object;
            int value = this.mLayoutResId;
            int value2 = preferenceResourceDescriptor.mLayoutResId;
            if (value != value2) {
                return false;
            }
            int value3 = this.mWidgetLayoutResId;
            int value4 = preferenceResourceDescriptor.mWidgetLayoutResId;
            if (value3 != value4) {
                return false;
            }
            String text = this.mClassName;
            String text2 = preferenceResourceDescriptor.mClassName;
            boolean flag2 = android.text.TextUtils.equals((CharSequence) text, (CharSequence) text2);
            if (!flag2) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        int value = this.mLayoutResId;
        int value2 = (527 + value);
        int value3 = (value2 * 31);
        int value4 = this.mWidgetLayoutResId;
        int value5 = (value3 + value4);
        int value6 = (value5 * 31);
        String text = this.mClassName;
        int value7 = text.hashCode();
        return (value6 + value7);
    }
}
