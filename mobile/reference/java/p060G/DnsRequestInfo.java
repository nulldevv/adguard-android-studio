package p060G;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: DnsRequestInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001a\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b \u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b#\u0010\u0013R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010$\u001a\u0004\b\u001e\u0010\u0015R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b%\u0010(R\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b#\u0010&\u001a\u0004\b\"\u0010(¨\u0006)"}, m34209d2 = {"LG/a;", "", "", "packageName", "domain", "requestUrl", "requestType", "answer", "originalAnswer", "upstream", "", "elapsedTime", "", "startTime", "sent", "received", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJJJ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "b", "c", "h", DateTokenConverter.CONVERTER_KEY, "g", "f", "k", "I", IntegerTokenConverter.CONVERTER_KEY, "J", "j", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class DnsRequestInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String packageName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String domain;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String requestUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String requestType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String answer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String originalAnswer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String upstream;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final int elapsedTime;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final long startTime;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final long sent;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final long received;

    public DnsRequestInfo() {
        this(null, null, null, null, null, null, null, 0, 0L, 0L, 0L, 2047, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAnswer() {
        return this.answer;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getElapsedTime() {
        return this.elapsedTime;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getOriginalAnswer() {
        return this.originalAnswer;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnsRequestInfo)) {
            return false;
        }
        DnsRequestInfo dnsRequestInfo = (DnsRequestInfo) other;
        return Intrinsics3.m34262b(this.packageName, dnsRequestInfo.packageName) && Intrinsics3.m34262b(this.domain, dnsRequestInfo.domain) && Intrinsics3.m34262b(this.requestUrl, dnsRequestInfo.requestUrl) && Intrinsics3.m34262b(this.requestType, dnsRequestInfo.requestType) && Intrinsics3.m34262b(this.answer, dnsRequestInfo.answer) && Intrinsics3.m34262b(this.originalAnswer, dnsRequestInfo.originalAnswer) && Intrinsics3.m34262b(this.upstream, dnsRequestInfo.upstream) && this.elapsedTime == dnsRequestInfo.elapsedTime && this.startTime == dnsRequestInfo.startTime && this.sent == dnsRequestInfo.sent && this.received == dnsRequestInfo.received;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getReceived() {
        return this.received;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getRequestType() {
        return this.requestType;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getRequestUrl() {
        return this.requestUrl;
    }

    public int hashCode() {
        int iHashCode = this.packageName.hashCode() * 31;
        String str = this.domain;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.requestUrl;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.requestType.hashCode()) * 31;
        String str3 = this.answer;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.originalAnswer;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.upstream;
        return ((((((((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + Integer.hashCode(this.elapsedTime)) * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.sent)) * 31) + Long.hashCode(this.received);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getSent() {
        return this.sent;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getUpstream() {
        return this.upstream;
    }

    public String toString() {
        return "DnsRequestInfo(packageName=" + this.packageName + ", domain=" + this.domain + ", requestUrl=" + this.requestUrl + ", requestType=" + this.requestType + ", answer=" + this.answer + ", originalAnswer=" + this.originalAnswer + ", upstream=" + this.upstream + ", elapsedTime=" + this.elapsedTime + ", startTime=" + this.startTime + ", sent=" + this.sent + ", received=" + this.received + ")";
    }

    public DnsRequestInfo(String packageName, String str, String str2, String requestType, String str3, String str4, String str5, int i10, long j10, long j11, long j12) {
        Intrinsics3.m34267g(packageName, "packageName");
        Intrinsics3.m34267g(requestType, "requestType");
        this.packageName = packageName;
        this.domain = str;
        this.requestUrl = str2;
        this.requestType = requestType;
        this.answer = str3;
        this.originalAnswer = str4;
        this.upstream = str5;
        this.elapsedTime = i10;
        this.startTime = j10;
        this.sent = j11;
        this.received = j12;
    }

    public /* synthetic */ DnsRequestInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, long j10, long j11, long j12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) == 0 ? str4 : "", (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) == 0 ? str7 : null, (i11 & 128) != 0 ? 0 : i10, (i11 & 256) != 0 ? 0L : j10, (i11 & 512) != 0 ? 0L : j11, (i11 & 1024) == 0 ? j12 : 0L);
    }
}
