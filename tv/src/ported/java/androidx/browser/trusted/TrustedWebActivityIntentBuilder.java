package androidx.browser.trusted;

/** TrustedWebActivityIntentBuilder.java */
public class TrustedWebActivityIntentBuilder {
    public static final String EXTRA_ADDITIONAL_TRUSTED_ORIGINS = "android.support.customtabs.extra.ADDITIONAL_TRUSTED_ORIGINS";
    public static final String EXTRA_DISPLAY_MODE = "androidx.browser.trusted.extra.DISPLAY_MODE";
    public static final String EXTRA_SCREEN_ORIENTATION = "androidx.browser.trusted.extra.SCREEN_ORIENTATION";
    public static final String EXTRA_SHARE_DATA = "androidx.browser.trusted.extra.SHARE_DATA";
    public static final String EXTRA_SHARE_TARGET = "androidx.browser.trusted.extra.SHARE_TARGET";
    public static final String EXTRA_SPLASH_SCREEN_PARAMS = "androidx.browser.trusted.EXTRA_SPLASH_SCREEN_PARAMS";
    private java.util.List mAdditionalTrustedOrigins;
    private androidx.browser.trusted.TrustedWebActivityDisplayMode mDisplayMode;
    private final androidx.browser.customtabs.CustomTabsIntent$Builder mIntentBuilder;
    private int mScreenOrientation;
    private androidx.browser.trusted.sharing.ShareData mShareData;
    private androidx.browser.trusted.sharing.ShareTarget mShareTarget;
    private android.os.Bundle mSplashScreenParams;
    private final android.net.Uri mUri;

    public TrustedWebActivityIntentBuilder(android.net.Uri uri) {
        androidx.browser.customtabs.CustomTabsIntent$Builder builder = new androidx.browser.customtabs.CustomTabsIntent$Builder();
        this.mIntentBuilder = builder;
        androidx.browser.trusted.TrustedWebActivityDisplayMode$DefaultMode defaultMode = new androidx.browser.trusted.TrustedWebActivityDisplayMode$DefaultMode();
        this.mDisplayMode = defaultMode;
        this.mScreenOrientation = 0;
        this.mUri = uri;
    }

