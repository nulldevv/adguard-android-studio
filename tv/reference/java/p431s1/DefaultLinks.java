package p431s1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s1.c, reason: use source file name */
/* JADX INFO: compiled from: DefaultLinks.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b,\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0006J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0006J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0006J\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0006J\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0006J\u001f\u0010$\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010\u000eJ'\u0010(\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010%J\u001f\u0010+\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b+\u0010%J\u0017\u0010,\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010\u000eJ\u000f\u0010-\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010\u0006J\u000f\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010\u0006J\u000f\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u0010\u0006J\u0017\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0004H\u0016¢\u0006\u0004\b1\u0010\u000eJ\u0017\u00102\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0004H\u0016¢\u0006\u0004\b2\u0010\u000eR\u0014\u00104\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u00103¨\u00065"}, m19802d2 = {"Ls1/c;", "Ls1/h;", "<init>", "()V", "", "F", "()Ljava/lang/String;", "licenseKey", "appId", "", "cryptoPaymentAllowed", "t", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "D", "(Ljava/lang/String;)Ljava/lang/String;", "n", "s", "a", "A", "C", "z", "b", "l", IntegerTokenConverter.CONVERTER_KEY, "c", "j", "y", "u", "v", "m", "o", "G", "x", "e", "from", "channel", "B", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "w", "isPlayStoreAvailable", "E", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "g", "r", "k", "q", "h", "p", "telemetryUrl", DateTokenConverter.CONVERTER_KEY, "f", "Ljava/lang/String;", "example", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DefaultLinks implements Links {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String example = "http://example.org";

    @Override // p431s1.Links
    /* JADX INFO: renamed from: A, reason: from getter */
    public String getExample() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: B */
    public String mo15054B(String from, String channel) {
        Intrinsics.m19859f(from, "from");
        Intrinsics.m19859f(channel, "channel");
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: C */
    public String mo15055C() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: D */
    public String mo15056D(String licenseKey) {
        Intrinsics.m19859f(licenseKey, "licenseKey");
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: E */
    public String mo15057E(String from, String channel, String isPlayStoreAvailable) {
        Intrinsics.m19859f(from, "from");
        Intrinsics.m19859f(channel, "channel");
        Intrinsics.m19859f(isPlayStoreAvailable, "isPlayStoreAvailable");
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: F */
    public String mo15058F() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: G */
    public String mo15059G() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: a */
    public String mo15060a() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: b */
    public String mo15061b() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: c */
    public String mo15062c() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: d */
    public String mo15063d(String telemetryUrl) {
        Intrinsics.m19859f(telemetryUrl, "telemetryUrl");
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: e */
    public String mo15064e() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: f */
    public String mo15065f(String telemetryUrl) {
        Intrinsics.m19859f(telemetryUrl, "telemetryUrl");
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: g */
    public String mo15066g(String appId, String from) {
        Intrinsics.m19859f(appId, "appId");
        Intrinsics.m19859f(from, "from");
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: h */
    public String mo15067h() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: i */
    public String mo15068i() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: j */
    public String mo15069j() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: k */
    public String mo15070k(String licenseKey) {
        Intrinsics.m19859f(licenseKey, "licenseKey");
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: l */
    public String mo15071l() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: m */
    public String mo15072m() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: n */
    public String mo15073n() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: o */
    public String mo15074o() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: p */
    public String mo15075p() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: q */
    public String mo15076q() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: r */
    public String mo15077r(String appId, String from) {
        Intrinsics.m19859f(appId, "appId");
        Intrinsics.m19859f(from, "from");
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: s */
    public String mo15078s() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: t */
    public String mo15079t(String licenseKey, String appId, boolean cryptoPaymentAllowed) {
        Intrinsics.m19859f(licenseKey, "licenseKey");
        Intrinsics.m19859f(appId, "appId");
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: u */
    public String mo15080u() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: v */
    public String mo15081v() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: w */
    public String mo15082w(String from) {
        Intrinsics.m19859f(from, "from");
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: x */
    public String mo15083x() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: y */
    public String mo15084y() {
        return this.example;
    }

    @Override // p431s1.Links
    /* JADX INFO: renamed from: z */
    public String mo15085z() {
        return this.example;
    }
}
