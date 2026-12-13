package p164Q3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Q3.k, reason: use source file name and from toString */
/* JADX INFO: compiled from: HttpRequestOptions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001\u0016B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJH\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b \u0010\u0010R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#¨\u0006$"}, m34209d2 = {"LQ3/k;", "", "", "readTimeoutMs", "connectTimeoutMs", "", "responseSizeLimitBytes", "", "fallbackDomain", "", "expectSuccess", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;Z)V", "b", "(Ljava/lang/Integer;Ljava/lang/Integer;JLjava/lang/String;Z)LQ3/k;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", DateTokenConverter.CONVERTER_KEY, "c", "J", "h", "()J", "Ljava/lang/String;", "f", "e", "Z", "()Z", "http_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class HttpRequestOptions {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    public static final HttpRequestOptions f8682g = new HttpRequestOptions(null, null, 0, null, false, 31, null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Integer readTimeoutMs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer connectTimeoutMs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long responseSizeLimitBytes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String fallbackDomain;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean expectSuccess;

    /* JADX INFO: renamed from: Q3.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HttpRequestOptions.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"LQ3/k$a;", "", "<init>", "()V", "LQ3/k;", "Default", "LQ3/k;", "a", "()LQ3/k;", "", "NO_RESPONSE_SIZE_LIMIT", "J", "http_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final HttpRequestOptions m10210a() {
            return HttpRequestOptions.f8682g;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public HttpRequestOptions() {
        this(null, null, 0L, null, false, 31, null);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ HttpRequestOptions m10203c(HttpRequestOptions httpRequestOptions, Integer num, Integer num2, long j10, String str, boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = httpRequestOptions.readTimeoutMs;
        }
        if ((i10 & 2) != 0) {
            num2 = httpRequestOptions.connectTimeoutMs;
        }
        Integer num3 = num2;
        if ((i10 & 4) != 0) {
            j10 = httpRequestOptions.responseSizeLimitBytes;
        }
        long j11 = j10;
        if ((i10 & 8) != 0) {
            str = httpRequestOptions.fallbackDomain;
        }
        String str2 = str;
        if ((i10 & 16) != 0) {
            z9 = httpRequestOptions.expectSuccess;
        }
        return httpRequestOptions.m10204b(num, num3, j11, str2, z9);
    }

    /* JADX INFO: renamed from: b */
    public final HttpRequestOptions m10204b(Integer readTimeoutMs, Integer connectTimeoutMs, long responseSizeLimitBytes, String fallbackDomain, boolean expectSuccess) {
        return new HttpRequestOptions(readTimeoutMs, connectTimeoutMs, responseSizeLimitBytes, fallbackDomain, expectSuccess);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getConnectTimeoutMs() {
        return this.connectTimeoutMs;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getExpectSuccess() {
        return this.expectSuccess;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HttpRequestOptions)) {
            return false;
        }
        HttpRequestOptions httpRequestOptions = (HttpRequestOptions) other;
        return Intrinsics3.m34262b(this.readTimeoutMs, httpRequestOptions.readTimeoutMs) && Intrinsics3.m34262b(this.connectTimeoutMs, httpRequestOptions.connectTimeoutMs) && this.responseSizeLimitBytes == httpRequestOptions.responseSizeLimitBytes && Intrinsics3.m34262b(this.fallbackDomain, httpRequestOptions.fallbackDomain) && this.expectSuccess == httpRequestOptions.expectSuccess;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getFallbackDomain() {
        return this.fallbackDomain;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getReadTimeoutMs() {
        return this.readTimeoutMs;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getResponseSizeLimitBytes() {
        return this.responseSizeLimitBytes;
    }

    public int hashCode() {
        Integer num = this.readTimeoutMs;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.connectTimeoutMs;
        int iHashCode2 = (((iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31) + Long.hashCode(this.responseSizeLimitBytes)) * 31;
        String str = this.fallbackDomain;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.expectSuccess);
    }

    public String toString() {
        return "HttpRequestOptions(readTimeoutMs=" + this.readTimeoutMs + ", connectTimeoutMs=" + this.connectTimeoutMs + ", responseSizeLimitBytes=" + this.responseSizeLimitBytes + ", fallbackDomain=" + this.fallbackDomain + ", expectSuccess=" + this.expectSuccess + ")";
    }

    public HttpRequestOptions(Integer num, Integer num2, long j10, String str, boolean z9) {
        this.readTimeoutMs = num;
        this.connectTimeoutMs = num2;
        this.responseSizeLimitBytes = j10;
        this.fallbackDomain = str;
        this.expectSuccess = z9;
    }

    public /* synthetic */ HttpRequestOptions(Integer num, Integer num2, long j10, String str, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? -1L : j10, (i10 & 8) == 0 ? str : null, (i10 & 16) != 0 ? false : z9);
    }
}
