package androidx.browser.customtabs;

/** CustomTabColorSchemeParams.java */
public final class CustomTabColorSchemeParams {
    public final Integer navigationBarColor;
    public final Integer navigationBarDividerColor;
    public final Integer secondaryToolbarColor;
    public final Integer toolbarColor;

    public CustomTabColorSchemeParams(Integer integer, Integer integer2, Integer integer3, Integer integer4) {
        this.toolbarColor = integer;
        this.secondaryToolbarColor = integer2;
        this.navigationBarColor = integer3;
        this.navigationBarDividerColor = integer4;
    }

    public static androidx.browser.customtabs.CustomTabColorSchemeParams fromBundle(android.os.Bundle bundle) {
        if (bundle != null) {
            Object object = ((android.os.BaseBundle) bundle).get("android.support.customtabs.extra.TOOLBAR_COLOR");
            Integer integer = (Integer) object;
            Object object2 = ((android.os.BaseBundle) bundle).get("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR");
            Integer integer2 = (Integer) object2;
            Object object3 = ((android.os.BaseBundle) bundle).get("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR");
            Integer integer3 = (Integer) object3;
            Object object4 = ((android.os.BaseBundle) bundle).get("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR");
            Integer integer4 = (Integer) object4;
            return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer, integer2, integer3, integer4);
        }
        android.os.Bundle bundle2 = new android.os.Bundle(0);
        Object object5 = ((android.os.BaseBundle) bundle2).get("android.support.customtabs.extra.TOOLBAR_COLOR");
        Integer integer5 = (Integer) object5;
        Object object6 = ((android.os.BaseBundle) bundle2).get("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR");
        Integer integer6 = (Integer) object6;
        Object object7 = ((android.os.BaseBundle) bundle2).get("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR");
        Integer integer7 = (Integer) object7;
        Object object8 = ((android.os.BaseBundle) bundle2).get("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR");
        Integer integer8 = (Integer) object8;
        return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer5, integer6, integer7, integer8);
    }

    public android.os.Bundle toBundle() {
        android.os.Bundle bundle = new android.os.Bundle();
        Integer integer = this.toolbarColor;
        if (integer == null) {
            Integer integer2 = this.secondaryToolbarColor;
            if (integer2 == null) {
                Integer integer3 = this.navigationBarColor;
                if (integer3 == null) {
                    Integer integer4 = this.navigationBarDividerColor;
                    if (integer4 == null) {
                        return bundle;
                    }
                    int value = integer4.intValue();
                    ((android.os.BaseBundle) bundle).putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", value);
                    return bundle;
                }
                int value2 = integer3.intValue();
                ((android.os.BaseBundle) bundle).putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", value2);
                Integer integer5 = this.navigationBarDividerColor;
                if (integer5 == null) {
                    return bundle;
                }
                int value3 = integer5.intValue();
                ((android.os.BaseBundle) bundle).putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", value3);
                return bundle;
            }
            int value4 = integer2.intValue();
            ((android.os.BaseBundle) bundle).putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", value4);
            Integer integer6 = this.navigationBarColor;
            if (integer6 == null) {
                Integer integer7 = this.navigationBarDividerColor;
                if (integer7 == null) {
                    return bundle;
                }
                int value5 = integer7.intValue();
                ((android.os.BaseBundle) bundle).putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", value5);
                return bundle;
            }
            int value6 = integer6.intValue();
            ((android.os.BaseBundle) bundle).putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", value6);
            Integer integer8 = this.navigationBarDividerColor;
            if (integer8 == null) {
                return bundle;
            }
            int value7 = integer8.intValue();
            ((android.os.BaseBundle) bundle).putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", value7);
            return bundle;
        }
        int value8 = integer.intValue();
        ((android.os.BaseBundle) bundle).putInt("android.support.customtabs.extra.TOOLBAR_COLOR", value8);
        Integer integer9 = this.secondaryToolbarColor;
        if (integer9 == null) {
            Integer integer10 = this.navigationBarColor;
            if (integer10 == null) {
                Integer integer11 = this.navigationBarDividerColor;
                if (integer11 == null) {
                    return bundle;
                }
                int value9 = integer11.intValue();
                ((android.os.BaseBundle) bundle).putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", value9);
                return bundle;
            }
            int value10 = integer10.intValue();
            ((android.os.BaseBundle) bundle).putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", value10);
            Integer integer12 = this.navigationBarDividerColor;
            if (integer12 == null) {
                return bundle;
            }
            int value11 = integer12.intValue();
            ((android.os.BaseBundle) bundle).putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", value11);
            return bundle;
        }
        int value12 = integer9.intValue();
        ((android.os.BaseBundle) bundle).putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", value12);
        Integer integer13 = this.navigationBarColor;
        if (integer13 == null) {
            Integer integer14 = this.navigationBarDividerColor;
            if (integer14 == null) {
                return bundle;
            }
            int value13 = integer14.intValue();
            ((android.os.BaseBundle) bundle).putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", value13);
            return bundle;
        }
        int value14 = integer13.intValue();
        ((android.os.BaseBundle) bundle).putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", value14);
        Integer integer15 = this.navigationBarDividerColor;
        if (integer15 == null) {
            return bundle;
        }
        int value15 = integer15.intValue();
        ((android.os.BaseBundle) bundle).putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", value15);
        return bundle;
    }

    public androidx.browser.customtabs.CustomTabColorSchemeParams withDefaults(androidx.browser.customtabs.CustomTabColorSchemeParams customTabColorSchemeParams) {
        Integer integer = this.toolbarColor;
        if (integer != null) {
            Integer integer2 = this.secondaryToolbarColor;
            if (integer2 != null) {
                Integer integer3 = this.navigationBarColor;
                if (integer3 != null) {
                    Integer integer4 = this.navigationBarDividerColor;
                    if (integer4 != null) {
                        return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer, integer2, integer3, integer4);
                    }
                    Integer integer5 = customTabColorSchemeParams.navigationBarDividerColor;
                    return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer, integer2, integer3, integer5);
                }
                Integer integer6 = customTabColorSchemeParams.navigationBarColor;
                Integer integer7 = this.navigationBarDividerColor;
                if (integer7 != null) {
                    return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer, integer2, integer6, integer7);
                }
                Integer integer8 = customTabColorSchemeParams.navigationBarDividerColor;
                return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer, integer2, integer6, integer8);
            }
            Integer integer9 = customTabColorSchemeParams.secondaryToolbarColor;
            Integer integer10 = this.navigationBarColor;
            if (integer10 != null) {
                Integer integer11 = this.navigationBarDividerColor;
                if (integer11 != null) {
                    return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer, integer9, integer10, integer11);
                }
                Integer integer12 = customTabColorSchemeParams.navigationBarDividerColor;
                return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer, integer9, integer10, integer12);
            }
            Integer integer13 = customTabColorSchemeParams.navigationBarColor;
            Integer integer14 = this.navigationBarDividerColor;
            if (integer14 != null) {
                return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer, integer9, integer13, integer14);
            }
            Integer integer15 = customTabColorSchemeParams.navigationBarDividerColor;
            return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer, integer9, integer13, integer15);
        }
        Integer integer16 = customTabColorSchemeParams.toolbarColor;
        Integer integer17 = this.secondaryToolbarColor;
        if (integer17 != null) {
            Integer integer18 = this.navigationBarColor;
            if (integer18 != null) {
                Integer integer19 = this.navigationBarDividerColor;
                if (integer19 != null) {
                    return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer16, integer17, integer18, integer19);
                }
                Integer integer20 = customTabColorSchemeParams.navigationBarDividerColor;
                return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer16, integer17, integer18, integer20);
            }
            Integer integer21 = customTabColorSchemeParams.navigationBarColor;
            Integer integer22 = this.navigationBarDividerColor;
            if (integer22 != null) {
                return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer16, integer17, integer21, integer22);
            }
            Integer integer23 = customTabColorSchemeParams.navigationBarDividerColor;
            return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer16, integer17, integer21, integer23);
        }
        Integer integer24 = customTabColorSchemeParams.secondaryToolbarColor;
        Integer integer25 = this.navigationBarColor;
        if (integer25 != null) {
            Integer integer26 = this.navigationBarDividerColor;
            if (integer26 != null) {
                return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer16, integer24, integer25, integer26);
            }
            Integer integer27 = customTabColorSchemeParams.navigationBarDividerColor;
            return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer16, integer24, integer25, integer27);
        }
        Integer integer28 = customTabColorSchemeParams.navigationBarColor;
        Integer integer29 = this.navigationBarDividerColor;
        if (integer29 != null) {
            return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer16, integer24, integer28, integer29);
        }
        Integer integer30 = customTabColorSchemeParams.navigationBarDividerColor;
        return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer16, integer24, integer28, integer30);
    }
}
