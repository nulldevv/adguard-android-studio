package com.adguard.android.ui.fragment.preferences;

import kotlin.jvm.internal.h;

/** AboutLicenseFragment.kt */
@kotlin.Metadata(
    d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0005\u000b\u000f\u0010\r\u0011B=\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000b\u0010\u0013\u0082\u0001\u0005\u0014\u0015\u0016\u0017\u0018\u00a8\u0006\u0019"},
    d2 = {"Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c;", "", "", "refreshLicenseStatus", "manageLicense", "openAccountSettings", "resetLicense", "", "accountUrl", "<init>", "(ZZZZLjava/lang/String;)V", "a", "Z", "d", "()Z", "b", "c", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$a;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$b;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$c;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$d;", "Lcom/adguard/android/ui/fragment/preferences/AboutLicenseFragment$c$e;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public abstract class AboutLicenseFragment$c {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final String e;

    public AboutLicenseFragment$c(boolean refreshLicenseStatus, boolean manageLicense, boolean openAccountSettings, boolean resetLicense, String accountUrl) {
        this.a = refreshLicenseStatus;
        this.b = manageLicense;
        this.c = openAccountSettings;
        this.d = resetLicense;
        this.e = accountUrl;
    }

    public AboutLicenseFragment$c(boolean flag, boolean flag2, boolean flag3, boolean flag4, String text, int number, h value) {
        this(((number & 1) != 0 ? false : flag), ((number & 2) != 0 ? false : flag2), ((number & 4) != 0 ? false : flag3), ((number & 8) != 0 ? false : flag4), ((number & 16) != 0 ? null : text), null);
    }

    public AboutLicenseFragment$c(boolean flag, boolean flag2, boolean flag3, boolean flag4, String text, h value) {
        this(flag, flag2, flag3, flag4, text);
    }

    public String a() {
        return this.e;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean d() {
        return this.a;
    }

    public final boolean e() {
        return this.d;
    }
}
