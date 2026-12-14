package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$c {
    public final com.adguard.corelibs.proxy.DefaultFilteringSettings a;

    public j$c() {
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = com.adguard.corelibs.proxy.ProxyUtils.getDefaultFilteringSettings();
        this.a = defaultFilteringSettings;
    }

    public final java.util.List a() {
        return f7.q.m();
    }

    public final java.util.List b() {
        return f7.q.m();
    }

    public final boolean c() {
        return true;
    }

    public final java.util.List d() {
        return f7.q.m();
    }

    public final boolean e() {
        return true;
    }

    public final java.util.List f() {
        return f7.q.m();
    }

    public final java.util.List g() {
        return f7.q.m();
    }

    public final java.util.List h() {
        return f7.q.m();
    }

    public final java.util.List i() {
        return f7.q.m();
    }

    public final boolean j() {
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.a;
        return defaultFilteringSettings.isEnableEch();
    }

    public final boolean k() {
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.a;
        return defaultFilteringSettings.isEnableTLS13();
    }

    public final boolean l() {
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.a;
        return defaultFilteringSettings.isEnforceCertificateTransparency();
    }

    public final java.util.List m() {
        return f7.q.m();
    }

    public final java.util.List n() {
        return f7.q.m();
    }

    public final boolean o() {
        return true;
    }

    public final boolean p() {
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.a;
        return defaultFilteringSettings.isHttp3FilteringEnabled();
    }

    public final boolean q() {
        return false;
    }

    public final com.adguard.android.management.https.HttpsFilteringMode r() {
        return com.adguard.android.management.https.HttpsFilteringMode.AllExceptDomainsFromList;
    }

    public final boolean s() {
        com.adguard.corelibs.proxy.DefaultFilteringSettings defaultFilteringSettings = this.a;
        return defaultFilteringSettings.isOcspCheckEnabled();
    }
}
