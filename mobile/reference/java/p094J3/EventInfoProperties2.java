package p094J3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Locale;
import p234X3.JsonSerializable2;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J3.d, reason: use source file name */
/* JADX INFO: compiled from: EventInfoProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b/\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b \u0010,R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b$\u00103R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bD\u0010!\u001a\u0004\bE\u0010#R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bF\u0010!\u001a\u0004\bG\u0010#R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bH\u0010!\u001a\u0004\bI\u0010#R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bJ\u0010!\u001a\u0004\bK\u0010#¨\u0006L"}, m34209d2 = {"LJ3/d;", "LX3/b;", "", "appLocale", "systemLocale", "", "loggedIn", "LJ3/f;", "licenseStatus", "LJ3/m;", "subscriptionDuration", "LJ3/n;", "theme", "LJ3/a;", "appExclusions", "LJ3/r;", "websiteExclusions", "LJ3/e;", "killSwitch", "LJ3/l;", "retentionCohort", "operatingMode", "experiment1", "experiment2", "experiment3", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LJ3/f;LJ3/m;LJ3/n;LJ3/a;LJ3/r;LJ3/e;LJ3/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "e", "Ljava/lang/String;", "a", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "h", "j", "Ljava/lang/Boolean;", "getLoggedIn", "()Ljava/lang/Boolean;", "k", "LJ3/f;", "()LJ3/f;", "l", "LJ3/m;", "g", "()LJ3/m;", "m", "LJ3/n;", "()LJ3/n;", "n", "LJ3/a;", "getAppExclusions", "()LJ3/a;", "o", "LJ3/r;", "getWebsiteExclusions", "()LJ3/r;", "p", "LJ3/e;", "getKillSwitch", "()LJ3/e;", "q", "LJ3/l;", "f", "()LJ3/l;", "r", "getOperatingMode", "s", "b", "t", "c", "u", DateTokenConverter.CONVERTER_KEY, "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EventInfoProperties2 implements JsonSerializable2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String appLocale;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String systemLocale;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Boolean loggedIn;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final EventLicenseStatus licenseStatus;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final EventSubscriptionDuration subscriptionDuration;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final EventTheme theme;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final EventAppExclusions appExclusions;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final EventWebsiteExclusions websiteExclusions;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final EventKillSwitch killSwitch;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final EventRetentionCohort retentionCohort;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final String operatingMode;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final String experiment1;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final String experiment2;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final String experiment3;

    public EventInfoProperties2(String appLocale, String systemLocale, Boolean bool, EventLicenseStatus eventLicenseStatus, EventSubscriptionDuration eventSubscriptionDuration, EventTheme eventTheme, EventAppExclusions eventAppExclusions, EventWebsiteExclusions eventWebsiteExclusions, EventKillSwitch eventKillSwitch, EventRetentionCohort eventRetentionCohort, String str, String str2, String str3, String str4) {
        Intrinsics3.m34267g(appLocale, "appLocale");
        Intrinsics3.m34267g(systemLocale, "systemLocale");
        this.appLocale = appLocale;
        this.systemLocale = systemLocale;
        this.loggedIn = bool;
        this.licenseStatus = eventLicenseStatus;
        this.subscriptionDuration = eventSubscriptionDuration;
        this.theme = eventTheme;
        this.appExclusions = eventAppExclusions;
        this.websiteExclusions = eventWebsiteExclusions;
        this.killSwitch = eventKillSwitch;
        this.retentionCohort = eventRetentionCohort;
        this.operatingMode = str;
        this.experiment1 = str2;
        this.experiment2 = str3;
        this.experiment3 = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppLocale() {
        return this.appLocale;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getExperiment1() {
        return this.experiment1;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getExperiment2() {
        return this.experiment2;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getExperiment3() {
        return this.experiment3;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final EventLicenseStatus getLicenseStatus() {
        return this.licenseStatus;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final EventRetentionCohort getRetentionCohort() {
        return this.retentionCohort;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final EventSubscriptionDuration getSubscriptionDuration() {
        return this.subscriptionDuration;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSystemLocale() {
        return this.systemLocale;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final EventTheme getTheme() {
        return this.theme;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e("app_locale", this.appLocale);
        view.mo13997e("system_locale", this.systemLocale);
        Boolean bool = this.loggedIn;
        if (bool != null) {
            view.mo14007o("logged_in", bool);
        }
        EventLicenseStatus eventLicenseStatus = this.licenseStatus;
        if (eventLicenseStatus != null) {
            String upperCase = eventLicenseStatus.name().toUpperCase(Locale.ROOT);
            Intrinsics3.m34266f(upperCase, "toUpperCase(...)");
            view.mo13997e("license_status", upperCase);
        }
        EventSubscriptionDuration eventSubscriptionDuration = this.subscriptionDuration;
        if (eventSubscriptionDuration != null) {
            String upperCase2 = eventSubscriptionDuration.name().toUpperCase(Locale.ROOT);
            Intrinsics3.m34266f(upperCase2, "toUpperCase(...)");
            view.mo13997e("subscription_duration", upperCase2);
        }
        EventTheme eventTheme = this.theme;
        if (eventTheme != null) {
            String upperCase3 = eventTheme.name().toUpperCase(Locale.ROOT);
            Intrinsics3.m34266f(upperCase3, "toUpperCase(...)");
            view.mo13997e("theme", upperCase3);
        }
        EventAppExclusions eventAppExclusions = this.appExclusions;
        if (eventAppExclusions != null) {
            String upperCase4 = eventAppExclusions.name().toUpperCase(Locale.ROOT);
            Intrinsics3.m34266f(upperCase4, "toUpperCase(...)");
            view.mo13997e("app_exclusions", upperCase4);
        }
        EventWebsiteExclusions eventWebsiteExclusions = this.websiteExclusions;
        if (eventWebsiteExclusions != null) {
            String upperCase5 = eventWebsiteExclusions.name().toUpperCase(Locale.ROOT);
            Intrinsics3.m34266f(upperCase5, "toUpperCase(...)");
            view.mo13997e("website_exclusions", upperCase5);
        }
        EventKillSwitch eventKillSwitch = this.killSwitch;
        if (eventKillSwitch != null) {
            String upperCase6 = eventKillSwitch.name().toUpperCase(Locale.ROOT);
            Intrinsics3.m34266f(upperCase6, "toUpperCase(...)");
            view.mo13997e("kill_switch", upperCase6);
        }
        EventRetentionCohort eventRetentionCohort = this.retentionCohort;
        if (eventRetentionCohort != null) {
            String upperCase7 = eventRetentionCohort.name().toUpperCase(Locale.ROOT);
            Intrinsics3.m34266f(upperCase7, "toUpperCase(...)");
            view.mo13997e("retention_cohort", upperCase7);
        }
        String str = this.operatingMode;
        if (str != null) {
            view.mo13997e("operating_mode", str);
        }
        String str2 = this.experiment1;
        if (str2 != null) {
            view.mo13997e("experiment_1", str2);
        }
        String str3 = this.experiment2;
        if (str3 != null) {
            view.mo13997e("experiment_2", str3);
        }
        String str4 = this.experiment3;
        if (str4 != null) {
            view.mo13997e("experiment_3", str4);
        }
    }
}
