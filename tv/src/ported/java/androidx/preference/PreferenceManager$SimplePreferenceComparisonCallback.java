package androidx.preference;

/** PreferenceManager.java */
public class PreferenceManager$SimplePreferenceComparisonCallback extends androidx.preference.PreferenceManager$PreferenceComparisonCallback {
    public PreferenceManager$SimplePreferenceComparisonCallback() {
        super();
    }

    public boolean arePreferenceContentsTheSame(androidx.preference.Preference preference, androidx.preference.Preference preference2) {
        Class type = preference.getClass();
        Class type2 = preference2.getClass();
        if (type == type2) {
            if (preference != preference2) {
                CharSequence charSequence = preference.getTitle();
                CharSequence charSequence2 = preference2.getTitle();
                boolean flag = android.text.TextUtils.equals(charSequence, charSequence2);
                if (flag) {
                    CharSequence charSequence3 = preference.getSummary();
                    CharSequence charSequence4 = preference2.getSummary();
                    boolean flag2 = android.text.TextUtils.equals(charSequence3, charSequence4);
                    if (flag2) {
                        android.graphics.drawable.Drawable drawable = preference.getIcon();
                        android.graphics.drawable.Drawable drawable2 = preference2.getIcon();
                        if (drawable == drawable2) {
                            boolean flag3 = preference.isEnabled();
                            boolean flag4 = preference2.isEnabled();
                            if (flag3 == flag4) {
                                boolean flag5 = preference.isSelectable();
                                boolean flag6 = preference2.isSelectable();
                                if (flag5 == flag6) {
                                    boolean flag7 = preference instanceof androidx.preference.TwoStatePreference;
                                    if (!flag7) {
                                        boolean flag8 = preference instanceof androidx.preference.DropDownPreference;
                                        if (!flag8) {
                                            return true;
                                        }
                                        if (preference == preference2) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    androidx.preference.TwoStatePreference twoStatePreference = (androidx.preference.TwoStatePreference) preference;
                                    boolean flag9 = twoStatePreference.isChecked();
                                    androidx.preference.TwoStatePreference twoStatePreference2 = (androidx.preference.TwoStatePreference) preference2;
                                    boolean flag10 = twoStatePreference2.isChecked();
                                    if (flag9 == flag10) {
                                        boolean flag11 = preference instanceof androidx.preference.DropDownPreference;
                                        if (!flag11) {
                                            return true;
                                        }
                                        if (preference == preference2) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        if (drawable == null) {
                            return false;
                        }
                        boolean flag12 = drawable.equals((Object) drawable2);
                        if (flag12) {
                            boolean flag13 = preference.isEnabled();
                            boolean flag14 = preference2.isEnabled();
                            if (flag13 == flag14) {
                                boolean flag15 = preference.isSelectable();
                                boolean flag16 = preference2.isSelectable();
                                if (flag15 == flag16) {
                                    boolean flag17 = preference instanceof androidx.preference.TwoStatePreference;
                                    if (!flag17) {
                                        boolean flag18 = preference instanceof androidx.preference.DropDownPreference;
                                        if (!flag18) {
                                            return true;
                                        }
                                        if (preference == preference2) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    androidx.preference.TwoStatePreference twoStatePreference3 = (androidx.preference.TwoStatePreference) preference;
                                    boolean flag19 = twoStatePreference3.isChecked();
                                    androidx.preference.TwoStatePreference twoStatePreference4 = (androidx.preference.TwoStatePreference) preference2;
                                    boolean flag20 = twoStatePreference4.isChecked();
                                    if (flag19 == flag20) {
                                        boolean flag21 = preference instanceof androidx.preference.DropDownPreference;
                                        if (!flag21) {
                                            return true;
                                        }
                                        if (preference == preference2) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            boolean flag22 = preference.wasDetached();
            if (!flag22) {
                CharSequence charSequence5 = preference.getTitle();
                CharSequence charSequence6 = preference2.getTitle();
                boolean flag23 = android.text.TextUtils.equals(charSequence5, charSequence6);
                if (flag23) {
                    CharSequence charSequence7 = preference.getSummary();
                    CharSequence charSequence8 = preference2.getSummary();
                    boolean flag24 = android.text.TextUtils.equals(charSequence7, charSequence8);
                    if (flag24) {
                        android.graphics.drawable.Drawable drawable3 = preference.getIcon();
                        android.graphics.drawable.Drawable drawable4 = preference2.getIcon();
                        if (drawable3 == drawable4) {
                            boolean flag25 = preference.isEnabled();
                            boolean flag26 = preference2.isEnabled();
                            if (flag25 == flag26) {
                                boolean flag27 = preference.isSelectable();
                                boolean flag28 = preference2.isSelectable();
                                if (flag27 == flag28) {
                                    boolean flag29 = preference instanceof androidx.preference.TwoStatePreference;
                                    if (!flag29) {
                                        boolean flag30 = preference instanceof androidx.preference.DropDownPreference;
                                        if (!flag30) {
                                            return true;
                                        }
                                        if (preference == preference2) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    androidx.preference.TwoStatePreference twoStatePreference5 = (androidx.preference.TwoStatePreference) preference;
                                    boolean flag31 = twoStatePreference5.isChecked();
                                    androidx.preference.TwoStatePreference twoStatePreference6 = (androidx.preference.TwoStatePreference) preference2;
                                    boolean flag32 = twoStatePreference6.isChecked();
                                    if (flag31 == flag32) {
                                        boolean flag33 = preference instanceof androidx.preference.DropDownPreference;
                                        if (!flag33) {
                                            return true;
                                        }
                                        if (preference == preference2) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        if (drawable3 == null) {
                            return false;
                        }
                        boolean flag34 = drawable3.equals((Object) drawable4);
                        if (flag34) {
                            boolean flag35 = preference.isEnabled();
                            boolean flag36 = preference2.isEnabled();
                            if (flag35 == flag36) {
                                boolean flag37 = preference.isSelectable();
                                boolean flag38 = preference2.isSelectable();
                                if (flag37 == flag38) {
                                    boolean flag39 = preference instanceof androidx.preference.TwoStatePreference;
                                    if (!flag39) {
                                        boolean flag40 = preference instanceof androidx.preference.DropDownPreference;
                                        if (!flag40) {
                                            return true;
                                        }
                                        if (preference == preference2) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    androidx.preference.TwoStatePreference twoStatePreference7 = (androidx.preference.TwoStatePreference) preference;
                                    boolean flag41 = twoStatePreference7.isChecked();
                                    androidx.preference.TwoStatePreference twoStatePreference8 = (androidx.preference.TwoStatePreference) preference2;
                                    boolean flag42 = twoStatePreference8.isChecked();
                                    if (flag41 == flag42) {
                                        boolean flag43 = preference instanceof androidx.preference.DropDownPreference;
                                        if (!flag43) {
                                            return true;
                                        }
                                        if (preference == preference2) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public boolean arePreferenceItemsTheSame(androidx.preference.Preference preference, androidx.preference.Preference preference2) {
        long value = preference.getId();
        long value2 = preference2.getId();
        int value3 = Long.compare(value, value2);
        if (value3 != 0) {
            return false;
        }
        return true;
    }
}
