package p032D1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D1.c, reason: use source file name */
/* JADX INFO: compiled from: DefaultLinks.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\bF\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0006J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0006J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0006J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0006J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0006J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u000eJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u000eJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0006J\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\u0006J\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010\u0006J\u000f\u0010'\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010\u0006J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010\u0006J\u000f\u0010)\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010\u0006J\u000f\u0010*\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010\u0006J\u000f\u0010+\u001a\u00020\u0004H\u0016¢\u0006\u0004\b+\u0010\u0006J\u000f\u0010,\u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010\u0006J\u0017\u0010-\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010\u000eJ\u0017\u0010.\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010\u000eJ\u001f\u00100\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b2\u0010\u000eJ\u0017\u00103\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b3\u0010\u000eJ\u001f\u00104\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b4\u00101J'\u00106\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b8\u0010\u000eJ\u0017\u00109\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b9\u0010\u000eJ\u0017\u0010:\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b:\u0010\u000eJ\u000f\u0010;\u001a\u00020\u0004H\u0016¢\u0006\u0004\b;\u0010\u0006J\u001f\u0010<\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b<\u00101J\u001f\u0010=\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b=\u00101J\u0017\u0010>\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b>\u0010\u000eJ\u000f\u0010?\u001a\u00020\u0004H\u0016¢\u0006\u0004\b?\u0010\u0006J\u0017\u0010@\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b@\u0010\u000eJ\u000f\u0010A\u001a\u00020\u0004H\u0016¢\u0006\u0004\bA\u0010\u0006J\u000f\u0010B\u001a\u00020\u0004H\u0016¢\u0006\u0004\bB\u0010\u0006J\u000f\u0010C\u001a\u00020\u0004H\u0016¢\u0006\u0004\bC\u0010\u0006J\u000f\u0010D\u001a\u00020\u0004H\u0016¢\u0006\u0004\bD\u0010\u0006J\u000f\u0010E\u001a\u00020\u0004H\u0016¢\u0006\u0004\bE\u0010\u0006J\u0017\u0010G\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u0004H\u0016¢\u0006\u0004\bG\u0010\u000eJ\u0017\u0010H\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u0004H\u0016¢\u0006\u0004\bH\u0010\u000eJ\u000f\u0010I\u001a\u00020\u0004H\u0016¢\u0006\u0004\bI\u0010\u0006J\u000f\u0010J\u001a\u00020\u0004H\u0016¢\u0006\u0004\bJ\u0010\u0006J\u000f\u0010K\u001a\u00020\u0004H\u0016¢\u0006\u0004\bK\u0010\u0006J\u0017\u0010L\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\bL\u0010\u000eR\u0014\u0010N\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\bA\u0010M¨\u0006O"}, m34209d2 = {"LD1/c;", "LD1/h;", "<init>", "()V", "", "c0", "()Ljava/lang/String;", "licenseKey", "appId", "", "cryptoPaymentAllowed", "F", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "Z", "(Ljava/lang/String;)Ljava/lang/String;", "D", "y", "e0", "g0", "N", "b", "E", "c", "T", "a0", "u", "from", "R", "S", "Y", "Q", "g", "w", "o", "h", "p", "L", "G", "O", "H", "x", "z", "d0", "I", "k", "f0", "m", "channel", "W", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "t", "P", "X", "isPlayStoreAvailable", "b0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "v", "K", "V", DateTokenConverter.CONVERTER_KEY, "r", "M", "s", "C", "A", "a", "n", "e", IntegerTokenConverter.CONVERTER_KEY, "B", "telemetryUrl", "j", "l", "f", "U", "J", "q", "Ljava/lang/String;", "example", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DefaultLinks implements Links {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String example = "http://example.org";

    @Override // p032D1.Links
    /* JADX INFO: renamed from: A */
    public String mo1611A(String from) {
        Intrinsics3.m34267g(from, "from");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: B, reason: from getter */
    public String getExample() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: C */
    public String mo1613C() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: D */
    public String mo1614D() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: E */
    public String mo1615E() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: F */
    public String mo1616F(String licenseKey, String appId, boolean cryptoPaymentAllowed) {
        Intrinsics3.m34267g(licenseKey, "licenseKey");
        Intrinsics3.m34267g(appId, "appId");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: G */
    public String mo1617G() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: H */
    public String mo1618H() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: I */
    public String mo1619I() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: J */
    public String mo1620J() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: K */
    public String mo1621K(String from) {
        Intrinsics3.m34267g(from, "from");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: L */
    public String mo1622L() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: M */
    public String mo1623M(String appId, String from) {
        Intrinsics3.m34267g(appId, "appId");
        Intrinsics3.m34267g(from, "from");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: N */
    public String mo1624N() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: O */
    public String mo1625O() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: P */
    public String mo1626P(String from) {
        Intrinsics3.m34267g(from, "from");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: Q */
    public String mo1627Q() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: R */
    public String mo1628R(String from) {
        Intrinsics3.m34267g(from, "from");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: S */
    public String mo1629S(String from) {
        Intrinsics3.m34267g(from, "from");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: T */
    public String mo1630T() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: U */
    public String mo1631U() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: V */
    public String mo1632V(String from) {
        Intrinsics3.m34267g(from, "from");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: W */
    public String mo1633W(String from, String channel) {
        Intrinsics3.m34267g(from, "from");
        Intrinsics3.m34267g(channel, "channel");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: X */
    public String mo1634X(String from, String channel) {
        Intrinsics3.m34267g(from, "from");
        Intrinsics3.m34267g(channel, "channel");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: Y */
    public String mo1635Y() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: Z */
    public String mo1636Z(String licenseKey) {
        Intrinsics3.m34267g(licenseKey, "licenseKey");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: a */
    public String mo1637a() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: a0 */
    public String mo1638a0() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: b */
    public String mo1639b() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: b0 */
    public String mo1640b0(String from, String channel, String isPlayStoreAvailable) {
        Intrinsics3.m34267g(from, "from");
        Intrinsics3.m34267g(channel, "channel");
        Intrinsics3.m34267g(isPlayStoreAvailable, "isPlayStoreAvailable");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: c */
    public String mo1641c() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: c0 */
    public String mo1642c0() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: d */
    public String mo1643d() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: d0 */
    public String mo1644d0() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: e */
    public String mo1645e() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: e0 */
    public String mo1646e0() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: f */
    public String mo1647f() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: f0 */
    public String mo1648f0(String from) {
        Intrinsics3.m34267g(from, "from");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: g */
    public String mo1649g() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: g0 */
    public String mo1650g0() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: h */
    public String mo1651h() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: i */
    public String mo1652i() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: j */
    public String mo1653j(String telemetryUrl) {
        Intrinsics3.m34267g(telemetryUrl, "telemetryUrl");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: k */
    public String mo1654k() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: l */
    public String mo1655l(String telemetryUrl) {
        Intrinsics3.m34267g(telemetryUrl, "telemetryUrl");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: m */
    public String mo1656m(String from) {
        Intrinsics3.m34267g(from, "from");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: n */
    public String mo1657n() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: o */
    public String mo1658o() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: p */
    public String mo1659p() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: q */
    public String mo1660q(String from) {
        Intrinsics3.m34267g(from, "from");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: r */
    public String mo1661r(String appId, String from) {
        Intrinsics3.m34267g(appId, "appId");
        Intrinsics3.m34267g(from, "from");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: s */
    public String mo1662s(String licenseKey) {
        Intrinsics3.m34267g(licenseKey, "licenseKey");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: t */
    public String mo1663t(String from) {
        Intrinsics3.m34267g(from, "from");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: u */
    public String mo1664u() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: v */
    public String mo1665v(String from) {
        Intrinsics3.m34267g(from, "from");
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: w */
    public String mo1666w() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: x */
    public String mo1667x() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: y */
    public String mo1668y() {
        return this.example;
    }

    @Override // p032D1.Links
    /* JADX INFO: renamed from: z */
    public String mo1669z() {
        return this.example;
    }
}
