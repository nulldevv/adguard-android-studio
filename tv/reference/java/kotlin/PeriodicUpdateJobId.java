package kotlin;

import p129O2.JobId;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;

/* JADX INFO: renamed from: D0.b, reason: use source file name */
/* JADX INFO: compiled from: PeriodicUpdateJobId.kt */
/* JADX INFO: loaded from: classes.dex */
@p522kotlin.Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m19802d2 = {"LD0/b;", "", "LO2/a;", "", "tag", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "Unknown", "ApplicationUpdate", "Filters", "DnsFilters", "Extension", "Safebrowsing", "CrLiteDbUpdate", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum PeriodicUpdateJobId implements JobId {
    Unknown("Unknown"),
    ApplicationUpdate("ApplicationUpdate"),
    Filters("Filters"),
    DnsFilters("Dns filters"),
    Extension("Extensions"),
    Safebrowsing("Safebrowsing"),
    CrLiteDbUpdate("CRLite DB update");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    private final String tag;

    PeriodicUpdateJobId(String str) {
        this.tag = str;
    }

    public static EnumEntries<PeriodicUpdateJobId> getEntries() {
        return $ENTRIES;
    }

    @Override // p129O2.JobId
    public String getTag() {
        return this.tag;
    }
}
