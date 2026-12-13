package p032D1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: D1.h, reason: use source file name */
/* JADX INFO: compiled from: Links.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\bD\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0004J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u0019\u0010\fJ\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0002H&¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0002H&¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0002H&¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0002H&¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0002H&¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0002H&¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0002H&¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0002H&¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0002H&¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0002H&¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0002H&¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0002H&¢\u0006\u0004\b*\u0010\u0004J\u0017\u0010+\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b+\u0010\fJ\u0017\u0010,\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b,\u0010\fJ\u001f\u0010.\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u0002H&¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b0\u0010\fJ\u0017\u00101\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b1\u0010\fJ\u001f\u00102\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u0002H&¢\u0006\u0004\b2\u0010/J'\u00104\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010-\u001a\u00020\u00022\u0006\u00103\u001a\u00020\u0002H&¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b6\u0010\fJ\u0017\u00107\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b7\u0010\fJ\u0017\u00108\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b8\u0010\fJ\u000f\u00109\u001a\u00020\u0002H&¢\u0006\u0004\b9\u0010\u0004J\u001f\u0010:\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b:\u0010/J\u001f\u0010;\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b;\u0010/J\u0017\u0010<\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b<\u0010\fJ\u000f\u0010=\u001a\u00020\u0002H&¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u0002H&¢\u0006\u0004\b>\u0010\u0004J\u0017\u0010?\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b?\u0010\fJ\u000f\u0010@\u001a\u00020\u0002H&¢\u0006\u0004\b@\u0010\u0004J\u000f\u0010A\u001a\u00020\u0002H&¢\u0006\u0004\bA\u0010\u0004J\u000f\u0010B\u001a\u00020\u0002H&¢\u0006\u0004\bB\u0010\u0004J\u000f\u0010C\u001a\u00020\u0002H&¢\u0006\u0004\bC\u0010\u0004J\u000f\u0010D\u001a\u00020\u0002H&¢\u0006\u0004\bD\u0010\u0004J\u0017\u0010F\u001a\u00020\u00022\u0006\u0010E\u001a\u00020\u0002H&¢\u0006\u0004\bF\u0010\fJ\u0017\u0010G\u001a\u00020\u00022\u0006\u0010E\u001a\u00020\u0002H&¢\u0006\u0004\bG\u0010\fJ\u000f\u0010H\u001a\u00020\u0002H&¢\u0006\u0004\bH\u0010\u0004J\u000f\u0010I\u001a\u00020\u0002H&¢\u0006\u0004\bI\u0010\u0004J\u0017\u0010J\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\bJ\u0010\f¨\u0006K"}, m34209d2 = {"LD1/h;", "", "", "c0", "()Ljava/lang/String;", "licenseKey", "appId", "", "cryptoPaymentAllowed", "F", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "Z", "(Ljava/lang/String;)Ljava/lang/String;", "D", "y", "e0", "g0", "b", "E", "N", "c", "T", "a0", "u", "from", "R", "S", "Y", "Q", "g", "w", "o", "h", "p", "L", "G", "O", "H", "x", "z", "d0", "I", "k", "f0", "m", "channel", "W", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "t", "P", "X", "isPlayStoreAvailable", "b0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "v", "K", "V", DateTokenConverter.CONVERTER_KEY, "r", "M", "s", "C", "f", "A", "a", "n", "e", IntegerTokenConverter.CONVERTER_KEY, "B", "telemetryUrl", "j", "l", "U", "J", "q", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Links {
    /* JADX INFO: renamed from: A */
    String mo1611A(String from);

    /* JADX INFO: renamed from: B */
    String mo1612B();

    /* JADX INFO: renamed from: C */
    String mo1613C();

    /* JADX INFO: renamed from: D */
    String mo1614D();

    /* JADX INFO: renamed from: E */
    String mo1615E();

    /* JADX INFO: renamed from: F */
    String mo1616F(String licenseKey, String appId, boolean cryptoPaymentAllowed);

    /* JADX INFO: renamed from: G */
    String mo1617G();

    /* JADX INFO: renamed from: H */
    String mo1618H();

    /* JADX INFO: renamed from: I */
    String mo1619I();

    /* JADX INFO: renamed from: J */
    String mo1620J();

    /* JADX INFO: renamed from: K */
    String mo1621K(String from);

    /* JADX INFO: renamed from: L */
    String mo1622L();

    /* JADX INFO: renamed from: M */
    String mo1623M(String appId, String from);

    /* JADX INFO: renamed from: N */
    String mo1624N();

    /* JADX INFO: renamed from: O */
    String mo1625O();

    /* JADX INFO: renamed from: P */
    String mo1626P(String from);

    /* JADX INFO: renamed from: Q */
    String mo1627Q();

    /* JADX INFO: renamed from: R */
    String mo1628R(String from);

    /* JADX INFO: renamed from: S */
    String mo1629S(String from);

    /* JADX INFO: renamed from: T */
    String mo1630T();

    /* JADX INFO: renamed from: U */
    String mo1631U();

    /* JADX INFO: renamed from: V */
    String mo1632V(String from);

    /* JADX INFO: renamed from: W */
    String mo1633W(String from, String channel);

    /* JADX INFO: renamed from: X */
    String mo1634X(String from, String channel);

    /* JADX INFO: renamed from: Y */
    String mo1635Y();

    /* JADX INFO: renamed from: Z */
    String mo1636Z(String licenseKey);

    /* JADX INFO: renamed from: a */
    String mo1637a();

    /* JADX INFO: renamed from: a0 */
    String mo1638a0();

    /* JADX INFO: renamed from: b */
    String mo1639b();

    /* JADX INFO: renamed from: b0 */
    String mo1640b0(String from, String channel, String isPlayStoreAvailable);

    /* JADX INFO: renamed from: c */
    String mo1641c();

    /* JADX INFO: renamed from: c0 */
    String mo1642c0();

    /* JADX INFO: renamed from: d */
    String mo1643d();

    /* JADX INFO: renamed from: d0 */
    String mo1644d0();

    /* JADX INFO: renamed from: e */
    String mo1645e();

    /* JADX INFO: renamed from: e0 */
    String mo1646e0();

    /* JADX INFO: renamed from: f */
    String mo1647f();

    /* JADX INFO: renamed from: f0 */
    String mo1648f0(String from);

    /* JADX INFO: renamed from: g */
    String mo1649g();

    /* JADX INFO: renamed from: g0 */
    String mo1650g0();

    /* JADX INFO: renamed from: h */
    String mo1651h();

    /* JADX INFO: renamed from: i */
    String mo1652i();

    /* JADX INFO: renamed from: j */
    String mo1653j(String telemetryUrl);

    /* JADX INFO: renamed from: k */
    String mo1654k();

    /* JADX INFO: renamed from: l */
    String mo1655l(String telemetryUrl);

    /* JADX INFO: renamed from: m */
    String mo1656m(String from);

    /* JADX INFO: renamed from: n */
    String mo1657n();

    /* JADX INFO: renamed from: o */
    String mo1658o();

    /* JADX INFO: renamed from: p */
    String mo1659p();

    /* JADX INFO: renamed from: q */
    String mo1660q(String from);

    /* JADX INFO: renamed from: r */
    String mo1661r(String appId, String from);

    /* JADX INFO: renamed from: s */
    String mo1662s(String licenseKey);

    /* JADX INFO: renamed from: t */
    String mo1663t(String from);

    /* JADX INFO: renamed from: u */
    String mo1664u();

    /* JADX INFO: renamed from: v */
    String mo1665v(String from);

    /* JADX INFO: renamed from: w */
    String mo1666w();

    /* JADX INFO: renamed from: x */
    String mo1667x();

    /* JADX INFO: renamed from: y */
    String mo1668y();

    /* JADX INFO: renamed from: z */
    String mo1669z();
}
