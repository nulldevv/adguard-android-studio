package androidx.browser.customtabs;

/** CustomTabColorSchemeParams.java */
public final class CustomTabColorSchemeParams$Builder {
    private Integer mNavigationBarColor;
    private Integer mNavigationBarDividerColor;
    private Integer mSecondaryToolbarColor;
    private Integer mToolbarColor;

    public CustomTabColorSchemeParams$Builder() {}

    public androidx.browser.customtabs.CustomTabColorSchemeParams build() {
        Integer integer = this.mToolbarColor;
        Integer integer2 = this.mSecondaryToolbarColor;
        Integer integer3 = this.mNavigationBarColor;
        Integer integer4 = this.mNavigationBarDividerColor;
        return new androidx.browser.customtabs.CustomTabColorSchemeParams(integer, integer2, integer3, integer4);
    }

    public androidx.browser.customtabs.CustomTabColorSchemeParams$Builder setNavigationBarColor(int value) {
        int value2 = (value | -16777216);
        Integer integer = Integer.valueOf(value2);
        this.mNavigationBarColor = integer;
        return this;
    }

    public androidx.browser.customtabs.CustomTabColorSchemeParams$Builder setNavigationBarDividerColor(int value) {
        Integer integer = Integer.valueOf(value);
        this.mNavigationBarDividerColor = integer;
        return this;
    }

    public androidx.browser.customtabs.CustomTabColorSchemeParams$Builder setSecondaryToolbarColor(int value) {
        Integer integer = Integer.valueOf(value);
        this.mSecondaryToolbarColor = integer;
        return this;
    }

    public androidx.browser.customtabs.CustomTabColorSchemeParams$Builder setToolbarColor(int value) {
        int value2 = (value | -16777216);
        Integer integer = Integer.valueOf(value2);
        this.mToolbarColor = integer;
        return this;
    }
}