    public androidx.browser.trusted.TrustedWebActivityIntent build(androidx.browser.customtabs.CustomTabsSession customTabsSession) {
        if (customTabsSession == null) {
            NullPointerException nullPointerException = new NullPointerException("CustomTabsSession is required for launching a TWA");
            throw nullPointerException;
        }
        androidx.browser.customtabs.CustomTabsIntent$Builder builder = this.mIntentBuilder;
        builder.setSession(customTabsSession);
        androidx.browser.customtabs.CustomTabsIntent$Builder builder2 = this.mIntentBuilder;
        androidx.browser.customtabs.CustomTabsIntent customTabsIntent = builder2.build();
        android.content.Intent intent = customTabsIntent.intent;
        android.net.Uri uri = this.mUri;
        intent.setData(uri);
        intent.putExtra("android.support.customtabs.extra.LAUNCH_AS_TRUSTED_WEB_ACTIVITY", true);
        java.util.List list = this.mAdditionalTrustedOrigins;
        if (list == null) {
            android.os.Bundle bundle = this.mSplashScreenParams;
            if (bundle == null) {
                java.util.List list2 = java.util.Collections.emptyList();
                androidx.browser.trusted.sharing.ShareTarget shareTarget = this.mShareTarget;
                if (shareTarget == null) {
                    androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode = this.mDisplayMode;
                    android.os.Bundle bundle2 = trustedWebActivityDisplayMode.toBundle();
                    intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle2);
                    int value = this.mScreenOrientation;
                    intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value);
                    return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list2);
                }
                androidx.browser.trusted.sharing.ShareData shareData = this.mShareData;
                if (shareData == null) {
                    androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode2 = this.mDisplayMode;
                    android.os.Bundle bundle3 = trustedWebActivityDisplayMode2.toBundle();
                    intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle3);
                    int value2 = this.mScreenOrientation;
                    intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value2);
                    return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list2);
                }
                android.os.Bundle bundle4 = shareTarget.toBundle();
                intent.putExtra("androidx.browser.trusted.extra.SHARE_TARGET", bundle4);
                androidx.browser.trusted.sharing.ShareData shareData2 = this.mShareData;
                android.os.Bundle bundle5 = shareData2.toBundle();
                intent.putExtra("androidx.browser.trusted.extra.SHARE_DATA", bundle5);
                androidx.browser.trusted.sharing.ShareData shareData3 = this.mShareData;
                java.util.List list3 = shareData3.uris;
                if (list3 == null) {
                    androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode3 = this.mDisplayMode;
                    android.os.Bundle bundle6 = trustedWebActivityDisplayMode3.toBundle();
                    intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle6);
                    int value3 = this.mScreenOrientation;
                    intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value3);
                    return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list2);
                }
                androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode4 = this.mDisplayMode;
                android.os.Bundle bundle7 = trustedWebActivityDisplayMode4.toBundle();
                intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle7);
                int value4 = this.mScreenOrientation;
                intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value4);
                return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list3);
            }
            intent.putExtra("androidx.browser.trusted.EXTRA_SPLASH_SCREEN_PARAMS", bundle);
            java.util.List list4 = java.util.Collections.emptyList();
            androidx.browser.trusted.sharing.ShareTarget shareTarget2 = this.mShareTarget;
            if (shareTarget2 == null) {
                androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode5 = this.mDisplayMode;
                android.os.Bundle bundle8 = trustedWebActivityDisplayMode5.toBundle();
                intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle8);
                int value5 = this.mScreenOrientation;
                intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value5);
                return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list4);
            }
            androidx.browser.trusted.sharing.ShareData shareData4 = this.mShareData;
            if (shareData4 == null) {
                androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode6 = this.mDisplayMode;
                android.os.Bundle bundle9 = trustedWebActivityDisplayMode6.toBundle();
                intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle9);
                int value6 = this.mScreenOrientation;
                intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value6);
                return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list4);
            }
            android.os.Bundle bundle10 = shareTarget2.toBundle();
            intent.putExtra("androidx.browser.trusted.extra.SHARE_TARGET", bundle10);
            androidx.browser.trusted.sharing.ShareData shareData5 = this.mShareData;
            android.os.Bundle bundle11 = shareData5.toBundle();
            intent.putExtra("androidx.browser.trusted.extra.SHARE_DATA", bundle11);
            androidx.browser.trusted.sharing.ShareData shareData6 = this.mShareData;
            java.util.List list5 = shareData6.uris;
            if (list5 == null) {
                androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode7 = this.mDisplayMode;
                android.os.Bundle bundle12 = trustedWebActivityDisplayMode7.toBundle();
                intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle12);
                int value7 = this.mScreenOrientation;
                intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value7);
                return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list4);
            }
            androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode8 = this.mDisplayMode;
            android.os.Bundle bundle13 = trustedWebActivityDisplayMode8.toBundle();
            intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle13);
            int value8 = this.mScreenOrientation;
            intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value8);
            return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list5);
        }
        java.util.List list6 = this.mAdditionalTrustedOrigins;
        java.util.ArrayList arrayList = new java.util.ArrayList((java.util.Collection) list6);
        intent.putExtra("android.support.customtabs.extra.ADDITIONAL_TRUSTED_ORIGINS", (java.io.Serializable) arrayList);
        android.os.Bundle bundle14 = this.mSplashScreenParams;
        if (bundle14 == null) {
            java.util.List list7 = java.util.Collections.emptyList();
            androidx.browser.trusted.sharing.ShareTarget shareTarget3 = this.mShareTarget;
            if (shareTarget3 == null) {
                androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode9 = this.mDisplayMode;
                android.os.Bundle bundle15 = trustedWebActivityDisplayMode9.toBundle();
                intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle15);
                int value9 = this.mScreenOrientation;
                intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value9);
                return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list7);
            }
            androidx.browser.trusted.sharing.ShareData shareData7 = this.mShareData;
            if (shareData7 == null) {
                androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode10 = this.mDisplayMode;
                android.os.Bundle bundle16 = trustedWebActivityDisplayMode10.toBundle();
                intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle16);
                int value10 = this.mScreenOrientation;
                intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value10);
                return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list7);
            }
            android.os.Bundle bundle17 = shareTarget3.toBundle();
            intent.putExtra("androidx.browser.trusted.extra.SHARE_TARGET", bundle17);
            androidx.browser.trusted.sharing.ShareData shareData8 = this.mShareData;
            android.os.Bundle bundle18 = shareData8.toBundle();
            intent.putExtra("androidx.browser.trusted.extra.SHARE_DATA", bundle18);
            androidx.browser.trusted.sharing.ShareData shareData9 = this.mShareData;
            java.util.List list8 = shareData9.uris;
            if (list8 == null) {
                androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode11 = this.mDisplayMode;
                android.os.Bundle bundle19 = trustedWebActivityDisplayMode11.toBundle();
                intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle19);
                int value11 = this.mScreenOrientation;
                intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value11);
                return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list7);
            }
            androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode12 = this.mDisplayMode;
            android.os.Bundle bundle20 = trustedWebActivityDisplayMode12.toBundle();
            intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle20);
            int value12 = this.mScreenOrientation;
            intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value12);
            return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list8);
        }
        intent.putExtra("androidx.browser.trusted.EXTRA_SPLASH_SCREEN_PARAMS", bundle14);
        java.util.List list9 = java.util.Collections.emptyList();
        androidx.browser.trusted.sharing.ShareTarget shareTarget4 = this.mShareTarget;
        if (shareTarget4 == null) {
            androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode13 = this.mDisplayMode;
            android.os.Bundle bundle21 = trustedWebActivityDisplayMode13.toBundle();
            intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle21);
            int value13 = this.mScreenOrientation;
            intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value13);
            return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list9);
        }
        androidx.browser.trusted.sharing.ShareData shareData10 = this.mShareData;
        if (shareData10 == null) {
            androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode14 = this.mDisplayMode;
            android.os.Bundle bundle22 = trustedWebActivityDisplayMode14.toBundle();
            intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle22);
            int value14 = this.mScreenOrientation;
            intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value14);
            return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list9);
        }
        android.os.Bundle bundle23 = shareTarget4.toBundle();
        intent.putExtra("androidx.browser.trusted.extra.SHARE_TARGET", bundle23);
        androidx.browser.trusted.sharing.ShareData shareData11 = this.mShareData;
        android.os.Bundle bundle24 = shareData11.toBundle();
        intent.putExtra("androidx.browser.trusted.extra.SHARE_DATA", bundle24);
        androidx.browser.trusted.sharing.ShareData shareData12 = this.mShareData;
        java.util.List list10 = shareData12.uris;
        if (list10 == null) {
            androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode15 = this.mDisplayMode;
            android.os.Bundle bundle25 = trustedWebActivityDisplayMode15.toBundle();
            intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle25);
            int value15 = this.mScreenOrientation;
            intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value15);
            return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list9);
        }
        androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode16 = this.mDisplayMode;
        android.os.Bundle bundle26 = trustedWebActivityDisplayMode16.toBundle();
        intent.putExtra("androidx.browser.trusted.extra.DISPLAY_MODE", bundle26);
        int value16 = this.mScreenOrientation;
        intent.putExtra("androidx.browser.trusted.extra.SCREEN_ORIENTATION", value16);
        return new androidx.browser.trusted.TrustedWebActivityIntent(intent, list10);
    }

    public androidx.browser.customtabs.CustomTabsIntent buildCustomTabsIntent() {
        androidx.browser.customtabs.CustomTabsIntent$Builder builder = this.mIntentBuilder;
        return builder.build();
    }

    public androidx.browser.trusted.TrustedWebActivityDisplayMode getDisplayMode() {
        return this.mDisplayMode;
    }

    public android.net.Uri getUri() {
        return this.mUri;
    }

    public androidx.browser.trusted.TrustedWebActivityIntentBuilder setAdditionalTrustedOrigins(java.util.List list) {
        this.mAdditionalTrustedOrigins = list;
        return this;
    }

    public androidx.browser.trusted.TrustedWebActivityIntentBuilder setColorScheme(int value) {
        androidx.browser.customtabs.CustomTabsIntent$Builder builder = this.mIntentBuilder;
        builder.setColorScheme(value);
        return this;
    }

    public androidx.browser.trusted.TrustedWebActivityIntentBuilder setColorSchemeParams(int value, androidx.browser.customtabs.CustomTabColorSchemeParams customTabColorSchemeParams) {
        androidx.browser.customtabs.CustomTabsIntent$Builder builder = this.mIntentBuilder;
        builder.setColorSchemeParams(value, customTabColorSchemeParams);
        return this;
    }

    public androidx.browser.trusted.TrustedWebActivityIntentBuilder setDefaultColorSchemeParams(androidx.browser.customtabs.CustomTabColorSchemeParams customTabColorSchemeParams) {
        androidx.browser.customtabs.CustomTabsIntent$Builder builder = this.mIntentBuilder;
        builder.setDefaultColorSchemeParams(customTabColorSchemeParams);
        return this;
    }

    public androidx.browser.trusted.TrustedWebActivityIntentBuilder setDisplayMode(androidx.browser.trusted.TrustedWebActivityDisplayMode trustedWebActivityDisplayMode) {
        this.mDisplayMode = trustedWebActivityDisplayMode;
        return this;
    }

    public androidx.browser.trusted.TrustedWebActivityIntentBuilder setNavigationBarColor(int value) {
        androidx.browser.customtabs.CustomTabsIntent$Builder builder = this.mIntentBuilder;
        builder.setNavigationBarColor(value);
        return this;
    }

    public androidx.browser.trusted.TrustedWebActivityIntentBuilder setNavigationBarDividerColor(int value) {
        androidx.browser.customtabs.CustomTabsIntent$Builder builder = this.mIntentBuilder;
        builder.setNavigationBarDividerColor(value);
        return this;
    }

    public androidx.browser.trusted.TrustedWebActivityIntentBuilder setScreenOrientation(int value) {
        this.mScreenOrientation = value;
        return this;
    }

    public androidx.browser.trusted.TrustedWebActivityIntentBuilder setShareParams(androidx.browser.trusted.sharing.ShareTarget shareTarget, androidx.browser.trusted.sharing.ShareData shareData) {
        this.mShareTarget = shareTarget;
        this.mShareData = shareData;
        return this;
    }

    public androidx.browser.trusted.TrustedWebActivityIntentBuilder setSplashScreenParams(android.os.Bundle bundle) {
        this.mSplashScreenParams = bundle;
        return this;
    }

    public androidx.browser.trusted.TrustedWebActivityIntentBuilder setToolbarColor(int value) {
        androidx.browser.customtabs.CustomTabsIntent$Builder builder = this.mIntentBuilder;
        builder.setToolbarColor(value);
        return this;
    }
}
