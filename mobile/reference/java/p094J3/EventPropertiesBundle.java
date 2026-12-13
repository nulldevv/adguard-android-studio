package p094J3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p495u3.DataHashable;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J3.i, reason: use source file name and from toString */
/* JADX INFO: compiled from: EventPropertiesBundle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b8\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b&\u0010*R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\b+\u0010FR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\b \u0010\u0018\"\u0004\bI\u0010JR$\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010H\u001a\u0004\bL\u0010\u0018\"\u0004\bM\u0010JR$\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010H\u001a\u0004\bO\u0010\u0018\"\u0004\bP\u0010JR$\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010H\u001a\u0004\bR\u0010\u0018\"\u0004\bS\u0010J¨\u0006T"}, m34209d2 = {"LJ3/i;", "Lu3/c;", "", "loggedIn", "LJ3/f;", "licenseStatus", "LJ3/m;", "subscriptionDuration", "LJ3/a;", "appExclusions", "LJ3/r;", "websiteExclusions", "LJ3/e;", "killSwitch", "LJ3/l;", "retentionCohort", "", "operatingMode", "experiment1", "experiment2", "experiment3", "<init>", "(Ljava/lang/Boolean;LJ3/f;LJ3/m;LJ3/a;LJ3/r;LJ3/e;LJ3/l;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Boolean;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Boolean;", "setLoggedIn", "(Ljava/lang/Boolean;)V", IntegerTokenConverter.CONVERTER_KEY, "LJ3/f;", "c", "()LJ3/f;", "(LJ3/f;)V", "j", "LJ3/m;", "g", "()LJ3/m;", "k", "(LJ3/m;)V", "LJ3/a;", "a", "()LJ3/a;", "setAppExclusions", "(LJ3/a;)V", "l", "LJ3/r;", "h", "()LJ3/r;", "setWebsiteExclusions", "(LJ3/r;)V", "m", "LJ3/e;", "b", "()LJ3/e;", "setKillSwitch", "(LJ3/e;)V", "n", "LJ3/l;", "f", "()LJ3/l;", "(LJ3/l;)V", "o", "Ljava/lang/String;", "setOperatingMode", "(Ljava/lang/String;)V", "p", "getExperiment1", "setExperiment1", "q", "getExperiment2", "setExperiment2", "r", "getExperiment3", "setExperiment3", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class EventPropertiesBundle implements DataHashable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public Boolean loggedIn;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public EventLicenseStatus licenseStatus;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public EventSubscriptionDuration subscriptionDuration;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public EventAppExclusions appExclusions;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public EventWebsiteExclusions websiteExclusions;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public EventKillSwitch killSwitch;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public EventRetentionCohort retentionCohort;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public String operatingMode;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public String experiment1;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public String experiment2;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public String experiment3;

    public EventPropertiesBundle() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final EventAppExclusions getAppExclusions() {
        return this.appExclusions;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final EventKillSwitch getKillSwitch() {
        return this.killSwitch;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final EventLicenseStatus getLicenseStatus() {
        return this.licenseStatus;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getLoggedIn() {
        return this.loggedIn;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getOperatingMode() {
        return this.operatingMode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventPropertiesBundle)) {
            return false;
        }
        EventPropertiesBundle eventPropertiesBundle = (EventPropertiesBundle) other;
        return Intrinsics3.m34262b(this.loggedIn, eventPropertiesBundle.loggedIn) && this.licenseStatus == eventPropertiesBundle.licenseStatus && this.subscriptionDuration == eventPropertiesBundle.subscriptionDuration && this.appExclusions == eventPropertiesBundle.appExclusions && this.websiteExclusions == eventPropertiesBundle.websiteExclusions && this.killSwitch == eventPropertiesBundle.killSwitch && this.retentionCohort == eventPropertiesBundle.retentionCohort && Intrinsics3.m34262b(this.operatingMode, eventPropertiesBundle.operatingMode) && Intrinsics3.m34262b(this.experiment1, eventPropertiesBundle.experiment1) && Intrinsics3.m34262b(this.experiment2, eventPropertiesBundle.experiment2) && Intrinsics3.m34262b(this.experiment3, eventPropertiesBundle.experiment3);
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
    public final EventWebsiteExclusions getWebsiteExclusions() {
        return this.websiteExclusions;
    }

    public int hashCode() {
        Boolean bool = this.loggedIn;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        EventLicenseStatus eventLicenseStatus = this.licenseStatus;
        int iHashCode2 = (iHashCode + (eventLicenseStatus == null ? 0 : eventLicenseStatus.hashCode())) * 31;
        EventSubscriptionDuration eventSubscriptionDuration = this.subscriptionDuration;
        int iHashCode3 = (iHashCode2 + (eventSubscriptionDuration == null ? 0 : eventSubscriptionDuration.hashCode())) * 31;
        EventAppExclusions eventAppExclusions = this.appExclusions;
        int iHashCode4 = (iHashCode3 + (eventAppExclusions == null ? 0 : eventAppExclusions.hashCode())) * 31;
        EventWebsiteExclusions eventWebsiteExclusions = this.websiteExclusions;
        int iHashCode5 = (iHashCode4 + (eventWebsiteExclusions == null ? 0 : eventWebsiteExclusions.hashCode())) * 31;
        EventKillSwitch eventKillSwitch = this.killSwitch;
        int iHashCode6 = (iHashCode5 + (eventKillSwitch == null ? 0 : eventKillSwitch.hashCode())) * 31;
        EventRetentionCohort eventRetentionCohort = this.retentionCohort;
        int iHashCode7 = (iHashCode6 + (eventRetentionCohort == null ? 0 : eventRetentionCohort.hashCode())) * 31;
        String str = this.operatingMode;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.experiment1;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.experiment2;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.experiment3;
        return iHashCode10 + (str4 != null ? str4.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public final void m6772i(EventLicenseStatus eventLicenseStatus) {
        this.licenseStatus = eventLicenseStatus;
    }

    /* JADX INFO: renamed from: j */
    public final void m6773j(EventRetentionCohort eventRetentionCohort) {
        this.retentionCohort = eventRetentionCohort;
    }

    /* JADX INFO: renamed from: k */
    public final void m6774k(EventSubscriptionDuration eventSubscriptionDuration) {
        this.subscriptionDuration = eventSubscriptionDuration;
    }

    public String toString() {
        return "EventPropertiesBundle(loggedIn=" + this.loggedIn + ", licenseStatus=" + this.licenseStatus + ", subscriptionDuration=" + this.subscriptionDuration + ", appExclusions=" + this.appExclusions + ", websiteExclusions=" + this.websiteExclusions + ", killSwitch=" + this.killSwitch + ", retentionCohort=" + this.retentionCohort + ", operatingMode=" + this.operatingMode + ", experiment1=" + this.experiment1 + ", experiment2=" + this.experiment2 + ", experiment3=" + this.experiment3 + ")";
    }

    public EventPropertiesBundle(Boolean bool, EventLicenseStatus eventLicenseStatus, EventSubscriptionDuration eventSubscriptionDuration, EventAppExclusions eventAppExclusions, EventWebsiteExclusions eventWebsiteExclusions, EventKillSwitch eventKillSwitch, EventRetentionCohort eventRetentionCohort, String str, String str2, String str3, String str4) {
        this.loggedIn = bool;
        this.licenseStatus = eventLicenseStatus;
        this.subscriptionDuration = eventSubscriptionDuration;
        this.appExclusions = eventAppExclusions;
        this.websiteExclusions = eventWebsiteExclusions;
        this.killSwitch = eventKillSwitch;
        this.retentionCohort = eventRetentionCohort;
        this.operatingMode = str;
        this.experiment1 = str2;
        this.experiment2 = str3;
        this.experiment3 = str4;
    }

    public /* synthetic */ EventPropertiesBundle(Boolean bool, EventLicenseStatus eventLicenseStatus, EventSubscriptionDuration eventSubscriptionDuration, EventAppExclusions eventAppExclusions, EventWebsiteExclusions eventWebsiteExclusions, EventKillSwitch eventKillSwitch, EventRetentionCohort eventRetentionCohort, String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : eventLicenseStatus, (i10 & 4) != 0 ? null : eventSubscriptionDuration, (i10 & 8) != 0 ? null : eventAppExclusions, (i10 & 16) != 0 ? null : eventWebsiteExclusions, (i10 & 32) != 0 ? null : eventKillSwitch, (i10 & 64) != 0 ? null : eventRetentionCohort, (i10 & 128) != 0 ? null : str, (i10 & 256) != 0 ? null : str2, (i10 & 512) != 0 ? null : str3, (i10 & 1024) == 0 ? str4 : null);
    }
}
